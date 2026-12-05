package com.example.crudwithvaadin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApplicationInfoController {

	@GetMapping("/api/info")
	public ApplicationInfo info() {
		return new ApplicationInfo("73597", "First-Java-CRUD-REST", "1.0.0");
	}

	public record ApplicationInfo(String studentId, String applicationName, String version) {}
}
