package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class JSRuntimeFactory {

    /* JADX INFO: renamed from: a */
    private static final C4780a f19037a = new C4780a(null);
    private final HybridData mHybridData;

    /* JADX INFO: renamed from: com.facebook.react.runtime.JSRuntimeFactory$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4780a {
        public /* synthetic */ C4780a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C4780a() {
        }
    }

    static {
        SoLoader.m22127t("rninstance");
    }

    public JSRuntimeFactory(HybridData mHybridData) {
        Intrinsics.checkNotNullParameter(mHybridData, "mHybridData");
        this.mHybridData = mHybridData;
    }
}
