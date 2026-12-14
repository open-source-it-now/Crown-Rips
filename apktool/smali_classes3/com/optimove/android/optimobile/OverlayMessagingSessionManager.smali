.class Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/OverlayMessagingSessionManager$Listener;
    }
.end annotation


# static fields
.field private static final KEY_LAST_SESSION_START:Ljava/lang/String; = "last_session_start"

.field private static final PREFS_FILE:Ljava/lang/String; = "optimove_overlay_messaging"

.field private static final SCHEDULE_BUFFER_MS:J = 0x3e8L


# instance fields
.field private appInForeground:Z

.field private final handler:Landroid/os/Handler;

.field private final listener:Lcom/optimove/android/optimobile/OverlayMessagingSessionManager$Listener;

.field private final prefs:Landroid/content/SharedPreferences;

.field private final sessionLengthMs:J

.field private final ticker:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Landroid/content/Context;JLcom/optimove/android/optimobile/OverlayMessagingSessionManager$Listener;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager$1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager$1;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->ticker:Ljava/lang/Runnable;

    .line 10
    .line 11
    new-instance v0, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->handler:Landroid/os/Handler;

    .line 21
    .line 22
    const-wide/32 v0, 0x36ee80

    .line 23
    .line 24
    .line 25
    mul-long/2addr p2, v0

    .line 26
    iput-wide p2, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->sessionLengthMs:J

    .line 27
    .line 28
    iput-object p4, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->listener:Lcom/optimove/android/optimobile/OverlayMessagingSessionManager$Listener;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string p2, "optimove_overlay_messaging"

    .line 35
    .line 36
    const/4 p3, 0x0

    .line 37
    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->prefs:Landroid/content/SharedPreferences;

    .line 42
    .line 43
    invoke-static {}, Lcom/optimove/android/optimobile/OptimobileInitProvider;->getAppStateWatcher()Lcom/optimove/android/optimobile/AppStateWatcher;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1, p0}, Lcom/optimove/android/optimobile/AppStateWatcher;->registerListener(Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method static synthetic access$000(Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->startNewSession()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$100(Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->scheduleNextTick()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private scheduleNextTick()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->prefs:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v1, "last_session_start"

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-wide v4, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->sessionLengthMs:J

    .line 12
    .line 13
    add-long/2addr v0, v4

    .line 14
    const-wide/16 v4, 0x3e8

    .line 15
    .line 16
    add-long/2addr v0, v4

    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    sub-long/2addr v0, v4

    .line 22
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iget-object v2, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->handler:Landroid/os/Handler;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->ticker:Ljava/lang/Runnable;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->handler:Landroid/os/Handler;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->ticker:Ljava/lang/Runnable;

    .line 36
    .line 37
    invoke-virtual {v2, p0, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method private startNewSession()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->prefs:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "last_session_start"

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->listener:Lcom/optimove/android/optimobile/OverlayMessagingSessionManager$Listener;

    .line 21
    .line 22
    invoke-interface {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager$Listener;->onSessionStarted()V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public activityAvailable(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public activityUnavailable(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public appEnteredBackground()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->appInForeground:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->handler:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->ticker:Ljava/lang/Runnable;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public appEnteredForeground()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->appInForeground:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->prefs:Landroid/content/SharedPreferences;

    .line 5
    .line 6
    const-string v2, "last_session_start"

    .line 7
    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    invoke-interface {v1, v2, v3, v4}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    cmp-long v3, v1, v3

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    move v3, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, v4

    .line 22
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v5

    .line 26
    sub-long/2addr v5, v1

    .line 27
    iget-wide v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->sessionLengthMs:J

    .line 28
    .line 29
    cmp-long v1, v5, v1

    .line 30
    .line 31
    if-ltz v1, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v0, v4

    .line 35
    :goto_1
    if-nez v3, :cond_2

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    :cond_2
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->startNewSession()V

    .line 40
    .line 41
    .line 42
    :cond_3
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->scheduleNextTick()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method resetSession()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->prefs:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "last_session_start"

    .line 8
    .line 9
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->appInForeground:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->handler:Landroid/os/Handler;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->ticker:Ljava/lang/Runnable;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->startNewSession()V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/optimove/android/optimobile/OverlayMessagingSessionManager;->scheduleNextTick()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
