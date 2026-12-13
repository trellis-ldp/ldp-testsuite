package org.w3.ldp.testsuite.vocab;

import org.apache.jena.rdf.model.Resource;
import org.apache.jena.rdf.model.ResourceFactory;

/**
 * W3C Linked Data Platform (LDP).
 * <p>
 * This ontology provides an informal representation of the concepts and
 * terms as defined in the LDP specification. Consult the LDP
 * specification for normative reference..
 * </p>
 * Namespace Ldp.
 * Prefix: {@code <http://www.w3.org/ns/ldp#>}
 *
 * @see <a href="http://www.w3.org/2012/ldp">http://www.w3.org/2012/ldp</a>
 * @see <a href="http://www.w3.org/TR/ldp-ucr/">http://www.w3.org/TR/ldp-ucr/</a>
 * @see <a href="http://www.w3.org/TR/ldp/">http://www.w3.org/TR/ldp/</a>
 * @see <a href="http://www.w3.org/2011/09/LinkedData/">http://www.w3.org/2011/09/LinkedData/</a>
 */
public class LDP {

	/**
	 * {@code http://www.w3.org/ns/ldp#} *
	 */
	public static final String NAMESPACE = "http://www.w3.org/ns/ldp#";

	/**
	 * {@code ldp} *
	 */
	public static final String PREFIX = "ldp";

	public static final String LDPT_PREFIX = "ldpt";
	public static final String LDPT_NAMESPACE = "http://w3c.github.io/ldp-testsuite/manifest#";
	
	/**
	 * BasicContainer
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#BasicContainer}.
	 * </p>
	 * An LDPC that uses a predefined predicate to simply link to its
	 * contained resources.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#BasicContainer">BasicContainer</a>
	 */
	public static final Resource BasicContainer;

	/**
	 * Container
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#Container}.
	 * </p>
	 * A Linked Data Platform RDF Source (LDP-RS) that also conforms to
	 * additional patterns and conventions for managing membership. Readers
	 * should refer to the specification defining this ontology for the list
	 * of behaviors associated with it.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#Container">Container</a>
	 */
	public static final Resource Container;

	/**
	 * contains
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#contains}.
	 * </p>
	 * Links a container with resources created through the container.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#contains">contains</a>
	 */
	public static final Resource contains;

	/**
	 * DirectContainer
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#DirectContainer}.
	 * </p>
	 * An LDPC that is similar to a LDP-DC but it allows an indirection with
	 * the ability to list as member a resource, such as a URI representing a
	 * real-world object, that is different from the resource that is created
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#DirectContainer">DirectContainer</a>
	 */
	public static final Resource DirectContainer;

	/**
	 * hasMemberRelation
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#hasMemberRelation}.
	 * </p>
	 * Indicates which predicate is used in membership triples, and that the
	 * membership triple pattern is &lt; membership-constant-URI ,
	 * object-of-hasMemberRelation, member-URI &gt;.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#hasMemberRelation">hasMemberRelation</a>
	 */
	public static final Resource hasMemberRelation;

	/**
	 * IndirectContainer
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#IndirectContainer}.
	 * </p>
	 * An LDPC that has the flexibility of choosing what form the membership
	 * triples take.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#IndirectContainer">IndirectContainer</a>
	 */
	public static final Resource IndirectContainer;

	/**
	 * insertedContentRelation
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#insertedContentRelation}.
	 * </p>
	 * Indicates which triple in a creation request should be used as the
	 * member-URI value in the membership triple added when the creation
	 * request is successful.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#insertedContentRelation">insertedContentRelation</a>
	 */
	public static final Resource insertedContentRelation;

	/**
	 * isMemberOfRelation
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#isMemberOfRelation}.
	 * </p>
	 * Indicates which predicate is used in membership triples, and that the
	 * membership triple pattern is &lt; member-URI ,
	 * object-of-isMemberOfRelation, membership-constant-URI &gt;.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#isMemberOfRelation">isMemberOfRelation</a>
	 */
	public static final Resource isMemberOfRelation;

	/**
	 * member
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#member}.
	 * </p>
	 * LDP servers should use this predicate as the membership predicate if
	 * there is no obvious predicate from an application vocabulary to use.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#member">member</a>
	 */
	public static final Resource member;

