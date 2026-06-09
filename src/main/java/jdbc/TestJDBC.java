package jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TestJDBC implements CommandLineRunner {
	@Autowired
	CategoryManager cats;
	 

	@Autowired
	SJIDemo sjiDemo;

	public static void main(String[] args) {
		SpringApplication.run(TestJDBC.class, args);
	}
	
	
	public void run(String... args) {}
	{
		
		cats.printCategoryAvgPrice();
		
	}

}
