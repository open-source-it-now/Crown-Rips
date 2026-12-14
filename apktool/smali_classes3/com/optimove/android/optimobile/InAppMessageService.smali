.class Lcom/optimove/android/optimobile/InAppMessageService;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/InAppMessageService$ReadAndPresentMessagesRunnable;
    }
.end annotation


# static fields
.field private static final PRESENTED_WHEN_IMMEDIATELY:Ljava/lang/String; = "immediately"

.field private static final PRESENTED_WHEN_NEXT_OPEN:Ljava/lang/String; = "next-open"

.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.InAppMessageService"

.field private static final pendingTickleIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/optimove/android/optimobile/InAppMessageService;->pendingTickleIds:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Landroid/content/Context;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->fetch(Landroid/content/Context;Z)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$000()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/InAppMessageService;->pendingTickleIds:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic access$100(Landroid/content/Context;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->maybeDoExtraFetch(Landroid/content/Context;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static clearAllMessages(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$ClearDbRunnable;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/InAppContract$ClearDbRunnable;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static clearNotification(Landroid/content/Context;I)V
    .locals 1

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/app/NotificationManager;

    .line 8
    .line 9
    const-string v0, "optimobile"

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method static deleteMessageFromInbox(Landroid/content/Context;I)Z
    .locals 3

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v1, "type"

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 10
    .line 11
    .line 12
    const-string v1, "id"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    const-string v1, "k.message.inbox.deleted"

    .line 18
    .line 19
    invoke-static {p0, v1, v0}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->clearNotification(Landroid/content/Context;I)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$DeleteInAppInboxMessageCallable;

    .line 31
    .line 32
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/InAppContract$DeleteInAppInboxMessageCallable;-><init>(Landroid/content/Context;I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 36
    .line 37
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 42
    .line 43
    :try_start_1
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ljava/lang/Boolean;
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1

    .line 48
    .line 49
    move-object p1, p0

    .line 50
    goto :goto_1

    .line 51
    :catch_1
    move-exception p0

    .line 52
    sget-object v0, Lcom/optimove/android/optimobile/InAppMessageService;->TAG:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-static {v0, p0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :goto_1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->maybeRunInboxUpdatedHandler(Z)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    return p0
.end method

.method static fetch(Landroid/content/Context;Z)Z
    .locals 7

    .line 1
    const-string v0, "optimobile_prefs"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v2, "in_app_last_sync_time"

    .line 9
    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    invoke-interface {v0, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v5

    .line 16
    cmp-long v0, v5, v3

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/util/Date;

    .line 23
    .line 24
    invoke-direct {v0, v5, v6}, Ljava/util/Date;-><init>(J)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/InAppRequestService;->readInAppMessages(Landroid/content/Context;Ljava/util/Date;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    return v1

    .line 34
    :cond_1
    invoke-static {p0, v0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->showFetchedMessages(Landroid/content/Context;Ljava/util/List;Z)V

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    return p0
.end method

.method static handleMessageClosed(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 1

    .line 1
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->updateDismissedAt(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/InAppMessageService;->trackDismissedEvent(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->clearNotification(Landroid/content/Context;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method static handleMessageOpened(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getReadAt()Ljava/util/Date;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-static {p0, v0, v2}, Lcom/optimove/android/optimobile/InAppMessageService;->markInboxItemRead(Landroid/content/Context;IZ)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getInbox()Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, v2}, Lcom/optimove/android/optimobile/OptimoveInApp;->maybeRunInboxUpdatedHandler(Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    new-instance p1, Lorg/json/JSONObject;

    .line 30
    .line 31
    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    .line 32
    .line 33
    .line 34
    :try_start_0
    const-string v1, "type"

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    const-string v1, "id"

    .line 41
    .line 42
    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 43
    .line 44
    .line 45
    const-string v0, "k.message.opened"

    .line 46
    .line 47
    invoke-static {p0, v0, p1}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :catch_0
    move-exception p0

    .line 52
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method static handleMessageSuppressed(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->updateDismissedAt(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->clearNotification(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method static markAllInboxItemsAsRead(Landroid/content/Context;)Z
    .locals 7

    .line 1
    invoke-static {p0}, Lcom/optimove/android/optimobile/InAppMessageService;->readInboxItems(Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v4, v1

    .line 12
    move v3, v2

    .line 13
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    if-eqz v5, :cond_3

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    check-cast v5, Lcom/optimove/android/optimobile/InAppInboxItem;

    .line 24
    .line 25
    invoke-virtual {v5}, Lcom/optimove/android/optimobile/InAppInboxItem;->isRead()Z

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    if-eqz v6, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v5}, Lcom/optimove/android/optimobile/InAppInboxItem;->getId()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    invoke-static {p0, v5, v1}, Lcom/optimove/android/optimobile/InAppMessageService;->markInboxItemRead(Landroid/content/Context;IZ)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-nez v3, :cond_2

    .line 43
    .line 44
    move v3, v1

    .line 45
    :cond_2
    if-nez v5, :cond_0

    .line 46
    .line 47
    move v4, v2

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0, v3}, Lcom/optimove/android/optimobile/OptimoveInApp;->maybeRunInboxUpdatedHandler(Z)V

    .line 54
    .line 55
    .line 56
    return v4
.end method

.method static markInboxItemRead(Landroid/content/Context;IZ)Z
    .locals 3

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$MarkInAppInboxMessageAsReadCallable;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/InAppContract$MarkInAppInboxMessageAsReadCallable;-><init>(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    invoke-interface {v1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Ljava/lang/Boolean;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    move-object v1, p2

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p2

    .line 25
    sget-object v0, Lcom/optimove/android/optimobile/InAppMessageService;->TAG:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {v0, p2}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-nez p2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_1
    new-instance p2, Lorg/json/JSONObject;

    .line 46
    .line 47
    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    .line 48
    .line 49
    .line 50
    :try_start_1
    const-string v0, "type"

    .line 51
    .line 52
    const/4 v2, 0x2

    .line 53
    invoke-virtual {p2, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 54
    .line 55
    .line 56
    const-string v0, "id"

    .line 57
    .line 58
    invoke-virtual {p2, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 59
    .line 60
    .line 61
    const-string v0, "k.message.read"

    .line 62
    .line 63
    invoke-static {p0, v0, p2}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catch_1
    move-exception p2

    .line 68
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 69
    .line 70
    .line 71
    :goto_1
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->clearNotification(Landroid/content/Context;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    return p0
.end method

.method private static maybeDoExtraFetch(Landroid/content/Context;Z)V
    .locals 6

    .line 1
    const-string v0, "optimobile_prefs"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "in_app_last_sync_time"

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    new-instance v5, Ljava/util/Date;

    .line 21
    .line 22
    invoke-direct {v5}, Ljava/util/Date;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v4, v5}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 26
    .line 27
    .line 28
    cmp-long v2, v0, v2

    .line 29
    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    const-wide/32 v2, 0x36ee80

    .line 33
    .line 34
    .line 35
    add-long/2addr v0, v2

    .line 36
    invoke-virtual {v4}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    cmp-long v0, v0, v2

    .line 41
    .line 42
    if-gez v0, :cond_0

    .line 43
    .line 44
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 45
    .line 46
    new-instance v1, Lcom/optimove/android/optimobile/r;

    .line 47
    .line 48
    invoke-direct {v1, p0, p1}, Lcom/optimove/android/optimobile/r;-><init>(Landroid/content/Context;Z)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method static presentMessage(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppInboxItem;)Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;
    .locals 4

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->getDisplayMode()LU5/f$e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LU5/f$e;->b:LU5/f$e;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;->PAUSED:Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppInboxItem;->getId()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, p0, v1}, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;-><init>(Landroid/content/Context;I)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lcom/optimove/android/optimobile/InAppMessage;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    if-nez p0, :cond_1

    .line 36
    .line 37
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;->FAILED:Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_1
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppInboxItem;->getAvailableTo()Ljava/util/Date;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppInboxItem;->getAvailableTo()Ljava/util/Date;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    new-instance p1, Ljava/util/Date;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 60
    .line 61
    .line 62
    move-result-wide v2

    .line 63
    cmp-long p1, v0, v2

    .line 64
    .line 65
    if-gez p1, :cond_2

    .line 66
    .line 67
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;->FAILED_EXPIRED:Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;

    .line 68
    .line 69
    return-object p0

    .line 70
    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-virtual {p0, p1, v0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessages(Ljava/util/List;Ljava/util/List;)V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;->PRESENTED:Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;

    .line 85
    .line 86
    return-object p0

    .line 87
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;->FAILED:Lcom/optimove/android/optimobile/OptimoveInApp$InboxMessagePresentationResult;

    .line 88
    .line 89
    return-object p0
.end method

.method static readAndPresentMessages(Landroid/content/Context;ZLjava/lang/Integer;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/InAppMessageService$ReadAndPresentMessagesRunnable;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/optimove/android/optimobile/InAppMessageService$ReadAndPresentMessagesRunnable;-><init>(Landroid/content/Context;ZLjava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method static readInboxItems(Landroid/content/Context;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppInboxItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxCallable;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxCallable;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :catch_0
    new-instance p0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method private static showFetchedMessages(Landroid/content/Context;Ljava/util/List;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;Z)V"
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
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/optimove/android/optimobile/InAppMessage;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppMessage;->getDismissedAt()Ljava/util/Date;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppMessage;->getInboxDeletedAt()Ljava/util/Date;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    :cond_2
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-static {p0, v1}, Lcom/optimove/android/optimobile/InAppMessageService;->clearNotification(Landroid/content/Context;I)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$SaveInAppMessagesCallable;

    .line 45
    .line 46
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/InAppContract$SaveInAppMessagesCallable;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/optimove/android/optimobile/InAppSaveResult;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppSaveResult;->getItemsToPresent()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppSaveResult;->getDeliveredIds()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppSaveResult;->getDeletedIds()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppSaveResult;->wasInboxUpdated()Z

    .line 68
    .line 69
    .line 70
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_4

    .line 80
    .line 81
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-static {p0, v4}, Lcom/optimove/android/optimobile/InAppMessageService;->clearNotification(Landroid/content/Context;I)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v3, v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->maybeRunInboxUpdatedHandler(Z)V

    .line 100
    .line 101
    .line 102
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageService;->storeLastSyncTime(Landroid/content/Context;Ljava/util/List;)V

    .line 103
    .line 104
    .line 105
    invoke-static {p0, v2}, Lcom/optimove/android/optimobile/InAppMessageService;->trackDeliveredEvents(Landroid/content/Context;Ljava/util/List;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_a

    .line 122
    .line 123
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Lcom/optimove/android/optimobile/InAppMessage;

    .line 128
    .line 129
    sget-object v1, Lcom/optimove/android/optimobile/InAppMessageService;->pendingTickleIds:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    :cond_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_7

    .line 140
    .line 141
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    check-cast v2, Ljava/lang/Integer;

    .line 146
    .line 147
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-ne v3, v2, :cond_6

    .line 156
    .line 157
    const/4 v1, 0x1

    .line 158
    goto :goto_3

    .line 159
    :cond_7
    const/4 v1, 0x0

    .line 160
    :goto_3
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getPresentedWhen()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    const-string v3, "immediately"

    .line 165
    .line 166
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-nez v2, :cond_9

    .line 171
    .line 172
    if-eqz p2, :cond_8

    .line 173
    .line 174
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getPresentedWhen()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    const-string v3, "next-open"

    .line 179
    .line 180
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-nez v2, :cond_9

    .line 185
    .line 186
    :cond_8
    if-eqz v1, :cond_5

    .line 187
    .line 188
    :cond_9
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_a
    sget-object p1, Lcom/optimove/android/optimobile/OptimoveInApp;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 193
    .line 194
    new-instance p2, Ljava/util/ArrayList;

    .line 195
    .line 196
    sget-object v0, Lcom/optimove/android/optimobile/InAppMessageService;->pendingTickleIds:Ljava/util/List;

    .line 197
    .line 198
    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, p0, p2}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->presentMessages(Ljava/util/List;Ljava/util/List;)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :catch_0
    move-exception p0

    .line 209
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 210
    .line 211
    .line 212
    return-void
.end method

.method private static storeLastSyncTime(Landroid/content/Context;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessage;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    check-cast v1, Lcom/optimove/android/optimobile/InAppMessage;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppMessage;->getUpdatedAt()Ljava/util/Date;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_1

    .line 18
    .line 19
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/optimove/android/optimobile/InAppMessage;

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/optimove/android/optimobile/InAppMessage;->getUpdatedAt()Ljava/util/Date;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3, v1}, Ljava/util/Date;->after(Ljava/util/Date;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    move-object v1, v3

    .line 36
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const-string p1, "optimobile_prefs"

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string p1, "in_app_last_sync_time"

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    invoke-interface {p0, p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 56
    .line 57
    .line 58
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private static trackDeliveredEvents(Landroid/content/Context;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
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
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Integer;

    .line 16
    .line 17
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "type"

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    const-string v2, "id"

    .line 29
    .line 30
    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    const-string v0, "k.message.delivered"

    .line 34
    .line 35
    invoke-static {p0, v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-void
.end method

.method private static trackDismissedEvent(Landroid/content/Context;I)V
    .locals 3

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v1, "type"

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 10
    .line 11
    .line 12
    const-string v1, "id"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    const-string p1, "k.message.dismissed"

    .line 18
    .line 19
    invoke-static {p0, p1, v0}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception p0

    .line 24
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private static updateDismissedAt(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/Date;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lcom/optimove/android/optimobile/InAppMessage;->setDismissedAt(Ljava/util/Date;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/optimove/android/optimobile/InAppContract$TrackMessageDismissedRunnable;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/InAppContract$TrackMessageDismissedRunnable;-><init>(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 15
    .line 16
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 17
    .line 18
    .line 19
    return-void
.end method
