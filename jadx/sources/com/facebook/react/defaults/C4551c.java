package com.facebook.react.defaults;

import com.facebook.soloader.SoLoader;

/* JADX INFO: renamed from: com.facebook.react.defaults.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4551c {

    /* JADX INFO: renamed from: a */
    public static final C4551c f18410a = new C4551c();

    private C4551c() {
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized void m20196a() {
        SoLoader.m22127t("react_newarchdefaults");
        try {
            SoLoader.m22127t("appmodules");
        } catch (UnsatisfiedLinkError unused) {
        }
    }
}
