package com.google.protobuf;

import android.support.v4.media.session.AbstractC3267b;
import com.appsflyer.attribution.RequestError;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5749G implements InterfaceC5760S {

    /* JADX INFO: renamed from: r */
    private static final int[] f22202r = new int[0];

    /* JADX INFO: renamed from: s */
    private static final Unsafe f22203s = AbstractC5773c0.m24690B();

    /* JADX INFO: renamed from: a */
    private final int[] f22204a;

    /* JADX INFO: renamed from: b */
    private final Object[] f22205b;

    /* JADX INFO: renamed from: c */
    private final int f22206c;

    /* JADX INFO: renamed from: d */
    private final int f22207d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5746D f22208e;

    /* JADX INFO: renamed from: f */
    private final boolean f22209f;

    /* JADX INFO: renamed from: g */
    private final boolean f22210g;

    /* JADX INFO: renamed from: h */
    private final EnumC5755M f22211h;

    /* JADX INFO: renamed from: i */
    private final boolean f22212i;

    /* JADX INFO: renamed from: j */
    private final int[] f22213j;

    /* JADX INFO: renamed from: k */
    private final int f22214k;

    /* JADX INFO: renamed from: l */
    private final int f22215l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC5751I f22216m;

    /* JADX INFO: renamed from: n */
    private final AbstractC5793u f22217n;

    /* JADX INFO: renamed from: o */
    private final AbstractC5766Y f22218o;

    /* JADX INFO: renamed from: p */
    private final AbstractC5783k f22219p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC5797y f22220q;

    private C5749G(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC5746D interfaceC5746D, EnumC5755M enumC5755M, boolean z10, int[] iArr2, int i12, int i13, InterfaceC5751I interfaceC5751I, AbstractC5793u abstractC5793u, AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, InterfaceC5797y interfaceC5797y) {
        this.f22204a = iArr;
        this.f22205b = objArr;
        this.f22206c = i10;
        this.f22207d = i11;
        this.f22210g = interfaceC5746D instanceof AbstractC5788p;
        this.f22211h = enumC5755M;
        this.f22209f = abstractC5783k != null && abstractC5783k.mo24910d(interfaceC5746D);
        this.f22212i = z10;
        this.f22213j = iArr2;
        this.f22214k = i12;
        this.f22215l = i13;
        this.f22216m = interfaceC5751I;
        this.f22217n = abstractC5793u;
        this.f22218o = abstractC5766Y;
        this.f22219p = abstractC5783k;
        this.f22208e = interfaceC5746D;
        this.f22220q = interfaceC5797y;
    }

    /* JADX INFO: renamed from: A */
    private void m24502A(Object obj, Object obj2, int i10) {
        if (m24539p(obj2, i10)) {
            long jM24511J = m24511J(m24530c0(i10));
            Unsafe unsafe = f22203s;
            Object object = unsafe.getObject(obj2, jM24511J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m24510I(i10) + " is present but null: " + obj2);
            }
            InterfaceC5760S interfaceC5760SM24537n = m24537n(i10);
            if (!m24539p(obj, i10)) {
                if (m24544u(object)) {
                    Object objMo24551b = interfaceC5760SM24537n.mo24551b();
                    interfaceC5760SM24537n.mo24550a(objMo24551b, object);
                    unsafe.putObject(obj, jM24511J, objMo24551b);
                } else {
                    unsafe.putObject(obj, jM24511J, object);
                }
                m24524W(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM24511J);
            if (!m24544u(object2)) {
                Object objMo24551b2 = interfaceC5760SM24537n.mo24551b();
                interfaceC5760SM24537n.mo24550a(objMo24551b2, object2);
                unsafe.putObject(obj, jM24511J, objMo24551b2);
                object2 = objMo24551b2;
            }
            interfaceC5760SM24537n.mo24550a(object2, object);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m24503B(Object obj, Object obj2, int i10) {
        int iM24510I = m24510I(i10);
        if (m24546w(obj2, iM24510I, i10)) {
            long jM24511J = m24511J(m24530c0(i10));
            Unsafe unsafe = f22203s;
            Object object = unsafe.getObject(obj2, jM24511J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m24510I(i10) + " is present but null: " + obj2);
            }
            InterfaceC5760S interfaceC5760SM24537n = m24537n(i10);
            if (!m24546w(obj, iM24510I, i10)) {
                if (m24544u(object)) {
                    Object objMo24551b = interfaceC5760SM24537n.mo24551b();
                    interfaceC5760SM24537n.mo24550a(objMo24551b, object);
                    unsafe.putObject(obj, jM24511J, objMo24551b);
                } else {
                    unsafe.putObject(obj, jM24511J, object);
                }
                m24525X(obj, iM24510I, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM24511J);
            if (!m24544u(object2)) {
                Object objMo24551b2 = interfaceC5760SM24537n.mo24551b();
                interfaceC5760SM24537n.mo24550a(objMo24551b2, object2);
                unsafe.putObject(obj, jM24511J, objMo24551b2);
                object2 = objMo24551b2;
            }
            interfaceC5760SM24537n.mo24550a(object2, object);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m24504C(Object obj, Object obj2, int i10) {
        int iM24530c0 = m24530c0(i10);
        long jM24511J = m24511J(iM24530c0);
        int iM24510I = m24510I(i10);
        switch (m24529b0(iM24530c0)) {
            case 0:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24699K(obj, jM24511J, AbstractC5773c0.m24727v(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 1:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24700L(obj, jM24511J, AbstractC5773c0.m24728w(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 2:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24702N(obj, jM24511J, AbstractC5773c0.m24730y(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 3:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24702N(obj, jM24511J, AbstractC5773c0.m24730y(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 4:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24701M(obj, jM24511J, AbstractC5773c0.m24729x(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 5:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24702N(obj, jM24511J, AbstractC5773c0.m24730y(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 6:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24701M(obj, jM24511J, AbstractC5773c0.m24729x(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 7:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24694F(obj, jM24511J, AbstractC5773c0.m24721p(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 8:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24703O(obj, jM24511J, AbstractC5773c0.m24689A(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 9:
                m24502A(obj, obj2, i10);
                break;
            case 10:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24703O(obj, jM24511J, AbstractC5773c0.m24689A(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 11:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24701M(obj, jM24511J, AbstractC5773c0.m24729x(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 12:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24701M(obj, jM24511J, AbstractC5773c0.m24729x(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 13:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24701M(obj, jM24511J, AbstractC5773c0.m24729x(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 14:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24702N(obj, jM24511J, AbstractC5773c0.m24730y(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 15:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24701M(obj, jM24511J, AbstractC5773c0.m24729x(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 16:
                if (m24539p(obj2, i10)) {
                    AbstractC5773c0.m24702N(obj, jM24511J, AbstractC5773c0.m24730y(obj2, jM24511J));
                    m24524W(obj, i10);
                }
                break;
            case 17:
                m24502A(obj, obj2, i10);
                break;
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
            case 47:
            case 48:
            case 49:
                this.f22217n.mo24986d(obj, obj2, jM24511J);
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                AbstractC5762U.m24622f(this.f22220q, obj, obj2, jM24511J);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (m24546w(obj2, iM24510I, i10)) {
                    AbstractC5773c0.m24703O(obj, jM24511J, AbstractC5773c0.m24689A(obj2, jM24511J));
                    m24525X(obj, iM24510I, i10);
                }
                break;
            case 60:
                m24503B(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (m24546w(obj2, iM24510I, i10)) {
                    AbstractC5773c0.m24703O(obj, jM24511J, AbstractC5773c0.m24689A(obj2, jM24511J));
                    m24525X(obj, iM24510I, i10);
                }
                break;
            case 68:
                m24503B(obj, obj2, i10);
                break;
        }
    }

    /* JADX INFO: renamed from: D */
    private Object m24505D(Object obj, int i10) {
        InterfaceC5760S interfaceC5760SM24537n = m24537n(i10);
        long jM24511J = m24511J(m24530c0(i10));
        if (!m24539p(obj, i10)) {
            return interfaceC5760SM24537n.mo24551b();
        }
        Object object = f22203s.getObject(obj, jM24511J);
        if (m24544u(object)) {
            return object;
        }
        Object objMo24551b = interfaceC5760SM24537n.mo24551b();
        if (object != null) {
            interfaceC5760SM24537n.mo24550a(objMo24551b, object);
        }
        return objMo24551b;
    }

    /* JADX INFO: renamed from: E */
    private Object m24506E(Object obj, int i10, int i11) {
        InterfaceC5760S interfaceC5760SM24537n = m24537n(i11);
        if (!m24546w(obj, i10, i11)) {
            return interfaceC5760SM24537n.mo24551b();
        }
        Object object = f22203s.getObject(obj, m24511J(m24530c0(i11)));
        if (m24544u(object)) {
            return object;
        }
        Object objMo24551b = interfaceC5760SM24537n.mo24551b();
        if (object != null) {
            interfaceC5760SM24537n.mo24550a(objMo24551b, object);
        }
        return objMo24551b;
    }

    /* JADX INFO: renamed from: F */
    static C5749G m24507F(Class cls, InterfaceC5744B interfaceC5744B, InterfaceC5751I interfaceC5751I, AbstractC5793u abstractC5793u, AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, InterfaceC5797y interfaceC5797y) {
        if (interfaceC5744B instanceof C5758P) {
            return m24509H((C5758P) interfaceC5744B, interfaceC5751I, abstractC5793u, abstractC5766Y, abstractC5783k, interfaceC5797y);
        }
        AbstractC3267b.m12643a(interfaceC5744B);
        return m24508G(null, interfaceC5751I, abstractC5793u, abstractC5766Y, abstractC5783k, interfaceC5797y);
    }

    /* JADX INFO: renamed from: G */
    static C5749G m24508G(AbstractC5763V abstractC5763V, InterfaceC5751I interfaceC5751I, AbstractC5793u abstractC5793u, AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, InterfaceC5797y interfaceC5797y) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    /* JADX INFO: renamed from: H */
    static C5749G m24509H(C5758P c5758p, InterfaceC5751I interfaceC5751I, AbstractC5793u abstractC5793u, AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, InterfaceC5797y interfaceC5797y) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        int iObjectFieldOffset3;
        int i31;
        Field fieldM24523V;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldM24523V2;
        int i35;
        Object obj2;
        Field fieldM24523V3;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strM24575e = c5758p.m24575e();
        int length = strM24575e.length();
        char c10 = 55296;
        if (strM24575e.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strM24575e.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strM24575e.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strM24575e.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt2 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i16 = 0;
            i11 = 0;
            i15 = 0;
            iArr = f22202r;
            i14 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strM24575e.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strM24575e.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i24;
                }
                iCharAt3 = i45 | (cCharAt8 << i46);
                i44 = i24;
            }
            int i47 = i44 + 1;
            int iCharAt4 = strM24575e.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strM24575e.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i23;
                }
                iCharAt4 = i48 | (cCharAt7 << i49);
                i47 = i23;
            }
            int i50 = i47 + 1;
            int iCharAt5 = strM24575e.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strM24575e.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i22;
                }
                iCharAt5 = i51 | (cCharAt6 << i52);
                i50 = i22;
            }
            int i53 = i50 + 1;
            int iCharAt6 = strM24575e.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strM24575e.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i21;
                }
                iCharAt6 = i54 | (cCharAt5 << i55);
                i53 = i21;
            }
            int i56 = i53 + 1;
            iCharAt = strM24575e.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strM24575e.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i20;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i20;
            }
            int i59 = i56 + 1;
            int iCharAt7 = strM24575e.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strM24575e.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i19;
                }
                iCharAt7 = i60 | (cCharAt3 << i61);
                i59 = i19;
            }
            int i62 = i59 + 1;
            int iCharAt8 = strM24575e.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strM24575e.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i18;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i18;
            }
            int i65 = i62 + 1;
            int iCharAt9 = strM24575e.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strM24575e.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i17;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i11 = (iCharAt3 * 2) + iCharAt4;
            int i68 = iCharAt7;
            i12 = iCharAt5;
            i13 = i68;
            i14 = iCharAt3;
            iArr = iArr2;
            i15 = iCharAt9;
            i41 = i65;
            i16 = iCharAt6;
        }
        Unsafe unsafe = f22203s;
        Object[] objArrM24574d = c5758p.m24574d();
        Class<?> cls = c5758p.mo24489b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i13;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strM24575e.charAt(i41);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strM24575e.charAt(i76);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i25 = i38;
            } else {
                i25 = i74;
            }
            int i78 = i25 + 1;
            int iCharAt11 = strM24575e.charAt(i25);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strM24575e.charAt(i80);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i26 = i37;
            } else {
                i26 = i78;
            }
            int i82 = iCharAt11 & JfifUtil.MARKER_FIRST_BYTE;
            int i83 = length;
            if ((iCharAt11 & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int[] iArr4 = iArr3;
            if (i82 >= 51) {
                int i84 = i26 + 1;
                int iCharAt12 = strM24575e.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i36 = i84 + 1;
                        cCharAt10 = strM24575e.charAt(i84);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i84 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i86);
                    i84 = i36;
                }
                int i87 = i82 - 51;
                int i88 = i84;
                if (i87 == 9 || i87 == 17) {
                    i33 = i11 + 1;
                    objArr[((i73 / 3) * 2) + 1] = objArrM24574d[i11];
                } else {
                    if (i87 == 12 && (c5758p.mo24490c().equals(EnumC5755M.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrM24574d[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrM24574d[i34];
                    if (obj instanceof Field) {
                        fieldM24523V2 = (Field) obj;
                    } else {
                        fieldM24523V2 = m24523V(cls, (String) obj);
                        objArrM24574d[i34] = fieldM24523V2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM24523V2);
                    i35 = i34 + 1;
                    obj2 = objArrM24574d[i35];
                    if (obj2 instanceof Field) {
                        fieldM24523V3 = (Field) obj2;
                    } else {
                        fieldM24523V3 = m24523V(cls, (String) obj2);
                        objArrM24574d[i35] = fieldM24523V3;
                    }
                    strM24575e = strM24575e;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM24523V3);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrM24574d[i34];
                if (obj instanceof Field) {
                    fieldM24523V2 = (Field) obj;
                } else {
                    fieldM24523V2 = m24523V(cls, (String) obj);
                    objArrM24574d[i34] = fieldM24523V2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM24523V2);
                i35 = i34 + 1;
                obj2 = objArrM24574d[i35];
                if (obj2 instanceof Field) {
                    fieldM24523V3 = (Field) obj2;
                } else {
                    fieldM24523V3 = m24523V(cls, (String) obj2);
                    objArrM24574d[i35] = fieldM24523V3;
                }
                strM24575e = strM24575e;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM24523V3);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldM24523V4 = m24523V(cls, (String) objArrM24574d[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldM24523V4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrM24574d[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (c5758p.mo24490c() == EnumC5755M.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrM24574d[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM24523V4);
                        if ((iCharAt11 & 4096) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i90 = i26 + 1;
                            int iCharAt13 = strM24575e.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i29 = i90 + 1;
                                    cCharAt9 = strM24575e.charAt(i90);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt9 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i29;
                                }
                                iCharAt13 = i91 | (cCharAt9 << i92);
                            } else {
                                i29 = i90;
                            }
                            int i93 = (i14 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrM24574d[i93];
                            if (obj3 instanceof Field) {
                                fieldM24523V = (Field) obj3;
                            } else {
                                fieldM24523V = m24523V(cls, (String) obj3);
                                objArrM24574d[i93] = fieldM24523V;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM24523V);
                            i30 = iCharAt13 % 32;
                        }
                        int i94 = iObjectFieldOffset2;
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i94;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    } else {
                        if (i82 == 50) {
                            int i95 = i71 + 1;
                            iArr[i71] = i73;
                            int i96 = (i73 / 3) * 2;
                            int i97 = i11 + 2;
                            objArr[i96] = objArrM24574d[i89];
                            if ((iCharAt11 & 2048) != 0) {
                                i28 = i11 + 3;
                                objArr[i96 + 1] = objArrM24574d[i97];
                                i27 = iCharAt10;
                                i71 = i95;
                            } else {
                                i28 = i97;
                                i71 = i95;
                                i27 = iCharAt10;
                            }
                        } else {
                            i27 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM24523V4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        }
                        int i98 = iObjectFieldOffset2;
                        if (i82 >= 18) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i98;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    }
                    i28 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM24523V4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    }
                    int i99 = iObjectFieldOffset2;
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                    iObjectFieldOffset3 = i99;
                    i31 = iObjectFieldOffset;
                    i11 = i28;
                    i41 = i29;
                }
                i28 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM24523V4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                }
                int i910 = iObjectFieldOffset2;
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
                iObjectFieldOffset3 = i910;
                i31 = iObjectFieldOffset;
                i11 = i28;
                i41 = i29;
            }
            int i100 = i73 + 1;
            iArr4[i73] = i27;
            int i101 = i73 + 2;
            int i102 = iObjectFieldOffset3;
            iArr4[i100] = ((iCharAt11 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 536870912 : 0) | ((iCharAt11 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | i31;
            i73 += 3;
            iArr4[i101] = (i30 << 20) | i102;
            length = i83;
            iArr3 = iArr4;
            strM24575e = strM24575e;
            c10 = 55296;
        }
        return new C5749G(iArr3, objArr, i12, i16, c5758p.mo24489b(), c5758p.mo24490c(), false, iArr, i15, i69, interfaceC5751I, abstractC5793u, abstractC5766Y, abstractC5783k, interfaceC5797y);
    }

    /* JADX INFO: renamed from: I */
    private int m24510I(int i10) {
        return this.f22204a[i10];
    }

    /* JADX INFO: renamed from: J */
    private static long m24511J(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: K */
    private static boolean m24512K(Object obj, long j10) {
        return ((Boolean) AbstractC5773c0.m24689A(obj, j10)).booleanValue();
    }

    /* JADX INFO: renamed from: L */
    private static double m24513L(Object obj, long j10) {
        return ((Double) AbstractC5773c0.m24689A(obj, j10)).doubleValue();
    }

    /* JADX INFO: renamed from: M */
    private static float m24514M(Object obj, long j10) {
        return ((Float) AbstractC5773c0.m24689A(obj, j10)).floatValue();
    }

    /* JADX INFO: renamed from: N */
    private static int m24515N(Object obj, long j10) {
        return ((Integer) AbstractC5773c0.m24689A(obj, j10)).intValue();
    }

    /* JADX INFO: renamed from: O */
    private static long m24516O(Object obj, long j10) {
        return ((Long) AbstractC5773c0.m24689A(obj, j10)).longValue();
    }

    /* JADX INFO: renamed from: P */
    private int m24517P(int i10) {
        if (i10 < this.f22206c || i10 > this.f22207d) {
            return -1;
        }
        return m24526Y(i10, 0);
    }

    /* JADX INFO: renamed from: Q */
    private int m24518Q(int i10) {
        return this.f22204a[i10 + 2];
    }

    /* JADX INFO: renamed from: R */
    private void m24519R(Object obj, long j10, InterfaceC5759Q interfaceC5759Q, InterfaceC5760S interfaceC5760S, C5782j c5782j) {
        interfaceC5759Q.mo24585J(this.f22217n.mo24987e(obj, j10), interfaceC5760S, c5782j);
    }

    /* JADX INFO: renamed from: S */
    private void m24520S(Object obj, int i10, InterfaceC5759Q interfaceC5759Q, InterfaceC5760S interfaceC5760S, C5782j c5782j) {
        interfaceC5759Q.mo24587L(this.f22217n.mo24987e(obj, m24511J(i10)), interfaceC5760S, c5782j);
    }

    /* JADX INFO: renamed from: T */
    private void m24521T(Object obj, int i10, InterfaceC5759Q interfaceC5759Q) {
        if (m24538o(i10)) {
            AbstractC5773c0.m24703O(obj, m24511J(i10), interfaceC5759Q.mo24583H());
        } else if (this.f22210g) {
            AbstractC5773c0.m24703O(obj, m24511J(i10), interfaceC5759Q.mo24611v());
        } else {
            AbstractC5773c0.m24703O(obj, m24511J(i10), interfaceC5759Q.mo24615z());
        }
    }

    /* JADX INFO: renamed from: U */
    private void m24522U(Object obj, int i10, InterfaceC5759Q interfaceC5759Q) {
        if (m24538o(i10)) {
            interfaceC5759Q.mo24614y(this.f22217n.mo24987e(obj, m24511J(i10)));
        } else {
            interfaceC5759Q.mo24613x(this.f22217n.mo24987e(obj, m24511J(i10)));
        }
    }

    /* JADX INFO: renamed from: V */
    private static Field m24523V(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: W */
    private void m24524W(Object obj, int i10) {
        int iM24518Q = m24518Q(i10);
        long j10 = 1048575 & iM24518Q;
        if (j10 == 1048575) {
            return;
        }
        AbstractC5773c0.m24701M(obj, j10, (1 << (iM24518Q >>> 20)) | AbstractC5773c0.m24729x(obj, j10));
    }

    /* JADX INFO: renamed from: X */
    private void m24525X(Object obj, int i10, int i11) {
        AbstractC5773c0.m24701M(obj, m24518Q(i11) & 1048575, i10);
    }

    /* JADX INFO: renamed from: Y */
    private int m24526Y(int i10, int i11) {
        int length = (this.f22204a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iM24510I = m24510I(i13);
            if (i10 == iM24510I) {
                return i13;
            }
            if (i10 < iM24510I) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Z */
    private void m24527Z(Object obj, int i10, Object obj2) {
        f22203s.putObject(obj, m24511J(m24530c0(i10)), obj2);
        m24524W(obj, i10);
    }

    /* JADX INFO: renamed from: a0 */
    private void m24528a0(Object obj, int i10, int i11, Object obj2) {
        f22203s.putObject(obj, m24511J(m24530c0(i11)), obj2);
        m24525X(obj, i10, i11);
    }

    /* JADX INFO: renamed from: b0 */
    private static int m24529b0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: c0 */
    private int m24530c0(int i10) {
        return this.f22204a[i10 + 1];
    }

    /* JADX INFO: renamed from: h */
    private boolean m24531h(Object obj, Object obj2, int i10) {
        return m24539p(obj, i10) == m24539p(obj2, i10);
    }

    /* JADX INFO: renamed from: i */
    private static void m24532i(Object obj) {
        if (m24544u(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX INFO: renamed from: j */
    private boolean m24533j(Object obj, Object obj2, int i10) {
        int iM24530c0 = m24530c0(i10);
        long jM24511J = m24511J(iM24530c0);
        switch (m24529b0(iM24530c0)) {
            case 0:
                return m24531h(obj, obj2, i10) && Double.doubleToLongBits(AbstractC5773c0.m24727v(obj, jM24511J)) == Double.doubleToLongBits(AbstractC5773c0.m24727v(obj2, jM24511J));
            case 1:
                return m24531h(obj, obj2, i10) && Float.floatToIntBits(AbstractC5773c0.m24728w(obj, jM24511J)) == Float.floatToIntBits(AbstractC5773c0.m24728w(obj2, jM24511J));
            case 2:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24730y(obj, jM24511J) == AbstractC5773c0.m24730y(obj2, jM24511J);
            case 3:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24730y(obj, jM24511J) == AbstractC5773c0.m24730y(obj2, jM24511J);
            case 4:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24729x(obj, jM24511J) == AbstractC5773c0.m24729x(obj2, jM24511J);
            case 5:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24730y(obj, jM24511J) == AbstractC5773c0.m24730y(obj2, jM24511J);
            case 6:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24729x(obj, jM24511J) == AbstractC5773c0.m24729x(obj2, jM24511J);
            case 7:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24721p(obj, jM24511J) == AbstractC5773c0.m24721p(obj2, jM24511J);
            case 8:
                return m24531h(obj, obj2, i10) && AbstractC5762U.m24625i(AbstractC5773c0.m24689A(obj, jM24511J), AbstractC5773c0.m24689A(obj2, jM24511J));
            case 9:
                return m24531h(obj, obj2, i10) && AbstractC5762U.m24625i(AbstractC5773c0.m24689A(obj, jM24511J), AbstractC5773c0.m24689A(obj2, jM24511J));
            case 10:
                return m24531h(obj, obj2, i10) && AbstractC5762U.m24625i(AbstractC5773c0.m24689A(obj, jM24511J), AbstractC5773c0.m24689A(obj2, jM24511J));
            case 11:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24729x(obj, jM24511J) == AbstractC5773c0.m24729x(obj2, jM24511J);
            case 12:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24729x(obj, jM24511J) == AbstractC5773c0.m24729x(obj2, jM24511J);
            case 13:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24729x(obj, jM24511J) == AbstractC5773c0.m24729x(obj2, jM24511J);
            case 14:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24730y(obj, jM24511J) == AbstractC5773c0.m24730y(obj2, jM24511J);
            case 15:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24729x(obj, jM24511J) == AbstractC5773c0.m24729x(obj2, jM24511J);
            case 16:
                return m24531h(obj, obj2, i10) && AbstractC5773c0.m24730y(obj, jM24511J) == AbstractC5773c0.m24730y(obj2, jM24511J);
            case 17:
                return m24531h(obj, obj2, i10) && AbstractC5762U.m24625i(AbstractC5773c0.m24689A(obj, jM24511J), AbstractC5773c0.m24689A(obj2, jM24511J));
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
            case 47:
            case 48:
            case 49:
                return AbstractC5762U.m24625i(AbstractC5773c0.m24689A(obj, jM24511J), AbstractC5773c0.m24689A(obj2, jM24511J));
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                return AbstractC5762U.m24625i(AbstractC5773c0.m24689A(obj, jM24511J), AbstractC5773c0.m24689A(obj2, jM24511J));
            case 51:
            case 52:
            case 53:
            case 54:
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
            case 68:
                return m24545v(obj, obj2, i10) && AbstractC5762U.m24625i(AbstractC5773c0.m24689A(obj, jM24511J), AbstractC5773c0.m24689A(obj2, jM24511J));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: k */
    private Object m24534k(Object obj, int i10, Object obj2, AbstractC5766Y abstractC5766Y, Object obj3) {
        m24510I(i10);
        if (AbstractC5773c0.m24689A(obj, m24511J(m24530c0(i10))) == null) {
            return obj2;
        }
        m24535l(i10);
        return obj2;
    }

    /* JADX INFO: renamed from: l */
    private AbstractC5789q.a m24535l(int i10) {
        AbstractC3267b.m12643a(this.f22205b[((i10 / 3) * 2) + 1]);
        return null;
    }

    /* JADX INFO: renamed from: m */
    private Object m24536m(int i10) {
        return this.f22205b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: n */
    private InterfaceC5760S m24537n(int i10) {
        int i11 = (i10 / 3) * 2;
        InterfaceC5760S interfaceC5760S = (InterfaceC5760S) this.f22205b[i11];
        if (interfaceC5760S != null) {
            return interfaceC5760S;
        }
        InterfaceC5760S interfaceC5760SM24566c = C5756N.m24564a().m24566c((Class) this.f22205b[i11 + 1]);
        this.f22205b[i11] = interfaceC5760SM24566c;
        return interfaceC5760SM24566c;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m24538o(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX INFO: renamed from: p */
    private boolean m24539p(Object obj, int i10) {
        boolean zEquals;
        int iM24518Q = m24518Q(i10);
        long j10 = 1048575 & iM24518Q;
        if (j10 != 1048575) {
            return ((1 << (iM24518Q >>> 20)) & AbstractC5773c0.m24729x(obj, j10)) != 0;
        }
        int iM24530c0 = m24530c0(i10);
        long jM24511J = m24511J(iM24530c0);
        switch (m24529b0(iM24530c0)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC5773c0.m24727v(obj, jM24511J)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC5773c0.m24728w(obj, jM24511J)) != 0;
            case 2:
                return AbstractC5773c0.m24730y(obj, jM24511J) != 0;
            case 3:
                return AbstractC5773c0.m24730y(obj, jM24511J) != 0;
            case 4:
                return AbstractC5773c0.m24729x(obj, jM24511J) != 0;
            case 5:
                return AbstractC5773c0.m24730y(obj, jM24511J) != 0;
            case 6:
                return AbstractC5773c0.m24729x(obj, jM24511J) != 0;
            case 7:
                return AbstractC5773c0.m24721p(obj, jM24511J);
            case 8:
                Object objM24689A = AbstractC5773c0.m24689A(obj, jM24511J);
                if (objM24689A instanceof String) {
                    zEquals = ((String) objM24689A).isEmpty();
                } else {
                    if (!(objM24689A instanceof AbstractC5776e)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC5776e.f22290b.equals(objM24689A);
                }
                break;
            case 9:
                return AbstractC5773c0.m24689A(obj, jM24511J) != null;
            case 10:
                zEquals = AbstractC5776e.f22290b.equals(AbstractC5773c0.m24689A(obj, jM24511J));
                break;
            case 11:
                return AbstractC5773c0.m24729x(obj, jM24511J) != 0;
            case 12:
                return AbstractC5773c0.m24729x(obj, jM24511J) != 0;
            case 13:
                return AbstractC5773c0.m24729x(obj, jM24511J) != 0;
            case 14:
                return AbstractC5773c0.m24730y(obj, jM24511J) != 0;
            case 15:
                return AbstractC5773c0.m24729x(obj, jM24511J) != 0;
            case 16:
                return AbstractC5773c0.m24730y(obj, jM24511J) != 0;
            case 17:
                return AbstractC5773c0.m24689A(obj, jM24511J) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* JADX INFO: renamed from: q */
    private boolean m24540q(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m24539p(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: r */
    private static boolean m24541r(Object obj, int i10, InterfaceC5760S interfaceC5760S) {
        return interfaceC5760S.mo24553d(AbstractC5773c0.m24689A(obj, m24511J(i10)));
    }

    /* JADX INFO: renamed from: s */
    private boolean m24542s(Object obj, int i10, int i11) {
        List list = (List) AbstractC5773c0.m24689A(obj, m24511J(i10));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC5760S interfaceC5760SM24537n = m24537n(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!interfaceC5760SM24537n.mo24553d(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private boolean m24543t(Object obj, int i10, int i11) {
        Map mapMo25014g = this.f22220q.mo25014g(AbstractC5773c0.m24689A(obj, m24511J(i10)));
        if (mapMo25014g.isEmpty()) {
            return true;
        }
        if (this.f22220q.mo25010c(m24536m(i11)).f22411c.m24823a() != AbstractC5777e0.c.MESSAGE) {
            return true;
        }
        InterfaceC5760S interfaceC5760SM24566c = null;
        for (Object obj2 : mapMo25014g.values()) {
            if (interfaceC5760SM24566c == null) {
                interfaceC5760SM24566c = C5756N.m24564a().m24566c(obj2.getClass());
            }
            if (!interfaceC5760SM24566c.mo24553d(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    private static boolean m24544u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC5788p) {
            return ((AbstractC5788p) obj).m24945u();
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    private boolean m24545v(Object obj, Object obj2, int i10) {
        long jM24518Q = m24518Q(i10) & 1048575;
        return AbstractC5773c0.m24729x(obj, jM24518Q) == AbstractC5773c0.m24729x(obj2, jM24518Q);
    }

    /* JADX INFO: renamed from: w */
    private boolean m24546w(Object obj, int i10, int i11) {
        return AbstractC5773c0.m24729x(obj, (long) (m24518Q(i11) & 1048575)) == i10;
    }

    /* JADX INFO: renamed from: x */
    private static boolean m24547x(int i10) {
        return (i10 & 268435456) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:244:0x0700 A[Catch: all -> 0x0724, TRY_LEAVE, TryCatch #1 {all -> 0x0724, blocks: (B:242:0x06fa, B:244:0x0700), top: B:283:0x06fa }] */
    /* JADX WARN: Code duplicated, block: B:249:0x070d A[LOOP:2: B:247:0x0709->B:249:0x070d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x0727  */
    /* JADX WARN: Code duplicated, block: B:265:0x073f A[LOOP:3: B:263:0x073b->B:265:0x073f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:275:0x0764 A[LOOP:4: B:273:0x0760->B:275:0x0764, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:277:0x0778  */
    /* JADX WARN: Code duplicated, block: B:293:0x072a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0738 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    private void m24548y(AbstractC5766Y abstractC5766Y, AbstractC5783k abstractC5783k, Object obj, InterfaceC5759Q interfaceC5759Q, C5782j c5782j) throws Throwable {
        AbstractC5766Y abstractC5766Y2;
        Object obj2;
        int i10;
        Object objM24534k;
        C5749G c5749g;
        AbstractC5783k abstractC5783k2;
        Object objMo24907a;
        Object obj3;
        C5782j c5782j2;
        int i11;
        Object objM24534k2;
        int i12;
        C5749G c5749g2;
        InterfaceC5759Q interfaceC5759Q2;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        C5749G c5749g3 = this;
        C5782j c5782j3 = c5782j;
        Object objMo24912f = null;
        while (true) {
            try {
                int iMo24612w = interfaceC5759Q.mo24612w();
                int iM24517P = c5749g3.m24517P(iMo24612w);
                if (iM24517P >= 0) {
                    abstractC5766Y2 = abstractC5766Y;
                    Object obj8 = obj;
                    C5782j c5782j4 = c5782j3;
                    obj3 = objMo24912f;
                    InterfaceC5759Q interfaceC5759Q3 = interfaceC5759Q;
                    try {
                        int iM24530c0 = c5749g3.m24530c0(iM24517P);
                        try {
                            switch (m24529b0(iM24530c0)) {
                                case 0:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24699K(obj8, m24511J(iM24530c0), interfaceC5759Q3.readDouble());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 1:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24700L(obj8, m24511J(iM24530c0), interfaceC5759Q3.readFloat());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 2:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24702N(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24582G());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 3:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24702N(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24591b());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 4:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24701M(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24577B());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 5:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24702N(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24592c());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 6:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24701M(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24596g());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 7:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24694F(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24597h());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 8:
                                    abstractC5766Y = abstractC5766Y2;
                                    c5749g3.m24521T(obj8, iM24530c0, interfaceC5759Q3);
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 9:
                                    abstractC5766Y = abstractC5766Y2;
                                    InterfaceC5746D interfaceC5746D = (InterfaceC5746D) c5749g3.m24505D(obj8, iM24517P);
                                    interfaceC5759Q3.mo24588M(interfaceC5746D, c5749g3.m24537n(iM24517P), c5782j4);
                                    c5749g3.m24527Z(obj8, iM24517P, interfaceC5746D);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 10:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24703O(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24615z());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 11:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24701M(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24600k());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 12:
                                    abstractC5766Y = abstractC5766Y2;
                                    int iMo24605p = interfaceC5759Q3.mo24605p();
                                    c5749g3.m24535l(iM24517P);
                                    AbstractC5773c0.m24701M(obj8, m24511J(iM24530c0), iMo24605p);
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 13:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24701M(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24579D());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 14:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24702N(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24598i());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 15:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24701M(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24608s());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 16:
                                    abstractC5766Y = abstractC5766Y2;
                                    AbstractC5773c0.m24702N(obj8, m24511J(iM24530c0), interfaceC5759Q3.mo24609t());
                                    c5749g3.m24524W(obj8, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 17:
                                    abstractC5766Y = abstractC5766Y2;
                                    InterfaceC5746D interfaceC5746D2 = (InterfaceC5746D) c5749g3.m24505D(obj8, iM24517P);
                                    interfaceC5759Q3.mo24586K(interfaceC5746D2, c5749g3.m24537n(iM24517P), c5782j4);
                                    c5749g3.m24527Z(obj8, iM24517P, interfaceC5746D2);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24581F(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 19:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24576A(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 20:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24601l(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24599j(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 22:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24603n(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case ConnectionResult.API_DISABLED /* 23 */:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24584I(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24607r(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 25:
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q3.mo24610u(c5749g3.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 26:
                                    obj2 = obj8;
                                    abstractC5766Y = abstractC5766Y2;
                                    try {
                                        c5749g3.m24522U(obj2, iM24530c0, interfaceC5759Q3);
                                        objMo24912f = obj3;
                                    } catch (C5790r.a unused) {
                                        objMo24912f = obj3;
                                        try {
                                            if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objMo24912f == null) {
                                                    try {
                                                        objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                    }
                                                }
                                                if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                    objM24534k2 = objMo24912f;
                                                    for (i11 = c5749g3.f22214k; i11 < c5749g3.f22215l; i11++) {
                                                        objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                        abstractC5766Y2 = abstractC5766Y;
                                                    }
                                                    if (objM24534k2 == null) {
                                                        return;
                                                    }
                                                }
                                                c5782j3 = c5782j4;
                                                break;
                                            } else if (!interfaceC5759Q3.mo24578C()) {
                                                i12 = c5749g3.f22214k;
                                                objM24534k2 = objMo24912f;
                                                while (i12 < c5749g3.f22215l) {
                                                    AbstractC5766Y abstractC5766Y3 = abstractC5766Y;
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y3, obj);
                                                    i12++;
                                                    abstractC5766Y = abstractC5766Y3;
                                                }
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            abstractC5766Y2 = abstractC5766Y;
                                        }
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 27:
                                    C5749G c5749g4 = c5749g3;
                                    obj2 = obj8;
                                    abstractC5766Y = abstractC5766Y2;
                                    try {
                                        c5749g3 = c5749g4;
                                        try {
                                            try {
                                                c5749g3.m24520S(obj2, iM24530c0, interfaceC5759Q3, c5749g4.m24537n(iM24517P), c5782j);
                                                c5782j4 = c5782j;
                                                objMo24912f = obj3;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                abstractC5766Y2 = abstractC5766Y;
                                                objMo24912f = obj3;
                                                i10 = c5749g3.f22214k;
                                                objM24534k = objMo24912f;
                                                while (i10 < c5749g3.f22215l) {
                                                    objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                    i10++;
                                                    c5749g3 = this;
                                                }
                                                if (objM24534k != null) {
                                                    abstractC5766Y2.mo24646m(obj2, objM24534k);
                                                }
                                                throw th;
                                            }
                                        } catch (C5790r.a unused2) {
                                            c5782j4 = c5782j;
                                            objMo24912f = obj3;
                                            if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objMo24912f == null) {
                                                    objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                                }
                                                if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                    objM24534k2 = objMo24912f;
                                                    while (i11 < c5749g3.f22215l) {
                                                        objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                        abstractC5766Y2 = abstractC5766Y;
                                                    }
                                                    if (objM24534k2 == null) {
                                                        return;
                                                    }
                                                }
                                                c5782j3 = c5782j4;
                                                break;
                                            } else if (!interfaceC5759Q3.mo24578C()) {
                                                i12 = c5749g3.f22214k;
                                                objM24534k2 = objMo24912f;
                                                while (i12 < c5749g3.f22215l) {
                                                    AbstractC5766Y abstractC5766Y4 = abstractC5766Y;
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y4, obj);
                                                    i12++;
                                                    abstractC5766Y = abstractC5766Y4;
                                                }
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                            return;
                                        }
                                    } catch (C5790r.a unused3) {
                                        c5749g3 = c5749g4;
                                        interfaceC5759Q3 = interfaceC5759Q3;
                                        c5782j4 = c5782j;
                                        objMo24912f = obj3;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else {
                                            if (!interfaceC5759Q3.mo24578C()) {
                                                i12 = c5749g3.f22214k;
                                                objM24534k2 = objMo24912f;
                                                while (i12 < c5749g3.f22215l) {
                                                    AbstractC5766Y abstractC5766Y5 = abstractC5766Y;
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y5, obj);
                                                    i12++;
                                                    abstractC5766Y = abstractC5766Y5;
                                                }
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 28:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q2.mo24580E(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 29:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj2 = obj8;
                                    abstractC5766Y = abstractC5766Y2;
                                    try {
                                        try {
                                            interfaceC5759Q2.mo24595f(c5749g2.f22217n.mo24987e(obj2, m24511J(iM24530c0)));
                                            c5749g3 = c5749g2;
                                            c5782j4 = c5782j;
                                            objMo24912f = obj3;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            c5749g3 = c5749g2;
                                            abstractC5766Y2 = abstractC5766Y;
                                            objMo24912f = obj3;
                                            i10 = c5749g3.f22214k;
                                            objM24534k = objMo24912f;
                                            while (i10 < c5749g3.f22215l) {
                                                objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                                abstractC5766Y2 = abstractC5766Y;
                                                i10++;
                                                c5749g3 = this;
                                            }
                                            if (objM24534k != null) {
                                                abstractC5766Y2.mo24646m(obj2, objM24534k);
                                            }
                                            throw th;
                                        }
                                    } catch (C5790r.a unused4) {
                                        c5749g3 = c5749g2;
                                        objMo24912f = obj3;
                                        interfaceC5759Q3 = interfaceC5759Q2;
                                        c5782j4 = c5782j;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y6 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y6, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y6;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 30:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj2 = obj8;
                                    try {
                                        List listMo24987e = c5749g2.f22217n.mo24987e(obj2, m24511J(iM24530c0));
                                        interfaceC5759Q2.mo24604o(listMo24987e);
                                        c5749g2.m24535l(iM24517P);
                                        obj4 = obj2;
                                        objMo24912f = obj3;
                                        abstractC5766Y2 = abstractC5766Y;
                                        try {
                                            objMo24912f = AbstractC5762U.m24617a(obj4, iMo24612w, listMo24987e, null, objMo24912f, abstractC5766Y2);
                                            abstractC5766Y = abstractC5766Y2;
                                            c5749g3 = c5749g2;
                                            c5782j4 = c5782j;
                                        } catch (C5790r.a unused5) {
                                            abstractC5766Y = abstractC5766Y2;
                                            obj2 = obj4;
                                            c5749g3 = c5749g2;
                                            interfaceC5759Q3 = interfaceC5759Q2;
                                            c5782j4 = c5782j;
                                            if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objMo24912f == null) {
                                                    objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                                }
                                                if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                    objM24534k2 = objMo24912f;
                                                    while (i11 < c5749g3.f22215l) {
                                                        objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                        abstractC5766Y2 = abstractC5766Y;
                                                    }
                                                    if (objM24534k2 == null) {
                                                        return;
                                                    }
                                                }
                                                c5782j3 = c5782j4;
                                                break;
                                            } else if (!interfaceC5759Q3.mo24578C()) {
                                                i12 = c5749g3.f22214k;
                                                objM24534k2 = objMo24912f;
                                                while (i12 < c5749g3.f22215l) {
                                                    AbstractC5766Y abstractC5766Y7 = abstractC5766Y;
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y7, obj);
                                                    i12++;
                                                    abstractC5766Y = abstractC5766Y7;
                                                }
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                            return;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            obj2 = obj4;
                                            c5749g3 = c5749g2;
                                        }
                                    } catch (C5790r.a unused6) {
                                        abstractC5766Y = abstractC5766Y;
                                        obj3 = obj3;
                                        c5749g3 = c5749g2;
                                        objMo24912f = obj3;
                                        interfaceC5759Q3 = interfaceC5759Q2;
                                        c5782j4 = c5782j;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y8 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y8, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y8;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        abstractC5766Y = abstractC5766Y;
                                        obj3 = obj3;
                                        c5749g3 = c5749g2;
                                        abstractC5766Y2 = abstractC5766Y;
                                        objMo24912f = obj3;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 31:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24593d(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 32:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24602m(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 33:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24590a(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 34:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24594e(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 35:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24581F(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 36:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24576A(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 37:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24601l(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 38:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24599j(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 39:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24603n(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case RequestError.NETWORK_FAILURE /* 40 */:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24584I(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case RequestError.NO_DEV_KEY /* 41 */:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24607r(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 42:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj5 = obj3;
                                    interfaceC5759Q2.mo24610u(c5749g2.f22217n.mo24987e(obj8, m24511J(iM24530c0)));
                                    abstractC5766Y = abstractC5766Y;
                                    obj3 = obj5;
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 43:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj2 = obj8;
                                    obj5 = obj3;
                                    try {
                                        interfaceC5759Q2.mo24595f(c5749g2.f22217n.mo24987e(obj2, m24511J(iM24530c0)));
                                        abstractC5766Y = abstractC5766Y;
                                        obj3 = obj5;
                                        c5749g3 = c5749g2;
                                        c5782j4 = c5782j;
                                        objMo24912f = obj3;
                                    } catch (C5790r.a unused7) {
                                        objMo24912f = obj5;
                                        c5749g3 = c5749g2;
                                        interfaceC5759Q3 = interfaceC5759Q2;
                                        c5782j4 = c5782j;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y9 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y9, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y9;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        objMo24912f = obj5;
                                        c5749g3 = c5749g2;
                                        abstractC5766Y2 = abstractC5766Y;
                                        i10 = c5749g3.f22214k;
                                        objM24534k = objMo24912f;
                                        while (i10 < c5749g3.f22215l) {
                                            objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10++;
                                            c5749g3 = this;
                                        }
                                        if (objM24534k != null) {
                                            abstractC5766Y2.mo24646m(obj2, objM24534k);
                                        }
                                        throw th;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 44:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj4 = obj8;
                                    try {
                                        List listMo24987e2 = c5749g2.f22217n.mo24987e(obj4, m24511J(iM24530c0));
                                        interfaceC5759Q2.mo24604o(listMo24987e2);
                                        c5749g2.m24535l(iM24517P);
                                        objMo24912f = obj3;
                                        try {
                                            objMo24912f = AbstractC5762U.m24617a(obj4, iMo24612w, listMo24987e2, null, objMo24912f, abstractC5766Y2);
                                            abstractC5766Y = abstractC5766Y;
                                            c5749g3 = c5749g2;
                                            c5782j4 = c5782j;
                                        } catch (C5790r.a unused8) {
                                            abstractC5766Y = abstractC5766Y;
                                            obj2 = obj4;
                                            c5749g3 = c5749g2;
                                            interfaceC5759Q3 = interfaceC5759Q2;
                                            c5782j4 = c5782j;
                                            if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objMo24912f == null) {
                                                    objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                                }
                                                if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                    objM24534k2 = objMo24912f;
                                                    while (i11 < c5749g3.f22215l) {
                                                        objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                        abstractC5766Y2 = abstractC5766Y;
                                                    }
                                                    if (objM24534k2 == null) {
                                                        return;
                                                    }
                                                }
                                                c5782j3 = c5782j4;
                                                break;
                                            } else if (!interfaceC5759Q3.mo24578C()) {
                                                i12 = c5749g3.f22214k;
                                                objM24534k2 = objMo24912f;
                                                while (i12 < c5749g3.f22215l) {
                                                    AbstractC5766Y abstractC5766Y10 = abstractC5766Y;
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y10, obj);
                                                    i12++;
                                                    abstractC5766Y = abstractC5766Y10;
                                                }
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                            return;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj2 = obj4;
                                            c5749g3 = c5749g2;
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10 = c5749g3.f22214k;
                                            objM24534k = objMo24912f;
                                            while (i10 < c5749g3.f22215l) {
                                                objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                                abstractC5766Y2 = abstractC5766Y;
                                                i10++;
                                                c5749g3 = this;
                                            }
                                            if (objM24534k != null) {
                                                abstractC5766Y2.mo24646m(obj2, objM24534k);
                                            }
                                            throw th;
                                        }
                                    } catch (C5790r.a unused9) {
                                        obj5 = obj3;
                                        obj2 = obj4;
                                        objMo24912f = obj5;
                                        c5749g3 = c5749g2;
                                        interfaceC5759Q3 = interfaceC5759Q2;
                                        c5782j4 = c5782j;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y11 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y11, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y11;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj4;
                                        obj5 = obj3;
                                        objMo24912f = obj5;
                                        c5749g3 = c5749g2;
                                        abstractC5766Y2 = abstractC5766Y;
                                        i10 = c5749g3.f22214k;
                                        objM24534k = objMo24912f;
                                        while (i10 < c5749g3.f22215l) {
                                            objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10++;
                                            c5749g3 = this;
                                        }
                                        if (objM24534k != null) {
                                            abstractC5766Y2.mo24646m(obj2, objM24534k);
                                        }
                                        throw th;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 45:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj6 = obj8;
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q2.mo24593d(c5749g2.f22217n.mo24987e(obj6, m24511J(iM24530c0)));
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 46:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj6 = obj8;
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q2.mo24602m(c5749g2.f22217n.mo24987e(obj6, m24511J(iM24530c0)));
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 47:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj6 = obj8;
                                    abstractC5766Y = abstractC5766Y2;
                                    interfaceC5759Q2.mo24590a(c5749g2.f22217n.mo24987e(obj6, m24511J(iM24530c0)));
                                    c5749g3 = c5749g2;
                                    c5782j4 = c5782j;
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 48:
                                    c5749g2 = c5749g3;
                                    interfaceC5759Q2 = interfaceC5759Q3;
                                    obj6 = obj8;
                                    abstractC5766Y = abstractC5766Y2;
                                    try {
                                        interfaceC5759Q2.mo24594e(c5749g2.f22217n.mo24987e(obj6, m24511J(iM24530c0)));
                                        c5749g3 = c5749g2;
                                        c5782j4 = c5782j;
                                        objMo24912f = obj3;
                                    } catch (C5790r.a unused10) {
                                        obj2 = obj6;
                                        c5749g3 = c5749g2;
                                        objMo24912f = obj3;
                                        interfaceC5759Q3 = interfaceC5759Q2;
                                        c5782j4 = c5782j;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y12 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y12, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y12;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        obj2 = obj6;
                                        c5749g3 = c5749g2;
                                        abstractC5766Y2 = abstractC5766Y;
                                        objMo24912f = obj3;
                                        i10 = c5749g3.f22214k;
                                        objM24534k = objMo24912f;
                                        while (i10 < c5749g3.f22215l) {
                                            objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10++;
                                            c5749g3 = this;
                                        }
                                        if (objM24534k != null) {
                                            abstractC5766Y2.mo24646m(obj2, objM24534k);
                                        }
                                        throw th;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 49:
                                    abstractC5766Y = abstractC5766Y2;
                                    try {
                                        obj2 = obj;
                                        try {
                                            c5749g3.m24519R(obj2, m24511J(iM24530c0), interfaceC5759Q, c5749g3.m24537n(iM24517P), c5782j);
                                            c5749g2 = c5749g3;
                                            obj6 = obj2;
                                            interfaceC5759Q2 = interfaceC5759Q;
                                            c5749g3 = c5749g2;
                                            c5782j4 = c5782j;
                                            objMo24912f = obj3;
                                        } catch (C5790r.a unused11) {
                                            c5782j4 = c5782j;
                                            interfaceC5759Q3 = interfaceC5759Q;
                                            objMo24912f = obj3;
                                            if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objMo24912f == null) {
                                                    objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                                }
                                                if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                    objM24534k2 = objMo24912f;
                                                    while (i11 < c5749g3.f22215l) {
                                                        objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                        abstractC5766Y2 = abstractC5766Y;
                                                    }
                                                    if (objM24534k2 == null) {
                                                        return;
                                                    }
                                                }
                                                c5782j3 = c5782j4;
                                                break;
                                            } else if (!interfaceC5759Q3.mo24578C()) {
                                                i12 = c5749g3.f22214k;
                                                objM24534k2 = objMo24912f;
                                                while (i12 < c5749g3.f22215l) {
                                                    AbstractC5766Y abstractC5766Y13 = abstractC5766Y;
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y13, obj);
                                                    i12++;
                                                    abstractC5766Y = abstractC5766Y13;
                                                }
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                            return;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            c5749g2 = c5749g3;
                                            c5749g3 = c5749g2;
                                            abstractC5766Y2 = abstractC5766Y;
                                            objMo24912f = obj3;
                                            i10 = c5749g3.f22214k;
                                            objM24534k = objMo24912f;
                                            while (i10 < c5749g3.f22215l) {
                                                objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                                abstractC5766Y2 = abstractC5766Y;
                                                i10++;
                                                c5749g3 = this;
                                            }
                                            if (objM24534k != null) {
                                                abstractC5766Y2.mo24646m(obj2, objM24534k);
                                            }
                                            throw th;
                                        }
                                        c5782j3 = c5782j4;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        c5749g2 = c5749g3;
                                        obj6 = obj;
                                        obj2 = obj6;
                                        c5749g3 = c5749g2;
                                        abstractC5766Y2 = abstractC5766Y;
                                        objMo24912f = obj3;
                                        i10 = c5749g3.f22214k;
                                        objM24534k = objMo24912f;
                                        while (i10 < c5749g3.f22215l) {
                                            objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10++;
                                            c5749g3 = this;
                                        }
                                        if (objM24534k != null) {
                                            abstractC5766Y2.mo24646m(obj2, objM24534k);
                                        }
                                        throw th;
                                    }
                                    break;
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                    abstractC5766Y = abstractC5766Y2;
                                    try {
                                        try {
                                            c5749g3.m24549z(obj8, iM24517P, c5749g3.m24536m(iM24517P), c5782j4, interfaceC5759Q);
                                            c5782j4 = c5782j;
                                            objMo24912f = obj3;
                                        } catch (Throwable th13) {
                                            th = th13;
                                            obj2 = obj;
                                            abstractC5766Y2 = abstractC5766Y;
                                            objMo24912f = obj3;
                                            i10 = c5749g3.f22214k;
                                            objM24534k = objMo24912f;
                                            while (i10 < c5749g3.f22215l) {
                                                objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                                abstractC5766Y2 = abstractC5766Y;
                                                i10++;
                                                c5749g3 = this;
                                            }
                                            if (objM24534k != null) {
                                                abstractC5766Y2.mo24646m(obj2, objM24534k);
                                            }
                                            throw th;
                                        }
                                    } catch (C5790r.a unused12) {
                                        obj2 = obj;
                                        interfaceC5759Q3 = interfaceC5759Q;
                                        c5782j4 = c5782j;
                                        objMo24912f = obj3;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y14 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y14, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y14;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                case 51:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Double.valueOf(interfaceC5759Q3.readDouble()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 52:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Float.valueOf(interfaceC5759Q3.readFloat()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 53:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Long.valueOf(interfaceC5759Q3.mo24582G()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 54:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Long.valueOf(interfaceC5759Q3.mo24591b()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 55:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Integer.valueOf(interfaceC5759Q3.mo24577B()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 56:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Long.valueOf(interfaceC5759Q3.mo24592c()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 57:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Integer.valueOf(interfaceC5759Q3.mo24596g()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 58:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Boolean.valueOf(interfaceC5759Q3.mo24597h()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 59:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    c5749g3.m24521T(obj7, iM24530c0, interfaceC5759Q3);
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 60:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    InterfaceC5746D interfaceC5746D3 = (InterfaceC5746D) c5749g3.m24506E(obj7, iMo24612w, iM24517P);
                                    interfaceC5759Q3.mo24588M(interfaceC5746D3, c5749g3.m24537n(iM24517P), c5782j4);
                                    c5749g3.m24528a0(obj7, iMo24612w, iM24517P, interfaceC5746D3);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 61:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), interfaceC5759Q3.mo24615z());
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 62:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Integer.valueOf(interfaceC5759Q3.mo24600k()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 63:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    int iMo24605p2 = interfaceC5759Q3.mo24605p();
                                    c5749g3.m24535l(iM24517P);
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Integer.valueOf(iMo24605p2));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 64:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Integer.valueOf(interfaceC5759Q3.mo24579D()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Long.valueOf(interfaceC5759Q3.mo24598i()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 66:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Integer.valueOf(interfaceC5759Q3.mo24608s()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 67:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    AbstractC5773c0.m24703O(obj7, m24511J(iM24530c0), Long.valueOf(interfaceC5759Q3.mo24609t()));
                                    c5749g3.m24525X(obj7, iMo24612w, iM24517P);
                                    objMo24912f = obj3;
                                    c5782j3 = c5782j4;
                                    break;
                                case 68:
                                    abstractC5766Y = abstractC5766Y2;
                                    obj7 = obj8;
                                    try {
                                        InterfaceC5746D interfaceC5746D4 = (InterfaceC5746D) c5749g3.m24506E(obj7, iMo24612w, iM24517P);
                                        interfaceC5759Q3.mo24586K(interfaceC5746D4, c5749g3.m24537n(iM24517P), c5782j4);
                                        c5749g3.m24528a0(obj7, iMo24612w, iM24517P, interfaceC5746D4);
                                        objMo24912f = obj3;
                                    } catch (C5790r.a unused13) {
                                        obj2 = obj7;
                                        objMo24912f = obj3;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y15 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y15, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y15;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        obj2 = obj7;
                                        abstractC5766Y2 = abstractC5766Y;
                                        objMo24912f = obj3;
                                        i10 = c5749g3.f22214k;
                                        objM24534k = objMo24912f;
                                        while (i10 < c5749g3.f22215l) {
                                            objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10++;
                                            c5749g3 = this;
                                        }
                                        if (objM24534k != null) {
                                            abstractC5766Y2.mo24646m(obj2, objM24534k);
                                        }
                                        throw th;
                                    }
                                    c5782j3 = c5782j4;
                                    break;
                                default:
                                    if (obj3 == null) {
                                        try {
                                            objMo24912f = abstractC5766Y2.mo24640f(obj8);
                                        } catch (C5790r.a unused14) {
                                            obj2 = obj8;
                                            objMo24912f = obj3;
                                            abstractC5766Y = abstractC5766Y2;
                                            if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                                abstractC5766Y2 = abstractC5766Y;
                                                if (objMo24912f == null) {
                                                    objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                                }
                                                if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                    objM24534k2 = objMo24912f;
                                                    while (i11 < c5749g3.f22215l) {
                                                        objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                        abstractC5766Y2 = abstractC5766Y;
                                                    }
                                                    if (objM24534k2 == null) {
                                                        return;
                                                    }
                                                }
                                                c5782j3 = c5782j4;
                                                break;
                                            } else {
                                                if (!interfaceC5759Q3.mo24578C()) {
                                                    i12 = c5749g3.f22214k;
                                                    objM24534k2 = objMo24912f;
                                                    while (i12 < c5749g3.f22215l) {
                                                        AbstractC5766Y abstractC5766Y16 = abstractC5766Y;
                                                        objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y16, obj);
                                                        i12++;
                                                        abstractC5766Y = abstractC5766Y16;
                                                    }
                                                    abstractC5766Y2 = abstractC5766Y;
                                                    if (objM24534k2 == null) {
                                                        return;
                                                    }
                                                }
                                                c5782j3 = c5782j4;
                                                break;
                                            }
                                            abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                            return;
                                        }
                                    } else {
                                        objMo24912f = obj3;
                                    }
                                    try {
                                        if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                            int i13 = c5749g3.f22214k;
                                            Object objM24534k3 = objMo24912f;
                                            while (i13 < c5749g3.f22215l) {
                                                Object obj9 = obj8;
                                                objM24534k3 = c5749g3.m24534k(obj9, c5749g3.f22213j[i13], objM24534k3, abstractC5766Y, obj);
                                                i13++;
                                                obj8 = obj9;
                                                abstractC5766Y2 = abstractC5766Y;
                                            }
                                            Object obj10 = obj8;
                                            AbstractC5766Y abstractC5766Y17 = abstractC5766Y2;
                                            if (objM24534k3 != null) {
                                                abstractC5766Y17.mo24646m(obj10, objM24534k3);
                                                return;
                                            }
                                            return;
                                        }
                                        abstractC5766Y = abstractC5766Y2;
                                        c5782j3 = c5782j4;
                                    } catch (C5790r.a unused15) {
                                        abstractC5766Y = abstractC5766Y2;
                                        obj2 = obj8;
                                        if (!abstractC5766Y.mo24648o(interfaceC5759Q3)) {
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objMo24912f == null) {
                                                objMo24912f = abstractC5766Y2.mo24640f(obj2);
                                            }
                                            if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q3, 0)) {
                                                objM24534k2 = objMo24912f;
                                                while (i11 < c5749g3.f22215l) {
                                                    objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i11], objM24534k2, abstractC5766Y, obj);
                                                    abstractC5766Y2 = abstractC5766Y;
                                                }
                                                if (objM24534k2 == null) {
                                                    return;
                                                }
                                            }
                                            c5782j3 = c5782j4;
                                            break;
                                        } else if (!interfaceC5759Q3.mo24578C()) {
                                            i12 = c5749g3.f22214k;
                                            objM24534k2 = objMo24912f;
                                            while (i12 < c5749g3.f22215l) {
                                                AbstractC5766Y abstractC5766Y18 = abstractC5766Y;
                                                objM24534k2 = c5749g3.m24534k(obj2, c5749g3.f22213j[i12], objM24534k2, abstractC5766Y18, obj);
                                                i12++;
                                                abstractC5766Y = abstractC5766Y18;
                                            }
                                            abstractC5766Y2 = abstractC5766Y;
                                            if (objM24534k2 == null) {
                                                return;
                                            }
                                        }
                                        abstractC5766Y2.mo24646m(obj2, objM24534k2);
                                        return;
                                    } catch (Throwable th15) {
                                        th = th15;
                                        abstractC5766Y = abstractC5766Y2;
                                        obj2 = obj8;
                                        abstractC5766Y2 = abstractC5766Y;
                                        i10 = c5749g3.f22214k;
                                        objM24534k = objMo24912f;
                                        while (i10 < c5749g3.f22215l) {
                                            objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10++;
                                            c5749g3 = this;
                                        }
                                        if (objM24534k != null) {
                                            abstractC5766Y2.mo24646m(obj2, objM24534k);
                                        }
                                        throw th;
                                    }
                                    break;
                            }
                        } catch (C5790r.a unused16) {
                            obj2 = obj8;
                            abstractC5766Y = abstractC5766Y2;
                        } catch (Throwable th16) {
                            th = th16;
                            obj2 = obj8;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        obj2 = obj8;
                    }
                } else {
                    if (iMo24612w == Integer.MAX_VALUE) {
                        int i14 = c5749g3.f22214k;
                        Object objM24534k4 = objMo24912f;
                        while (i14 < c5749g3.f22215l) {
                            objM24534k4 = c5749g3.m24534k(obj, c5749g3.f22213j[i14], objM24534k4, abstractC5766Y, obj);
                            i14++;
                            c5749g3 = c5749g3;
                        }
                        if (objM24534k4 != null) {
                            abstractC5766Y.mo24646m(obj, objM24534k4);
                            return;
                        }
                        return;
                    }
                    abstractC5766Y2 = abstractC5766Y;
                    c5749g = c5749g3;
                    try {
                        if (c5749g.f22209f) {
                            abstractC5783k2 = abstractC5783k;
                            objMo24907a = abstractC5783k2.mo24907a(c5782j3, c5749g.f22208e, iMo24612w);
                        } else {
                            abstractC5783k2 = abstractC5783k;
                            objMo24907a = null;
                        }
                        if (objMo24907a != null) {
                            Object obj11 = objMo24912f;
                            try {
                                try {
                                    objMo24912f = abstractC5783k2.mo24912f(obj, interfaceC5759Q, objMo24907a, c5782j3, abstractC5783k.mo24909c(obj), obj11, abstractC5766Y);
                                    c5782j2 = c5782j3;
                                    c5782j3 = c5782j2;
                                    c5749g3 = c5749g;
                                } catch (Throwable th18) {
                                    th = th18;
                                    obj2 = obj;
                                    obj3 = obj11;
                                    abstractC5766Y2 = abstractC5766Y;
                                    c5749g3 = c5749g;
                                    objMo24912f = obj3;
                                    i10 = c5749g3.f22214k;
                                    objM24534k = objMo24912f;
                                    while (i10 < c5749g3.f22215l) {
                                        objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                        abstractC5766Y2 = abstractC5766Y;
                                        i10++;
                                        c5749g3 = this;
                                    }
                                    if (objM24534k != null) {
                                        abstractC5766Y2.mo24646m(obj2, objM24534k);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                obj2 = obj;
                                obj3 = obj11;
                                abstractC5766Y2 = abstractC5766Y;
                            }
                        } else {
                            obj2 = obj;
                            c5782j2 = c5782j3;
                            obj3 = objMo24912f;
                            try {
                                if (abstractC5766Y2.mo24648o(interfaceC5759Q)) {
                                    try {
                                        if (interfaceC5759Q.mo24578C()) {
                                            c5782j3 = c5782j2;
                                            c5749g3 = c5749g;
                                            objMo24912f = obj3;
                                        } else {
                                            objMo24912f = obj3;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        c5749g3 = c5749g;
                                        objMo24912f = obj3;
                                        i10 = c5749g3.f22214k;
                                        objM24534k = objMo24912f;
                                        while (i10 < c5749g3.f22215l) {
                                            objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                                            abstractC5766Y2 = abstractC5766Y;
                                            i10++;
                                            c5749g3 = this;
                                        }
                                        if (objM24534k != null) {
                                            abstractC5766Y2.mo24646m(obj2, objM24534k);
                                        }
                                        throw th;
                                    }
                                } else {
                                    objMo24912f = obj3 == null ? abstractC5766Y2.mo24640f(obj2) : obj3;
                                    try {
                                        if (!abstractC5766Y2.m24644k(objMo24912f, interfaceC5759Q, 0)) {
                                        }
                                        c5782j3 = c5782j2;
                                        c5749g3 = c5749g;
                                    } catch (Throwable th21) {
                                        th = th21;
                                        c5749g3 = c5749g;
                                    }
                                }
                            } catch (Throwable th22) {
                                th = th22;
                                c5749g3 = c5749g;
                                objMo24912f = obj3;
                            }
                        }
                    } catch (Throwable th23) {
                        th = th23;
                        c5749g3 = c5749g;
                        obj2 = obj;
                    }
                }
            } catch (Throwable th24) {
                th = th24;
                abstractC5766Y2 = abstractC5766Y;
                obj2 = obj;
            }
            i10 = c5749g3.f22214k;
            objM24534k = objMo24912f;
            while (i10 < c5749g3.f22215l) {
                objM24534k = c5749g3.m24534k(obj2, c5749g3.f22213j[i10], objM24534k, abstractC5766Y, obj);
                abstractC5766Y2 = abstractC5766Y;
                i10++;
                c5749g3 = this;
            }
            if (objM24534k != null) {
                abstractC5766Y2.mo24646m(obj2, objM24534k);
            }
            throw th;
        }
        int i15 = c5749g.f22214k;
        Object objM24534k5 = objMo24912f;
        while (i15 < c5749g.f22215l) {
            C5749G c5749g5 = c5749g;
            objM24534k5 = c5749g5.m24534k(obj2, c5749g.f22213j[i15], objM24534k5, abstractC5766Y, obj);
            abstractC5766Y2 = abstractC5766Y;
            i15++;
            c5749g = c5749g5;
        }
        if (objM24534k5 != null) {
            abstractC5766Y2.mo24646m(obj2, objM24534k5);
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m24549z(Object obj, int i10, Object obj2, C5782j c5782j, InterfaceC5759Q interfaceC5759Q) {
        long jM24511J = m24511J(m24530c0(i10));
        Object objM24689A = AbstractC5773c0.m24689A(obj, jM24511J);
        if (objM24689A == null) {
            objM24689A = this.f22220q.mo25012e(obj2);
            AbstractC5773c0.m24703O(obj, jM24511J, objM24689A);
        } else if (this.f22220q.mo25013f(objM24689A)) {
            Object objMo25012e = this.f22220q.mo25012e(obj2);
            this.f22220q.mo25008a(objMo25012e, objM24689A);
            AbstractC5773c0.m24703O(obj, jM24511J, objMo25012e);
            objM24689A = objMo25012e;
        }
        interfaceC5759Q.mo24589N(this.f22220q.mo25011d(objM24689A), this.f22220q.mo25010c(obj2), c5782j);
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: a */
    public void mo24550a(Object obj, Object obj2) {
        m24532i(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f22204a.length; i10 += 3) {
            m24504C(obj, obj2, i10);
        }
        AbstractC5762U.m24623g(this.f22218o, obj, obj2);
        if (this.f22209f) {
            AbstractC5762U.m24621e(this.f22219p, obj, obj2);
        }
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: b */
    public Object mo24551b() {
        return this.f22216m.mo24560a(this.f22208e);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: c */
    public void mo24552c(Object obj) {
        if (m24544u(obj)) {
            if (obj instanceof AbstractC5788p) {
                AbstractC5788p abstractC5788p = (AbstractC5788p) obj;
                abstractC5788p.m24936h();
                abstractC5788p.m24935f();
                abstractC5788p.m24947w();
            }
            int length = this.f22204a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM24530c0 = m24530c0(i10);
                long jM24511J = m24511J(iM24530c0);
                int iM24529b0 = m24529b0(iM24530c0);
                if (iM24529b0 != 9) {
                    if (iM24529b0 != 60 && iM24529b0 != 68) {
                        switch (iM24529b0) {
                            case 17:
                                if (m24539p(obj, i10)) {
                                    m24537n(i10).mo24552c(f22203s.getObject(obj, jM24511J));
                                }
                                break;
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
                            case 47:
                            case 48:
                            case 49:
                                this.f22217n.mo24985c(obj, jM24511J);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f22203s;
                                Object object = unsafe.getObject(obj, jM24511J);
                                if (object != null) {
                                    unsafe.putObject(obj, jM24511J, this.f22220q.mo25009b(object));
                                }
                                break;
                        }
                    } else if (m24546w(obj, m24510I(i10), i10)) {
                        m24537n(i10).mo24552c(f22203s.getObject(obj, jM24511J));
                    }
                } else if (m24539p(obj, i10)) {
                    m24537n(i10).mo24552c(f22203s.getObject(obj, jM24511J));
                }
            }
            this.f22218o.mo24642h(obj);
            if (this.f22209f) {
                this.f22219p.mo24911e(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: d */
    public final boolean mo24553d(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f22214k) {
            int i15 = this.f22213j[i13];
            int iM24510I = this.m24510I(i15);
            int iM24530c0 = this.m24530c0(i15);
            int i16 = this.f22204a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f22203s.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            C5749G c5749g = this;
            Object obj2 = obj;
            if (m24547x(iM24530c0) && !c5749g.m24540q(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iM24529b0 = m24529b0(iM24530c0);
            if (iM24529b0 == 9 || iM24529b0 == 17) {
                if (c5749g.m24540q(obj2, i15, i10, i11, i18) && !m24541r(obj2, iM24530c0, c5749g.m24537n(i15))) {
                    return false;
                }
            } else if (iM24529b0 == 27) {
                if (!c5749g.m24542s(obj2, iM24530c0, i15)) {
                    return false;
                }
            } else if (iM24529b0 == 60 || iM24529b0 == 68) {
                if (c5749g.m24546w(obj2, iM24510I, i15) && !m24541r(obj2, iM24530c0, c5749g.m24537n(i15))) {
                    return false;
                }
            } else if (iM24529b0 != 49) {
                if (iM24529b0 == 50 && !c5749g.m24543t(obj2, iM24530c0, i15)) {
                    return false;
                }
            } else if (!c5749g.m24542s(obj2, iM24530c0, i15)) {
                return false;
            }
            i13++;
            this = c5749g;
            obj = obj2;
            i12 = i10;
            i14 = i11;
        }
        C5749G c5749g2 = this;
        return !c5749g2.f22209f || c5749g2.f22219p.mo24908b(obj).m24919b();
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: e */
    public boolean mo24554e(Object obj, Object obj2) {
        int length = this.f22204a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!m24533j(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f22218o.mo24641g(obj).equals(this.f22218o.mo24641g(obj2))) {
            return false;
        }
        if (this.f22209f) {
            return this.f22219p.mo24908b(obj).equals(this.f22219p.mo24908b(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: f */
    public int mo24555f(Object obj) {
        int i10;
        int iM24959f;
        int length = this.f22204a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iM24530c0 = m24530c0(i12);
            int iM24510I = m24510I(i12);
            long jM24511J = m24511J(iM24530c0);
            int iHashCode = 37;
            switch (m24529b0(iM24530c0)) {
                case 0:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5789q.m24959f(Double.doubleToLongBits(AbstractC5773c0.m24727v(obj, jM24511J)));
                    i11 = i10 + iM24959f;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iM24959f = Float.floatToIntBits(AbstractC5773c0.m24728w(obj, jM24511J));
                    i11 = i10 + iM24959f;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5789q.m24959f(AbstractC5773c0.m24730y(obj, jM24511J));
                    i11 = i10 + iM24959f;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5789q.m24959f(AbstractC5773c0.m24730y(obj, jM24511J));
                    i11 = i10 + iM24959f;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24729x(obj, jM24511J);
                    i11 = i10 + iM24959f;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5789q.m24959f(AbstractC5773c0.m24730y(obj, jM24511J));
                    i11 = i10 + iM24959f;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24729x(obj, jM24511J);
                    i11 = i10 + iM24959f;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5789q.m24956c(AbstractC5773c0.m24721p(obj, jM24511J));
                    i11 = i10 + iM24959f;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iM24959f = ((String) AbstractC5773c0.m24689A(obj, jM24511J)).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case 9:
                    Object objM24689A = AbstractC5773c0.m24689A(obj, jM24511J);
                    if (objM24689A != null) {
                        iHashCode = objM24689A.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24689A(obj, jM24511J).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24729x(obj, jM24511J);
                    i11 = i10 + iM24959f;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24729x(obj, jM24511J);
                    i11 = i10 + iM24959f;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24729x(obj, jM24511J);
                    i11 = i10 + iM24959f;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5789q.m24959f(AbstractC5773c0.m24730y(obj, jM24511J));
                    i11 = i10 + iM24959f;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24729x(obj, jM24511J);
                    i11 = i10 + iM24959f;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5789q.m24959f(AbstractC5773c0.m24730y(obj, jM24511J));
                    i11 = i10 + iM24959f;
                    break;
                case 17:
                    Object objM24689A2 = AbstractC5773c0.m24689A(obj, jM24511J);
                    if (objM24689A2 != null) {
                        iHashCode = objM24689A2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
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
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24689A(obj, jM24511J).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i10 = i11 * 53;
                    iM24959f = AbstractC5773c0.m24689A(obj, jM24511J).hashCode();
                    i11 = i10 + iM24959f;
                    break;
                case 51:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5789q.m24959f(Double.doubleToLongBits(m24513L(obj, jM24511J)));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 52:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = Float.floatToIntBits(m24514M(obj, jM24511J));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 53:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5789q.m24959f(m24516O(obj, jM24511J));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 54:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5789q.m24959f(m24516O(obj, jM24511J));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 55:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m24515N(obj, jM24511J);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 56:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5789q.m24959f(m24516O(obj, jM24511J));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 57:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m24515N(obj, jM24511J);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 58:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5789q.m24956c(m24512K(obj, jM24511J));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 59:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = ((String) AbstractC5773c0.m24689A(obj, jM24511J)).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 60:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5773c0.m24689A(obj, jM24511J).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 61:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5773c0.m24689A(obj, jM24511J).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 62:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m24515N(obj, jM24511J);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 63:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m24515N(obj, jM24511J);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 64:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m24515N(obj, jM24511J);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5789q.m24959f(m24516O(obj, jM24511J));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 66:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = m24515N(obj, jM24511J);
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 67:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5789q.m24959f(m24516O(obj, jM24511J));
                        i11 = i10 + iM24959f;
                    }
                    break;
                case 68:
                    if (m24546w(obj, iM24510I, i12)) {
                        i10 = i11 * 53;
                        iM24959f = AbstractC5773c0.m24689A(obj, jM24511J).hashCode();
                        i11 = i10 + iM24959f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f22218o.mo24641g(obj).hashCode();
        return this.f22209f ? (iHashCode2 * 53) + this.f22219p.mo24908b(obj).hashCode() : iHashCode2;
    }

    @Override // com.google.protobuf.InterfaceC5760S
    /* JADX INFO: renamed from: g */
    public void mo24556g(Object obj, InterfaceC5759Q interfaceC5759Q, C5782j c5782j) throws Throwable {
        c5782j.getClass();
        m24532i(obj);
        m24548y(this.f22218o, this.f22219p, obj, interfaceC5759Q, c5782j);
    }
}
