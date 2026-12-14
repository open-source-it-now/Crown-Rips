package p139L6;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;

/* JADX INFO: renamed from: L6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1337e {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap f4364a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final void m4941a(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Call call = (Call) this.f4364a.remove(uuid);
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4942b(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.f4364a.remove(uuid);
    }

    /* JADX INFO: renamed from: c */
    public final void m4943c(Call call, String forUUID) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(forUUID, "forUUID");
        this.f4364a.put(forUUID, call);
    }
}
