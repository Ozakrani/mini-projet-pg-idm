/**
 */
package LDP.util;

import LDP.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see LDP.LDPPackage
 * @generated
 */
public class LDPValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final LDPValidator INSTANCE = new LDPValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "LDP";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Une Seule Sans Precedente' of 'Processus'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PROCESSUS__UNE_SEULE_SANS_PRECEDENTE = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Une Seule Sans Suivante' of 'Processus'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PROCESSUS__UNE_SEULE_SANS_SUIVANTE = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Nom Unique' of 'Activite'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ACTIVITE__NOM_UNIQUE = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Pas De Cycle' of 'Activite'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ACTIVITE__PAS_DE_CYCLE = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Premiere Activite' of 'Debut'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int DEBUT__PREMIERE_ACTIVITE = 5;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 5;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LDPValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return LDPPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case LDPPackage.PROCESSUS:
				return validateProcessus((Processus)value, diagnostics, context);
			case LDPPackage.ACTIVITE:
				return validateActivite((Activite)value, diagnostics, context);
			case LDPPackage.PSEUDO_ETAT:
				return validatePseudoEtat((PseudoEtat)value, diagnostics, context);
			case LDPPackage.DEBUT:
				return validateDebut((Debut)value, diagnostics, context);
			case LDPPackage.FIN:
				return validateFin((Fin)value, diagnostics, context);
			case LDPPackage.ACTION:
				return validateAction((Action)value, diagnostics, context);
			case LDPPackage.ACTION_INIT:
				return validateActionInit((ActionInit)value, diagnostics, context);
			case LDPPackage.ACTION_OBJECT:
				return validateActionObject((ActionObject)value, diagnostics, context);
			case LDPPackage.ACTION_CALL:
				return validateActionCall((ActionCall)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProcessus(Processus processus, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(processus, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validateProcessus_uneSeuleSansSuivante(processus, diagnostics, context);
		if (result || diagnostics != null) result &= validateProcessus_uneSeuleSansPrecedente(processus, diagnostics, context);
		return result;
	}

	/**
	 * Validates the uneSeuleSansSuivante constraint of '<em>Processus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProcessus_uneSeuleSansSuivante(Processus processus, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return processus.uneSeuleSansSuivante(diagnostics, context);
	}

	/**
	 * Validates the uneSeuleSansPrecedente constraint of '<em>Processus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProcessus_uneSeuleSansPrecedente(Processus processus, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return processus.uneSeuleSansPrecedente(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActivite(Activite activite, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(activite, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validateActivite_pasDeCycle(activite, diagnostics, context);
		if (result || diagnostics != null) result &= validateActivite_nomUnique(activite, diagnostics, context);
		return result;
	}

	/**
	 * Validates the pasDeCycle constraint of '<em>Activite</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActivite_pasDeCycle(Activite activite, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return activite.pasDeCycle(diagnostics, context);
	}

	/**
	 * Validates the nomUnique constraint of '<em>Activite</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActivite_nomUnique(Activite activite, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return activite.nomUnique(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePseudoEtat(PseudoEtat pseudoEtat, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(pseudoEtat, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDebut(Debut debut, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(debut, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(debut, diagnostics, context);
		if (result || diagnostics != null) result &= validateDebut_premiereActivite(debut, diagnostics, context);
		return result;
	}

	/**
	 * Validates the premiereActivite constraint of '<em>Debut</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDebut_premiereActivite(Debut debut, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return debut.premiereActivite(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateFin(Fin fin, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(fin, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAction(Action action, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(action, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActionInit(ActionInit actionInit, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(actionInit, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActionObject(ActionObject actionObject, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(actionObject, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateActionCall(ActionCall actionCall, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(actionCall, diagnostics, context);
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //LDPValidator
