package p215Ra;

import java.lang.reflect.Array;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ra.h */
/* JADX INFO: loaded from: classes.dex */
public class C2233h extends AbstractC2230e {

    /* JADX INFO: renamed from: d */
    short[][][] f7520d;

    /* JADX INFO: renamed from: e */
    byte[] f7521e;

    /* JADX INFO: renamed from: f */
    short[][][] f7522f;

    /* JADX INFO: renamed from: i */
    short[][][] f7523i;

    /* JADX INFO: renamed from: n */
    short[][][] f7524n;

    /* JADX INFO: renamed from: o */
    short[][][] f7525o;

    /* JADX INFO: renamed from: p */
    short[][][] f7526p;

    public C2233h(C2231f c2231f, byte[] bArr) {
        super(false, c2231f);
        int iM8568d = c2231f.m8568d();
        int iM8569e = c2231f.m8569e();
        EnumC2235j enumC2235jM8573i = m8564b().m8573i();
        EnumC2235j enumC2235j = EnumC2235j.CLASSIC;
        Class cls = Short.TYPE;
        if (enumC2235jM8573i != enumC2235j) {
            this.f7521e = AbstractC9170a.m39379m(bArr, 0, c2231f.m8566b());
            this.f7522f = (short[][][]) Array.newInstance((Class<?>) cls, c2231f.m8570f(), c2231f.m8572h(), c2231f.m8571g());
            this.f7523i = (short[][][]) Array.newInstance((Class<?>) cls, c2231f.m8570f(), c2231f.m8570f(), c2231f.m8570f());
            this.f7524n = (short[][][]) Array.newInstance((Class<?>) cls, c2231f.m8570f(), c2231f.m8570f(), c2231f.m8571g());
            this.f7525o = (short[][][]) Array.newInstance((Class<?>) cls, c2231f.m8570f(), c2231f.m8571g(), c2231f.m8571g());
            this.f7526p = (short[][][]) Array.newInstance((Class<?>) cls, c2231f.m8571g(), c2231f.m8571g(), c2231f.m8571g());
            int iM8566b = c2231f.m8566b();
            int iM8583i = iM8566b + AbstractC2234i.m8583i(this.f7522f, bArr, iM8566b, false);
            int iM8583i2 = iM8583i + AbstractC2234i.m8583i(this.f7523i, bArr, iM8583i, true);
            int iM8583i3 = iM8583i2 + AbstractC2234i.m8583i(this.f7524n, bArr, iM8583i2, false);
            int iM8583i4 = iM8583i3 + AbstractC2234i.m8583i(this.f7525o, bArr, iM8583i3, true);
            if (iM8583i4 + AbstractC2234i.m8583i(this.f7526p, bArr, iM8583i4, true) != bArr.length) {
                throw new IllegalArgumentException("unparsed data in key encoding");
            }
            return;
        }
        this.f7520d = (short[][][]) Array.newInstance((Class<?>) cls, iM8568d, iM8569e, iM8569e);
        int i10 = 0;
        for (int i11 = 0; i11 < iM8569e; i11++) {
            for (int i12 = 0; i12 < iM8569e; i12++) {
                for (int i13 = 0; i13 < iM8568d; i13++) {
                    short[][][] sArr = this.f7520d;
                    if (i11 > i12) {
                        sArr[i13][i11][i12] = 0;
                    } else {
                        sArr[i13][i11][i12] = (short) (bArr[i10] & 255);
                        i10++;
                    }
                }
            }
        }
    }

    public byte[] getEncoded() {
        return m8564b().m8573i() != EnumC2235j.CLASSIC ? AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(this.f7521e, AbstractC2234i.m8580f(this.f7522f, false)), AbstractC2234i.m8580f(this.f7523i, true)), AbstractC2234i.m8580f(this.f7524n, false)), AbstractC2234i.m8580f(this.f7525o, true)), AbstractC2234i.m8580f(this.f7526p, true)) : AbstractC2234i.m8580f(this.f7520d, true);
    }
}
