/**
 */
package LDP.tests;

import LDP.LDPFactory;
import LDP.PseudoEtat;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Pseudo Etat</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class PseudoEtatTest extends TestCase {

	/**
	 * The fixture for this Pseudo Etat test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PseudoEtat fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(PseudoEtatTest.class);
	}

	/**
	 * Constructs a new Pseudo Etat test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PseudoEtatTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Pseudo Etat test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(PseudoEtat fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Pseudo Etat test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PseudoEtat getFixture() {
		return fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(LDPFactory.eINSTANCE.createPseudoEtat());
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#tearDown()
	 * @generated
	 */
	@Override
	protected void tearDown() throws Exception {
		setFixture(null);
	}

} //PseudoEtatTest
