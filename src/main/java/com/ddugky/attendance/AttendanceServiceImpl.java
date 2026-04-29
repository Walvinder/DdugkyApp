package com.ddugky.attendance;

import java.io.File;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ddugky.SecurtiyConfig.EncryptionUtil;
import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.MyConstants;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.login.LoginRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class AttendanceServiceImpl implements AttendanceService {

	@Autowired
	AttendanceRepository repo;

	@Autowired
	LoginRepository logrepo;
	
	
	@Autowired
	FacultyAttendanceRepository trainerRepo;
	
	@Autowired
	AttendanceRepository attenRepo;
	
	@Autowired
	EncryptionUtil enc;
	
	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	public Response<Map<String, Object>> getGetOngoingBatchList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				List<Object[]> batchList = null;
				batchList = repo.getOngoingBatchList(logvo.getLoginId());
				if (batchList != null && batchList.size() != 0) {
					wrappedList = batchList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						map.put("batchId", p[0]);
						map.put("batchName", p[2]);
						map.put("batchRegNumber", p[1]);
						return map;
					}).collect(Collectors.toList());
					
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				}else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}
				

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}
	
	public Response<Map<String, Object>> getOngoingBatchCandidateListByBatchId(Request req, HttpServletRequest request,
			HttpServletResponse res){
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		try {

			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				List<Object[]> batchList = null;
				batchList = repo.getOngoingBatchCandidateDetailsList(req.getBatchId());
				if (batchList != null && batchList.size() != 0) {
					wrappedList = batchList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						String careOf = ((String) p[7]);
						String conCareOf = careOf.concat(", ");
						String location = (String) p[13];
						String conLocation = location.concat(", ");
						String vill = (String) p[14];
						String conVill = vill.concat(", ");
						String po = (String) p[11];
						String conPo = po.concat(", ");
						String block = (String) p[2];
						String conBlock = block.concat(", ");
						String district = (String) p[4];
						String conDistrict = district.concat(", ");
						String state = (String) p[12];
						String conState = state.concat(", ");
						String pin = (String) p[15];
						String conPin = pin.concat(", ");
						String address = conCareOf + conLocation + conVill + conPo + conBlock + conDistrict
								+ conState + conPin + ", India";
						map.put("comAddress", address);
						String aadhaarNo = (String) p[0];
						String decAadhaar = "";
						String encAadhaar = "";
						try {
							decAadhaar = enc.decryptNew(aadhaarNo);
							encAadhaar = enc.encrypt(decAadhaar);

						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}

						map.put("adhaarNo", encAadhaar);
						map.put("dateOfBirth", p[3]);
						map.put("emailId", p[5]);
						map.put("gender", p[6]);
						map.put("candidateId", p[8]);
						map.put("candidateName", p[10]);
						map.put("mobileNo", p[9]);
						map.put("rollNo", p[16]);
						map.put("batchId", p[17]);

						String imagePath = null;
						String filePath;

						Long attachmentId = (Long) p[18];
						String photoPath = LIVE_SERVER_PATH + "KAUSHAL_PANJEE/aadhar/" + state;
						String adhaarImage = (String) p[1];
						filePath = photoPath + File.separator + attachmentId + adhaarImage;
						imagePath = MyConstants.getImageAsBase64(filePath);

						map.put("candidateProfilePic", imagePath);

						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				}else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}
	
	public Response<Map<String, Object>> candidateAttandanceCheck(AttendanceBean req, HttpServletRequest request,
			HttpServletResponse res){
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		try {

			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				List<Object[]> attendanceCheckList = null;
				attendanceCheckList = attenRepo.getCandidateAttendanceCheckList(req.getBatchId(),
						req.getCandidateId());
				if (attendanceCheckList != null && attendanceCheckList.size() != 0) {

					boolean isInstituteDetailsNotFound = attendanceCheckList.stream().anyMatch(p -> {
						String latitude = (String) p[4];
						String longitude = (String) p[5];
						return (latitude == null || latitude.trim().isEmpty() || longitude == null
								|| longitude.trim().isEmpty());
					});

					if (isInstituteDetailsNotFound) {
						response.setResponseCode(HttpStatus.NOT_FOUND.value());
						response.setResponseDesc(
								"Attendance cannot be marked as training center details are incomplete.");
						return response; // Exit if condition is met
					}

					wrappedList = attendanceCheckList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();

						String checkIn = (p[0] != null && !p[0].toString().trim().isEmpty()) ? (String) p[0]
								: "00:00:00";
						String checkOut = (p[1] != null && !p[1].toString().trim().isEmpty()) ? (String) p[1]
								: "00:00:00";
						String totalHours = (p[2] != null && !p[2].toString().trim().isEmpty()) ? (String) p[2]
								: "00:00:00";
						
						String[] checkinparts = checkIn.split(" ");
				        String checkIntimePart = "";

				        if (checkinparts.length >= 2) {
				        	checkIntimePart = checkinparts[1]; // the second part is the time
				        }else {
				        	checkIntimePart = "00:00:00";
				        }
				        
				        String[] checkoutparts = checkOut.split(" ");
				        String checkouttimePart = "";

				        if (checkoutparts.length >= 2) {
				        	checkouttimePart = checkoutparts[1]; // the second part is the time
				        }else {
				        	checkouttimePart = "00:00:00";
				        }
				        
						map.put("checkIn", checkIntimePart.trim());
						map.put("checkOut", checkouttimePart.trim());
						map.put("totalHours", totalHours);
						map.put("attendanceFlag", p[3]);
						map.put("lattitude", p[4]);
						map.put("longitude", p[5]);
						map.put("radius", p[6]);
						return map;
					}).collect(Collectors.toList());

					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				} else {
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}
	
	public static boolean isValidDate(String date, String pattern) {
		DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");
	    try {
	        LocalDate.parse(date, formatter);
	        return true;
	    } catch (DateTimeParseException e) {
	        return false;
	    }
	}
	
	public static String formatDate(String inputDate) {
	    LocalDate date = LocalDate.parse(inputDate); // ISO format
	    return date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
	}
	
	
	public Response<Map<String, Object>> insertCandidateAttandanceCheck(AttendanceBean req, HttpServletRequest request,
			HttpServletResponse res){
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Response<Map<String, Object>> response = new Response<>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		String appVersion = req.getAppVersion();
		String imeiNo = req.getImeiNo();
		try {

			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				
				boolean candidateAebasIdExist = attenRepo.checkCandidateAebasIdExist(req.getCandidateId());
				
				
				
				String attendanceDate = "";
				boolean dateFlag = isValidDate(req.getAttandanceDate().trim(), "dd-MM-yyyy");
				if(dateFlag) {
					attendanceDate = req.getAttandanceDate().trim();
				}else {
					attendanceDate = formatDate(req.getAttandanceDate().trim());
				}
				
				DateTimeFormatter formatter =DateTimeFormatter.ofPattern("dd-MM-yyyy");

				LocalDate localDateTime = LocalDate.parse(attendanceDate, formatter);
				
				String chekcin = (localDateTime + " "+req.getCheckIn().trim());
				String checkout = (localDateTime + " "+req.getCheckOut().trim());
				String latitute = "";
				String longitute = "";
				List<Object[]> locationList = attenRepo.getUserLocation(req.getBatchId());
				for(Object[] row : locationList) {
					if (row != null && row.length >= 2) {
						latitute = row[0] != null ? row[0].toString() : "N/A";
						longitute = row[1] != null ? row[1].toString() : "N/A";
						System.out.println("latitute : " + latitute);
						System.out.println("longitute : " + longitute);
				    }
				}

				AttendanceEntity existInstance = attenRepo.getAttendanceInstance(req.getBatchId(),
						req.getCandidateId(), localDateTime);
				if (existInstance == null) {
					AttendanceEntity attenInstance = new AttendanceEntity();
					attenInstance.setBatchId(req.getBatchId());
					attenInstance.setBatchRegNo(req.getBatchRegNo());
					attenInstance.setCandidateId(req.getCandidateId());
					attenInstance.setAttendanceFlag("checkout");
					attenInstance.setAttendanceType("Online");
					attenInstance.setCheckIn(chekcin);
					attenInstance.setImeiNo(imeiNo);
					attenInstance.setOrgId(logvo.getOrgId());
					attenInstance.setHrId(Integer.parseInt(logvo.getHrId()));
					attenInstance.setEntityCode(logvo.getEntityCode());
					attenInstance.setAttendanceDate(localDateTime);
					attenInstance.setTotalHours(req.getTotalHours());
					attenInstance.setLatitute(latitute);
					attenInstance.setLongitute(longitute);
					attenInstance.setAddress(req.getAddress());
					attenInstance.setCreatedBy(logvo.getLoginId());
					attenInstance.setCreatedOn(currentTimestamp);
					attenRepo.save(attenInstance);

				} else {
					existInstance.setAttendanceFlag("checkout");
					existInstance.setAttendanceType("Online");
					existInstance.setCheckOut(checkout);
					existInstance.setTotalHours(req.getTotalHours());
					existInstance.setAddress(req.getAddress());
					existInstance.setImeiNo(imeiNo);
					existInstance.setUpdatedBy(logvo.getLoginId());
					existInstance.setUpdatedOn(currentTimestamp);
					attenRepo.save(existInstance);

				}
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc(HttpStatus.OK.name());

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}
	
	
	public Response<Map<String, Object>> getOngoingBatchFaculty(Request req, HttpServletRequest request,
			HttpServletResponse res){
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Response<Map<String, Object>> response = new Response<>();
		List<Map<String, Object>> wrappedList = new ArrayList<>();
		String appVersion = req.getAppVersion();
		try {

			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				List<Object[]> batchList = null;
				batchList = repo.getOngoingFacultyBatch(Integer.parseInt(logvo.getHrId()), req.getBatchId());
				if (batchList != null && batchList.size() != 0) {
					boolean isInstituteDetailsNotFound = batchList.stream().anyMatch(p -> {
						String latitude = (String) p[13];
						String longitude = (String) p[14];
						return (latitude == null || latitude.trim().isEmpty() || longitude == null
								|| longitude.trim().isEmpty());
					});

					if (isInstituteDetailsNotFound) {
						response.setResponseCode(HttpStatus.NOT_FOUND.value());
						response.setResponseDesc(
								"Attendance cannot be marked as training center details are incomplete.");
						return response; // Exit if condition is met
					}
					
					wrappedList = batchList.stream().map(p -> {
						Map<String, Object> map = new HashMap<String, Object>();
						String encAadhaarNo = (String)p[0];
						String adhaarNo = null;
						try {
							String decAadharNo = enc.decryptNew(encAadhaarNo);
							adhaarNo = enc.encrypt(decAadharNo);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						
						String checkin = p[9] != null ? (String) p[9] : "00:00:00";
						String checkout = p[10] != null ? (String) p[10] : "00:00:00";
						String[] checkinparts = checkin.split(" ");
				        String checkIntimePart = "";

				        if (checkinparts.length >= 2) {
				        	checkIntimePart = checkinparts[1]; // the second part is the time
				        }else {
				        	checkIntimePart = "00:00:00";
				        }
				        
				        String[] checkoutparts = checkout.split(" ");
				        String checkouttimePart = "";

				        if (checkoutparts.length >= 2) {
				        	checkouttimePart = checkoutparts[1]; // the second part is the time
				        }else {
				        	checkouttimePart = "00:00:00";
				        }
						
						map.put("aadhaarNo", adhaarNo);
						map.put("dob", p[1]);
						map.put("emailId", p[2]);
						map.put("gender", p[3]);
						map.put("loginId", p[4]);
						map.put("facultyName", p[5]);
						map.put("mobileNo", p[6]);
						map.put("batchId", p[7]);
						map.put("batchRegNo", p[8]);
						map.put("checkIn", checkIntimePart.trim());
						map.put("checkOut", checkouttimePart.trim());
						map.put("totalHours", p[11]);
						map.put("attendanceFlag", p[12]);
						map.put("latitude", p[13]);
						map.put("langitude", p[14]);
						map.put("radius", p[15]);
						return map;
					}).collect(Collectors.toList());
					response.setWrappedList(wrappedList);
					response.setResponseCode(HttpStatus.OK.value());
					response.setResponseDesc(HttpStatus.OK.name());
				}else{
					response.setResponseCode(MyConstants.dataCodeErr);
					response.setResponseDesc(MyConstants.dataNameErr);
				}
				

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}
	
	
	public Response<Map<String, Object>> insertFacultyAttandanceCheck(AttendanceBean req, HttpServletRequest request,
			HttpServletResponse res){
		LoginVo logvo = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Response<Map<String, Object>> response = new Response<>();
		Timestamp currentTimestamp = Timestamp.from(Instant.now());
		String appVersion = req.getAppVersion();
		String imeiNo = req.getImeiNo();
		try {

			boolean appStatusFlag = logrepo.appVersionStatus(appVersion);
			if (appStatusFlag) {
				String attendanceDate = "";
				boolean dateFlag = isValidDate(req.getAttandanceDate().trim(), "dd-MM-yyyy");
				if(dateFlag) {
					attendanceDate = req.getAttandanceDate().trim();
				}else {
					attendanceDate = formatDate(req.getAttandanceDate().trim());
				}
				
				DateTimeFormatter dtformatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				LocalDate localDateTime = LocalDate.parse(attendanceDate, dtformatter);

				String checkin = (localDateTime + " "+req.getCheckIn().trim());
				String checkout = (localDateTime + " "+req.getCheckOut().trim());
				String latitute = "";
				String longitute = "";
				List<Object[]> locationList = attenRepo.getUserLocation(req.getBatchId());
				for(Object[] row : locationList) {
					if (row != null && row.length >= 2) {
						latitute = row[0] != null ? row[0].toString() : "N/A";
						longitute = row[1] != null ? row[1].toString() : "N/A";
						System.out.println("latitute : " + latitute);
						System.out.println("longitute : " + longitute);
				    }
				}
				
				FacultyAttendanceEntity existInstance = repo.getFacultyAttendanceInstance(req.getBatchId(),
						req.getTrainerCode(), localDateTime);
				if (existInstance == null) {
					FacultyAttendanceEntity attenInstance = new FacultyAttendanceEntity();
					attenInstance.setBatchId(req.getBatchId());
					attenInstance.setBatchRegNo(req.getBatchRegNo());
					attenInstance.setTrainerCode(req.getTrainerCode());
					attenInstance.setAttendanceFlag("checkout");
					attenInstance.setAttendanceType("Online");
					attenInstance.setCheckIn(checkin);
					attenInstance.setImeiNo(imeiNo);
					attenInstance.setOrgId(logvo.getOrgId());
					attenInstance.setHrId(Integer.parseInt(logvo.getHrId()));
					attenInstance.setEntityCode(logvo.getEntityCode());
					attenInstance.setAttendanceDate(localDateTime);
					attenInstance.setLatitute(latitute);
					attenInstance.setLongitute(longitute);
					attenInstance.setAddress(req.getAddress());
					attenInstance.setCreatedBy(logvo.getLoginId());
					attenInstance.setCreatedOn(currentTimestamp);
					trainerRepo.save(attenInstance);

				} else {
					existInstance.setAttendanceFlag("checkout");
					existInstance.setAttendanceType("Online");
					existInstance.setCheckOut(checkout);
					existInstance.setTotalHours(req.getTotalHours());
					existInstance.setUpdatedBy(logvo.getLoginId());
					existInstance.setUpdatedOn(currentTimestamp);
					trainerRepo.save(existInstance);
				}
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc(HttpStatus.OK.name());

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}

}
