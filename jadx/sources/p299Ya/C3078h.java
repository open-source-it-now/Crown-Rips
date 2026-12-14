package p299Ya;

import la.InterfaceC8232j;
import la.InterfaceC8239q;
import p387fa.C6611t;

/* JADX INFO: renamed from: Ya.h */
/* JADX INFO: loaded from: classes.dex */
final class C3078h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8232j f11001a;

    /* JADX INFO: renamed from: b */
    private final int f11002b;

    protected C3078h(C6611t c6611t, int i10) {
        if (c6611t == null) {
            throw new NullPointerException("digest == null");
        }
        this.f11001a = AbstractC3076f.m11934a(c6611t);
        this.f11002b = i10;
    }

    /* JADX INFO: renamed from: d */
    private byte[] m11947d(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bArrM11905q = AbstractC3070A.m11905q(i10, this.f11002b);
        this.f11001a.update(bArrM11905q, 0, bArrM11905q.length);
        this.f11001a.update(bArr, 0, bArr.length);
        this.f11001a.update(bArr2, 0, bArr2.length);
        int i11 = this.f11002b;
        byte[] bArr3 = new byte[i11];
        InterfaceC8232j interfaceC8232j = this.f11001a;
        if (interfaceC8232j instanceof InterfaceC8239q) {
            ((InterfaceC8239q) interfaceC8232j).mo35283c(bArr3, 0, i11);
            return bArr3;
        }
        interfaceC8232j.mo4273a(bArr3, 0);
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    protected byte[] m11948a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f11002b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10) {
            return m11947d(0, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    /* JADX INFO: renamed from: b */
    protected byte[] m11949b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f11002b;
        if (length != i10) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i10 * 2) {
            return m11947d(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    /* JADX INFO: renamed from: c */
    protected byte[] m11950c(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f11002b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return m11947d(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }
}
