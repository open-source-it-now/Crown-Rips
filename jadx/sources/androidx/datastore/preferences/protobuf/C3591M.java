package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3267b;
import com.appsflyer.attribution.RequestError;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3591M implements InterfaceC3602Y {

    /* JADX INFO: renamed from: r */
    private static final int[] f14091r = new int[0];

    /* JADX INFO: renamed from: s */
    private static final Unsafe f14092s = AbstractC3621i0.m15344A();

    /* JADX INFO: renamed from: a */
    private final int[] f14093a;

    /* JADX INFO: renamed from: b */
    private final Object[] f14094b;

    /* JADX INFO: renamed from: c */
    private final int f14095c;

    /* JADX INFO: renamed from: d */
    private final int f14096d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC3588J f14097e;

    /* JADX INFO: renamed from: f */
    private final boolean f14098f;

    /* JADX INFO: renamed from: g */
    private final boolean f14099g;

    /* JADX INFO: renamed from: h */
    private final EnumC3597T f14100h;

    /* JADX INFO: renamed from: i */
    private final boolean f14101i;

    /* JADX INFO: renamed from: j */
    private final int[] f14102j;

    /* JADX INFO: renamed from: k */
    private final int f14103k;

    /* JADX INFO: renamed from: l */
    private final int f14104l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC3593O f14105m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC3640y f14106n;

    /* JADX INFO: renamed from: o */
    private final AbstractC3615f0 f14107o;

    /* JADX INFO: renamed from: p */
    private final AbstractC3629n f14108p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC3583E f14109q;

    private C3591M(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC3588J interfaceC3588J, EnumC3597T enumC3597T, boolean z10, int[] iArr2, int i12, int i13, InterfaceC3593O interfaceC3593O, InterfaceC3640y interfaceC3640y, AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, InterfaceC3583E interfaceC3583E) {
        this.f14093a = iArr;
        this.f14094b = objArr;
        this.f14095c = i10;
        this.f14096d = i11;
        this.f14099g = interfaceC3588J instanceof AbstractC3635t;
        this.f14100h = enumC3597T;
        this.f14098f = abstractC3629n != null && abstractC3629n.mo15506e(interfaceC3588J);
        this.f14101i = z10;
        this.f14102j = iArr2;
        this.f14103k = i12;
        this.f14104l = i13;
        this.f14105m = interfaceC3593O;
        this.f14106n = interfaceC3640y;
        this.f14107o = abstractC3615f0;
        this.f14108p = abstractC3629n;
        this.f14097e = interfaceC3588J;
        this.f14109q = interfaceC3583E;
    }

    /* JADX INFO: renamed from: A */
    private boolean m14851A(Object obj, int i10, int i11) {
        Map mapMo14830g = this.f14109q.mo14830g(AbstractC3621i0.m15386z(obj, m14868R(i10)));
        if (mapMo14830g.isEmpty()) {
            return true;
        }
        if (this.f14109q.mo14826c(m14901r(i11)).f14084c.m15495a() != AbstractC3625k0.c.MESSAGE) {
            return true;
        }
        InterfaceC3602Y interfaceC3602YM14930c = null;
        for (Object obj2 : mapMo14830g.values()) {
            if (interfaceC3602YM14930c == null) {
                interfaceC3602YM14930c = C3598U.m14928a().m14930c(obj2.getClass());
            }
            if (!interfaceC3602YM14930c.mo14913d(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    private static boolean m14852B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC3635t) {
            return ((AbstractC3635t) obj).m15554C();
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    private boolean m14853C(Object obj, Object obj2, int i10) {
        long jM14875Y = m14875Y(i10) & 1048575;
        return AbstractC3621i0.m15383w(obj, jM14875Y) == AbstractC3621i0.m15383w(obj2, jM14875Y);
    }

    /* JADX INFO: renamed from: D */
    private boolean m14854D(Object obj, int i10, int i11) {
        return AbstractC3621i0.m15383w(obj, (long) (m14875Y(i11) & 1048575)) == i10;
    }

    /* JADX INFO: renamed from: E */
    private static boolean m14855E(int i10) {
        return (i10 & 268435456) != 0;
    }

    /* JADX INFO: renamed from: F */
    private static long m14856F(Object obj, long j10) {
        return AbstractC3621i0.m15384x(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:228:0x06cf A[Catch: all -> 0x06f0, TRY_LEAVE, TryCatch #8 {all -> 0x06f0, blocks: (B:226:0x06c9, B:228:0x06cf, B:239:0x06f4, B:240:0x06f9), top: B:269:0x06c9 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x06dc A[LOOP:2: B:231:0x06d8->B:233:0x06dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x06f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x06f4 A[Catch: all -> 0x06f0, TRY_ENTER, TryCatch #8 {all -> 0x06f0, blocks: (B:226:0x06c9, B:228:0x06cf, B:239:0x06f4, B:240:0x06f9), top: B:269:0x06c9 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0707 A[LOOP:3: B:243:0x0703->B:245:0x0707, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x072a A[LOOP:4: B:253:0x0726->B:255:0x072a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:258:0x073d  */
    /* JADX WARN: Code duplicated, block: B:315:0x06d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x0700 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: G */
    private void m14857G(AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, Object obj, InterfaceC3601X interfaceC3601X, C3628m c3628m) throws Throwable {
        Object obj2;
        int i10;
        Object objM14896o;
        AbstractC3615f0 abstractC3615f1;
        C3591M c3591m;
        Object obj3;
        Object objMo15112f;
        AbstractC3615f0 abstractC3615f2;
        AbstractC3629n abstractC3629n2;
        Object objMo15503b;
        AbstractC3615f0 abstractC3615f3;
        int i11;
        Object objM14896o2;
        int i12;
        InterfaceC3601X interfaceC3601X2;
        C3591M c3591m2;
        Object obj4;
        Object obj5;
        C3591M c3591m3 = this;
        C3628m c3628m2 = c3628m;
        C3632q c3632qMo15505d = null;
        Object objMo15508g = null;
        while (true) {
            try {
                int iMo14976w = interfaceC3601X.mo14976w();
                int iM14874X = c3591m3.m14874X(iMo14976w);
                if (iM14874X >= 0) {
                    obj3 = obj;
                    c3628m = c3628m2;
                    objMo15112f = objMo15508g;
                    abstractC3615f2 = abstractC3615f0;
                    InterfaceC3601X interfaceC3601X3 = interfaceC3601X;
                    try {
                        int iM14889k0 = c3591m3.m14889k0(iM14874X);
                        try {
                            switch (m14887j0(iM14889k0)) {
                                case 0:
                                    AbstractC3621i0.m15354K(obj3, m14868R(iM14889k0), interfaceC3601X3.readDouble());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 1:
                                    AbstractC3621i0.m15355L(obj3, m14868R(iM14889k0), interfaceC3601X3.readFloat());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 2:
                                    AbstractC3621i0.m15357N(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14946G());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 3:
                                    AbstractC3621i0.m15357N(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14955b());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 4:
                                    AbstractC3621i0.m15356M(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14941B());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 5:
                                    AbstractC3621i0.m15357N(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14956c());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 6:
                                    AbstractC3621i0.m15356M(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14960g());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 7:
                                    AbstractC3621i0.m15348E(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14961h());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 8:
                                    c3591m3.m14878b0(obj3, iM14889k0, interfaceC3601X3);
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 9:
                                    InterfaceC3588J interfaceC3588J = (InterfaceC3588J) c3591m3.m14862L(obj3, iM14874X);
                                    interfaceC3601X3.mo14949J(interfaceC3588J, c3591m3.m14902s(iM14874X), c3628m);
                                    c3591m3.m14884h0(obj3, iM14874X, interfaceC3588J);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 10:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14979z());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 11:
                                    AbstractC3621i0.m15356M(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14964k());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 12:
                                    int iMo14969p = interfaceC3601X3.mo14969p();
                                    c3591m3.m14900q(iM14874X);
                                    AbstractC3621i0.m15356M(obj3, m14868R(iM14889k0), iMo14969p);
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 13:
                                    AbstractC3621i0.m15356M(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14943D());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 14:
                                    AbstractC3621i0.m15357N(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14962i());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 15:
                                    AbstractC3621i0.m15356M(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14972s());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 16:
                                    AbstractC3621i0.m15357N(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14973t());
                                    c3591m3.m14881e0(obj3, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 17:
                                    InterfaceC3588J interfaceC3588J2 = (InterfaceC3588J) c3591m3.m14862L(obj3, iM14874X);
                                    interfaceC3601X3.mo14951L(interfaceC3588J2, c3591m3.m14902s(iM14874X), c3628m);
                                    c3591m3.m14884h0(obj3, iM14874X, interfaceC3588J2);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                                    interfaceC3601X3.mo14945F(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 19:
                                    interfaceC3601X3.mo14940A(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 20:
                                    interfaceC3601X3.mo14965l(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                                    interfaceC3601X3.mo14963j(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 22:
                                    interfaceC3601X3.mo14967n(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case ConnectionResult.API_DISABLED /* 23 */:
                                    interfaceC3601X3.mo14948I(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                    interfaceC3601X3.mo14971r(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 25:
                                    interfaceC3601X3.mo14974u(c3591m3.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 26:
                                    c3591m3.m14879c0(obj3, iM14889k0, interfaceC3601X3);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 27:
                                    abstractC3615f0 = abstractC3615f2;
                                    obj2 = obj3;
                                    C3591M c3591m4 = c3591m3;
                                    try {
                                        c3628m = c3628m;
                                        try {
                                            c3591m3.m14877a0(obj2, iM14889k0, interfaceC3601X3, c3591m4.m14902s(iM14874X), c3628m);
                                            objMo15508g = objMo15112f;
                                        } catch (C3637v.a unused) {
                                            objMo15508g = objMo15112f;
                                            try {
                                                if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                                    if (objMo15508g == null) {
                                                        objMo15508g = abstractC3615f0.mo15112f(obj2);
                                                    }
                                                    if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                        objM14896o2 = objMo15508g;
                                                        for (i11 = c3591m3.f14103k; i11 < c3591m3.f14104l; i11++) {
                                                            objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                        }
                                                        if (objM14896o2 == null) {
                                                            return;
                                                        }
                                                        abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                        return;
                                                    }
                                                } else if (!interfaceC3601X3.mo14942C()) {
                                                    objM14896o2 = objMo15508g;
                                                    for (i12 = c3591m3.f14103k; i12 < c3591m3.f14104l; i12++) {
                                                        objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                                    }
                                                    if (objM14896o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (C3637v.a unused2) {
                                        c3628m = c3628m;
                                        c3591m3 = c3591m4;
                                        interfaceC3601X3 = interfaceC3601X3;
                                    }
                                    c3628m2 = c3628m;
                                    break;
                                case 28:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14944E(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 29:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    abstractC3615f0 = abstractC3615f2;
                                    obj2 = obj3;
                                    c3591m2 = c3591m3;
                                    try {
                                        try {
                                            interfaceC3601X2.mo14959f(c3591m2.f14106n.mo15605c(obj2, m14868R(iM14889k0)));
                                            c3591m3 = c3591m2;
                                            objMo15508g = objMo15112f;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            c3591m3 = c3591m2;
                                            objMo15508g = objMo15112f;
                                            i10 = c3591m3.f14103k;
                                            objM14896o = objMo15508g;
                                            while (i10 < c3591m3.f14104l) {
                                                objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                                i10++;
                                                c3591m3 = this;
                                            }
                                            abstractC3615f1 = abstractC3615f0;
                                            if (objM14896o != null) {
                                                abstractC3615f1.mo15120o(obj2, objM14896o);
                                            }
                                            throw th;
                                        }
                                    } catch (C3637v.a unused3) {
                                        c3591m3 = c3591m2;
                                        objMo15508g = objMo15112f;
                                        interfaceC3601X3 = interfaceC3601X2;
                                        if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                            if (objMo15508g == null) {
                                                objMo15508g = abstractC3615f0.mo15112f(obj2);
                                            }
                                            if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                objM14896o2 = objMo15508g;
                                                while (i11 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } else if (!interfaceC3601X3.mo14942C()) {
                                            objM14896o2 = objMo15508g;
                                            while (i12 < c3591m3.f14104l) {
                                                objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                            }
                                            if (objM14896o2 == null) {
                                                return;
                                            }
                                            abstractC3615f0.mo15120o(obj2, objM14896o2);
                                            return;
                                        }
                                    }
                                    c3628m2 = c3628m;
                                    break;
                                case 30:
                                    c3591m2 = c3591m3;
                                    obj2 = obj3;
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    try {
                                        List listMo15605c = c3591m2.f14106n.mo15605c(obj2, m14868R(iM14889k0));
                                        interfaceC3601X2.mo14968o(listMo15605c);
                                        c3591m2.m14900q(iM14874X);
                                        obj4 = obj2;
                                        try {
                                            objMo15508g = AbstractC3605a0.m15041z(obj4, iMo14976w, listMo15605c, null, objMo15508g, abstractC3615f0);
                                            c3628m = c3628m;
                                            c3591m3 = c3591m2;
                                        } catch (C3637v.a unused4) {
                                            abstractC3615f0 = abstractC3615f0;
                                            obj2 = obj4;
                                            c3591m3 = c3591m2;
                                            interfaceC3601X3 = interfaceC3601X2;
                                            if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                                if (objMo15508g == null) {
                                                    objMo15508g = abstractC3615f0.mo15112f(obj2);
                                                }
                                                if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                    objM14896o2 = objMo15508g;
                                                    while (i11 < c3591m3.f14104l) {
                                                        objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                    }
                                                    if (objM14896o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3601X3.mo14942C()) {
                                                objM14896o2 = objMo15508g;
                                                while (i12 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj2 = obj4;
                                            abstractC3615f0 = abstractC3615f0;
                                            c3591m3 = c3591m2;
                                            i10 = c3591m3.f14103k;
                                            objM14896o = objMo15508g;
                                            while (i10 < c3591m3.f14104l) {
                                                objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                                i10++;
                                                c3591m3 = this;
                                            }
                                            abstractC3615f1 = abstractC3615f0;
                                            if (objM14896o != null) {
                                                abstractC3615f1.mo15120o(obj2, objM14896o);
                                            }
                                            throw th;
                                        }
                                        break;
                                    } catch (C3637v.a unused5) {
                                        c3591m3 = c3591m2;
                                        interfaceC3601X3 = interfaceC3601X2;
                                        if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                            if (objMo15508g == null) {
                                                objMo15508g = abstractC3615f0.mo15112f(obj2);
                                            }
                                            if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                objM14896o2 = objMo15508g;
                                                while (i11 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } else if (!interfaceC3601X3.mo14942C()) {
                                            objM14896o2 = objMo15508g;
                                            while (i12 < c3591m3.f14104l) {
                                                objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                            }
                                            if (objM14896o2 == null) {
                                                return;
                                            }
                                            abstractC3615f0.mo15120o(obj2, objM14896o2);
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        abstractC3615f0 = abstractC3615f0;
                                    }
                                    c3628m2 = c3628m;
                                    break;
                                case 31:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14957d(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 32:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14966m(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 33:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14954a(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 34:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14958e(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 35:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14945F(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 36:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14940A(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 37:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14965l(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 38:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14963j(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 39:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14967n(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case RequestError.NETWORK_FAILURE /* 40 */:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14948I(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case RequestError.NO_DEV_KEY /* 41 */:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14971r(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 42:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    interfaceC3601X2.mo14974u(c3591m2.f14106n.mo15605c(obj3, m14868R(iM14889k0)));
                                    objMo15112f = objMo15508g;
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 43:
                                    interfaceC3601X2 = interfaceC3601X3;
                                    obj2 = obj3;
                                    objMo15508g = objMo15112f;
                                    c3591m2 = c3591m3;
                                    try {
                                        interfaceC3601X2.mo14959f(c3591m2.f14106n.mo15605c(obj2, m14868R(iM14889k0)));
                                        objMo15112f = objMo15508g;
                                        c3591m3 = c3591m2;
                                        objMo15508g = objMo15112f;
                                    } catch (C3637v.a unused6) {
                                        c3591m3 = c3591m2;
                                        interfaceC3601X3 = interfaceC3601X2;
                                        if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                            if (objMo15508g == null) {
                                                objMo15508g = abstractC3615f0.mo15112f(obj2);
                                            }
                                            if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                objM14896o2 = objMo15508g;
                                                while (i11 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } else if (!interfaceC3601X3.mo14942C()) {
                                            objM14896o2 = objMo15508g;
                                            while (i12 < c3591m3.f14104l) {
                                                objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                            }
                                            if (objM14896o2 == null) {
                                                return;
                                            }
                                            abstractC3615f0.mo15120o(obj2, objM14896o2);
                                            return;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        abstractC3615f0 = abstractC3615f0;
                                        c3591m3 = c3591m2;
                                        i10 = c3591m3.f14103k;
                                        objM14896o = objMo15508g;
                                        while (i10 < c3591m3.f14104l) {
                                            objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                            i10++;
                                            c3591m3 = this;
                                        }
                                        abstractC3615f1 = abstractC3615f0;
                                        if (objM14896o != null) {
                                            abstractC3615f1.mo15120o(obj2, objM14896o);
                                        }
                                        throw th;
                                    }
                                    c3628m2 = c3628m;
                                    break;
                                case 44:
                                    c3591m2 = c3591m3;
                                    obj4 = obj3;
                                    interfaceC3601X2 = interfaceC3601X3;
                                    try {
                                        List listMo15605c2 = c3591m2.f14106n.mo15605c(obj4, m14868R(iM14889k0));
                                        interfaceC3601X2.mo14968o(listMo15605c2);
                                        c3591m2.m14900q(iM14874X);
                                        objMo15508g = objMo15112f;
                                        try {
                                            objMo15508g = AbstractC3605a0.m15041z(obj4, iMo14976w, listMo15605c2, null, objMo15508g, abstractC3615f2);
                                            c3628m = c3628m;
                                            c3591m3 = c3591m2;
                                        } catch (C3637v.a unused7) {
                                            abstractC3615f0 = abstractC3615f0;
                                            obj2 = obj4;
                                            c3591m3 = c3591m2;
                                            interfaceC3601X3 = interfaceC3601X2;
                                            if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                                if (objMo15508g == null) {
                                                    objMo15508g = abstractC3615f0.mo15112f(obj2);
                                                }
                                                if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                    objM14896o2 = objMo15508g;
                                                    while (i11 < c3591m3.f14104l) {
                                                        objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                    }
                                                    if (objM14896o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3601X3.mo14942C()) {
                                                objM14896o2 = objMo15508g;
                                                while (i12 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            obj2 = obj4;
                                            abstractC3615f0 = abstractC3615f0;
                                            c3591m3 = c3591m2;
                                            i10 = c3591m3.f14103k;
                                            objM14896o = objMo15508g;
                                            while (i10 < c3591m3.f14104l) {
                                                objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                                i10++;
                                                c3591m3 = this;
                                            }
                                            abstractC3615f1 = abstractC3615f0;
                                            if (objM14896o != null) {
                                                abstractC3615f1.mo15120o(obj2, objM14896o);
                                            }
                                            throw th;
                                        }
                                    } catch (C3637v.a unused8) {
                                        objMo15508g = objMo15112f;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        obj2 = obj4;
                                        objMo15508g = objMo15112f;
                                    }
                                    c3628m2 = c3628m;
                                    break;
                                case 45:
                                    c3591m2 = c3591m3;
                                    obj5 = obj3;
                                    interfaceC3601X2 = interfaceC3601X3;
                                    interfaceC3601X2.mo14957d(c3591m2.f14106n.mo15605c(obj5, m14868R(iM14889k0)));
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 46:
                                    c3591m2 = c3591m3;
                                    obj5 = obj3;
                                    interfaceC3601X2 = interfaceC3601X3;
                                    interfaceC3601X2.mo14966m(c3591m2.f14106n.mo15605c(obj5, m14868R(iM14889k0)));
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 47:
                                    c3591m2 = c3591m3;
                                    obj5 = obj3;
                                    interfaceC3601X2 = interfaceC3601X3;
                                    interfaceC3601X2.mo14954a(c3591m2.f14106n.mo15605c(obj5, m14868R(iM14889k0)));
                                    c3591m3 = c3591m2;
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 48:
                                    c3591m2 = c3591m3;
                                    obj5 = obj3;
                                    interfaceC3601X2 = interfaceC3601X3;
                                    abstractC3615f0 = abstractC3615f2;
                                    try {
                                        interfaceC3601X2.mo14958e(c3591m2.f14106n.mo15605c(obj5, m14868R(iM14889k0)));
                                        c3591m3 = c3591m2;
                                        objMo15508g = objMo15112f;
                                    } catch (C3637v.a unused9) {
                                        obj2 = obj5;
                                        c3591m3 = c3591m2;
                                        objMo15508g = objMo15112f;
                                        interfaceC3601X3 = interfaceC3601X2;
                                        if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                            if (objMo15508g == null) {
                                                objMo15508g = abstractC3615f0.mo15112f(obj2);
                                            }
                                            if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                objM14896o2 = objMo15508g;
                                                while (i11 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } else if (!interfaceC3601X3.mo14942C()) {
                                            objM14896o2 = objMo15508g;
                                            while (i12 < c3591m3.f14104l) {
                                                objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                            }
                                            if (objM14896o2 == null) {
                                                return;
                                            }
                                            abstractC3615f0.mo15120o(obj2, objM14896o2);
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj5;
                                        c3591m3 = c3591m2;
                                        objMo15508g = objMo15112f;
                                        i10 = c3591m3.f14103k;
                                        objM14896o = objMo15508g;
                                        while (i10 < c3591m3.f14104l) {
                                            objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                            i10++;
                                            c3591m3 = this;
                                        }
                                        abstractC3615f1 = abstractC3615f0;
                                        if (objM14896o != null) {
                                            abstractC3615f1.mo15120o(obj2, objM14896o);
                                        }
                                        throw th;
                                    }
                                    c3628m2 = c3628m;
                                    break;
                                case 49:
                                    abstractC3615f0 = abstractC3615f2;
                                    try {
                                        obj2 = obj;
                                        try {
                                            c3591m3.m14876Z(obj2, m14868R(iM14889k0), interfaceC3601X, c3591m3.m14902s(iM14874X), c3628m);
                                            c3591m2 = c3591m3;
                                            obj5 = obj2;
                                            interfaceC3601X2 = interfaceC3601X;
                                            c3591m3 = c3591m2;
                                            objMo15508g = objMo15112f;
                                        } catch (C3637v.a unused10) {
                                            c3628m = c3628m;
                                            interfaceC3601X3 = interfaceC3601X;
                                            objMo15508g = objMo15112f;
                                            if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                                if (objMo15508g == null) {
                                                    objMo15508g = abstractC3615f0.mo15112f(obj2);
                                                }
                                                if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                    objM14896o2 = objMo15508g;
                                                    while (i11 < c3591m3.f14104l) {
                                                        objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                    }
                                                    if (objM14896o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3601X3.mo14942C()) {
                                                objM14896o2 = objMo15508g;
                                                while (i12 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            c3591m2 = c3591m3;
                                            c3591m3 = c3591m2;
                                            objMo15508g = objMo15112f;
                                            i10 = c3591m3.f14103k;
                                            objM14896o = objMo15508g;
                                            while (i10 < c3591m3.f14104l) {
                                                objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                                i10++;
                                                c3591m3 = this;
                                            }
                                            abstractC3615f1 = abstractC3615f0;
                                            if (objM14896o != null) {
                                                abstractC3615f1.mo15120o(obj2, objM14896o);
                                            }
                                            throw th;
                                        }
                                        c3628m2 = c3628m;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        c3591m2 = c3591m3;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        c3591m3 = c3591m2;
                                        objMo15508g = objMo15112f;
                                        i10 = c3591m3.f14103k;
                                        objM14896o = objMo15508g;
                                        while (i10 < c3591m3.f14104l) {
                                            objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                            i10++;
                                            c3591m3 = this;
                                        }
                                        abstractC3615f1 = abstractC3615f0;
                                        if (objM14896o != null) {
                                            abstractC3615f1.mo15120o(obj2, objM14896o);
                                        }
                                        throw th;
                                    }
                                    break;
                                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                    abstractC3615f0 = abstractC3615f2;
                                    try {
                                        try {
                                            c3591m3.m14858H(obj3, iM14874X, c3591m3.m14901r(iM14874X), c3628m, interfaceC3601X);
                                            c3628m = c3628m;
                                            objMo15508g = objMo15112f;
                                        } catch (C3637v.a unused11) {
                                            obj2 = obj;
                                            interfaceC3601X3 = interfaceC3601X;
                                            c3628m = c3628m;
                                            objMo15508g = objMo15112f;
                                            if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                                if (objMo15508g == null) {
                                                    objMo15508g = abstractC3615f0.mo15112f(obj2);
                                                }
                                                if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                    objM14896o2 = objMo15508g;
                                                    while (i11 < c3591m3.f14104l) {
                                                        objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                    }
                                                    if (objM14896o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3601X3.mo14942C()) {
                                                objM14896o2 = objMo15508g;
                                                while (i12 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        }
                                        c3628m2 = c3628m;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        obj2 = obj;
                                    }
                                    break;
                                case 51:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Double.valueOf(interfaceC3601X3.readDouble()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 52:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Float.valueOf(interfaceC3601X3.readFloat()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 53:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Long.valueOf(interfaceC3601X3.mo14946G()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 54:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Long.valueOf(interfaceC3601X3.mo14955b()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 55:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Integer.valueOf(interfaceC3601X3.mo14941B()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 56:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Long.valueOf(interfaceC3601X3.mo14956c()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 57:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Integer.valueOf(interfaceC3601X3.mo14960g()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 58:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Boolean.valueOf(interfaceC3601X3.mo14961h()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 59:
                                    c3591m3.m14878b0(obj3, iM14889k0, interfaceC3601X3);
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 60:
                                    InterfaceC3588J interfaceC3588J3 = (InterfaceC3588J) c3591m3.m14863M(obj3, iMo14976w, iM14874X);
                                    interfaceC3601X3.mo14949J(interfaceC3588J3, c3591m3.m14902s(iM14874X), c3628m);
                                    c3591m3.m14885i0(obj3, iMo14976w, iM14874X, interfaceC3588J3);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 61:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), interfaceC3601X3.mo14979z());
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 62:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Integer.valueOf(interfaceC3601X3.mo14964k()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 63:
                                    int iMo14969p2 = interfaceC3601X3.mo14969p();
                                    c3591m3.m14900q(iM14874X);
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Integer.valueOf(iMo14969p2));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 64:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Integer.valueOf(interfaceC3601X3.mo14943D()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Long.valueOf(interfaceC3601X3.mo14962i()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 66:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Integer.valueOf(interfaceC3601X3.mo14972s()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 67:
                                    AbstractC3621i0.m15358O(obj3, m14868R(iM14889k0), Long.valueOf(interfaceC3601X3.mo14973t()));
                                    c3591m3.m14882f0(obj3, iMo14976w, iM14874X);
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                case 68:
                                    abstractC3615f0 = abstractC3615f2;
                                    try {
                                        InterfaceC3588J interfaceC3588J4 = (InterfaceC3588J) c3591m3.m14863M(obj3, iMo14976w, iM14874X);
                                        interfaceC3601X3.mo14951L(interfaceC3588J4, c3591m3.m14902s(iM14874X), c3628m);
                                        c3591m3.m14885i0(obj3, iMo14976w, iM14874X, interfaceC3588J4);
                                        objMo15508g = objMo15112f;
                                    } catch (C3637v.a unused12) {
                                        obj2 = obj3;
                                        objMo15508g = objMo15112f;
                                        if (abstractC3615f0.mo15122q(interfaceC3601X3)) {
                                            if (objMo15508g == null) {
                                                objMo15508g = abstractC3615f0.mo15112f(obj2);
                                            }
                                            if (!abstractC3615f0.m15118m(objMo15508g, interfaceC3601X3, 0)) {
                                                objM14896o2 = objMo15508g;
                                                while (i11 < c3591m3.f14104l) {
                                                    objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i11], objM14896o2, abstractC3615f0, obj);
                                                }
                                                if (objM14896o2 == null) {
                                                    return;
                                                }
                                                abstractC3615f0.mo15120o(obj2, objM14896o2);
                                                return;
                                            }
                                        } else if (!interfaceC3601X3.mo14942C()) {
                                            objM14896o2 = objMo15508g;
                                            while (i12 < c3591m3.f14104l) {
                                                objM14896o2 = c3591m3.m14896o(obj2, c3591m3.f14102j[i12], objM14896o2, abstractC3615f0, obj);
                                            }
                                            if (objM14896o2 == null) {
                                                return;
                                            }
                                            abstractC3615f0.mo15120o(obj2, objM14896o2);
                                            return;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj2 = obj3;
                                        objMo15508g = objMo15112f;
                                        i10 = c3591m3.f14103k;
                                        objM14896o = objMo15508g;
                                        while (i10 < c3591m3.f14104l) {
                                            objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                            i10++;
                                            c3591m3 = this;
                                        }
                                        abstractC3615f1 = abstractC3615f0;
                                        if (objM14896o != null) {
                                            abstractC3615f1.mo15120o(obj2, objM14896o);
                                        }
                                        throw th;
                                    }
                                    c3628m2 = c3628m;
                                    break;
                                default:
                                    if (objMo15112f == null) {
                                        objMo15112f = abstractC3615f2.mo15112f(obj3);
                                    }
                                    if (!abstractC3615f2.m15118m(objMo15112f, interfaceC3601X3, 0)) {
                                        Object objM14896o3 = objMo15112f;
                                        for (int i13 = c3591m3.f14103k; i13 < c3591m3.f14104l; i13++) {
                                            objM14896o3 = c3591m3.m14896o(obj3, c3591m3.f14102j[i13], objM14896o3, abstractC3615f2, obj);
                                        }
                                        if (objM14896o3 != null) {
                                            abstractC3615f2.mo15120o(obj3, objM14896o3);
                                            return;
                                        }
                                        return;
                                    }
                                    objMo15508g = objMo15112f;
                                    c3628m2 = c3628m;
                                    break;
                                    break;
                            }
                        } catch (C3637v.a unused13) {
                            abstractC3615f0 = abstractC3615f2;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        abstractC3615f0 = abstractC3615f2;
                        obj2 = obj3;
                        objMo15508g = objMo15112f;
                        i10 = c3591m3.f14103k;
                        objM14896o = objMo15508g;
                        while (i10 < c3591m3.f14104l) {
                            objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                            i10++;
                            c3591m3 = this;
                        }
                        abstractC3615f1 = abstractC3615f0;
                        if (objM14896o != null) {
                            abstractC3615f1.mo15120o(obj2, objM14896o);
                        }
                        throw th;
                    }
                } else {
                    if (iMo14976w == Integer.MAX_VALUE) {
                        int i14 = c3591m3.f14103k;
                        Object objM14896o4 = objMo15508g;
                        while (i14 < c3591m3.f14104l) {
                            objM14896o4 = c3591m3.m14896o(obj, c3591m3.f14102j[i14], objM14896o4, abstractC3615f0, obj);
                            i14++;
                            c3591m3 = c3591m3;
                        }
                        if (objM14896o4 != null) {
                            abstractC3615f0.mo15120o(obj, objM14896o4);
                            return;
                        }
                        return;
                    }
                    c3591m = c3591m3;
                    try {
                        if (c3591m.f14098f) {
                            abstractC3629n2 = abstractC3629n;
                            objMo15503b = abstractC3629n2.mo15503b(c3628m2, c3591m.f14097e, iMo14976w);
                        } else {
                            abstractC3629n2 = abstractC3629n;
                            objMo15503b = null;
                        }
                        if (objMo15503b != null) {
                            if (c3632qMo15505d == null) {
                                try {
                                    c3632qMo15505d = abstractC3629n.mo15505d(obj);
                                } catch (Throwable th15) {
                                    th = th15;
                                    obj2 = obj;
                                    abstractC3615f0 = abstractC3615f0;
                                    c3591m3 = c3591m;
                                }
                            }
                            Object obj6 = objMo15508g;
                            C3632q c3632q = c3632qMo15505d;
                            try {
                                c3632qMo15505d = c3632q;
                                objMo15508g = abstractC3629n2.mo15508g(obj, interfaceC3601X, objMo15503b, c3628m2, c3632q, obj6, abstractC3615f0);
                                c3628m2 = c3628m2;
                                c3591m3 = c3591m;
                            } catch (Throwable th16) {
                                th = th16;
                                obj2 = obj;
                                objMo15112f = obj6;
                                abstractC3615f3 = abstractC3615f0;
                                abstractC3615f0 = abstractC3615f3;
                                c3591m3 = c3591m;
                                objMo15508g = objMo15112f;
                                i10 = c3591m3.f14103k;
                                objM14896o = objMo15508g;
                                while (i10 < c3591m3.f14104l) {
                                    objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                    i10++;
                                    c3591m3 = this;
                                }
                                abstractC3615f1 = abstractC3615f0;
                                if (objM14896o != null) {
                                    abstractC3615f1.mo15120o(obj2, objM14896o);
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objMo15112f = objMo15508g;
                            abstractC3615f3 = abstractC3615f0;
                            C3628m c3628m3 = c3628m2;
                            try {
                                if (abstractC3615f3.mo15122q(interfaceC3601X)) {
                                    try {
                                        if (!interfaceC3601X.mo14942C()) {
                                        }
                                        c3628m2 = c3628m3;
                                        c3591m3 = c3591m;
                                        objMo15508g = objMo15112f;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        abstractC3615f0 = abstractC3615f3;
                                        c3591m3 = c3591m;
                                        objMo15508g = objMo15112f;
                                        i10 = c3591m3.f14103k;
                                        objM14896o = objMo15508g;
                                        while (i10 < c3591m3.f14104l) {
                                            objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                                            i10++;
                                            c3591m3 = this;
                                        }
                                        abstractC3615f1 = abstractC3615f0;
                                        if (objM14896o != null) {
                                            abstractC3615f1.mo15120o(obj2, objM14896o);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objMo15112f == null) {
                                        objMo15112f = abstractC3615f3.mo15112f(obj2);
                                    }
                                    if (!abstractC3615f3.m15118m(objMo15112f, interfaceC3601X, 0)) {
                                    }
                                    c3628m2 = c3628m3;
                                    c3591m3 = c3591m;
                                    objMo15508g = objMo15112f;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                c3591m3 = c3591m;
                                abstractC3615f0 = abstractC3615f3;
                            }
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        obj3 = obj;
                        objMo15112f = objMo15508g;
                        abstractC3615f2 = abstractC3615f0;
                        c3591m3 = c3591m;
                        abstractC3615f0 = abstractC3615f2;
                        obj2 = obj3;
                    }
                }
                objMo15508g = objMo15112f;
            } catch (Throwable th20) {
                th = th20;
                abstractC3615f0 = abstractC3615f0;
                obj2 = obj;
            }
            i10 = c3591m3.f14103k;
            objM14896o = objMo15508g;
            while (i10 < c3591m3.f14104l) {
                objM14896o = c3591m3.m14896o(obj2, c3591m3.f14102j[i10], objM14896o, abstractC3615f0, obj);
                i10++;
                c3591m3 = this;
            }
            abstractC3615f1 = abstractC3615f0;
            if (objM14896o != null) {
                abstractC3615f1.mo15120o(obj2, objM14896o);
            }
            throw th;
        }
        Object objM14896o5 = objMo15112f;
        for (int i15 = c3591m.f14103k; i15 < c3591m.f14104l; i15++) {
            objM14896o5 = c3591m.m14896o(obj2, c3591m.f14102j[i15], objM14896o5, abstractC3615f3, obj);
        }
        if (objM14896o5 != null) {
            abstractC3615f3.mo15120o(obj2, objM14896o5);
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m14858H(Object obj, int i10, Object obj2, C3628m c3628m, InterfaceC3601X interfaceC3601X) {
        long jM14868R = m14868R(m14889k0(i10));
        Object objM15386z = AbstractC3621i0.m15386z(obj, jM14868R);
        if (objM15386z == null) {
            objM15386z = this.f14109q.mo14828e(obj2);
            AbstractC3621i0.m15358O(obj, jM14868R, objM15386z);
        } else if (this.f14109q.mo14829f(objM15386z)) {
            Object objMo14828e = this.f14109q.mo14828e(obj2);
            this.f14109q.mo14824a(objMo14828e, objM15386z);
            AbstractC3621i0.m15358O(obj, jM14868R, objMo14828e);
            objM15386z = objMo14828e;
        }
        interfaceC3601X.mo14950K(this.f14109q.mo14827d(objM15386z), this.f14109q.mo14826c(obj2), c3628m);
    }

    /* JADX INFO: renamed from: I */
    private void m14859I(Object obj, Object obj2, int i10) {
        if (m14906w(obj2, i10)) {
            long jM14868R = m14868R(m14889k0(i10));
            Unsafe unsafe = f14092s;
            Object object = unsafe.getObject(obj2, jM14868R);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m14867Q(i10) + " is present but null: " + obj2);
            }
            InterfaceC3602Y interfaceC3602YM14902s = m14902s(i10);
            if (!m14906w(obj, i10)) {
                if (m14852B(object)) {
                    Object objMo14911b = interfaceC3602YM14902s.mo14911b();
                    interfaceC3602YM14902s.mo14910a(objMo14911b, object);
                    unsafe.putObject(obj, jM14868R, objMo14911b);
                } else {
                    unsafe.putObject(obj, jM14868R, object);
                }
                m14881e0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM14868R);
            if (!m14852B(object2)) {
                Object objMo14911b2 = interfaceC3602YM14902s.mo14911b();
                interfaceC3602YM14902s.mo14910a(objMo14911b2, object2);
                unsafe.putObject(obj, jM14868R, objMo14911b2);
                object2 = objMo14911b2;
            }
            interfaceC3602YM14902s.mo14910a(object2, object);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m14860J(Object obj, Object obj2, int i10) {
        int iM14867Q = m14867Q(i10);
        if (m14854D(obj2, iM14867Q, i10)) {
            long jM14868R = m14868R(m14889k0(i10));
            Unsafe unsafe = f14092s;
            Object object = unsafe.getObject(obj2, jM14868R);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m14867Q(i10) + " is present but null: " + obj2);
            }
            InterfaceC3602Y interfaceC3602YM14902s = m14902s(i10);
            if (!m14854D(obj, iM14867Q, i10)) {
                if (m14852B(object)) {
                    Object objMo14911b = interfaceC3602YM14902s.mo14911b();
                    interfaceC3602YM14902s.mo14910a(objMo14911b, object);
                    unsafe.putObject(obj, jM14868R, objMo14911b);
                } else {
                    unsafe.putObject(obj, jM14868R, object);
                }
                m14882f0(obj, iM14867Q, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM14868R);
            if (!m14852B(object2)) {
                Object objMo14911b2 = interfaceC3602YM14902s.mo14911b();
                interfaceC3602YM14902s.mo14910a(objMo14911b2, object2);
                unsafe.putObject(obj, jM14868R, objMo14911b2);
                object2 = objMo14911b2;
            }
            interfaceC3602YM14902s.mo14910a(object2, object);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m14861K(Object obj, Object obj2, int i10) {
        int iM14889k0 = m14889k0(i10);
        long jM14868R = m14868R(iM14889k0);
        int iM14867Q = m14867Q(i10);
        switch (m14887j0(iM14889k0)) {
            case 0:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15354K(obj, jM14868R, AbstractC3621i0.m15381u(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 1:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15355L(obj, jM14868R, AbstractC3621i0.m15382v(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 2:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15357N(obj, jM14868R, AbstractC3621i0.m15384x(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 3:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15357N(obj, jM14868R, AbstractC3621i0.m15384x(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 4:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15356M(obj, jM14868R, AbstractC3621i0.m15383w(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 5:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15357N(obj, jM14868R, AbstractC3621i0.m15384x(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 6:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15356M(obj, jM14868R, AbstractC3621i0.m15383w(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 7:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15348E(obj, jM14868R, AbstractC3621i0.m15376p(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 8:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15358O(obj, jM14868R, AbstractC3621i0.m15386z(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 9:
                m14859I(obj, obj2, i10);
                break;
            case 10:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15358O(obj, jM14868R, AbstractC3621i0.m15386z(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 11:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15356M(obj, jM14868R, AbstractC3621i0.m15383w(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 12:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15356M(obj, jM14868R, AbstractC3621i0.m15383w(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 13:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15356M(obj, jM14868R, AbstractC3621i0.m15383w(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 14:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15357N(obj, jM14868R, AbstractC3621i0.m15384x(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 15:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15356M(obj, jM14868R, AbstractC3621i0.m15383w(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 16:
                if (m14906w(obj2, i10)) {
                    AbstractC3621i0.m15357N(obj, jM14868R, AbstractC3621i0.m15384x(obj2, jM14868R));
                    m14881e0(obj, i10);
                }
                break;
            case 17:
                m14859I(obj, obj2, i10);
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
                this.f14106n.mo15603a(obj, obj2, jM14868R);
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                AbstractC3605a0.m14991E(this.f14109q, obj, obj2, jM14868R);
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
                if (m14854D(obj2, iM14867Q, i10)) {
                    AbstractC3621i0.m15358O(obj, jM14868R, AbstractC3621i0.m15386z(obj2, jM14868R));
                    m14882f0(obj, iM14867Q, i10);
                }
                break;
            case 60:
                m14860J(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (m14854D(obj2, iM14867Q, i10)) {
                    AbstractC3621i0.m15358O(obj, jM14868R, AbstractC3621i0.m15386z(obj2, jM14868R));
                    m14882f0(obj, iM14867Q, i10);
                }
                break;
            case 68:
                m14860J(obj, obj2, i10);
                break;
        }
    }

    /* JADX INFO: renamed from: L */
    private Object m14862L(Object obj, int i10) {
        InterfaceC3602Y interfaceC3602YM14902s = m14902s(i10);
        long jM14868R = m14868R(m14889k0(i10));
        if (!m14906w(obj, i10)) {
            return interfaceC3602YM14902s.mo14911b();
        }
        Object object = f14092s.getObject(obj, jM14868R);
        if (m14852B(object)) {
            return object;
        }
        Object objMo14911b = interfaceC3602YM14902s.mo14911b();
        if (object != null) {
            interfaceC3602YM14902s.mo14910a(objMo14911b, object);
        }
        return objMo14911b;
    }

    /* JADX INFO: renamed from: M */
    private Object m14863M(Object obj, int i10, int i11) {
        InterfaceC3602Y interfaceC3602YM14902s = m14902s(i11);
        if (!m14854D(obj, i10, i11)) {
            return interfaceC3602YM14902s.mo14911b();
        }
        Object object = f14092s.getObject(obj, m14868R(m14889k0(i11)));
        if (m14852B(object)) {
            return object;
        }
        Object objMo14911b = interfaceC3602YM14902s.mo14911b();
        if (object != null) {
            interfaceC3602YM14902s.mo14910a(objMo14911b, object);
        }
        return objMo14911b;
    }

    /* JADX INFO: renamed from: N */
    static C3591M m14864N(Class cls, InterfaceC3586H interfaceC3586H, InterfaceC3593O interfaceC3593O, InterfaceC3640y interfaceC3640y, AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, InterfaceC3583E interfaceC3583E) {
        if (interfaceC3586H instanceof C3600W) {
            return m14866P((C3600W) interfaceC3586H, interfaceC3593O, interfaceC3640y, abstractC3615f0, abstractC3629n, interfaceC3583E);
        }
        AbstractC3267b.m12643a(interfaceC3586H);
        return m14865O(null, interfaceC3593O, interfaceC3640y, abstractC3615f0, abstractC3629n, interfaceC3583E);
    }

    /* JADX INFO: renamed from: O */
    static C3591M m14865O(AbstractC3609c0 abstractC3609c0, InterfaceC3593O interfaceC3593O, InterfaceC3640y interfaceC3640y, AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, InterfaceC3583E interfaceC3583E) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    /* JADX INFO: renamed from: P */
    static C3591M m14866P(C3600W c3600w, InterfaceC3593O interfaceC3593O, InterfaceC3640y interfaceC3640y, AbstractC3615f0 abstractC3615f0, AbstractC3629n abstractC3629n, InterfaceC3583E interfaceC3583E) {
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
        Field fieldM14880d0;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldM14880d1;
        int i35;
        Object obj2;
        Field fieldM14880d2;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strM14939e = c3600w.m14939e();
        int length = strM14939e.length();
        char c10 = 55296;
        if (strM14939e.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strM14939e.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strM14939e.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strM14939e.charAt(i41);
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
            iArr = f14091r;
            i14 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strM14939e.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strM14939e.charAt(i44);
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
            int iCharAt4 = strM14939e.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strM14939e.charAt(i47);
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
            int iCharAt5 = strM14939e.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strM14939e.charAt(i50);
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
            int iCharAt6 = strM14939e.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strM14939e.charAt(i53);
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
            iCharAt = strM14939e.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strM14939e.charAt(i56);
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
            int iCharAt7 = strM14939e.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strM14939e.charAt(i59);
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
            int iCharAt8 = strM14939e.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strM14939e.charAt(i62);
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
            int iCharAt9 = strM14939e.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strM14939e.charAt(i65);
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
        Unsafe unsafe = f14092s;
        Object[] objArrM14938d = c3600w.m14938d();
        Class<?> cls = c3600w.mo14838b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i13;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strM14939e.charAt(i41);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strM14939e.charAt(i76);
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
            int iCharAt11 = strM14939e.charAt(i25);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strM14939e.charAt(i80);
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
                int iCharAt12 = strM14939e.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i36 = i84 + 1;
                        cCharAt10 = strM14939e.charAt(i84);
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
                    objArr[((i73 / 3) * 2) + 1] = objArrM14938d[i11];
                } else {
                    if (i87 == 12 && (c3600w.mo14839c().equals(EnumC3597T.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrM14938d[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrM14938d[i34];
                    if (obj instanceof Field) {
                        fieldM14880d1 = (Field) obj;
                    } else {
                        fieldM14880d1 = m14880d0(cls, (String) obj);
                        objArrM14938d[i34] = fieldM14880d1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM14880d1);
                    i35 = i34 + 1;
                    obj2 = objArrM14938d[i35];
                    if (obj2 instanceof Field) {
                        fieldM14880d2 = (Field) obj2;
                    } else {
                        fieldM14880d2 = m14880d0(cls, (String) obj2);
                        objArrM14938d[i35] = fieldM14880d2;
                    }
                    strM14939e = strM14939e;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM14880d2);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrM14938d[i34];
                if (obj instanceof Field) {
                    fieldM14880d1 = (Field) obj;
                } else {
                    fieldM14880d1 = m14880d0(cls, (String) obj);
                    objArrM14938d[i34] = fieldM14880d1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM14880d1);
                i35 = i34 + 1;
                obj2 = objArrM14938d[i35];
                if (obj2 instanceof Field) {
                    fieldM14880d2 = (Field) obj2;
                } else {
                    fieldM14880d2 = m14880d0(cls, (String) obj2);
                    objArrM14938d[i35] = fieldM14880d2;
                }
                strM14939e = strM14939e;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM14880d2);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldM14880d3 = m14880d0(cls, (String) objArrM14938d[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldM14880d3.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrM14938d[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (c3600w.mo14839c() == EnumC3597T.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrM14938d[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14880d3);
                        if ((iCharAt11 & 4096) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i90 = i26 + 1;
                            int iCharAt13 = strM14939e.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i29 = i90 + 1;
                                    cCharAt9 = strM14939e.charAt(i90);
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
                            Object obj3 = objArrM14938d[i93];
                            if (obj3 instanceof Field) {
                                fieldM14880d0 = (Field) obj3;
                            } else {
                                fieldM14880d0 = m14880d0(cls, (String) obj3);
                                objArrM14938d[i93] = fieldM14880d0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM14880d0);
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
                            objArr[i96] = objArrM14938d[i89];
                            if ((iCharAt11 & 2048) != 0) {
                                i28 = i11 + 3;
                                objArr[i96 + 1] = objArrM14938d[i97];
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14880d3);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14880d3);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM14880d3);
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
            strM14939e = strM14939e;
            c10 = 55296;
        }
        return new C3591M(iArr3, objArr, i12, i16, c3600w.mo14838b(), c3600w.mo14839c(), false, iArr, i15, i69, interfaceC3593O, interfaceC3640y, abstractC3615f0, abstractC3629n, interfaceC3583E);
    }

    /* JADX INFO: renamed from: Q */
    private int m14867Q(int i10) {
        return this.f14093a[i10];
    }

    /* JADX INFO: renamed from: R */
    private static long m14868R(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: S */
    private static boolean m14869S(Object obj, long j10) {
        return ((Boolean) AbstractC3621i0.m15386z(obj, j10)).booleanValue();
    }

    /* JADX INFO: renamed from: T */
    private static double m14870T(Object obj, long j10) {
        return ((Double) AbstractC3621i0.m15386z(obj, j10)).doubleValue();
    }

    /* JADX INFO: renamed from: U */
    private static float m14871U(Object obj, long j10) {
        return ((Float) AbstractC3621i0.m15386z(obj, j10)).floatValue();
    }

    /* JADX INFO: renamed from: V */
    private static int m14872V(Object obj, long j10) {
        return ((Integer) AbstractC3621i0.m15386z(obj, j10)).intValue();
    }

    /* JADX INFO: renamed from: W */
    private static long m14873W(Object obj, long j10) {
        return ((Long) AbstractC3621i0.m15386z(obj, j10)).longValue();
    }

    /* JADX INFO: renamed from: X */
    private int m14874X(int i10) {
        if (i10 < this.f14095c || i10 > this.f14096d) {
            return -1;
        }
        return m14883g0(i10, 0);
    }

    /* JADX INFO: renamed from: Y */
    private int m14875Y(int i10) {
        return this.f14093a[i10 + 2];
    }

    /* JADX INFO: renamed from: Z */
    private void m14876Z(Object obj, long j10, InterfaceC3601X interfaceC3601X, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) {
        interfaceC3601X.mo14952M(this.f14106n.mo15605c(obj, j10), interfaceC3602Y, c3628m);
    }

    /* JADX INFO: renamed from: a0 */
    private void m14877a0(Object obj, int i10, InterfaceC3601X interfaceC3601X, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) {
        interfaceC3601X.mo14953N(this.f14106n.mo15605c(obj, m14868R(i10)), interfaceC3602Y, c3628m);
    }

    /* JADX INFO: renamed from: b0 */
    private void m14878b0(Object obj, int i10, InterfaceC3601X interfaceC3601X) {
        if (m14905v(i10)) {
            AbstractC3621i0.m15358O(obj, m14868R(i10), interfaceC3601X.mo14947H());
        } else if (this.f14099g) {
            AbstractC3621i0.m15358O(obj, m14868R(i10), interfaceC3601X.mo14975v());
        } else {
            AbstractC3621i0.m15358O(obj, m14868R(i10), interfaceC3601X.mo14979z());
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m14879c0(Object obj, int i10, InterfaceC3601X interfaceC3601X) {
        if (m14905v(i10)) {
            interfaceC3601X.mo14978y(this.f14106n.mo15605c(obj, m14868R(i10)));
        } else {
            interfaceC3601X.mo14977x(this.f14106n.mo15605c(obj, m14868R(i10)));
        }
    }

    /* JADX INFO: renamed from: d0 */
    private static Field m14880d0(Class cls, String str) {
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

    /* JADX INFO: renamed from: e0 */
    private void m14881e0(Object obj, int i10) {
        int iM14875Y = m14875Y(i10);
        long j10 = 1048575 & iM14875Y;
        if (j10 == 1048575) {
            return;
        }
        AbstractC3621i0.m15356M(obj, j10, (1 << (iM14875Y >>> 20)) | AbstractC3621i0.m15383w(obj, j10));
    }

    /* JADX INFO: renamed from: f0 */
    private void m14882f0(Object obj, int i10, int i11) {
        AbstractC3621i0.m15356M(obj, m14875Y(i11) & 1048575, i10);
    }

    /* JADX INFO: renamed from: g0 */
    private int m14883g0(int i10, int i11) {
        int length = (this.f14093a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iM14867Q = m14867Q(i13);
            if (i10 == iM14867Q) {
                return i13;
            }
            if (i10 < iM14867Q) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h0 */
    private void m14884h0(Object obj, int i10, Object obj2) {
        f14092s.putObject(obj, m14868R(m14889k0(i10)), obj2);
        m14881e0(obj, i10);
    }

    /* JADX INFO: renamed from: i0 */
    private void m14885i0(Object obj, int i10, int i11, Object obj2) {
        f14092s.putObject(obj, m14868R(m14889k0(i11)), obj2);
        m14882f0(obj, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    private boolean m14886j(Object obj, Object obj2, int i10) {
        return m14906w(obj, i10) == m14906w(obj2, i10);
    }

    /* JADX INFO: renamed from: j0 */
    private static int m14887j0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m14888k(Object obj, long j10) {
        return AbstractC3621i0.m15376p(obj, j10);
    }

    /* JADX INFO: renamed from: k0 */
    private int m14889k0(int i10) {
        return this.f14093a[i10 + 1];
    }

    /* JADX INFO: renamed from: l */
    private static void m14890l(Object obj) {
        if (m14852B(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX INFO: renamed from: l0 */
    private void m14891l0(Object obj, InterfaceC3627l0 interfaceC3627l0) {
        Map.Entry entry;
        Iterator it;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        C3591M c3591m = this;
        if (c3591m.f14098f) {
            C3632q c3632qMo15504c = c3591m.f14108p.mo15504c(obj);
            if (c3632qMo15504c.m15531j()) {
                entry = null;
                it = null;
            } else {
                Iterator itM15533n = c3632qMo15504c.m15533n();
                entry = (Map.Entry) itM15533n.next();
                it = itM15533n;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = c3591m.f14093a.length;
        Unsafe unsafe = f14092s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iM14889k0 = c3591m.m14889k0(i14);
            int iM14867Q = c3591m.m14867Q(i14);
            int iM14887j0 = m14887j0(iM14889k0);
            if (iM14887j0 <= 17) {
                int i16 = c3591m.f14093a[i14 + 2];
                z10 = true;
                int i17 = i16 & 1048575;
                if (i17 != i13) {
                    i15 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i13 = i17;
                }
                i10 = i13;
                i11 = i15;
                i12 = 1 << (i16 >>> 20);
            } else {
                z10 = true;
                i10 = i13;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && c3591m.f14108p.mo15502a(entry) <= iM14867Q) {
                c3591m.f14108p.mo15511j(interfaceC3627l0, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jM14868R = m14868R(iM14889k0);
            switch (iM14887j0) {
                case 0:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15443e(iM14867Q, m14892m(obj, jM14868R));
                    }
                    break;
                case 1:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15428E(iM14867Q, m14898p(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 2:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15456p(iM14867Q, unsafe.getLong(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 3:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15454n(iM14867Q, unsafe.getLong(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 4:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15460t(iM14867Q, unsafe.getInt(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 5:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15447h(iM14867Q, unsafe.getLong(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 6:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15442d(iM14867Q, unsafe.getInt(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 7:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15457q(iM14867Q, m14888k(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 8:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        c3591m.m14897o0(iM14867Q, unsafe.getObject(obj, jM14868R), interfaceC3627l0);
                    }
                    break;
                case 9:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15466z(iM14867Q, unsafe.getObject(obj, jM14868R), c3591m.m14902s(i14));
                    }
                    break;
                case 10:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15463w(iM14867Q, (AbstractC3614f) unsafe.getObject(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 11:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15440b(iM14867Q, unsafe.getInt(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 12:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15431H(iM14867Q, unsafe.getInt(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 13:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15458r(iM14867Q, unsafe.getInt(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 14:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15464x(iM14867Q, unsafe.getLong(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 15:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15436M(iM14867Q, unsafe.getInt(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 16:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15427D(iM14867Q, unsafe.getLong(obj, jM14868R));
                    }
                    c3591m = this;
                    break;
                case 17:
                    if (c3591m.m14907x(obj, i14, i10, i11, i12)) {
                        interfaceC3627l0.mo15438O(iM14867Q, unsafe.getObject(obj, jM14868R), c3591m.m14902s(i14));
                    }
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    AbstractC3605a0.m15000N(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 19:
                    AbstractC3605a0.m15004R(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 20:
                    AbstractC3605a0.m15007U(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    AbstractC3605a0.m15018c0(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 22:
                    AbstractC3605a0.m15006T(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    AbstractC3605a0.m15003Q(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    AbstractC3605a0.m15002P(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 25:
                    AbstractC3605a0.m14998L(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 26:
                    AbstractC3605a0.m15014a0(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0);
                    break;
                case 27:
                    AbstractC3605a0.m15008V(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, c3591m.m14902s(i14));
                    break;
                case 28:
                    AbstractC3605a0.m14999M(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0);
                    break;
                case 29:
                    z11 = false;
                    AbstractC3605a0.m15016b0(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 30:
                    z11 = false;
                    AbstractC3605a0.m15001O(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 31:
                    z11 = false;
                    AbstractC3605a0.m15009W(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 32:
                    z11 = false;
                    AbstractC3605a0.m15010X(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 33:
                    z11 = false;
                    AbstractC3605a0.m15011Y(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 34:
                    z11 = false;
                    AbstractC3605a0.m15012Z(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, false);
                    break;
                case 35:
                    AbstractC3605a0.m15000N(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 36:
                    AbstractC3605a0.m15004R(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 37:
                    AbstractC3605a0.m15007U(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 38:
                    AbstractC3605a0.m15018c0(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 39:
                    AbstractC3605a0.m15006T(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    AbstractC3605a0.m15003Q(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    AbstractC3605a0.m15002P(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 42:
                    AbstractC3605a0.m14998L(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 43:
                    AbstractC3605a0.m15016b0(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 44:
                    AbstractC3605a0.m15001O(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 45:
                    AbstractC3605a0.m15009W(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 46:
                    AbstractC3605a0.m15010X(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 47:
                    AbstractC3605a0.m15011Y(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 48:
                    AbstractC3605a0.m15012Z(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, z10);
                    break;
                case 49:
                    AbstractC3605a0.m15005S(c3591m.m14867Q(i14), (List) unsafe.getObject(obj, jM14868R), interfaceC3627l0, c3591m.m14902s(i14));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    c3591m.m14895n0(interfaceC3627l0, iM14867Q, unsafe.getObject(obj, jM14868R), i14);
                    break;
                case 51:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15443e(iM14867Q, m14870T(obj, jM14868R));
                    }
                    break;
                case 52:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15428E(iM14867Q, m14871U(obj, jM14868R));
                    }
                    break;
                case 53:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15456p(iM14867Q, m14873W(obj, jM14868R));
                    }
                    break;
                case 54:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15454n(iM14867Q, m14873W(obj, jM14868R));
                    }
                    break;
                case 55:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15460t(iM14867Q, m14872V(obj, jM14868R));
                    }
                    break;
                case 56:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15447h(iM14867Q, m14873W(obj, jM14868R));
                    }
                    break;
                case 57:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15442d(iM14867Q, m14872V(obj, jM14868R));
                    }
                    break;
                case 58:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15457q(iM14867Q, m14869S(obj, jM14868R));
                    }
                    break;
                case 59:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        c3591m.m14897o0(iM14867Q, unsafe.getObject(obj, jM14868R), interfaceC3627l0);
                    }
                    break;
                case 60:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15466z(iM14867Q, unsafe.getObject(obj, jM14868R), c3591m.m14902s(i14));
                    }
                    break;
                case 61:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15463w(iM14867Q, (AbstractC3614f) unsafe.getObject(obj, jM14868R));
                    }
                    break;
                case 62:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15440b(iM14867Q, m14872V(obj, jM14868R));
                    }
                    break;
                case 63:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15431H(iM14867Q, m14872V(obj, jM14868R));
                    }
                    break;
                case 64:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15458r(iM14867Q, m14872V(obj, jM14868R));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15464x(iM14867Q, m14873W(obj, jM14868R));
                    }
                    break;
                case 66:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15436M(iM14867Q, m14872V(obj, jM14868R));
                    }
                    break;
                case 67:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15427D(iM14867Q, m14873W(obj, jM14868R));
                    }
                    break;
                case 68:
                    if (c3591m.m14854D(obj, iM14867Q, i14)) {
                        interfaceC3627l0.mo15438O(iM14867Q, unsafe.getObject(obj, jM14868R), c3591m.m14902s(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i15 = i11;
            i13 = i10;
            entry = entry;
        }
        while (entry != null) {
            c3591m.f14108p.mo15511j(interfaceC3627l0, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        c3591m.m14899p0(c3591m.f14107o, obj, interfaceC3627l0);
    }

    /* JADX INFO: renamed from: m */
    private static double m14892m(Object obj, long j10) {
        return AbstractC3621i0.m15381u(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: m0 */
    private void m14893m0(Object obj, InterfaceC3627l0 interfaceC3627l0) {
        Iterator itM15528e;
        Map.Entry entry;
        m14899p0(this.f14107o, obj, interfaceC3627l0);
        if (this.f14098f) {
            C3632q c3632qMo15504c = this.f14108p.mo15504c(obj);
            if (c3632qMo15504c.m15531j()) {
                itM15528e = null;
                entry = null;
            } else {
                itM15528e = c3632qMo15504c.m15528e();
                entry = (Map.Entry) itM15528e.next();
            }
        } else {
            itM15528e = null;
            entry = null;
        }
        for (int length = this.f14093a.length - 3; length >= 0; length -= 3) {
            int iM14889k0 = m14889k0(length);
            int iM14867Q = m14867Q(length);
            while (entry != null && this.f14108p.mo15502a(entry) > iM14867Q) {
                this.f14108p.mo15511j(interfaceC3627l0, entry);
                entry = itM15528e.hasNext() ? (Map.Entry) itM15528e.next() : null;
            }
            switch (m14887j0(iM14889k0)) {
                case 0:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15443e(iM14867Q, m14892m(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 1:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15428E(iM14867Q, m14898p(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 2:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15456p(iM14867Q, m14856F(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 3:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15454n(iM14867Q, m14856F(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 4:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15460t(iM14867Q, m14904u(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 5:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15447h(iM14867Q, m14856F(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 6:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15442d(iM14867Q, m14904u(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 7:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15457q(iM14867Q, m14888k(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 8:
                    if (m14906w(obj, length)) {
                        m14897o0(iM14867Q, AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0);
                    }
                    break;
                case 9:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15466z(iM14867Q, AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), m14902s(length));
                    }
                    break;
                case 10:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15463w(iM14867Q, (AbstractC3614f) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 11:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15440b(iM14867Q, m14904u(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 12:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15431H(iM14867Q, m14904u(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 13:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15458r(iM14867Q, m14904u(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 14:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15464x(iM14867Q, m14856F(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 15:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15436M(iM14867Q, m14904u(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 16:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15427D(iM14867Q, m14856F(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 17:
                    if (m14906w(obj, length)) {
                        interfaceC3627l0.mo15438O(iM14867Q, AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), m14902s(length));
                    }
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    AbstractC3605a0.m15000N(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 19:
                    AbstractC3605a0.m15004R(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 20:
                    AbstractC3605a0.m15007U(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    AbstractC3605a0.m15018c0(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 22:
                    AbstractC3605a0.m15006T(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    AbstractC3605a0.m15003Q(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    AbstractC3605a0.m15002P(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 25:
                    AbstractC3605a0.m14998L(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 26:
                    AbstractC3605a0.m15014a0(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0);
                    break;
                case 27:
                    AbstractC3605a0.m15008V(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, m14902s(length));
                    break;
                case 28:
                    AbstractC3605a0.m14999M(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0);
                    break;
                case 29:
                    AbstractC3605a0.m15016b0(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 30:
                    AbstractC3605a0.m15001O(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 31:
                    AbstractC3605a0.m15009W(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 32:
                    AbstractC3605a0.m15010X(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 33:
                    AbstractC3605a0.m15011Y(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 34:
                    AbstractC3605a0.m15012Z(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, false);
                    break;
                case 35:
                    AbstractC3605a0.m15000N(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 36:
                    AbstractC3605a0.m15004R(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 37:
                    AbstractC3605a0.m15007U(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 38:
                    AbstractC3605a0.m15018c0(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 39:
                    AbstractC3605a0.m15006T(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    AbstractC3605a0.m15003Q(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    AbstractC3605a0.m15002P(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 42:
                    AbstractC3605a0.m14998L(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 43:
                    AbstractC3605a0.m15016b0(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 44:
                    AbstractC3605a0.m15001O(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 45:
                    AbstractC3605a0.m15009W(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 46:
                    AbstractC3605a0.m15010X(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 47:
                    AbstractC3605a0.m15011Y(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 48:
                    AbstractC3605a0.m15012Z(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, true);
                    break;
                case 49:
                    AbstractC3605a0.m15005S(m14867Q(length), (List) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0, m14902s(length));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    m14895n0(interfaceC3627l0, iM14867Q, AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), length);
                    break;
                case 51:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15443e(iM14867Q, m14870T(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 52:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15428E(iM14867Q, m14871U(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 53:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15456p(iM14867Q, m14873W(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 54:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15454n(iM14867Q, m14873W(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 55:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15460t(iM14867Q, m14872V(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 56:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15447h(iM14867Q, m14873W(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 57:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15442d(iM14867Q, m14872V(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 58:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15457q(iM14867Q, m14869S(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 59:
                    if (m14854D(obj, iM14867Q, length)) {
                        m14897o0(iM14867Q, AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), interfaceC3627l0);
                    }
                    break;
                case 60:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15466z(iM14867Q, AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), m14902s(length));
                    }
                    break;
                case 61:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15463w(iM14867Q, (AbstractC3614f) AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 62:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15440b(iM14867Q, m14872V(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 63:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15431H(iM14867Q, m14872V(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 64:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15458r(iM14867Q, m14872V(obj, m14868R(iM14889k0)));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15464x(iM14867Q, m14873W(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 66:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15436M(iM14867Q, m14872V(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 67:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15427D(iM14867Q, m14873W(obj, m14868R(iM14889k0)));
                    }
                    break;
                case 68:
                    if (m14854D(obj, iM14867Q, length)) {
                        interfaceC3627l0.mo15438O(iM14867Q, AbstractC3621i0.m15386z(obj, m14868R(iM14889k0)), m14902s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f14108p.mo15511j(interfaceC3627l0, entry);
            entry = itM15528e.hasNext() ? (Map.Entry) itM15528e.next() : null;
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m14894n(Object obj, Object obj2, int i10) {
        int iM14889k0 = m14889k0(i10);
        long jM14868R = m14868R(iM14889k0);
        switch (m14887j0(iM14889k0)) {
            case 0:
                return m14886j(obj, obj2, i10) && Double.doubleToLongBits(AbstractC3621i0.m15381u(obj, jM14868R)) == Double.doubleToLongBits(AbstractC3621i0.m15381u(obj2, jM14868R));
            case 1:
                return m14886j(obj, obj2, i10) && Float.floatToIntBits(AbstractC3621i0.m15382v(obj, jM14868R)) == Float.floatToIntBits(AbstractC3621i0.m15382v(obj2, jM14868R));
            case 2:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15384x(obj, jM14868R) == AbstractC3621i0.m15384x(obj2, jM14868R);
            case 3:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15384x(obj, jM14868R) == AbstractC3621i0.m15384x(obj2, jM14868R);
            case 4:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15383w(obj, jM14868R) == AbstractC3621i0.m15383w(obj2, jM14868R);
            case 5:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15384x(obj, jM14868R) == AbstractC3621i0.m15384x(obj2, jM14868R);
            case 6:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15383w(obj, jM14868R) == AbstractC3621i0.m15383w(obj2, jM14868R);
            case 7:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15376p(obj, jM14868R) == AbstractC3621i0.m15376p(obj2, jM14868R);
            case 8:
                return m14886j(obj, obj2, i10) && AbstractC3605a0.m14994H(AbstractC3621i0.m15386z(obj, jM14868R), AbstractC3621i0.m15386z(obj2, jM14868R));
            case 9:
                return m14886j(obj, obj2, i10) && AbstractC3605a0.m14994H(AbstractC3621i0.m15386z(obj, jM14868R), AbstractC3621i0.m15386z(obj2, jM14868R));
            case 10:
                return m14886j(obj, obj2, i10) && AbstractC3605a0.m14994H(AbstractC3621i0.m15386z(obj, jM14868R), AbstractC3621i0.m15386z(obj2, jM14868R));
            case 11:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15383w(obj, jM14868R) == AbstractC3621i0.m15383w(obj2, jM14868R);
            case 12:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15383w(obj, jM14868R) == AbstractC3621i0.m15383w(obj2, jM14868R);
            case 13:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15383w(obj, jM14868R) == AbstractC3621i0.m15383w(obj2, jM14868R);
            case 14:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15384x(obj, jM14868R) == AbstractC3621i0.m15384x(obj2, jM14868R);
            case 15:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15383w(obj, jM14868R) == AbstractC3621i0.m15383w(obj2, jM14868R);
            case 16:
                return m14886j(obj, obj2, i10) && AbstractC3621i0.m15384x(obj, jM14868R) == AbstractC3621i0.m15384x(obj2, jM14868R);
            case 17:
                return m14886j(obj, obj2, i10) && AbstractC3605a0.m14994H(AbstractC3621i0.m15386z(obj, jM14868R), AbstractC3621i0.m15386z(obj2, jM14868R));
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
                return AbstractC3605a0.m14994H(AbstractC3621i0.m15386z(obj, jM14868R), AbstractC3621i0.m15386z(obj2, jM14868R));
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                return AbstractC3605a0.m14994H(AbstractC3621i0.m15386z(obj, jM14868R), AbstractC3621i0.m15386z(obj2, jM14868R));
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
                return m14853C(obj, obj2, i10) && AbstractC3605a0.m14994H(AbstractC3621i0.m15386z(obj, jM14868R), AbstractC3621i0.m15386z(obj2, jM14868R));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m14895n0(InterfaceC3627l0 interfaceC3627l0, int i10, Object obj, int i11) {
        if (obj != null) {
            interfaceC3627l0.mo15435L(i10, this.f14109q.mo14826c(m14901r(i11)), this.f14109q.mo14830g(obj));
        }
    }

    /* JADX INFO: renamed from: o */
    private Object m14896o(Object obj, int i10, Object obj2, AbstractC3615f0 abstractC3615f0, Object obj3) {
        m14867Q(i10);
        if (AbstractC3621i0.m15386z(obj, m14868R(m14889k0(i10))) == null) {
            return obj2;
        }
        m14900q(i10);
        return obj2;
    }

    /* JADX INFO: renamed from: o0 */
    private void m14897o0(int i10, Object obj, InterfaceC3627l0 interfaceC3627l0) {
        if (obj instanceof String) {
            interfaceC3627l0.mo15453m(i10, (String) obj);
        } else {
            interfaceC3627l0.mo15463w(i10, (AbstractC3614f) obj);
        }
    }

    /* JADX INFO: renamed from: p */
    private static float m14898p(Object obj, long j10) {
        return AbstractC3621i0.m15382v(obj, j10);
    }

    /* JADX INFO: renamed from: p0 */
    private void m14899p0(AbstractC3615f0 abstractC3615f0, Object obj, InterfaceC3627l0 interfaceC3627l0) {
        abstractC3615f0.mo15125t(abstractC3615f0.mo15113g(obj), interfaceC3627l0);
    }

    /* JADX INFO: renamed from: q */
    private AbstractC3636u.a m14900q(int i10) {
        AbstractC3267b.m12643a(this.f14094b[((i10 / 3) * 2) + 1]);
        return null;
    }

    /* JADX INFO: renamed from: r */
    private Object m14901r(int i10) {
        return this.f14094b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: s */
    private InterfaceC3602Y m14902s(int i10) {
        int i11 = (i10 / 3) * 2;
        InterfaceC3602Y interfaceC3602Y = (InterfaceC3602Y) this.f14094b[i11];
        if (interfaceC3602Y != null) {
            return interfaceC3602Y;
        }
        InterfaceC3602Y interfaceC3602YM14930c = C3598U.m14928a().m14930c((Class) this.f14094b[i11 + 1]);
        this.f14094b[i11] = interfaceC3602YM14930c;
        return interfaceC3602YM14930c;
    }

    /* JADX INFO: renamed from: t */
    private int m14903t(AbstractC3615f0 abstractC3615f0, Object obj) {
        return abstractC3615f0.mo15114h(abstractC3615f0.mo15113g(obj));
    }

    /* JADX INFO: renamed from: u */
    private static int m14904u(Object obj, long j10) {
        return AbstractC3621i0.m15383w(obj, j10);
    }

    /* JADX INFO: renamed from: v */
    private static boolean m14905v(int i10) {
        return (i10 & 536870912) != 0;
    }

    /* JADX INFO: renamed from: w */
    private boolean m14906w(Object obj, int i10) {
        boolean zEquals;
        int iM14875Y = m14875Y(i10);
        long j10 = 1048575 & iM14875Y;
        if (j10 != 1048575) {
            return ((1 << (iM14875Y >>> 20)) & AbstractC3621i0.m15383w(obj, j10)) != 0;
        }
        int iM14889k0 = m14889k0(i10);
        long jM14868R = m14868R(iM14889k0);
        switch (m14887j0(iM14889k0)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC3621i0.m15381u(obj, jM14868R)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC3621i0.m15382v(obj, jM14868R)) != 0;
            case 2:
                return AbstractC3621i0.m15384x(obj, jM14868R) != 0;
            case 3:
                return AbstractC3621i0.m15384x(obj, jM14868R) != 0;
            case 4:
                return AbstractC3621i0.m15383w(obj, jM14868R) != 0;
            case 5:
                return AbstractC3621i0.m15384x(obj, jM14868R) != 0;
            case 6:
                return AbstractC3621i0.m15383w(obj, jM14868R) != 0;
            case 7:
                return AbstractC3621i0.m15376p(obj, jM14868R);
            case 8:
                Object objM15386z = AbstractC3621i0.m15386z(obj, jM14868R);
                if (objM15386z instanceof String) {
                    zEquals = ((String) objM15386z).isEmpty();
                } else {
                    if (!(objM15386z instanceof AbstractC3614f)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC3614f.f14159b.equals(objM15386z);
                }
                break;
            case 9:
                return AbstractC3621i0.m15386z(obj, jM14868R) != null;
            case 10:
                zEquals = AbstractC3614f.f14159b.equals(AbstractC3621i0.m15386z(obj, jM14868R));
                break;
            case 11:
                return AbstractC3621i0.m15383w(obj, jM14868R) != 0;
            case 12:
                return AbstractC3621i0.m15383w(obj, jM14868R) != 0;
            case 13:
                return AbstractC3621i0.m15383w(obj, jM14868R) != 0;
            case 14:
                return AbstractC3621i0.m15384x(obj, jM14868R) != 0;
            case 15:
                return AbstractC3621i0.m15383w(obj, jM14868R) != 0;
            case 16:
                return AbstractC3621i0.m15384x(obj, jM14868R) != 0;
            case 17:
                return AbstractC3621i0.m15386z(obj, jM14868R) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* JADX INFO: renamed from: x */
    private boolean m14907x(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return m14906w(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m14908y(Object obj, int i10, InterfaceC3602Y interfaceC3602Y) {
        return interfaceC3602Y.mo14913d(AbstractC3621i0.m15386z(obj, m14868R(i10)));
    }

    /* JADX INFO: renamed from: z */
    private boolean m14909z(Object obj, int i10, int i11) {
        List list = (List) AbstractC3621i0.m15386z(obj, m14868R(i10));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC3602Y interfaceC3602YM14902s = m14902s(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!interfaceC3602YM14902s.mo14913d(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: a */
    public void mo14910a(Object obj, Object obj2) {
        m14890l(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f14093a.length; i10 += 3) {
            m14861K(obj, obj2, i10);
        }
        AbstractC3605a0.m14992F(this.f14107o, obj, obj2);
        if (this.f14098f) {
            AbstractC3605a0.m14990D(this.f14108p, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: b */
    public Object mo14911b() {
        return this.f14105m.mo14924a(this.f14097e);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: c */
    public void mo14912c(Object obj) {
        if (m14852B(obj)) {
            if (obj instanceof AbstractC3635t) {
                AbstractC3635t abstractC3635t = (AbstractC3635t) obj;
                abstractC3635t.m15563m();
                abstractC3635t.m15562l();
                abstractC3635t.m15556E();
            }
            int length = this.f14093a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM14889k0 = m14889k0(i10);
                long jM14868R = m14868R(iM14889k0);
                int iM14887j0 = m14887j0(iM14889k0);
                if (iM14887j0 != 9) {
                    if (iM14887j0 != 60 && iM14887j0 != 68) {
                        switch (iM14887j0) {
                            case 17:
                                if (m14906w(obj, i10)) {
                                    m14902s(i10).mo14912c(f14092s.getObject(obj, jM14868R));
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
                                this.f14106n.mo15604b(obj, jM14868R);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                Unsafe unsafe = f14092s;
                                Object object = unsafe.getObject(obj, jM14868R);
                                if (object != null) {
                                    unsafe.putObject(obj, jM14868R, this.f14109q.mo14825b(object));
                                }
                                break;
                        }
                    } else if (m14854D(obj, m14867Q(i10), i10)) {
                        m14902s(i10).mo14912c(f14092s.getObject(obj, jM14868R));
                    }
                } else if (m14906w(obj, i10)) {
                    m14902s(i10).mo14912c(f14092s.getObject(obj, jM14868R));
                }
            }
            this.f14107o.mo15116j(obj);
            if (this.f14098f) {
                this.f14108p.mo15507f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: d */
    public final boolean mo14913d(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f14103k) {
            int i15 = this.f14102j[i13];
            int iM14867Q = this.m14867Q(i15);
            int iM14889k0 = this.m14889k0(i15);
            int i16 = this.f14093a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f14092s.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            C3591M c3591m = this;
            Object obj2 = obj;
            if (m14855E(iM14889k0) && !c3591m.m14907x(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iM14887j0 = m14887j0(iM14889k0);
            if (iM14887j0 == 9 || iM14887j0 == 17) {
                if (c3591m.m14907x(obj2, i15, i10, i11, i18) && !m14908y(obj2, iM14889k0, c3591m.m14902s(i15))) {
                    return false;
                }
            } else if (iM14887j0 == 27) {
                if (!c3591m.m14909z(obj2, iM14889k0, i15)) {
                    return false;
                }
            } else if (iM14887j0 == 60 || iM14887j0 == 68) {
                if (c3591m.m14854D(obj2, iM14867Q, i15) && !m14908y(obj2, iM14889k0, c3591m.m14902s(i15))) {
                    return false;
                }
            } else if (iM14887j0 != 49) {
                if (iM14887j0 == 50 && !c3591m.m14851A(obj2, iM14889k0, i15)) {
                    return false;
                }
            } else if (!c3591m.m14909z(obj2, iM14889k0, i15)) {
                return false;
            }
            i13++;
            this = c3591m;
            obj = obj2;
            i12 = i10;
            i14 = i11;
        }
        C3591M c3591m2 = this;
        return !c3591m2.f14098f || c3591m2.f14108p.mo15504c(obj).m15532k();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: e */
    public boolean mo14914e(Object obj, Object obj2) {
        int length = this.f14093a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!m14894n(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f14107o.mo15113g(obj).equals(this.f14107o.mo15113g(obj2))) {
            return false;
        }
        if (this.f14098f) {
            return this.f14108p.mo15504c(obj).equals(this.f14108p.mo15504c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: f */
    public int mo14915f(Object obj) {
        int i10;
        int iM15585f;
        int length = this.f14093a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iM14889k0 = m14889k0(i12);
            int iM14867Q = m14867Q(i12);
            long jM14868R = m14868R(iM14889k0);
            int iHashCode = 37;
            switch (m14887j0(iM14889k0)) {
                case 0:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3636u.m15585f(Double.doubleToLongBits(AbstractC3621i0.m15381u(obj, jM14868R)));
                    i11 = i10 + iM15585f;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iM15585f = Float.floatToIntBits(AbstractC3621i0.m15382v(obj, jM14868R));
                    i11 = i10 + iM15585f;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3636u.m15585f(AbstractC3621i0.m15384x(obj, jM14868R));
                    i11 = i10 + iM15585f;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3636u.m15585f(AbstractC3621i0.m15384x(obj, jM14868R));
                    i11 = i10 + iM15585f;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15383w(obj, jM14868R);
                    i11 = i10 + iM15585f;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3636u.m15585f(AbstractC3621i0.m15384x(obj, jM14868R));
                    i11 = i10 + iM15585f;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15383w(obj, jM14868R);
                    i11 = i10 + iM15585f;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3636u.m15582c(AbstractC3621i0.m15376p(obj, jM14868R));
                    i11 = i10 + iM15585f;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iM15585f = ((String) AbstractC3621i0.m15386z(obj, jM14868R)).hashCode();
                    i11 = i10 + iM15585f;
                    break;
                case 9:
                    Object objM15386z = AbstractC3621i0.m15386z(obj, jM14868R);
                    if (objM15386z != null) {
                        iHashCode = objM15386z.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15386z(obj, jM14868R).hashCode();
                    i11 = i10 + iM15585f;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15383w(obj, jM14868R);
                    i11 = i10 + iM15585f;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15383w(obj, jM14868R);
                    i11 = i10 + iM15585f;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15383w(obj, jM14868R);
                    i11 = i10 + iM15585f;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3636u.m15585f(AbstractC3621i0.m15384x(obj, jM14868R));
                    i11 = i10 + iM15585f;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15383w(obj, jM14868R);
                    i11 = i10 + iM15585f;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3636u.m15585f(AbstractC3621i0.m15384x(obj, jM14868R));
                    i11 = i10 + iM15585f;
                    break;
                case 17:
                    Object objM15386z2 = AbstractC3621i0.m15386z(obj, jM14868R);
                    if (objM15386z2 != null) {
                        iHashCode = objM15386z2.hashCode();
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
                    iM15585f = AbstractC3621i0.m15386z(obj, jM14868R).hashCode();
                    i11 = i10 + iM15585f;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    i10 = i11 * 53;
                    iM15585f = AbstractC3621i0.m15386z(obj, jM14868R).hashCode();
                    i11 = i10 + iM15585f;
                    break;
                case 51:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3636u.m15585f(Double.doubleToLongBits(m14870T(obj, jM14868R)));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 52:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = Float.floatToIntBits(m14871U(obj, jM14868R));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 53:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3636u.m15585f(m14873W(obj, jM14868R));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 54:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3636u.m15585f(m14873W(obj, jM14868R));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 55:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = m14872V(obj, jM14868R);
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 56:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3636u.m15585f(m14873W(obj, jM14868R));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 57:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = m14872V(obj, jM14868R);
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 58:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3636u.m15582c(m14869S(obj, jM14868R));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 59:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = ((String) AbstractC3621i0.m15386z(obj, jM14868R)).hashCode();
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 60:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3621i0.m15386z(obj, jM14868R).hashCode();
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 61:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3621i0.m15386z(obj, jM14868R).hashCode();
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 62:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = m14872V(obj, jM14868R);
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 63:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = m14872V(obj, jM14868R);
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 64:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = m14872V(obj, jM14868R);
                        i11 = i10 + iM15585f;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3636u.m15585f(m14873W(obj, jM14868R));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 66:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = m14872V(obj, jM14868R);
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 67:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3636u.m15585f(m14873W(obj, jM14868R));
                        i11 = i10 + iM15585f;
                    }
                    break;
                case 68:
                    if (m14854D(obj, iM14867Q, i12)) {
                        i10 = i11 * 53;
                        iM15585f = AbstractC3621i0.m15386z(obj, jM14868R).hashCode();
                        i11 = i10 + iM15585f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f14107o.mo15113g(obj).hashCode();
        return this.f14098f ? (iHashCode2 * 53) + this.f14108p.mo15504c(obj).hashCode() : iHashCode2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: g */
    public void mo14916g(Object obj, InterfaceC3601X interfaceC3601X, C3628m c3628m) throws Throwable {
        c3628m.getClass();
        m14890l(obj);
        m14857G(this.f14107o, this.f14108p, obj, interfaceC3601X, c3628m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: h */
    public void mo14917h(Object obj, InterfaceC3627l0 interfaceC3627l0) {
        if (interfaceC3627l0.mo15449i() == InterfaceC3627l0.a.DESCENDING) {
            m14893m0(obj, interfaceC3627l0);
        } else {
            m14891l0(obj, interfaceC3627l0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
  0x0552: PHI (r0v5 androidx.datastore.preferences.protobuf.M) = 
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v27 androidx.datastore.preferences.protobuf.M)
  (r0v33 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
  (r0v1 androidx.datastore.preferences.protobuf.M)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0552: PHI (r1v2 java.lang.Object) = 
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v3 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3602Y
    /* JADX INFO: renamed from: i */
    public int mo14918i(Object obj) {
        int i10;
        int iM15266h;
        int iM15274p;
        int iM15281w;
        int iM15024i;
        int iM15252O;
        int iM15254Q;
        C3591M c3591m = this;
        Object obj2 = obj;
        Unsafe unsafe = f14092s;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (i12 < c3591m.f14093a.length) {
            int iM14889k0 = c3591m.m14889k0(i12);
            int iM14887j0 = m14887j0(iM14889k0);
            int iM14867Q = c3591m.m14867Q(i12);
            int i16 = c3591m.f14093a[i12 + 2];
            int i17 = i16 & i11;
            if (iM14887j0 <= 17) {
                if (i17 != i15) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(obj2, i17);
                    i15 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = i14;
            long jM14868R = m14868R(iM14889k0);
            if (iM14887j0 < EnumC3633r.f14313U.m15540a() || iM14887j0 > EnumC3633r.f14327h0.m15540a()) {
                i17 = 0;
            }
            switch (iM14887j0) {
                case 0:
                    if (!c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15266h(iM14867Q, 0.0d);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 1:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15274p = AbstractC3620i.m15274p(iM14867Q, 0.0f);
                        i14 = i18 + iM15274p;
                        c3591m = this;
                        obj2 = obj;
                    }
                    c3591m = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 2:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15281w(iM14867Q, unsafe.getLong(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 3:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15255R(iM14867Q, unsafe.getLong(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 4:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15279u(iM14867Q, unsafe.getInt(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 5:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15274p = AbstractC3620i.m15272n(iM14867Q, 0L);
                        i14 = i18 + iM15274p;
                        c3591m = this;
                        obj2 = obj;
                    }
                    c3591m = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 6:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15274p = AbstractC3620i.m15270l(iM14867Q, 0);
                        i14 = i18 + iM15274p;
                        c3591m = this;
                        obj2 = obj;
                    }
                    c3591m = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 7:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15274p = AbstractC3620i.m15261c(iM14867Q, true);
                        i14 = i18 + iM15274p;
                        c3591m = this;
                        obj2 = obj;
                    }
                    c3591m = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 8:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        Object object = unsafe.getObject(obj2, jM14868R);
                        iM15281w = object instanceof AbstractC3614f ? AbstractC3620i.m15264f(iM14867Q, (AbstractC3614f) object) : AbstractC3620i.m15250M(iM14867Q, (String) object);
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 9:
                    if (!c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3605a0.m15030o(iM14867Q, unsafe.getObject(obj2, jM14868R), c3591m.m14902s(i12));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 10:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15264f(iM14867Q, (AbstractC3614f) unsafe.getObject(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 11:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15253P(iM14867Q, unsafe.getInt(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 12:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15268j(iM14867Q, unsafe.getInt(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 13:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15274p = AbstractC3620i.m15242E(iM14867Q, 0);
                        i14 = i18 + iM15274p;
                        c3591m = this;
                        obj2 = obj;
                    }
                    c3591m = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 14:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15274p = AbstractC3620i.m15244G(iM14867Q, 0L);
                        i14 = i18 + iM15274p;
                        c3591m = this;
                        obj2 = obj;
                    }
                    c3591m = this;
                    obj2 = obj;
                    i14 = i18;
                    break;
                case 15:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15246I(iM14867Q, unsafe.getInt(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 16:
                    if (c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        iM15281w = AbstractC3620i.m15248K(iM14867Q, unsafe.getLong(obj2, jM14868R));
                        i14 = i18 + iM15281w;
                        c3591m = this;
                    }
                    c3591m = this;
                    i14 = i18;
                    break;
                case 17:
                    if (!c3591m.m14907x(obj2, i12, i15, i13, i10)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15276r(iM14867Q, (InterfaceC3588J) unsafe.getObject(obj2, jM14868R), c3591m.m14902s(i12));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    iM15266h = AbstractC3605a0.m15023h(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 19:
                    iM15266h = AbstractC3605a0.m15021f(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 20:
                    iM15266h = AbstractC3605a0.m15028m(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    iM15266h = AbstractC3605a0.m15039x(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 22:
                    iM15266h = AbstractC3605a0.m15026k(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    iM15266h = AbstractC3605a0.m15023h(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    iM15266h = AbstractC3605a0.m15021f(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 25:
                    iM15266h = AbstractC3605a0.m15013a(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 26:
                    iM15266h = AbstractC3605a0.m15036u(iM14867Q, (List) unsafe.getObject(obj2, jM14868R));
                    i14 = i18 + iM15266h;
                    break;
                case 27:
                    iM15266h = AbstractC3605a0.m15031p(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), c3591m.m14902s(i12));
                    i14 = i18 + iM15266h;
                    break;
                case 28:
                    iM15266h = AbstractC3605a0.m15017c(iM14867Q, (List) unsafe.getObject(obj2, jM14868R));
                    i14 = i18 + iM15266h;
                    break;
                case 29:
                    iM15266h = AbstractC3605a0.m15037v(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 30:
                    iM15266h = AbstractC3605a0.m15019d(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 31:
                    iM15266h = AbstractC3605a0.m15021f(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 32:
                    iM15266h = AbstractC3605a0.m15023h(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 33:
                    iM15266h = AbstractC3605a0.m15032q(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 34:
                    iM15266h = AbstractC3605a0.m15034s(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), false);
                    i14 = i18 + iM15266h;
                    break;
                case 35:
                    iM15024i = AbstractC3605a0.m15024i((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 36:
                    iM15024i = AbstractC3605a0.m15022g((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 37:
                    iM15024i = AbstractC3605a0.m15029n((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 38:
                    iM15024i = AbstractC3605a0.m15040y((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 39:
                    iM15024i = AbstractC3605a0.m15027l((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    iM15024i = AbstractC3605a0.m15024i((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM15024i = AbstractC3605a0.m15022g((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 42:
                    iM15024i = AbstractC3605a0.m15015b((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 43:
                    iM15024i = AbstractC3605a0.m15038w((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 44:
                    iM15024i = AbstractC3605a0.m15020e((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 45:
                    iM15024i = AbstractC3605a0.m15022g((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 46:
                    iM15024i = AbstractC3605a0.m15024i((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 47:
                    iM15024i = AbstractC3605a0.m15033r((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 48:
                    iM15024i = AbstractC3605a0.m15035t((List) unsafe.getObject(obj2, jM14868R));
                    if (iM15024i <= 0) {
                        i14 = i18;
                    } else {
                        if (c3591m.f14101i) {
                            unsafe.putInt(obj2, i17, iM15024i);
                        }
                        iM15252O = AbstractC3620i.m15252O(iM14867Q);
                        iM15254Q = AbstractC3620i.m15254Q(iM15024i);
                        i14 = i18 + iM15252O + iM15254Q + iM15024i;
                    }
                    break;
                case 49:
                    iM15266h = AbstractC3605a0.m15025j(iM14867Q, (List) unsafe.getObject(obj2, jM14868R), c3591m.m14902s(i12));
                    i14 = i18 + iM15266h;
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    iM15266h = c3591m.f14109q.mo14831h(iM14867Q, unsafe.getObject(obj2, jM14868R), c3591m.m14901r(i12));
                    i14 = i18 + iM15266h;
                    break;
                case 51:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15266h(iM14867Q, 0.0d);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 52:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15274p(iM14867Q, 0.0f);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 53:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15281w(iM14867Q, m14873W(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 54:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15255R(iM14867Q, m14873W(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 55:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15279u(iM14867Q, m14872V(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 56:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15272n(iM14867Q, 0L);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 57:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15270l(iM14867Q, 0);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 58:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15261c(iM14867Q, true);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 59:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jM14868R);
                        iM15266h = object2 instanceof AbstractC3614f ? AbstractC3620i.m15264f(iM14867Q, (AbstractC3614f) object2) : AbstractC3620i.m15250M(iM14867Q, (String) object2);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 60:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3605a0.m15030o(iM14867Q, unsafe.getObject(obj2, jM14868R), c3591m.m14902s(i12));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 61:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15264f(iM14867Q, (AbstractC3614f) unsafe.getObject(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 62:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15253P(iM14867Q, m14872V(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 63:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15268j(iM14867Q, m14872V(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 64:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15242E(iM14867Q, 0);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15244G(iM14867Q, 0L);
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 66:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15246I(iM14867Q, m14872V(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 67:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15248K(iM14867Q, m14873W(obj2, jM14868R));
                        i14 = i18 + iM15266h;
                    }
                    break;
                case 68:
                    if (!c3591m.m14854D(obj2, iM14867Q, i12)) {
                        i14 = i18;
                    } else {
                        iM15266h = AbstractC3620i.m15276r(iM14867Q, (InterfaceC3588J) unsafe.getObject(obj2, jM14868R), c3591m.m14902s(i12));
                        i14 = i18 + iM15266h;
                    }
                    break;
                default:
                    i14 = i18;
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
        int iM14903t = i14 + c3591m.m14903t(c3591m.f14107o, obj2);
        return c3591m.f14098f ? iM14903t + c3591m.f14108p.mo15504c(obj2).m15530h() : iM14903t;
    }
}
