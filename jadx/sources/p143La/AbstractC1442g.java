package p143La;

/* JADX INFO: renamed from: La.g */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1442g {
    /* JADX INFO: renamed from: a */
    static byte[] m5317a(C1444i c1444i, C1436a c1436a) {
        byte[] bArr = new byte[c1436a.m5303d() - 32];
        for (int i10 = 0; i10 < c1436a.m5305f(); i10++) {
            System.arraycopy(c1444i.m5344c(i10).m5335n(), 0, bArr, i10 * 320, 320);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    static byte[][] m5318b(byte[] bArr, byte[] bArr2, byte[] bArr3, C1444i c1444i, C1445j c1445j, C1444i c1444i2, C1436a c1436a) {
        byte[][] bArr4 = new byte[6][];
        bArr4[0] = bArr;
        bArr4[1] = bArr3;
        bArr4[2] = bArr2;
        bArr4[3] = new byte[c1436a.m5306g() * c1436a.m5307h()];
        for (int i10 = 0; i10 < c1436a.m5306g(); i10++) {
            c1445j.m5350b(i10).m5330i(bArr4[3], c1436a.m5307h() * i10);
        }
        bArr4[4] = new byte[c1436a.m5305f() * c1436a.m5307h()];
        for (int i11 = 0; i11 < c1436a.m5305f(); i11++) {
            c1444i2.m5344c(i11).m5330i(bArr4[4], c1436a.m5307h() * i11);
        }
        bArr4[5] = new byte[c1436a.m5305f() * 416];
        for (int i12 = 0; i12 < c1436a.m5305f(); i12++) {
            c1444i.m5344c(i12).m5333l(bArr4[5], i12 * 416);
        }
        return bArr4;
    }

    /* JADX INFO: renamed from: c */
    static void m5319c(C1444i c1444i, C1445j c1445j, C1444i c1444i2, byte[] bArr, byte[] bArr2, byte[] bArr3, C1436a c1436a) {
        for (int i10 = 0; i10 < c1436a.m5306g(); i10++) {
            c1445j.m5350b(i10).m5331j(bArr2, c1436a.m5307h() * i10);
        }
        for (int i11 = 0; i11 < c1436a.m5305f(); i11++) {
            c1444i2.m5344c(i11).m5331j(bArr3, c1436a.m5307h() * i11);
        }
        for (int i12 = 0; i12 < c1436a.m5305f(); i12++) {
            c1444i.m5344c(i12).m5334m(bArr, i12 * 416);
        }
    }
}
