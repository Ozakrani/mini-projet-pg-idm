/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /tp1/metamodels/LDP.ecore
 * using:
 *   /tp1/metamodels/LDP.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package LDP;

// import LDP.LDPPackage;
// import LDP.LDPTables;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.ocl.pivot.ParameterTypes;
import org.eclipse.ocl.pivot.TemplateParameters;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.RootPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorType;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.TypeUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * LDPTables provides the dispatch tables for the LDP for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class LDPTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(LDPPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ RootPackageId PACKid_$metamodel$ = IdManager.getRootPackageId("$metamodel$");
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_LDP_s_1_0 = IdManager.getNsURIPackageId("http://LDP/1.0", null, LDPPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Action = LDPTables.PACKid_http_c_s_s_LDP_s_1_0.getClassId("Action", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Activite = LDPTables.PACKid_http_c_s_s_LDP_s_1_0.getClassId("Activite", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Class = LDPTables.PACKid_$metamodel$.getClassId("Class", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Debut = LDPTables.PACKid_http_c_s_s_LDP_s_1_0.getClassId("Debut", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Fin = LDPTables.PACKid_http_c_s_s_LDP_s_1_0.getClassId("Fin", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Processus = LDPTables.PACKid_http_c_s_s_LDP_s_1_0.getClassId("Processus", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_PseudoEtat = LDPTables.PACKid_http_c_s_s_LDP_s_1_0.getClassId("PseudoEtat", 0);
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_PRIMid_String = TypeId.ORDERED_SET.getSpecializedId(TypeId.STRING, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_Processus = TypeId.BAG.getSpecializedId(LDPTables.CLSSid_Processus, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_PseudoEtat = TypeId.BAG.getSpecializedId(LDPTables.CLSSid_PseudoEtat, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Action = TypeId.ORDERED_SET.getSpecializedId(LDPTables.CLSSid_Action, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Activite = TypeId.ORDERED_SET.getSpecializedId(LDPTables.CLSSid_Activite, false, ValueUtil.ONE_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId SET_CLSSid_Activite = TypeId.SET.getSpecializedId(LDPTables.CLSSid_Activite, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			LDPTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Action = new EcoreExecutorType(LDPPackage.Literals.ACTION, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorType _ActionCall = new EcoreExecutorType(LDPPackage.Literals.ACTION_CALL, PACKAGE, 0);
		public static final EcoreExecutorType _ActionInit = new EcoreExecutorType(LDPPackage.Literals.ACTION_INIT, PACKAGE, 0);
		public static final EcoreExecutorType _ActionObject = new EcoreExecutorType(LDPPackage.Literals.ACTION_OBJECT, PACKAGE, 0);
		public static final EcoreExecutorType _Activite = new EcoreExecutorType(LDPPackage.Literals.ACTIVITE, PACKAGE, 0);
		public static final EcoreExecutorType _Debut = new EcoreExecutorType(LDPPackage.Literals.DEBUT, PACKAGE, 0);
		public static final EcoreExecutorType _Fin = new EcoreExecutorType(LDPPackage.Literals.FIN, PACKAGE, 0);
		public static final EcoreExecutorType _Processus = new EcoreExecutorType(LDPPackage.Literals.PROCESSUS, PACKAGE, 0);
		public static final EcoreExecutorType _PseudoEtat = new EcoreExecutorType(LDPPackage.Literals.PSEUDO_ETAT, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Action,
			_ActionCall,
			_ActionInit,
			_ActionObject,
			_Activite,
			_Debut,
			_Fin,
			_Processus,
			_PseudoEtat
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Action__Action = new ExecutorFragment(Types._Action, LDPTables.Types._Action);
		private static final ExecutorFragment _Action__OclAny = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Action__OclElement = new ExecutorFragment(Types._Action, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ActionCall__Action = new ExecutorFragment(Types._ActionCall, LDPTables.Types._Action);
		private static final ExecutorFragment _ActionCall__ActionCall = new ExecutorFragment(Types._ActionCall, LDPTables.Types._ActionCall);
		private static final ExecutorFragment _ActionCall__OclAny = new ExecutorFragment(Types._ActionCall, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ActionCall__OclElement = new ExecutorFragment(Types._ActionCall, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ActionInit__Action = new ExecutorFragment(Types._ActionInit, LDPTables.Types._Action);
		private static final ExecutorFragment _ActionInit__ActionInit = new ExecutorFragment(Types._ActionInit, LDPTables.Types._ActionInit);
		private static final ExecutorFragment _ActionInit__OclAny = new ExecutorFragment(Types._ActionInit, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ActionInit__OclElement = new ExecutorFragment(Types._ActionInit, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ActionObject__Action = new ExecutorFragment(Types._ActionObject, LDPTables.Types._Action);
		private static final ExecutorFragment _ActionObject__ActionObject = new ExecutorFragment(Types._ActionObject, LDPTables.Types._ActionObject);
		private static final ExecutorFragment _ActionObject__OclAny = new ExecutorFragment(Types._ActionObject, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ActionObject__OclElement = new ExecutorFragment(Types._ActionObject, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Activite__Activite = new ExecutorFragment(Types._Activite, LDPTables.Types._Activite);
		private static final ExecutorFragment _Activite__OclAny = new ExecutorFragment(Types._Activite, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Activite__OclElement = new ExecutorFragment(Types._Activite, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Debut__Debut = new ExecutorFragment(Types._Debut, LDPTables.Types._Debut);
		private static final ExecutorFragment _Debut__OclAny = new ExecutorFragment(Types._Debut, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Debut__OclElement = new ExecutorFragment(Types._Debut, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Debut__PseudoEtat = new ExecutorFragment(Types._Debut, LDPTables.Types._PseudoEtat);

		private static final ExecutorFragment _Fin__Fin = new ExecutorFragment(Types._Fin, LDPTables.Types._Fin);
		private static final ExecutorFragment _Fin__OclAny = new ExecutorFragment(Types._Fin, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Fin__OclElement = new ExecutorFragment(Types._Fin, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Fin__PseudoEtat = new ExecutorFragment(Types._Fin, LDPTables.Types._PseudoEtat);

		private static final ExecutorFragment _Processus__OclAny = new ExecutorFragment(Types._Processus, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Processus__OclElement = new ExecutorFragment(Types._Processus, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Processus__Processus = new ExecutorFragment(Types._Processus, LDPTables.Types._Processus);

		private static final ExecutorFragment _PseudoEtat__OclAny = new ExecutorFragment(Types._PseudoEtat, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _PseudoEtat__OclElement = new ExecutorFragment(Types._PseudoEtat, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _PseudoEtat__PseudoEtat = new ExecutorFragment(Types._PseudoEtat, LDPTables.Types._PseudoEtat);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		public static final ParameterTypes _Activite = TypeUtil.createParameterTypes(LDPTables.Types._Activite);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		public static final ExecutorOperation _Activite__pasDansSuivant = new ExecutorOperation("pasDansSuivant", Parameters._Activite, Types._Activite,
			0, TemplateParameters.EMPTY_LIST, null);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Action__Activite__actions = new ExecutorPropertyWithImplementation("Activite", Types._Action, 0, new EcoreLibraryOppositeProperty(LDPPackage.Literals.ACTIVITE__ACTIONS));

		public static final ExecutorProperty _ActionCall__methodName = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_CALL__METHOD_NAME, Types._ActionCall, 0);
		public static final ExecutorProperty _ActionCall__objectName = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_CALL__OBJECT_NAME, Types._ActionCall, 1);
		public static final ExecutorProperty _ActionCall__parameters = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_CALL__PARAMETERS, Types._ActionCall, 2);
		public static final ExecutorProperty _ActionCall__resultVar = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_CALL__RESULT_VAR, Types._ActionCall, 3);

		public static final ExecutorProperty _ActionInit__type = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_INIT__TYPE, Types._ActionInit, 0);
		public static final ExecutorProperty _ActionInit__value = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_INIT__VALUE, Types._ActionInit, 1);
		public static final ExecutorProperty _ActionInit__variableName = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_INIT__VARIABLE_NAME, Types._ActionInit, 2);

		public static final ExecutorProperty _ActionObject__className = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_OBJECT__CLASS_NAME, Types._ActionObject, 0);
		public static final ExecutorProperty _ActionObject__variableName = new EcoreExecutorProperty(LDPPackage.Literals.ACTION_OBJECT__VARIABLE_NAME, Types._ActionObject, 1);

		public static final ExecutorProperty _Activite__actions = new EcoreExecutorProperty(LDPPackage.Literals.ACTIVITE__ACTIONS, Types._Activite, 0);
		public static final ExecutorProperty _Activite__name = new EcoreExecutorProperty(LDPPackage.Literals.ACTIVITE__NAME, Types._Activite, 1);
		public static final ExecutorProperty _Activite__precedente = new EcoreExecutorProperty(LDPPackage.Literals.ACTIVITE__PRECEDENTE, Types._Activite, 2);
		public static final ExecutorProperty _Activite__suivante = new EcoreExecutorProperty(LDPPackage.Literals.ACTIVITE__SUIVANTE, Types._Activite, 3);
		public static final ExecutorProperty _Activite__Processus__activiteCourante = new ExecutorPropertyWithImplementation("Processus", Types._Activite, 4, new EcoreLibraryOppositeProperty(LDPPackage.Literals.PROCESSUS__ACTIVITE_COURANTE));
		public static final ExecutorProperty _Activite__Processus__activites = new ExecutorPropertyWithImplementation("Processus", Types._Activite, 5, new EcoreLibraryOppositeProperty(LDPPackage.Literals.PROCESSUS__ACTIVITES));
		public static final ExecutorProperty _Activite__PseudoEtat__reference = new ExecutorPropertyWithImplementation("PseudoEtat", Types._Activite, 6, new EcoreLibraryOppositeProperty(LDPPackage.Literals.PSEUDO_ETAT__REFERENCE));

		public static final ExecutorProperty _Debut__Processus__debut = new ExecutorPropertyWithImplementation("Processus", Types._Debut, 0, new EcoreLibraryOppositeProperty(LDPPackage.Literals.PROCESSUS__DEBUT));

		public static final ExecutorProperty _Fin__Processus__fin = new ExecutorPropertyWithImplementation("Processus", Types._Fin, 0, new EcoreLibraryOppositeProperty(LDPPackage.Literals.PROCESSUS__FIN));

		public static final ExecutorProperty _Processus__activiteCourante = new EcoreExecutorProperty(LDPPackage.Literals.PROCESSUS__ACTIVITE_COURANTE, Types._Processus, 0);
		public static final ExecutorProperty _Processus__activites = new EcoreExecutorProperty(LDPPackage.Literals.PROCESSUS__ACTIVITES, Types._Processus, 1);
		public static final ExecutorProperty _Processus__debut = new EcoreExecutorProperty(LDPPackage.Literals.PROCESSUS__DEBUT, Types._Processus, 2);
		public static final ExecutorProperty _Processus__fin = new EcoreExecutorProperty(LDPPackage.Literals.PROCESSUS__FIN, Types._Processus, 3);

		public static final ExecutorProperty _PseudoEtat__reference = new EcoreExecutorProperty(LDPPackage.Literals.PSEUDO_ETAT__REFERENCE, Types._PseudoEtat, 0);
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Action =
			{
				Fragments._Action__OclAny /* 0 */,
				Fragments._Action__OclElement /* 1 */,
				Fragments._Action__Action /* 2 */
			};
		private static final int /*@NonNull*/ [] __Action = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ActionCall =
			{
				Fragments._ActionCall__OclAny /* 0 */,
				Fragments._ActionCall__OclElement /* 1 */,
				Fragments._ActionCall__Action /* 2 */,
				Fragments._ActionCall__ActionCall /* 3 */
			};
		private static final int /*@NonNull*/ [] __ActionCall = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ActionInit =
			{
				Fragments._ActionInit__OclAny /* 0 */,
				Fragments._ActionInit__OclElement /* 1 */,
				Fragments._ActionInit__Action /* 2 */,
				Fragments._ActionInit__ActionInit /* 3 */
			};
		private static final int /*@NonNull*/ [] __ActionInit = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ActionObject =
			{
				Fragments._ActionObject__OclAny /* 0 */,
				Fragments._ActionObject__OclElement /* 1 */,
				Fragments._ActionObject__Action /* 2 */,
				Fragments._ActionObject__ActionObject /* 3 */
			};
		private static final int /*@NonNull*/ [] __ActionObject = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Activite =
			{
				Fragments._Activite__OclAny /* 0 */,
				Fragments._Activite__OclElement /* 1 */,
				Fragments._Activite__Activite /* 2 */
			};
		private static final int /*@NonNull*/ [] __Activite = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Debut =
			{
				Fragments._Debut__OclAny /* 0 */,
				Fragments._Debut__OclElement /* 1 */,
				Fragments._Debut__PseudoEtat /* 2 */,
				Fragments._Debut__Debut /* 3 */
			};
		private static final int /*@NonNull*/ [] __Debut = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Fin =
			{
				Fragments._Fin__OclAny /* 0 */,
				Fragments._Fin__OclElement /* 1 */,
				Fragments._Fin__PseudoEtat /* 2 */,
				Fragments._Fin__Fin /* 3 */
			};
		private static final int /*@NonNull*/ [] __Fin = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Processus =
			{
				Fragments._Processus__OclAny /* 0 */,
				Fragments._Processus__OclElement /* 1 */,
				Fragments._Processus__Processus /* 2 */
			};
		private static final int /*@NonNull*/ [] __Processus = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _PseudoEtat =
			{
				Fragments._PseudoEtat__OclAny /* 0 */,
				Fragments._PseudoEtat__OclElement /* 1 */,
				Fragments._PseudoEtat__PseudoEtat /* 2 */
			};
		private static final int /*@NonNull*/ [] __PseudoEtat = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Action.initFragments(_Action, __Action);
			Types._ActionCall.initFragments(_ActionCall, __ActionCall);
			Types._ActionInit.initFragments(_ActionInit, __ActionInit);
			Types._ActionObject.initFragments(_ActionObject, __ActionObject);
			Types._Activite.initFragments(_Activite, __Activite);
			Types._Debut.initFragments(_Debut, __Debut);
			Types._Fin.initFragments(_Fin, __Fin);
			Types._Processus.initFragments(_Processus, __Processus);
			Types._PseudoEtat.initFragments(_PseudoEtat, __PseudoEtat);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Action__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Action__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ActionCall__ActionCall = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionCall__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionCall__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionCall__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ActionInit__ActionInit = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionInit__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionInit__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionInit__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ActionObject__ActionObject = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionObject__Action = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionObject__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ActionObject__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Activite__Activite = {
			LDPTables.Operations._Activite__pasDansSuivant /* pasDansSuivant(Activite[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Activite__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Activite__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Debut__Debut = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Debut__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Debut__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Debut__PseudoEtat = {};

		private static final ExecutorOperation /*@NonNull*/ [] _Fin__Fin = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Fin__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Fin__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Fin__PseudoEtat = {};

		private static final ExecutorOperation /*@NonNull*/ [] _Processus__Processus = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Processus__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Processus__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _PseudoEtat__PseudoEtat = {};
		private static final ExecutorOperation /*@NonNull*/ [] _PseudoEtat__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PseudoEtat__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initOperations(_Action__Action);
			Fragments._Action__OclAny.initOperations(_Action__OclAny);
			Fragments._Action__OclElement.initOperations(_Action__OclElement);

			Fragments._ActionCall__Action.initOperations(_ActionCall__Action);
			Fragments._ActionCall__ActionCall.initOperations(_ActionCall__ActionCall);
			Fragments._ActionCall__OclAny.initOperations(_ActionCall__OclAny);
			Fragments._ActionCall__OclElement.initOperations(_ActionCall__OclElement);

			Fragments._ActionInit__Action.initOperations(_ActionInit__Action);
			Fragments._ActionInit__ActionInit.initOperations(_ActionInit__ActionInit);
			Fragments._ActionInit__OclAny.initOperations(_ActionInit__OclAny);
			Fragments._ActionInit__OclElement.initOperations(_ActionInit__OclElement);

			Fragments._ActionObject__Action.initOperations(_ActionObject__Action);
			Fragments._ActionObject__ActionObject.initOperations(_ActionObject__ActionObject);
			Fragments._ActionObject__OclAny.initOperations(_ActionObject__OclAny);
			Fragments._ActionObject__OclElement.initOperations(_ActionObject__OclElement);

			Fragments._Activite__Activite.initOperations(_Activite__Activite);
			Fragments._Activite__OclAny.initOperations(_Activite__OclAny);
			Fragments._Activite__OclElement.initOperations(_Activite__OclElement);

			Fragments._Debut__Debut.initOperations(_Debut__Debut);
			Fragments._Debut__OclAny.initOperations(_Debut__OclAny);
			Fragments._Debut__OclElement.initOperations(_Debut__OclElement);
			Fragments._Debut__PseudoEtat.initOperations(_Debut__PseudoEtat);

			Fragments._Fin__Fin.initOperations(_Fin__Fin);
			Fragments._Fin__OclAny.initOperations(_Fin__OclAny);
			Fragments._Fin__OclElement.initOperations(_Fin__OclElement);
			Fragments._Fin__PseudoEtat.initOperations(_Fin__PseudoEtat);

			Fragments._Processus__OclAny.initOperations(_Processus__OclAny);
			Fragments._Processus__OclElement.initOperations(_Processus__OclElement);
			Fragments._Processus__Processus.initOperations(_Processus__Processus);

			Fragments._PseudoEtat__OclAny.initOperations(_PseudoEtat__OclAny);
			Fragments._PseudoEtat__OclElement.initOperations(_PseudoEtat__OclElement);
			Fragments._PseudoEtat__PseudoEtat.initOperations(_PseudoEtat__PseudoEtat);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Action = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ActionCall = {
			LDPTables.Properties._ActionCall__methodName,
			LDPTables.Properties._ActionCall__objectName,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			LDPTables.Properties._ActionCall__parameters,
			LDPTables.Properties._ActionCall__resultVar
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ActionInit = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			LDPTables.Properties._ActionInit__type,
			LDPTables.Properties._ActionInit__value,
			LDPTables.Properties._ActionInit__variableName
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ActionObject = {
			LDPTables.Properties._ActionObject__className,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			LDPTables.Properties._ActionObject__variableName
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Activite = {
			LDPTables.Properties._Activite__actions,
			LDPTables.Properties._Activite__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			LDPTables.Properties._Activite__precedente,
			LDPTables.Properties._Activite__suivante
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Debut = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			LDPTables.Properties._PseudoEtat__reference
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Fin = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			LDPTables.Properties._PseudoEtat__reference
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Processus = {
			LDPTables.Properties._Processus__activiteCourante,
			LDPTables.Properties._Processus__activites,
			LDPTables.Properties._Processus__debut,
			LDPTables.Properties._Processus__fin,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _PseudoEtat = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			LDPTables.Properties._PseudoEtat__reference
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Action__Action.initProperties(_Action);
			Fragments._ActionCall__ActionCall.initProperties(_ActionCall);
			Fragments._ActionInit__ActionInit.initProperties(_ActionInit);
			Fragments._ActionObject__ActionObject.initProperties(_ActionObject);
			Fragments._Activite__Activite.initProperties(_Activite);
			Fragments._Debut__Debut.initProperties(_Debut);
			Fragments._Fin__Fin.initProperties(_Fin);
			Fragments._Processus__Processus.initProperties(_Processus);
			Fragments._PseudoEtat__PseudoEtat.initProperties(_PseudoEtat);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of LDPTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new LDPTables();
	}

	private LDPTables() {
		super(LDPPackage.eNS_URI);
	}

	/*
	 * The EClasses whose instances should be cached to support allInstances().
	 */
	private static final EClass allInstancesEClasses /*@NonNull*/ [] = {
		LDPPackage.Literals.ACTIVITE
	};

	@Override
	public EClass /*@NonNull*/ [] basicGetAllInstancesClasses() {
		return allInstancesEClasses;
	}
}
