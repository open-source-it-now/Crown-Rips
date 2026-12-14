.class Lcom/optimove/android/optimobile/PushBroadcastReceiver$1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/PushBroadcastReceiver;->maybeTriggerInAppSync(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;

.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$1;->this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$1;->val$context:Landroid/content/Context;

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
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$1;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/InAppMessageService;->fetch(Landroid/content/Context;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method
