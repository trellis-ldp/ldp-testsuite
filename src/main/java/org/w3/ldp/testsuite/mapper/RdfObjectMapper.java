package org.w3.ldp.testsuite.mapper;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

import com.apicatalog.jsonld.JsonLdError;
import com.apicatalog.jsonld.JsonLdOptions;
import jakarta.json.JsonArray;
import org.apache.commons.io.IOUtils;
import org.apache.jena.riot.system.jsonld.JenaToTitanium;
import org.apache.jena.sparql.core.DatasetGraphFactory;
import org.w3.ldp.testsuite.http.MediaTypes;
import org.w3.ldp.testsuite.matcher.HeaderMatchers;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFWriterI;
import io.restassured.mapper.ObjectMapper;
import io.restassured.mapper.ObjectMapperDeserializationContext;
import io.restassured.mapper.ObjectMapperSerializationContext;

public class RdfObjectMapper implements ObjectMapper {

	private static final String JSON_LD = "JSON-LD";

	private String baseURI;

	public RdfObjectMapper() {
		this.baseURI = "";
	}

	public RdfObjectMapper(String baseURI) {
		this.baseURI = baseURI;
	}

	private String getLang(String mediaType) {
		if (HeaderMatchers.isTurtleCompatibleContentType().matches(mediaType)) {
			return "TURTLE";
		} else if (MediaTypes.APPLICATION_RDF_XML.equals(mediaType)) {
			return "RDF/XML";
		} else if (HeaderMatchers.isJsonLdCompatibleContentType().matches(mediaType)) {
			return JSON_LD;
		}

		throw new IllegalArgumentException("Unsupported media type: " + mediaType);
	}

	@Override
	public Object deserialize(ObjectMapperDeserializationContext context) {
		String input = context.getDataToDeserialize().asString();
		Model m = ModelFactory.createDefaultModel();

		if (!input.isEmpty()) {
			m.read(IOUtils.toInputStream(input, StandardCharsets.UTF_8), baseURI, getLang(context.getContentType()));
		}

		return m;
	}

	@Override
	public Object serialize(ObjectMapperSerializationContext context) {
		Model model = context.getObjectToSerializeAs(Model.class);
		String lang = getLang(context.getContentType());

		if (JSON_LD.equals(lang)) {
			return serializeJsonLd(model);
		}

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		RDFWriterI rdfWriter = model.getWriter(lang);
		rdfWriter.setProperty("relativeURIs", "same-document");
		rdfWriter.setProperty("allowBadURIs", "true");
		rdfWriter.write(model, out, baseURI);

		return out.toByteArray();
	}

	/**
	 * Serialize a model as expanded JSON-LD.
	 *
	 * <p>Compaction turns the null relative URI into {@code "@id": null}, which
	 * is not valid JSON-LD. The expanded form keeps it as {@code "@id": ""}. It
	 * also has no context, so it means the same thing to a JSON-LD 1.0 and a
	 * JSON-LD 1.1 processor.
	 */
	private byte[] serializeJsonLd(Model model) {
		try {
			JsonArray json = JenaToTitanium.convert(DatasetGraphFactory.wrap(model.getGraph()), new JsonLdOptions());
			return json.toString().getBytes(StandardCharsets.UTF_8);
		} catch (JsonLdError e) {
			throw new IllegalStateException("Unable to serialize the model as JSON-LD", e);
		}
	}
}
