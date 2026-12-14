package p555t3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: t3.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9040f {

    /* JADX INFO: renamed from: a */
    private static final long f33911a;

    /* JADX INFO: renamed from: b */
    private static final float f33912b;

    static {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        f33911a = timeUnit.convert(20L, TimeUnit.MILLISECONDS);
        f33912b = timeUnit.convert(3L, TimeUnit.SECONDS);
    }
}
