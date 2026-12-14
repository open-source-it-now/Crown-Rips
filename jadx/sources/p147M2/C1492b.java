package p147M2;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1492b implements InterfaceC1506p {

    /* JADX INFO: renamed from: f */
    public static final a f4813f = new a(null);

    /* JADX INFO: renamed from: a */
    private final Executor f4814a;

    /* JADX INFO: renamed from: b */
    private final Executor f4815b;

    /* JADX INFO: renamed from: c */
    private final Executor f4816c;

    /* JADX INFO: renamed from: d */
    private final Executor f4817d;

    /* JADX INFO: renamed from: e */
    private final ScheduledExecutorService f4818e;

    /* JADX INFO: renamed from: M2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1492b(int i10) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new ThreadFactoryC1470B(10, "FrescoIoBoundExecutor", true));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        this.f4814a = executorServiceNewFixedThreadPool;
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i10, new ThreadFactoryC1470B(10, "FrescoDecodeExecutor", true));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool2, "newFixedThreadPool(...)");
        this.f4815b = executorServiceNewFixedThreadPool2;
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i10, new ThreadFactoryC1470B(10, "FrescoBackgroundExecutor", true));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool3, "newFixedThreadPool(...)");
        this.f4816c = executorServiceNewFixedThreadPool3;
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new ThreadFactoryC1470B(10, "FrescoLightWeightBackgroundExecutor", true));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool4, "newFixedThreadPool(...)");
        this.f4817d = executorServiceNewFixedThreadPool4;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i10, new ThreadFactoryC1470B(10, "FrescoBackgroundExecutor", true));
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        this.f4818e = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // p147M2.InterfaceC1506p
    /* JADX INFO: renamed from: a */
    public Executor mo5525a() {
        return this.f4815b;
    }

    @Override // p147M2.InterfaceC1506p
    /* JADX INFO: renamed from: b */
    public Executor mo5526b() {
        return this.f4817d;
    }

    @Override // p147M2.InterfaceC1506p
    /* JADX INFO: renamed from: c */
    public Executor mo5527c() {
        return this.f4816c;
    }

    @Override // p147M2.InterfaceC1506p
    /* JADX INFO: renamed from: d */
    public Executor mo5528d() {
        return this.f4814a;
    }

    @Override // p147M2.InterfaceC1506p
    /* JADX INFO: renamed from: e */
    public Executor mo5529e() {
        return this.f4814a;
    }

    @Override // p147M2.InterfaceC1506p
    /* JADX INFO: renamed from: f */
    public Executor mo5530f() {
        return this.f4814a;
    }

    @Override // p147M2.InterfaceC1506p
    /* JADX INFO: renamed from: g */
    public ScheduledExecutorService mo5531g() {
        return this.f4818e;
    }
}
