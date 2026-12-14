package p177O8;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p034C9.AbstractC0339C;
import p034C9.AbstractC0344E0;
import p034C9.AbstractC0367S;
import p034C9.C0348G0;
import p034C9.EnumC0362N0;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1383Y;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1413o;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1429w;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p154M9.C1569k;
import p449k9.C7922f;
import p550s9.AbstractC9005e;
import p598w9.C9307c;
import p598w9.C9308d;
import p598w9.InterfaceC9310f;

/* JADX INFO: renamed from: O8.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1847K extends AbstractC1860Y implements InterfaceC1384Z {

    /* JADX INFO: renamed from: A */
    private InterfaceC1390c0 f6567A;

    /* JADX INFO: renamed from: B */
    private InterfaceC1390c0 f6568B;

    /* JADX INFO: renamed from: C */
    private List f6569C;

    /* JADX INFO: renamed from: D */
    private C1848L f6570D;

    /* JADX INFO: renamed from: E */
    private InterfaceC1388b0 f6571E;

    /* JADX INFO: renamed from: F */
    private boolean f6572F;

    /* JADX INFO: renamed from: G */
    private InterfaceC1429w f6573G;

    /* JADX INFO: renamed from: H */
    private InterfaceC1429w f6574H;

    /* JADX INFO: renamed from: o */
    private final EnumC1364E f6575o;

    /* JADX INFO: renamed from: p */
    private AbstractC1425u f6576p;

    /* JADX INFO: renamed from: q */
    private Collection f6577q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC1384Z f6578r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC1387b.a f6579s;

    /* JADX INFO: renamed from: t */
    private final boolean f6580t;

    /* JADX INFO: renamed from: u */
    private final boolean f6581u;

    /* JADX INFO: renamed from: v */
    private final boolean f6582v;

    /* JADX INFO: renamed from: w */
    private final boolean f6583w;

    /* JADX INFO: renamed from: x */
    private final boolean f6584x;

    /* JADX INFO: renamed from: y */
    private final boolean f6585y;

    /* JADX INFO: renamed from: z */
    private List f6586z;

    /* JADX INFO: renamed from: O8.K$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class a {

        /* JADX INFO: renamed from: a */
        private InterfaceC1409m f6587a;

        /* JADX INFO: renamed from: b */
        private EnumC1364E f6588b;

        /* JADX INFO: renamed from: c */
        private AbstractC1425u f6589c;

        /* JADX INFO: renamed from: f */
        private InterfaceC1387b.a f6592f;

        /* JADX INFO: renamed from: i */
        private InterfaceC1390c0 f6595i;

        /* JADX INFO: renamed from: k */
        private C7922f f6597k;

        /* JADX INFO: renamed from: l */
        private AbstractC0367S f6598l;

        /* JADX INFO: renamed from: d */
        private InterfaceC1384Z f6590d = null;

        /* JADX INFO: renamed from: e */
        private boolean f6591e = false;

        /* JADX INFO: renamed from: g */
        private AbstractC0344E0 f6593g = AbstractC0344E0.f1305b;

        /* JADX INFO: renamed from: h */
        private boolean f6594h = true;

        /* JADX INFO: renamed from: j */
        private List f6596j = null;

        public a() {
            this.f6587a = C1847K.this.mo230b();
            this.f6588b = C1847K.this.mo241l();
            this.f6589c = C1847K.this.getVisibility();
            this.f6592f = C1847K.this.mo2280i();
            this.f6595i = C1847K.this.f6567A;
            this.f6597k = C1847K.this.getName();
            this.f6598l = C1847K.this.getType();
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m7145a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: n */
        public InterfaceC1384Z m7158n() {
            return C1847K.this.m7134O0(this);
        }

        /* JADX INFO: renamed from: o */
        InterfaceC1386a0 m7159o() {
            InterfaceC1384Z interfaceC1384Z = this.f6590d;
            if (interfaceC1384Z == null) {
                return null;
            }
            return interfaceC1384Z.getGetter();
        }

        /* JADX INFO: renamed from: p */
        InterfaceC1388b0 m7160p() {
            InterfaceC1384Z interfaceC1384Z = this.f6590d;
            if (interfaceC1384Z == null) {
                return null;
            }
            return interfaceC1384Z.mo2277g();
        }

        /* JADX INFO: renamed from: q */
        public a m7161q(boolean z10) {
            this.f6594h = z10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m7162r(InterfaceC1387b.a aVar) {
            if (aVar == null) {
                m7145a(10);
            }
            this.f6592f = aVar;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public a m7163s(EnumC1364E enumC1364E) {
            if (enumC1364E == null) {
                m7145a(6);
            }
            this.f6588b = enumC1364E;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m7164t(InterfaceC1387b interfaceC1387b) {
            this.f6590d = (InterfaceC1384Z) interfaceC1387b;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public a m7165u(InterfaceC1409m interfaceC1409m) {
            if (interfaceC1409m == null) {
                m7145a(0);
            }
            this.f6587a = interfaceC1409m;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public a m7166v(AbstractC0344E0 abstractC0344E0) {
            if (abstractC0344E0 == null) {
                m7145a(15);
            }
            this.f6593g = abstractC0344E0;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m7167w(AbstractC1425u abstractC1425u) {
            if (abstractC1425u == null) {
                m7145a(8);
            }
            this.f6589c = abstractC1425u;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C1847K(InterfaceC1409m interfaceC1409m, InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, boolean z10, C7922f c7922f, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        super(interfaceC1409m, interfaceC1548h, c7922f, null, z10, interfaceC1400h0);
        if (interfaceC1409m == null) {
            m7132x(0);
        }
        if (interfaceC1548h == null) {
            m7132x(1);
        }
        if (enumC1364E == null) {
            m7132x(2);
        }
        if (abstractC1425u == null) {
            m7132x(3);
        }
        if (c7922f == null) {
            m7132x(4);
        }
        if (aVar == null) {
            m7132x(5);
        }
        if (interfaceC1400h0 == null) {
            m7132x(6);
        }
        this.f6577q = null;
        this.f6586z = Collections.EMPTY_LIST;
        this.f6575o = enumC1364E;
        this.f6576p = abstractC1425u;
        this.f6578r = interfaceC1384Z == null ? this : interfaceC1384Z;
        this.f6579s = aVar;
        this.f6580t = z11;
        this.f6581u = z12;
        this.f6582v = z13;
        this.f6583w = z14;
        this.f6584x = z15;
        this.f6585y = z16;
    }

    /* JADX INFO: renamed from: M0 */
    public static C1847K m7126M0(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, boolean z10, C7922f c7922f, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        if (interfaceC1409m == null) {
            m7132x(7);
        }
        if (interfaceC1548h == null) {
            m7132x(8);
        }
        if (enumC1364E == null) {
            m7132x(9);
        }
        if (abstractC1425u == null) {
            m7132x(10);
        }
        if (c7922f == null) {
            m7132x(11);
        }
        if (aVar == null) {
            m7132x(12);
        }
        if (interfaceC1400h0 == null) {
            m7132x(13);
        }
        return new C1847K(interfaceC1409m, null, interfaceC1548h, enumC1364E, abstractC1425u, z10, c7922f, aVar, interfaceC1400h0, z11, z12, z13, z14, z15, z16);
    }

    /* JADX INFO: renamed from: Q0 */
    private InterfaceC1400h0 m7127Q0(boolean z10, InterfaceC1384Z interfaceC1384Z) {
        InterfaceC1400h0 interfaceC1400h0Mo239j;
        if (z10) {
            if (interfaceC1384Z == null) {
                interfaceC1384Z = mo2263a();
            }
            interfaceC1400h0Mo239j = interfaceC1384Z.mo239j();
        } else {
            interfaceC1400h0Mo239j = InterfaceC1400h0.f4611a;
        }
        if (interfaceC1400h0Mo239j == null) {
            m7132x(28);
        }
        return interfaceC1400h0Mo239j;
    }

    /* JADX INFO: renamed from: R0 */
    private static InterfaceC1434z m7128R0(C0348G0 c0348g0, InterfaceC1383Y interfaceC1383Y) {
        if (c0348g0 == null) {
            m7132x(30);
        }
        if (interfaceC1383Y == null) {
            m7132x(31);
        }
        if (interfaceC1383Y.mo5296a0() != null) {
            return interfaceC1383Y.mo5296a0().mo177c(c0348g0);
        }
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    private static AbstractC1425u m7129W0(AbstractC1425u abstractC1425u, InterfaceC1387b.a aVar) {
        return (aVar == InterfaceC1387b.a.FAKE_OVERRIDE && AbstractC1423t.m5260g(abstractC1425u.mo5248f())) ? AbstractC1423t.f4626h : abstractC1425u;
    }

    /* JADX INFO: renamed from: b1 */
    private static InterfaceC1390c0 m7130b1(C0348G0 c0348g0, InterfaceC1384Z interfaceC1384Z, InterfaceC1390c0 interfaceC1390c0) {
        AbstractC0367S abstractC0367SM1315p = c0348g0.m1315p(interfaceC1390c0.getType(), EnumC0362N0.IN_VARIANCE);
        if (abstractC0367SM1315p == null) {
            return null;
        }
        return new C1850N(interfaceC1384Z, new C9307c(interfaceC1384Z, abstractC0367SM1315p, ((InterfaceC9310f) interfaceC1390c0.getValue()).mo39847a(), interfaceC1390c0.getValue()), interfaceC1390c0.getAnnotations());
    }

    /* JADX INFO: renamed from: c1 */
    private static InterfaceC1390c0 m7131c1(C0348G0 c0348g0, InterfaceC1384Z interfaceC1384Z, InterfaceC1390c0 interfaceC1390c0) {
        AbstractC0367S abstractC0367SM1315p = c0348g0.m1315p(interfaceC1390c0.getType(), EnumC0362N0.IN_VARIANCE);
        if (abstractC0367SM1315p == null) {
            return null;
        }
        return new C1850N(interfaceC1384Z, new C9308d(interfaceC1384Z, abstractC0367SM1315p, interfaceC1390c0.getValue()), interfaceC1390c0.getAnnotations());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7132x(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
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
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    objArr[1] = "getReturnType";
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: D0 */
    public boolean mo220D0() {
        return this.f6583w;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: G */
    public Object mo2235G(InterfaceC1385a.a aVar) {
        return null;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        return this.f6582v;
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1384Z mo2234C0(InterfaceC1409m interfaceC1409m, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, InterfaceC1387b.a aVar, boolean z10) {
        InterfaceC1384Z interfaceC1384ZM7158n = m7139V0().m7165u(interfaceC1409m).m7164t(null).m7163s(enumC1364E).m7167w(abstractC1425u).m7162r(aVar).m7161q(z10).m7158n();
        if (interfaceC1384ZM7158n == null) {
            m7132x(42);
        }
        return interfaceC1384ZM7158n;
    }

    @Override // p141L8.InterfaceC1428v0
    /* JADX INFO: renamed from: M */
    public boolean mo2272M() {
        return this.f6585y;
    }

    /* JADX INFO: renamed from: N0 */
    protected C1847K mo162N0(InterfaceC1409m interfaceC1409m, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, InterfaceC1384Z interfaceC1384Z, InterfaceC1387b.a aVar, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1409m == null) {
            m7132x(32);
        }
        if (enumC1364E == null) {
            m7132x(33);
        }
        if (abstractC1425u == null) {
            m7132x(34);
        }
        if (aVar == null) {
            m7132x(35);
        }
        if (c7922f == null) {
            m7132x(36);
        }
        if (interfaceC1400h0 == null) {
            m7132x(37);
        }
        return new C1847K(interfaceC1409m, interfaceC1384Z, getAnnotations(), enumC1364E, abstractC1425u, mo2276f0(), c7922f, aVar, interfaceC1400h0, mo2284o0(), isConst(), mo225K(), mo220D0(), isExternal(), mo2272M());
    }

    /* JADX INFO: renamed from: O0 */
    protected InterfaceC1384Z m7134O0(a aVar) {
        InterfaceC1390c0 interfaceC1390c0;
        Function0 function0;
        if (aVar == null) {
            m7132x(29);
        }
        C1847K c1847kMo162N0 = mo162N0(aVar.f6587a, aVar.f6588b, aVar.f6589c, aVar.f6590d, aVar.f6592f, aVar.f6597k, m7127Q0(aVar.f6591e, aVar.f6590d));
        List typeParameters = aVar.f6596j == null ? getTypeParameters() : aVar.f6596j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        C0348G0 c0348g0M1270b = AbstractC0339C.m1270b(typeParameters, aVar.f6593g, c1847kMo162N0, arrayList);
        AbstractC0367S abstractC0367S = aVar.f6598l;
        AbstractC0367S abstractC0367SM1315p = c0348g0M1270b.m1315p(abstractC0367S, EnumC0362N0.OUT_VARIANCE);
        if (abstractC0367SM1315p == null) {
            return null;
        }
        AbstractC0367S abstractC0367SM1315p2 = c0348g0M1270b.m1315p(abstractC0367S, EnumC0362N0.IN_VARIANCE);
        if (abstractC0367SM1315p2 != null) {
            c1847kMo162N0.mo7140X0(abstractC0367SM1315p2);
        }
        InterfaceC1390c0 interfaceC1390c1 = aVar.f6595i;
        if (interfaceC1390c1 != null) {
            InterfaceC1390c0 interfaceC1390c0Mo177c = interfaceC1390c1.mo177c(c0348g0M1270b);
            if (interfaceC1390c0Mo177c == null) {
                return null;
            }
            interfaceC1390c0 = interfaceC1390c0Mo177c;
        } else {
            interfaceC1390c0 = null;
        }
        InterfaceC1390c0 interfaceC1390c2 = this.f6568B;
        InterfaceC1390c0 interfaceC1390c0M7131c1 = interfaceC1390c2 != null ? m7131c1(c0348g0M1270b, c1847kMo162N0, interfaceC1390c2) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f6586z.iterator();
        while (it.hasNext()) {
            InterfaceC1390c0 interfaceC1390c0M7130b1 = m7130b1(c0348g0M1270b, c1847kMo162N0, (InterfaceC1390c0) it.next());
            if (interfaceC1390c0M7130b1 != null) {
                arrayList2.add(interfaceC1390c0M7130b1);
            }
        }
        c1847kMo162N0.m7142Z0(abstractC0367SM1315p, arrayList, interfaceC1390c0, interfaceC1390c0M7131c1, arrayList2);
        C1848L c1848l = this.f6570D == null ? null : new C1848L(c1847kMo162N0, this.f6570D.getAnnotations(), aVar.f6588b, m7129W0(this.f6570D.getVisibility(), aVar.f6592f), this.f6570D.mo5199S(), this.f6570D.isExternal(), this.f6570D.isInline(), aVar.f6592f, aVar.m7159o(), InterfaceC1400h0.f4611a);
        if (c1848l != null) {
            AbstractC0367S returnType = this.f6570D.getReturnType();
            c1848l.m7123K0(m7128R0(c0348g0M1270b, this.f6570D));
            c1848l.m7170N0(returnType != null ? c0348g0M1270b.m1315p(returnType, EnumC0362N0.OUT_VARIANCE) : null);
        }
        C1849M c1849m = this.f6571E == null ? null : new C1849M(c1847kMo162N0, this.f6571E.getAnnotations(), aVar.f6588b, m7129W0(this.f6571E.getVisibility(), aVar.f6592f), this.f6571E.mo5199S(), this.f6571E.isExternal(), this.f6571E.isInline(), aVar.f6592f, aVar.m7160p(), InterfaceC1400h0.f4611a);
        if (c1849m != null) {
            List listM7280N0 = AbstractC1879s.m7280N0(c1849m, this.f6571E.mo2278h(), c0348g0M1270b, false, false, null);
            if (listM7280N0 == null) {
                c1847kMo162N0.m7141Y0(true);
                listM7280N0 = Collections.singletonList(C1849M.m7171M0(c1849m, AbstractC9005e.m38595m(aVar.f6587a).m3763I(), ((InterfaceC1424t0) this.f6571E.mo2278h().get(0)).getAnnotations()));
            }
            if (listM7280N0.size() != 1) {
                throw new IllegalStateException();
            }
            c1849m.m7123K0(m7128R0(c0348g0M1270b, this.f6571E));
            c1849m.m7174O0((InterfaceC1424t0) listM7280N0.get(0));
        }
        InterfaceC1429w interfaceC1429w = this.f6573G;
        C1878r c1878r = interfaceC1429w == null ? null : new C1878r(interfaceC1429w.getAnnotations(), c1847kMo162N0);
        InterfaceC1429w interfaceC1429w2 = this.f6574H;
        c1847kMo162N0.m7137T0(c1848l, c1849m, c1878r, interfaceC1429w2 == null ? null : new C1878r(interfaceC1429w2.getAnnotations(), c1847kMo162N0));
        if (aVar.f6594h) {
            C1569k c1569kM5890d = C1569k.m5890d();
            Iterator it2 = mo2275e().iterator();
            while (it2.hasNext()) {
                c1569kM5890d.add(((InterfaceC1384Z) it2.next()).mo177c(c0348g0M1270b));
            }
            c1847kMo162N0.mo2238v0(c1569kM5890d);
        }
        if (isConst() && (function0 = this.f6631n) != null) {
            c1847kMo162N0.m7216I0(this.f6630i, function0);
        }
        return c1847kMo162N0;
    }

    @Override // p141L8.InterfaceC1384Z
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public C1848L getGetter() {
        return this.f6570D;
    }

    /* JADX INFO: renamed from: S0 */
    public void m7136S0(C1848L c1848l, InterfaceC1388b0 interfaceC1388b0) {
        m7137T0(c1848l, interfaceC1388b0, null, null);
    }

    /* JADX INFO: renamed from: T0 */
    public void m7137T0(C1848L c1848l, InterfaceC1388b0 interfaceC1388b0, InterfaceC1429w interfaceC1429w, InterfaceC1429w interfaceC1429w2) {
        this.f6570D = c1848l;
        this.f6571E = interfaceC1388b0;
        this.f6573G = interfaceC1429w;
        this.f6574H = interfaceC1429w2;
    }

    /* JADX INFO: renamed from: U0 */
    public boolean m7138U0() {
        return this.f6572F;
    }

    /* JADX INFO: renamed from: V0 */
    public a m7139V0() {
        return new a();
    }

    /* JADX INFO: renamed from: X0 */
    public void mo7140X0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m7132x(14);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public void m7141Y0(boolean z10) {
        this.f6572F = z10;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m7142Z0(AbstractC0367S abstractC0367S, List list, InterfaceC1390c0 interfaceC1390c0, InterfaceC1390c0 interfaceC1390c1, List list2) {
        if (abstractC0367S == null) {
            m7132x(17);
        }
        if (list == null) {
            m7132x(18);
        }
        if (list2 == null) {
            m7132x(19);
        }
        m7214E0(abstractC0367S);
        this.f6569C = new ArrayList(list);
        this.f6568B = interfaceC1390c1;
        this.f6567A = interfaceC1390c0;
        this.f6586z = list2;
    }

    /* JADX INFO: renamed from: a1 */
    public void m7143a1(AbstractC1425u abstractC1425u) {
        if (abstractC1425u == null) {
            m7132x(20);
        }
        this.f6576p = abstractC1425u;
    }

    @Override // p177O8.AbstractC1859X, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: b0 */
    public InterfaceC1390c0 mo2274b0() {
        return this.f6567A;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: e */
    public Collection mo2275e() {
        Collection collection = this.f6577q;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            m7132x(41);
        }
        return collection;
    }

    @Override // p141L8.InterfaceC1384Z
    /* JADX INFO: renamed from: g */
    public InterfaceC1388b0 mo2277g() {
        return this.f6571E;
    }

    @Override // p177O8.AbstractC1859X, p141L8.InterfaceC1385a
    public AbstractC0367S getReturnType() {
        AbstractC0367S type = getType();
        if (type == null) {
            m7132x(23);
        }
        return type;
    }

    @Override // p177O8.AbstractC1859X, p141L8.InterfaceC1385a
    public List getTypeParameters() {
        List list = this.f6569C;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        AbstractC1425u abstractC1425u = this.f6576p;
        if (abstractC1425u == null) {
            m7132x(25);
        }
        return abstractC1425u;
    }

    @Override // p177O8.AbstractC1859X, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: h0 */
    public InterfaceC1390c0 mo2279h0() {
        return this.f6568B;
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: i */
    public InterfaceC1387b.a mo2280i() {
        InterfaceC1387b.a aVar = this.f6579s;
        if (aVar == null) {
            m7132x(39);
        }
        return aVar;
    }

    @Override // p141L8.InterfaceC1426u0
    public boolean isConst() {
        return this.f6581u;
    }

    public boolean isExternal() {
        return this.f6584x;
    }

    @Override // p141L8.InterfaceC1384Z
    /* JADX INFO: renamed from: j0 */
    public InterfaceC1429w mo2281j0() {
        return this.f6574H;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: l */
    public EnumC1364E mo241l() {
        EnumC1364E enumC1364E = this.f6575o;
        if (enumC1364E == null) {
            m7132x(24);
        }
        return enumC1364E;
    }

    @Override // p141L8.InterfaceC1384Z
    /* JADX INFO: renamed from: m0 */
    public InterfaceC1429w mo2282m0() {
        return this.f6573G;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: n0 */
    public List mo2283n0() {
        List list = this.f6586z;
        if (list == null) {
            m7132x(22);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1426u0
    /* JADX INFO: renamed from: o0 */
    public boolean mo2284o0() {
        return this.f6580t;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo2886e(this, obj);
    }

    @Override // p141L8.InterfaceC1384Z
    /* JADX INFO: renamed from: v */
    public List mo2285v() {
        ArrayList arrayList = new ArrayList(2);
        C1848L c1848l = this.f6570D;
        if (c1848l != null) {
            arrayList.add(c1848l);
        }
        InterfaceC1388b0 interfaceC1388b0 = this.f6571E;
        if (interfaceC1388b0 != null) {
            arrayList.add(interfaceC1388b0);
        }
        return arrayList;
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: v0 */
    public void mo2238v0(Collection collection) {
        if (collection == null) {
            m7132x(40);
        }
        this.f6577q = collection;
    }

    @Override // p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: c */
    public InterfaceC1384Z mo177c(C0348G0 c0348g0) {
        if (c0348g0 == null) {
            m7132x(27);
        }
        return c0348g0.m1312k() ? this : m7139V0().m7166v(c0348g0.m1311j()).m7164t(mo2263a()).m7158n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [L8.Z] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: a */
    public InterfaceC1384Z mo2263a() {
        InterfaceC1384Z interfaceC1384Z = this.f6578r;
        ?? Mo2263a = this;
        if (interfaceC1384Z != this) {
            Mo2263a = interfaceC1384Z.mo2263a();
        }
        if (Mo2263a == 0) {
            m7132x(38);
        }
        return Mo2263a;
    }
}
