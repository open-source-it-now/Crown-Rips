package p215Ra;

import java.lang.reflect.Array;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ra.g */
/* JADX INFO: loaded from: classes.dex */
public class C2232g extends AbstractC2230e {

    /* JADX INFO: renamed from: d */
    final byte[] f7506d;

    /* JADX INFO: renamed from: e */
    final short[][] f7507e;

    /* JADX INFO: renamed from: f */
    final short[][] f7508f;

    /* JADX INFO: renamed from: i */
    final short[][] f7509i;

    /* JADX INFO: renamed from: n */
    final short[][] f7510n;

    /* JADX INFO: renamed from: o */
    final short[][][] f7511o;

    /* JADX INFO: renamed from: p */
    final short[][][] f7512p;

    /* JADX INFO: renamed from: q */
    final short[][][] f7513q;

    /* JADX INFO: renamed from: r */
    final short[][][] f7514r;

    /* JADX INFO: renamed from: s */
    final short[][][] f7515s;

    /* JADX INFO: renamed from: t */
    final short[][][] f7516t;

    /* JADX INFO: renamed from: u */
    final short[][][] f7517u;

    /* JADX INFO: renamed from: v */
    private final byte[] f7518v;

    /* JADX INFO: renamed from: w */
    private byte[] f7519w;

