package com.facebook.soloader;

import android.os.StrictMode;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.soloader.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5054e extends AbstractC5046E {

    /* JADX INFO: renamed from: a */
    protected final String f20141a;

    /* JADX INFO: renamed from: b */
    protected C5066q f20142b = null;

    /* JADX INFO: renamed from: c */
    protected Set f20143c = null;

    public C5054e(String str) {
        this.f20141a = str;
    }

    /* JADX INFO: renamed from: g */
    static String m22166g(String str) {
        if ("base".equals(str)) {
            return SoLoader.f20121d.getApplicationInfo().sourceDir;
        }
        String[] strArr = SoLoader.f20121d.getApplicationInfo().splitSourceDirs;
        if (strArr == null) {
            throw new IllegalStateException("No splits avaiable");
        }
        String str2 = "split_" + str + ".apk";
        for (String str3 : strArr) {
            if (str3.endsWith(str2)) {
                return str3;
            }
        }
        throw new IllegalStateException("Could not find " + str + " split");
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "DirectSplitSoSource";
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: d */
    public int mo22083d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        Set set = this.f20143c;
        if (set == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (set.contains(str)) {
            return m22168h(str, i10);
        }
        return 0;
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: e */
    protected void mo22084e(int i10) throws IOException {
        InputStream inputStreamOpen = SoLoader.f20121d.getAssets().open(this.f20141a + ".soloader-manifest");
        try {
            this.f20142b = C5066q.m22190b(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            this.f20143c = new HashSet(this.f20142b.f20171b);
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public String m22167f(String str) {
        Set set = this.f20143c;
        if (set == null || this.f20142b == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (!set.contains(str)) {
            return null;
        }
        return m22166g(this.f20141a) + "!/lib/" + this.f20142b.f20170a + "/" + str;
    }

    /* JADX INFO: renamed from: h */
    protected int m22168h(String str, int i10) {
        String strM22167f = m22167f(str);
        strM22167f.getClass();
        System.load(strM22167f);
        return 1;
    }
}
