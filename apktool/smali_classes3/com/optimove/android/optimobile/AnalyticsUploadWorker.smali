.class public Lcom/optimove/android/optimobile/AnalyticsUploadWorker;
.super Landroidx/work/Worker;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.AnalyticsUploadWorker"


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
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;->flushEvents(Landroid/content/Context;)Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget-object v0, Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;->FAILED_RETRY_LATER:Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;

    .line 15
    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    .line 18
    invoke-static {}, Landroidx/work/ListenableWorker$a;->b()Landroidx/work/ListenableWorker$a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method
