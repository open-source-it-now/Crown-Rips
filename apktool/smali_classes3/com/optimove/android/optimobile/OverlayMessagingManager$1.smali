.class Lcom/optimove/android/optimobile/OverlayMessagingManager$1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptorCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/OverlayMessagingManager;->processMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

.field final synthetic val$message:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

.field final synthetic val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$message:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/OverlayMessagingManager$1;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->DEFER:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 4
    .line 5
    invoke-static {p0, p1, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$000(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/OverlayMessagingManager$1;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->SHOW:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 4
    .line 5
    invoke-static {p0, p1, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$000(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/optimobile/OverlayMessagingManager$1;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->DISCARD:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 4
    .line 5
    invoke-static {p0, p1, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$000(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public defer()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$message:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 15
    .line 16
    new-instance v2, Lcom/optimove/android/optimobile/B;

    .line 17
    .line 18
    invoke-direct {v2, p0, v1}, Lcom/optimove/android/optimobile/B;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager$1;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public discard()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$message:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 15
    .line 16
    new-instance v2, Lcom/optimove/android/optimobile/D;

    .line 17
    .line 18
    invoke-direct {v2, p0, v1}, Lcom/optimove/android/optimobile/D;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager$1;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public show()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;->val$message:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 15
    .line 16
    new-instance v2, Lcom/optimove/android/optimobile/C;

    .line 17
    .line 18
    invoke-direct {v2, p0, v1}, Lcom/optimove/android/optimobile/C;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager$1;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method
