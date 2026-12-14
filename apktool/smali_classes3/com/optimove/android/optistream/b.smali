.class public Lcom/optimove/android/optistream/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LX5/d$b;


# instance fields
.field private a:Le6/a;

.field private b:LX5/d;

.field private c:Lcom/optimove/android/optistream/c;

.field private d:Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

.field private e:Ljava/util/concurrent/ScheduledExecutorService;

.field private f:Lcom/google/gson/d;

.field private g:Ljava/util/concurrent/ScheduledFuture;

.field private h:Z

.field private i:Z


# direct methods
.method public constructor <init>(Le6/a;LX5/d;Lcom/optimove/android/optistream/c;Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/optimove/android/optistream/b;->h:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/optimove/android/optistream/b;->i:Z

    .line 8
    .line 9
    iput-object p1, p0, Lcom/optimove/android/optistream/b;->a:Le6/a;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/optimove/android/optistream/b;->b:LX5/d;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/optimove/android/optistream/b;->c:Lcom/optimove/android/optistream/c;

    .line 14
    .line 15
    iput-object p4, p0, Lcom/optimove/android/optistream/b;->d:Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 16
    .line 17
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/optimove/android/optistream/b;->e:Ljava/util/concurrent/ScheduledExecutorService;

    .line 22
    .line 23
    new-instance p1, Lcom/google/gson/d;

    .line 24
    .line 25
    invoke-direct {p1}, Lcom/google/gson/d;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/optimove/android/optistream/b;->f:Lcom/google/gson/d;

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/optistream/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/optistream/b;Lcom/optimove/android/optistream/c$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optistream/b;->c:Lcom/optimove/android/optistream/c;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/optimove/android/optistream/c$a;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lcom/optimove/android/optistream/c;->c(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/optimove/android/optistream/b;->h:Z

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->g()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic d(Lcom/optimove/android/optistream/b;Lcom/optimove/android/optistream/c$a;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object p2, p0, Lcom/optimove/android/optistream/b;->e:Ljava/util/concurrent/ScheduledExecutorService;

    .line 5
    .line 6
    new-instance v0, Lg6/e;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lg6/e;-><init>(Lcom/optimove/android/optistream/b;Lcom/optimove/android/optistream/c$a;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string p1, "Error while submitting a command - %s"

    .line 25
    .line 26
    invoke-static {p1, p0}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static synthetic e(Lcom/optimove/android/optistream/b;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v0, "Events dispatching failed - %s"

    .line 13
    .line 14
    invoke-static {v0, p1}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Lcom/optimove/android/optistream/b;->h:Z

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->j()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic f(Lcom/optimove/android/optistream/b;Ljava/util/List;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/optimove/android/optistream/OptistreamEvent;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/optimove/android/optistream/b;->c:Lcom/optimove/android/optistream/c;

    .line 23
    .line 24
    iget-object v4, p0, Lcom/optimove/android/optistream/b;->f:Lcom/google/gson/d;

    .line 25
    .line 26
    invoke-virtual {v4, v2}, Lcom/google/gson/d;->r(Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-interface {v3, v4}, Lcom/optimove/android/optistream/c;->h(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/optimove/android/optistream/OptistreamEvent;->b()Lcom/optimove/android/optistream/OptistreamEvent$m;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Lcom/optimove/android/optistream/OptistreamEvent$m;->a()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget-object p1, p0, Lcom/optimove/android/optistream/b;->g:Ljava/util/concurrent/ScheduledFuture;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-interface {p1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->g()V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void
.end method

.method private g()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/optimove/android/optistream/b;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optistream/b;->c:Lcom/optimove/android/optistream/c;

    .line 7
    .line 8
    const/16 v1, 0x64

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lcom/optimove/android/optistream/c;->g(I)Lcom/optimove/android/optistream/c$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->j()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {v0}, Lcom/optimove/android/optistream/c$a;->a()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-nez v3, :cond_3

    .line 32
    .line 33
    :try_start_0
    new-instance v3, Lorg/json/JSONArray;

    .line 34
    .line 35
    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Ljava/lang/String;

    .line 53
    .line 54
    new-instance v5, Lorg/json/JSONObject;

    .line 55
    .line 56
    invoke-direct {v5, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v1, 0x1

    .line 66
    iput-boolean v1, p0, Lcom/optimove/android/optistream/b;->h:Z

    .line 67
    .line 68
    iget-object v1, p0, Lcom/optimove/android/optistream/b;->a:Le6/a;

    .line 69
    .line 70
    iget-object v4, p0, Lcom/optimove/android/optistream/b;->d:Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->b()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v3}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v1, v4, v3}, Le6/a;->f(Ljava/lang/String;Ljava/lang/String;)Le6/a$d;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    new-instance v3, Lg6/c;

    .line 85
    .line 86
    invoke-direct {v3, p0}, Lg6/c;-><init>(Lcom/optimove/android/optistream/b;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v3}, Le6/a$d;->b(Le6/a$b;)Le6/a$d;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    new-instance v3, Lg6/d;

    .line 94
    .line 95
    invoke-direct {v3, p0, v0}, Lg6/d;-><init>(Lcom/optimove/android/optistream/b;Lcom/optimove/android/optistream/c$a;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v3}, Le6/a$d;->d(Le6/a$e;)Le6/a$d;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Le6/a$d;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :goto_1
    iput-boolean v2, p0, Lcom/optimove/android/optistream/b;->h:Z

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    const-string v0, "Events dispatching failed - %s"

    .line 117
    .line 118
    invoke-static {v0, p0}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_3
    iput-boolean v2, p0, Lcom/optimove/android/optistream/b;->h:Z

    .line 123
    .line 124
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->j()V

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method private declared-synchronized h()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/optimove/android/optistream/b;->i:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/optimove/android/optistream/b;->i:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/optimove/android/optistream/b;->b:LX5/d;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, LX5/d;->b(LX5/d$b;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

.method private j()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/optimove/android/optistream/b;->e:Ljava/util/concurrent/ScheduledExecutorService;

    .line 2
    .line 3
    new-instance v1, Lg6/b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lg6/b;-><init>(Lcom/optimove/android/optistream/b;)V

    .line 6
    .line 7
    .line 8
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    const-wide/16 v3, 0x1e

    .line 11
    .line 12
    invoke-interface {v0, v1, v3, v4, v2}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/optimove/android/optistream/b;->g:Ljava/util/concurrent/ScheduledFuture;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v0, "Failed to schedule another dispatch - %s"

    .line 29
    .line 30
    invoke-static {v0, p0}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optistream/b;->g:Ljava/util/concurrent/ScheduledFuture;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 7
    .line 8
    .line 9
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/optimove/android/optistream/b;->e:Ljava/util/concurrent/ScheduledExecutorService;

    .line 10
    .line 11
    new-instance v1, Lg6/b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lg6/b;-><init>(Lcom/optimove/android/optistream/b;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string v0, "Error while submitting a dispatch command - %s"

    .line 30
    .line 31
    invoke-static {v0, p0}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public i(Ljava/util/List;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optistream/b;->h()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/optimove/android/optistream/b;->e:Ljava/util/concurrent/ScheduledExecutorService;

    .line 5
    .line 6
    new-instance v1, Lg6/a;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1}, Lg6/a;-><init>(Lcom/optimove/android/optistream/b;Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string p1, "Error while submitting a command - %s"

    .line 25
    .line 26
    invoke-static {p1, p0}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
