.class public Lcom/optimove/android/optimobile/OptimoveInApp;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;,
        Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxUpdatedHandler;,
        Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;
    }
.end annotation


# static fields
.field static presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

.field private static shared:Lcom/optimove/android/optimobile/OptimoveInApp;


# instance fields
.field private final application:Landroid/app/Application;

.field inAppDeepLinkHandler:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;

.field private inAppMessageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

.field private inboxUpdatedHandler:Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxUpdatedHandler;


# direct methods
.method private constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->inAppDeepLinkHandler:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->inAppMessageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a()V
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->cancelCurrentPresentationQueue()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/OptimoveInApp;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/InAppMessageService;->fetch(Landroid/content/Context;Z)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private clearLastSyncTime(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string p0, "optimobile_prefs"

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, p0, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "in_app_last_sync_time"

    .line 13
    .line 14
    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private clearPresentationQueueOnUiThread()V
    .locals 1

    .line 1
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v0, Lcom/optimove/android/optimobile/t;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/optimove/android/optimobile/t;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private fetchMessages()V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/optimobile/u;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/optimove/android/optimobile/u;-><init>(Lcom/optimove/android/optimobile/OptimoveInApp;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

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
    const-string v1, "OptimoveInApp is not initialized"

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
    new-instance v0, Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/OptimoveInApp;-><init>(Landroid/app/Application;)V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 7
    .line 8
    invoke-virtual {p1}, LU5/f;->x()LU5/f$d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    sget-object v2, LU5/f$d;->a:LU5/f$d;

    .line 19
    .line 20
    if-ne v0, v2, :cond_0

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    sget-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-direct {v0, v1}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateInAppEnablementFlags(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    if-nez v0, :cond_1

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    sget-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {v0, v1}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateInAppEnablementFlags(Z)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppMessageService;->clearAllMessages(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    sget-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 45
    .line 46
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->clearLastSyncTime(Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    new-instance v0, Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 50
    .line 51
    invoke-virtual {p1}, LU5/f;->y()LU5/f$e;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;-><init>(Landroid/content/Context;LU5/f$e;)V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 59
    .line 60
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 61
    .line 62
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->inAppMessageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 63
    .line 64
    if-eqz p0, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->setInAppMessageInterceptor(Lcom/optimove/android/optimobile/InAppMessageInterceptor;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp;->shared:Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 70
    .line 71
    invoke-direct {p0, v1}, Lcom/optimove/android/optimobile/OptimoveInApp;->toggleInAppMessageMonitoring(Z)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method private toggleInAppMessageMonitoring(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/optimove/android/optimobile/InAppSyncWorker;->startPeriodicFetches(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->fetchMessages()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppSyncWorker;->cancelPeriodicFetches(Landroid/app/Application;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private updateInAppEnablementFlags(Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateRemoteInAppEnablementFlag(Z)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateLocalInAppEnablementFlag(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private updateLocalInAppEnablementFlag(Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 2
    .line 3
    const-string v0, "optimobile_prefs"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "in_app_enabled"

    .line 15
    .line 16
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private updateRemoteInAppEnablementFlag(Z)V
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
    const-string v1, "consented"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 13
    .line 14
    const-string v0, "k.inApp.statusUpdated"

    .line 15
    .line 16
    invoke-static {p0, v0, p1}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public deleteMessageFromInbox(Lcom/optimove/android/optimobile/InAppInboxItem;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppInboxItem;->getId()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->deleteMessageFromInbox(Landroid/content/Context;I)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public getInboxItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppInboxItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 8
    .line 9
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppMessageService;->readInboxItems(Landroid/content/Context;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    const-string v0, "Optimobile: It is only possible to read In App inbox if In App messaging is enabled"

    .line 17
    .line 18
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public getInboxSummaryAsync(Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;-><init>(Landroid/content/Context;Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method handleInAppUserChange(Landroid/content/Context;LU5/f;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->clearPresentationQueueOnUiThread()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/optimove/android/optimobile/InAppMessageService;->clearAllMessages(Landroid/content/Context;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp;->clearLastSyncTime(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, LU5/f;->x()LU5/f$d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    sget-object p2, LU5/f$d;->b:LU5/f$d;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-ne p1, p2, :cond_0

    .line 18
    .line 19
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateLocalInAppEnablementFlag(Z)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->toggleInAppMessageMonitoring(Z)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object p2, LU5/f$d;->a:LU5/f$d;

    .line 27
    .line 28
    if-ne p1, p2, :cond_1

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateRemoteInAppEnablementFlag(Z)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->fetchMessages()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    if-nez p1, :cond_2

    .line 39
    .line 40
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateRemoteInAppEnablementFlag(Z)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method isInAppEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 2
    .line 3
    const-string v0, "optimobile_prefs"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "in_app_enabled"

    .line 11
    .line 12
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public markAllInboxItemsAsRead()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppMessageService;->markAllInboxItemsAsRead(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public markAsRead(Lcom/optimove/android/optimobile/InAppInboxItem;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppInboxItem;->isRead()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppInboxItem;->getId()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-static {v0, p1, v1}, Lcom/optimove/android/optimobile/InAppMessageService;->markInboxItemRead(Landroid/content/Context;IZ)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp;->maybeRunInboxUpdatedHandler(Z)V

    .line 21
    .line 22
    .line 23
    return p1
.end method

.method maybeRunInboxUpdatedHandler(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->inboxUpdatedHandler:Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxUpdatedHandler;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p1, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_1
    :goto_0
    return-void
.end method

.method onCredentialsAvailable()V
    .locals 0

    .line 1
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->retryPresentingMessages()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public presentInboxMessage(Lcom/optimove/android/optimobile/InAppInboxItem;)Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 8
    .line 9
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->presentMessage(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppInboxItem;)Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    const-string p1, "Optimobile: It is only possible to present In App inbox if In App messaging is enabled"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public setDeepLinkHandler(Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->inAppDeepLinkHandler:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayMode(LU5/f$e;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->setDisplayMode(LU5/f$e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setInAppMessageInterceptor(Lcom/optimove/android/optimobile/InAppMessageInterceptor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->inAppMessageInterceptor:Lcom/optimove/android/optimobile/InAppMessageInterceptor;

    .line 2
    .line 3
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->setInAppMessageInterceptor(Lcom/optimove/android/optimobile/InAppMessageInterceptor;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setOnInboxUpdated(Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxUpdatedHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->inboxUpdatedHandler:Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxUpdatedHandler;

    .line 2
    .line 3
    return-void
.end method

.method public updateConsentForUser(Z)V
    .locals 2

    .line 1
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LU5/f;->x()LU5/f$d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LU5/f$d;->b:LU5/f$d;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eq p1, v0, :cond_0

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OptimoveInApp;->clearPresentationQueueOnUiThread()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/optimove/android/optimobile/InAppMessageService;->clearAllMessages(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/optimove/android/optimobile/OptimoveInApp;->application:Landroid/app/Application;

    .line 28
    .line 29
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->clearLastSyncTime(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp;->updateInAppEnablementFlags(Z)V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp;->toggleInAppMessageMonitoring(Z)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void

    .line 39
    :cond_1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 40
    .line 41
    const-string p1, "Optimobile: It is only possible to update In App consent for user if consent strategy is set to EXPLICIT_BY_USER"

    .line 42
    .line 43
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0
.end method
