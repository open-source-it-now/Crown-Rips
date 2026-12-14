.class Lcom/optimove/android/optimobile/InAppMessagePresenter;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.InAppMessagePresenter"


# instance fields
.field private final context:Landroid/content/Context;

.field private currentActivity:Landroid/app/Activity;

.field private displayMode:LU5/f$e;

.field private interceptionInProgress:Z

.field private final interceptorExecutor:Ljava/util/concurrent/ScheduledExecutorService;

.field private lastShownByInterceptorId:I

.field private messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

.field private final messageQueue:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;"
        }
    .end annotation
.end field

.field private view:Lcom/optimove/android/optimobile/InAppMessageView;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method constructor <init>(Landroid/content/Context;LU5/f$e;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 10
    .line 11
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptorExecutor:Ljava/util/concurrent/ScheduledExecutorService;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptionInProgress:Z

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    iput v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->lastShownByInterceptorId:I

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->context:Landroid/content/Context;

    .line 31
    .line 32
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->displayMode:LU5/f$e;

    .line 33
    .line 34
    invoke-static {}, Lcom/optimove/android/optimobile/OptimobileInitProvider;->getAppStateWatcher()Lcom/optimove/android/optimobile/AppStateWatcher;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, p0}, Lcom/optimove/android/optimobile/AppStateWatcher;->registerListener(Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static synthetic a(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/InAppMessageInterceptorCallback;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p1}, Lcom/optimove/android/optimobile/InAppMessageInterceptorCallback;->suppress()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method static synthetic access$002(Lcom/optimove/android/optimobile/InAppMessagePresenter;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptionInProgress:Z

    .line 2
    .line 3
    return p1
.end method

.method static synthetic access$100(Lcom/optimove/android/optimobile/InAppMessagePresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->disposeView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$200(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic access$300(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic access$400(Lcom/optimove/android/optimobile/InAppMessagePresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessageToClient()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$502(Lcom/optimove/android/optimobile/InAppMessagePresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->lastShownByInterceptorId:I

    .line 2
    .line 3
    return p1
.end method

.method static synthetic access$600(Lcom/optimove/android/optimobile/InAppMessagePresenter;)Lcom/optimove/android/optimobile/InAppMessageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->view:Lcom/optimove/android/optimobile/InAppMessageView;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic access$700(Lcom/optimove/android/optimobile/InAppMessagePresenter;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->showMessageDirectly(Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addMessagesToQueue(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/optimove/android/optimobile/InAppMessage;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/optimove/android/optimobile/InAppMessage;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-virtual {v2}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-ne v3, v2, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-void
.end method

.method private applyMessageInterception(Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;

    .line 17
    .line 18
    invoke-direct {v1, p0, v0, p1}, Lcom/optimove/android/optimobile/InAppMessagePresenter$1;-><init>(Lcom/optimove/android/optimobile/InAppMessagePresenter;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 22
    .line 23
    invoke-interface {v2}, Lcom/optimove/android/optimobile/InAppMessageInterceptor;->getTimeoutMs()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    iget-object v4, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptorExecutor:Ljava/util/concurrent/ScheduledExecutorService;

    .line 28
    .line 29
    new-instance v5, Lcom/optimove/android/optimobile/l;

    .line 30
    .line 31
    invoke-direct {v5, v0, v1}, Lcom/optimove/android/optimobile/l;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/InAppMessageInterceptorCallback;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 35
    .line 36
    invoke-interface {v4, v5, v2, v3, v0}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 37
    .line 38
    .line 39
    :try_start_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getData()Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p0, p1, v1}, Lcom/optimove/android/optimobile/InAppMessageInterceptor;->processMessage(Lorg/json/JSONObject;Lcom/optimove/android/optimobile/InAppMessageInterceptorCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catch_0
    move-exception p0

    .line 50
    sget-object p1, Lcom/optimove/android/optimobile/InAppMessagePresenter;->TAG:Ljava/lang/String;

    .line 51
    .line 52
    const-string v0, "Error in message interceptor"

    .line 53
    .line 54
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    invoke-interface {v1}, Lcom/optimove/android/optimobile/InAppMessageInterceptorCallback;->suppress()V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/InAppMessagePresenter;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessagesOnUiThread(Ljava/util/List;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/optimobile/InAppMessagePresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessageToClient()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private disposeView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->view:Lcom/optimove/android/optimobile/InAppMessageView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/BaseMessageView;->dispose()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->view:Lcom/optimove/android/optimobile/InAppMessageView;

    .line 11
    .line 12
    return-void
.end method

.method private getCurrentMessage()Lcom/optimove/android/optimobile/InAppMessage;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/optimove/android/optimobile/InAppMessage;

    .line 19
    .line 20
    return-object p0
.end method

.method private moveTicklesToFront(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Integer;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    move v2, v1

    .line 28
    :goto_1
    iget-object v3, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-ge v2, v3, :cond_1

    .line 35
    .line 36
    iget-object v3, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/optimove/android/optimobile/InAppMessage;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-virtual {v3}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-ne v4, v5, :cond_2

    .line 53
    .line 54
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 55
    .line 56
    invoke-interface {v0, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v0, v1, v3}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    :goto_2
    return-void
.end method

.method private presentMessageToClient()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->getCurrentMessage()Lcom/optimove/android/optimobile/InAppMessage;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->getDisplayMode()LU5/f$e;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, LU5/f$e;->b:LU5/f$e;

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->view:Lcom/optimove/android/optimobile/InAppMessageView;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-boolean v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptionInProgress:Z

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iget v3, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->lastShownByInterceptorId:I

    .line 35
    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    iput-boolean v2, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptionInProgress:Z

    .line 39
    .line 40
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->applyMessageInterception(Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->view:Lcom/optimove/android/optimobile/InAppMessageView;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/InAppMessageView;->showMessage(Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_3
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 51
    .line 52
    if-nez v1, :cond_4

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 56
    .line 57
    if-eqz v1, :cond_6

    .line 58
    .line 59
    iget-boolean v1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptionInProgress:Z

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    :goto_0
    return-void

    .line 64
    :cond_5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    iget v3, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->lastShownByInterceptorId:I

    .line 69
    .line 70
    if-eq v1, v3, :cond_6

    .line 71
    .line 72
    iput-boolean v2, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptionInProgress:Z

    .line 73
    .line 74
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->applyMessageInterception(Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_6
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->showMessageDirectly(Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_7
    :goto_1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->disposeView()V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method private presentMessagesOnUiThread(Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->addMessagesToQueue(Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->moveTicklesToFront(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessageToClient()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private showMessageDirectly(Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    sget-object v0, Lcom/optimove/android/optimobile/UrlBuilder$Service;->IAR:Lcom/optimove/android/optimobile/UrlBuilder$Service;

    .line 7
    .line 8
    const-string v1, ""

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->urlForService(Lcom/optimove/android/optimobile/UrlBuilder$Service;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v6
    :try_end_0
    .catch Lcom/optimove/android/optimobile/Optimobile$PartialInitialisationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LU5/f;->D()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v7

    .line 22
    new-instance v2, Lcom/optimove/android/optimobile/InAppMessageView;

    .line 23
    .line 24
    iget-object v5, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 25
    .line 26
    move-object v3, p0

    .line 27
    move-object v4, p1

    .line 28
    invoke-direct/range {v2 .. v7}, Lcom/optimove/android/optimobile/InAppMessageView;-><init>(Lcom/optimove/android/optimobile/InAppMessagePresenter;Lcom/optimove/android/optimobile/InAppMessage;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, v3, Lcom/optimove/android/optimobile/InAppMessagePresenter;->view:Lcom/optimove/android/optimobile/InAppMessageView;

    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->TAG:Ljava/lang/String;

    .line 35
    .line 36
    const-string p1, "Cannot present in-app message: credentials not yet available"

    .line 37
    .line 38
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public activityAvailable(Landroid/app/Activity;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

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
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 13
    .line 14
    if-eq v0, p1, :cond_1

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->disposeView()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 20
    .line 21
    :cond_1
    iget-object p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v0, -0x1

    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    const-string v1, "com.optimove.inapp.tickle.id"

    .line 31
    .line 32
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    move p1, v0

    .line 38
    :goto_0
    if-eq v0, p1, :cond_3

    .line 39
    .line 40
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->context:Landroid/content/Context;

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {v0, v1, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->readAndPresentMessages(Landroid/content/Context;ZLjava/lang/Integer;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessageToClient()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public activityUnavailable(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 13
    .line 14
    if-eq p1, v0, :cond_1

    .line 15
    .line 16
    :goto_0
    return-void

    .line 17
    :cond_1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->disposeView()V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->currentActivity:Landroid/app/Activity;

    .line 22
    .line 23
    return-void
.end method

.method public appEnteredBackground()V
    .locals 0

    .line 1
    return-void
.end method

.method public appEnteredForeground()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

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
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->context:Landroid/content/Context;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v0, v1}, Lcom/optimove/android/optimobile/InAppMessageService;->readAndPresentMessages(Landroid/content/Context;ZLjava/lang/Integer;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method cancelCurrentPresentationQueue()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->interceptionInProgress:Z

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->lastShownByInterceptorId:I

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->disposeView()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method declared-synchronized getDisplayMode()LU5/f$e;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->displayMode:LU5/f$e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method messageClosed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->disposeView()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageQueue:Ljava/util/List;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    const/4 v0, -0x1

    .line 20
    iput v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->lastShownByInterceptorId:I

    .line 21
    .line 22
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessageToClient()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method onViewError()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->disposeView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method declared-synchronized presentMessages(Ljava/util/List;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 3
    .line 4
    new-instance v1, Lcom/optimove/android/optimobile/n;

    .line 5
    .line 6
    invoke-direct {v1, p0, p1, p2}, Lcom/optimove/android/optimobile/n;-><init>(Lcom/optimove/android/optimobile/InAppMessagePresenter;Ljava/util/List;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw p1
.end method

.method retryPresentingMessages()V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/optimobile/m;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/optimove/android/optimobile/m;-><init>(Lcom/optimove/android/optimobile/InAppMessagePresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method setDisplayMode(LU5/f$e;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->displayMode:LU5/f$e;

    .line 3
    .line 4
    if-eq v0, p1, :cond_0

    .line 5
    .line 6
    sget-object v0, LU5/f$e;->b:LU5/f$e;

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->displayMode:LU5/f$e;

    .line 16
    .line 17
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessageToClient()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void

    .line 24
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw p1
.end method

.method setInAppMessageInterceptor(Lcom/optimove/android/optimobile/InAppMessageInterceptor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 2
    .line 3
    return-void
.end method
