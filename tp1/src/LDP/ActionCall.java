/**
 */
package LDP;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Action Call</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.ActionCall#getMethodName <em>Method Name</em>}</li>
 *   <li>{@link LDP.ActionCall#getResultVar <em>Result Var</em>}</li>
 *   <li>{@link LDP.ActionCall#getObjectName <em>Object Name</em>}</li>
 *   <li>{@link LDP.ActionCall#getParameters <em>Parameters</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getActionCall()
 * @model
 * @generated
 */
public interface ActionCall extends Action {
	/**
	 * Returns the value of the '<em><b>Method Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Method Name</em>' attribute.
	 * @see #setMethodName(String)
	 * @see LDP.LDPPackage#getActionCall_MethodName()
	 * @model required="true"
	 * @generated
	 */
	String getMethodName();

	/**
	 * Sets the value of the '{@link LDP.ActionCall#getMethodName <em>Method Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Method Name</em>' attribute.
	 * @see #getMethodName()
	 * @generated
	 */
	void setMethodName(String value);

	/**
	 * Returns the value of the '<em><b>Result Var</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Result Var</em>' attribute.
	 * @see #setResultVar(String)
	 * @see LDP.LDPPackage#getActionCall_ResultVar()
	 * @model
	 * @generated
	 */
	String getResultVar();

	/**
	 * Sets the value of the '{@link LDP.ActionCall#getResultVar <em>Result Var</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Result Var</em>' attribute.
	 * @see #getResultVar()
	 * @generated
	 */
	void setResultVar(String value);

	/**
	 * Returns the value of the '<em><b>Object Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Object Name</em>' attribute.
	 * @see #setObjectName(String)
	 * @see LDP.LDPPackage#getActionCall_ObjectName()
	 * @model required="true"
	 * @generated
	 */
	String getObjectName();

	/**
	 * Sets the value of the '{@link LDP.ActionCall#getObjectName <em>Object Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Object Name</em>' attribute.
	 * @see #getObjectName()
	 * @generated
	 */
	void setObjectName(String value);

	/**
	 * Returns the value of the '<em><b>Parameters</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Parameters</em>' attribute list.
	 * @see LDP.LDPPackage#getActionCall_Parameters()
	 * @model
	 * @generated
	 */
	EList<String> getParameters();

} // ActionCall
