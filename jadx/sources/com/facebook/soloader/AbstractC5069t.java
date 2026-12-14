package com.facebook.soloader;

import android.os.StrictMode;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p569u4.AbstractC9118b;

/* JADX INFO: renamed from: com.facebook.soloader.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5069t {

    /* JADX INFO: renamed from: a */
    private static final int f20172a = 3;

    /* JADX INFO: renamed from: b */
    private static final int f20173b = 3;

    /* JADX INFO: renamed from: d */
    private static volatile boolean f20175d = false;

    /* JADX INFO: renamed from: e */
    private static byte[] f20176e = null;

    /* JADX INFO: renamed from: f */
    private static List f20177f = null;

    /* JADX INFO: renamed from: g */
    private static Map f20178g = null;

    /* JADX INFO: renamed from: h */
    private static volatile boolean f20179h = false;

    /* JADX INFO: renamed from: c */
    private static final int f20174c = 3 + 3;

    /* JADX INFO: renamed from: i */
    private static final ReentrantReadWriteLock f20180i = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: j */
    private static final HashSet f20181j = new a();

    /* JADX INFO: renamed from: com.facebook.soloader.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends HashSet {
        a() {
            add("libEGL.so");
            add("libGLESv2.so");
            add("libGLESv3.so");
            add("libOpenSLES.so");
            add("libandroid.so");
            add("libc.so");
            add("libdl.so");
            add("libjnigraphics.so");
            add("liblog.so");
            add("libm.so");
            add("libstdc++.so");
            add("libz.so");
        }
    }

    /* JADX INFO: renamed from: a */
    private static String[] m22204a(String str) {
        if (f20175d) {
            return m22212i(str);
        }
        if (!f20179h) {
            return null;
        }
        f20180i.readLock().lock();
        try {
            return m22212i(str);
        } finally {
            f20180i.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String[] m22205b(String str, InterfaceC5057h interfaceC5057h) {
        boolean z10 = SoLoader.f20118a;
        if (z10) {
            Api18TraceUtils.m22076a("soloader.NativeDeps.getDependencies[", str, "]");
        }
        AbstractC9118b.m39219b();
        try {
            try {
                try {
                    String[] strArrM22204a = m22204a(str);
                    if (strArrM22204a != null) {
                        AbstractC9118b.m39218a(null);
                        if (z10) {
                            Api18TraceUtils.m22077b();
                        }
                        return strArrM22204a;
                    }
                    String[] strArrM22195a = AbstractC5068s.m22195a(interfaceC5057h);
                    AbstractC9118b.m39218a(null);
                    if (z10) {
                        Api18TraceUtils.m22077b();
                    }
                    return strArrM22195a;
                } catch (Error | RuntimeException e10) {
                    throw e10;
                }
            } catch (AbstractC5068s.a e11) {
                throw AbstractC5045D.m22081b(str, e11);
            }
        } catch (Throwable th) {
            AbstractC9118b.m39218a(null);
            if (SoLoader.f20118a) {
                Api18TraceUtils.m22077b();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String[] m22206c(int i10, int i11) {
        byte b10;
        ArrayList arrayList = new ArrayList();
        int i12 = (i10 + i11) - f20174c;
        int i13 = 0;
        boolean z10 = false;
        while (true) {
            byte[] bArr = f20176e;
            if (i12 >= bArr.length || (b10 = bArr[i12]) == 10) {
                break;
            }
            if (b10 == 32) {
                if (z10) {
                    String strM22207d = m22207d(i13);
                    if (strM22207d == null) {
                        return null;
                    }
                    arrayList.add(strM22207d);
                    i13 = 0;
                    z10 = false;
                } else {
                    continue;
                }
            } else {
                if (b10 < 48 || b10 > 57) {
                    return null;
                }
                i13 = (i13 * 10) + (b10 - 48);
                z10 = true;
            }
            i12++;
        }
        if (z10) {
            String strM22207d2 = m22207d(i13);
            if (strM22207d2 == null) {
                return null;
            }
            arrayList.add(strM22207d2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: d */
    private static String m22207d(int i10) {
        if (i10 >= f20177f.size()) {
            return null;
        }
        int iIntValue = ((Integer) f20177f.get(i10)).intValue();
        int i11 = iIntValue;
        while (true) {
            byte[] bArr = f20176e;
            if (i11 >= bArr.length || bArr[i11] <= 32) {
                break;
            }
            i11++;
        }
        int i12 = (i11 - iIntValue) + f20174c;
        char[] cArr = new char[i12];
        cArr[0] = 'l';
        cArr[1] = 'i';
        cArr[2] = 'b';
        for (int i13 = 0; i13 < i12 - f20174c; i13++) {
            cArr[f20172a + i13] = (char) f20176e[iIntValue + i13];
        }
        cArr[i12 - 3] = '.';
        cArr[i12 - 2] = 's';
        cArr[i12 - 1] = 'o';
        return new String(cArr);
    }

    /* JADX INFO: renamed from: e */
    private static int m22208e(String str) {
        List list = (List) f20178g.get(Integer.valueOf(m22209f(str)));
        if (list == null) {
            return -1;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (m22210g(str, iIntValue)) {
                return iIntValue;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    private static int m22209f(String str) {
        int iCodePointAt = 5381;
        for (int i10 = f20172a; i10 < str.length() - f20173b; i10++) {
            iCodePointAt = str.codePointAt(i10) + (iCodePointAt << 5) + iCodePointAt;
        }
        return iCodePointAt;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m22210g(String str, int i10) {
        int i11;
        int i12 = f20172a;
        while (true) {
            int length = str.length();
            i11 = f20173b;
            if (i12 >= length - i11 || i10 >= f20176e.length || (str.codePointAt(i12) & JfifUtil.MARKER_FIRST_BYTE) != f20176e[i10]) {
                break;
            }
            i12++;
            i10++;
        }
        return i12 == str.length() - i11;
    }

    /* JADX INFO: renamed from: h */
    public static void m22211h(String str, InterfaceC5057h interfaceC5057h, int i10, StrictMode.ThreadPolicy threadPolicy) {
        String[] strArrM22205b = m22205b(str, interfaceC5057h);
        AbstractC5065p.m22181a("SoLoader", "Loading " + str + "'s dependencies: " + Arrays.toString(strArrM22205b));
        for (String str2 : strArrM22205b) {
            if (!str2.startsWith("/") && !f20181j.contains(str2)) {
                SoLoader.m22126s(str2, i10, threadPolicy);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    static String[] m22212i(String str) {
        int iM22208e;
        if (f20175d && str.length() > f20174c && (iM22208e = m22208e(str)) != -1) {
            return m22206c(iM22208e, str.length());
        }
        return null;
    }
}
