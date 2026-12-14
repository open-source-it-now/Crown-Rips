.class Lcom/optimove/android/optimobile/InAppMessagePresenter$1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/InAppMessageInterceptorCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/InAppMessagePresenter;->applyMessageInterception(Lcom/optimove/android/optimobile/InAppMessage;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

.field final synthetic val$message:Lcom/optimove/android/optimobile/InAppMessage;

.field final synthetic val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/InAppMessagePresenter;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$message:Lcom/optimove/android/optimobile/InAppMessage;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/InAppMessagePresenter$1;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$002(Lcom/optimove/android/optimobile/InAppMessagePresenter;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$100(Lcom/optimove/android/optimobile/InAppMessagePresenter;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$200(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 22
    .line 23
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$200(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/InAppMessagePresenter$1;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$002(Lcom/optimove/android/optimobile/InAppMessagePresenter;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$300(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->handleMessageSuppressed(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$200(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 26
    .line 27
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$400(Lcom/optimove/android/optimobile/InAppMessagePresenter;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/optimobile/InAppMessagePresenter$1;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$002(Lcom/optimove/android/optimobile/InAppMessagePresenter;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$502(Lcom/optimove/android/optimobile/InAppMessagePresenter;I)I

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$600(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Lcom/optimove/android/optimobile/InAppMessageView;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 25
    .line 26
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$600(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Lcom/optimove/android/optimobile/InAppMessageView;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageView;->showMessage(Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->this$0:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 35
    .line 36
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->access$700(Lcom/optimove/android/optimobile/InAppMessagePresenter;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public postpone()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$message:Lcom/optimove/android/optimobile/InAppMessage;

    .line 15
    .line 16
    new-instance v2, Lcom/optimove/android/optimobile/p;

    .line 17
    .line 18
    invoke-direct {v2, p0, v1}, Lcom/optimove/android/optimobile/p;-><init>(Lcom/optimove/android/optimobile/InAppMessagePresenter$1;Lcom/optimove/android/optimobile/InAppMessage;)V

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
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$message:Lcom/optimove/android/optimobile/InAppMessage;

    .line 15
    .line 16
    new-instance v2, Lcom/optimove/android/optimobile/q;

    .line 17
    .line 18
    invoke-direct {v2, p0, v1}, Lcom/optimove/android/optimobile/q;-><init>(Lcom/optimove/android/optimobile/InAppMessagePresenter$1;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public suppress()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$processed:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;->val$message:Lcom/optimove/android/optimobile/InAppMessage;

    .line 15
    .line 16
    new-instance v2, Lcom/optimove/android/optimobile/o;

    .line 17
    .line 18
    invoke-direct {v2, p0, v1}, Lcom/optimove/android/optimobile/o;-><init>(Lcom/optimove/android/optimobile/InAppMessagePresenter$1;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method
