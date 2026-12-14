.class Lcom/optimove/android/optimobile/OverlayMessagingManager;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;
    }
.end annotation


# static fields
.field private static final IMMEDIATE_SLOT_CAPACITY:I = 0x1

.field private static final SESSION_SLOT_CAPACITY:I = 0x1


# instance fields
.field private final context:Landroid/content/Context;

.field private currentActivity:Landroid/app/Activity;

.field private currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

.field private final displayQueue:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lcom/optimove/android/optimobile/OverlayMessagingMessage;",
            ">;"
        }
    .end annotation
.end field

.field private immediateSlotCount:I

.field private interceptor:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;

.field private final interceptorExecutor:Ljava/util/concurrent/ScheduledExecutorService;

.field private final seenMessageIds:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private sessionSlotCount:I


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayDeque;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->displayQueue:Ljava/util/Queue;

    .line 10
    .line 11
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->interceptorExecutor:Ljava/util/concurrent/ScheduledExecutorService;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->sessionSlotCount:I

    .line 19
    .line 20
    iput v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->immediateSlotCount:I

    .line 21
    .line 22
    new-instance v0, Ljava/util/HashSet;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->seenMessageIds:Ljava/util/Set;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->context:Landroid/content/Context;

    .line 34
    .line 35
    invoke-static {}, Lcom/optimove/android/optimobile/OptimobileInitProvider;->getAppStateWatcher()Lcom/optimove/android/optimobile/AppStateWatcher;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1, p0}, Lcom/optimove/android/optimobile/AppStateWatcher;->registerListener(Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->TIMEOUT:Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;

    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->handleInterceptorOutcome(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method static synthetic access$000(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->handleInterceptorOutcome(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$100(Lcom/optimove/android/optimobile/OverlayMessagingManager;)Ljava/util/Queue;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->displayQueue:Ljava/util/Queue;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic access$200(Lcom/optimove/android/optimobile/OverlayMessagingManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->maybeShowNext()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$300(Lcom/optimove/android/optimobile/OverlayMessagingManager;JLjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->trackOverlayMessagingRendererEvents(JLjava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$400(Lcom/optimove/android/optimobile/OverlayMessagingManager;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->trackDismissedEvent(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$500(Lcom/optimove/android/optimobile/OverlayMessagingManager;)Lcom/optimove/android/optimobile/OverlayMessagingView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic access$502(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingView;)Lcom/optimove/android/optimobile/OverlayMessagingView;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onMessageLoaded(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingRequestService;->readOverlayMessage(Landroid/content/Context;Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 8
    .line 9
    new-instance v2, Lcom/optimove/android/optimobile/A;

    .line 10
    .line 11
    invoke-direct {v2, p0, p1, v0}, Lcom/optimove/android/optimobile/A;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic d(Lcom/optimove/android/optimobile/OverlayMessagingManager;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object p1, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, Lcom/optimove/android/optimobile/y;

    .line 16
    .line 17
    invoke-direct {v0, p0, p2}, Lcom/optimove/android/optimobile/y;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private handleInterceptorOutcome(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$3;->$SwitchMap$com$optimove$android$optimobile$OverlayMessagingManager$InterceptorOutcome:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->seenMessageIds:Ljava/util/Set;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v0, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getType()Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onSlotCleared(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    invoke-direct {p0, v0, v1, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->trackInterceptedEvent(JLcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getType()Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onSlotCleared(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    invoke-direct {p0, v0, v1, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->trackInterceptedEvent(JLcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->displayQueue:Ljava/util/Queue;

    .line 66
    .line 67
    invoke-interface {v0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->maybeShowNext()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    invoke-direct {p0, v0, v1, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->trackInterceptedEvent(JLcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method private loadMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/optimobile/x;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/optimove/android/optimobile/x;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private maybeShowNext()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->displayQueue:Ljava/util/Queue;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 12
    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/BaseMessageView;->dispose()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lcom/optimove/android/optimobile/OverlayMessagingView;->showMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentActivity:Landroid/app/Activity;

    .line 31
    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    :try_start_0
    sget-object v1, Lcom/optimove/android/optimobile/UrlBuilder$Service;->IAR:Lcom/optimove/android/optimobile/UrlBuilder$Service;

    .line 36
    .line 37
    const-string v2, ""

    .line 38
    .line 39
    invoke-static {v1, v2}, Lcom/optimove/android/optimobile/Optimobile;->urlForService(Lcom/optimove/android/optimobile/UrlBuilder$Service;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1
    :try_end_0
    .catch Lcom/optimove/android/optimobile/Optimobile$PartialInitialisationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    new-instance v2, Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 44
    .line 45
    iget-object v3, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentActivity:Landroid/app/Activity;

    .line 46
    .line 47
    new-instance v4, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;

    .line 48
    .line 49
    invoke-direct {v4, p0}, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;)V

    .line 50
    .line 51
    .line 52
    invoke-direct {v2, v0, v3, v1, v4}, Lcom/optimove/android/optimobile/OverlayMessagingView;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Landroid/app/Activity;Ljava/lang/String;Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 56
    .line 57
    :catch_0
    :cond_3
    :goto_0
    return-void
.end method

.method private onMessageLoaded(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->seenMessageIds:Ljava/util/Set;

    .line 4
    .line 5
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->seenMessageIds:Ljava/util/Set;

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->processMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onSlotCleared(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private processMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->interceptor:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->displayQueue:Ljava/util/Queue;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->maybeShowNext()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;

    .line 21
    .line 22
    invoke-direct {v1, p0, v0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager$1;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->interceptorExecutor:Ljava/util/concurrent/ScheduledExecutorService;

    .line 26
    .line 27
    new-instance v3, Lcom/optimove/android/optimobile/z;

    .line 28
    .line 29
    invoke-direct {v3, p0, v0, p1}, Lcom/optimove/android/optimobile/z;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->interceptor:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;

    .line 33
    .line 34
    invoke-interface {v0}, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;->getTimeoutMs()J

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 39
    .line 40
    invoke-interface {v2, v3, v4, v5, v0}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->interceptor:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;

    .line 44
    .line 45
    invoke-interface {p0, p1, v1}, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;->onMessageLoaded(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptorCallback;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private trackDismissedEvent(J)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "id"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->context:Landroid/content/Context;

    .line 12
    .line 13
    const-string p1, "optimove.om.dismissed"

    .line 14
    .line 15
    invoke-static {p0, p1, v0}, Lcom/optimove/android/optimobile/Optimobile;->trackEventImmediately(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private trackInterceptedEvent(JLcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "outcome"

    .line 7
    .line 8
    invoke-virtual {p3}, Lcom/optimove/android/optimobile/OverlayMessagingManager$InterceptorOutcome;->toEventValue()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    invoke-virtual {v0, v1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    const-string p3, "id"

    .line 16
    .line 17
    invoke-virtual {v0, p3, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->context:Landroid/content/Context;

    .line 21
    .line 22
    const-string p1, "optimove.om.intercepted"

    .line 23
    .line 24
    invoke-static {p0, p1, v0}, Lcom/optimove/android/optimobile/Optimobile;->trackEventImmediately(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    move-exception p0

    .line 29
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private trackOverlayMessagingRendererEvents(JLjava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;

    .line 16
    .line 17
    :try_start_0
    iget-object v1, v0, Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;->data:Lorg/json/JSONObject;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    :goto_1
    move-object v4, v1

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    new-instance v1, Lorg/json/JSONObject;

    .line 24
    .line 25
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :goto_2
    const-string v1, "id"

    .line 30
    .line 31
    invoke-virtual {v4, v1, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->context:Landroid/content/Context;

    .line 35
    .line 36
    iget-object v3, v0, Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;->type:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide v5

    .line 42
    iget-boolean v7, v0, Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;->immediateFlush:Z

    .line 43
    .line 44
    invoke-static/range {v2 .. v7}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;JZ)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catch_0
    move-exception v0

    .line 49
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    return-void
.end method


# virtual methods
.method public activityAvailable(Landroid/app/Activity;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/BaseMessageView;->dispose()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 14
    .line 15
    :cond_0
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentActivity:Landroid/app/Activity;

    .line 16
    .line 17
    :cond_1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->maybeShowNext()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public activityUnavailable(Landroid/app/Activity;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentActivity:Landroid/app/Activity;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/BaseMessageView;->dispose()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->currentView:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
.end method

.method public appEnteredBackground()V
    .locals 0

    .line 1
    return-void
.end method

.method public appEnteredForeground()V
    .locals 0

    .line 1
    return-void
.end method

.method onSlotCleared(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$3;->$SwitchMap$com$optimove$android$optimobile$OverlayMessagingMessage$MessageType:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq p1, v1, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-eq p1, v2, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->immediateSlotCount:I

    .line 18
    .line 19
    sub-int/2addr p1, v1

    .line 20
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->immediateSlotCount:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->sessionSlotCount:I

    .line 28
    .line 29
    sub-int/2addr p1, v1

    .line 30
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->sessionSlotCount:I

    .line 35
    .line 36
    return-void
.end method

.method onTriggerReceived(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingManager$3;->$SwitchMap$com$optimove$android$optimobile$OverlayMessagingMessage$MessageType:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->immediateSlotCount:I

    .line 17
    .line 18
    if-lt v0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    add-int/2addr v0, v1

    .line 22
    iput v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->immediateSlotCount:I

    .line 23
    .line 24
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->loadMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_2
    iget v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->sessionSlotCount:I

    .line 29
    .line 30
    if-lt v0, v1, :cond_3

    .line 31
    .line 32
    :goto_0
    return-void

    .line 33
    :cond_3
    add-int/2addr v0, v1

    .line 34
    iput v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->sessionSlotCount:I

    .line 35
    .line 36
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->loadMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method setInterceptor(Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager;->interceptor:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;

    .line 2
    .line 3
    return-void
.end method
