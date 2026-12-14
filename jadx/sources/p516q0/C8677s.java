package p516q0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q0.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8677s {

    /* JADX INFO: renamed from: a */
    public static final C8677s f32641a = new C8677s();

    private C8677s() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m37342a(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')";
    }
}
