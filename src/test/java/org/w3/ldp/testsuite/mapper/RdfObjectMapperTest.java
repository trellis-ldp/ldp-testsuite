package org.w3.ldp.testsuite.mapper;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;

import com.sun.net.httpserver.HttpServer;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
import org.apache.jena.vocabulary.DCTerms;
import org.apache.jena.vocabulary.RDF;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Exercises the mapper through REST Assured against a local HTTP server, so that these tests also fail if REST
 * Assured cannot be used on the current JVM.
 */
public class RdfObjectMapperTest {

	private static final String EX = "http://example.com/ns#";

	private final AtomicReference<String> requestBody = new AtomicReference<>();
	private final AtomicReference<String> responseBody = new AtomicReference<>("");
	private final AtomicReference<String> responseType = new AtomicReference<>("text/turtle");
	private HttpServer server;
	private String url;

	@BeforeClass
	public void startServer() throws IOException {
		server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
		server.createContext("/", exchange -> {
			requestBody.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
			byte[] body = responseBody.get().getBytes(StandardCharsets.UTF_8);
			exchange.getResponseHeaders().set("Content-Type", responseType.get());
			exchange.sendResponseHeaders(200, body.length == 0 ? -1 : body.length);
			exchange.getResponseBody().write(body);
			exchange.close();
		});
		server.start();
		url = "http://" + server.getAddress().getHostString() + ":" + server.getAddress().getPort() + "/resource";
	}

	@AfterClass(alwaysRun = true)
	public void stopServer() {
		server.stop(0);
	}

	@DataProvider
	public Object[][] requestTypes() {
		return new Object[][] {
			{"text/turtle", Lang.TURTLE},
			{"application/ld+json", Lang.JSONLD11},
		};
	}

	@Test(dataProvider = "requestTypes")
	public void serializesNullRelativeUri(String mediaType, Lang lang) {
		given().contentType(mediaType).body(model(""), new RdfObjectMapper()).post(url);

		Model actual = ModelFactory.createDefaultModel();
		RDFParser.fromString(requestBody.get(), lang).base(url).parse(actual);
		assertTrue(actual.isIsomorphicWith(model(url)), "Unexpected request body: " + requestBody.get());
	}

	@Test
	public void serializesMultipleSubjectsAsJsonLd() {
		given().contentType("application/ld+json").body(linked(""), new RdfObjectMapper()).post(url);

		Model actual = ModelFactory.createDefaultModel();
		RDFParser.fromString(requestBody.get(), Lang.JSONLD11).base(url).parse(actual);
		assertTrue(actual.isIsomorphicWith(linked(url)), "Unexpected request body: " + requestBody.get());
	}

	@DataProvider
	public Object[][] jsonLdTypes() {
		return new Object[][] {
			{"application/ld+json"},
			{"application/ld+json; charset=utf-8"},
			{"application/ld+json;profile=\"http://www.w3.org/ns/json-ld#compacted\""},
			{"application/json"},
		};
	}

	@Test(dataProvider = "jsonLdTypes")
	public void readsJsonLd11(String mediaType) {
		// @version, @nest and type-scoped contexts were all introduced in JSON-LD 1.1
		respondWith(mediaType, """
			{
			  "@context": {
			    "@version": 1.1,
			    "ex": "http://example.com/ns#",
			    "details": "@nest",
			    "Bug": {"@id": "ex:Bug", "@context": {"severity": "ex:severity"}},
			    "title": {"@id": "http://purl.org/dc/terms/title", "@nest": "details"}
			  },
			  "@id": "",
			  "@type": "Bug",
			  "severity": "High",
			  "details": {"title": "A bug"}
			}""");

		Model actual = given().get(url).as(Model.class, new RdfObjectMapper(url));
		assertTrue(actual.isIsomorphicWith(model(url)), "Unexpected model: " + actual);
	}

	@Test
	public void readsEmptyResponse() {
		respondWith("text/turtle", "");
		assertEquals(given().get(url).as(Model.class, new RdfObjectMapper(url)).size(), 0);
	}

	private void respondWith(String mediaType, String body) {
		responseType.set(mediaType);
		responseBody.set(body);
	}

	private static Model model(String subject) {
		Model model = ModelFactory.createDefaultModel();
		model.createResource(subject)
			.addProperty(RDF.type, model.createResource(EX + "Bug"))
			.addProperty(model.createProperty(EX, "severity"), "High")
			.addProperty(DCTerms.title, "A bug");
		return model;
	}

	private static Model linked(String subject) {
		Model model = model(subject);
		Resource other = model.createResource(EX + "other").addProperty(DCTerms.title, "Autre", "fr");
		model.getResource(subject).addProperty(DCTerms.relation, other);
		return model;
	}
}
