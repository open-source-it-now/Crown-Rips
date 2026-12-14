package p211R6;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: R6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2164e {

    /* JADX INFO: renamed from: a */
    public static final C2164e f7323a = new C2164e();

    /* JADX INFO: renamed from: b */
    private static final Map f7324b = AbstractC7944L.m34336l(AbstractC8213r.m35247a(FirebaseAnalytics.Param.SUCCESS, new C2166g(new long[]{0, 40, 100, 40}, new int[]{0, 50, 0, 60}, new long[]{0, 40, 100, 40})), AbstractC8213r.m35247a("warning", new C2166g(new long[]{0, 40, 120, 60}, new int[]{0, 40, 0, 60}, new long[]{0, 40, 120, 60})), AbstractC8213r.m35247a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, new C2166g(new long[]{0, 60, 100, 40, 80, 50}, new int[]{0, 50, 0, 40, 0, 50}, new long[]{0, 60, 100, 40, 80, 50})));

    private C2164e() {
    }

    /* JADX INFO: renamed from: a */
    public final C2166g m8228a(String type) throws C2162c {
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = f7324b.get(type);
        if (obj != null) {
            return (C2166g) obj;
        }
        throw new C2162c("'type' must be one of ['success', 'warning', 'error']. Obtained '" + type + "'.");
    }
}
