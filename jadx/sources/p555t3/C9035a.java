package p555t3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9035a {

    /* JADX INFO: renamed from: a */
    public static final C9035a f33890a = new C9035a();

    private C9035a() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m38737a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final Class m38738b(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        if (m38737a()) {
            return Class.forName(className);
        }
        return null;
    }
}
