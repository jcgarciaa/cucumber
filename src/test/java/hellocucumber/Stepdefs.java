package hellocucumber;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.util.StreamUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;

public class Stepdefs {
	private String today;
	private String actualAnswer;
	private MultipartFile secureRenderFile;

//	@Given("today is Sunday")
//	public void today_is_Sunday() {
//		today = "Sunday";
//	}
//
//	@Given("today is Friday")
//	public void today_is_Friday() {
//		today = "Friday";
//	}

	@Given("today is {string}")
	public void today_is(String today) {
		this.today = today;
	}

	@When("I ask whether it's Friday yet")
	public void i_ask_whether_it_s_Friday_yet() {
		actualAnswer = IsItFriday.isItFriday(today);
	}

	@Then("I should be told {string}")
	public void i_should_be_told(String expectedAnswer) {
		assertEquals(expectedAnswer, actualAnswer);
	}


	@Given("^I have a \"([^\"]*)\" file to process$")
	public void I_have_a_file_to_process(String option) throws Throwable {
		String path;
		if (option.equals("valid")) {
			path = "payloads/securerender/valid-input-file.csv";
		} else if (option.equals("empty")) {
			path = "payloads/securerender/empty-input-file.csv";
		} else {
			path = "payloads/securerender/invalid-input-file.csv";
		}
		secureRenderFile = new MockMultipartFile("testfile.csv", );
	}
}

class IsItFriday {
	static String isItFriday(String today) {
		return today.equals("Friday") ? "TGIF" : "Nope";
	}
}

class Resources {

	public static InputStream loadAsInputStream(String path) {
		return loadAsInputStream(new ClassPathResource(path));
	}

	public static InputStream loadAsInputStream(Resource resource) {
		try (InputStream stream = resource.getInputStream()) {
			return stream;
		} catch (IOException x) {
			throw new RuntimeException(x);
		}
	}

}
