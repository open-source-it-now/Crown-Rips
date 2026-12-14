package p307Z6;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2677e;
import p370e7.C6186r;
import p421i7.C6850h;

/* JADX INFO: renamed from: Z6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3152d {

    /* JADX INFO: renamed from: a */
    private final String f11223a;

    /* JADX INFO: renamed from: b */
    private final C6186r f11224b;

    /* JADX INFO: renamed from: c */
    private final Map f11225c;

    /* JADX INFO: renamed from: d */
    private final Map f11226d;

    /* JADX INFO: renamed from: e */
    private final C6850h f11227e;

    /* JADX INFO: renamed from: f */
    private final boolean f11228f;

    public C3152d(String name, C6186r constructor, Map staticSyncFunctions, Map staticAsyncFunctions, C6850h objectDefinition, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(staticSyncFunctions, "staticSyncFunctions");
        Intrinsics.checkNotNullParameter(staticAsyncFunctions, "staticAsyncFunctions");
        Intrinsics.checkNotNullParameter(objectDefinition, "objectDefinition");
        this.f11223a = name;
        this.f11224b = constructor;
        this.f11225c = staticSyncFunctions;
        this.f11226d = staticAsyncFunctions;
        this.f11227e = objectDefinition;
        this.f11228f = z10;
    }

    /* JADX INFO: renamed from: a */
    public final C6186r m12262a() {
        return this.f11224b;
    }

    /* JADX INFO: renamed from: b */
    public final String m12263b() {
        return this.f11223a;
    }

    /* JADX INFO: renamed from: c */
    public final C6850h m12264c() {
        return this.f11227e;
    }

    /* JADX INFO: renamed from: d */
    public final C2677e m12265d() {
        return new C2677e(this.f11225c.values().iterator(), this.f11226d.values().iterator());
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12266e() {
        return this.f11228f;
    }
}
