.class public Lcom/optimove/android/optimobile/SessionHelper;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;


# static fields
.field private static final EVENT_TYPE_FOREGROUND:Ljava/lang/String; = "k.fg"

.field static startNewSession:Ljava/util/concurrent/atomic/AtomicBoolean;


# instance fields
.field private final mContextRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/optimove/android/optimobile/SessionHelper;->startNewSession:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/optimove/android/optimobile/SessionHelper;->mContextRef:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    invoke-static {}, Lcom/optimove/android/optimobile/OptimobileInitProvider;->getAppStateWatcher()Lcom/optimove/android/optimobile/AppStateWatcher;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, p0}, Lcom/optimove/android/optimobile/AppStateWatcher;->registerListener(Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic a(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-static {p0}, Landroidx/work/x;->g(Landroid/content/Context;)Landroidx/work/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/optimove/android/optimobile/AnalyticsBackgroundEventWorker;->TAG:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroidx/work/x;->a(Ljava/lang/String;)Landroidx/work/p;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic b(Landroidx/work/e;Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/work/o$a;

    .line 6
    .line 7
    const-class v2, Lcom/optimove/android/optimobile/AnalyticsBackgroundEventWorker;

    .line 8
    .line 9
    invoke-direct {v1, v2}, Landroidx/work/o$a;-><init>(Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, LU5/f;->H()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    int-to-long v2, v0

    .line 17
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 18
    .line 19
    invoke-virtual {v1, v2, v3, v0}, Landroidx/work/y$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/y$a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/work/o$a;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroidx/work/y$a;->g(Landroidx/work/e;)Landroidx/work/y$a;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Landroidx/work/o$a;

    .line 30
    .line 31
    invoke-static {p1}, Landroidx/work/x;->g(Landroid/content/Context;)Landroidx/work/x;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object v0, Lcom/optimove/android/optimobile/AnalyticsBackgroundEventWorker;->TAG:Ljava/lang/String;

    .line 36
    .line 37
    sget-object v1, Landroidx/work/g;->a:Landroidx/work/g;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/work/y$a;->b()Landroidx/work/y;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Landroidx/work/o;

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1, p0}, Landroidx/work/x;->e(Ljava/lang/String;Landroidx/work/g;Landroidx/work/o;)Landroidx/work/p;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private checkNotificationEnablementForStatusChange()V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/SessionHelper;->mContextRef:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v0, "optimobile_prefs"

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v2, "notifications_enabled"

    .line 20
    .line 21
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {p0}, Landroidx/core/app/n;->d(Landroid/content/Context;)Landroidx/core/app/n;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Landroidx/core/app/n;->a()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-ne v1, v3, :cond_1

    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :cond_1
    invoke-static {p0, v3}, Lcom/optimove/android/optimobile/Optimobile;->notificationEnablementStatusChanged(Landroid/content/Context;Z)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 44
    .line 45
    .line 46
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private isLaunchActivity(Landroid/content/Context;Landroid/app/Activity;)Z
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, v0}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    return p0

    .line 24
    :cond_1
    invoke-virtual {p2}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    if-nez p2, :cond_2

    .line 29
    .line 30
    return p0

    .line 31
    :cond_2
    invoke-virtual {p1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p2}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p1, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    :catch_0
    return p0
.end method


# virtual methods
.method public activityAvailable(Landroid/app/Activity;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/SessionHelper;->mContextRef:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, Lcom/optimove/android/optimobile/SessionHelper;->startNewSession:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-direct {p0, v0, p1}, Lcom/optimove/android/optimobile/SessionHelper;->isLaunchActivity(Landroid/content/Context;Landroid/app/Activity;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    sget-object p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->nonContinuationLinkCheckedForSession:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 30
    .line 31
    .line 32
    :cond_1
    const-string p0, "k.fg"

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-static {v0, p0, p1}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 39
    .line 40
    new-instance p1, Lcom/optimove/android/optimobile/L;

    .line 41
    .line 42
    invoke-direct {p1, v0}, Lcom/optimove/android/optimobile/L;-><init>(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 46
    .line 47
    .line 48
    :cond_2
    :goto_0
    return-void
.end method

.method public activityUnavailable(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public appEnteredBackground()V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/SessionHelper;->mContextRef:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Landroidx/work/e$a;

    .line 13
    .line 14
    invoke-direct {v0}, Landroidx/work/e$a;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "ts"

    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-virtual {v0, v1, v2, v3}, Landroidx/work/e$a;->d(Ljava/lang/String;J)Landroidx/work/e$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroidx/work/e$a;->a()Landroidx/work/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    new-instance v2, Lcom/optimove/android/optimobile/M;

    .line 34
    .line 35
    invoke-direct {v2, v0, p0}, Lcom/optimove/android/optimobile/M;-><init>(Landroidx/work/e;Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public appEnteredForeground()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/SessionHelper;->checkNotificationEnablementForStatusChange()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
