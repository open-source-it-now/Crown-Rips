package p321a8;

import expo.modules.updates.C6360d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3238i {

    /* JADX INFO: renamed from: a */
    public static final C3238i f11512a = new C3238i();

    private C3238i() {
    }

    /* JADX INFO: renamed from: a */
    public static final C3237h m12560a(String runtimeVersion, C6360d config) {
        Intrinsics.checkNotNullParameter(runtimeVersion, "runtimeVersion");
        Intrinsics.checkNotNullParameter(config, "config");
        return new C3237h(new C3231b(runtimeVersion, config), new C3233d(config), new C3235f());
    }
}
