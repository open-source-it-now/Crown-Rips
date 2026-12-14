package com.facebook.react.fabric;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.soloader.SoLoader;
import p593w4.C9295a;

/* JADX INFO: renamed from: com.facebook.react.fabric.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4661c {

    /* JADX INFO: renamed from: a */
    public static final C4661c f18726a = new C4661c();

    /* JADX INFO: renamed from: b */
    private static volatile boolean f18727b;

    private C4661c() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m20519a() {
        if (f18727b) {
            return;
        }
        C9295a.m39818b(0L, "FabricSoLoader");
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_START);
        SoLoader.m22127t("fabricjni");
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_END);
        C9295a.m39822f(0L);
        f18727b = true;
    }
}
