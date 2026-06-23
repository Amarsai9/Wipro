package StepDef;
 
import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
 
public class Tester {
	@Given("I am a {string} tester")
	public void i_am_a_tester(String type) {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I am a "+ type +" tester");
	}
 
	@When("I apply for a job")
	public void i_apply_for_a_job() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I apply for a job");
	}
 
	@Then("I got {string} paid job")
	public void i_got_paid_job(String paid) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I got "+paid+" paid job");
	}
 
	@And("I am {string} satisfied with my salary")
	public void i_am_satisfied_with_my_salary(String self_satisfaction) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("I am "+self_satisfaction+" satisfied with my salary");
	}
 
	@But("my parents are {string} satisfied")
	public void my_parents_are_satisfied(String parents_satisfaction) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("my parents are "+parents_satisfaction+" satisfied");
		System.out.println("--------------------------------------");
	}
 
}