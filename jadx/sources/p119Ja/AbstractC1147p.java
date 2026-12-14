package p119Ja;

import la.InterfaceC8232j;

/* JADX INFO: renamed from: Ja.p */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1147p {
    /* JADX INFO: renamed from: a */
    static void m4340a(byte[] bArr, InterfaceC8232j interfaceC8232j) {
        interfaceC8232j.update(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: b */
    static void m4341b(short s10, InterfaceC8232j interfaceC8232j) {
        interfaceC8232j.mo4274b((byte) (s10 >>> 8));
        interfaceC8232j.mo4274b((byte) s10);
    }

    /* JADX INFO: renamed from: c */
    static void m4342c(int i10, InterfaceC8232j interfaceC8232j) {
        interfaceC8232j.mo4274b((byte) (i10 >>> 24));
        interfaceC8232j.mo4274b((byte) (i10 >>> 16));
        interfaceC8232j.mo4274b((byte) (i10 >>> 8));
        interfaceC8232j.mo4274b((byte) i10);
    }
}
