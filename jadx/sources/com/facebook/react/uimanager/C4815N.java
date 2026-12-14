package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.uimanager.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4815N {

    /* JADX INFO: renamed from: a */
    private final ReadableMap f19265a;

    public C4815N(ReadableMap props) {
        Intrinsics.checkNotNullParameter(props, "props");
        this.f19265a = props;
    }

    /* JADX INFO: renamed from: a */
    public final String m21041a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f19265a.getString(name);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m21042b(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f19265a.hasKey(name);
    }

    /* JADX INFO: renamed from: c */
    public final ReadableMap m21043c() {
        return this.f19265a;
    }

    public String toString() {
        return "{ " + C4815N.class.getSimpleName() + ": " + this.f19265a + " }";
    }
}
