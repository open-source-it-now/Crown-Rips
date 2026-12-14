.class final Lio/sentry/android/core/P;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/k0;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lio/sentry/ILogger;

.field private final c:Ljava/lang/String;

.field private final d:Z

.field private final e:I

.field private final f:Lio/sentry/d0;

.field private final g:Lio/sentry/android/core/e0;

.field private h:Z

.field private final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final j:Lio/sentry/android/core/internal/util/E;

.field private volatile k:Lio/sentry/w1;

.field private volatile l:Lio/sentry/android/core/M;

.field private m:J

.field private n:J

.field private o:Ljava/util/Date;

.field private final p:Lio/sentry/util/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/e0;Lio/sentry/android/core/internal/util/E;)V
    .locals 9

    .line 1
    invoke-virtual {p2}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    .line 2
    invoke-virtual {p2}, Lio/sentry/w3;->getProfilingTracesDirPath()Ljava/lang/String;

    move-result-object v5

    .line 3
    invoke-virtual {p2}, Lio/sentry/w3;->isProfilingEnabled()Z

    move-result v6

    .line 4
    invoke-virtual {p2}, Lio/sentry/w3;->getProfilingTracesHz()I

    move-result v7

    .line 5
    invoke-virtual {p2}, Lio/sentry/w3;->getExecutorService()Lio/sentry/d0;

    move-result-object v8

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p4

    .line 6
    invoke-direct/range {v0 .. v8}, Lio/sentry/android/core/P;-><init>(Landroid/content/Context;Lio/sentry/android/core/e0;Lio/sentry/android/core/internal/util/E;Lio/sentry/ILogger;Ljava/lang/String;ZILio/sentry/d0;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/e0;Lio/sentry/android/core/internal/util/E;Lio/sentry/ILogger;Ljava/lang/String;ZILio/sentry/d0;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lio/sentry/android/core/P;->h:Z

    .line 9
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 11
    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Lio/sentry/util/a;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/P;->p:Lio/sentry/util/a;

    .line 12
    invoke-static {p1}, Lio/sentry/android/core/k0;->g(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    const-string v0, "The application context is required"

    .line 13
    invoke-static {p1, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Lio/sentry/android/core/P;->a:Landroid/content/Context;

    .line 14
    const-string p1, "ILogger is required"

    invoke-static {p4, p1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/ILogger;

    iput-object p1, p0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 15
    const-string p1, "SentryFrameMetricsCollector is required"

    .line 16
    invoke-static {p3, p1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/core/internal/util/E;

    iput-object p1, p0, Lio/sentry/android/core/P;->j:Lio/sentry/android/core/internal/util/E;

    .line 17
    const-string p1, "The BuildInfoProvider is required."

    .line 18
    invoke-static {p2, p1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/core/e0;

    iput-object p1, p0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 19
    iput-object p5, p0, Lio/sentry/android/core/P;->c:Ljava/lang/String;

    .line 20
    iput-boolean p6, p0, Lio/sentry/android/core/P;->d:Z

    .line 21
    iput p7, p0, Lio/sentry/android/core/P;->e:I

    .line 22
    const-string p1, "The ISentryExecutorService is required."

    .line 23
    invoke-static {p8, p1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/d0;

    iput-object p1, p0, Lio/sentry/android/core/P;->f:Lio/sentry/d0;

    .line 24
    invoke-static {}, Lio/sentry/l;->d()Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/core/P;->o:Ljava/util/Date;

    return-void
.end method

.method public static synthetic c()Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/android/core/internal/util/m;->a()Lio/sentry/android/core/internal/util/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lio/sentry/android/core/internal/util/m;->c()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private d()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lio/sentry/android/core/P;->h:Z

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
    iput-boolean v0, p0, Lio/sentry/android/core/P;->h:Z

    .line 8
    .line 9
    iget-boolean v0, p0, Lio/sentry/android/core/P;->d:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 15
    .line 16
    sget-object v0, Lio/sentry/f3;->INFO:Lio/sentry/f3;

    .line 17
    .line 18
    const-string v2, "Profiling is disabled in options."

    .line 19
    .line 20
    new-array v1, v1, [Ljava/lang/Object;

    .line 21
    .line 22
    invoke-interface {p0, v0, v2, v1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-object v4, p0, Lio/sentry/android/core/P;->c:Ljava/lang/String;

    .line 27
    .line 28
    if-nez v4, :cond_2

    .line 29
    .line 30
    iget-object p0, p0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 31
    .line 32
    sget-object v0, Lio/sentry/f3;->WARNING:Lio/sentry/f3;

    .line 33
    .line 34
    const-string v2, "Disabling profiling because no profiling traces dir path is defined in options."

    .line 35
    .line 36
    new-array v1, v1, [Ljava/lang/Object;

    .line 37
    .line 38
    invoke-interface {p0, v0, v2, v1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    iget v0, p0, Lio/sentry/android/core/P;->e:I

    .line 43
    .line 44
    if-gtz v0, :cond_3

    .line 45
    .line 46
    iget-object p0, p0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 47
    .line 48
    sget-object v1, Lio/sentry/f3;->WARNING:Lio/sentry/f3;

    .line 49
    .line 50
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v2, "Disabling profiling because trace rate is set to %d"

    .line 59
    .line 60
    invoke-interface {p0, v1, v2, v0}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    new-instance v3, Lio/sentry/android/core/M;

    .line 65
    .line 66
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 67
    .line 68
    const-wide/16 v1, 0x1

    .line 69
    .line 70
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMicros(J)J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    long-to-int v0, v0

    .line 75
    iget v1, p0, Lio/sentry/android/core/P;->e:I

    .line 76
    .line 77
    div-int v5, v0, v1

    .line 78
    .line 79
    iget-object v6, p0, Lio/sentry/android/core/P;->j:Lio/sentry/android/core/internal/util/E;

    .line 80
    .line 81
    iget-object v7, p0, Lio/sentry/android/core/P;->f:Lio/sentry/d0;

    .line 82
    .line 83
    iget-object v8, p0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 84
    .line 85
    invoke-direct/range {v3 .. v8}, Lio/sentry/android/core/M;-><init>(Ljava/lang/String;ILio/sentry/android/core/internal/util/E;Lio/sentry/d0;Lio/sentry/ILogger;)V

    .line 86
    .line 87
    .line 88
    iput-object v3, p0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 89
    .line 90
    return-void
.end method

.method private e()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 8
    .line 9
    invoke-virtual {v0}, Lio/sentry/android/core/M;->j()Lio/sentry/android/core/M$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    iget-wide v1, v0, Lio/sentry/android/core/M$c;->a:J

    .line 17
    .line 18
    iput-wide v1, p0, Lio/sentry/android/core/P;->m:J

    .line 19
    .line 20
    iget-wide v1, v0, Lio/sentry/android/core/M$c;->b:J

    .line 21
    .line 22
    iput-wide v1, p0, Lio/sentry/android/core/P;->n:J

    .line 23
    .line 24
    iget-object v0, v0, Lio/sentry/android/core/M$c;->c:Ljava/util/Date;

    .line 25
    .line 26
    iput-object v0, p0, Lio/sentry/android/core/P;->o:Ljava/util/Date;

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method private f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/w3;)Lio/sentry/v1;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v6, p3

    .line 6
    .line 7
    move-object/from16 v1, p6

    .line 8
    .line 9
    iget-object v2, v0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 10
    .line 11
    invoke-virtual {v2}, Lio/sentry/android/core/e0;->d()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/16 v3, 0x16

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    if-ge v2, v3, :cond_0

    .line 19
    .line 20
    return-object v5

    .line 21
    :cond_0
    iget-object v2, v0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    return-object v5

    .line 26
    :cond_1
    iget-object v2, v0, Lio/sentry/android/core/P;->p:Lio/sentry/util/a;

    .line 27
    .line 28
    invoke-virtual {v2}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :try_start_0
    iget-object v3, v0, Lio/sentry/android/core/P;->k:Lio/sentry/w1;

    .line 33
    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {v3}, Lio/sentry/w1;->h()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    move-object/from16 v8, p2

    .line 41
    .line 42
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-nez v7, :cond_3

    .line 47
    .line 48
    :cond_2
    move-object v15, v5

    .line 49
    goto/16 :goto_8

    .line 50
    .line 51
    :cond_3
    iput-object v5, v0, Lio/sentry/android/core/P;->k:Lio/sentry/w1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    if-eqz v2, :cond_4

    .line 54
    .line 55
    invoke-interface {v2}, Lio/sentry/e0;->close()V

    .line 56
    .line 57
    .line 58
    :cond_4
    iget-object v2, v0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 59
    .line 60
    sget-object v7, Lio/sentry/f3;->DEBUG:Lio/sentry/f3;

    .line 61
    .line 62
    const-string v9, "Transaction %s (%s) finished."

    .line 63
    .line 64
    filled-new-array {v4, v6}, [Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    invoke-interface {v2, v7, v9, v10}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 72
    .line 73
    const/4 v7, 0x0

    .line 74
    move-object/from16 v9, p5

    .line 75
    .line 76
    invoke-virtual {v2, v7, v9}, Lio/sentry/android/core/M;->g(ZLjava/util/List;)Lio/sentry/android/core/M$b;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    iget-object v9, v0, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 81
    .line 82
    invoke-virtual {v9, v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 83
    .line 84
    .line 85
    if-nez v2, :cond_5

    .line 86
    .line 87
    return-object v5

    .line 88
    :cond_5
    iget-wide v9, v2, Lio/sentry/android/core/M$b;->a:J

    .line 89
    .line 90
    iget-wide v11, v0, Lio/sentry/android/core/P;->m:J

    .line 91
    .line 92
    sub-long/2addr v9, v11

    .line 93
    new-instance v11, Ljava/util/ArrayList;

    .line 94
    .line 95
    const/4 v12, 0x1

    .line 96
    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v11, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    iget-wide v12, v2, Lio/sentry/android/core/M$b;->a:J

    .line 103
    .line 104
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    iget-wide v13, v0, Lio/sentry/android/core/P;->m:J

    .line 109
    .line 110
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v13

    .line 114
    iget-wide v14, v2, Lio/sentry/android/core/M$b;->b:J

    .line 115
    .line 116
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    move-object v15, v5

    .line 121
    iget-wide v5, v0, Lio/sentry/android/core/P;->n:J

    .line 122
    .line 123
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-virtual {v3, v12, v13, v14, v5}, Lio/sentry/w1;->k(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V

    .line 128
    .line 129
    .line 130
    instance-of v3, v1, Lio/sentry/android/core/SentryAndroidOptions;

    .line 131
    .line 132
    if-eqz v3, :cond_6

    .line 133
    .line 134
    iget-object v3, v0, Lio/sentry/android/core/P;->a:Landroid/content/Context;

    .line 135
    .line 136
    move-object v5, v1

    .line 137
    check-cast v5, Lio/sentry/android/core/SentryAndroidOptions;

    .line 138
    .line 139
    invoke-static {v3, v5}, Lio/sentry/android/core/u0;->k(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/u0;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {v3}, Lio/sentry/android/core/u0;->s()Ljava/lang/Long;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    goto :goto_0

    .line 148
    :cond_6
    move-object v5, v15

    .line 149
    :goto_0
    if-eqz v5, :cond_7

    .line 150
    .line 151
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 152
    .line 153
    .line 154
    move-result-wide v5

    .line 155
    invoke-static {v5, v6}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    :goto_1
    move-object v15, v3

    .line 160
    goto :goto_2

    .line 161
    :cond_7
    const-string v3, "0"

    .line 162
    .line 163
    goto :goto_1

    .line 164
    :goto_2
    sget-object v3, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 165
    .line 166
    new-instance v5, Lio/sentry/v1;

    .line 167
    .line 168
    iget-object v1, v2, Lio/sentry/android/core/M$b;->c:Ljava/io/File;

    .line 169
    .line 170
    iget-object v6, v0, Lio/sentry/android/core/P;->o:Ljava/util/Date;

    .line 171
    .line 172
    invoke-static {v9, v10}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    iget-object v10, v0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 177
    .line 178
    invoke-virtual {v10}, Lio/sentry/android/core/e0;->d()I

    .line 179
    .line 180
    .line 181
    move-result v10

    .line 182
    if-eqz v3, :cond_8

    .line 183
    .line 184
    array-length v12, v3

    .line 185
    if-lez v12, :cond_8

    .line 186
    .line 187
    aget-object v3, v3, v7

    .line 188
    .line 189
    :goto_3
    move v8, v10

    .line 190
    goto :goto_4

    .line 191
    :cond_8
    const-string v3, ""

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :goto_4
    new-instance v10, Lio/sentry/android/core/O;

    .line 195
    .line 196
    invoke-direct {v10}, Lio/sentry/android/core/O;-><init>()V

    .line 197
    .line 198
    .line 199
    iget-object v7, v0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 200
    .line 201
    invoke-virtual {v7}, Lio/sentry/android/core/e0;->b()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    iget-object v12, v0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 206
    .line 207
    invoke-virtual {v12}, Lio/sentry/android/core/e0;->c()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v12

    .line 211
    iget-object v13, v0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 212
    .line 213
    invoke-virtual {v13}, Lio/sentry/android/core/e0;->e()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v13

    .line 217
    iget-object v0, v0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 218
    .line 219
    invoke-virtual {v0}, Lio/sentry/android/core/e0;->f()Ljava/lang/Boolean;

    .line 220
    .line 221
    .line 222
    move-result-object v14

    .line 223
    invoke-virtual/range {p6 .. p6}, Lio/sentry/w3;->getProguardUuid()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v16

    .line 227
    invoke-virtual/range {p6 .. p6}, Lio/sentry/w3;->getRelease()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v17

    .line 231
    invoke-virtual/range {p6 .. p6}, Lio/sentry/w3;->getEnvironment()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v18

    .line 235
    iget-boolean v0, v2, Lio/sentry/android/core/M$b;->e:Z

    .line 236
    .line 237
    if-nez v0, :cond_a

    .line 238
    .line 239
    if-eqz p4, :cond_9

    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_9
    const-string v0, "normal"

    .line 243
    .line 244
    :goto_5
    move-object/from16 v19, v0

    .line 245
    .line 246
    goto :goto_7

    .line 247
    :cond_a
    :goto_6
    const-string v0, "timeout"

    .line 248
    .line 249
    goto :goto_5

    .line 250
    :goto_7
    iget-object v0, v2, Lio/sentry/android/core/M$b;->d:Ljava/util/Map;

    .line 251
    .line 252
    move-object v2, v9

    .line 253
    move-object v9, v3

    .line 254
    move-object v3, v11

    .line 255
    move-object v11, v7

    .line 256
    move-object v7, v2

    .line 257
    move-object/from16 v20, v0

    .line 258
    .line 259
    move-object v0, v5

    .line 260
    move-object v2, v6

    .line 261
    move-object/from16 v5, p2

    .line 262
    .line 263
    move-object/from16 v6, p3

    .line 264
    .line 265
    invoke-direct/range {v0 .. v20}, Lio/sentry/v1;-><init>(Ljava/io/File;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 266
    .line 267
    .line 268
    return-object v0

    .line 269
    :catchall_0
    move-exception v0

    .line 270
    move-object v1, v0

    .line 271
    goto :goto_9

    .line 272
    :goto_8
    :try_start_1
    iget-object v0, v0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 273
    .line 274
    sget-object v1, Lio/sentry/f3;->INFO:Lio/sentry/f3;

    .line 275
    .line 276
    const-string v3, "Transaction %s (%s) finished, but was not currently being profiled. Skipping"

    .line 277
    .line 278
    filled-new-array {v4, v6}, [Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    invoke-interface {v0, v1, v3, v4}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 283
    .line 284
    .line 285
    if-eqz v2, :cond_b

    .line 286
    .line 287
    invoke-interface {v2}, Lio/sentry/e0;->close()V

    .line 288
    .line 289
    .line 290
    :cond_b
    return-object v15

    .line 291
    :goto_9
    if-eqz v2, :cond_c

    .line 292
    .line 293
    :try_start_2
    invoke-interface {v2}, Lio/sentry/e0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 294
    .line 295
    .line 296
    goto :goto_a

    .line 297
    :catchall_1
    move-exception v0

    .line 298
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 299
    .line 300
    .line 301
    :cond_c
    :goto_a
    throw v1
.end method


# virtual methods
.method public a(Lio/sentry/j0;Ljava/util/List;Lio/sentry/w3;)Lio/sentry/v1;
    .locals 7

    .line 1
    invoke-interface {p1}, Lio/sentry/j0;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-interface {p1}, Lio/sentry/j0;->n()Lio/sentry/protocol/x;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lio/sentry/protocol/x;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {p1}, Lio/sentry/h0;->p()Lio/sentry/Q3;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lio/sentry/Q3;->p()Lio/sentry/protocol/x;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lio/sentry/protocol/x;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const/4 v4, 0x0

    .line 26
    move-object v0, p0

    .line 27
    move-object v5, p2

    .line 28
    move-object v6, p3

    .line 29
    invoke-direct/range {v0 .. v6}, Lio/sentry/android/core/P;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/w3;)Lio/sentry/v1;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public b(Lio/sentry/j0;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lio/sentry/android/core/P;->k:Lio/sentry/w1;

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lio/sentry/android/core/P;->p:Lio/sentry/util/a;

    .line 14
    .line 15
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lio/sentry/android/core/P;->k:Lio/sentry/w1;

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    new-instance v1, Lio/sentry/w1;

    .line 32
    .line 33
    iget-wide v2, p0, Lio/sentry/android/core/P;->m:J

    .line 34
    .line 35
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-wide v3, p0, Lio/sentry/android/core/P;->n:J

    .line 40
    .line 41
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-direct {v1, p1, v2, v3}, Lio/sentry/w1;-><init>(Lio/sentry/j0;Ljava/lang/Long;Ljava/lang/Long;)V

    .line 46
    .line 47
    .line 48
    iput-object v1, p0, Lio/sentry/android/core/P;->k:Lio/sentry/w1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    :goto_0
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :goto_1
    if-eqz v0, :cond_1

    .line 60
    .line 61
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :catchall_1
    move-exception p1

    .line 66
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_2
    throw p0

    .line 70
    :cond_2
    return-void
.end method

.method public close()V
    .locals 8

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/P;->k:Lio/sentry/w1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lio/sentry/w1;->i()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v0}, Lio/sentry/w1;->h()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v0}, Lio/sentry/w1;->j()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-static {}, Lio/sentry/Q1;->z()Lio/sentry/Q1;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lio/sentry/Q1;->j()Lio/sentry/w3;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    const/4 v5, 0x1

    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v1, p0

    .line 28
    invoke-direct/range {v1 .. v7}, Lio/sentry/android/core/P;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/w3;)Lio/sentry/v1;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v1, p0

    .line 33
    :goto_0
    iget-object p0, v1, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 37
    .line 38
    .line 39
    iget-object p0, v1, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 40
    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    iget-object p0, v1, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 44
    .line 45
    invoke-virtual {p0}, Lio/sentry/android/core/M;->f()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public isRunning()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public start()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/P;->g:Lio/sentry/android/core/e0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/android/core/e0;->d()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x16

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_5

    .line 20
    .line 21
    invoke-direct {p0}, Lio/sentry/android/core/P;->d()V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, Lio/sentry/android/core/P;->e()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object p0, p0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 32
    .line 33
    sget-object v0, Lio/sentry/f3;->DEBUG:Lio/sentry/f3;

    .line 34
    .line 35
    const-string v2, "Profiler started."

    .line 36
    .line 37
    new-array v1, v1, [Ljava/lang/Object;

    .line 38
    .line 39
    invoke-interface {p0, v0, v2, v1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    iget-object v0, p0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lio/sentry/android/core/P;->l:Lio/sentry/android/core/M;

    .line 48
    .line 49
    invoke-virtual {v0}, Lio/sentry/android/core/M;->h()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    iget-object p0, p0, Lio/sentry/android/core/P;->b:Lio/sentry/ILogger;

    .line 56
    .line 57
    sget-object v0, Lio/sentry/f3;->WARNING:Lio/sentry/f3;

    .line 58
    .line 59
    const-string v2, "A profile is already running. This profile will be ignored."

    .line 60
    .line 61
    new-array v1, v1, [Ljava/lang/Object;

    .line 62
    .line 63
    invoke-interface {p0, v0, v2, v1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    iget-object v0, p0, Lio/sentry/android/core/P;->p:Lio/sentry/util/a;

    .line 68
    .line 69
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const/4 v2, 0x0

    .line 74
    :try_start_0
    iput-object v2, p0, Lio/sentry/android/core/P;->k:Lio/sentry/w1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 79
    .line 80
    .line 81
    :cond_3
    iget-object p0, p0, Lio/sentry/android/core/P;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :catchall_0
    move-exception p0

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    :goto_0
    throw p0

    .line 99
    :cond_5
    :goto_1
    return-void
.end method
