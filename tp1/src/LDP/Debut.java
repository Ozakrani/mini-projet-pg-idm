/**
 */
package LDP;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Debut</b></em>'.
 * <!-- end-user-doc -->
 *
 *
 * @see LDP.LDPPackage#getDebut()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='premiereActivite'"
 * @generated
 */
public interface Debut extends PseudoEtat {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.reference.precedente.oclIsUndefined()'"
	 * @generated
	 */
	boolean premiereActivite(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Debut
