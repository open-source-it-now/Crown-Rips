package p017B4;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: B4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0160j {
    /* JADX INFO: renamed from: a */
    static Executor m675a() {
        return new ExecutorC0163m(Executors.newSingleThreadExecutor());
    }
}
