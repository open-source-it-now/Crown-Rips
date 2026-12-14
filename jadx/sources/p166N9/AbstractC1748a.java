package p166N9;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1748a {

    /* JADX INFO: renamed from: a */
    private static final ConcurrentHashMap f5765a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final Void m6829a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        throw new IllegalStateException(message.toString());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m6830b(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "should not be called";
        }
        return m6829a(str);
    }
}
