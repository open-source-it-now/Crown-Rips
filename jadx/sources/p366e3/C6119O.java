package p366e3;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: e3.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6119O {

    /* JADX INFO: renamed from: a */
    public static final C6119O f23170a = new C6119O();

    /* JADX INFO: renamed from: b */
    private static final ConcurrentHashMap f23171b = new ConcurrentHashMap();

    private C6119O() {
    }

    /* JADX INFO: renamed from: a */
    public static final JSONObject m26029a(String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return (JSONObject) f23171b.get(accessToken);
    }

    /* JADX INFO: renamed from: b */
    public static final void m26030b(String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        f23171b.put(key, value);
    }
}
