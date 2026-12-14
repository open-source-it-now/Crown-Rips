.class Lcom/optimove/android/optimobile/InAppSyncWorker$2;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/InAppSyncWorker;->cancelPeriodicFetches(Landroid/app/Application;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$application:Landroid/app/Application;


# direct methods
.method constructor <init>(Landroid/app/Application;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppSyncWorker$2;->val$application:Landroid/app/Application;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppSyncWorker$2;->val$application:Landroid/app/Application;

    .line 2
    .line 3
    invoke-static {p0}, Landroidx/work/x;->g(Landroid/content/Context;)Landroidx/work/x;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, Lcom/optimove/android/optimobile/InAppSyncWorker;->access$000()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/work/x;->a(Ljava/lang/String;)Landroidx/work/p;

    .line 12
    .line 13
    .line 14
    return-void
.end method
