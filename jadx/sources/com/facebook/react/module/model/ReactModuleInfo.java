package com.facebook.react.module.model;

import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ReactModuleInfo {

    /* JADX INFO: renamed from: g */
    public static final C4686a f18823g = new C4686a(null);

    /* JADX INFO: renamed from: a */
    private final String f18824a;

    /* JADX INFO: renamed from: b */
    private final String f18825b;

    /* JADX INFO: renamed from: c */
    private final boolean f18826c;

    /* JADX INFO: renamed from: d */
    private final boolean f18827d;

    /* JADX INFO: renamed from: e */
    private final boolean f18828e;

    /* JADX INFO: renamed from: f */
    private final boolean f18829f;

    /* JADX INFO: renamed from: com.facebook.react.module.model.ReactModuleInfo$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4686a {
        public /* synthetic */ C4686a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m20570a(Class clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return TurboModule.class.isAssignableFrom(clazz);
        }

        private C4686a() {
        }
    }

    public ReactModuleInfo(String name, String className, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(className, "className");
        this.f18824a = name;
        this.f18825b = className;
        this.f18826c = z10;
        this.f18827d = z11;
        this.f18828e = z12;
        this.f18829f = z13;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20565a() {
        return this.f18826c;
    }

    /* JADX INFO: renamed from: b */
    public final String m20566b() {
        return this.f18825b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m20567c() {
        return this.f18829f;
    }

    /* JADX INFO: renamed from: d */
    public final String m20568d() {
        return this.f18824a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m20569e() {
        return this.f18827d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReactModuleInfo(String name, String className, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this(name, className, z10, z11, z13, z14);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(className, "className");
    }
}
