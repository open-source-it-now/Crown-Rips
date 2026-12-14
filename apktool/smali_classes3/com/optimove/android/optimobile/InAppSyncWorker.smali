.class public Lcom/optimove/android/optimobile/InAppSyncWorker;
.super Landroidx/work/Worker;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.InAppSyncWorker"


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

.method static synthetic access$000()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/InAppSyncWorker;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method static cancelPeriodicFetches(Landroid/app/Application;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/optimobile/InAppSyncWorker$2;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/optimove/android/optimobile/InAppSyncWorker$2;-><init>(Landroid/app/Application;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method static startPeriodicFetches(Landroid/content/Context;)V
    .locals 9

    .line 1
    new-instance v0, Landroidx/work/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/work/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroidx/work/n;->b:Landroidx/work/n;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/work/c$a;->b(Landroidx/work/n;)Landroidx/work/c$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/work/c$a;->a()Landroidx/work/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Landroidx/work/r$a;

    .line 17
    .line 18
    sget-object v5, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    const-wide/16 v6, 0x1

    .line 21
    .line 22
    const-class v2, Lcom/optimove/android/optimobile/InAppSyncWorker;

    .line 23
    .line 24
    const-wide/16 v3, 0x1

    .line 25
    .line 26
    move-object v8, v5

    .line 27
    invoke-direct/range {v1 .. v8}, Landroidx/work/r$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroidx/work/y$a;->e(Landroidx/work/c;)Landroidx/work/y$a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroidx/work/r$a;

    .line 35
    .line 36
    const-wide/16 v1, 0x1

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2, v5}, Landroidx/work/y$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/y$a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroidx/work/r$a;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/work/y$a;->b()Landroidx/work/y;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroidx/work/r;

    .line 49
    .line 50
    sget-object v1, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 51
    .line 52
    new-instance v2, Lcom/optimove/android/optimobile/InAppSyncWorker$1;

    .line 53
    .line 54
    invoke-direct {v2, p0, v0}, Lcom/optimove/android/optimobile/InAppSyncWorker$1;-><init>(Landroid/content/Context;Landroidx/work/r;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 58
    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/InAppMessageService;->fetch(Landroid/content/Context;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Landroidx/work/ListenableWorker$a;->b()Landroidx/work/ListenableWorker$a;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
