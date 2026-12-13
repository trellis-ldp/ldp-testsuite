package org.w3.ldp.testsuite.vocab;

import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.rdf.model.ResourceFactory;

public class Earl {

	public static final String NAMESPACE = "http://www.w3.org/ns/earl#";

	/* List of Earl Resources */
	public final static Resource TestResult = resource(NAMESPACE + "TestResult");
	public final static Resource TestCase = resource(NAMESPACE
			+ "TestCase");

	public final static Resource TestSubject = resource(NAMESPACE + "TestSubject");
	public final static Resource Assertion = resource(NAMESPACE + "Assertion");

	public final static Resource Assertor = resource(NAMESPACE + "Assertor");

	public final static Resource Software = resource(NAMESPACE + "Software");

	/* List of Earl Properties */
	public final static Property automatic = property(NAMESPACE + "automatic");
	public final static Property manual = property(NAMESPACE + "manual");
	public final static Property notTested = property(NAMESPACE + "notTested");

	public final static Property testResult = property(NAMESPACE + "result");
	public final static Property testSubject = property(NAMESPACE + "subject");

	public final static Property outcome = property(NAMESPACE + "outcome");

	public final static Property test = property(NAMESPACE + "test");

	public final static Property mode = property(NAMESPACE + "mode");
	public final static Property auto = property(NAMESPACE + "automatic");

	public final static Property assertedBy = property(NAMESPACE + "assertedBy");

	// Outcome values, see http://www.w3.org/TR/EARL10-Schema/#OutcomeValue
	public final static Property passed = property(NAMESPACE + "passed");
	public final static Property failed = property(NAMESPACE + "failed");
	public final static Property untested = property(NAMESPACE + "untested");
	public final static Property inapplicable = property(NAMESPACE + "inapplicable");
	public final static Property cantTess = property(NAMESPACE + "cantTell");
	
	protected static final Property property(String name) {
		return ResourceFactory.createProperty(name);
	}

	protected static final Resource resource(String name) {
		return ResourceFactory.createResource(name);
	}

}
