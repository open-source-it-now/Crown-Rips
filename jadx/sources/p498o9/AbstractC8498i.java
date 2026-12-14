package p498o9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.InterfaceC0418v0;
import p046D9.InterfaceC0471e;
import p058E9.C0564l;
import p105I8.AbstractC0989i;
import p105I8.C0999s;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1380V;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1402i0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1415p;
import p141L8.InterfaceC1417q;
import p141L8.InterfaceC1426u0;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7924h;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: o9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8498i {

    /* JADX INFO: renamed from: a */
    public static final C7919c f32191a = new C7919c("kotlin.jvm.JvmName");

    /* JADX INFO: renamed from: A */
    public static boolean m36714A(InterfaceC1409m interfaceC1409m) {
        return m36717D(interfaceC1409m, EnumC1395f.ENUM_CLASS);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m36715B(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(36);
        }
        return m36717D(interfaceC1409m, EnumC1395f.ENUM_ENTRY);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m36716C(InterfaceC1409m interfaceC1409m) {
        return m36717D(interfaceC1409m, EnumC1395f.INTERFACE);
    }

    /* JADX INFO: renamed from: D */
    private static boolean m36717D(InterfaceC1409m interfaceC1409m, EnumC1395f enumC1395f) {
        if (enumC1395f == null) {
            m36727a(37);
        }
        return (interfaceC1409m instanceof InterfaceC1393e) && ((InterfaceC1393e) interfaceC1409m).mo237i() == enumC1395f;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m36718E(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(1);
        }
        while (interfaceC1409m != null) {
            if (m36747u(interfaceC1409m) || m36751y(interfaceC1409m)) {
                return true;
            }
            interfaceC1409m = interfaceC1409m.mo230b();
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m36719F(AbstractC0367S abstractC0367S, InterfaceC1409m interfaceC1409m) {
        if (abstractC0367S == null) {
            m36727a(30);
        }
        if (interfaceC1409m == null) {
            m36727a(31);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q == null) {
            return false;
        }
        InterfaceC1409m interfaceC1409mMo2263a = interfaceC1399hMo267q.mo2263a();
        return (interfaceC1409mMo2263a instanceof InterfaceC1399h) && (interfaceC1409m instanceof InterfaceC1399h) && ((InterfaceC1399h) interfaceC1409m).mo240k().equals(((InterfaceC1399h) interfaceC1409mMo2263a).mo240k());
    }

    /* JADX INFO: renamed from: G */
    public static boolean m36720G(InterfaceC1409m interfaceC1409m) {
        return (m36717D(interfaceC1409m, EnumC1395f.CLASS) || m36717D(interfaceC1409m, EnumC1395f.INTERFACE)) && ((InterfaceC1393e) interfaceC1409m).mo241l() == EnumC1364E.SEALED;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m36721H(InterfaceC1393e interfaceC1393e, InterfaceC1393e interfaceC1393e2) {
        if (interfaceC1393e == null) {
            m36727a(28);
        }
        if (interfaceC1393e2 == null) {
            m36727a(29);
        }
        return m36722I(interfaceC1393e.mo180s(), interfaceC1393e2.mo2263a());
    }

    /* JADX INFO: renamed from: I */
    public static boolean m36722I(AbstractC0367S abstractC0367S, InterfaceC1409m interfaceC1409m) {
        if (abstractC0367S == null) {
            m36727a(32);
        }
        if (interfaceC1409m == null) {
            m36727a(33);
        }
        if (m36719F(abstractC0367S, interfaceC1409m)) {
            return true;
        }
        Iterator it = abstractC0367S.mo1242L0().mo1399p().iterator();
        while (it.hasNext()) {
            if (m36722I((AbstractC0367S) it.next(), interfaceC1409m)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m36723J(InterfaceC1409m interfaceC1409m) {
        return interfaceC1409m != null && (interfaceC1409m.mo230b() instanceof InterfaceC1373N);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m36724K(InterfaceC1426u0 interfaceC1426u0, AbstractC0367S abstractC0367S) {
        if (interfaceC1426u0 == null) {
            m36727a(65);
        }
        if (abstractC0367S == null) {
            m36727a(66);
        }
        if (interfaceC1426u0.mo2276f0() || AbstractC0371W.m1420a(abstractC0367S)) {
            return false;
        }
        if (AbstractC0354J0.m1341b(abstractC0367S)) {
            return true;
        }
        AbstractC0989i abstractC0989iM38595m = AbstractC9005e.m38595m(interfaceC1426u0);
        if (!AbstractC0989i.m3748t0(abstractC0367S)) {
            InterfaceC0471e interfaceC0471e = InterfaceC0471e.f1558a;
            if (!interfaceC0471e.mo1863d(abstractC0989iM38595m.m3774X(), abstractC0367S) && !interfaceC0471e.mo1863d(abstractC0989iM38595m.m3766L().mo180s(), abstractC0367S) && !interfaceC0471e.mo1863d(abstractC0989iM38595m.m3781i(), abstractC0367S) && !C0999s.m3839d(abstractC0367S)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    public static InterfaceC1387b m36725L(InterfaceC1387b interfaceC1387b) {
        if (interfaceC1387b == null) {
            m36727a(58);
        }
        while (interfaceC1387b.mo2280i() == InterfaceC1387b.a.FAKE_OVERRIDE) {
            Collection collectionMo2275e = interfaceC1387b.mo2275e();
            if (collectionMo2275e.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + interfaceC1387b);
            }
            interfaceC1387b = (InterfaceC1387b) collectionMo2275e.iterator().next();
        }
        return interfaceC1387b;
    }

    /* JADX INFO: renamed from: M */
    public static InterfaceC1417q m36726M(InterfaceC1417q interfaceC1417q) {
        if (interfaceC1417q == null) {
            m36727a(63);
        }
        if (interfaceC1417q instanceof InterfaceC1387b) {
            return m36725L((InterfaceC1387b) interfaceC1417q);
        }
        if (interfaceC1417q == null) {
            m36727a(64);
        }
        return interfaceC1417q;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m36727a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 60:
            case 63:
            case 81:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 66:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 44:
            case 48:
            case 54:
            case 67:
            case 68:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = FirebaseAnalytics.Param.LOCATION;
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case 72:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case 80:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case 91:
                objArr[0] = "scope";
                break;
            case 87:
            case 90:
            case 92:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 61:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[2] = "getContainingModule";
                break;
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 63:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 72:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 80:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case 90:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 91:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case 42:
            case 43:
            case 47:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m36728b(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        if (interfaceC1409m == null) {
            m36727a(16);
        }
        if (interfaceC1409m2 == null) {
            m36727a(17);
        }
        return m36733g(interfaceC1409m).equals(m36733g(interfaceC1409m2));
    }

    /* JADX INFO: renamed from: c */
    private static void m36729c(InterfaceC1385a interfaceC1385a, Set set) {
        if (interfaceC1385a == null) {
            m36727a(72);
        }
        if (set == null) {
            m36727a(73);
        }
        if (set.contains(interfaceC1385a)) {
            return;
        }
        Iterator it = interfaceC1385a.mo2263a().mo2275e().iterator();
        while (it.hasNext()) {
            InterfaceC1385a interfaceC1385aMo2263a = ((InterfaceC1385a) it.next()).mo2263a();
            m36729c(interfaceC1385aMo2263a, set);
            set.add(interfaceC1385aMo2263a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Set m36730d(InterfaceC1385a interfaceC1385a) {
        if (interfaceC1385a == null) {
            m36727a(70);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m36729c(interfaceC1385a.mo2263a(), linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC1393e m36731e(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m36727a(45);
        }
        return m36732f(abstractC0367S.mo1242L0());
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC1393e m36732f(InterfaceC0418v0 interfaceC0418v0) {
        if (interfaceC0418v0 == null) {
            m36727a(46);
        }
        InterfaceC1393e interfaceC1393e = (InterfaceC1393e) interfaceC0418v0.mo267q();
        if (interfaceC1393e == null) {
            m36727a(47);
        }
        return interfaceC1393e;
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC1367H m36733g(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(21);
        }
        InterfaceC1367H interfaceC1367HM36735i = m36735i(interfaceC1409m);
        if (interfaceC1367HM36735i == null) {
            m36727a(22);
        }
        return interfaceC1367HM36735i;
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC1367H m36734h(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m36727a(20);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q == null) {
            return null;
        }
        return m36735i(interfaceC1399hMo267q);
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC1367H m36735i(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(23);
        }
        while (interfaceC1409m != null) {
            if (interfaceC1409m instanceof InterfaceC1367H) {
                return (InterfaceC1367H) interfaceC1409m;
            }
            if (interfaceC1409m instanceof InterfaceC1380V) {
                return ((InterfaceC1380V) interfaceC1409m).mo5195s0();
            }
            interfaceC1409m = interfaceC1409m.mo230b();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC1402i0 m36736j(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(81);
        }
        if (interfaceC1409m instanceof InterfaceC1388b0) {
            interfaceC1409m = ((InterfaceC1388b0) interfaceC1409m).mo5200z0();
        }
        if (interfaceC1409m instanceof InterfaceC1415p) {
            InterfaceC1402i0 interfaceC1402i0Mo5219a = ((InterfaceC1415p) interfaceC1409m).mo239j().mo5219a();
            if (interfaceC1402i0Mo5219a == null) {
                m36727a(82);
            }
            return interfaceC1402i0Mo5219a;
        }
        InterfaceC1402i0 interfaceC1402i0 = InterfaceC1402i0.f4612a;
        if (interfaceC1402i0 == null) {
            m36727a(83);
        }
        return interfaceC1402i0;
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC1425u m36737k(InterfaceC1393e interfaceC1393e, boolean z10) {
        if (interfaceC1393e == null) {
            m36727a(48);
        }
        EnumC1395f enumC1395fMo237i = interfaceC1393e.mo237i();
        if (enumC1395fMo237i == EnumC1395f.ENUM_CLASS || enumC1395fMo237i.m5211b()) {
            AbstractC1425u abstractC1425u = AbstractC1423t.f4619a;
            if (abstractC1425u == null) {
                m36727a(49);
            }
            return abstractC1425u;
        }
        if (m36720G(interfaceC1393e)) {
            if (z10) {
                AbstractC1425u abstractC1425u2 = AbstractC1423t.f4621c;
                if (abstractC1425u2 == null) {
                    m36727a(50);
                }
                return abstractC1425u2;
            }
            AbstractC1425u abstractC1425u3 = AbstractC1423t.f4619a;
            if (abstractC1425u3 == null) {
                m36727a(51);
            }
            return abstractC1425u3;
        }
        if (m36747u(interfaceC1393e)) {
            AbstractC1425u abstractC1425u4 = AbstractC1423t.f4630l;
            if (abstractC1425u4 == null) {
                m36727a(52);
            }
            return abstractC1425u4;
        }
        AbstractC1425u abstractC1425u5 = AbstractC1423t.f4623e;
        if (abstractC1425u5 == null) {
            m36727a(53);
        }
        return abstractC1425u5;
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC1390c0 m36738l(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(0);
        }
        if (interfaceC1409m instanceof InterfaceC1393e) {
            return ((InterfaceC1393e) interfaceC1409m).mo5207H0();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static C7920d m36739m(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(2);
        }
        C7919c c7919cM36741o = m36741o(interfaceC1409m);
        return c7919cM36741o != null ? c7919cM36741o.m34155i() : m36742p(interfaceC1409m);
    }

    /* JADX INFO: renamed from: n */
    public static C7919c m36740n(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(3);
        }
        C7919c c7919cM36741o = m36741o(interfaceC1409m);
        if (c7919cM36741o == null) {
            c7919cM36741o = m36742p(interfaceC1409m).m34169m();
        }
        if (c7919cM36741o == null) {
            m36727a(4);
        }
        return c7919cM36741o;
    }

    /* JADX INFO: renamed from: o */
    private static C7919c m36741o(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(5);
        }
        if ((interfaceC1409m instanceof InterfaceC1367H) || C0564l.m2303m(interfaceC1409m)) {
            return C7919c.f30500d;
        }
        if (interfaceC1409m instanceof InterfaceC1380V) {
            return ((InterfaceC1380V) interfaceC1409m).mo5193d();
        }
        if (interfaceC1409m instanceof InterfaceC1373N) {
            return ((InterfaceC1373N) interfaceC1409m).mo5180d();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private static C7920d m36742p(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(6);
        }
        C7920d c7920dM34161b = m36739m(interfaceC1409m.mo230b()).m34161b(interfaceC1409m.getName());
        if (c7920dM34161b == null) {
            m36727a(7);
        }
        return c7920dM34161b;
    }

    /* JADX INFO: renamed from: q */
    public static InterfaceC1409m m36743q(InterfaceC1409m interfaceC1409m, Class cls) {
        if (cls == null) {
            m36727a(18);
        }
        return m36744r(interfaceC1409m, cls, true);
    }

    /* JADX INFO: renamed from: r */
    public static InterfaceC1409m m36744r(InterfaceC1409m interfaceC1409m, Class cls, boolean z10) {
        if (cls == null) {
            m36727a(19);
        }
        if (interfaceC1409m == null) {
            return null;
        }
        if (z10) {
            interfaceC1409m = interfaceC1409m.mo230b();
        }
        while (interfaceC1409m != null) {
            if (cls.isInstance(interfaceC1409m)) {
                return interfaceC1409m;
            }
            interfaceC1409m = interfaceC1409m.mo230b();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static InterfaceC1393e m36745s(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m36727a(44);
        }
        Iterator it = interfaceC1393e.mo240k().mo1399p().iterator();
        while (it.hasNext()) {
            InterfaceC1393e interfaceC1393eM36731e = m36731e((AbstractC0367S) it.next());
            if (interfaceC1393eM36731e.mo237i() != EnumC1395f.INTERFACE) {
                return interfaceC1393eM36731e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m36746t(InterfaceC1409m interfaceC1409m) {
        return m36717D(interfaceC1409m, EnumC1395f.ANNOTATION_CLASS);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m36747u(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m36727a(34);
        }
        return m36748v(interfaceC1409m) && interfaceC1409m.getName().equals(C7924h.f30517b);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m36748v(InterfaceC1409m interfaceC1409m) {
        return m36717D(interfaceC1409m, EnumC1395f.CLASS);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m36749w(InterfaceC1409m interfaceC1409m) {
        return m36748v(interfaceC1409m) || m36714A(interfaceC1409m);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m36750x(InterfaceC1409m interfaceC1409m) {
        return m36717D(interfaceC1409m, EnumC1395f.OBJECT) && ((InterfaceC1393e) interfaceC1409m).mo245z();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m36751y(InterfaceC1409m interfaceC1409m) {
        return (interfaceC1409m instanceof InterfaceC1417q) && ((InterfaceC1417q) interfaceC1409m).getVisibility() == AbstractC1423t.f4624f;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m36752z(InterfaceC1393e interfaceC1393e, InterfaceC1393e interfaceC1393e2) {
        if (interfaceC1393e == null) {
            m36727a(26);
        }
        if (interfaceC1393e2 == null) {
            m36727a(27);
        }
        Iterator it = interfaceC1393e.mo240k().mo1399p().iterator();
        while (it.hasNext()) {
            if (m36719F((AbstractC0367S) it.next(), interfaceC1393e2.mo2263a())) {
                return true;
            }
        }
        return false;
    }
}
