package com.facebook.soloader;

import android.os.StrictMode;

/* JADX INFO: renamed from: com.facebook.soloader.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5047F extends AbstractC5046E {
    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: d */
    public int mo22083d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e10) {
            AbstractC5065p.m22183c("SoLoader", "Error loading library: " + str, e10);
            return 0;
        }
    }

    @Override // com.facebook.soloader.AbstractC5046E
    public String toString() {
        return mo22082c() + "[" + SysUtil.getClassLoaderLdLoadLibrary() + "]";
    }
}
