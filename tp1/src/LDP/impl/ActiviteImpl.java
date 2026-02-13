/**
 */
package LDP.impl;

import LDP.Action;
import LDP.Activite;
import LDP.LDPPackage;
import LDP.LDPTables;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.classifier.ClassifierAllInstancesOperation;

import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;

import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.SetValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Activite</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link LDP.impl.ActiviteImpl#getName <em>Name</em>}</li>
 *   <li>{@link LDP.impl.ActiviteImpl#getSuivante <em>Suivante</em>}</li>
 *   <li>{@link LDP.impl.ActiviteImpl#getPrecedente <em>Precedente</em>}</li>
 *   <li>{@link LDP.impl.ActiviteImpl#getActions <em>Actions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ActiviteImpl extends MinimalEObjectImpl.Container implements Activite {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The cached value of the '{@link #getSuivante() <em>Suivante</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSuivante()
	 * @generated
	 * @ordered
	 */
	protected Activite suivante;

	/**
	 * The cached value of the '{@link #getPrecedente() <em>Precedente</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrecedente()
	 * @generated
	 * @ordered
	 */
	protected Activite precedente;

	/**
	 * The cached value of the '{@link #getActions() <em>Actions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActions()
	 * @generated
	 * @ordered
	 */
	protected EList<Action> actions;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ActiviteImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LDPPackage.Literals.ACTIVITE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.ACTIVITE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Activite getSuivante() {
		if (suivante != null && suivante.eIsProxy()) {
			InternalEObject oldSuivante = (InternalEObject)suivante;
			suivante = (Activite)eResolveProxy(oldSuivante);
			if (suivante != oldSuivante) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, LDPPackage.ACTIVITE__SUIVANTE, oldSuivante, suivante));
			}
		}
		return suivante;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Activite basicGetSuivante() {
		return suivante;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetSuivante(Activite newSuivante, NotificationChain msgs) {
		Activite oldSuivante = suivante;
		suivante = newSuivante;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, LDPPackage.ACTIVITE__SUIVANTE, oldSuivante, newSuivante);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSuivante(Activite newSuivante) {
		if (newSuivante != suivante) {
			NotificationChain msgs = null;
			if (suivante != null)
				msgs = ((InternalEObject)suivante).eInverseRemove(this, LDPPackage.ACTIVITE__PRECEDENTE, Activite.class, msgs);
			if (newSuivante != null)
				msgs = ((InternalEObject)newSuivante).eInverseAdd(this, LDPPackage.ACTIVITE__PRECEDENTE, Activite.class, msgs);
			msgs = basicSetSuivante(newSuivante, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.ACTIVITE__SUIVANTE, newSuivante, newSuivante));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Activite getPrecedente() {
		if (precedente != null && precedente.eIsProxy()) {
			InternalEObject oldPrecedente = (InternalEObject)precedente;
			precedente = (Activite)eResolveProxy(oldPrecedente);
			if (precedente != oldPrecedente) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, LDPPackage.ACTIVITE__PRECEDENTE, oldPrecedente, precedente));
			}
		}
		return precedente;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Activite basicGetPrecedente() {
		return precedente;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPrecedente(Activite newPrecedente, NotificationChain msgs) {
		Activite oldPrecedente = precedente;
		precedente = newPrecedente;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, LDPPackage.ACTIVITE__PRECEDENTE, oldPrecedente, newPrecedente);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPrecedente(Activite newPrecedente) {
		if (newPrecedente != precedente) {
			NotificationChain msgs = null;
			if (precedente != null)
				msgs = ((InternalEObject)precedente).eInverseRemove(this, LDPPackage.ACTIVITE__SUIVANTE, Activite.class, msgs);
			if (newPrecedente != null)
				msgs = ((InternalEObject)newPrecedente).eInverseAdd(this, LDPPackage.ACTIVITE__SUIVANTE, Activite.class, msgs);
			msgs = basicSetPrecedente(newPrecedente, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.ACTIVITE__PRECEDENTE, newPrecedente, newPrecedente));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Action> getActions() {
		if (actions == null) {
			actions = new EObjectContainmentEList<Action>(Action.class, this, LDPPackage.ACTIVITE__ACTIONS);
		}
		return actions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean pasDansSuivant(final Activite act) {
		/**
		 *
		 * if self.suivante.oclIsUndefined()
		 * then true
		 * else
		 *   if self.suivante = act
		 *   then false
		 *   else self.suivante.pasDansSuivant(act)
		 *   endif
		 * endif
		 */
		final /*@NonInvalid*/ Activite suivante = this.getSuivante();
		final /*@NonInvalid*/ boolean oclIsUndefined = suivante == null;
		/*@Thrown*/ boolean IF_oclIsUndefined;
		if (oclIsUndefined) {
			IF_oclIsUndefined = true;
		}
		else {
			final /*@NonInvalid*/ boolean eq = act.equals(suivante);
			/*@Thrown*/ boolean IF_eq;
			if (eq) {
				IF_eq = false;
			}
			else {
				if (suivante == null) {
					throw new InvalidValueException("Null source for \'LDP::Activite::pasDansSuivant(LDP::Activite[1]) : Boolean[1]\'");
				}
				final /*@Thrown*/ boolean pasDansSuivant = suivante.pasDansSuivant(act);
				IF_eq = pasDansSuivant;
			}
			IF_oclIsUndefined = IF_eq;
		}
		return IF_oclIsUndefined;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean nomUnique(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Activite::nomUnique";
		try {
			/**
			 *
			 * inv nomUnique:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[1] = Activite.allInstances()
			 *         ->one(a | a.name = self.name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, LDPPackage.Literals.ACTIVITE___NOM_UNIQUE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, LDPTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ org.eclipse.ocl.pivot.Class TYP_LDP_c_c_Activite = idResolver.getClass(LDPTables.CLSSid_Activite, null);
				final /*@NonInvalid*/ SetValue allInstances = ClassifierAllInstancesOperation.INSTANCE.evaluate(executor, LDPTables.SET_CLSSid_Activite, TYP_LDP_c_c_Activite);
				/*@Thrown*/ boolean accumulator = ValueUtil.FALSE_VALUE;
				Iterator<Object> ITERATOR_a = allInstances.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR_a.hasNext()) {
						result = accumulator;
						break;
					}
					/*@NonInvalid*/ Activite a = (Activite)ITERATOR_a.next();
					/**
					 * a.name = self.name
					 */
					final /*@NonInvalid*/ String name = a.getName();
					final /*@NonInvalid*/ String name_0 = this.getName();
					final /*@NonInvalid*/ boolean eq = name.equals(name_0);
					//
					if (eq) {			// Carry on till something found
						if (accumulator) {
							result = false;
							break;
						}
						else {
							accumulator = true;
						}
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, LDPTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean pasDeCycle(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Activite::pasDeCycle";
		try {
			/**
			 *
			 * inv pasDeCycle:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.pasDansSuivant(self)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, LDPPackage.Literals.ACTIVITE___PAS_DE_CYCLE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, LDPTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ boolean result = this.pasDansSuivant(this);
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, LDPTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case LDPPackage.ACTIVITE__SUIVANTE:
				if (suivante != null)
					msgs = ((InternalEObject)suivante).eInverseRemove(this, LDPPackage.ACTIVITE__PRECEDENTE, Activite.class, msgs);
				return basicSetSuivante((Activite)otherEnd, msgs);
			case LDPPackage.ACTIVITE__PRECEDENTE:
				if (precedente != null)
					msgs = ((InternalEObject)precedente).eInverseRemove(this, LDPPackage.ACTIVITE__SUIVANTE, Activite.class, msgs);
				return basicSetPrecedente((Activite)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case LDPPackage.ACTIVITE__SUIVANTE:
				return basicSetSuivante(null, msgs);
			case LDPPackage.ACTIVITE__PRECEDENTE:
				return basicSetPrecedente(null, msgs);
			case LDPPackage.ACTIVITE__ACTIONS:
				return ((InternalEList<?>)getActions()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case LDPPackage.ACTIVITE__NAME:
				return getName();
			case LDPPackage.ACTIVITE__SUIVANTE:
				if (resolve) return getSuivante();
				return basicGetSuivante();
			case LDPPackage.ACTIVITE__PRECEDENTE:
				if (resolve) return getPrecedente();
				return basicGetPrecedente();
			case LDPPackage.ACTIVITE__ACTIONS:
				return getActions();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case LDPPackage.ACTIVITE__NAME:
				setName((String)newValue);
				return;
			case LDPPackage.ACTIVITE__SUIVANTE:
				setSuivante((Activite)newValue);
				return;
			case LDPPackage.ACTIVITE__PRECEDENTE:
				setPrecedente((Activite)newValue);
				return;
			case LDPPackage.ACTIVITE__ACTIONS:
				getActions().clear();
				getActions().addAll((Collection<? extends Action>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case LDPPackage.ACTIVITE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case LDPPackage.ACTIVITE__SUIVANTE:
				setSuivante((Activite)null);
				return;
			case LDPPackage.ACTIVITE__PRECEDENTE:
				setPrecedente((Activite)null);
				return;
			case LDPPackage.ACTIVITE__ACTIONS:
				getActions().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case LDPPackage.ACTIVITE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case LDPPackage.ACTIVITE__SUIVANTE:
				return suivante != null;
			case LDPPackage.ACTIVITE__PRECEDENTE:
				return precedente != null;
			case LDPPackage.ACTIVITE__ACTIONS:
				return actions != null && !actions.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case LDPPackage.ACTIVITE___PAS_DANS_SUIVANT__ACTIVITE:
				return pasDansSuivant((Activite)arguments.get(0));
			case LDPPackage.ACTIVITE___NOM_UNIQUE__DIAGNOSTICCHAIN_MAP:
				return nomUnique((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case LDPPackage.ACTIVITE___PAS_DE_CYCLE__DIAGNOSTICCHAIN_MAP:
				return pasDeCycle((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //ActiviteImpl