	/**
	 * membershipResource
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#membershipResource}.
	 * </p>
	 * Indicates the membership-constant-URI in a membership triple.
	 * Depending upon the membership triple pattern a container uses, as
	 * indicated by the presence of ldp:hasMemberRelation or
	 * ldp:isMemberOfRelation, the membership-constant-URI might occupy
	 * either the subject or object position in membership triples.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#membershipResource">membershipResource</a>
	 */
	public static final Resource membershipResource;

	/**
	 * MemberSubject
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#MemberSubject}.
	 * </p>
	 * Used to indicate default and typical behavior for
	 * ldp:insertedContentRelation, where the member-URI value in the
	 * membership triple added when a creation request is successful is the
	 * URI assigned to the newly created resource.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#MemberSubject">MemberSubject</a>
	 */
	public static final Resource MemberSubject;

	/**
	 * NonRDFSource
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#NonRDFSource}.
	 * </p>
	 * A Linked Data Platform Resource (LDPR) whose state is NOT represented
	 * as RDF.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#NonRDFSource">NonRDFSource</a>
	 */
	public static final Resource NonRDFSource;

	/**
	 * PreferContainment
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#PreferContainment}.
	 * </p>
	 * URI identifying a LDPC's containment triples, for example to allow
	 * clients to express interest in receiving them.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#PreferContainment">PreferContainment</a>
	 */
	public static final Resource PreferContainment;

	/**
	 * PreferEmptyContainer
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#PreferEmptyContainer}.
	 * </p>
	 * URI identifying the subset of a LDPC's triples present in an empty
	 * LDPC, for example to allow clients to express interest in receiving
	 * them. Currently this excludes containment and membership triples, but
	 * in the future other exclusions might be added. This definition is
	 * written to automatically exclude those new classes of triples.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#PreferEmptyContainer">PreferEmptyContainer</a>
	 */
	public static final Resource PreferEmptyContainer;

	/**
	 * PreferMembership
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#PreferMembership}.
	 * </p>
	 * URI identifying a LDPC's membership triples, for example to allow
	 * clients to express interest in receiving them.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#PreferMembership">PreferMembership</a>
	 */
	public static final Resource PreferMembership;

	/**
	 * RDFSource
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#RDFSource}.
	 * </p>
	 * A Linked Data Platform Resource (LDPR) whose state is represented as
	 * RDF.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#RDFSource">RDFSource</a>
	 */
	public static final Resource RDFSource;

	/**
	 * Resource
	 * <p>
	 * {@code http://www.w3.org/ns/ldp#Resource}.
	 * </p>
	 * A HTTP-addressable resource whose lifecycle is managed by a LDP
	 * server.
	 *
	 * @see <a href="http://www.w3.org/ns/ldp#Resource">Resource</a>
	 */
	public static final Resource Resource;

	static {
		BasicContainer = ResourceFactory.createResource(LDP.NAMESPACE + "BasicContainer");
		Container = ResourceFactory.createResource(LDP.NAMESPACE + "Container");
		contains = ResourceFactory.createResource(LDP.NAMESPACE + "contains");
		DirectContainer = ResourceFactory.createResource(LDP.NAMESPACE + "DirectContainer");
		hasMemberRelation = ResourceFactory.createResource(LDP.NAMESPACE + "hasMemberRelation");
		IndirectContainer = ResourceFactory.createResource(LDP.NAMESPACE + "IndirectContainer");
		insertedContentRelation = ResourceFactory.createResource(LDP.NAMESPACE + "insertedContentRelation");
		isMemberOfRelation = ResourceFactory.createResource(LDP.NAMESPACE + "isMemberOfRelation");
		member = ResourceFactory.createResource(LDP.NAMESPACE + "member");
		membershipResource = ResourceFactory.createResource(LDP.NAMESPACE + "membershipResource");
		MemberSubject = ResourceFactory.createResource(LDP.NAMESPACE + "MemberSubject");
		NonRDFSource = ResourceFactory.createResource(LDP.NAMESPACE + "NonRDFSource");
		PreferContainment = ResourceFactory.createResource(LDP.NAMESPACE + "PreferContainment");
		PreferEmptyContainer = ResourceFactory.createResource(LDP.NAMESPACE + "PreferEmptyContainer");
		PreferMembership = ResourceFactory.createResource(LDP.NAMESPACE + "PreferMembership");
		RDFSource = ResourceFactory.createResource(LDP.NAMESPACE + "RDFSource");
		Resource = ResourceFactory.createResource(LDP.NAMESPACE + "Resource");
	}

	private LDP() {
		//static access only
	}

}