    public C2232g(C2231f c2231f, byte[] bArr) {
        super(true, c2231f);
        if (c2231f.m8573i() == EnumC2235j.COMPRESSED) {
            byte[] bArrM39379m = AbstractC9170a.m39379m(bArr, 0, c2231f.m8566b());
            this.f7518v = bArrM39379m;
            byte[] bArrM39379m2 = AbstractC9170a.m39379m(bArr, c2231f.m8566b(), c2231f.m8566b() + c2231f.m8567c());
            this.f7506d = bArrM39379m2;
            C2232g c2232gM8563d = new C2229d(c2231f, bArrM39379m, bArrM39379m2).m8563d();
            this.f7519w = c2232gM8563d.f7519w;
            this.f7507e = c2232gM8563d.f7507e;
            this.f7508f = c2232gM8563d.f7508f;
            this.f7509i = c2232gM8563d.f7509i;
            this.f7510n = c2232gM8563d.f7510n;
            this.f7511o = c2232gM8563d.f7511o;
            this.f7512p = c2232gM8563d.f7512p;
            this.f7513q = c2232gM8563d.f7513q;
            this.f7514r = c2232gM8563d.f7514r;
            this.f7515s = c2232gM8563d.f7515s;
            this.f7516t = c2232gM8563d.f7516t;
            this.f7517u = c2232gM8563d.f7517u;
            return;
        }
        int iM8572h = c2231f.m8572h();
        int iM8570f = c2231f.m8570f();
        int iM8571g = c2231f.m8571g();
        Class cls = Short.TYPE;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) cls, iM8570f, iM8571g);
        this.f7507e = sArr;
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, iM8572h, iM8570f);
        this.f7508f = sArr2;
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) cls, iM8572h, iM8571g);
        this.f7510n = sArr3;
        short[][] sArr4 = (short[][]) Array.newInstance((Class<?>) cls, iM8570f, iM8571g);
        this.f7509i = sArr4;
        short[][][] sArr5 = (short[][][]) Array.newInstance((Class<?>) cls, iM8570f, iM8572h, iM8572h);
        this.f7511o = sArr5;
        short[][][] sArr6 = (short[][][]) Array.newInstance((Class<?>) cls, iM8570f, iM8572h, iM8570f);
        this.f7512p = sArr6;
        short[][][] sArr7 = (short[][][]) Array.newInstance((Class<?>) cls, iM8571g, iM8572h, iM8572h);
        this.f7513q = sArr7;
        short[][][] sArr8 = (short[][][]) Array.newInstance((Class<?>) cls, iM8571g, iM8572h, iM8570f);
        this.f7514r = sArr8;
        short[][][] sArr9 = (short[][][]) Array.newInstance((Class<?>) cls, iM8571g, iM8572h, iM8571g);
        this.f7515s = sArr9;
        short[][][] sArr10 = (short[][][]) Array.newInstance((Class<?>) cls, iM8571g, iM8570f, iM8570f);
        this.f7516t = sArr10;
        short[][][] sArr11 = (short[][][]) Array.newInstance((Class<?>) cls, iM8571g, iM8570f, iM8571g);
        this.f7517u = sArr11;
        this.f7518v = null;
        byte[] bArrM39379m3 = AbstractC9170a.m39379m(bArr, 0, c2231f.m8567c());
        this.f7506d = bArrM39379m3;
        int length = bArrM39379m3.length;
        int iM8582h = length + AbstractC2234i.m8582h(sArr, bArr, length);
        int iM8582h2 = iM8582h + AbstractC2234i.m8582h(sArr2, bArr, iM8582h);
        int iM8582h3 = iM8582h2 + AbstractC2234i.m8582h(sArr3, bArr, iM8582h2);
        int iM8582h4 = iM8582h3 + AbstractC2234i.m8582h(sArr4, bArr, iM8582h3);
        int iM8583i = iM8582h4 + AbstractC2234i.m8583i(sArr5, bArr, iM8582h4, true);
        int iM8583i2 = iM8583i + AbstractC2234i.m8583i(sArr6, bArr, iM8583i, false);
        int iM8583i3 = iM8583i2 + AbstractC2234i.m8583i(sArr7, bArr, iM8583i2, true);
        int iM8583i4 = iM8583i3 + AbstractC2234i.m8583i(sArr8, bArr, iM8583i3, false);
        int iM8583i5 = iM8583i4 + AbstractC2234i.m8583i(sArr9, bArr, iM8583i4, false);
        int iM8583i6 = iM8583i5 + AbstractC2234i.m8583i(sArr10, bArr, iM8583i5, true);
        this.f7519w = AbstractC9170a.m39379m(bArr, iM8583i6 + AbstractC2234i.m8583i(sArr11, bArr, iM8583i6, false), bArr.length);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m8574c() {
        return m8564b().m8573i() == EnumC2235j.COMPRESSED ? AbstractC9170a.m39374h(this.f7518v, this.f7506d) : AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(AbstractC9170a.m39374h(this.f7506d, AbstractC2234i.m8579e(this.f7507e)), AbstractC2234i.m8579e(this.f7508f)), AbstractC2234i.m8579e(this.f7510n)), AbstractC2234i.m8579e(this.f7509i)), AbstractC2234i.m8580f(this.f7511o, true)), AbstractC2234i.m8580f(this.f7512p, false)), AbstractC2234i.m8580f(this.f7513q, true)), AbstractC2234i.m8580f(this.f7514r, false)), AbstractC2234i.m8580f(this.f7515s, false)), AbstractC2234i.m8580f(this.f7516t, true)), AbstractC2234i.m8580f(this.f7517u, false));
    }

    public byte[] getEncoded() {
        return m8564b().m8573i() == EnumC2235j.COMPRESSED ? AbstractC9170a.m39374h(this.f7518v, this.f7506d) : AbstractC9170a.m39374h(m8574c(), this.f7519w);
    }

    C2232g(C2231f c2231f, byte[] bArr, short[][] sArr, short[][] sArr2, short[][] sArr3, short[][] sArr4, short[][][] sArr5, short[][][] sArr6, short[][][] sArr7, short[][][] sArr8, short[][][] sArr9, short[][][] sArr10, short[][][] sArr11, byte[] bArr2) {
        super(true, c2231f);
        this.f7518v = null;
        this.f7519w = bArr2;
        this.f7506d = (byte[]) bArr.clone();
        this.f7507e = AbstractC2234i.m8575a(sArr);
        this.f7508f = AbstractC2234i.m8575a(sArr2);
        this.f7509i = AbstractC2234i.m8575a(sArr3);
        this.f7510n = AbstractC2234i.m8575a(sArr4);
        this.f7511o = AbstractC2234i.m8576b(sArr5);
        this.f7512p = AbstractC2234i.m8576b(sArr6);
        this.f7513q = AbstractC2234i.m8576b(sArr7);
        this.f7514r = AbstractC2234i.m8576b(sArr8);
        this.f7515s = AbstractC2234i.m8576b(sArr9);
        this.f7516t = AbstractC2234i.m8576b(sArr10);
        this.f7517u = AbstractC2234i.m8576b(sArr11);
    }
}
