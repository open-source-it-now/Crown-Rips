package p587vb;

import java.io.ByteArrayOutputStream;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: vb.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9280c {

    /* JADX INFO: renamed from: a */
    private static final C9281d f34851a = new C9281d();

    /* JADX INFO: renamed from: a */
    public static byte[] m39763a(String str) {
        try {
            return f34851a.m39768a(str, 0, str.length());
        } catch (Exception e10) {
            throw new C9278a("exception decoding Hex string: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m39764b(byte[] bArr) {
        return m39765c(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m39765c(byte[] bArr, int i10, int i11) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            f34851a.m39769b(bArr, i10, i11, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new C9279b("exception encoding Hex string: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m39766d(byte[] bArr) {
        return m39767e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    public static String m39767e(byte[] bArr, int i10, int i11) {
        return AbstractC9178i.m39410b(m39765c(bArr, i10, i11));
    }
}
