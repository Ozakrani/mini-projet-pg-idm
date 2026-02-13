/**
 */
package LDP.tests;

import junit.framework.Test;
import junit.framework.TestSuite;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test suite for the '<em><b>LDP</b></em>' package.
 * <!-- end-user-doc -->
 * @generated
 */
public class LDPTests extends TestSuite {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(suite());
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static Test suite() {
		TestSuite suite = new LDPTests("LDP Tests");
		suite.addTestSuite(ProcessusTest.class);
		suite.addTestSuite(ActiviteTest.class);
		suite.addTestSuite(DebutTest.class);
		return suite;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LDPTests(String name) {
		super(name);
	}

} //LDPTests
