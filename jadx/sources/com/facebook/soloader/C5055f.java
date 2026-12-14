package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.soloader.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5055f extends AbstractC5046E {

    /* JADX INFO: renamed from: a */
    protected final File f20144a;

    /* JADX INFO: renamed from: b */
    protected int f20145b;

    /* JADX INFO: renamed from: c */
    protected final List f20146c;

    public C5055f(File file, int i10) {
        this(file, i10, new String[0]);
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "DirectorySoSource";
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: d */
    public int mo22083d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return m22170g(str, i10, this.f20144a, threadPolicy);
    }

    /* JADX INFO: renamed from: f */
    public File m22169f(String str) {
        File file = new File(this.f20144a, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected int m22170g(String str, int i10, File file, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.f20119b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        if (this.f20146c.contains(str)) {
            AbstractC5065p.m22181a("SoLoader", str + " is on the denyList, skip loading from " + file.getCanonicalPath());
            return 0;
        }
        File fileM22169f = m22169f(str);
        if (fileM22169f == null) {
            AbstractC5065p.m22186f("SoLoader", str + " file not found on " + file.getCanonicalPath());
            return 0;
        }
        String canonicalPath = fileM22169f.getCanonicalPath();
        AbstractC5065p.m22181a("SoLoader", str + " file found at " + canonicalPath);
        if ((i10 & 1) != 0 && (this.f20145b & 2) != 0) {
            AbstractC5065p.m22181a("SoLoader", str + " loaded implicitly");
            return 2;
        }
        if ((this.f20145b & 1) != 0) {
            C5058i c5058i = new C5058i(fileM22169f);
            try {
                AbstractC5069t.m22211h(str, c5058i, i10, threadPolicy);
                c5058i.close();
            } catch (Throwable th) {
                try {
                    c5058i.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            AbstractC5065p.m22181a("SoLoader", "Not resolving dependencies for " + str);
        }
        try {
            SoLoader.f20119b.mo22180a(canonicalPath, i10);
            return 1;
        } catch (UnsatisfiedLinkError e10) {
            throw AbstractC5045D.m22081b(str, e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m22171h() {
        this.f20145b |= 1;
    }

    @Override // com.facebook.soloader.AbstractC5046E
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.f20144a.getCanonicalPath());
        } catch (IOException unused) {
            name = this.f20144a.getName();
        }
        return mo22082c() + "[root = " + name + " flags = " + this.f20145b + ']';
    }

    public C5055f(File file, int i10, String[] strArr) {
        this.f20144a = file;
        this.f20145b = i10;
        this.f20146c = Arrays.asList(strArr);
    }
}
