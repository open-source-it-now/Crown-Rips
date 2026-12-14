package p274W9;

import java.util.concurrent.TimeUnit;
import kotlin.ranges.AbstractC8056f;
import p250U9.AbstractC2572F;
import p250U9.AbstractC2574H;

/* JADX INFO: renamed from: W9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2784j {

    /* JADX INFO: renamed from: a */
    public static final String f9895a = AbstractC2572F.m10006e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* JADX INFO: renamed from: b */
    public static final long f9896b = AbstractC2574H.m10017f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    public static final int f9897c = AbstractC2574H.m10016e("kotlinx.coroutines.scheduler.core.pool.size", AbstractC8056f.m34708c(AbstractC2572F.m10002a(), 2), 1, 0, 8, null);

    /* JADX INFO: renamed from: d */
    public static final int f9898d = AbstractC2574H.m10016e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* JADX INFO: renamed from: e */
    public static final long f9899e = TimeUnit.SECONDS.toNanos(AbstractC2574H.m10017f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* JADX INFO: renamed from: f */
    public static AbstractC2781g f9900f = C2779e.f9886a;

    /* JADX INFO: renamed from: b */
    public static final AbstractRunnableC2782h m10803b(Runnable runnable, long j10, boolean z10) {
        return new C2783i(runnable, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final String m10804c(boolean z10) {
        return z10 ? "Blocking" : "Non-blocking";
    }
}
