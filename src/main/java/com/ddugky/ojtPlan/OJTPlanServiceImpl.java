package com.ddugky.ojtPlan;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.ddugky.SecurtiyConfig.JwtHelper.HandledException;
import com.ddugky.SecurtiyConfig.JwtHelper.LoginVo;
import com.ddugky.helper.MyConstants;
import com.ddugky.helper.Request;
import com.ddugky.helper.Response;
import com.ddugky.login.LoginRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class OJTPlanServiceImpl implements OJTPlanService {

	@Autowired
	OJTPlanRepository ojtPlanRepository;

	@Autowired
	OJTPlanConfirmationRepository ojtPlanConfirmationRepository;

	@Autowired
	OJTPlanCompletionRepository ojtPlanCompletionRepository;

	@Autowired
	OJTPlanVerificationRepository ojtPlanVerificationRepository;

	@Autowired
	LoginRepository logrepo;

	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	// private Date dateAfterAddingMonths;

	@Override
	public Response<Map<String, Object>> getSanctionOrderList() {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {

			LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = ojtPlanRepository.getSanctionOrderList(auth.getOrgId());

			if (list != null) {
				wrappedList = list.stream().map(obj -> {

					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("sanctionOrderId", obj[0]);
					map.put("projectId", obj[1]);
					map.put("stateName", obj[2]);
					map.put("stateCode", obj[3]);
					map.put("ojt", obj[4]);
					map.put("sanctionOrderDate", obj[5]);
					map.put("piaName", obj[6]);
					return map;

				}).collect(Collectors.toList());
			}
			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}

	}

	public Response<Map<String, Object>> getSanctionOrderData(String sanctionOrder) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {

			// LoginVo auth = (LoginVo)
			// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = ojtPlanRepository.getSanctionOrderData(sanctionOrder);

			if (list != null) {
				wrappedList = list.stream().map(obj -> {

					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("sanctionOrderId", obj[0]);
					map.put("projectId", obj[1]);
					map.put("stateName", obj[2]);
					map.put("stateCode", obj[3]);
					map.put("ojt", obj[4]);
					map.put("sanctionOrderDate", obj[5]);
					map.put("piaName", obj[6]);
					return map;

				}).collect(Collectors.toList());
			}
			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}

	}

	@Override
	public Response<Map<String, Object>> getNatureOfTraining() {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> statelist = ojtPlanRepository.getNatureOfTraining();
			if (statelist != null && statelist.size() != 0) {
				wrappedList = statelist.stream().map(c -> {
					Map<String, Object> map = new HashMap<String, Object>();
					map.put("id", c[0]);
					map.put("natureOfTraining", c[1]);
					return map;
				}).collect(Collectors.toList());
			}
			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getBatchList(String sanctionOrder) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getBatchList(sanctionOrder);

			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();

					map.put("batchId", obj[0]);
					map.put("trainingCenterId", obj[1]);
					map.put("batchStartDate", obj[2]);
					map.put("batchEndDate", obj[3]);
					map.put("ojtStartDate", obj[4]);
					map.put("ojtEndDate", obj[5]);
					map.put("noOfCandidatesInBatch", obj[6]);
					map.put("classDurationPerDayHour", obj[8]);
					map.put("sanctionOrder", obj[9]);
					map.put("batchRegNo", obj[10]);
					map.put("trainingCentreName", obj[11]);
					map.put("trainingCentreDistrict", obj[12]);
					map.put("batchFreeezeDate", obj[13]);

					if (obj[4] != null && obj[5] != null) {
						LocalDate ojtStart = ((java.sql.Date) obj[4]).toLocalDate();
						LocalDate ojtEnd = ((java.sql.Date) obj[5]).toLocalDate();
						long ojtDays = ChronoUnit.DAYS.between(ojtStart, ojtEnd) + 1; // +1 to include both start and
																						// end days
						map.put("totalOjtDurationInHour", ojtDays);
					} else {
						map.put("totalOjtDurationInHour", null);
					}

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getEmployerList() {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			List<Object[]> list = ojtPlanRepository.getEmployerList(auth.getOrgId());
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("id", obj[0]);
					map.put("employerName", obj[1]);
					map.put("contactNo", obj[2]);
					map.put("employerAddress", obj[3]);
					map.put("department", "");
					map.put("supervisorName", "");

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getWorkplaceList(String id) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getWorkplace(id);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("id", obj[0]);
					map.put("workPlaceName", obj[1]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Transactional
	public Response<Map<String, Object>> saveOjtPlan(OJTPlanRequest ojtRequest) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Date date = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Map<String, Object> map = new HashMap<String, Object>();

		try {

			OjtPlanDdugkyEntity entity = new OjtPlanDdugkyEntity();

			entity.setBatchId(ojtRequest.getBatchId());
			entity.setBatchSize(ojtRequest.getBatchSize());
			entity.setNoOfCandidatesForOjt(ojtRequest.getNoOfCandidatesForOjt());
			;
			entity.setEmployerId(ojtRequest.getEmployerId());
			entity.setWorkplaceId(ojtRequest.getWorkPlaceId());
			entity.setTrainingCenterId(ojtRequest.getTrainingCenterId());
			entity.setNatureOfOjt(ojtRequest.getNatureOfOjt());
			entity.setSanctionOrderDate(ojtRequest.getSanctionOrderDate());
			entity.setPiaName(ojtRequest.getPiaName());
			entity.setNoOfCandidates(ojtRequest.getNoOfCandidates());
			entity.setSanctionOrder(ojtRequest.getSanctionOrder());
			entity.setStipend(ojtRequest.getStipend());
			entity.setTotalOjtDurationInHour(ojtRequest.getTotalOjtDurationInHours());
			entity.setStateCode(ojtRequest.getStateCode());
			entity.setCreatedBy(auth.getLoginId());
			entity.setEntityCode(auth.getEntityCode());
			entity.setHrId(auth.getHrId());
			entity.setOrgId(auth.getOrgId());

			if ((ojtRequest.getBatchOjtStartDate() != null) && !(ojtRequest.getBatchOjtStartDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getBatchOjtStartDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}

				entity.setBatchOjtStartDate(date);
			}

			if ((ojtRequest.getBatchOjtEndDate() != null) && !(ojtRequest.getBatchOjtEndDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getBatchOjtEndDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}

				entity.setBatchOjtEndDate(date);
			}
			entity.setDepartment(ojtRequest.getDepartment());
			entity.setSupervisorName(ojtRequest.getSupervisorName());
			entity.setStatus("Y");

			// entity
			ojtPlanRepository.save(entity);

			wrappedList.add(map);
			response.setWrappedList(wrappedList);
			response.setResponseDesc("Saved Successfully.....");
			response.setResponseCode(HttpStatus.OK.value());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getOjtPlanList(Long batchId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		// LoginVo auth = (LoginVo)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			List<Object[]> ojtPlanList = ojtPlanRepository.getOjtPlanList(batchId);
			Integer remainingCandidates = ojtPlanRepository.getRemainingCandidates(batchId);

			if (ojtPlanList != null && ojtPlanList.size() != 0) {
				wrappedList = ojtPlanList.stream().map(c -> {
					Map<String, Object> map = new HashMap<String, Object>();
					map.put("ojtPlanId", c[0]);
					map.put("batchId", c[1]);
					map.put("batchRegNo", c[2]);
					map.put("employerId", c[3]);
					map.put("employerName", c[4]);
					map.put("employerAddress", c[5]);
					map.put("department", c[6]);
					map.put("supervisorName", "");
					map.put("natureOfOjt", c[7]);
					map.put("natureOfTrainingName", c[8]);
					map.put("totalOjtDuration", c[9]);
					map.put("stipend", c[10]);
					map.put("noOfCandidates", c[11]);
					map.put("sanctionOrder", c[12]);
					map.put("stateCode", c[13]);
					map.put("stateName", c[14]);

					map.put("remainingCandidateForOjt", remainingCandidates);

					return map;
				}).collect(Collectors.toList());
			}
			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getOjtPlanListById(Long ojtPlanId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		// LoginVo auth = (LoginVo)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			List<Object[]> ojtPlanList = ojtPlanRepository.getOjtPlanListById(ojtPlanId);
			if (ojtPlanList != null && ojtPlanList.size() != 0) {
				wrappedList = ojtPlanList.stream().map(c -> {
					Map<String, Object> map = new HashMap<String, Object>();
					map.put("ojtPlanId", c[0]);
					map.put("batchId", c[1]);
					map.put("batchRegNo", c[2]);
					map.put("employerId", c[3]);
					map.put("employerName", c[4]);
					map.put("employerAddress", c[5]);
					map.put("department", c[6]);
					map.put("supervisorName", "");
					map.put("natureOfOjt", c[7]);
					map.put("natureOfTrainingName", c[8]);
					map.put("totalOjtDurationInHours", c[9]);
					map.put("stipend", c[10]);
					map.put("noOfCandidates", c[11]);
					map.put("sanctionOrder", c[12]);
					map.put("stateCode", c[13]);
					map.put("stateName", c[14]);

					map.put("sanctionOrderDate", c[15]);
					map.put("piaName", c[16]);
					map.put("workPlaceId", c[17]);
					map.put("department", c[18]);
					map.put("supervisorName", c[19]);
					map.put("batchOjtStartDate", c[20]);
					map.put("batchOjtEndDate", c[21]);

					return map;
				}).collect(Collectors.toList());
			}
			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getBatchDetailsById(Long batchId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getBatchDetailsById(batchId);

			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("batchId", obj[0]);
					map.put("trainingCenterId", obj[1]);
					map.put("batchStartDate", obj[2]);
					map.put("batchExpectedEndDate", obj[3]);
					map.put("batchFreeezeDate", obj[4]);
					map.put("batchSize", obj[5]);
					map.put("classDurationPerDayHour", obj[6]);
					map.put("ojtStartDate", obj[7]);
					map.put("ojtEndDate", obj[8]);
					map.put("noOfCandidatesForOjt", obj[9]);
					// map.put("remainingCandidateForOjt", obj[10]);
					// map.put("totalOjtDurationInHour", obj[10]);
					map.put("sanctionOrder", obj[10]);
//		                map.put("piaCode", obj[13]);
//		                map.put("hrId", obj[14]);
//		                map.put("orgId", obj[15]);
//		                map.put("entityCode", obj[16]);
//		                map.put("createdOn", obj[17]);
//		                map.put("createdBy", obj[18]);
//		                map.put("updatedOn", obj[19]);
//		                map.put("updatedBy", obj[20]);
//		                map.put("status", obj[21]);
					map.put("batchRegNo", obj[11]);
					map.put("trainingCentreName", obj[12]);
					map.put("trainingCentreDistrict", obj[13]);

					if (obj[7] != null && obj[8] != null) {
						LocalDate ojtStart = ((java.sql.Date) obj[7]).toLocalDate();
						LocalDate ojtEnd = ((java.sql.Date) obj[8]).toLocalDate();
						long ojtDays = ChronoUnit.DAYS.between(ojtStart, ojtEnd) + 1; // +1 to include both start and
																						// end days
						map.put("totalOjtDurationInDays", ojtDays);
					} else {
						map.put("totalOjtDurationInDays", null);
					}
					map.put("totalOjtDurationInHours", obj[14]);
					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getEmployerListById(Long employerId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getEmployerListById(employerId);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("id", obj[0]);
					map.put("employerName", obj[1]);
					map.put("contactNo", obj[2]);
					map.put("employerAddress", obj[3]);
					map.put("department", obj[4]);
					map.put("supervisorName", "");

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Transactional
	public Response<Map<String, Object>> updateOjtPlan(OJTPlanRequest ojtRequest) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Date date = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Map<String, Object> map = new HashMap<String, Object>();
		try {
			OjtPlanDdugkyEntity entity = ojtPlanRepository.findOjtPlanById(ojtRequest.getOjtPlanId());

			entity.setBatchId(ojtRequest.getBatchId());
			entity.setEmployerId(ojtRequest.getEmployerId());
			entity.setNatureOfOjt(ojtRequest.getNatureOfOjt());
			entity.setWorkplaceId(ojtRequest.getWorkPlaceId());
			// entity.setNoOfCandidates(ojtRequest.getNoOfCandidates());
			entity.setSanctionOrderDate(ojtRequest.getSanctionOrderDate());
			entity.setPiaName(ojtRequest.getPiaName());
			entity.setSanctionOrder(ojtRequest.getSanctionOrder());
			entity.setStipend(ojtRequest.getStipend());
			entity.setTotalOjtDurationInHour(ojtRequest.getTotalOjtDurationInHours());
			entity.setUpdatedBy(auth.getLoginId());
			entity.setUpdatedOn(new Date());
			entity.setEntityCode(auth.getEntityCode());
			entity.setHrId(auth.getHrId());
			entity.setOrgId(auth.getOrgId());
			entity.setDepartment(ojtRequest.getDepartment());
			entity.setSupervisorName(ojtRequest.getSupervisorName());
			entity.setStatus("Y");
			if ((ojtRequest.getBatchOjtStartDate() != null) && !(ojtRequest.getBatchOjtStartDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getBatchOjtStartDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}

				entity.setBatchOjtStartDate(date);
			}

			if ((ojtRequest.getBatchOjtEndDate() != null) && !(ojtRequest.getBatchOjtEndDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getBatchOjtEndDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}

				entity.setBatchOjtEndDate(date);
			}

			// entity
			ojtPlanRepository.save(entity);

			wrappedList.add(map);
			response.setWrappedList(wrappedList);
			response.setResponseDesc("Saved Successfully.....");
			response.setResponseCode(HttpStatus.OK.value());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Long findTotalBatchSizeByBatchId(Integer batchId) {
		Long batchSize = ojtPlanRepository.findTotalBatchSizeByBatchId(batchId);
		return batchSize;

	}

	@Override
	public Long findTotalCandidate(Long batchId) {
		Long totalCandidate = ojtPlanRepository.findTotalCandidateByBatchId(batchId);
		return totalCandidate;

	}

	// ********************************************************************
	@Override
	public Response<Map<String, Object>> getOjtSanctionOrderList() {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {

			LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = ojtPlanRepository.getOjtSanctionOrderList(auth.getOrgId());

			if (list != null) {
				wrappedList = list.stream().map(obj -> {

					Map<String, Object> map = new LinkedHashMap<String, Object>();
					map.put("sanctionOrderId", obj[0]);
//					map.put("projectId", obj[1]);					
//					map.put("stateName", obj[2]);	
//					map.put("stateCode", obj[3]);	
//					map.put("ojt", obj[4]);	
//					map.put("sanctionOrderDate", obj[5]);	
//					map.put("piaName", obj[6]);	
					return map;

				}).collect(Collectors.toList());
			}
			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}

	}

	@Override
	public Response<Map<String, Object>> getCandidateList(Long batchId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getCandidateList(batchId);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("candidateId", obj[0]);
					map.put("candidateName", obj[1]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getCandidateDetails(String candidateId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getCandidateDetails(candidateId);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("candidateName", obj[0]);
					map.put("dob", obj[1]);
					map.put("mobile", obj[2]);
					map.put("gender", obj[3]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getOjtConfirmationList(String sanctionOrder, Long trainingCenterId,
			Long batchId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			List<Object[]> list = ojtPlanRepository.getOjtConfirmationList(sanctionOrder, trainingCenterId, batchId,
					auth.getOrgId());
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("ojtPlanId", obj[0]);
					map.put("trainingCenterId", obj[1]);
					map.put("trainingCenterName", obj[2]);
					map.put("batchId", obj[3]);
					map.put("batchRegNo", obj[4]);
					map.put("batchSize", obj[5]);
					map.put("noOfCandidateEnrolledInBatch", obj[6]);
					map.put("batchStartDate", obj[7]);
					map.put("batchEndDate", obj[8]);
					map.put("piaName", obj[9]);
					map.put("sanctionOrder", obj[10]);
					map.put("sanctioOrderDate", obj[11]);
					map.put("employerId", obj[12]);
					map.put("employerName", obj[13]);
					map.put("noOfCandidateForOjt", obj[14]);
					map.put("stateCode", obj[15]);
					map.put("stateName", obj[16]);
					map.put("batchOjtStartDate", obj[17]);
					map.put("batchOjtEndDate", obj[18]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getOjtConfirmationDataById(Long ojtPlanId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getOjtConfirmationDataById(ojtPlanId);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("ojtPlanId", obj[0]);
					map.put("trainingCenterId", obj[1]);
					map.put("trainingCenterName", obj[2]);
					map.put("batchId", obj[3]);
					map.put("batchRegNo", obj[4]);
					map.put("batchSize", obj[5]);
					map.put("noOfCandidateEnrolledInBatch", obj[6]);
					map.put("batchStartDate", obj[7]);
					map.put("batchEndDate", obj[8]);
					map.put("piaName", obj[9]);
					map.put("sanctionOrder", obj[10]);
					map.put("sanctioOrderDate", obj[11]);
					map.put("employerId", obj[12]);
					map.put("employerName", obj[13]);
					map.put("stipend", obj[14]);
					map.put("stateCode", obj[15]);
					map.put("stateName", obj[16]);
					map.put("workPlaceName", obj[17]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Transactional
	public Response<Map<String, Object>> saveCandidateOjtConfirmation(OJTPlanRequest ojtRequest) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Date date = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Map<String, Object> map = new HashMap<String, Object>();
		try {

			OjtPlanConfirmationDdugkyEntity entity = new OjtPlanConfirmationDdugkyEntity();

			entity.setOjtPlanId(ojtRequest.getOjtPlanId());
			entity.setBatchId(ojtRequest.getBatchId());
			entity.setEmployerId(ojtRequest.getEmployerId());
			entity.setCandidateId(ojtRequest.getCandidateId());
			entity.setStipend(ojtRequest.getStipend());
			entity.setSanctionOrder(ojtRequest.getSanctionOrder());

			if ((ojtRequest.getDateOfAcceptance() != null) && !(ojtRequest.getDateOfAcceptance().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getDateOfAcceptance());
				} catch (ParseException e) {

					e.printStackTrace();
				}

				entity.setDateOfAcceptance(date);
			}

			if ((ojtRequest.getOjtConfirmationDate() != null) && !(ojtRequest.getOjtConfirmationDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getOjtConfirmationDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}
				System.out.println(date);
				entity.setOjtConfirmationDate(date);
			}

			entity.setStateCode(ojtRequest.getStateCode());
			entity.setCreatedBy(auth.getLoginId());
			entity.setEntityCode(auth.getEntityCode());
			entity.setHrId(auth.getHrId());
			entity.setOrgId(auth.getOrgId());
			entity.setStatus("Y");
			/*
			 * if (ojtRequest.getOjtLetterFile() != null) {
			 * entity.setOjtLetterFileName("_attach"); } OjtPlanConfirmationDdugkyEntity
			 * saveOjtPlanConfirmationDdugkyEntity = ojtPlanConfirmationRepository
			 * .save(entity);
			 * 
			 * if (ojtRequest.getOjtLetterFile() != null) { try {
			 * 
			 * MultipartFile file = ojtRequest.getOjtLetterFile(); File folder = new
			 * File(LIVE_SERVER_PATH + "OJT/OJT_CONFIRMATION"); if (!folder.exists()) {
			 * folder.mkdirs(); } file.transferTo(new File(LIVE_SERVER_PATH + File.separator
			 * + "OJT" + File.separator + "OJT_CONFIRMATION" + File.separator +
			 * saveOjtPlanConfirmationDdugkyEntity.getOjtPlanConfirmationId() +
			 * "_attach.pdf"));
			 * 
			 * } catch (IOException e) {
			 * 
			 * e.printStackTrace(); throw new
			 * HandledException(HttpStatus.UNPROCESSABLE_ENTITY, e.getMessage()); } }
			 */

			wrappedList.add(map);
			response.setWrappedList(wrappedList);
			response.setResponseDesc("Saved Successfully.....");
			response.setResponseCode(HttpStatus.OK.value());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getSaveOjtConfirmationList() {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getSaveOjtConfirmationList();
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("ojtPlanConfirmationId", obj[0]);
					map.put("ojtPlanId", obj[1]);
					map.put("batchId", obj[2]);
					map.put("batchRegNo", obj[3]);
					map.put("candidateId", obj[4]);
					map.put("candidateName", obj[5]);
					map.put("employerId", obj[6]);
					map.put("employerName", obj[7]);
					map.put("ojtLetterFileName", obj[8]);
					map.put("ojtConfirmationDate", obj[9]);
					map.put("dateOfAcceptance", obj[10]);
					map.put("sanctionOrder", obj[11]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> deleteOjtPlanConfirmationById(Long ojtPlanConfirmationId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();

		try {

			ojtPlanConfirmationRepository.deleteOjtPlanConfirmationById(ojtPlanConfirmationId);
			// instituteInfraInfoRepository.deleteInsituteInfra(instituteId);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getTrainingCenterList(String sanctionOrder) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getTrainingCenterList(sanctionOrder);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("trainingCenterId", obj[0]);
					map.put("trainingCenterName", obj[1]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getBatchDetailsByTrainingCenter(Integer trainingCenterId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getBatchDetailsByTrainingCenter(trainingCenterId);

			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();

					map.put("batchId", obj[0]);
					map.put("batchRegNo", obj[1]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getOJTConfirmationList(String sanctionOrder, Integer trainingCenterId,
			Integer batchId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getOJTConfirmationList(sanctionOrder, batchId);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("ojtPlanConfirmationId", obj[0]);
					map.put("ojtPlanId", obj[1]);
					map.put("batchId", obj[2]);
					map.put("batchRegNo", obj[3]);
					map.put("candidateId", obj[4]);
					map.put("candidateName", obj[5]);
					map.put("employerId", obj[6]);
					map.put("employerName", obj[7]);
					map.put("ojtLetterFileName", obj[8]);
					map.put("ojtConfirmationDate", obj[9]);
					map.put("dateOfAcceptance", obj[10]);
					map.put("sanctionOrder", obj[11]);
					map.put("batchOjtStartDate", obj[12]);
					map.put("batchOjtEndDate", obj[13]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getOJTConfirmationListById(Long ojtConfirmationId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getOJTConfirmationListById(ojtConfirmationId);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("ojtPlanConfirmationId", obj[0]);
					map.put("ojtPlanId", obj[1]);
					map.put("batchId", obj[2]);
					map.put("batchRegNo", obj[3]);
					map.put("candidateId", obj[4]);
					map.put("candidateName", obj[5]);
					map.put("employerId", obj[6]);
					map.put("employerName", obj[7]);
					map.put("ojtLetterFileName", obj[8]);
					map.put("ojtConfirmationDate", obj[9]);
					map.put("dateOfAcceptance", obj[10]);
					map.put("sanctionOrder", obj[11]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Transactional
	public Response<Map<String, Object>> saveCandidateOjtCompletion(OJTPlanRequest ojtRequest) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Date date = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Map<String, Object> map = new HashMap<String, Object>();
		try {

			OjtPlanCompletionDdugkyEntity entity = new OjtPlanCompletionDdugkyEntity();

			entity.setOjtPlanId(ojtRequest.getOjtPlanId());
			entity.setOjtPlanConfirmationId(ojtRequest.getOjtPlanConfirmationId());
			entity.setBatchId(ojtRequest.getBatchId());
			entity.setEmployerId(ojtRequest.getEmployerId());
			entity.setCandidateId(ojtRequest.getCandidateId());
			entity.setTrainingCenterId(ojtRequest.getTrainingCenterId());
			entity.setSanctionOrder(ojtRequest.getSanctionOrder());

			if ((ojtRequest.getOjtStartDate() != null) && !(ojtRequest.getOjtStartDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getOjtStartDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}

				entity.setOjtStartDate(date);
			}

			if ((ojtRequest.getOjtEndDate() != null) && !(ojtRequest.getOjtEndDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getOjtEndDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}
				System.out.println(date);
				entity.setOjtEndDate(date);
			}

			if ((ojtRequest.getOjtCertificateIssueDate() != null)
					&& !(ojtRequest.getOjtCertificateIssueDate().isBlank())) {

				try {
					date = formatter.parse(ojtRequest.getOjtCertificateIssueDate());
				} catch (ParseException e) {

					e.printStackTrace();
				}
				System.out.println(date);
				entity.setOjtCertificateIssueDate(date);
			}

			entity.setStateCode(ojtRequest.getStateCode());
			entity.setCreatedBy(auth.getLoginId());
			entity.setEntityCode(auth.getEntityCode());
			entity.setHrId(auth.getHrId());
			entity.setOrgId(auth.getOrgId());
			entity.setStatus("Y");
			/*
			 * if (ojtRequest.getOjtCompletionCertificateFile() != null) {
			 * entity.setOjtCompletionCertificateFileName("_attach"); }
			 * OjtPlanCompletionDdugkyEntity saveOjtPlanCompletionDdugkyEntity =
			 * ojtPlanCompletionRepository.save(entity); if
			 * (ojtRequest.getOjtCompletionCertificateFile() != null) { try { MultipartFile
			 * file = ojtRequest.getOjtCompletionCertificateFile();
			 * 
			 * File folder = new File(LIVE_SERVER_PATH + "OJT/OJT_COMPLETION"); if
			 * (!folder.exists()) { folder.mkdirs(); }
			 * 
			 * file.transferTo(new File(LIVE_SERVER_PATH + File.separator + "OJT" +
			 * File.separator + "OJT_COMPLETION" + File.separator +
			 * saveOjtPlanCompletionDdugkyEntity.getOjtPlanCompletionId() + "_attach.pdf"));
			 * 
			 * } catch (IOException e) { throw new
			 * HandledException(HttpStatus.UNPROCESSABLE_ENTITY, e.getMessage()); } }
			 */

//			if(ojtRequest.getOjtCompletionCertificateFile()!=null) {
//			try {
//
//				 MultipartFile file =ojtRequest.getOjtLetterFile();
//				 File folder = new File(LIVE_SERVER_PATH+"OJT/OJT_COMPLETION");
//					if (!folder.exists()) {
//						folder.mkdirs();	
//					}
//					 file.transferTo(new File(LIVE_SERVER_PATH+ File.separator+"OJT"+File.separator+"OJT_COMPLETION"+File.separator+ saveOjtPlanCompletionDdugkyEntity.getOjtPlanCompletionId()+ "_attach.pdf"));						
//
//			
//					
//				 } catch (IOException e) {
//
//				 e.printStackTrace();
//				 throw new HandledException(HttpStatus.UNPROCESSABLE_ENTITY,  e.getMessage());
//				 }
//			}
//       
			wrappedList.add(map);
			response.setWrappedList(wrappedList);
			response.setResponseDesc("Saved Successfully.....");
			response.setResponseCode(HttpStatus.OK.value());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getBatchListByTrainingCenter(Long trainingCenterId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getBatchListByTrainingCenterId(trainingCenterId);

			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();

					map.put("batchId", obj[0]);
					// map.put("trainingCenterId", obj[1]);
					// map.put("batchStartDate", obj[2]);
					// map.put("batchEndDate", obj[3]);
					// map.put("ojtStartDate", obj[4]);
					// map.put("ojtEndDate", obj[5]);
					// map.put("noOfCandidatesInBatch", obj[6]);
					// map.put("classDurationPerDayHour", obj[8]);
					// map.put("sanctionOrder", obj[9]);
					map.put("batchRegNo", obj[10]);
					// map.put("trainingCentreName", obj[11]);
					// map.put("trainingCentreDistrict", obj[12]);
					// map.put("batchFreeezeDate", obj[13]);

//		                if (obj[4] != null && obj[5] != null) {
//		                    LocalDate ojtStart = ((java.sql.Date) obj[4]).toLocalDate();
//		                    LocalDate ojtEnd = ((java.sql.Date) obj[5]).toLocalDate();
//		                    long ojtDays = ChronoUnit.DAYS.between(ojtStart, ojtEnd) + 1; 
//		                    map.put("totalOjtDurationInHour", ojtDays);
//		                } else {
//		                    map.put("totalOjtDurationInHour", null);
//		                }

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getBatchListForOjtConfirmationByTrainingCenterId(Long trainingCenterId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getBatchListForOjtConfirmationByTrainingCenterId(trainingCenterId);

			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();

					map.put("batchId", obj[0]);

					map.put("batchRegNo", obj[10]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getBatchListForOjtCompletionByTrainingCenterId(Long trainingCenterId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getBatchListForOjtCompletionByTrainingCenterId(trainingCenterId);

			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();

					map.put("batchId", obj[0]);

					map.put("batchRegNo", obj[10]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getCandidateListForOjtVerification(Long batchId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanVerificationRepository.getCandidateListForOjtVerification(batchId);
			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("candidateId", obj[0]);
					map.put("candidateName", obj[1]);
					map.put("ojtPlanCompletionId", obj[2]);
					map.put("ojtPlanConfirmationId", obj[3]);
					map.put("ojtPlanId", obj[4]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public Response<Map<String, Object>> getOjtPlanVerificationData(Long batchId) {

		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();

		List<Object[]> list = null;
		try {

			LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			list = ojtPlanVerificationRepository.getOjtPlanVerificationData(auth.getOrgId(), batchId);

			if (list != null) {
				wrappedList = list.stream().map(obj -> {

					Map<String, Object> map = new LinkedHashMap<String, Object>();

					map.put("sanctionOrder", obj[0]);
					map.put("trainingCenterId", obj[1]);
					map.put("batchId", obj[2]);
					map.put("candidateId", obj[3]);
					map.put("isDailyAttendanceRecorded", obj[4]);
					map.put("isOjtConductedSameDomain", obj[5]);
					map.put("isOjtConductedAclp", obj[6]);
					map.put("isCandidateAvailable", obj[7]);
					map.put("candidateName", obj[8]);
					map.put("dateOfBirth", obj[9]);
					map.put("gender", obj[10]);
					map.put("trainingCenterName", obj[11]);
					map.put("batchRegNo", obj[12]);
					map.put("tradeCodeId", obj[13]);
					map.put("tradeName", obj[14]);

					return map;

				}).collect(Collectors.toList());
			}
			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}

	}

	@Override
	public Response<Map<String, Object>> getBatchListForOjtVerificationByTrainingCenter(Long trainingCenterId) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			List<Object[]> list = ojtPlanRepository.getBatchListForOjtVerificationByTrainingCenter(trainingCenterId);

			if (list != null && !list.isEmpty()) {
				wrappedList = list.stream().map(obj -> {
					Map<String, Object> map = new LinkedHashMap<>();

					map.put("batchId", obj[0]);

					map.put("batchRegNo", obj[10]);

					return map;
				}).collect(Collectors.toList());
			}

			response.setWrappedList(wrappedList);
			response.setResponseCode(HttpStatus.OK.value());
			response.setResponseDesc(HttpStatus.OK.name());

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCompOjtSanctionOrder(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {

				List<Object[]> list = ojtPlanRepository.getCompOjtSanctionOrderList(auth.getOrgId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {
						Map<String, Object> map = new LinkedHashMap<>();
						map.put("sanctionOrder", obj[0]);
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
		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCompOjtTrainingCenter(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				List<Object[]> list = ojtPlanRepository.getCompOjtTrainingCenterList(auth.getOrgId(),
						req.getSanctionOrder());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {
						Map<String, Object> map = new LinkedHashMap<>();
						map.put("trainingCenterId", obj[0]);
						map.put("trainingCenterName", obj[1]);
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

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCompOjtBatchList(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				List<Object[]> list = ojtPlanRepository.getCompOjtBatchList(auth.getOrgId(), req.getTrainingCenterId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {
						Map<String, Object> map = new LinkedHashMap<>();
						map.put("batchId", obj[0]);
						map.put("batchName", obj[1]);
						map.put("ojt", obj[2]);
						map.put("batchRegNo", obj[3]);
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

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCompleteOjtListByBatchId(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				List<Object[]> list = ojtPlanRepository.getCompleteOjtListByBatchId(req.getBatchId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {
						Map<String, Object> map = new LinkedHashMap<>();
						map.put("employerId", obj[0]);
						map.put("employerName", obj[1]);
						map.put("numberOfCandidate", obj[2]);
						map.put("ojtplanId", obj[3]);
						map.put("ojtVerificationCompleted", obj[4]);
						map.put("ojtVerificationPending", obj[5]);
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

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCandidateListByOjt(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				List<Object[]> list = ojtPlanRepository.getCandidateListByOjtId(req.getOjtId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {
						Map<String, Object> map = new LinkedHashMap<>();
						map.put("candidateId", obj[0]);
						map.put("candidateName", obj[1]);
						map.put("verificationDate", obj[2] != null ? obj[2] : "NA");
						map.put("verificationStatus", obj[3] != null ? obj[3] : "NA");
						map.put("ojtPlanId", obj[4]);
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

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	public Response<Map<String, Object>> getCompleteOjtByBatchId(Request req, HttpServletRequest request,
			HttpServletResponse res) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		List<Map<String, Object>> wrappedList = new ArrayList<Map<String, Object>>();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				List<Object[]> list = ojtPlanRepository.getCompleteOjtByBatchId(req.getCandidateId());

				if (list != null && !list.isEmpty()) {
					wrappedList = list.stream().map(obj -> {
						Map<String, Object> map = new LinkedHashMap<>();
						String imagePath = null;
						String filePath;
						String stateName = (String) obj[25];
						long attachmentId = (Long) obj[30];
						String adhaarImage = (String) obj[29];

						// String photoPath = "/docs/FileFolder/KAUSHAL_PANJEE/aadhar/" + stateName;
						String photoPath = "/docs/FileFolderDemo/KAUSHAL_PANJEE/aadhar/" + stateName;
						// String photoPath = "E:/UploadKP/FileFolderDemo/KAUSHAL_PANJEE/aadhar/" +
						// stateName;

						filePath = photoPath + File.separator + attachmentId + adhaarImage;
						imagePath = MyConstants.getImageAsBase64(filePath);

						map.put("candidateId", obj[0]);
						map.put("ojtStartDate", obj[1]);
						map.put("ojtEndDate", obj[2]);
						map.put("batchStartDate", obj[3]);
						map.put("batchEndDate", obj[4]);
						map.put("rollNo", obj[5]);
						map.put("trainingCenterName", obj[6]);
						map.put("piaName", obj[7]);
						map.put("fatherName", obj[8]);
						map.put("districtName", obj[9]);
						map.put("status", obj[10]);
						map.put("workplaceName", obj[11]);
						map.put("employeersName", obj[12]);
						map.put("candidateName", obj[13]);
						map.put("trainingCenterId", obj[14]);
						map.put("piaCode", obj[15]);
						map.put("workplaceId", obj[16]);
						map.put("employeersId", obj[17]);
						map.put("districtCode", obj[18]);
						map.put("ojtPlanId", obj[19]);
						map.put("sanctionOrder", obj[20]);
						map.put("latitude", obj[21]);
						map.put("longitude", obj[22]);
						map.put("radius", obj[23]);
						map.put("stipend", obj[24]);
						map.put("lodgingFacility", obj[26]);
						map.put("foodFacility", obj[27]);
						map.put("mobileNo", obj[28]);
						map.put("candidateImage", imagePath);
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

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Transactional
	public Response<Map<String, Object>> saveCandidateOjtVerification(OJTPlanRequest ojtRequest) {
		Response<Map<String, Object>> response = new Response<Map<String, Object>>();
		LoginVo auth = (LoginVo) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(ojtRequest.getAppVersion());
			if (appStatusFlag) {

				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
				LocalDate trainingStartDate = LocalDate.parse(ojtRequest.getTrainingStartDate(), formatter);
				LocalDate trainingEndDate = LocalDate.parse(ojtRequest.getTrainingEndDate(), formatter);
				LocalDate ojtStartDate = LocalDate.parse(ojtRequest.getOjtStartDate(), formatter);
				LocalDate ojtEndDate = LocalDate.parse(ojtRequest.getOjtEndDate(), formatter);
				LocalDate verificationDate = LocalDate.parse(ojtRequest.getVerificationDate(), formatter);

				MultipartFile file = ojtRequest.getVerificationVideo();

				if (file == null || file.isEmpty()) {
					throw new RuntimeException("Video file is required");
				}

				if (!file.getContentType().startsWith("video/")) {
					throw new RuntimeException("Invalid video type");
				}

				OjtPlanVerificationDdugkyEntity object = ojtPlanVerificationRepository
						.getOjtVerificationInstance(ojtRequest.getOjtPlanId(), ojtRequest.getCandidateId());
				if (object == null) {
					OjtPlanVerificationDdugkyEntity entity = new OjtPlanVerificationDdugkyEntity();

					entity.setOjtPlanId(ojtRequest.getOjtPlanId());
					entity.setSanctionOrder(ojtRequest.getSanctionOrder());
					entity.setPiaCode(ojtRequest.getPiaCode());
					entity.setTrainingCenterId(ojtRequest.getTrainingCenterId());
					entity.setBatchId(ojtRequest.getBatchId());
					entity.setMonth(ojtRequest.getMonth());
					entity.setCandidateId(ojtRequest.getCandidateId());
					entity.setFatherName(ojtRequest.getFatherName());
					entity.setDistrictCode(ojtRequest.getDistrictCode());
					entity.setTrainingStartDate(trainingStartDate);
					entity.setTrainingEndDate(trainingEndDate);
					entity.setOjtStartDate(ojtStartDate);
					entity.setOjtEndDate(ojtEndDate);
					entity.setVerificationDate(verificationDate);
					entity.setVerificationTime(ojtRequest.getVerificationTime());
					entity.setCandidateAvailable(ojtRequest.getCandidateAvailable());
					entity.setReason(ojtRequest.getReason());
					entity.setOjtStartByCandidate(ojtRequest.getOjtStartByCandidate());
					entity.setTodayActivity(ojtRequest.getTodayActivity());
					entity.setPreviousActivity(ojtRequest.getPreviousActivity());
					entity.setIsFieldLevelSupervisorNominated(ojtRequest.getIsFieldLevelSupervisorNominated());
					entity.setSupervisorInteractionTimeCount(ojtRequest.getSupervisorInteractionTimeCount());
					entity.setAreYouGivenSufficientInstument(ojtRequest.getAreYouGivenSufficientInstument());
					entity.setAreYouGivenEnoughMaterials(ojtRequest.getAreYouGivenEnoughMaterials());
					entity.setEligibleStipend(ojtRequest.getEligibleStipend());
					entity.setStipendGetting(ojtRequest.getStipendGetting());
					entity.setBordingAndLoadingFacilities(ojtRequest.getBordingAndLoadingFacilities());
					entity.setWorkplaceId(ojtRequest.getWorkPlaceId());
					entity.setEmployeersId(ojtRequest.getEmployeersId());
					entity.setCandidateRollNo(ojtRequest.getCandidateRollNo());
					entity.setLatitude(ojtRequest.getLatitude());
					entity.setLongitude(ojtRequest.getLongitude());
					entity.setStatus("Completed");
					entity.setFieldLevelSupervisorNominatedRemark(ojtRequest.getFieldLevelSupervisorNominatedRemark());
					entity.setYouGivenSufficientInstumentRemark(ojtRequest.getYouGivenSufficientInstumentRemark());
					entity.setAreYouGivenEnoughMaterials(ojtRequest.getAreYouGivenEnoughMaterials());
					entity.setBordingAndLoadingFacilitiesRemark(ojtRequest.getBordingAndLoadingFacilitiesRemark());
					entity.setStipendRemark(ojtRequest.getStipendRemark());
					entity.setIsStipendSame(ojtRequest.getIsStipendSame());

					String verificationImage = ojtRequest.getVerificationImage().replaceAll("\\s+", "");
					int mod = verificationImage.length() % 4;
					if (mod != 0) {
						verificationImage += "=".repeat(4 - mod);
					}

					if (verificationImage != null) {
						entity.setVerificationImage("_ojt_verification.jpg");
					}
					if (file != null) {
						entity.setVerificationVideo("_ojt_verification_video.mp4");
					}

					entity.setEntityCode(auth.getEntityCode());
					entity.setHrId(auth.getHrId());
					entity.setOrgId(auth.getOrgId());
					entity.setCreatedBy(auth.getLoginId());
					OjtPlanVerificationDdugkyEntity instance = (OjtPlanVerificationDdugkyEntity) ojtPlanVerificationRepository
							.save(entity);

					upLoadVideoOnServer("ojt_verification_video", file, instance.getOjtPlanVerificationDdugkyId());

					if (verificationImage != null) {
						byte[] verificationDecodeBytes = null;
						if (verificationImage != null) {
							verificationDecodeBytes = Base64.getDecoder().decode(verificationImage);
						}

						String ojtVerificationfileType = MyConstants.detectFileType(verificationDecodeBytes);
						if (ojtVerificationfileType.equals("4044")) {
							response.setResponseCode(MyConstants.fileFormatCodeErr);
							response.setResponseDesc(MyConstants.fileFormatNameErr);
							return response;
						}
						MultipartFile ojtverificationFile = MyConstants.convertToMultipartFile(verificationDecodeBytes,
								ojtVerificationfileType);

						upLoadFileOnServer("ojt_verification", ojtverificationFile,
								instance.getOjtPlanVerificationDdugkyId());
					}

					response.setResponseDesc("Saved Successfully.....");
					response.setResponseCode(HttpStatus.OK.value());
				} else {
					response.setResponseDesc("Details already saved.....");
					response.setResponseCode(HttpStatus.ALREADY_REPORTED.value());
				}

			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}

		} catch (HandledException e) {
			e.printStackTrace();
			throw new HandledException(e.getCode(), e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	private void upLoadFileOnServer(String fileName, MultipartFile multipartFile, long primaryKey)
			throws IllegalStateException, IOException {
		if (multipartFile != null) {

			File folder = new File(LIVE_SERVER_PATH + "OJT/OJT_VERIFICATION/IMAGE/");
			if (!folder.exists()) {
				folder.mkdirs();
			}

			MultipartFile file = multipartFile;
			file.transferTo(
					new File(LIVE_SERVER_PATH + "OJT/OJT_VERIFICATION/IMAGE/" + primaryKey + "_" + fileName + ".jpg"));
		}

	}

	private void upLoadVideoOnServer(String fileName, MultipartFile multipartFile, long primaryKey)
			throws IllegalStateException, IOException {
		if (multipartFile != null) {

			File folder = new File(LIVE_SERVER_PATH + "OJT/OJT_VERIFICATION/VIDEO/");
			if (!folder.exists()) {
				folder.mkdirs();
			}

			MultipartFile file = multipartFile;
			file.transferTo(
					new File(LIVE_SERVER_PATH + "OJT/OJT_VERIFICATION/VIDEO/" + primaryKey + "_" + fileName + ".mp4"));
		}

	}

	@Override
	public Response<Map<String, Object>> getOjtVerificationByCandidateId(Request req, HttpServletRequest request,
			HttpServletResponse resp) {
		Response<Map<String, Object>> response = new Response<>();
		OjtPlanVerificationDdugkyEntity entity = ojtPlanVerificationRepository.findByCandidateId(req.getCandidateId());
		if (entity == null) {
			response.setResponseCode(HttpStatus.NOT_FOUND.value());
			response.setResponseDesc("Candidate not found");
			return response;
		}
		try {
			boolean appStatusFlag = logrepo.appVersionStatus(req.getAppVersion());
			if (appStatusFlag) {
				Map<String, Object> map = new HashMap<>();
				map.put("ojtPlanVerificationDdugkyId", entity.getOjtPlanVerificationDdugkyId());
				map.put("ojtPlanId", entity.getOjtPlanId());
				map.put("sanctionOrder", entity.getSanctionOrder());
				map.put("piaCode", entity.getPiaCode());
				map.put("trainingCenterId", entity.getTrainingCenterId());
				map.put("batchId", entity.getBatchId());
				map.put("workplaceId", entity.getWorkplaceId());
				map.put("employeersId", entity.getEmployeersId());
				map.put("month", entity.getMonth());
				map.put("candidateId", entity.getCandidateId());
				map.put("fatherName", entity.getFatherName());
				map.put("districtCode", entity.getDistrictCode());
				map.put("trainingStartDate", entity.getTrainingStartDate());
				map.put("trainingEndDate", entity.getTrainingEndDate());
				map.put("ojtStartDate", entity.getOjtStartDate());
				map.put("verificationDate", entity.getVerificationDate());
				map.put("verificationTime", entity.getVerificationTime());
				map.put("candidateAvailable", entity.getCandidateAvailable());
				map.put("reason", entity.getReason());
				map.put("ojtStartByCandidate", entity.getOjtStartByCandidate());
				map.put("todayActivity", entity.getTodayActivity());
				map.put("previousActivity", entity.getPreviousActivity());
				map.put("isFieldLevelSupervisorNominated", entity.getIsFieldLevelSupervisorNominated());
				map.put("supervisorInteractionTimeCount", entity.getSupervisorInteractionTimeCount());
				map.put("areYouGivenSufficientInstument", entity.getAreYouGivenSufficientInstument());
				map.put("areYouGivenEnoughMaterials", entity.getAreYouGivenEnoughMaterials());
				map.put("eligibleStipend", entity.getEligibleStipend());
				map.put("stipendGetting", entity.getStipendGetting());
				map.put("bordingAndLoadingFacilities", entity.getBordingAndLoadingFacilities());
				map.put("candidateRollNo", entity.getCandidateRollNo());
				map.put("latitude", entity.getLatitude());
				map.put("longitude", entity.getLongitude());

				String verificationImage = LIVE_SERVER_PATH + "OJT/OJT_VERIFICATION/IMAGE/"
						+ entity.getOjtPlanVerificationDdugkyId() + entity.getVerificationImage();

				String verificationImagePath = MyConstants.getImageAsBase64(verificationImage);

				// verification image
				map.put("verificationImage", verificationImagePath);
				map.put("status", entity.getStatus());
				map.put("hrId", entity.getHrId());
				map.put("orgId", entity.getOrgId());
				map.put("entityCode", entity.getEntityCode());
				map.put("createdOn", entity.getCreated_on());
				map.put("createdBy", entity.getCreatedBy());
				map.put("updatedOn", entity.getUpdatedOn());
				map.put("updatedBy", entity.getUpdatedBy());
				map.put("fieldLevelSupervisorNominatedRemark", entity.getFieldLevelSupervisorNominatedRemark());
				map.put("youGivenSufficientInstumentRemark", entity.getYouGivenSufficientInstumentRemark());
				map.put("youGivenEnoughMaterialsRemark", entity.getYouGivenEnoughMaterialsRemark());
				map.put("bordingAndLoadingFacilitiesRemark", entity.getBordingAndLoadingFacilitiesRemark());
				map.put("stipendRemark", entity.getStipendRemark());
				map.put("isStipendSame", entity.getIsStipendSame());

				List<Map<String, Object>> list = new ArrayList<>();
				list.add(map);

				response.setWrappedList(list);
				response.setErrorsMap(new HashMap<>());
				response.setResponseCode(HttpStatus.OK.value());
				response.setResponseDesc("OK");
			} else {
				response.setResponseCode(MyConstants.appVersionCodeErr);
				response.setResponseDesc(MyConstants.appVersionNameErr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new HandledException(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
		}
		return response;
	}

	@Override
	public ResponseEntity<InputStreamResource> getOjtVerificationVideoByCandidateId(Request req,
			HttpServletRequest request, HttpServletResponse res) throws IOException {

		OjtPlanVerificationDdugkyEntity entity = ojtPlanVerificationRepository.findByCandidateId(req.getCandidateId());

		if (entity == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		// 🔒 Backend internal path (hidden from user)
		String filePath = LIVE_SERVER_PATH + "OJT/OJT_VERIFICATION/VIDEO/" + entity.getOjtPlanVerificationDdugkyId()
				+ entity.getVerificationVideo();

		File file = new File(filePath);

		if (!file.exists() || !file.isFile()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

		// 🔥 Dynamic content type detect
		String contentType = Files.probeContentType(file.toPath());
		if (contentType == null) {
			contentType = "application/octet-stream";
		}

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getName() + "\"")
				.contentType(MediaType.parseMediaType(contentType)).contentLength(file.length()).body(resource);
	}

	@Override
	public ResponseEntity<InputStreamResource> getVerificationVideoFile(String candidateId) throws IOException {

		OjtPlanVerificationDdugkyEntity entity = ojtPlanVerificationRepository.findByCandidateId(candidateId);

		if (entity == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		String filePath = LIVE_SERVER_PATH + "OJT/OJT_VERIFICATION/VIDEO/" + entity.getOjtPlanVerificationDdugkyId()
				+ entity.getVerificationVideo();

		File file = new File(filePath);

		if (!file.exists() || !file.isFile()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

		String contentType = Files.probeContentType(file.toPath());
		if (contentType == null) {
			contentType = "application/octet-stream";
		}

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getName() + "\"")
				.contentType(MediaType.parseMediaType(contentType)).contentLength(file.length()).body(resource);
	}

}
