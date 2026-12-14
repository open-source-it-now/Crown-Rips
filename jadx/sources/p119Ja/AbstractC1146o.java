package p119Ja;

import com.facebook.imageutils.JfifUtil;
import la.InterfaceC8232j;
import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: Ja.o */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1146o {
    /* JADX INFO: renamed from: a */
    public static int m4336a(byte[] bArr, int i10, C1136e c1136e) {
        int iM4297h = (1 << c1136e.m4297h()) - 1;
        int iM4337b = 0;
        for (int i11 = 0; i11 < (i10 * 8) / c1136e.m4297h(); i11++) {
            iM4337b = (iM4337b + iM4297h) - m4337b(bArr, i11, c1136e.m4297h());
        }
        return iM4337b << c1136e.m4293c();
    }

    /* JADX INFO: renamed from: b */
    public static int m4337b(byte[] bArr, int i10, int i11) {
        int i12 = (i10 * i11) / 8;
        return (bArr[i12] >>> (((~i10) & ((8 / i11) - 1)) * i11)) & ((1 << i11) - 1);
    }

    /* JADX INFO: renamed from: c */
    public static C1138g m4338c(C1137f c1137f, byte[] bArr, byte[] bArr2) {
        C1136e c1136eM4300c = c1137f.m4300c();
        int iM4294d = c1136eM4300c.m4294d();
        int iM4295e = c1136eM4300c.m4295e();
        int iM4297h = c1136eM4300c.m4297h();
        byte[] bArr3 = new byte[iM4295e * iM4294d];
        InterfaceC8232j interfaceC8232jM4271c = AbstractC1133b.m4271c(c1136eM4300c);
        C1148q c1148qM4298a = c1137f.m4298a();
        int iM4336a = m4336a(bArr, iM4294d, c1136eM4300c);
        bArr[iM4294d] = (byte) ((iM4336a >>> 8) & JfifUtil.MARKER_FIRST_BYTE);
        bArr[iM4294d + 1] = (byte) iM4336a;
        int i10 = iM4294d + 23;
        byte[] bArrM4261b = C1132a.m4259f().m4263d(c1137f.m4299b()).m4267i(c1137f.m4301d()).m4265g(0, i10).m4261b();
        c1148qM4298a.m4346d(0);
        int i11 = 0;
        while (i11 < iM4295e) {
            AbstractC9176g.m39404k((short) i11, bArrM4261b, 20);
            c1148qM4298a.m4344b(bArrM4261b, i11 < iM4295e + (-1), 23);
            int iM4337b = m4337b(bArr, i11, iM4297h);
            for (int i12 = 0; i12 < iM4337b; i12++) {
                bArrM4261b[22] = (byte) i12;
                interfaceC8232jM4271c.update(bArrM4261b, 0, i10);
                interfaceC8232jM4271c.mo4273a(bArrM4261b, 23);
            }
            System.arraycopy(bArrM4261b, 23, bArr3, iM4294d * i11, iM4294d);
            i11++;
        }
        return new C1138g(c1136eM4300c, bArr2, bArr3);
    }

    /* JADX INFO: renamed from: d */
    static byte[] m4339d(C1136e c1136e, byte[] bArr, int i10, byte[] bArr2) {
        InterfaceC8232j interfaceC8232jM4271c = AbstractC1133b.m4271c(c1136e);
        byte[] bArrM4261b = C1132a.m4259f().m4263d(bArr).m4267i(i10).m4266h(-32640).m4265g(0, 22).m4261b();
        interfaceC8232jM4271c.update(bArrM4261b, 0, bArrM4261b.length);
        InterfaceC8232j interfaceC8232jM4271c2 = AbstractC1133b.m4271c(c1136e);
        byte[] bArrM4261b2 = C1132a.m4259f().m4263d(bArr).m4267i(i10).m4265g(0, interfaceC8232jM4271c2.mo4276e() + 23).m4261b();
        C1148q c1148q = new C1148q(bArr, bArr2, AbstractC1133b.m4271c(c1136e));
        c1148q.m4347e(i10);
        c1148q.m4346d(0);
        int iM4295e = c1136e.m4295e();
        int iM4294d = c1136e.m4294d();
        int iM4297h = (1 << c1136e.m4297h()) - 1;
        int i11 = 0;
        while (i11 < iM4295e) {
            c1148q.m4344b(bArrM4261b2, i11 < iM4295e + (-1), 23);
            AbstractC9176g.m39404k((short) i11, bArrM4261b2, 20);
            for (int i12 = 0; i12 < iM4297h; i12++) {
                bArrM4261b2[22] = (byte) i12;
                interfaceC8232jM4271c2.update(bArrM4261b2, 0, bArrM4261b2.length);
                interfaceC8232jM4271c2.mo4273a(bArrM4261b2, 23);
            }
            interfaceC8232jM4271c.update(bArrM4261b2, 23, iM4294d);
            i11++;
        }
        byte[] bArr3 = new byte[interfaceC8232jM4271c.mo4276e()];
        interfaceC8232jM4271c.mo4273a(bArr3, 0);
        return bArr3;
    }
}
