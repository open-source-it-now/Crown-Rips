package p034C9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import p046D9.AbstractC0473g;
import p058E9.C0561i;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p154M9.C1569k;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.J0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0354J0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0382d0 f1326a = C0564l.m2302d(EnumC0563k.f1885K, new String[0]);

    /* JADX INFO: renamed from: b */
    public static final AbstractC0382d0 f1327b = C0564l.m2302d(EnumC0563k.f1871D, new String[0]);

    /* JADX INFO: renamed from: c */
    public static final AbstractC0382d0 f1328c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d */
    public static final AbstractC0382d0 f1329d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: renamed from: C9.J0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends AbstractC0335A {

        /* JADX INFO: renamed from: b */
        private final String f1330b;

        public a(String str) {
            this.f1330b = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        /* JADX INFO: renamed from: X0 */
        private static /* synthetic */ void m1363X0(int i10) {
            String str = (i10 == 1 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i10 == 2) {
                objArr[0] = "delegate";
            } else if (i10 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i10 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i10 == 1) {
                objArr[1] = "toString";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i10 == 3) {
                    objArr[2] = "refine";
                } else if (i10 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p034C9.AbstractC0360M0
        /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
        public AbstractC0382d0 mo1262P0(boolean z10) {
            throw new IllegalStateException(this.f1330b);
        }

        @Override // p034C9.AbstractC0360M0
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public AbstractC0382d0 mo1263R0(C0410r0 c0410r0) {
            if (c0410r0 == null) {
                m1363X0(0);
            }
            throw new IllegalStateException(this.f1330b);
        }

        @Override // p034C9.AbstractC0335A
        /* JADX INFO: renamed from: U0 */
        protected AbstractC0382d0 mo1246U0() {
            throw new IllegalStateException(this.f1330b);
        }

        @Override // p034C9.AbstractC0335A
        /* JADX INFO: renamed from: W0 */
        public AbstractC0335A mo1248W0(AbstractC0382d0 abstractC0382d0) {
            if (abstractC0382d0 == null) {
                m1363X0(2);
            }
            throw new IllegalStateException(this.f1330b);
        }

        @Override // p034C9.AbstractC0335A
        /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a mo1247V0(AbstractC0473g abstractC0473g) {
            if (abstractC0473g == null) {
                m1363X0(3);
            }
            return this;
        }

        @Override // p034C9.AbstractC0382d0
        public String toString() {
            String str = this.f1330b;
            if (str == null) {
                m1363X0(1);
            }
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m1340a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case RequestError.NETWORK_FAILURE /* 40 */:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i10 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i10 == 11 || i10 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i10 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i10 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i10 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i10 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i10 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i10 != 53) {
            if (i10 != 6 && i10 != 7) {
                switch (i10) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1341b(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(28);
        }
        if (abstractC0367S.mo1243M0()) {
            return true;
        }
        return AbstractC0357L.m1370b(abstractC0367S) && m1341b(AbstractC0357L.m1369a(abstractC0367S).m1333U0());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1342c(AbstractC0367S abstractC0367S, Function1 function1) {
        if (function1 == null) {
            m1340a(43);
        }
        return m1343d(abstractC0367S, function1, null);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m1343d(AbstractC0367S abstractC0367S, Function1 function1, C1569k c1569k) {
        if (function1 == null) {
            m1340a(44);
        }
        if (abstractC0367S == null) {
            return false;
        }
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (m1362w(abstractC0367S)) {
            return ((Boolean) function1.invoke(abstractC0360M0Mo1379O0)).booleanValue();
        }
        if (c1569k != null && c1569k.contains(abstractC0367S)) {
            return false;
        }
        if (((Boolean) function1.invoke(abstractC0360M0Mo1379O0)).booleanValue()) {
            return true;
        }
        if (c1569k == null) {
            c1569k = C1569k.m5890d();
        }
        c1569k.add(abstractC0367S);
        AbstractC0351I abstractC0351I = abstractC0360M0Mo1379O0 instanceof AbstractC0351I ? (AbstractC0351I) abstractC0360M0Mo1379O0 : null;
        if (abstractC0351I != null && (m1343d(abstractC0351I.m1332T0(), function1, c1569k) || m1343d(abstractC0351I.m1333U0(), function1, c1569k))) {
            return true;
        }
        if ((abstractC0360M0Mo1379O0 instanceof C0423y) && m1343d(((C0423y) abstractC0360M0Mo1379O0).m1605X0(), function1, c1569k)) {
            return true;
        }
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0367S.mo1242L0();
        if (interfaceC0418v0Mo1242L0 instanceof C0366Q) {
            Iterator it = ((C0366Q) interfaceC0418v0Mo1242L0).mo1399p().iterator();
            while (it.hasNext()) {
                if (m1343d((AbstractC0367S) it.next(), function1, c1569k)) {
                    return true;
                }
            }
            return false;
        }
        for (InterfaceC0338B0 interfaceC0338B0 : abstractC0367S.mo1240J0()) {
            if (!interfaceC0338B0.mo1268c() && m1343d(interfaceC0338B0.getType(), function1, c1569k)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC0367S m1344e(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2, C0348G0 c0348g0) {
        if (abstractC0367S == null) {
            m1340a(20);
        }
        if (abstractC0367S2 == null) {
            m1340a(21);
        }
        if (c0348g0 == null) {
            m1340a(22);
        }
        AbstractC0367S abstractC0367SM1315p = c0348g0.m1315p(abstractC0367S2, EnumC0362N0.INVARIANT);
        if (abstractC0367SM1315p != null) {
            return m1356q(abstractC0367SM1315p, abstractC0367S.mo1243M0());
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC1393e m1345f(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(30);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo267q;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static List m1346g(List list) {
        if (list == null) {
            m1340a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0342D0(((InterfaceC1410m0) it.next()).mo180s()));
        }
        List listT0 = CollectionsKt.m34262T0(arrayList);
        if (listT0 == null) {
            m1340a(17);
        }
        return listT0;
    }

    /* JADX INFO: renamed from: h */
    public static List m1347h(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(18);
        }
        C0348G0 c0348g0M1302f = C0348G0.m1302f(abstractC0367S);
        Collection collectionMo1399p = abstractC0367S.mo1242L0().mo1399p();
        ArrayList arrayList = new ArrayList(collectionMo1399p.size());
        Iterator it = collectionMo1399p.iterator();
        while (it.hasNext()) {
            AbstractC0367S abstractC0367SM1344e = m1344e(abstractC0367S, (AbstractC0367S) it.next(), c0348g0M1302f);
            if (abstractC0367SM1344e != null) {
                arrayList.add(abstractC0367SM1344e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC1410m0 m1348i(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(63);
        }
        if (abstractC0367S.mo1242L0().mo267q() instanceof InterfaceC1410m0) {
            return (InterfaceC1410m0) abstractC0367S.mo1242L0().mo267q();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1349j(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(29);
        }
        if (abstractC0367S.mo1242L0().mo267q() instanceof InterfaceC1393e) {
            return false;
        }
        Iterator it = m1347h(abstractC0367S).iterator();
        while (it.hasNext()) {
            if (m1351l((AbstractC0367S) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1350k(AbstractC0367S abstractC0367S) {
        return abstractC0367S != null && abstractC0367S.mo1242L0() == f1326a.mo1242L0();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1351l(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(27);
        }
        if (abstractC0367S.mo1243M0()) {
            return true;
        }
        if (AbstractC0357L.m1370b(abstractC0367S) && m1351l(AbstractC0357L.m1369a(abstractC0367S).m1333U0())) {
            return true;
        }
        if (AbstractC0390h0.m1478c(abstractC0367S)) {
            return false;
        }
        if (m1352m(abstractC0367S)) {
            return m1349j(abstractC0367S);
        }
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0367S.mo1242L0();
        if (interfaceC0418v0Mo1242L0 instanceof C0366Q) {
            Iterator it = interfaceC0418v0Mo1242L0.mo1399p().iterator();
            while (it.hasNext()) {
                if (m1351l((AbstractC0367S) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1352m(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(60);
        }
        if (m1348i(abstractC0367S) != null) {
            return true;
        }
        abstractC0367S.mo1242L0();
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC0367S m1353n(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(2);
        }
        return m1355p(abstractC0367S, false);
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC0367S m1354o(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(1);
        }
        return m1355p(abstractC0367S, true);
    }

    /* JADX INFO: renamed from: p */
    public static AbstractC0367S m1355p(AbstractC0367S abstractC0367S, boolean z10) {
        if (abstractC0367S == null) {
            m1340a(3);
        }
        AbstractC0360M0 abstractC0360M0Mo1262P0 = abstractC0367S.mo1379O0().mo1262P0(z10);
        if (abstractC0360M0Mo1262P0 == null) {
            m1340a(4);
        }
        return abstractC0360M0Mo1262P0;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC0367S m1356q(AbstractC0367S abstractC0367S, boolean z10) {
        if (abstractC0367S == null) {
            m1340a(8);
        }
        if (z10) {
            return m1354o(abstractC0367S);
        }
        if (abstractC0367S == null) {
            m1340a(9);
        }
        return abstractC0367S;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC0382d0 m1357r(AbstractC0382d0 abstractC0382d0, boolean z10) {
        if (abstractC0382d0 == null) {
            m1340a(5);
        }
        if (!z10) {
            if (abstractC0382d0 == null) {
                m1340a(7);
            }
            return abstractC0382d0;
        }
        AbstractC0382d0 abstractC0382d0Mo1262P0 = abstractC0382d0.mo1262P0(true);
        if (abstractC0382d0Mo1262P0 == null) {
            m1340a(6);
        }
        return abstractC0382d0Mo1262P0;
    }

    /* JADX INFO: renamed from: s */
    public static InterfaceC0338B0 m1358s(InterfaceC1410m0 interfaceC1410m0) {
        if (interfaceC1410m0 == null) {
            m1340a(45);
        }
        return new C0396k0(interfaceC1410m0);
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC0338B0 m1359t(InterfaceC1410m0 interfaceC1410m0, AbstractC0347G abstractC0347G) {
        if (interfaceC1410m0 == null) {
            m1340a(46);
        }
        return abstractC0347G.mo1294b() == EnumC0352I0.SUPERTYPE ? new C0342D0(AbstractC0398l0.m1491b(interfaceC1410m0)) : new C0396k0(interfaceC1410m0);
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC0382d0 m1360u(InterfaceC0418v0 interfaceC0418v0, InterfaceC9262k interfaceC9262k, Function1 function1) {
        if (interfaceC0418v0 == null) {
            m1340a(12);
        }
        if (interfaceC9262k == null) {
            m1340a(13);
        }
        if (function1 == null) {
            m1340a(14);
        }
        AbstractC0382d0 abstractC0382d0M1415n = C0370V.m1415n(C0410r0.f1427b.m1560k(), interfaceC0418v0, m1346g(interfaceC0418v0.getParameters()), false, interfaceC9262k, function1);
        if (abstractC0382d0M1415n == null) {
            m1340a(15);
        }
        return abstractC0382d0M1415n;
    }

    /* JADX INFO: renamed from: v */
    public static AbstractC0382d0 m1361v(InterfaceC1399h interfaceC1399h, InterfaceC9262k interfaceC9262k, Function1 function1) {
        if (!C0564l.m2303m(interfaceC1399h)) {
            return m1360u(interfaceC1399h.mo240k(), interfaceC9262k, function1);
        }
        C0561i c0561iM2302d = C0564l.m2302d(EnumC0563k.f1883J, interfaceC1399h.toString());
        if (c0561iM2302d == null) {
            m1340a(11);
        }
        return c0561iM2302d;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m1362w(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m1340a(0);
        }
        return abstractC0367S == f1328c || abstractC0367S == f1329d;
    }
}
