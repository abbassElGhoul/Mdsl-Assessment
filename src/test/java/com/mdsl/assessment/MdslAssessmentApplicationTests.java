package com.mdsl.assessment;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// test-only signing key, so the context loads without the JWT_SECRET environment variable
@SpringBootTest(properties = "assessment.mdsl.jwtSecret=test-only-signing-key-not-used-anywhere-else")
class MdslAssessmentApplicationTests {

	@Test
	void contextLoads() {
	}

}
