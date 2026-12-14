.class Lio/sentry/android/core/AppState$LifecycleObserver$a;
.super Ljava/util/concurrent/CopyOnWriteArrayList;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/android/core/AppState$LifecycleObserver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lio/sentry/android/core/AppState$LifecycleObserver;


# direct methods
.method constructor <init>(Lio/sentry/android/core/AppState$LifecycleObserver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/core/AppState$LifecycleObserver$a;->a:Lio/sentry/android/core/AppState$LifecycleObserver;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lio/sentry/android/core/AppState$a;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    iget-object v2, p0, Lio/sentry/android/core/AppState$LifecycleObserver$a;->a:Lio/sentry/android/core/AppState$LifecycleObserver;

    .line 8
    .line 9
    iget-object v2, v2, Lio/sentry/android/core/AppState$LifecycleObserver;->b:Lio/sentry/android/core/AppState;

    .line 10
    .line 11
    invoke-static {v2}, Lio/sentry/android/core/AppState;->h(Lio/sentry/android/core/AppState;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lio/sentry/android/core/AppState$a;->c()V

    .line 22
    .line 23
    .line 24
    return v0

    .line 25
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 26
    .line 27
    iget-object p0, p0, Lio/sentry/android/core/AppState$LifecycleObserver$a;->a:Lio/sentry/android/core/AppState$LifecycleObserver;

    .line 28
    .line 29
    iget-object p0, p0, Lio/sentry/android/core/AppState$LifecycleObserver;->b:Lio/sentry/android/core/AppState;

    .line 30
    .line 31
    invoke-static {p0}, Lio/sentry/android/core/AppState;->h(Lio/sentry/android/core/AppState;)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v1, p0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    invoke-interface {p1}, Lio/sentry/android/core/AppState$a;->g()V

    .line 42
    .line 43
    .line 44
    :cond_1
    return v0
.end method

.method public bridge synthetic add(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lio/sentry/android/core/AppState$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/sentry/android/core/AppState$LifecycleObserver$a;->a(Lio/sentry/android/core/AppState$a;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
