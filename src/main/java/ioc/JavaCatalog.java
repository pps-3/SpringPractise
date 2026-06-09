package ioc;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
//@Lazy
//@Scope(scopeName="prototype")
public class JavaCatalog implements Catalog {

	public JavaCatalog() {
	    System.out.println("JavaCatalog()");
	}
	@Override
	public List<String> getBooks() {
		return List.of("Java Reference", "JPA with Hibernate");
	}

}
