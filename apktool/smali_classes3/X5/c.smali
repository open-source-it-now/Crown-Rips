.class public LX5/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ljava/lang/Object;

.field private b:LX5/a;

.field private c:Ljava/util/concurrent/ExecutorService;

.field private d:LZ5/g;

.field private e:LZ5/d;


# direct methods
.method public constructor <init>(LX5/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LX5/c;->a:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p1, p0, LX5/c;->b:LX5/a;

    .line 12
    .line 13
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LX5/c;->c:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic a(LX5/c;Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 11

    .line 1
    iget-object v0, p0, LX5/c;->b:LX5/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->c()Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->a()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, LX5/a;->e(I)LZ5/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LX5/c;->b:LX5/a;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->a()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->c()Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->a()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-virtual {v1, v2, v3}, LX5/a;->d(Ljava/util/Map;I)LZ5/b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, LX5/c;->b:LX5/a;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->d()Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, LX5/a;->i(Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;)Li6/c;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    iget-object v2, p0, LX5/c;->b:LX5/a;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->c()Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, LX5/a;->h(Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;)Lcom/optimove/android/optistream/b;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    iget-object v2, p0, LX5/c;->b:LX5/a;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->e()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {v2, v3}, LX5/a;->g(I)LX5/e;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    iget-object v4, p0, LX5/c;->b:LX5/a;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->a()Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->f()Z

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->g()Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    invoke-virtual/range {v4 .. v10}, LX5/a;->b(Ljava/util/Map;Lcom/optimove/android/optistream/b;Li6/c;LX5/e;ZZ)LZ5/a;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {v0, v1}, LZ5/c;->c(LZ5/c;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, p1}, LZ5/c;->c(LZ5/c;)V

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, LX5/c;->e:LZ5/d;

    .line 88
    .line 89
    invoke-virtual {p0, v0}, LZ5/d;->c(LZ5/c;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method private b()V
    .locals 3

    .line 1
    iget-object v0, p0, LX5/c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LX5/c;->d:LZ5/g;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, LX5/c;->b:LX5/a;

    .line 9
    .line 10
    invoke-virtual {v1}, LX5/a;->c()LZ5/d;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, p0, LX5/c;->e:LZ5/d;

    .line 15
    .line 16
    iget-object v1, p0, LX5/c;->b:LX5/a;

    .line 17
    .line 18
    iget-object v2, p0, LX5/c;->c:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, LX5/a;->f(Ljava/util/concurrent/ExecutorService;)LZ5/g;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, LX5/c;->d:LZ5/g;

    .line 25
    .line 26
    iget-object p0, p0, LX5/c;->e:LZ5/d;

    .line 27
    .line 28
    invoke-virtual {v1, p0}, LZ5/c;->c(LZ5/c;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p0
.end method


# virtual methods
.method public c()LZ5/c;
    .locals 0

    .line 1
    invoke-direct {p0}, LX5/c;->b()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LX5/c;->d:LZ5/g;

    .line 5
    .line 6
    return-object p0
.end method

.method public d(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LX5/c;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LX5/c;->c:Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    new-instance v1, LX5/b;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1}, LX5/b;-><init>(LX5/c;Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 12
    .line 13
    .line 14
    return-void
.end method
