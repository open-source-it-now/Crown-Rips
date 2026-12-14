package p462l8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8209n {
    /* JADX INFO: renamed from: a */
    public static final Object m35241a(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new C8208m.b(exception);
    }

    /* JADX INFO: renamed from: b */
    public static final void m35242b(Object obj) {
        if (obj instanceof C8208m.b) {
            throw ((C8208m.b) obj).f31138a;
        }
    }
}
