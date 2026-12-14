.class public final LF3/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF3/g$a;,
        LF3/g$b;
    }
.end annotation


# static fields
.field private static final j:LF3/g$a;


# instance fields
.field private final a:LF3/h;

.field private final b:LF3/g$b;

.field private final c:Ljava/util/Queue;

.field private final d:Ljava/util/Queue;

.field private final e:Ljava/util/Queue;

.field private f:Z

.field private g:J

.field private h:J

.field private i:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF3/g$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF3/g$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF3/g;->j:LF3/g$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LF3/h;LF3/g$b;)V
    .locals 1

    .line 1
    const-string v0, "mountingManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "itemDispatchListener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LF3/g;->a:LF3/h;

    .line 15
    .line 16
    iput-object p2, p0, LF3/g;->b:LF3/g$b;

    .line 17
    .line 18
    new-instance p1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LF3/g;->c:Ljava/util/Queue;

    .line 24
    .line 25
    new-instance p1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LF3/g;->d:Ljava/util/Queue;

    .line 31
    .line 32
    new-instance p1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LF3/g;->e:Ljava/util/Queue;

    .line 38
    .line 39
    return-void
.end method

.method public static synthetic a(Ljava/util/List;Lkotlin/jvm/functions/Function1;LF3/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LF3/g;->n(Ljava/util/List;Lkotlin/jvm/functions/Function1;LF3/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/util/List;LF3/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LF3/g;->m(Ljava/util/List;LF3/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LF3/g;->l(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(LF3/g;LG3/c;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LF3/g;->k(LF3/g;LG3/c;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(LF3/g;J)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LF3/g;->q(LF3/g;J)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final i()V
    .locals 9

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LF3/g;->g:J

    .line 4
    .line 5
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    iput-wide v2, p0, LF3/g;->h:J

    .line 10
    .line 11
    invoke-direct {p0}, LF3/g;->u()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {p0}, LF3/g;->s()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v4, p0, LF3/g;->b:LF3/g$b;

    .line 25
    .line 26
    invoke-interface {v4, v3}, LF3/g$b;->a(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    new-instance v4, LF3/b;

    .line 30
    .line 31
    invoke-direct {v4, p0}, LF3/b;-><init>(LF3/g;)V

    .line 32
    .line 33
    .line 34
    const-string v5, "\u269b Native"

    .line 35
    .line 36
    const-string v6, "Renderer"

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    const-string v7, "MountItemDispatcher::mountViews viewCommandMountItems"

    .line 41
    .line 42
    invoke-static {v0, v1, v7}, Lw4/a;->b(JLjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object v7, Lcom/facebook/react/internal/tracing/PerformanceTracer;->a:Lcom/facebook/react/internal/tracing/PerformanceTracer;

    .line 46
    .line 47
    new-instance v8, LF3/c;

    .line 48
    .line 49
    invoke-direct {v8, v2, v4}, LF3/c;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    const-string v2, "view commands"

    .line 53
    .line 54
    invoke-virtual {v7, v2, v6, v5, v8}, Lcom/facebook/react/internal/tracing/PerformanceTracer;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    invoke-static {v0, v1}, Lw4/a;->f(J)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-direct {p0}, LF3/g;->t()Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    const-string v7, "MountItemDispatcher::mountViews preMountItems"

    .line 67
    .line 68
    invoke-static {v0, v1, v7}, Lw4/a;->b(JLjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sget-object v7, Lcom/facebook/react/internal/tracing/PerformanceTracer;->a:Lcom/facebook/react/internal/tracing/PerformanceTracer;

    .line 72
    .line 73
    new-instance v8, LF3/d;

    .line 74
    .line 75
    invoke-direct {v8, v2, p0}, LF3/d;-><init>(Ljava/util/List;LF3/g;)V

    .line 76
    .line 77
    .line 78
    const-string v2, "premount"

    .line 79
    .line 80
    invoke-virtual {v7, v2, v6, v5, v8}, Lcom/facebook/react/internal/tracing/PerformanceTracer;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    invoke-static {v0, v1}, Lw4/a;->f(J)V

    .line 84
    .line 85
    .line 86
    :cond_2
    if-eqz v3, :cond_3

    .line 87
    .line 88
    const-string v2, "MountItemDispatcher::mountViews mountItems to execute"

    .line 89
    .line 90
    invoke-static {v0, v1, v2}, Lw4/a;->b(JLjava/lang/String;)V

    .line 91
    .line 92
    .line 93
    sget-object v2, Lcom/facebook/react/internal/tracing/PerformanceTracer;->a:Lcom/facebook/react/internal/tracing/PerformanceTracer;

    .line 94
    .line 95
    new-instance v7, LF3/e;

    .line 96
    .line 97
    invoke-direct {v7, v3, v4, p0}, LF3/e;-><init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;LF3/g;)V

    .line 98
    .line 99
    .line 100
    const-string v4, "mount"

    .line 101
    .line 102
    invoke-virtual {v2, v4, v6, v5, v7}, Lcom/facebook/react/internal/tracing/PerformanceTracer;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    invoke-static {v0, v1}, Lw4/a;->f(J)V

    .line 106
    .line 107
    .line 108
    :cond_3
    iget-object p0, p0, LF3/g;->b:LF3/g$b;

    .line 109
    .line 110
    invoke-interface {p0, v3}, LF3/g$b;->c(Ljava/util/List;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method private static final k(LF3/g;LG3/c;)Lkotlin/Unit;
    .locals 4

    .line 1
    const-string v0, "Caught exception executing ViewCommand: "

    .line 2
    .line 3
    const-string v1, "MountItemDispatcher"

    .line 4
    .line 5
    const-string v2, "command"

    .line 6
    .line 7
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LK3/b;->m()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sget-object v2, LF3/g;->j:LF3/g$a;

    .line 17
    .line 18
    const-string v3, "dispatchMountItems: Executing viewCommandMountItem"

    .line 19
    .line 20
    invoke-static {v2, p1, v3}, LF3/g$a;->b(LF3/g$a;Lcom/facebook/react/fabric/mounting/mountitems/MountItem;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    :try_start_0
    invoke-direct {p0, p1}, LF3/g;->r(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V
    :try_end_0
    .catch Lcom/facebook/react/bridge/RetryableMountingLayerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    new-instance v2, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    new-instance v3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {v2, p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v1, v2}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_0
    move-exception v2

    .line 53
    invoke-virtual {p1}, LG3/c;->b()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_1

    .line 58
    .line 59
    invoke-virtual {p1}, LG3/c;->c()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1}, LF3/g;->h(LG3/c;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    new-instance p0, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    .line 67
    .line 68
    new-instance v3, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-direct {p0, p1, v2}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v1, p0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method

.method private static final l(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LG3/c;

    .line 16
    .line 17
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method

.method private static final m(Ljava/util/List;LF3/g;)Lkotlin/Unit;
    .locals 3

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;

    .line 16
    .line 17
    invoke-static {}, LK3/b;->m()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object v1, LF3/g;->j:LF3/g$a;

    .line 24
    .line 25
    const-string v2, "dispatchMountItems: Executing preMountItem"

    .line 26
    .line 27
    invoke-static {v1, v0, v2}, LF3/g$a;->b(LF3/g$a;Lcom/facebook/react/fabric/mounting/mountitems/MountItem;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-direct {p1, v0}, LF3/g;->r(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method

.method private static final n(Ljava/util/List;Lkotlin/jvm/functions/Function1;LF3/g;)Lkotlin/Unit;
    .locals 10

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_7

    .line 14
    .line 15
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;

    .line 20
    .line 21
    invoke-static {}, LK3/b;->m()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    sget-object v4, LF3/g;->j:LF3/g$a;

    .line 28
    .line 29
    const-string v5, "dispatchMountItems: Executing mountItem"

    .line 30
    .line 31
    invoke-static {v4, v3, v5}, LF3/g$a;->b(LF3/g$a;Lcom/facebook/react/fabric/mounting/mountitems/MountItem;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    instance-of v4, v3, LG3/c;

    .line 35
    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    move-object v4, v3

    .line 39
    check-cast v4, LG3/c;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v4, 0x0

    .line 43
    :goto_1
    if-eqz v4, :cond_2

    .line 44
    .line 45
    invoke-interface {p1, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    :try_start_0
    invoke-direct {p2, v3}, LF3/g;->r(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v4

    .line 54
    const-string v5, "dispatchMountItems: caught exception, displaying mount state"

    .line 55
    .line 56
    const-string v6, "MountItemDispatcher"

    .line 57
    .line 58
    invoke-static {v6, v5, v4}, LJ1/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, LK3/b;->m()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    if-eqz v7, :cond_4

    .line 76
    .line 77
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    check-cast v7, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;

    .line 82
    .line 83
    if-ne v7, v3, :cond_3

    .line 84
    .line 85
    const-string v8, "dispatchMountItems: mountItem: next mountItem triggered exception!"

    .line 86
    .line 87
    invoke-static {v6, v8}, LJ1/a;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    sget-object v8, LF3/g;->j:LF3/g$a;

    .line 91
    .line 92
    const-string v9, "dispatchMountItems: mountItem"

    .line 93
    .line 94
    invoke-static {v8, v7, v9}, LF3/g$a;->b(LF3/g$a;Lcom/facebook/react/fabric/mounting/mountitems/MountItem;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    invoke-interface {v3}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->getSurfaceId()I

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    const/4 v7, -0x1

    .line 103
    if-eq v5, v7, :cond_5

    .line 104
    .line 105
    iget-object v5, p2, LF3/g;->a:LF3/h;

    .line 106
    .line 107
    invoke-interface {v3}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->getSurfaceId()I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    invoke-virtual {v5, v3}, LF3/h;->e(I)LF3/m;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    if-eqz v3, :cond_5

    .line 116
    .line 117
    invoke-virtual {v3}, LF3/m;->E()V

    .line 118
    .line 119
    .line 120
    :cond_5
    sget-object v3, Lcom/facebook/react/bridge/ReactIgnorableMountingException;->Companion:Lcom/facebook/react/bridge/ReactIgnorableMountingException$Companion;

    .line 121
    .line 122
    invoke-virtual {v3, v4}, Lcom/facebook/react/bridge/ReactIgnorableMountingException$Companion;->isIgnorable(Ljava/lang/Throwable;)Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-eqz v3, :cond_6

    .line 127
    .line 128
    invoke-static {v6, v4}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    throw v4

    .line 133
    :cond_7
    iget-wide p0, p2, LF3/g;->g:J

    .line 134
    .line 135
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 136
    .line 137
    .line 138
    move-result-wide v2

    .line 139
    sub-long/2addr v2, v0

    .line 140
    add-long/2addr p0, v2

    .line 141
    iput-wide p0, p2, LF3/g;->g:J

    .line 142
    .line 143
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0
.end method

.method private final p(J)V
    .locals 4

    .line 1
    const-string v0, "MountItemDispatcher::premountViews"

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    invoke-static {v1, v2, v0}, Lw4/a;->b(JLjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/facebook/react/internal/tracing/PerformanceTracer;->a:Lcom/facebook/react/internal/tracing/PerformanceTracer;

    .line 9
    .line 10
    new-instance v3, LF3/f;

    .line 11
    .line 12
    invoke-direct {v3, p0, p1, p2}, LF3/f;-><init>(LF3/g;J)V

    .line 13
    .line 14
    .line 15
    const-string p0, "premount"

    .line 16
    .line 17
    const-string p1, "Renderer"

    .line 18
    .line 19
    const-string p2, "\u269b Native"

    .line 20
    .line 21
    invoke-virtual {v0, p0, p1, p2, v3}, Lcom/facebook/react/internal/tracing/PerformanceTracer;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-static {v1, v2}, Lw4/a;->f(J)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private static final q(LF3/g;J)Lkotlin/Unit;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LF3/g;->f:Z

    .line 3
    .line 4
    :goto_0
    const/4 v0, 0x0

    .line 5
    :try_start_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    cmp-long v1, v1, p1

    .line 10
    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v1, p0, LF3/g;->e:Ljava/util/Queue;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    :goto_1
    iput-boolean v0, p0, LF3/g;->f:Z

    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    :try_start_1
    invoke-static {}, LK3/b;->m()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    sget-object v2, LF3/g;->j:LF3/g$a;

    .line 36
    .line 37
    const-string v3, "dispatchPreMountItems"

    .line 38
    .line 39
    invoke-static {v2, v1, v3}, LF3/g$a;->b(LF3/g$a;Lcom/facebook/react/fabric/mounting/mountitems/MountItem;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_3

    .line 45
    :cond_2
    :goto_2
    invoke-direct {p0, v1}, LF3/g;->r(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :goto_3
    iput-boolean v0, p0, LF3/g;->f:Z

    .line 50
    .line 51
    throw p1
.end method

.method private final r(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V
    .locals 3

    .line 1
    iget-object v0, p0, LF3/g;->a:LF3/h;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->getSurfaceId()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, LF3/h;->k(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {}, LK3/b;->m()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->getSurfaceId()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "MountItemDispatcher"

    .line 32
    .line 33
    const-string v2, "executeOrEnqueue: Item execution delayed, surface %s is not ready yet"

    .line 34
    .line 35
    invoke-static {v1, v2, v0}, LJ1/a;->l(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-object p0, p0, LF3/g;->a:LF3/h;

    .line 39
    .line 40
    invoke-interface {p1}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->getSurfaceId()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const-string v1, "MountItemDispatcher::executeOrEnqueue"

    .line 45
    .line 46
    invoke-virtual {p0, v0, v1}, LF3/h;->f(ILjava/lang/String;)LF3/m;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0, p1}, LF3/m;->N(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iget-object p0, p0, LF3/g;->a:LF3/h;

    .line 55
    .line 56
    invoke-interface {p1, p0}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->execute(LF3/h;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private final s()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, LF3/g;->j:LF3/g$a;

    .line 2
    .line 3
    iget-object p0, p0, LF3/g;->d:Ljava/util/Queue;

    .line 4
    .line 5
    invoke-static {v0, p0}, LF3/g$a;->a(LF3/g$a;Ljava/util/Queue;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final t()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, LF3/g;->j:LF3/g$a;

    .line 2
    .line 3
    iget-object p0, p0, LF3/g;->e:Ljava/util/Queue;

    .line 4
    .line 5
    invoke-static {v0, p0}, LF3/g$a;->a(LF3/g$a;Ljava/util/Queue;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final u()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, LF3/g;->j:LF3/g$a;

    .line 2
    .line 3
    iget-object p0, p0, LF3/g;->c:Ljava/util/Queue;

    .line 4
    .line 5
    invoke-static {v0, p0}, LF3/g$a;->a(LF3/g$a;Ljava/util/Queue;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public final f(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V
    .locals 1

    .line 1
    const-string v0, "mountItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LF3/g;->d:Ljava/util/Queue;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final g(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V
    .locals 2

    .line 1
    const-string v0, "mountItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LF3/g;->a:LF3/h;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->getSurfaceId()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, LF3/h;->s(I)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, LF3/g;->e:Ljava/util/Queue;

    .line 19
    .line 20
    invoke-interface {p0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget-boolean p0, Lcom/facebook/react/fabric/FabricUIManager;->IS_DEVELOPMENT_ENVIRONMENT:Z

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-interface {p1}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->getSurfaceId()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string p1, "MountItemDispatcher"

    .line 45
    .line 46
    const-string v0, "Not queueing PreAllocateMountItem: surfaceId stopped: [%d] - %s"

    .line 47
    .line 48
    invoke-static {p1, v0, p0}, LJ1/a;->l(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public final h(LG3/c;)V
    .locals 1

    .line 1
    const-string v0, "mountItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LK3/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LF3/g;->c:Ljava/util/Queue;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p0, p0, LF3/g;->d:Ljava/util/Queue;

    .line 19
    .line 20
    invoke-interface {p0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final j(Ljava/util/Queue;)V
    .locals 5

    .line 1
    const-string v0, "mountItems"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    check-cast v0, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;

    .line 19
    .line 20
    :try_start_0
    iget-object v1, p0, LF3/g;->a:LF3/h;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/facebook/react/fabric/mounting/mountitems/MountItem;->execute(LF3/h;)V
    :try_end_0
    .catch Lcom/facebook/react/bridge/RetryableMountingLayerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v1

    .line 27
    instance-of v2, v0, LG3/c;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    check-cast v0, LG3/c;

    .line 32
    .line 33
    invoke-virtual {v0}, LG3/c;->b()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0}, LG3/c;->c()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, LF3/g;->h(LG3/c;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-static {}, LK3/b;->m()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    sget-object v2, LF3/g;->j:LF3/g$a;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v3, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v4, "dispatchExternalMountItems: mounting failed with "

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v2, v0, v1}, LF3/g$a;->b(LF3/g$a;Lcom/facebook/react/fabric/mounting/mountitems/MountItem;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    const-string p1, "MountItem should not be null"

    .line 82
    .line 83
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p0

    .line 87
    :cond_3
    return-void
.end method

.method public final o(J)V
    .locals 2

    .line 1
    iput-wide p1, p0, LF3/g;->i:J

    .line 2
    .line 3
    iget-object p1, p0, LF3/g;->e:Ljava/util/Queue;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-wide p1, p0, LF3/g;->i:J

    .line 13
    .line 14
    const-wide/32 v0, 0x7f2815

    .line 15
    .line 16
    .line 17
    add-long/2addr p1, v0

    .line 18
    invoke-direct {p0, p1, p2}, LF3/g;->p(J)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final v()J
    .locals 2

    .line 1
    iget-wide v0, p0, LF3/g;->g:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final w()J
    .locals 2

    .line 1
    iget-wide v0, p0, LF3/g;->h:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final x()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LF3/g;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LF3/g;->f:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :try_start_0
    invoke-direct {p0}, LF3/g;->i()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    iput-boolean v0, p0, LF3/g;->f:Z

    .line 14
    .line 15
    iget-object p0, p0, LF3/g;->b:LF3/g$b;

    .line 16
    .line 17
    invoke-interface {p0}, LF3/g$b;->b()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    iput-boolean v0, p0, LF3/g;->f:Z

    .line 23
    .line 24
    throw v1
.end method
