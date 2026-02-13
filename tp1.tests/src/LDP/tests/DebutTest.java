/**
 */
package LDP.tests;

import LDP.Debut;
import LDP.LDPFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Debut</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following operations are tested:
 * <ul>
 *   <li>{@link LDP.Debut#premiereActivite(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Premiere Activite</em>}</li>
 * </ul>
 * </p>
 * @generated
 */
public class DebutTest extends PseudoEtatTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(DebutTest.class);
	}

	/**
	 * Constructs a new Debut test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DebutTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Debut test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Debut getFixture() {
		return (Debut)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(LDPFactory.eINSTANCE.createDebut());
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

	/**
	 * Tests the '{@link LDP.Debut#premiereActivite(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Premiere Activite</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see LDP.Debut#premiereActivite(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	public void testPremiereActivite__DiagnosticChain_Map() {
		// TODO: implement this operation test method
		// Ensure that you remove @generated or mark it @generated NOT
		fail();
	}

} //DebutTest
