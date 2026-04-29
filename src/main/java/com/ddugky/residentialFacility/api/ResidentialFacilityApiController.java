package com.ddugky.residentialFacility.api;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ddugky.helper.Response;

@RestController
@RequestMapping("/ddugky")
public class ResidentialFacilityApiController {

	@Value("${LIVE_SERVER_PATH}")
	private String LIVE_SERVER_PATH;

	@Autowired
	ResidentialFacilityApiService residentialFacilityApiService;

	@GetMapping("/getResFacilityData")
	public ResponseEntity<?> getResFacilityData(String type, String commonVar1, String commonVar2) {
		Response<Map<String, Object>> response = residentialFacilityApiService.getResFacilityData(type, commonVar1,
				commonVar2);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getFacilityData")
	public ResponseEntity<?> getFacilityData(Integer facilityId) {
		Response<Map<String, Object>> response = residentialFacilityApiService.getFacilityData(facilityId);
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getDataAtQTeam")
	public ResponseEntity<?> getDataAtQTeam() {
		Response<Map<String, Object>> response = residentialFacilityApiService.getDataAtQTeam();
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getDataAtSrlm")
	public ResponseEntity<?> getDataAtSrlm() {
		Response<Map<String, Object>> response = residentialFacilityApiService.getDataAtSrlm();
		return new ResponseEntity<Response<Map<String, Object>>>(response, HttpStatus.OK);
	}

	@GetMapping("/getPdfFilesFacility")
	public ResponseEntity<?> getPdfFilesFacility(@RequestParam String facilityId, String form, String file) {

		String basePath = "";

		if (form.equals("1")) {
			basePath = "FIRSTFORM/";
		} else if (form.equals("2")) {
			basePath = "SECONDFORM/";
		} else if (form.equals("3")) {
			basePath = "THIRDFORM/";
		} else if (form.equals("4")) {
			basePath = "FOURTHFORM/";
		} else if (form.equals("5")) {
			basePath = "FIFTHFORM/";
		} else if (form.equals("6")) {
			basePath = "";
		} else if (form.equals("7")) {
			basePath = "SEVENTHFORM/";
		} else if (form.equals("8")) {
			basePath = "EIGHTHFORM/";
		} else if (form.equals("9")) {
			basePath = "NINTHFORM/";
		} else if (form.equals("10")) {
			basePath = "TENTHFORM/";
		}

		String path = LIVE_SERVER_PATH + "ERP/RESIDENTIAL_FACILITY/" + basePath + facilityId + "_" + file + ".pdf";

		System.err.println(path);

		// +File.separator ;
		File pdfFile = new File(path);

		if (!pdfFile.exists() || !pdfFile.isFile() || !pdfFile.canRead()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
		}
		try {
			// Create a FileSystemResource
			Resource resource = new FileSystemResource(pdfFile);
			// Get the content type for PDF
			//String contentType = MediaType.APPLICATION_PDF_VALUE; // Explicitly set content type to PDF
			long contentLength = Files.size(pdfFile.toPath());
			// Set headers for the response
			HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + pdfFile.getName());
			headers.add(HttpHeaders.CONTENT_LENGTH, String.valueOf(contentLength));
			// Return the resource
			return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF).body(resource);
		} catch (IOException e) {
			// Handle IO exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

}
