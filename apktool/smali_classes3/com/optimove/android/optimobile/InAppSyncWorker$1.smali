.class Lcom/optimove/android/optimobile/InAppSyncWorker$1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/InAppSyncWorker;->startPeriodicFetches(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$workRequest:Landroidx/work/r;


# direct methods
.method constructor <init>(Landroid/content/Context;Landroidx/work/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppSyncWorker$1;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppSyncWorker$1;->val$workRequest:Landroidx/work/r;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppSyncWorker$1;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/work/x;->g(Landroid/content/Context;)Landroidx/work/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/optimove/android/optimobile/InAppSyncWorker;->access$000()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Landroidx/work/f;->a:Landroidx/work/f;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppSyncWorker$1;->val$workRequest:Landroidx/work/r;

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2, p0}, Landroidx/work/x;->d(Ljava/lang/String;Landroidx/work/f;Landroidx/work/r;)Landroidx/work/p;

    .line 16
    .line 17
    .line 18
    return-void
.end method
