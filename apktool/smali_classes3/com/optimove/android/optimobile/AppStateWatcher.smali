.class Lcom/optimove/android/optimobile/AppStateWatcher;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.AppStateWatcher"


# instance fields
.field private appInForeground:Z

.field private currentActivityRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private final listeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;",
            ">;"
        }
    .end annotation
.end field

.field private runningActivities:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->listeners:Ljava/util/List;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->currentActivityRef:Ljava/lang/ref/WeakReference;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->appInForeground:Z

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/AppStateWatcher;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->runningActivities:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->appInForeground:Z

    .line 7
    .line 8
    iget-object p0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->listeners:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;

    .line 25
    .line 26
    sget-object v1, Lcom/optimove/android/optimobile/AppStateWatcher;->TAG:Ljava/lang/String;

    .line 27
    .line 28
    const-string v2, "appEnteredBackground"

    .line 29
    .line 30
    invoke-static {v1, v2}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;->appEnteredBackground()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method

.method private isOptimobileInvisibleActivity(Landroid/app/Activity;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-class p1, Lcom/optimove/android/optimobile/PushOpenInvisibleActivity;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/AppStateWatcher;->isOptimobileInvisibleActivity(Landroid/app/Activity;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    sget-object v0, Lcom/optimove/android/optimobile/AppStateWatcher;->TAG:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "activityUnavailable"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->listeners:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;

    .line 32
    .line 33
    invoke-interface {v0, p1}, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;->activityUnavailable(Landroid/app/Activity;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :goto_1
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->runningActivities:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, -0x1

    .line 4
    .line 5
    iput p1, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->runningActivities:I

    .line 6
    .line 7
    sget-object p1, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 8
    .line 9
    new-instance v0, Lcom/optimove/android/optimobile/a;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/a;-><init>(Lcom/optimove/android/optimobile/AppStateWatcher;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v1, 0x2bc

    .line 15
    .line 16
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->runningActivities:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->runningActivities:I

    .line 6
    .line 7
    if-ne v1, v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->appInForeground:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/optimove/android/optimobile/AppStateWatcher;->TAG:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "appEnteredForeground"

    .line 16
    .line 17
    invoke-static {v0, v2}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-boolean v1, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->appInForeground:Z

    .line 21
    .line 22
    iget-object v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->listeners:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;

    .line 39
    .line 40
    invoke-interface {v1}, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;->appEnteredForeground()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->currentActivityRef:Ljava/lang/ref/WeakReference;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroid/app/Activity;

    .line 51
    .line 52
    if-eq v0, p1, :cond_1

    .line 53
    .line 54
    sget-object v0, Lcom/optimove/android/optimobile/AppStateWatcher;->TAG:Ljava/lang/String;

    .line 55
    .line 56
    const-string v1, "activityAvailable"

    .line 57
    .line 58
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 62
    .line 63
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->currentActivityRef:Ljava/lang/ref/WeakReference;

    .line 67
    .line 68
    iget-object p0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->listeners:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;

    .line 85
    .line 86
    invoke-interface {v0, p1}, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;->activityAvailable(Landroid/app/Activity;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_1
    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method registerListener(Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->listeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->appInForeground:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;->appEnteredForeground()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->currentActivityRef:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroid/app/Activity;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-interface {p1, p0}, Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;->activityAvailable(Landroid/app/Activity;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public unregisterListener(Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/AppStateWatcher;->listeners:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
