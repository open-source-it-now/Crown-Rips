package p105I8;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.p502ws.WebSocketProtocol;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0412s0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p117J8.C1098a;
import p141L8.AbstractC1421s;
import p141L8.AbstractC1433y;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p177O8.C1842F;
import p237T8.EnumC2380d;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: I8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0989i {

    /* JADX INFO: renamed from: g */
    public static final C7922f f3055g = C7922f.m34182k("<built-ins module>");

    /* JADX INFO: renamed from: a */
    private C1842F f3056a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0200i f3057b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0200i f3058c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f3059d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0198g f3060e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0205n f3061f;

    /* JADX INFO: renamed from: I8.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Function0 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection invoke() {
            return Arrays.asList(AbstractC0989i.this.m3789s().mo2262Z(C0995o.f3102A), AbstractC0989i.this.m3789s().mo2262Z(C0995o.f3104C), AbstractC0989i.this.m3789s().mo2262Z(C0995o.f3105D), AbstractC0989i.this.m3789s().mo2262Z(C0995o.f3103B));
        }
    }

    /* JADX INFO: renamed from: I8.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Function0 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(EnumC0992l.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (EnumC0992l enumC0992l : EnumC0992l.values()) {
                AbstractC0382d0 abstractC0382d0M3745r = AbstractC0989i.this.m3745r(enumC0992l.m3810j().m34183b());
                AbstractC0382d0 abstractC0382d0M3745r2 = AbstractC0989i.this.m3745r(enumC0992l.m3808f().m34183b());
                enumMap.put(enumC0992l, abstractC0382d0M3745r2);
                map.put(abstractC0382d0M3745r, abstractC0382d0M3745r2);
                map2.put(abstractC0382d0M3745r2, abstractC0382d0M3745r);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    /* JADX INFO: renamed from: I8.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Function1 {
        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC1393e invoke(C7922f c7922f) {
            InterfaceC1399h interfaceC1399hMo153e = AbstractC0989i.this.m3790t().mo153e(c7922f, EnumC2380d.FROM_BUILTINS);
            if (interfaceC1399hMo153e == null) {
                throw new AssertionError("Built-in class " + C0995o.f3102A.m34148b(c7922f) + " is not found");
            }
            if (interfaceC1399hMo153e instanceof InterfaceC1393e) {
                return (InterfaceC1393e) interfaceC1399hMo153e;
            }
            throw new AssertionError("Must be a class descriptor " + c7922f + ", but was " + interfaceC1399hMo153e);
        }
    }

    /* JADX INFO: renamed from: I8.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C1842F f3065a;

        d(C1842F c1842f) {
            this.f3065a = c1842f;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (AbstractC0989i.this.f3056a == null) {
                AbstractC0989i.this.f3056a = this.f3065a;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + AbstractC0989i.this.f3056a + " (attempting to reset to " + this.f3065a + ")");
        }
    }

    /* JADX INFO: renamed from: I8.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e {

        /* JADX INFO: renamed from: a */
        public final Map f3067a;

        /* JADX INFO: renamed from: b */
        public final Map f3068b;

        /* JADX INFO: renamed from: c */
        public final Map f3069c;

        /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m3801a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i10 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private e(Map map, Map map2, Map map3) {
            if (map == null) {
                m3801a(0);
            }
            if (map2 == null) {
                m3801a(1);
            }
            if (map3 == null) {
                m3801a(2);
            }
            this.f3067a = map;
            this.f3068b = map2;
            this.f3069c = map3;
        }
    }

    protected AbstractC0989i(InterfaceC0205n interfaceC0205n) {
        if (interfaceC0205n == null) {
            m3723a(0);
        }
        this.f3061f = interfaceC0205n;
        this.f3059d = interfaceC0205n.mo767d(new a());
        this.f3058c = interfaceC0205n.mo767d(new b());
        this.f3060e = interfaceC0205n.mo771h(new c());
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m3713A0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(131);
        }
        return m3736j0(abstractC0367S, C0995o.a.f3159K0.m34155i());
    }

    /* JADX INFO: renamed from: B */
    private static AbstractC0367S m3714B(AbstractC0367S abstractC0367S, InterfaceC1367H interfaceC1367H) {
        C7918b c7918bM38596n;
        C7918b c7918bM3840a;
        InterfaceC1393e interfaceC1393eM5290b;
        if (abstractC0367S == null) {
            m3723a(71);
        }
        if (interfaceC1367H == null) {
            m3723a(72);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q == null) {
            return null;
        }
        C0999s c0999s = C0999s.f3256a;
        if (!c0999s.m3841b(interfaceC1399hMo267q.getName()) || (c7918bM38596n = AbstractC9005e.m38596n(interfaceC1399hMo267q)) == null || (c7918bM3840a = c0999s.m3840a(c7918bM38596n)) == null || (interfaceC1393eM5290b = AbstractC1433y.m5290b(interfaceC1367H, c7918bM3840a)) == null) {
            return null;
        }
        return interfaceC1393eM5290b.mo180s();
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m3715B0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(129);
        }
        return m3736j0(abstractC0367S, C0995o.a.f3155I0.m34155i());
    }

    /* JADX INFO: renamed from: C0 */
    public static boolean m3716C0(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m3723a(10);
        }
        while (interfaceC1409m != null) {
            if (interfaceC1409m instanceof InterfaceC1373N) {
                return ((InterfaceC1373N) interfaceC1409m).mo5180d().m34154h(C0995o.f3137z);
            }
            interfaceC1409m = interfaceC1409m.mo230b();
        }
        return false;
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m3717D0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(142);
        }
        return m3740n0(abstractC0367S, C0995o.a.f3196f);
    }

    /* JADX INFO: renamed from: E0 */
    public static boolean m3718E0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(132);
        }
        return m3753y0(abstractC0367S) || m3715B0(abstractC0367S) || m3754z0(abstractC0367S) || m3713A0(abstractC0367S);
    }

    /* JADX INFO: renamed from: O */
    public static EnumC0992l m3719O(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(92);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q == null) {
            return null;
        }
        return m3720Q(interfaceC1399hMo267q);
    }

    /* JADX INFO: renamed from: Q */
    public static EnumC0992l m3720Q(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m3723a(77);
        }
        if (C0995o.a.f3177T0.contains(interfaceC1409m.getName())) {
            return (EnumC0992l) C0995o.a.f3181V0.get(AbstractC8498i.m36739m(interfaceC1409m));
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    private InterfaceC1393e m3721R(EnumC0992l enumC0992l) {
        if (enumC0992l == null) {
            m3723a(16);
        }
        return m3743q(enumC0992l.m3810j().m34183b());
    }

    /* JADX INFO: renamed from: T */
    public static EnumC0992l m3722T(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m3723a(76);
        }
        if (C0995o.a.f3175S0.contains(interfaceC1409m.getName())) {
            return (EnumC0992l) C0995o.a.f3179U0.get(AbstractC8498i.m36739m(interfaceC1409m));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m3723a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                        case ConnectionResult.API_DISABLED /* 23 */:
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case RequestError.NETWORK_FAILURE /* 40 */:
                        case RequestError.NO_DEV_KEY /* 41 */:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                        case ConnectionResult.API_DISABLED /* 23 */:
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case RequestError.NETWORK_FAILURE /* 40 */:
                        case RequestError.NO_DEV_KEY /* 41 */:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                case 51:
                                case 52:
                                case 53:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                        case 66:
                                        case 67:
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
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 160:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i10 == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i10 == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i10 == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i10 == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i10 == 81 || i10 == 84) {
            objArr[1] = "getArrayType";
        } else if (i10 == 86) {
            objArr[1] = "getEnumType";
        } else if (i10 != 87) {
            switch (i10) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i10) {
                        case ConnectionResult.SERVICE_UPDATING /* 18 */:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case ConnectionResult.API_DISABLED /* 23 */:
                            objArr[1] = "getKCallable";
                            break;
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case 33:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case 36:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case RequestError.NETWORK_FAILURE /* 40 */:
                            objArr[1] = "getMutableSet";
                            break;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case 61:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case 63:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isDeprecated";
                break;
            case 161:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i10) {
                        case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                        case ConnectionResult.API_DISABLED /* 23 */:
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case RequestError.NETWORK_FAILURE /* 40 */:
                        case RequestError.NO_DEV_KEY /* 41 */:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                        case 66:
                                        case 67:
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

    /* JADX INFO: renamed from: b0 */
    public static boolean m3725b0(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m3723a(108);
        }
        return m3730e(interfaceC1393e, C0995o.a.f3188b);
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m3727c0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(139);
        }
        return m3735i0(abstractC0367S, C0995o.a.f3188b);
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m3729d0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(88);
        }
        return m3735i0(abstractC0367S, C0995o.a.f3202i);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m3730e(InterfaceC1399h interfaceC1399h, C7920d c7920d) {
        if (interfaceC1399h == null) {
            m3723a(103);
        }
        if (c7920d == null) {
            m3723a(104);
        }
        return interfaceC1399h.getName().equals(c7920d.m34166j()) && c7920d.equals(AbstractC8498i.m36739m(interfaceC1399h));
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m3731e0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(90);
        }
        return m3729d0(abstractC0367S) || m3746r0(abstractC0367S);
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m3732f0(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m3723a(89);
        }
        return m3730e(interfaceC1393e, C0995o.a.f3202i) || m3720Q(interfaceC1393e) != null;
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m3733g0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(110);
        }
        return m3736j0(abstractC0367S, C0995o.a.f3204j);
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m3734h0(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m3723a(9);
        }
        return AbstractC8498i.m36744r(interfaceC1409m, InterfaceC0983c.class, false) != null;
    }

    /* JADX INFO: renamed from: i0 */
    private static boolean m3735i0(AbstractC0367S abstractC0367S, C7920d c7920d) {
        if (abstractC0367S == null) {
            m3723a(97);
        }
        if (c7920d == null) {
            m3723a(98);
        }
        return m3752x0(abstractC0367S.mo1242L0(), c7920d);
    }

    /* JADX INFO: renamed from: j0 */
    private static boolean m3736j0(AbstractC0367S abstractC0367S, C7920d c7920d) {
        if (abstractC0367S == null) {
            m3723a(134);
        }
        if (c7920d == null) {
            m3723a(135);
        }
        return m3735i0(abstractC0367S, c7920d) && !abstractC0367S.mo1243M0();
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m3737k0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(141);
        }
        return m3744q0(abstractC0367S);
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m3738l0(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m3723a(160);
        }
        if (interfaceC1409m.mo2263a().getAnnotations().mo188C0(C0995o.a.f3234y)) {
            return true;
        }
        if (interfaceC1409m instanceof InterfaceC1384Z) {
            InterfaceC1384Z interfaceC1384Z = (InterfaceC1384Z) interfaceC1409m;
            boolean zMo2276f0 = interfaceC1384Z.mo2276f0();
            InterfaceC1386a0 getter = interfaceC1384Z.getGetter();
            InterfaceC1388b0 interfaceC1388b0Mo2277g = interfaceC1384Z.mo2277g();
            if (getter != null && m3738l0(getter) && (!zMo2276f0 || (interfaceC1388b0Mo2277g != null && m3738l0(interfaceC1388b0Mo2277g)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m0 */
    public static boolean m3739m0(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m3723a(158);
        }
        return m3730e(interfaceC1393e, C0995o.a.f3209l0);
    }

    /* JADX INFO: renamed from: n0 */
    private static boolean m3740n0(AbstractC0367S abstractC0367S, C7920d c7920d) {
        if (abstractC0367S == null) {
            m3723a(105);
        }
        if (c7920d == null) {
            m3723a(106);
        }
        return !abstractC0367S.mo1243M0() && m3735i0(abstractC0367S, c7920d);
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m3741o0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(136);
        }
        return m3742p0(abstractC0367S) && !AbstractC0354J0.m1351l(abstractC0367S);
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m3742p0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(138);
        }
        return m3735i0(abstractC0367S, C0995o.a.f3190c);
    }

    /* JADX INFO: renamed from: q */
    private InterfaceC1393e m3743q(String str) {
        if (str == null) {
            m3723a(14);
        }
        InterfaceC1393e interfaceC1393e = (InterfaceC1393e) this.f3060e.invoke(C7922f.m34180f(str));
        if (interfaceC1393e == null) {
            m3723a(15);
        }
        return interfaceC1393e;
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m3744q0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(140);
        }
        return m3727c0(abstractC0367S) && abstractC0367S.mo1243M0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public AbstractC0382d0 m3745r(String str) {
        if (str == null) {
            m3723a(47);
        }
        AbstractC0382d0 abstractC0382d0Mo180s = m3743q(str).mo180s();
        if (abstractC0382d0Mo180s == null) {
            m3723a(48);
        }
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m3746r0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(91);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        return (interfaceC1399hMo267q == null || m3720Q(interfaceC1399hMo267q) == null) ? false : true;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m3747s0(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m3723a(96);
        }
        return m3722T(interfaceC1393e) != null;
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m3748t0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(94);
        }
        return !abstractC0367S.mo1243M0() && m3749u0(abstractC0367S);
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m3749u0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(95);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        return (interfaceC1399hMo267q instanceof InterfaceC1393e) && m3747s0((InterfaceC1393e) interfaceC1399hMo267q);
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m3750v0(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m3723a(107);
        }
        return m3730e(interfaceC1393e, C0995o.a.f3188b) || m3730e(interfaceC1393e, C0995o.a.f3190c);
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m3751w0(AbstractC0367S abstractC0367S) {
        return abstractC0367S != null && m3740n0(abstractC0367S, C0995o.a.f3200h);
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m3752x0(InterfaceC0418v0 interfaceC0418v0, C7920d c7920d) {
        if (interfaceC0418v0 == null) {
            m3723a(101);
        }
        if (c7920d == null) {
            m3723a(102);
        }
        InterfaceC1399h interfaceC1399hMo267q = interfaceC0418v0.mo267q();
        return (interfaceC1399hMo267q instanceof InterfaceC1393e) && m3730e(interfaceC1399hMo267q, c7920d);
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean m3753y0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(128);
        }
        return m3736j0(abstractC0367S, C0995o.a.f3153H0.m34155i());
    }

    /* JADX INFO: renamed from: z0 */
    public static boolean m3754z0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(130);
        }
        return m3736j0(abstractC0367S, C0995o.a.f3157J0.m34155i());
    }

    /* JADX INFO: renamed from: A */
    public AbstractC0382d0 m3755A() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.DOUBLE);
        if (abstractC0382d0M3770S == null) {
            m3723a(62);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: C */
    public AbstractC0382d0 m3756C() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.FLOAT);
        if (abstractC0382d0M3770S == null) {
            m3723a(61);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: D */
    public InterfaceC1393e m3757D(int i10) {
        return m3743q(C0995o.m3820b(i10));
    }

    /* JADX INFO: renamed from: E */
    public AbstractC0382d0 m3758E() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.INT);
        if (abstractC0382d0M3770S == null) {
            m3723a(59);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: F */
    public InterfaceC1393e m3759F() {
        InterfaceC1393e interfaceC1393eM3788p = m3788p(C0995o.a.f3209l0.m34169m());
        if (interfaceC1393eM3788p == null) {
            m3723a(21);
        }
        return interfaceC1393eM3788p;
    }

    /* JADX INFO: renamed from: F0 */
    public void m3760F0(C1842F c1842f) {
        if (c1842f == null) {
            m3723a(1);
        }
        this.f3061f.mo768e(new d(c1842f));
    }

    /* JADX INFO: renamed from: G */
    public AbstractC0382d0 m3761G() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.LONG);
        if (abstractC0382d0M3770S == null) {
            m3723a(60);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: H */
    public InterfaceC1393e m3762H() {
        return m3743q("Nothing");
    }

    /* JADX INFO: renamed from: I */
    public AbstractC0382d0 m3763I() {
        AbstractC0382d0 abstractC0382d0Mo180s = m3762H().mo180s();
        if (abstractC0382d0Mo180s == null) {
            m3723a(49);
        }
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: J */
    public AbstractC0382d0 m3764J() {
        AbstractC0382d0 abstractC0382d0Mo1264S0 = m3781i().mo1262P0(true);
        if (abstractC0382d0Mo1264S0 == null) {
            m3723a(52);
        }
        return abstractC0382d0Mo1264S0;
    }

    /* JADX INFO: renamed from: K */
    public AbstractC0382d0 m3765K() {
        AbstractC0382d0 abstractC0382d0Mo1264S0 = m3763I().mo1262P0(true);
        if (abstractC0382d0Mo1264S0 == null) {
            m3723a(50);
        }
        return abstractC0382d0Mo1264S0;
    }

    /* JADX INFO: renamed from: L */
    public InterfaceC1393e m3766L() {
        return m3743q("Number");
    }

    /* JADX INFO: renamed from: M */
    public AbstractC0382d0 m3767M() {
        AbstractC0382d0 abstractC0382d0Mo180s = m3766L().mo180s();
        if (abstractC0382d0Mo180s == null) {
            m3723a(56);
        }
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: N */
    protected InterfaceC1746c mo3768N() {
        InterfaceC1746c.b bVar = InterfaceC1746c.b.f5763a;
        if (bVar == null) {
            m3723a(4);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: P */
    public AbstractC0382d0 m3769P(EnumC0992l enumC0992l) {
        if (enumC0992l == null) {
            m3723a(73);
        }
        AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) ((e) this.f3058c.invoke()).f3067a.get(enumC0992l);
        if (abstractC0382d0 == null) {
            m3723a(74);
        }
        return abstractC0382d0;
    }

    /* JADX INFO: renamed from: S */
    public AbstractC0382d0 m3770S(EnumC0992l enumC0992l) {
        if (enumC0992l == null) {
            m3723a(54);
        }
        AbstractC0382d0 abstractC0382d0Mo180s = m3721R(enumC0992l).mo180s();
        if (abstractC0382d0Mo180s == null) {
            m3723a(55);
        }
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: U */
    public AbstractC0382d0 m3771U() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.SHORT);
        if (abstractC0382d0M3770S == null) {
            m3723a(58);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: V */
    protected InterfaceC0205n m3772V() {
        InterfaceC0205n interfaceC0205n = this.f3061f;
        if (interfaceC0205n == null) {
            m3723a(6);
        }
        return interfaceC0205n;
    }

    /* JADX INFO: renamed from: W */
    public InterfaceC1393e m3773W() {
        return m3743q("String");
    }

    /* JADX INFO: renamed from: X */
    public AbstractC0382d0 m3774X() {
        AbstractC0382d0 abstractC0382d0Mo180s = m3773W().mo180s();
        if (abstractC0382d0Mo180s == null) {
            m3723a(66);
        }
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: Y */
    public InterfaceC1393e m3775Y(int i10) {
        InterfaceC1393e interfaceC1393eM3788p = m3788p(C0995o.f3130s.m34148b(C7922f.m34180f(C0995o.m3822d(i10))));
        if (interfaceC1393eM3788p == null) {
            m3723a(18);
        }
        return interfaceC1393eM3788p;
    }

    /* JADX INFO: renamed from: Z */
    public InterfaceC1393e m3776Z() {
        return m3743q("Unit");
    }

    /* JADX INFO: renamed from: a0 */
    public AbstractC0382d0 m3777a0() {
        AbstractC0382d0 abstractC0382d0Mo180s = m3776Z().mo180s();
        if (abstractC0382d0Mo180s == null) {
            m3723a(65);
        }
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: f */
    protected void m3778f(boolean z10) {
        C1842F c1842f = new C1842F(f3055g, this.f3061f, this, null);
        this.f3056a = c1842f;
        c1842f.m7105M0(InterfaceC0982b.f3047a.m3684c().mo3681a(this.f3061f, this.f3056a, mo3793w(), mo3768N(), mo3779g(), z10));
        C1842F c1842f2 = this.f3056a;
        c1842f2.m7110U0(c1842f2);
    }

    /* JADX INFO: renamed from: g */
    protected InterfaceC1744a mo3779g() {
        InterfaceC1744a.a aVar = InterfaceC1744a.a.f5761a;
        if (aVar == null) {
            m3723a(3);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC1393e m3780h() {
        return m3743q("Any");
    }

    /* JADX INFO: renamed from: i */
    public AbstractC0382d0 m3781i() {
        AbstractC0382d0 abstractC0382d0Mo180s = m3780h().mo180s();
        if (abstractC0382d0Mo180s == null) {
            m3723a(51);
        }
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC1393e m3782j() {
        return m3743q("Array");
    }

    /* JADX INFO: renamed from: k */
    public AbstractC0367S m3783k(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m3723a(68);
        }
        AbstractC0367S abstractC0367SM3784l = m3784l(abstractC0367S);
        if (abstractC0367SM3784l != null) {
            return abstractC0367SM3784l;
        }
        throw new IllegalStateException("not array: " + abstractC0367S);
    }

    /* JADX INFO: renamed from: l */
    public AbstractC0367S m3784l(AbstractC0367S abstractC0367S) {
        AbstractC0367S abstractC0367SM3714B;
        if (abstractC0367S == null) {
            m3723a(70);
        }
        if (m3729d0(abstractC0367S)) {
            if (abstractC0367S.mo1240J0().size() != 1) {
                return null;
            }
            return ((InterfaceC0338B0) abstractC0367S.mo1240J0().get(0)).getType();
        }
        AbstractC0367S abstractC0367SM1353n = AbstractC0354J0.m1353n(abstractC0367S);
        AbstractC0367S abstractC0367S2 = (AbstractC0367S) ((e) this.f3058c.invoke()).f3069c.get(abstractC0367SM1353n);
        if (abstractC0367S2 != null) {
            return abstractC0367S2;
        }
        InterfaceC1367H interfaceC1367HM36734h = AbstractC8498i.m36734h(abstractC0367SM1353n);
        if (interfaceC1367HM36734h == null || (abstractC0367SM3714B = m3714B(abstractC0367SM1353n, interfaceC1367HM36734h)) == null) {
            return null;
        }
        return abstractC0367SM3714B;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC0382d0 m3785m(EnumC0362N0 enumC0362N0, AbstractC0367S abstractC0367S) {
        if (enumC0362N0 == null) {
            m3723a(82);
        }
        if (abstractC0367S == null) {
            m3723a(83);
        }
        AbstractC0382d0 abstractC0382d0M3786n = m3786n(enumC0362N0, abstractC0367S, InterfaceC1548h.f5150g.m5836b());
        if (abstractC0382d0M3786n == null) {
            m3723a(84);
        }
        return abstractC0382d0M3786n;
    }

    /* JADX INFO: renamed from: n */
    public AbstractC0382d0 m3786n(EnumC0362N0 enumC0362N0, AbstractC0367S abstractC0367S, InterfaceC1548h interfaceC1548h) {
        if (enumC0362N0 == null) {
            m3723a(78);
        }
        if (abstractC0367S == null) {
            m3723a(79);
        }
        if (interfaceC1548h == null) {
            m3723a(80);
        }
        AbstractC0382d0 abstractC0382d0M1409h = C0370V.m1409h(AbstractC0412s0.m1565b(interfaceC1548h), m3782j(), Collections.singletonList(new C0342D0(enumC0362N0, abstractC0367S)));
        if (abstractC0382d0M1409h == null) {
            m3723a(81);
        }
        return abstractC0382d0M1409h;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC0382d0 m3787o() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.BOOLEAN);
        if (abstractC0382d0M3770S == null) {
            m3723a(64);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC1393e m3788p(C7919c c7919c) {
        if (c7919c == null) {
            m3723a(12);
        }
        InterfaceC1393e interfaceC1393eM5253d = AbstractC1421s.m5253d(m3789s(), c7919c, EnumC2380d.FROM_BUILTINS);
        if (interfaceC1393eM5253d == null) {
            m3723a(13);
        }
        return interfaceC1393eM5253d;
    }

    /* JADX INFO: renamed from: s */
    public C1842F m3789s() {
        if (this.f3056a == null) {
            this.f3056a = (C1842F) this.f3057b.invoke();
        }
        C1842F c1842f = this.f3056a;
        if (c1842f == null) {
            m3723a(7);
        }
        return c1842f;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC9262k m3790t() {
        InterfaceC9262k interfaceC9262kMo5194p = m3789s().mo2262Z(C0995o.f3102A).mo5194p();
        if (interfaceC9262kMo5194p == null) {
            m3723a(11);
        }
        return interfaceC9262kMo5194p;
    }

    /* JADX INFO: renamed from: u */
    public AbstractC0382d0 m3791u() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.BYTE);
        if (abstractC0382d0M3770S == null) {
            m3723a(57);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: v */
    public AbstractC0382d0 m3792v() {
        AbstractC0382d0 abstractC0382d0M3770S = m3770S(EnumC0992l.CHAR);
        if (abstractC0382d0M3770S == null) {
            m3723a(63);
        }
        return abstractC0382d0M3770S;
    }

    /* JADX INFO: renamed from: w */
    protected Iterable mo3793w() {
        List listSingletonList = Collections.singletonList(new C1098a(this.f3061f, m3789s()));
        if (listSingletonList == null) {
            m3723a(5);
        }
        return listSingletonList;
    }

    /* JADX INFO: renamed from: x */
    public InterfaceC1393e m3794x() {
        InterfaceC1393e interfaceC1393eM3788p = m3788p(C0995o.a.f3183X);
        if (interfaceC1393eM3788p == null) {
            m3723a(35);
        }
        return interfaceC1393eM3788p;
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC1393e m3795y() {
        return m3743q("Comparable");
    }

    /* JADX INFO: renamed from: z */
    public AbstractC0382d0 m3796z() {
        AbstractC0382d0 abstractC0382d0M3764J = m3764J();
        if (abstractC0382d0M3764J == null) {
            m3723a(53);
        }
        return abstractC0382d0M3764J;
    }
}
