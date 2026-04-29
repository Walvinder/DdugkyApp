package com.ddugky.residentialFacility;

import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.ddugky.helper.Response;
import com.ddugky.residentialFacility.requestEntity.FifthAndEighthFormRequest;
import com.ddugky.residentialFacility.requestEntity.FirstFacilityRequestEntity;
import com.ddugky.residentialFacility.requestEntity.FourthLivingAreaRequestEntity;
import com.ddugky.residentialFacility.requestEntity.NinthFormRequestEntity;
import com.ddugky.residentialFacility.requestEntity.QTeamAndSrlmDataRequest;
import com.ddugky.residentialFacility.requestEntity.SecondInfrastructureDetails;
import com.ddugky.residentialFacility.requestEntity.SeventhRequestEntity;
import com.ddugky.residentialFacility.requestEntity.TenthRequestEntity;
import com.ddugky.residentialFacility.requestEntity.ThirdConformanceOfStandard;

public interface ResidentialFacilityService {

	

	Response<Map<String, Object>> firstStepData(MultipartFile empLetterFile, MultipartFile policeVerificationFile,
			FirstFacilityRequestEntity facility);

	Response<Map<String, Object>> secondStep(MultipartFile selfDeclaration, MultipartFile buildingPlan,
			MultipartFile photosBuilding, MultipartFile photosWalls, SecondInfrastructureDetails infrastructure,
			String facilityId);

	Response<Map<String, Object>> saveThirdStep(ThirdConformanceOfStandard thirdFormDataDTO, String facilityId,
			MultipartFile leakagesProof, MultipartFile conformanceDDUProof, MultipartFile protectionStairsProof,
			MultipartFile circulatingAreaProof, MultipartFile corridorProof, MultipartFile securingWiresDoneProof,
			MultipartFile switchBoardsPanelBoardsProof, MultipartFile hostelNameBoardproof,
			MultipartFile studentEntitlementBoardproof, MultipartFile contactDetailImportantPeopleproof,
			MultipartFile basicInformationBoardproof, MultipartFile foodSpecificationBoardproof);

	Response<Map<String, Object>> saveFourthStep(FourthLivingAreaRequestEntity fourthFormData, String facilityId,
			MultipartFile typeOfRoofFile, MultipartFile falseCeilingFile, MultipartFile ceilingHeightFile,
			MultipartFile areaFile, MultipartFile windowAreaFile, MultipartFile airConditioningFile,
			MultipartFile cotFile, MultipartFile mattressFile, MultipartFile bedSheetFile, MultipartFile storageFile,
			MultipartFile infoBoardFile, MultipartFile lightsFile, MultipartFile fansFile);

	Response<Map<String, Object>> saveFifthStep(FifthAndEighthFormRequest req);

	Response<Map<String, Object>> saveSeventhStep(SeventhRequestEntity nonLiving, MultipartFile recreationFile,
			MultipartFile kitchenFile, String facilityId);

	Response<Map<String, Object>> saveEighthStep(FifthAndEighthFormRequest req);

	Response<Map<String, Object>> saveNinthStep(MultipartFile hostelsSeparatedNineFile,
			MultipartFile wardenCaretakerNineFile, MultipartFile securityGuardsNineFile,
			MultipartFile maleDoctorNineFile, NinthFormRequestEntity hostelData, String facilityId);

	Response<Map<String, Object>> saveTenthStep(MultipartFile safeDrinkingFile, MultipartFile firstAidKitFile,
			MultipartFile fireFightingFile, MultipartFile biometricDeviceFile, MultipartFile powerBackupFile,
			MultipartFile grievanceRegisterFile, TenthRequestEntity supportFacility, String facilityId);

	Response<Map<String, Object>> qteamAction(QTeamAndSrlmDataRequest req);

	Response<Map<String, Object>> srlmAction(QTeamAndSrlmDataRequest req);

	

}
