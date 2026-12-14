.class public Lcom/optimove/android/optimobile/AnalyticsBackgroundEventWorker;
.super Landroidx/work/Worker;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field static final EXTRAS_KEY_TIMESTAMP:Ljava/lang/String; = "ts"

.field static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.AnalyticsBackgroundEventWorker"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ts"

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    invoke-virtual {v0, v1, v2, v3}, Landroidx/work/e;->i(Ljava/lang/String;J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v7

    .line 15
    new-instance v4, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const-string v6, "k.bg"

    .line 24
    .line 25
    invoke-direct/range {v4 .. v10}, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;-><init>(Landroid/content/Context;Ljava/lang/String;JLorg/json/JSONObject;Z)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 29
    .line 30
    invoke-interface {p0, v4}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 31
    .line 32
    .line 33
    sget-object p0, Lcom/optimove/android/optimobile/SessionHelper;->startNewSession:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
