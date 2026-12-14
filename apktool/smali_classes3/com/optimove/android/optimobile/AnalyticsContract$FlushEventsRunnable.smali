.class Lcom/optimove/android/optimobile/AnalyticsContract$FlushEventsRunnable;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/AnalyticsContract;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "FlushEventsRunnable"
.end annotation


# instance fields
.field private final mContext:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/optimove/android/optimobile/AnalyticsContract$FlushEventsRunnable;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/optimove/android/optimobile/AnalyticsContract$FlushEventsRunnable;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;->flushEvents(Landroid/content/Context;)Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;->FAILED_RETRY_LATER:Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/AnalyticsContract$FlushEventsRunnable;->mContext:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {p0}, Lcom/optimove/android/optimobile/AnalyticsContract;->access$000(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
