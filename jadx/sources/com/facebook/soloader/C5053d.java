package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.facebook.soloader.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5053d extends AbstractC5046E implements InterfaceC5072w {

    /* JADX INFO: renamed from: a */
    private final Map f20138a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f20139b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Set f20140c;

    public C5053d(Context context) {
        this.f20140c = m22160l(context);
    }

    /* JADX INFO: renamed from: f */
    private void m22154f(String str, String str2, String str3) {
        synchronized (this.f20139b) {
            try {
                String str4 = str + str2;
                if (!this.f20139b.containsKey(str4)) {
                    this.f20139b.put(str4, new HashSet());
                }
                ((Set) this.f20139b.get(str4)).add(str3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m22155g(String str, String str2) {
        synchronized (this.f20138a) {
            try {
                if (!this.f20138a.containsKey(str)) {
                    this.f20138a.put(str, new HashSet());
                }
                ((Set) this.f20138a.get(str)).add(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m22156h(String str, String str2) throws IOException {
        String strM22158j = m22158j(str);
        ZipFile zipFile = new ZipFile(strM22158j);
        try {
            String strM22162n = m22162n(str, str2);
            ZipEntry entry = zipFile.getEntry(strM22162n);
            if (entry != null) {
                m22157i(str, zipFile, entry, str2);
                zipFile.close();
                return;
            }
            AbstractC5065p.m22182b("SoLoader", strM22162n + " not found in " + strM22158j);
            zipFile.close();
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m22157i(String str, ZipFile zipFile, ZipEntry zipEntry, String str2) throws IOException {
        C5059j c5059j = new C5059j(zipFile, zipEntry);
        try {
            for (String str3 : AbstractC5069t.m22205b(str2, c5059j)) {
                if (!str3.startsWith("/")) {
                    m22154f(str, str2, str3);
                }
            }
            c5059j.close();
        } catch (Throwable th) {
            try {
                c5059j.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private static String m22158j(String str) {
        return str.substring(0, str.indexOf(33));
    }

    /* JADX INFO: renamed from: k */
    private Set m22159k(String str, String str2) {
        Set set;
        synchronized (this.f20139b) {
            set = (Set) this.f20139b.get(str + str2);
        }
        return set;
    }

    /* JADX INFO: renamed from: l */
    static Set m22160l(Context context) {
        HashSet hashSet = new HashSet();
        String strM22161m = m22161m(context.getApplicationInfo().sourceDir);
        if (strM22161m != null) {
            hashSet.add(strM22161m);
        }
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String str : context.getApplicationInfo().splitSourceDirs) {
                String strM22161m2 = m22161m(str);
                if (strM22161m2 != null) {
                    hashSet.add(strM22161m2);
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: m */
    private static String m22161m(String str) {
        String[] strArrM22143j = SysUtil.m22143j();
        if (str == null || str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot compute fallback path, apk path is ");
            sb2.append(str == null ? "null" : "empty");
            AbstractC5065p.m22187g("SoLoader", sb2.toString());
            return null;
        }
        if (strArrM22143j == null || strArrM22143j.length == 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Cannot compute fallback path, supportedAbis is ");
            sb3.append(strArrM22143j == null ? "null" : "empty");
            AbstractC5065p.m22187g("SoLoader", sb3.toString());
            return null;
        }
        return str + "!/lib/" + strArrM22143j[0];
    }

    /* JADX INFO: renamed from: n */
    private static String m22162n(String str, String str2) {
        return str.substring(str.indexOf(33) + 2) + File.separator + str2;
    }

    /* JADX INFO: renamed from: p */
    private void m22163p(String str, String str2, int i10, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        Set setM22159k = m22159k(str, str2);
        if (setM22159k == null) {
            m22156h(str, str2);
            setM22159k = m22159k(str, str2);
        }
        if (setM22159k != null) {
            Iterator it = setM22159k.iterator();
            while (it.hasNext()) {
                SoLoader.m22126s((String) it.next(), i10, threadPolicy);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m22164q() throws IOException {
        int iIndexOf;
        int i10;
        for (String str : this.f20140c) {
            String strSubstring = (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(33)) < 0 || (i10 = iIndexOf + 2) >= str.length()) ? null : str.substring(i10);
            if (!TextUtils.isEmpty(strSubstring)) {
                ZipFile zipFile = new ZipFile(m22158j(str));
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement != null && zipEntryNextElement.getMethod() == 0 && zipEntryNextElement.getName().startsWith(strSubstring) && zipEntryNextElement.getName().endsWith(".so")) {
                            m22155g(str, zipEntryNextElement.getName().substring(strSubstring.length() + 1));
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.soloader.InterfaceC5072w
    /* JADX INFO: renamed from: b */
    public AbstractC5046E mo22150b(Context context) {
        C5053d c5053d = new C5053d(context);
        try {
            c5053d.m22164q();
            return c5053d;
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "DirectApkSoSource";
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: d */
    public int mo22083d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.f20119b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        for (String str2 : this.f20140c) {
            Set set = (Set) this.f20138a.get(str2);
            if (TextUtils.isEmpty(str2) || set == null || !set.contains(str)) {
                AbstractC5065p.m22186f("SoLoader", str + " not found on " + str2);
            } else {
                m22163p(str2, str, i10, threadPolicy);
                try {
                    i10 |= 4;
                    SoLoader.f20119b.mo22180a(str2 + File.separator + str, i10);
                    AbstractC5065p.m22181a("SoLoader", str + " found on " + str2);
                    return 1;
                } catch (UnsatisfiedLinkError e10) {
                    AbstractC5065p.m22188h("SoLoader", str + " not found on " + str2 + " flag: " + i10, e10);
                }
            }
        }
        return 0;
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: e */
    protected void mo22084e(int i10) throws IOException {
        m22164q();
    }

    /* JADX INFO: renamed from: o */
    public boolean m22165o() {
        return !this.f20140c.isEmpty();
    }

    @Override // com.facebook.soloader.AbstractC5046E
    public String toString() {
        return mo22082c() + "[root = " + this.f20140c.toString() + ']';
    }
}
