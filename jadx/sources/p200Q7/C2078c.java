package p200Q7;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2078c {

    /* JADX INFO: renamed from: a */
    private UUID f7192a;

    /* JADX INFO: renamed from: b */
    private long f7193b;

    public C2078c(UUID updateId, long j10) {
        Intrinsics.checkNotNullParameter(updateId, "updateId");
        this.f7192a = updateId;
        this.f7193b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final long m8039a() {
        return this.f7193b;
    }

    /* JADX INFO: renamed from: b */
    public final UUID m8040b() {
        return this.f7192a;
    }
}
