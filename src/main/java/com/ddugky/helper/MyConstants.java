package com.ddugky.helper;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Random;
import java.util.regex.Pattern;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartFile;

@Configuration
public class MyConstants {
	public static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
	public static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	public static final String DIGITS = "0123456789";
	public static final String SPECIAL_CHARACTERS = "!@#$%&*";
	public static final String ALL_CHARACTERS = LOWERCASE + UPPERCASE + DIGITS + SPECIAL_CHARACTERS;
	public static final SecureRandom random = new SecureRandom();

	public static final String PASSWORD_PATTERN = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[!@#&()–[{}]:;',?/*~$^+=<>])(?=.*[0-9]).{10,12}$";

	public static final Pattern pattern = Pattern.compile(PASSWORD_PATTERN);
	public static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

	/* =============================Demo============================= */
	
	/*
	public static final String CAPTIVE_UPLOAD_PATH = "/docs/FileFolderDemo/ERP/VerificationDocument";
	
	public static final String UPLOAD_CENTRAL_MONITOR = "/docs/FileFolderDemo/DDUGKYAPP/centralmonitor/";
	public static final String UPLOAD_CCTV_CONFORMANCE = "/docs/FileFolderDemo/DDUGKYAPP/cctvconformance/";
	public static final String UPLOAD_CCTV_STORAGE = "/docs/FileFolderDemo/DDUGKYAPP/cctvstorage/";
	public static final String UPLOAD_DVR_STATICIP = "/docs/FileFolderDemo/DDUGKYAPP/dvrstaticip/";
	
	public static final String UPLOAD_SELF_DECLARATION = "/docs/FileFolderDemo/DDUGKYAPP/selfdeclaration/";
	public static final String UPLOAD_ROOF_CEILING = "/docs/FileFolderDemo/DDUGKYAPP/roofceiling/";
	public static final String UPLOAD_BUILDING_PLAN = "/docs/FileFolderDemo/DDUGKYAPP/buildingplan/";
	public static final String UPLOAD_WALL_IMAGE = "/docs/FileFolderDemo/DDUGKYAPP/wallimage/";
	
	public static final String UPLOAD_WIRE_SECURITY = "/docs/FileFolderDemo/DDUGKYAPP/wiresecurity/";
	public static final String UPLOAD_SWITCH_BOARD = "/docs/FileFolderDemo/DDUGKYAPP/switchboard/";
	public static final String UPLOAD_SIGN_LEAKAGES = "/docs/FileFolderDemo/DDUGKYAPP/signleakages/";
	public static final String UPLOAD_STAIRS_PROTECTION = "/docs/FileFolderDemo/DDUGKYAPP/stairsprotection/";
	
	public static final String UPLOAD_TC_NAME = "/docs/FileFolderDemo/DDUGKYAPP/tcnameboard/";
	public static final String UPLOAD_ACTIVITY_ACHIVEMENT = "/docs/FileFolderDemo/DDUGKYAPP/activityachivement/";
	public static final String UPLOAD_STUDENT_ENTITLEMENT = "/docs/FileFolderDemo/DDUGKYAPP/studententitlement/";
	public static final String UPLOAD_IMP_CONTACT_DETAIL = "/docs/FileFolderDemo/DDUGKYAPP/impcontactdetails/";	
	public static final String UPLOAD_BASIC_INFO = "/docs/FileFolderDemo/DDUGKYAPP/basicinfo/";
	public static final String UPLOAD_CODE_CONDUCT = "/docs/FileFolderDemo/DDUGKYAPP/codeconduct/";
	public static final String UPLOAD_STUDENT_ATTENDANCE_ENTITLEMENT = "/docs/FileFolderDemo/DDUGKYAPP/studentattendanceentitlement/";	
	
	public static final String UPLOAD_POWER_BACKUP = "/docs/FileFolderDemo/DDUGKYAPP/ecpowerbackup/";
	public static final String UPLOAD_BIOMATRIC_DEVICE = "/docs/FileFolderDemo/DDUGKYAPP/biomatricdevice/";
	public static final String UPLOAD_CCTV_MONITOR = "/docs/FileFolderDemo/DDUGKYAPP/cctvmonitor/";
	public static final String UPLOAD_DOCUMENT_STORAGE = "/docs/FileFolderDemo/DDUGKYAPP/documentstorage/";	
	public static final String UPLOAD_PRINTER_SCANNER = "/docs/FileFolderDemo/DDUGKYAPP/printerscanner/";
	public static final String UPLOAD_DIGITAL_CAMERA = "/docs/FileFolderDemo/DDUGKYAPP/digitalcamera/";
	public static final String UPLOAD_GRIEVANCE_REGISTER = "/docs/FileFolderDemo/DDUGKYAPP/grievanceregister/";
	public static final String UPLOAD_MINIMUM_EQUIPMENT = "/docs/FileFolderDemo/DDUGKYAPP/minimumequipment/";
	public static final String UPLOAD_DIRECTION_BOARD = "/docs/FileFolderDemo/DDUGKYAPP/directionboards/";
	
	public static final String UPLOAD_DRINKING_WATER = "/docs/FileFolderDemo/DDUGKYAPP/drinkingwater/";
	public static final String UPLOAD_FIRE_FIGHTING_EQUIPMENT = "/docs/FileFolderDemo/DDUGKYAPP/firefightingequipment/";
	public static final String UPLOAD_FIRST_AID_KIT = "/docs/FileFolderDemo/DDUGKYAPP/firstaidkit/";
	
	public static final String UPLOAD_DESC_PROOF = "/docs/FileFolderDemo/DDUGKYAPP/descproof/";
	public static final String UPLOAD_CIRCULATION_AREA = "/docs/FileFolderDemo/DDUGKYAPP/circulationarea/";
	public static final String UPLOAD_OPEN_SPACE = "/docs/FileFolderDemo/DDUGKYAPP/openspace/";
	public static final String UPLOAD_PARKING_SPACE = "/docs/FileFolderDemo/DDUGKYAPP/parkingspace/";
	
	public static final String UPLOAD_MALE_TOILET = "/docs/FileFolderDemo/DDUGKYAPP/maletoilet/";
	public static final String UPLOAD_MALE_TOILET_SIGNAGE = "/docs/FileFolderDemo/DDUGKYAPP/maletoiletsignage/";
	public static final String UPLOAD_FEMALE_TOILET = "/docs/FileFolderDemo/DDUGKYAPP/femaletoilet/";
	public static final String UPLOAD_FEMALE_TOILET_SIGNAGE = "/docs/FileFolderDemo/DDUGKYAPP/femaletoiletsignage/";
	public static final String UPLOAD_MALE_URINAL = "/docs/FileFolderDemo/DDUGKYAPP/maleurinal/";
	public static final String UPLOAD_MALE_WASHBASIN = "/docs/FileFolderDemo/DDUGKYAPP/malewashbasin/";
	public static final String UPLOAD_FEMALE_WASHBASIN = "/docs/FileFolderDemo/DDUGKYAPP/femalewashbasin/";
	public static final String UPLOAD_OVERHEAD_TANK = "/docs/FileFolderDemo/DDUGKYAPP/overheadtank/";
	public static final String UPLOAD_FLOORING_TYPE = "/docs/FileFolderDemo/DDUGKYAPP/flooringtype/";
	
	public static final String UPLOAD_ROOF_TYPE = "/docs/FileFolderDemo/DDUGKYAPP/rooftype/";
	public static final String UPLOAD_FALSE_CEILING = "/docs/FileFolderDemo/DDUGKYAPP/falseceiling/";
	public static final String UPLOAD_CEILING_HEIGHT = "/docs/FileFolderDemo/DDUGKYAPP/ceilingheight/";
	public static final String UPLOAD_VENTILATION_AREA = "/docs/FileFolderDemo/DDUGKYAPP/ventilationarea/";
	public static final String UPLOAD_SOUND_LEVEL = "/docs/FileFolderDemo/DDUGKYAPP/soundlevel/";
	public static final String UPLOAD_SOUND_PROOF = "/docs/FileFolderDemo/DDUGKYAPP/soundproof/";
	public static final String UPLOAD_ROOM_INFOBOARD = "/docs/FileFolderDemo/DDUGKYAPP/roominfoboard/";
	public static final String UPLOAD_INTERNAL_SIGNAGE = "/docs/FileFolderDemo/DDUGKYAPP/internalsignage/";
	public static final String UPLOAD_AUDIO_CAMERA = "/docs/FileFolderDemo/DDUGKYAPP/audiocamera/";
	public static final String UPLOAD_DIGITAL_PROJECTOR = "/docs/FileFolderDemo/DDUGKYAPP/digitalprojector/";
	public static final String UPLOAD_CANDIDATE_CHAIR = "/docs/FileFolderDemo/DDUGKYAPP/candidatechair/";
	public static final String UPLOAD_TRAINER_CHAIR = "/docs/FileFolderDemo/DDUGKYAPP/trainerchair/";
	public static final String UPLOAD_TRAINER_TABLE = "/docs/FileFolderDemo/DDUGKYAPP/trainertable/";
	public static final String UPLOAD_WRITING_BOARD = "/docs/FileFolderDemo/DDUGKYAPP/writingboard/";
	public static final String UPLOAD_ACADEMIC_LIGHT = "/docs/FileFolderDemo/DDUGKYAPP/academiclight/";
	public static final String UPLOAD_ACADEMIC_FANS = "/docs/FileFolderDemo/DDUGKYAPP/academicfans/";
	public static final String UPLOAD_ELECTRIC_POWER_BACKUP = "/docs/FileFolderDemo/DDUGKYAPP/electricpowerbackup/";
	public static final String UPLOAD_ROOM_PHOTOS = "/docs/FileFolderDemo/DDUGKYAPP/roomphotos/";
	
	public static final String UPLOAD_LAN_ENABLE_COMPUTER = "/docs/FileFolderDemo/DDUGKYAPP/lanenablecomputer/";
	public static final String UPLOAD_INTERNET_CONNECTION = "/docs/FileFolderDemo/DDUGKYAPP/internetconnection/";
	public static final String UPLOAD_TYPING_TUTER_COMPUTERS = "/docs/FileFolderDemo/DDUGKYAPP/typingtutercomputers/";
	public static final String UPLOAD_TABLETS = "/docs/FileFolderDemo/DDUGKYAPP/tablets/";
	public static final String UPLOAD_OFFICE_TABLES = "/docs/FileFolderDemo/DDUGKYAPP/officetables/";
	public static final String UPLOAD_OFFICE_CHAIR = "/docs/FileFolderDemo/DDUGKYAPP/officechair/";
	public static final String UPLOAD_OFFICE_COMPUTERS_TABLES = "/docs/FileFolderDemo/DDUGKYAPP/officecomputerstables/";
	public static final String UPLOAD_DOMAIN_RELATED_EQUIPMENT = "/docs/FileFolderDemo/DDUGKYAPP/domainrelatedequipment/";
	public static final String UPLOAD_STORAGE_SECURING_DOCUMENT = "/docs/FileFolderDemo/DDUGKYAPP/storagesecuringdocument/";
	public static final String UPLOAD_PRINTER_SCANNER_ACADEMIC = "/docs/FileFolderDemo/DDUGKYAPP/printerscanneracademic/";
	public static final String UPLOAD_DIGITAL_CAMERA_ACADEMIC = "/docs/FileFolderDemo/DDUGKYAPP/digitalcameraacademic/";
	public static final String UPLOAD_AIR_CONDITION_ROOM = "/docs/FileFolderDemo/DDUGKYAPP/airconditionroom/";
	
//	 */

	/* =============================Live============================= */
	
//	/*
	
	public static final String CAPTIVE_UPLOAD_PATH = "/docs/FileFolder/ERP/VerificationDocument";
	public static final String UPLOAD_CENTRAL_MONITOR = "/docs/FileFolder/DDUGKYAPP/centralmonitor/";
	public static final String UPLOAD_CCTV_CONFORMANCE = "/docs/FileFolder/DDUGKYAPP/cctvconformance/";
	public static final String UPLOAD_CCTV_STORAGE = "/docs/FileFolder/DDUGKYAPP/cctvstorage/";
	public static final String UPLOAD_DVR_STATICIP = "/docs/FileFolder/DDUGKYAPP/dvrstaticip/";
	
	public static final String UPLOAD_SELF_DECLARATION = "/docs/FileFolder/DDUGKYAPP/selfdeclaration/";
	public static final String UPLOAD_ROOF_CEILING = "/docs/FileFolder/DDUGKYAPP/roofceiling/";
	public static final String UPLOAD_BUILDING_PLAN = "/docs/FileFolder/DDUGKYAPP/buildingplan/";
	public static final String UPLOAD_WALL_IMAGE = "/docs/FileFolder/DDUGKYAPP/wallimage/";
	
	public static final String UPLOAD_WIRE_SECURITY = "/docs/FileFolder/DDUGKYAPP/wiresecurity/";
	public static final String UPLOAD_SWITCH_BOARD = "/docs/FileFolder/DDUGKYAPP/switchboard/";
	public static final String UPLOAD_SIGN_LEAKAGES = "/docs/FileFolder/DDUGKYAPP/signleakages/";
	public static final String UPLOAD_STAIRS_PROTECTION = "/docs/FileFolder/DDUGKYAPP/stairsprotection/";
	
	public static final String UPLOAD_TC_NAME = "/docs/FileFolder/DDUGKYAPP/tcnameboard/";
	public static final String UPLOAD_ACTIVITY_ACHIVEMENT = "/docs/FileFolder/DDUGKYAPP/activityachivement/";
	public static final String UPLOAD_STUDENT_ENTITLEMENT = "/docs/FileFolder/DDUGKYAPP/studententitlement/";
	public static final String UPLOAD_IMP_CONTACT_DETAIL = "/docs/FileFolder/DDUGKYAPP/impcontactdetails/";	
	public static final String UPLOAD_BASIC_INFO = "/docs/FileFolder/DDUGKYAPP/basicinfo/";
	public static final String UPLOAD_CODE_CONDUCT = "/docs/FileFolder/DDUGKYAPP/codeconduct/";
	public static final String UPLOAD_STUDENT_ATTENDANCE_ENTITLEMENT = "/docs/FileFolder/DDUGKYAPP/studentattendanceentitlement/";	
	
	public static final String UPLOAD_POWER_BACKUP = "/docs/FileFolder/DDUGKYAPP/ecpowerbackup/";
	public static final String UPLOAD_BIOMATRIC_DEVICE = "/docs/FileFolder/DDUGKYAPP/biomatricdevice/";
	public static final String UPLOAD_CCTV_MONITOR = "/docs/FileFolder/DDUGKYAPP/cctvmonitor/";
	public static final String UPLOAD_DOCUMENT_STORAGE = "/docs/FileFolder/DDUGKYAPP/documentstorage/";	
	public static final String UPLOAD_PRINTER_SCANNER = "/docs/FileFolder/DDUGKYAPP/printerscanner/";
	public static final String UPLOAD_DIGITAL_CAMERA = "/docs/FileFolder/DDUGKYAPP/digitalcamera/";
	public static final String UPLOAD_GRIEVANCE_REGISTER = "/docs/FileFolder/DDUGKYAPP/grievanceregister/";
	public static final String UPLOAD_MINIMUM_EQUIPMENT = "/docs/FileFolder/DDUGKYAPP/minimumequipment/";
	public static final String UPLOAD_DIRECTION_BOARD = "/docs/FileFolder/DDUGKYAPP/directionboards/";
	
	public static final String UPLOAD_DRINKING_WATER = "/docs/FileFolder/DDUGKYAPP/drinkingwater/";
	public static final String UPLOAD_FIRE_FIGHTING_EQUIPMENT = "/docs/FileFolder/DDUGKYAPP/firefightingequipment/";
	public static final String UPLOAD_FIRST_AID_KIT = "/docs/FileFolder/DDUGKYAPP/firstaidkit/";
	
	public static final String UPLOAD_DESC_PROOF = "/docs/FileFolder/DDUGKYAPP/descproof/";
	public static final String UPLOAD_CIRCULATION_AREA = "/docs/FileFolder/DDUGKYAPP/circulationarea/";
	public static final String UPLOAD_OPEN_SPACE = "/docs/FileFolder/DDUGKYAPP/openspace/";
	public static final String UPLOAD_PARKING_SPACE = "/docs/FileFolder/DDUGKYAPP/parkingspace/";
	
	public static final String UPLOAD_MALE_TOILET = "/docs/FileFolder/DDUGKYAPP/maletoilet/";
	public static final String UPLOAD_MALE_TOILET_SIGNAGE = "/docs/FileFolder/DDUGKYAPP/maletoiletsignage/";
	public static final String UPLOAD_FEMALE_TOILET = "/docs/FileFolder/DDUGKYAPP/femaletoilet/";
	public static final String UPLOAD_FEMALE_TOILET_SIGNAGE = "/docs/FileFolder/DDUGKYAPP/femaletoiletsignage/";
	public static final String UPLOAD_MALE_URINAL = "/docs/FileFolder/DDUGKYAPP/maleurinal/";
	public static final String UPLOAD_MALE_WASHBASIN = "/docs/FileFolder/DDUGKYAPP/malewashbasin/";
	public static final String UPLOAD_FEMALE_WASHBASIN = "/docs/FileFolder/DDUGKYAPP/femalewashbasin/";
	public static final String UPLOAD_OVERHEAD_TANK = "/docs/FileFolder/DDUGKYAPP/overheadtank/";
	public static final String UPLOAD_FLOORING_TYPE = "/docs/FileFolder/DDUGKYAPP/flooringtype/";
	
	public static final String UPLOAD_ROOF_TYPE = "/docs/FileFolder/DDUGKYAPP/rooftype/";
	public static final String UPLOAD_FALSE_CEILING = "/docs/FileFolder/DDUGKYAPP/falseceiling/";
	public static final String UPLOAD_CEILING_HEIGHT = "/docs/FileFolder/DDUGKYAPP/ceilingheight/";
	public static final String UPLOAD_VENTILATION_AREA = "/docs/FileFolder/DDUGKYAPP/ventilationarea/";
	public static final String UPLOAD_SOUND_LEVEL = "/docs/FileFolder/DDUGKYAPP/soundlevel/";
	public static final String UPLOAD_SOUND_PROOF = "/docs/FileFolder/DDUGKYAPP/soundproof/";
	public static final String UPLOAD_ROOM_INFOBOARD = "/docs/FileFolder/DDUGKYAPP/roominfoboard/";
	public static final String UPLOAD_INTERNAL_SIGNAGE = "/docs/FileFolder/DDUGKYAPP/internalsignage/";
	public static final String UPLOAD_AUDIO_CAMERA = "/docs/FileFolder/DDUGKYAPP/audiocamera/";
	public static final String UPLOAD_DIGITAL_PROJECTOR = "/docs/FileFolder/DDUGKYAPP/digitalprojector/";
	public static final String UPLOAD_CANDIDATE_CHAIR = "/docs/FileFolder/DDUGKYAPP/candidatechair/";
	public static final String UPLOAD_TRAINER_CHAIR = "/docs/FileFolder/DDUGKYAPP/trainerchair/";
	public static final String UPLOAD_TRAINER_TABLE = "/docs/FileFolder/DDUGKYAPP/trainertable/";
	public static final String UPLOAD_WRITING_BOARD = "/docs/FileFolder/DDUGKYAPP/writingboard/";
	public static final String UPLOAD_ACADEMIC_LIGHT = "/docs/FileFolder/DDUGKYAPP/academiclight/";
	public static final String UPLOAD_ACADEMIC_FANS = "/docs/FileFolder/DDUGKYAPP/academicfans/";
	public static final String UPLOAD_ELECTRIC_POWER_BACKUP = "/docs/FileFolder/DDUGKYAPP/electricpowerbackup/";
	public static final String UPLOAD_ROOM_PHOTOS = "/docs/FileFolder/DDUGKYAPP/roomphotos/";
	
	public static final String UPLOAD_LAN_ENABLE_COMPUTER = "/docs/FileFolder/DDUGKYAPP/lanenablecomputer/";
	public static final String UPLOAD_INTERNET_CONNECTION = "/docs/FileFolder/DDUGKYAPP/internetconnection/";
	public static final String UPLOAD_TYPING_TUTER_COMPUTERS = "/docs/FileFolder/DDUGKYAPP/typingtutercomputers/";
	public static final String UPLOAD_TABLETS = "/docs/FileFolder/DDUGKYAPP/tablets/";
	public static final String UPLOAD_OFFICE_TABLES = "/docs/FileFolder/DDUGKYAPP/officetables/";
	public static final String UPLOAD_OFFICE_CHAIR = "/docs/FileFolder/DDUGKYAPP/officechair/";
	public static final String UPLOAD_OFFICE_COMPUTERS_TABLES = "/docs/FileFolder/DDUGKYAPP/officecomputerstables/";
	public static final String UPLOAD_DOMAIN_RELATED_EQUIPMENT = "/docs/FileFolder/DDUGKYAPP/domainrelatedequipment/";
	public static final String UPLOAD_STORAGE_SECURING_DOCUMENT = "/docs/FileFolder/DDUGKYAPP/storagesecuringdocument/";
	public static final String UPLOAD_PRINTER_SCANNER_ACADEMIC = "/docs/FileFolder/DDUGKYAPP/printerscanneracademic/";
	public static final String UPLOAD_DIGITAL_CAMERA_ACADEMIC = "/docs/FileFolder/DDUGKYAPP/digitalcameraacademic/";
	public static final String UPLOAD_AIR_CONDITION_ROOM = "/docs/FileFolder/DDUGKYAPP/airconditionroom/";
//	 */

	/* =============================Local============================= */
	
	/*
	public static final String CAPTIVE_UPLOAD_PATH = "/E:/UploadKP/FileFolderDemo/ERP/VerificationDocument";
	public static final String UPLOAD_CENTRAL_MONITOR = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/centralmonitor/";
	public static final String UPLOAD_CCTV_CONFORMANCE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/cctvconformance/";
	public static final String UPLOAD_CCTV_STORAGE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/cctvstorage/";
	public static final String UPLOAD_DVR_STATICIP = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/dvrstaticip/";
	
	public static final String UPLOAD_SELF_DECLARATION = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/selfdeclaration/";
	public static final String UPLOAD_ROOF_CEILING = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/roofceiling/";
	public static final String UPLOAD_BUILDING_PLAN = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/buildingplan/";
	public static final String UPLOAD_WALL_IMAGE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/wallimage/";
	
	public static final String UPLOAD_WIRE_SECURITY = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/wiresecurity/";
	public static final String UPLOAD_SWITCH_BOARD = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/switchboard/";
	public static final String UPLOAD_SIGN_LEAKAGES = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/signleakages/";
	public static final String UPLOAD_STAIRS_PROTECTION = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/stairsprotection/";
	
	public static final String UPLOAD_TC_NAME = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/tcnameboard/";
	public static final String UPLOAD_ACTIVITY_ACHIVEMENT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/activityachivement/";
	public static final String UPLOAD_STUDENT_ENTITLEMENT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/studententitlement/";
	public static final String UPLOAD_IMP_CONTACT_DETAIL = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/impcontactdetails/";	
	public static final String UPLOAD_BASIC_INFO = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/basicinfo/";
	public static final String UPLOAD_CODE_CONDUCT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/codeconduct/";
	public static final String UPLOAD_STUDENT_ATTENDANCE_ENTITLEMENT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/studentattendanceentitlement/";
	
	public static final String UPLOAD_POWER_BACKUP = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/ecpowerbackup/";
	public static final String UPLOAD_BIOMATRIC_DEVICE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/biomatricdevice/";
	public static final String UPLOAD_CCTV_MONITOR = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/cctvmonitor/";
	public static final String UPLOAD_DOCUMENT_STORAGE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/documentstorage/";	
	public static final String UPLOAD_PRINTER_SCANNER = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/printerscanner/";
	public static final String UPLOAD_DIGITAL_CAMERA = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/digitalcamera/";
	public static final String UPLOAD_GRIEVANCE_REGISTER = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/grievanceregister/";
	public static final String UPLOAD_MINIMUM_EQUIPMENT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/minimumequipment/";
	public static final String UPLOAD_DIRECTION_BOARD = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/directionboards/";
	
	public static final String UPLOAD_DRINKING_WATER = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/drinkingwater/";
	public static final String UPLOAD_FIRE_FIGHTING_EQUIPMENT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/firefightingequipment/";
	public static final String UPLOAD_FIRST_AID_KIT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/firstaidkit/";
	
	public static final String UPLOAD_DESC_PROOF = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/descproof/";
	public static final String UPLOAD_CIRCULATION_AREA = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/circulationarea/";
	public static final String UPLOAD_OPEN_SPACE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/openspace/";
	public static final String UPLOAD_PARKING_SPACE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/parkingspace/";
	
	public static final String UPLOAD_MALE_TOILET = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/maletoilet/";
	public static final String UPLOAD_MALE_TOILET_SIGNAGE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/maletoiletsignage/";
	public static final String UPLOAD_FEMALE_TOILET = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/femaletoilet/";
	public static final String UPLOAD_FEMALE_TOILET_SIGNAGE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/femaletoiletsignage/";
	public static final String UPLOAD_MALE_URINAL = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/maleurinal/";
	public static final String UPLOAD_MALE_WASHBASIN = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/malewashbasin/";
	public static final String UPLOAD_FEMALE_WASHBASIN = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/femalewashbasin/";
	public static final String UPLOAD_OVERHEAD_TANK = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/overheadtank/";
	public static final String UPLOAD_FLOORING_TYPE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/flooringtype/";
	
	public static final String UPLOAD_ROOF_TYPE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/rooftype/";
	public static final String UPLOAD_FALSE_CEILING = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/falseceiling/";
	public static final String UPLOAD_CEILING_HEIGHT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/ceilingheight/";
	public static final String UPLOAD_VENTILATION_AREA = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/ventilationarea/";
	public static final String UPLOAD_SOUND_LEVEL = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/soundlevel/";
	public static final String UPLOAD_SOUND_PROOF = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/soundproof/";
	public static final String UPLOAD_ROOM_INFOBOARD = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/roominfoboard/";
	public static final String UPLOAD_INTERNAL_SIGNAGE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/internalsignage/";
	public static final String UPLOAD_AUDIO_CAMERA = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/audiocamera/";
	public static final String UPLOAD_DIGITAL_PROJECTOR = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/digitalprojector/";
	public static final String UPLOAD_CANDIDATE_CHAIR = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/candidatechair/";
	public static final String UPLOAD_TRAINER_CHAIR = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/trainerchair/";
	public static final String UPLOAD_TRAINER_TABLE = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/trainertable/";
	public static final String UPLOAD_WRITING_BOARD = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/writingboard/";
	public static final String UPLOAD_ACADEMIC_LIGHT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/academiclight/";
	public static final String UPLOAD_ACADEMIC_FANS = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/academicfans/";
	public static final String UPLOAD_ELECTRIC_POWER_BACKUP = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/electricpowerbackup/";
	public static final String UPLOAD_ROOM_PHOTOS = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/roomphotos/";
	public static final String UPLOAD_LAN_ENABLE_COMPUTER = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/lanenablecomputer/";
	public static final String UPLOAD_INTERNET_CONNECTION = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/internetconnection/";
	public static final String UPLOAD_TYPING_TUTER_COMPUTERS = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/typingtutercomputers/";
	public static final String UPLOAD_TABLETS = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/tablets/";
	public static final String UPLOAD_OFFICE_TABLES = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/officetables/";
	public static final String UPLOAD_OFFICE_CHAIR = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/officechair/";
	public static final String UPLOAD_OFFICE_COMPUTERS_TABLES = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/officecomputerstables/";
	public static final String UPLOAD_DOMAIN_RELATED_EQUIPMENT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/domainrelatedequipment/";
	public static final String UPLOAD_STORAGE_SECURING_DOCUMENT = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/storagesecuringdocument/";
	public static final String UPLOAD_PRINTER_SCANNER_ACADEMIC = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/printerscanneracademic/";
	public static final String UPLOAD_DIGITAL_CAMERA_ACADEMIC = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/digitalcameraacademic/";	
	public static final String UPLOAD_AIR_CONDITION_ROOM = "E:/UploadKP/FileFolderDemo/DDUGKYAPP/airconditionroom/";
//	*/
	
	public static final String appVersionNameErr = "Please upgrade your app first.";
	public static final int appVersionCodeErr = 301;
	public static final int bankCodeErr = 302;
	public static final String followupErrName = "Follow up already has been done for current quarter.";
	public static final int followupErrCode = 303;
	public static final int otpErrCode = 304;

	public static final String mobileNameErr = "Invalid mobile number format";
	public static final int mobileCodeErr = 201;
	public static final String dataNameErr = "No data available.";
	public static final int dataCodeErr = 202;
	public static final String logInNameErr = "Invalid";
	public static final int logInCodeErr = 203;
	public static final String fileFormatNameErr = "File format not supported";
	public static final int fileFormatCodeErr = 204;
	public static final String candidateNameErr = "Number of generated through kaushal panjee is not equal to registered candidates on kaushal panjee app.";
	public static final int candidateCodeErr = 205;
	public static final String imeiErrName = "User already login in another device.";
	public static final int imeiErrCode = 206;

	public static final String programeDateErrorName = "Programe date can not be empty or null.";
	public static final int programeDateErrorCode = 101;
	public static final String participantsErrorName = "Enter total participants.";
	public static final int participantsErrorCode = 102;	
	public static final String orgErrorName = "Enter name of the organisation.";
	public static final int orgErrorCode = 103;
	public static final String programErrorName = "Select program name.";
	public static final int programErrorCode = 104;
	public static final String stateErrorName = "Select state.";
	public static final int stateErrorCode = 105;
	public static final String districtErrorName = "Select district.";
	public static final int districtErrorCode = 106;
	public static final String blockErrorName = "Select block.";
	public static final int blockErrorCode = 107;
	public static final String gpErrorName = "Select gram panchayat.";
	public static final int gpErrorCode = 108;
	public static final String villageErrorName = "Select village.";
	public static final int villageErrorCode = 109;
	public static final String generateAppErrorName = "Enter number of applications generated through Kaushal panjee.";
	public static final int generateAppErrorCode = 110;
	public static final String captureImageErrorName = "Please capture the image.";
	public static final int captureImageErrorCode = 111;
	public static final String candidateNameErrName = "Enter the candidate name.";
	public static final int candidateNameErrCode = 112;
	public static final String genderErrName = "Enter the candidate gender.";
	public static final int genderErrCode = 113;
	public static final String addressErrName = "Enter the candidate address.";
	public static final int addressErrCode = 114;
	public static final String mobileErrName = "Enter the mobile number.";
	public static final int mobileErrCode = 115;
	public static final String birthErrName = "Select the candidate date of birth.";
	public static final int birthErrCode = 116;
	public static final String guardianNameErrName = "Enter guardian name.";
	public static final int guardianNameErrCode = 117;
	public static final String guardianMobileErrName = "Enter guardian mobile number.";
	public static final int guardianMobileErrCode = 118;
	public static final String validBirthErrName = "Candidate date of birth is less then 15 years.";
	public static final int validBirthErrCode = 119;
	public static final String progDesErrName = "Enter program description.";
	public static final int progDesErrCode = 120;
	public static final String settlementNameErr = "Select settlement status.";
	public static final int settlementCodeErr = 121;
	public static final String ifscNameErr = "Enter IFSC code.";
	public static final int ifscCodeErr = 122;
	public static final String reasonNameErr = "Enter settlement reason.";
	public static final int reasonCodeErr = 123;
	public static final String loanAccNameErr = "Enter loan account number.";
	public static final int loanAccCodeErr = 124;
	public static final String cityNameErr = "Enter city name.";
	public static final int cityCodeErr = 125;
	public static final String accStatusNameErr = "Select account status.";
	public static final int accStatusCodeErr = 126;
	public static final String salaryRangeNameErr = "Select salary range.";
	public static final int salaryRangeCodeErr = 127;

	public static final String guardianMobileNameErr = "Invalid guardian mobile number format";
	public static final int guardianMobileCodeErr = 128;

	public static final String loginNameErr = "User is already logged in into another device.";
	public static final int loginCodeErr = 305;

	public static final int otpFloodErrCode = 129;

	public static char randomChar(String characterSet) {
		return characterSet.charAt(random.nextInt(characterSet.length()));
	}

	public static String shuffleString(String input) {
		char[] array = input.toCharArray();
		for (int i = array.length - 1; i > 0; i--) {
			int index = random.nextInt(i + 1);
			char temp = array[index];
			array[index] = array[i];
			array[i] = temp;
		}
		return new String(array);
	}

	public static String randomNo() {
		Random randomNo = new Random();
		StringBuilder oneTimePassword = new StringBuilder();
		for (int i = 0; i < 4; i++) {
			int randomNumber = randomNo.nextInt(10);
			oneTimePassword.append(randomNumber);
		}
		String oneTimePasswrd = oneTimePassword.toString().trim();
		return oneTimePasswrd;
	}

	public static MultipartFile convertToMultipartFile(byte[] bytes, String fileExtension) {
		return new MultipartFile() {
			@Override
			public String getName() {
				return "file";
			}

			@Override
			public String getOriginalFilename() {
				return "file" + fileExtension; // e.g., "file.jpg"
			}

			@Override
			public String getContentType() {
				return getContentTypeByExtension(fileExtension); // Determine content type based on the extension
			}

			@Override
			public boolean isEmpty() {
				return bytes.length == 0;
			}

			@Override
			public long getSize() {
				return bytes.length;
			}

			@Override
			public byte[] getBytes() {
				return bytes;
			}

			@Override
			public InputStream getInputStream() {
				return new ByteArrayInputStream(bytes);
			}

			@Override
			public void transferTo(File dest) throws IOException {
				try (OutputStream os = new FileOutputStream(dest)) {
					os.write(bytes);
				}
			}

			private String getContentTypeByExtension(String extension) {
				switch (extension.toLowerCase()) {
				case ".jpg":
				case ".jpeg":
					return "image/jpeg";
				case ".png":
					return "image/png";
				case ".gif":
					return "image/gif";
				case ".pdf":
					return "application/pdf";
				default:
					return "application/octet-stream"; // Fallback for unknown types
				}
			}
		};
	}

	public static String detectFileType(byte[] data) {
		if (data.length < 4) {
			return ".jpeg";
		}
		// Check for JPEG
		if (data[0] == (byte) 0xFF && data[1] == (byte) 0xD8) {
			return ".jpg";
		}
		// Check for PNG
		if (data[0] == (byte) 0x89 && data[1] == (byte) 0x50 && data[2] == (byte) 0x4E && data[3] == (byte) 0x47) {
			return ".png";
		}
		// Check for PDF
		if (data.length >= 4 && data[0] == (byte) 0x25 && data[1] == (byte) 0x50 && data[2] == (byte) 0x44
				&& data[3] == (byte) 0x46) {
			return ".pdf";
		} else {
			return "4044";
		}
	}

	public static String getFileExtension(String fileName) {
		if (fileName == null || fileName.isEmpty()) {
			return ""; // Return empty if the filename is null or empty
		}

		int lastIndexOfDot = fileName.lastIndexOf('.');
		if (lastIndexOfDot == -1 || lastIndexOfDot == 0) {
			return ""; // No extension found
		}

		return fileName.substring(lastIndexOfDot + 1); // Get the extension
	}

	public static String getImageAsBase64(String filePath) {
		try {
			Path path = Paths.get(filePath);
			byte[] fileBytes = Files.readAllBytes(path);
			return Base64.getEncoder().encodeToString(fileBytes);
		} catch (NoSuchFileException e) {
			return null;
		} catch (IOException e) {
			return null;
		}
	}
	
	
	
	/*================================Orrisa Code====================*/
	public static final boolean IS_RELEASE = true;

	// Base folder depending on environment
	public static final String BASE_PATH = IS_RELEASE
	        ? "/docs/FileFolderDemo/ERP"
	        : "D:/docs/FileFolderDemo/ERP";

	// Captive Upload Paths
	public static final String UPLOAD_CAPTIVE_EPFO              = BASE_PATH + "/CAPTIVE/EpfoDocument";
	public static final String UPLOAD_CAPTIVE_ESIC              = BASE_PATH + "/CAPTIVE/EsicDocument";
	public static final String UPLOAD_CAPTIVE_FACTORY           = BASE_PATH + "/CAPTIVE/FactoryRegDocument";
	public static final String UPLOAD_CAPTIVE_TAN               = BASE_PATH + "/CAPTIVE/TanDocument";
	public static final String UPLOAD_CAPTIVE_BANK              = BASE_PATH + "/CAPTIVE/CoverLetter";
	public static final String UPLOAD_CAPTIVE_SELF_DECLARATION  = BASE_PATH + "/CAPTIVE/SelfDeclarationDocument";
	
	public static final String UPLOAD_CAPTIVE_SELF_DECLARATION_TRAINING  = BASE_PATH + "/CAPTIVE/SelfDeclarationTraining";
	public static final String UPLOAD_FORM1  = BASE_PATH + "/CAPTIVE/CoverLetter";
	public static final String UPLOAD_FORM2  = BASE_PATH + "/CAPTIVE/AuthorityCertificate";
	
	public static final String UPLOAD_CAPTIVE_RESIDENTIAL_FACILITY  = BASE_PATH + "/CAPTIVE/ResidentialFacilitiesDocument"; 
	public static final String UPLOAD_CAPTIVE_ASSESSMENT_PARAMETER  = BASE_PATH + "/CAPTIVE/AssessmentParameter"; 

	// Finance Upload Path
	public static final String UPLOAD_CAPTIVE_FINANCE           = BASE_PATH + "/FINANCE";

}
