.class public Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;,
        Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptorCallback;
    }
.end annotation


# static fields
.field private static shared:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;


# instance fields
.field private final application:Landroid/app/Application;

.field private final manager:Lcom/optimove/android/optimobile/OverlayMessagingManager;

.field private final sessionLengthHours:J

.field private sessionManager:Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;


# direct methods
.method private constructor <init>(Landroid/app/Application;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->application:Landroid/app/Application;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->sessionLengthHours:J

    .line 7
    .line 8
    new-instance p2, Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 9
    .line 10
    invoke-direct {p2, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->manager:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->manager:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;->SESSION:Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onTriggerReceived(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->startSessionManager()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->shared:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "OptimoveOverlayMessaging is not initialized"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method static initialize(Landroid/app/Application;LU5/f;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;

    .line 2
    .line 3
    invoke-virtual {p1}, LU5/f;->C()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    int-to-long v1, v1

    .line 8
    invoke-direct {v0, p0, v1, v2}, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;-><init>(Landroid/app/Application;J)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->shared:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;

    .line 12
    .line 13
    invoke-virtual {p1}, LU5/f;->j0()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->shared:Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->startSessionManager()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private startSessionManager()V
    .locals 5

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/v;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/v;-><init>(Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->application:Landroid/app/Application;

    .line 9
    .line 10
    iget-wide v3, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->sessionLengthHours:J

    .line 11
    .line 12
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;-><init>(Landroid/content/Context;JLcom/optimove/android/optimobile/OverlayMessagingSessionManager$Listener;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->sessionManager:Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method onCredentialsAvailable()V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/optimobile/w;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/optimove/android/optimobile/w;-><init>(Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method onPushTriggerReceived()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->manager:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;->IMMEDIATE:Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onTriggerReceived(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public resetSession()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->sessionManager:Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->resetSession()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setInterceptor(Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->manager:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->setInterceptor(Lcom/optimove/android/optimobile/OptimoveOverlayMessaging$OverlayMessagingInterceptor;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
