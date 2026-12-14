package p575ub;

import java.security.AccessController;
import java.security.PrivilegedAction;
import p587vb.AbstractC9282e;

/* JADX INFO: renamed from: ub.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9178i {

    /* JADX INFO: renamed from: a */
    private static String f34425a;

    /* JADX INFO: renamed from: ub.i$a */
    static class a implements PrivilegedAction {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                f34425a = (String) AccessController.doPrivileged(new a());
            } catch (Exception unused) {
                f34425a = String.format("%n", new Object[0]);
            }
        } catch (Exception unused2) {
            f34425a = "\n";
        }
    }

    /* JADX INFO: renamed from: a */
    public static char[] m39409a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 != length; i10++) {
            cArr[i10] = (char) (bArr[i10] & 255);
        }
        return cArr;
    }

    /* JADX INFO: renamed from: b */
    public static String m39410b(byte[] bArr) {
        return new String(m39409a(bArr));
    }

    /* JADX INFO: renamed from: c */
    public static String m39411c(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        int iM39774c = AbstractC9282e.m39774c(bArr, cArr);
        if (iM39774c >= 0) {
            return new String(cArr, 0, iM39774c);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    /* JADX INFO: renamed from: d */
    public static String m39412d() {
        return f34425a;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m39413e(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 != length; i10++) {
            bArr[i10] = (byte) str.charAt(i10);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public static String m39414f(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('A' <= c10 && 'Z' >= c10) {
                charArray[i10] = (char) (c10 + ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }

    /* JADX INFO: renamed from: g */
    public static String m39415g(String str) {
        char[] charArray = str.toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 != charArray.length; i10++) {
            char c10 = charArray[i10];
            if ('a' <= c10 && 'z' >= c10) {
                charArray[i10] = (char) (c10 - ' ');
                z10 = true;
            }
        }
        return z10 ? new String(charArray) : str;
    }
}
