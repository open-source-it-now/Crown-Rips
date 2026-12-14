package p034C9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p046D9.C0480n;
import p058E9.C0561i;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p106I9.AbstractC1002c;
import p141L8.InterfaceC1410m0;
import p153M8.C1555o;
import p153M8.C1556p;
import p153M8.InterfaceC1548h;
import p154M9.AbstractC1561c;
import p449k9.C7919c;
import p513p9.AbstractC8645e;

/* JADX INFO: renamed from: C9.G0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0348G0 {

    /* JADX INFO: renamed from: b */
    public static final C0348G0 f1310b = m1303g(AbstractC0344E0.f1305b);

    /* JADX INFO: renamed from: a */
    private final AbstractC0344E0 f1311a;

    /* JADX INFO: renamed from: C9.G0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements Function1 {
        a() {
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m1318a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", AppMeasurementSdk.ConditionalUserProperty.NAME, "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(C7919c c7919c) {
            if (c7919c == null) {
                m1318a(0);
            }
            return Boolean.valueOf(!c7919c.equals(C0995o.a.f3170Q));
        }
    }

    /* JADX INFO: renamed from: C9.G0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f1312a;

        static {
            int[] iArr = new int[d.values().length];
            f1312a = iArr;
            try {
                iArr[d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1312a[d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1312a[d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: C9.G0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: C9.G0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    protected C0348G0(AbstractC0344E0 abstractC0344E0) {
        if (abstractC0344E0 == null) {
            m1297a(7);
        }
        this.f1311a = abstractC0344E0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m1297a(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                        case ConnectionResult.API_DISABLED /* 23 */:
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                        case ConnectionResult.API_DISABLED /* 23 */:
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        case 25:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                        case ConnectionResult.API_DISABLED /* 23 */:
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                        case ConnectionResult.API_DISABLED /* 23 */:
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case RequestError.NETWORK_FAILURE /* 40 */:
                                        case RequestError.NO_DEV_KEY /* 41 */:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    private static void m1298b(int i10, InterfaceC0338B0 interfaceC0338B0, AbstractC0344E0 abstractC0344E0) {
        if (i10 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m1307o(interfaceC0338B0) + "; substitution: " + m1307o(abstractC0344E0));
    }

    /* JADX INFO: renamed from: c */
    public static EnumC0362N0 m1299c(EnumC0362N0 enumC0362N0, InterfaceC0338B0 interfaceC0338B0) {
        if (enumC0362N0 == null) {
            m1297a(35);
        }
        if (interfaceC0338B0 == null) {
            m1297a(36);
        }
        if (!interfaceC0338B0.mo1268c()) {
            return m1300d(enumC0362N0, interfaceC0338B0.mo1267b());
        }
        EnumC0362N0 enumC0362N1 = EnumC0362N0.OUT_VARIANCE;
        if (enumC0362N1 == null) {
            m1297a(37);
        }
        return enumC0362N1;
    }

    /* JADX INFO: renamed from: d */
    public static EnumC0362N0 m1300d(EnumC0362N0 enumC0362N0, EnumC0362N0 enumC0362N1) {
        if (enumC0362N0 == null) {
            m1297a(38);
        }
        if (enumC0362N1 == null) {
            m1297a(39);
        }
        EnumC0362N0 enumC0362N2 = EnumC0362N0.INVARIANT;
        if (enumC0362N0 == enumC0362N2) {
            if (enumC0362N1 == null) {
                m1297a(40);
            }
            return enumC0362N1;
        }
        if (enumC0362N1 == enumC0362N2) {
            if (enumC0362N0 == null) {
                m1297a(41);
            }
            return enumC0362N0;
        }
        if (enumC0362N0 == enumC0362N1) {
            if (enumC0362N1 == null) {
                m1297a(42);
            }
            return enumC0362N1;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + enumC0362N0 + "' and projection kind '" + enumC0362N1 + "' cannot be combined");
    }

    /* JADX INFO: renamed from: e */
    private static d m1301e(EnumC0362N0 enumC0362N0, EnumC0362N0 enumC0362N1) {
        EnumC0362N0 enumC0362N2 = EnumC0362N0.IN_VARIANCE;
        if (enumC0362N0 == enumC0362N2 && enumC0362N1 == EnumC0362N0.OUT_VARIANCE) {
            return d.OUT_IN_IN_POSITION;
        }
        return (enumC0362N0 == EnumC0362N0.OUT_VARIANCE && enumC0362N1 == enumC0362N2) ? d.IN_IN_OUT_POSITION : d.NO_CONFLICT;
    }

    /* JADX INFO: renamed from: f */
    public static C0348G0 m1302f(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1297a(6);
        }
        return m1303g(AbstractC0420w0.m1596i(abstractC0367S.mo1242L0(), abstractC0367S.mo1240J0()));
    }

    /* JADX INFO: renamed from: g */
    public static C0348G0 m1303g(AbstractC0344E0 abstractC0344E0) {
        if (abstractC0344E0 == null) {
            m1297a(0);
        }
        return new C0348G0(abstractC0344E0);
    }

    /* JADX INFO: renamed from: h */
    public static C0348G0 m1304h(AbstractC0344E0 abstractC0344E0, AbstractC0344E0 abstractC0344E1) {
        if (abstractC0344E0 == null) {
            m1297a(3);
        }
        if (abstractC0344E1 == null) {
            m1297a(4);
        }
        return m1303g(C0341D.m1272i(abstractC0344E0, abstractC0344E1));
    }

    /* JADX INFO: renamed from: i */
    private static InterfaceC1548h m1305i(InterfaceC1548h interfaceC1548h) {
        if (interfaceC1548h == null) {
            m1297a(33);
        }
        return !interfaceC1548h.mo188C0(C0995o.a.f3170Q) ? interfaceC1548h : new C1556p(interfaceC1548h, new a());
    }

    /* JADX INFO: renamed from: l */
    private static InterfaceC0338B0 m1306l(AbstractC0367S abstractC0367S, InterfaceC0338B0 interfaceC0338B0, InterfaceC1410m0 interfaceC1410m0, InterfaceC0338B0 interfaceC0338B1) {
        if (abstractC0367S == null) {
            m1297a(26);
        }
        if (interfaceC0338B0 == null) {
            m1297a(27);
        }
        if (interfaceC0338B1 == null) {
            m1297a(28);
        }
        if (!abstractC0367S.getAnnotations().mo188C0(C0995o.a.f3170Q)) {
            if (interfaceC0338B0 == null) {
                m1297a(29);
            }
            return interfaceC0338B0;
        }
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = interfaceC0338B0.getType().mo1242L0();
        if (!(interfaceC0418v0Mo1242L0 instanceof C0480n)) {
            return interfaceC0338B0;
        }
        InterfaceC0338B0 interfaceC0338B0Mo1893b = ((C0480n) interfaceC0418v0Mo1242L0).mo1893b();
        EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0Mo1893b.mo1267b();
        d dVarM1301e = m1301e(interfaceC0338B1.mo1267b(), enumC0362N0Mo1267b);
        d dVar = d.OUT_IN_IN_POSITION;
        if (dVarM1301e == dVar) {
            return new C0342D0(interfaceC0338B0Mo1893b.getType());
        }
        return (interfaceC1410m0 != null && m1301e(interfaceC1410m0.mo5205n(), enumC0362N0Mo1267b) == dVar) ? new C0342D0(interfaceC0338B0Mo1893b.getType()) : interfaceC0338B0;
    }

    /* JADX INFO: renamed from: o */
    private static String m1307o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (AbstractC1561c.m5867a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    /* JADX INFO: renamed from: r */
    private InterfaceC0338B0 m1308r(InterfaceC0338B0 interfaceC0338B0, int i10) {
        AbstractC0367S type = interfaceC0338B0.getType();
        EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0.mo1267b();
        if (type.mo1242L0().mo267q() instanceof InterfaceC1410m0) {
            return interfaceC0338B0;
        }
        AbstractC0382d0 abstractC0382d0M1477b = AbstractC0390h0.m1477b(type);
        AbstractC0367S abstractC0367SM1315p = abstractC0382d0M1477b != null ? m1313m().m1315p(abstractC0382d0M1477b, EnumC0362N0.INVARIANT) : null;
        AbstractC0367S abstractC0367SM1288b = AbstractC0346F0.m1288b(type, m1309s(type.mo1242L0().getParameters(), type.mo1240J0(), i10), this.f1311a.mo1275d(type.getAnnotations()));
        if ((abstractC0367SM1288b instanceof AbstractC0382d0) && (abstractC0367SM1315p instanceof AbstractC0382d0)) {
            abstractC0367SM1288b = AbstractC0390h0.m1485j((AbstractC0382d0) abstractC0367SM1288b, (AbstractC0382d0) abstractC0367SM1315p);
        }
        return new C0342D0(enumC0362N0Mo1267b, abstractC0367SM1288b);
    }

    /* JADX INFO: renamed from: s */
    private List m1309s(List list, List list2, int i10) throws c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z10 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) list.get(i11);
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) list2.get(i11);
            InterfaceC0338B0 interfaceC0338B0M1310u = m1310u(interfaceC0338B0, interfaceC1410m0, i10 + 1);
            int i12 = b.f1312a[m1301e(interfaceC1410m0.mo5205n(), interfaceC0338B0M1310u.mo1267b()).ordinal()];
            if (i12 == 1 || i12 == 2) {
                interfaceC0338B0M1310u = AbstractC0354J0.m1358s(interfaceC1410m0);
            } else if (i12 == 3) {
                EnumC0362N0 enumC0362N0Mo5205n = interfaceC1410m0.mo5205n();
                EnumC0362N0 enumC0362N0 = EnumC0362N0.INVARIANT;
                if (enumC0362N0Mo5205n != enumC0362N0 && !interfaceC0338B0M1310u.mo1268c()) {
                    interfaceC0338B0M1310u = new C0342D0(enumC0362N0, interfaceC0338B0M1310u.getType());
                }
            }
            if (interfaceC0338B0M1310u != interfaceC0338B0) {
                z10 = true;
            }
            arrayList.add(interfaceC0338B0M1310u);
        }
        return !z10 ? list2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: u */
    private InterfaceC0338B0 m1310u(InterfaceC0338B0 interfaceC0338B0, InterfaceC1410m0 interfaceC1410m0, int i10) throws c {
        if (interfaceC0338B0 == null) {
            m1297a(18);
        }
        m1298b(i10, interfaceC0338B0, this.f1311a);
        if (!interfaceC0338B0.mo1268c()) {
            AbstractC0367S type = interfaceC0338B0.getType();
            if (type instanceof InterfaceC0356K0) {
                InterfaceC0356K0 interfaceC0356K0 = (InterfaceC0356K0) type;
                AbstractC0360M0 abstractC0360M0Mo1365E0 = interfaceC0356K0.mo1365E0();
                AbstractC0367S abstractC0367SMo1366H = interfaceC0356K0.mo1366H();
                InterfaceC0338B0 interfaceC0338B0M1310u = m1310u(new C0342D0(interfaceC0338B0.mo1267b(), abstractC0360M0Mo1365E0), interfaceC1410m0, i10 + 1);
                return interfaceC0338B0M1310u.mo1268c() ? interfaceC0338B0M1310u : new C0342D0(interfaceC0338B0M1310u.mo1267b(), AbstractC0358L0.m1376d(interfaceC0338B0M1310u.getType().mo1379O0(), m1315p(abstractC0367SMo1366H, interfaceC0338B0.mo1267b())));
            }
            if (!AbstractC0343E.m1281a(type) && !(type.mo1379O0() instanceof InterfaceC0380c0)) {
                InterfaceC0338B0 interfaceC0338B0Mo1276e = this.f1311a.mo1276e(type);
                InterfaceC0338B0 interfaceC0338B0M1306l = interfaceC0338B0Mo1276e != null ? m1306l(type, interfaceC0338B0Mo1276e, interfaceC1410m0, interfaceC0338B0) : null;
                EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0.mo1267b();
                if (interfaceC0338B0M1306l == null && AbstractC0357L.m1370b(type) && !AbstractC0414t0.m1569b(type)) {
                    AbstractC0351I abstractC0351IM1369a = AbstractC0357L.m1369a(type);
                    int i11 = i10 + 1;
                    InterfaceC0338B0 interfaceC0338B0M1310u2 = m1310u(new C0342D0(enumC0362N0Mo1267b, abstractC0351IM1369a.m1332T0()), interfaceC1410m0, i11);
                    InterfaceC0338B0 interfaceC0338B0M1310u3 = m1310u(new C0342D0(enumC0362N0Mo1267b, abstractC0351IM1369a.m1333U0()), interfaceC1410m0, i11);
                    EnumC0362N0 enumC0362N0Mo1267b2 = interfaceC0338B0M1310u2.mo1267b();
                    if (interfaceC0338B0M1310u2.getType() != abstractC0351IM1369a.m1332T0() || interfaceC0338B0M1310u3.getType() != abstractC0351IM1369a.m1333U0()) {
                        return new C0342D0(enumC0362N0Mo1267b2, C0370V.m1406e(AbstractC0346F0.m1287a(interfaceC0338B0M1310u2.getType()), AbstractC0346F0.m1287a(interfaceC0338B0M1310u3.getType())));
                    }
                } else if (!AbstractC0989i.m3741o0(type) && !AbstractC0371W.m1420a(type)) {
                    if (interfaceC0338B0M1306l == null) {
                        InterfaceC0338B0 interfaceC0338B0M1308r = m1308r(interfaceC0338B0, i10);
                        if (interfaceC0338B0M1308r == null) {
                            m1297a(25);
                        }
                        return interfaceC0338B0M1308r;
                    }
                    d dVarM1301e = m1301e(enumC0362N0Mo1267b, interfaceC0338B0M1306l.mo1267b());
                    if (!AbstractC8645e.m37209f(type)) {
                        int i12 = b.f1312a[dVarM1301e.ordinal()];
                        if (i12 == 1) {
                            throw new c("Out-projection in in-position");
                        }
                        if (i12 == 2) {
                            return new C0342D0(EnumC0362N0.OUT_VARIANCE, type.mo1242L0().mo1398o().m3764J());
                        }
                    }
                    InterfaceC0419w interfaceC0419wM1568a = AbstractC0414t0.m1568a(type);
                    if (interfaceC0338B0M1306l.mo1268c()) {
                        return interfaceC0338B0M1306l;
                    }
                    AbstractC0367S abstractC0367SMo1338x = interfaceC0419wM1568a != null ? interfaceC0419wM1568a.mo1338x(interfaceC0338B0M1306l.getType()) : AbstractC0354J0.m1356q(interfaceC0338B0M1306l.getType(), type.mo1243M0());
                    if (!type.getAnnotations().isEmpty()) {
                        abstractC0367SMo1338x = AbstractC0889d.m3400C(abstractC0367SMo1338x, new C1555o(abstractC0367SMo1338x.getAnnotations(), m1305i(this.f1311a.mo1275d(type.getAnnotations()))));
                    }
                    if (dVarM1301e == d.NO_CONFLICT) {
                        enumC0362N0Mo1267b = m1300d(enumC0362N0Mo1267b, interfaceC0338B0M1306l.mo1267b());
                    }
                    return new C0342D0(enumC0362N0Mo1267b, abstractC0367SMo1338x);
                }
            }
        }
        return interfaceC0338B0;
    }

    /* JADX INFO: renamed from: j */
    public AbstractC0344E0 m1311j() {
        AbstractC0344E0 abstractC0344E0 = this.f1311a;
        if (abstractC0344E0 == null) {
            m1297a(8);
        }
        return abstractC0344E0;
    }

    /* JADX INFO: renamed from: k */
    public boolean m1312k() {
        return this.f1311a.mo1277f();
    }

    /* JADX INFO: renamed from: m */
    public C0348G0 m1313m() {
        AbstractC0344E0 abstractC0344E0 = this.f1311a;
        return ((abstractC0344E0 instanceof C0359M) && abstractC0344E0.mo1274b()) ? new C0348G0(new C0359M(((C0359M) this.f1311a).m1378j(), ((C0359M) this.f1311a).m1377i(), false)) : this;
    }

    /* JADX INFO: renamed from: n */
    public AbstractC0367S m1314n(AbstractC0367S abstractC0367S, EnumC0362N0 enumC0362N0) {
        if (abstractC0367S == null) {
            m1297a(9);
        }
        if (enumC0362N0 == null) {
            m1297a(10);
        }
        if (m1312k()) {
            if (abstractC0367S == null) {
                m1297a(11);
            }
            return abstractC0367S;
        }
        try {
            AbstractC0367S type = m1310u(new C0342D0(enumC0362N0, abstractC0367S), null, 0).getType();
            if (type == null) {
                m1297a(12);
            }
            return type;
        } catch (c e10) {
            C0561i c0561iM2302d = C0564l.m2302d(EnumC0563k.f1883J, e10.getMessage());
            if (c0561iM2302d == null) {
                m1297a(13);
            }
            return c0561iM2302d;
        }
    }

    /* JADX INFO: renamed from: p */
    public AbstractC0367S m1315p(AbstractC0367S abstractC0367S, EnumC0362N0 enumC0362N0) {
        if (abstractC0367S == null) {
            m1297a(14);
        }
        if (enumC0362N0 == null) {
            m1297a(15);
        }
        InterfaceC0338B0 interfaceC0338B0M1316q = m1316q(new C0342D0(enumC0362N0, m1311j().mo1278g(abstractC0367S, enumC0362N0)));
        if (interfaceC0338B0M1316q == null) {
            return null;
        }
        return interfaceC0338B0M1316q.getType();
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC0338B0 m1316q(InterfaceC0338B0 interfaceC0338B0) {
        if (interfaceC0338B0 == null) {
            m1297a(16);
        }
        InterfaceC0338B0 interfaceC0338B0M1317t = m1317t(interfaceC0338B0);
        return (this.f1311a.mo1273a() || this.f1311a.mo1274b()) ? AbstractC1002c.m3850d(interfaceC0338B0M1317t, this.f1311a.mo1274b()) : interfaceC0338B0M1317t;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC0338B0 m1317t(InterfaceC0338B0 interfaceC0338B0) {
        if (interfaceC0338B0 == null) {
            m1297a(17);
        }
        if (m1312k()) {
            return interfaceC0338B0;
        }
        try {
            return m1310u(interfaceC0338B0, null, 0);
        } catch (c unused) {
            return null;
        }
    }
}
