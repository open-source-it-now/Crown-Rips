.class Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->checkInstallReferrer(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onInstallReferrerFailed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->access$200(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onInstallReferrerReceived(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/optimove/android/optimobile/InstallReferrerHelper;->extractDeepLinkFromReferrer(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->val$context:Landroid/content/Context;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->maybeProcessUrl(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;->val$context:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->access$200(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
