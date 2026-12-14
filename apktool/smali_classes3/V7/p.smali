.class public final LV7/p;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV7/p$a;,
        LV7/p$b;,
        LV7/p$c;,
        LV7/p$d;,
        LV7/p$e;
    }
.end annotation


# static fields
.field public static final r:LV7/p$a;

.field private static final s:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lexpo/modules/updates/d;

.field private final c:LO7/c;

.field private final d:Ljava/io/File;

.field private final e:LV7/h;

.field private final f:La8/h;

.field private final g:LW7/g;

.field private final h:LV7/p$b;

.field private final i:LP9/O;

.field private j:Z

.field private k:Z

.field private l:Z

.field private m:Z

.field private n:Z

.field private final o:Landroid/os/HandlerThread;

.field private p:LU7/b;

.field private q:LU7/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LV7/p$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LV7/p$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LV7/p;->r:LV7/p$a;

    .line 8
    .line 9
    const-class v0, LV7/p;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LV7/p;->s:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lexpo/modules/updates/d;LO7/c;Ljava/io/File;LV7/h;La8/h;LW7/g;LV7/p$b;LP9/O;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configuration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "databaseHolder"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "directory"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "fileDownloader"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "selectionPolicy"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "logger"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "callback"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "scope"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, LV7/p;->a:Landroid/content/Context;

    .line 50
    .line 51
    iput-object p2, p0, LV7/p;->b:Lexpo/modules/updates/d;

    .line 52
    .line 53
    iput-object p3, p0, LV7/p;->c:LO7/c;

    .line 54
    .line 55
    iput-object p4, p0, LV7/p;->d:Ljava/io/File;

    .line 56
    .line 57
    iput-object p5, p0, LV7/p;->e:LV7/h;

    .line 58
    .line 59
    iput-object p6, p0, LV7/p;->f:La8/h;

    .line 60
    .line 61
    iput-object p7, p0, LV7/p;->g:LW7/g;

    .line 62
    .line 63
    iput-object p8, p0, LV7/p;->h:LV7/p$b;

    .line 64
    .line 65
    iput-object p9, p0, LV7/p;->i:LP9/O;

    .line 66
    .line 67
    new-instance p1, Landroid/os/HandlerThread;

    .line 68
    .line 69
    const-string p2, "expo-updates-timer"

    .line 70
    .line 71
    invoke-direct {p1, p2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, LV7/p;->o:Landroid/os/HandlerThread;

    .line 75
    .line 76
    return-void
.end method

.method public static synthetic a(LV7/p;LV7/x;)LV7/j$e;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV7/p;->p(LV7/p;LV7/x;)LV7/j$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(LV7/p;D)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV7/p;->o(LV7/p;D)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(LV7/p;)V
    .locals 0

    .line 1
    invoke-static {p0}, LV7/p;->t(LV7/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LV7/x;)LV7/j$e;
    .locals 0

    .line 1
    invoke-static {p0}, LV7/p;->l(LV7/x;)LV7/j$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(LV7/p;)LV7/p$b;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LV7/p;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LV7/p;->k(Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(LV7/p;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LV7/p;->m(Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(LV7/p;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LV7/p;->n(Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final declared-synchronized i(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LV7/p;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, LV7/p;->m:Z

    .line 10
    .line 11
    iget-object v0, p0, LV7/p;->p:LU7/b;

    .line 12
    .line 13
    iput-object v0, p0, LV7/p;->q:LU7/b;

    .line 14
    .line 15
    iget-boolean v1, p0, LV7/p;->k:Z

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, LU7/b;->d()LQ7/d;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, LV7/p;->h:LV7/p$b;

    .line 32
    .line 33
    iget-object v1, p0, LV7/p;->q:LU7/b;

    .line 34
    .line 35
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-boolean v2, p0, LV7/p;->n:Z

    .line 39
    .line 40
    invoke-interface {v0, v1, v2}, LV7/p$b;->d(LU7/b;Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_3

    .line 46
    :cond_2
    :goto_0
    iget-object v0, p0, LV7/p;->h:LV7/p$b;

    .line 47
    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    new-instance v1, Ljava/lang/Exception;

    .line 51
    .line 52
    const-string v2, "LoaderTask encountered an unexpected error and could not launch an update."

    .line 53
    .line 54
    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    move-object v1, p1

    .line 59
    :goto_1
    invoke-interface {v0, v1}, LV7/p$b;->onFailure(Ljava/lang/Exception;)V

    .line 60
    .line 61
    .line 62
    :goto_2
    iget-boolean v0, p0, LV7/p;->l:Z

    .line 63
    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    invoke-direct {p0}, LV7/p;->u()V

    .line 67
    .line 68
    .line 69
    :cond_4
    if-eqz p1, :cond_5

    .line 70
    .line 71
    iget-object v0, p0, LV7/p;->g:LW7/g;

    .line 72
    .line 73
    const-string v1, "Unexpected error encountered while loading this app"

    .line 74
    .line 75
    sget-object v2, LW7/b;->r:LW7/b;

    .line 76
    .line 77
    invoke-virtual {v0, v1, p1, v2}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    .line 79
    .line 80
    :cond_5
    monitor-exit p0

    .line 81
    return-void

    .line 82
    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 83
    throw p1
.end method

.method private final k(Lo8/c;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    instance-of v2, v0, LV7/p$f;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, LV7/p$f;

    .line 11
    .line 12
    iget v3, v2, LV7/p$f;->f:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LV7/p$f;->f:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LV7/p$f;

    .line 25
    .line 26
    invoke-direct {v2, v1, v0}, LV7/p$f;-><init>(LV7/p;Lo8/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v2, LV7/p$f;->d:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    iget v4, v2, LV7/p$f;->f:I

    .line 36
    .line 37
    const/4 v5, 0x5

    .line 38
    const/4 v6, 0x4

    .line 39
    const/4 v7, 0x3

    .line 40
    const/4 v8, 0x2

    .line 41
    const/4 v9, 0x1

    .line 42
    const/4 v10, 0x0

    .line 43
    if-eqz v4, :cond_6

    .line 44
    .line 45
    if-eq v4, v9, :cond_5

    .line 46
    .line 47
    if-eq v4, v8, :cond_4

    .line 48
    .line 49
    if-eq v4, v7, :cond_3

    .line 50
    .line 51
    if-eq v4, v6, :cond_2

    .line 52
    .line 53
    if-ne v4, v5, :cond_1

    .line 54
    .line 55
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_7

    .line 59
    .line 60
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :cond_2
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_5

    .line 72
    .line 73
    :cond_3
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_4

    .line 77
    .line 78
    :cond_4
    iget-object v4, v2, LV7/p$f;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v4, LU7/a;

    .line 81
    .line 82
    iget-object v5, v2, LV7/p$f;->a:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v5, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 85
    .line 86
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    .line 88
    .line 89
    goto/16 :goto_3

    .line 90
    .line 91
    :catch_0
    move-exception v0

    .line 92
    goto/16 :goto_2

    .line 93
    .line 94
    :cond_5
    iget-object v4, v2, LV7/p$f;->c:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v4, LQ7/d;

    .line 97
    .line 98
    iget-object v5, v2, LV7/p$f;->b:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v5, LU7/a;

    .line 101
    .line 102
    iget-object v9, v2, LV7/p$f;->a:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v9, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 105
    .line 106
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    move-object v15, v9

    .line 110
    goto :goto_1

    .line 111
    :cond_6
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, v1, LV7/p;->c:LO7/c;

    .line 115
    .line 116
    invoke-virtual {v0}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    new-instance v11, LU7/a;

    .line 121
    .line 122
    iget-object v12, v1, LV7/p;->a:Landroid/content/Context;

    .line 123
    .line 124
    iget-object v13, v1, LV7/p;->b:Lexpo/modules/updates/d;

    .line 125
    .line 126
    iget-object v14, v1, LV7/p;->d:Ljava/io/File;

    .line 127
    .line 128
    iget-object v15, v1, LV7/p;->e:LV7/h;

    .line 129
    .line 130
    iget-object v4, v1, LV7/p;->f:La8/h;

    .line 131
    .line 132
    iget-object v5, v1, LV7/p;->g:LW7/g;

    .line 133
    .line 134
    iget-object v6, v1, LV7/p;->i:LP9/O;

    .line 135
    .line 136
    const/16 v20, 0x80

    .line 137
    .line 138
    const/16 v21, 0x0

    .line 139
    .line 140
    const/16 v19, 0x0

    .line 141
    .line 142
    move-object/from16 v16, v4

    .line 143
    .line 144
    move-object/from16 v17, v5

    .line 145
    .line 146
    move-object/from16 v18, v6

    .line 147
    .line 148
    invoke-direct/range {v11 .. v21}, LU7/a;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;Ljava/io/File;LV7/h;La8/h;LW7/g;LP9/O;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 149
    .line 150
    .line 151
    iput-object v11, v1, LV7/p;->p:LU7/b;

    .line 152
    .line 153
    iget-object v4, v1, LV7/p;->b:Lexpo/modules/updates/d;

    .line 154
    .line 155
    invoke-virtual {v4}, Lexpo/modules/updates/d;->j()Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-eqz v4, :cond_c

    .line 160
    .line 161
    sget-object v4, LX7/a;->a:LX7/a;

    .line 162
    .line 163
    iget-object v5, v1, LV7/p;->a:Landroid/content/Context;

    .line 164
    .line 165
    iget-object v6, v1, LV7/p;->b:Lexpo/modules/updates/d;

    .line 166
    .line 167
    invoke-virtual {v4, v5, v6}, LX7/a;->b(Landroid/content/Context;Lexpo/modules/updates/d;)LX7/d;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4}, LX7/d;->d()LQ7/d;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    iput-object v0, v2, LV7/p$f;->a:Ljava/lang/Object;

    .line 179
    .line 180
    iput-object v11, v2, LV7/p$f;->b:Ljava/lang/Object;

    .line 181
    .line 182
    iput-object v4, v2, LV7/p$f;->c:Ljava/lang/Object;

    .line 183
    .line 184
    iput v9, v2, LV7/p$f;->f:I

    .line 185
    .line 186
    invoke-virtual {v11, v0, v2}, LU7/a;->h(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    if-ne v5, v3, :cond_7

    .line 191
    .line 192
    goto/16 :goto_6

    .line 193
    .line 194
    :cond_7
    move-object v15, v0

    .line 195
    move-object v0, v5

    .line 196
    move-object v5, v11

    .line 197
    :goto_1
    check-cast v0, LQ7/d;

    .line 198
    .line 199
    sget-object v6, LX7/k;->a:LX7/k;

    .line 200
    .line 201
    iget-object v9, v1, LV7/p;->b:Lexpo/modules/updates/d;

    .line 202
    .line 203
    invoke-virtual {v6, v15, v9}, LX7/k;->f(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;)Lorg/json/JSONObject;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    iget-object v9, v1, LV7/p;->f:La8/h;

    .line 208
    .line 209
    invoke-virtual {v9, v4, v0, v6}, La8/h;->c(LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_a

    .line 214
    .line 215
    :try_start_1
    new-instance v11, LV7/b;

    .line 216
    .line 217
    iget-object v12, v1, LV7/p;->a:Landroid/content/Context;

    .line 218
    .line 219
    iget-object v13, v1, LV7/p;->b:Lexpo/modules/updates/d;

    .line 220
    .line 221
    iget-object v14, v1, LV7/p;->g:LW7/g;

    .line 222
    .line 223
    iget-object v0, v1, LV7/p;->d:Ljava/io/File;

    .line 224
    .line 225
    iget-object v4, v1, LV7/p;->i:LP9/O;

    .line 226
    .line 227
    move-object/from16 v16, v0

    .line 228
    .line 229
    move-object/from16 v17, v4

    .line 230
    .line 231
    invoke-direct/range {v11 .. v17}, LV7/b;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;Ljava/io/File;LP9/O;)V

    .line 232
    .line 233
    .line 234
    new-instance v0, LV7/o;

    .line 235
    .line 236
    invoke-direct {v0}, LV7/o;-><init>()V

    .line 237
    .line 238
    .line 239
    iput-object v15, v2, LV7/p$f;->a:Ljava/lang/Object;

    .line 240
    .line 241
    iput-object v5, v2, LV7/p$f;->b:Ljava/lang/Object;

    .line 242
    .line 243
    iput-object v10, v2, LV7/p$f;->c:Ljava/lang/Object;

    .line 244
    .line 245
    iput v8, v2, LV7/p$f;->f:I

    .line 246
    .line 247
    invoke-virtual {v11, v0, v2}, LV7/j;->o(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 251
    if-ne v0, v3, :cond_8

    .line 252
    .line 253
    goto :goto_6

    .line 254
    :cond_8
    move-object v4, v5

    .line 255
    move-object v5, v15

    .line 256
    goto :goto_3

    .line 257
    :catch_1
    move-exception v0

    .line 258
    move-object v4, v5

    .line 259
    move-object v5, v15

    .line 260
    :goto_2
    iget-object v1, v1, LV7/p;->g:LW7/g;

    .line 261
    .line 262
    const-string v6, "Unexpected error copying embedded update"

    .line 263
    .line 264
    sget-object v8, LW7/b;->r:LW7/b;

    .line 265
    .line 266
    invoke-virtual {v1, v6, v0, v8}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 267
    .line 268
    .line 269
    :goto_3
    iput-object v10, v2, LV7/p$f;->a:Ljava/lang/Object;

    .line 270
    .line 271
    iput-object v10, v2, LV7/p$f;->b:Ljava/lang/Object;

    .line 272
    .line 273
    iput-object v10, v2, LV7/p$f;->c:Ljava/lang/Object;

    .line 274
    .line 275
    iput v7, v2, LV7/p$f;->f:I

    .line 276
    .line 277
    invoke-virtual {v4, v5, v2}, LU7/a;->i(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    if-ne v0, v3, :cond_9

    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_9
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object v0

    .line 287
    :catch_2
    move-exception v0

    .line 288
    throw v0

    .line 289
    :cond_a
    iput-object v10, v2, LV7/p$f;->a:Ljava/lang/Object;

    .line 290
    .line 291
    iput-object v10, v2, LV7/p$f;->b:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v10, v2, LV7/p$f;->c:Ljava/lang/Object;

    .line 294
    .line 295
    const/4 v0, 0x4

    .line 296
    iput v0, v2, LV7/p$f;->f:I

    .line 297
    .line 298
    invoke-virtual {v5, v15, v2}, LU7/a;->i(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    if-ne v0, v3, :cond_b

    .line 303
    .line 304
    goto :goto_6

    .line 305
    :cond_b
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 306
    .line 307
    return-object v0

    .line 308
    :cond_c
    const/4 v1, 0x5

    .line 309
    iput v1, v2, LV7/p$f;->f:I

    .line 310
    .line 311
    invoke-virtual {v11, v0, v2}, LU7/a;->i(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    if-ne v0, v3, :cond_d

    .line 316
    .line 317
    :goto_6
    return-object v3

    .line 318
    :cond_d
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 319
    .line 320
    return-object v0
.end method

.method private static final l(LV7/x;)LV7/j$e;
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LV7/j$e;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p0, v0}, LV7/j$e;-><init>(Z)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method private final m(Lo8/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LV7/p$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LV7/p$g;

    .line 7
    .line 8
    iget v1, v0, LV7/p$g;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LV7/p$g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LV7/p$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LV7/p$g;-><init>(LV7/p;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LV7/p$g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LV7/p$g;->c:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :try_start_1
    iput v4, v0, LV7/p$g;->c:I

    .line 57
    .line 58
    invoke-direct {p0, v0}, LV7/p;->n(Lo8/c;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v1, :cond_3

    .line 63
    .line 64
    return-object v1

    .line 65
    :cond_3
    :goto_1
    monitor-enter p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 66
    :try_start_2
    iput-boolean v4, p0, LV7/p;->k:Z

    .line 67
    .line 68
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    .line 70
    :try_start_3
    monitor-exit p0

    .line 71
    const/4 p1, 0x0

    .line 72
    invoke-direct {p0, p1}, LV7/p;->i(Ljava/lang/Exception;)V

    .line 73
    .line 74
    .line 75
    iput-boolean v3, p0, LV7/p;->j:Z

    .line 76
    .line 77
    invoke-direct {p0}, LV7/p;->r()V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, LV7/p;->h:LV7/p$b;

    .line 81
    .line 82
    invoke-interface {p1}, LV7/p$b;->g()V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :catchall_0
    move-exception p1

    .line 87
    monitor-exit p0

    .line 88
    throw p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 89
    :goto_2
    invoke-direct {p0, p1}, LV7/p;->i(Ljava/lang/Exception;)V

    .line 90
    .line 91
    .line 92
    iput-boolean v3, p0, LV7/p;->j:Z

    .line 93
    .line 94
    invoke-direct {p0}, LV7/p;->r()V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 98
    .line 99
    invoke-interface {p0}, LV7/p$b;->g()V

    .line 100
    .line 101
    .line 102
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0

    .line 105
    :catch_1
    move-exception p0

    .line 106
    throw p0
.end method

.method private final n(Lo8/c;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    instance-of v2, v0, LV7/p$h;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, LV7/p$h;

    .line 11
    .line 12
    iget v3, v2, LV7/p$h;->f:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LV7/p$h;->f:I

    .line 22
    .line 23
    :goto_0
    move-object v12, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, LV7/p$h;

    .line 26
    .line 27
    invoke-direct {v2, v1, v0}, LV7/p$h;-><init>(LV7/p;Lo8/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v12, LV7/p$h;->d:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget v3, v12, LV7/p$h;->f:I

    .line 38
    .line 39
    const/4 v13, 0x3

    .line 40
    const/4 v14, 0x2

    .line 41
    const/4 v15, 0x1

    .line 42
    const/4 v4, 0x0

    .line 43
    if-eqz v3, :cond_5

    .line 44
    .line 45
    if-eq v3, v15, :cond_3

    .line 46
    .line 47
    if-eq v3, v14, :cond_2

    .line 48
    .line 49
    if-ne v3, v13, :cond_1

    .line 50
    .line 51
    iget-object v2, v12, LV7/p$h;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v2, LU7/a;

    .line 54
    .line 55
    iget-object v3, v12, LV7/p$h;->b:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v3, LQ7/d;

    .line 58
    .line 59
    iget-object v5, v12, LV7/p$h;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v5, LP9/B0;

    .line 62
    .line 63
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    move-object v14, v4

    .line 67
    goto/16 :goto_7

    .line 68
    .line 69
    :catchall_0
    move-exception v0

    .line 70
    move-object v14, v4

    .line 71
    goto/16 :goto_10

    .line 72
    .line 73
    :catch_0
    move-exception v0

    .line 74
    move-object v14, v4

    .line 75
    goto/16 :goto_b

    .line 76
    .line 77
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 80
    .line 81
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :cond_2
    iget-object v3, v12, LV7/p$h;->b:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v5, v3

    .line 88
    check-cast v5, LP9/B0;

    .line 89
    .line 90
    iget-object v3, v12, LV7/p$h;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v3, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 93
    .line 94
    :try_start_1
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    .line 96
    .line 97
    move-object v14, v4

    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :catch_1
    move-exception v0

    .line 101
    move-object v14, v4

    .line 102
    goto/16 :goto_e

    .line 103
    .line 104
    :cond_3
    iget-object v3, v12, LV7/p$h;->b:Ljava/lang/Object;

    .line 105
    .line 106
    move-object v5, v3

    .line 107
    check-cast v5, LP9/B0;

    .line 108
    .line 109
    iget-object v3, v12, LV7/p$h;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v3, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 112
    .line 113
    :try_start_2
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 114
    .line 115
    .line 116
    :cond_4
    move-object v7, v3

    .line 117
    move-object v3, v5

    .line 118
    goto :goto_3

    .line 119
    :cond_5
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iget-object v0, v1, LV7/p;->c:LO7/c;

    .line 123
    .line 124
    invoke-virtual {v0}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 125
    .line 126
    .line 127
    move-result-object v20

    .line 128
    iget-object v0, v1, LV7/p;->h:LV7/p$b;

    .line 129
    .line 130
    invoke-interface {v0}, LV7/p$b;->h()V

    .line 131
    .line 132
    .line 133
    new-instance v16, LV7/u;

    .line 134
    .line 135
    iget-object v0, v1, LV7/p;->a:Landroid/content/Context;

    .line 136
    .line 137
    iget-object v3, v1, LV7/p;->b:Lexpo/modules/updates/d;

    .line 138
    .line 139
    iget-object v5, v1, LV7/p;->g:LW7/g;

    .line 140
    .line 141
    iget-object v6, v1, LV7/p;->e:LV7/h;

    .line 142
    .line 143
    iget-object v7, v1, LV7/p;->d:Ljava/io/File;

    .line 144
    .line 145
    iget-object v8, v1, LV7/p;->p:LU7/b;

    .line 146
    .line 147
    if-eqz v8, :cond_6

    .line 148
    .line 149
    invoke-interface {v8}, LU7/b;->d()LQ7/d;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    move-object/from16 v23, v8

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_6
    move-object/from16 v23, v4

    .line 157
    .line 158
    :goto_2
    iget-object v8, v1, LV7/p;->i:LP9/O;

    .line 159
    .line 160
    move-object/from16 v17, v0

    .line 161
    .line 162
    move-object/from16 v18, v3

    .line 163
    .line 164
    move-object/from16 v19, v5

    .line 165
    .line 166
    move-object/from16 v21, v6

    .line 167
    .line 168
    move-object/from16 v22, v7

    .line 169
    .line 170
    move-object/from16 v24, v8

    .line 171
    .line 172
    invoke-direct/range {v16 .. v24}, LV7/u;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;LV7/h;Ljava/io/File;LQ7/d;LP9/O;)V

    .line 173
    .line 174
    .line 175
    move-object/from16 v0, v16

    .line 176
    .line 177
    move-object/from16 v3, v20

    .line 178
    .line 179
    new-instance v5, LV7/m;

    .line 180
    .line 181
    invoke-direct {v5, v1}, LV7/m;-><init>(LV7/p;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, v5}, LV7/j;->u(Lkotlin/jvm/functions/Function1;)V

    .line 185
    .line 186
    .line 187
    iget-object v6, v1, LV7/p;->i:LP9/O;

    .line 188
    .line 189
    new-instance v9, LV7/p$i;

    .line 190
    .line 191
    invoke-direct {v9, v0, v1, v4}, LV7/p$i;-><init>(LV7/u;LV7/p;Lo8/c;)V

    .line 192
    .line 193
    .line 194
    const/4 v10, 0x3

    .line 195
    const/4 v11, 0x0

    .line 196
    const/4 v7, 0x0

    .line 197
    const/4 v8, 0x0

    .line 198
    invoke-static/range {v6 .. v11}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    :try_start_3
    new-instance v6, LV7/n;

    .line 203
    .line 204
    invoke-direct {v6, v1}, LV7/n;-><init>(LV7/p;)V

    .line 205
    .line 206
    .line 207
    iput-object v3, v12, LV7/p$h;->a:Ljava/lang/Object;

    .line 208
    .line 209
    iput-object v5, v12, LV7/p$h;->b:Ljava/lang/Object;

    .line 210
    .line 211
    iput v15, v12, LV7/p$h;->f:I

    .line 212
    .line 213
    invoke-virtual {v0, v6, v12}, LV7/j;->o(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 217
    if-ne v0, v2, :cond_4

    .line 218
    .line 219
    goto/16 :goto_6

    .line 220
    .line 221
    :goto_3
    :try_start_4
    move-object v11, v0

    .line 222
    check-cast v11, LV7/j$d;

    .line 223
    .line 224
    sget-object v0, LV7/u;->w:LV7/u$a;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_c
    .catchall {:try_start_4 .. :try_end_4} :catchall_b

    .line 225
    .line 226
    move-object v5, v4

    .line 227
    :try_start_5
    iget-object v4, v1, LV7/p;->a:Landroid/content/Context;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_b
    .catchall {:try_start_5 .. :try_end_5} :catchall_a

    .line 228
    .line 229
    move-object v6, v5

    .line 230
    :try_start_6
    iget-object v5, v1, LV7/p;->b:Lexpo/modules/updates/d;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_a
    .catchall {:try_start_6 .. :try_end_6} :catchall_9

    .line 231
    .line 232
    move-object v8, v6

    .line 233
    :try_start_7
    iget-object v6, v1, LV7/p;->g:LW7/g;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_9
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    .line 234
    .line 235
    move-object v9, v8

    .line 236
    :try_start_8
    iget-object v8, v1, LV7/p;->f:La8/h;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    .line 237
    .line 238
    move-object v10, v9

    .line 239
    :try_start_9
    iget-object v9, v1, LV7/p;->d:Ljava/io/File;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_7
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 240
    .line 241
    :try_start_a
    iget-object v10, v1, LV7/p;->p:LU7/b;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 242
    .line 243
    if-eqz v10, :cond_7

    .line 244
    .line 245
    :try_start_b
    invoke-interface {v10}, LU7/b;->d()LQ7/d;

    .line 246
    .line 247
    .line 248
    move-result-object v10
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 249
    goto :goto_4

    .line 250
    :catchall_1
    move-exception v0

    .line 251
    move-object v5, v3

    .line 252
    const/4 v14, 0x0

    .line 253
    goto/16 :goto_10

    .line 254
    .line 255
    :catch_2
    move-exception v0

    .line 256
    move-object v5, v3

    .line 257
    const/4 v14, 0x0

    .line 258
    goto/16 :goto_e

    .line 259
    .line 260
    :cond_7
    const/4 v10, 0x0

    .line 261
    :goto_4
    :try_start_c
    iput-object v7, v12, LV7/p$h;->a:Ljava/lang/Object;

    .line 262
    .line 263
    iput-object v3, v12, LV7/p$h;->b:Ljava/lang/Object;

    .line 264
    .line 265
    iput v14, v12, LV7/p$h;->f:I
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_6
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 266
    .line 267
    move-object/from16 v16, v3

    .line 268
    .line 269
    const/4 v14, 0x0

    .line 270
    move-object v3, v0

    .line 271
    :try_start_d
    invoke-virtual/range {v3 .. v12}, LV7/u$a;->e(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/j$d;Lo8/c;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v0
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_5
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 275
    if-ne v0, v2, :cond_8

    .line 276
    .line 277
    goto :goto_6

    .line 278
    :cond_8
    move-object v3, v7

    .line 279
    move-object/from16 v5, v16

    .line 280
    .line 281
    :goto_5
    :try_start_e
    check-cast v0, LV7/q;

    .line 282
    .line 283
    invoke-virtual {v0}, LV7/q;->c()LQ7/d;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    new-instance v16, LU7/a;

    .line 288
    .line 289
    iget-object v4, v1, LV7/p;->a:Landroid/content/Context;

    .line 290
    .line 291
    iget-object v6, v1, LV7/p;->b:Lexpo/modules/updates/d;

    .line 292
    .line 293
    iget-object v7, v1, LV7/p;->d:Ljava/io/File;

    .line 294
    .line 295
    iget-object v8, v1, LV7/p;->e:LV7/h;

    .line 296
    .line 297
    iget-object v9, v1, LV7/p;->f:La8/h;

    .line 298
    .line 299
    iget-object v10, v1, LV7/p;->g:LW7/g;

    .line 300
    .line 301
    iget-object v11, v1, LV7/p;->i:LP9/O;

    .line 302
    .line 303
    const/16 v25, 0x80

    .line 304
    .line 305
    const/16 v26, 0x0

    .line 306
    .line 307
    const/16 v24, 0x0

    .line 308
    .line 309
    move-object/from16 v17, v4

    .line 310
    .line 311
    move-object/from16 v18, v6

    .line 312
    .line 313
    move-object/from16 v19, v7

    .line 314
    .line 315
    move-object/from16 v20, v8

    .line 316
    .line 317
    move-object/from16 v21, v9

    .line 318
    .line 319
    move-object/from16 v22, v10

    .line 320
    .line 321
    move-object/from16 v23, v11

    .line 322
    .line 323
    invoke-direct/range {v16 .. v26}, LU7/a;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;Ljava/io/File;LV7/h;La8/h;LW7/g;LP9/O;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_4
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 324
    .line 325
    .line 326
    move-object/from16 v4, v16

    .line 327
    .line 328
    :try_start_f
    iput-object v5, v12, LV7/p$h;->a:Ljava/lang/Object;

    .line 329
    .line 330
    iput-object v0, v12, LV7/p$h;->b:Ljava/lang/Object;

    .line 331
    .line 332
    iput-object v4, v12, LV7/p$h;->c:Ljava/lang/Object;

    .line 333
    .line 334
    iput v13, v12, LV7/p$h;->f:I

    .line 335
    .line 336
    invoke-virtual {v4, v3, v12}, LU7/a;->i(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    if-ne v3, v2, :cond_9

    .line 341
    .line 342
    :goto_6
    return-object v2

    .line 343
    :cond_9
    move-object v3, v0

    .line 344
    move-object v2, v4

    .line 345
    :goto_7
    monitor-enter p0
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_3
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 346
    :try_start_10
    iget-boolean v0, v1, LV7/p;->m:Z

    .line 347
    .line 348
    if-nez v0, :cond_a

    .line 349
    .line 350
    iput-object v2, v1, LV7/p;->p:LU7/b;

    .line 351
    .line 352
    iput-boolean v15, v1, LV7/p;->n:Z

    .line 353
    .line 354
    goto :goto_8

    .line 355
    :catchall_2
    move-exception v0

    .line 356
    goto :goto_a

    .line 357
    :cond_a
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    .line 358
    .line 359
    :try_start_11
    monitor-exit p0

    .line 360
    if-nez v3, :cond_b

    .line 361
    .line 362
    iget-object v0, v1, LV7/p;->h:LV7/p$b;

    .line 363
    .line 364
    sget-object v2, LV7/p$e;->b:LV7/p$e;

    .line 365
    .line 366
    invoke-interface {v0, v2, v14, v14}, LV7/p$b;->b(LV7/p$e;LQ7/d;Ljava/lang/Exception;)V

    .line 367
    .line 368
    .line 369
    goto :goto_9

    .line 370
    :catchall_3
    move-exception v0

    .line 371
    goto/16 :goto_10

    .line 372
    .line 373
    :catch_3
    move-exception v0

    .line 374
    goto :goto_b

    .line 375
    :cond_b
    iget-object v0, v1, LV7/p;->h:LV7/p$b;

    .line 376
    .line 377
    sget-object v2, LV7/p$e;->c:LV7/p$e;

    .line 378
    .line 379
    invoke-interface {v0, v2, v3, v14}, LV7/p$b;->b(LV7/p$e;LQ7/d;Ljava/lang/Exception;)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_3
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    .line 380
    .line 381
    .line 382
    :goto_9
    invoke-static {v5, v14, v15, v14}, LP9/B0$a;->b(LP9/B0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 386
    .line 387
    return-object v0

    .line 388
    :goto_a
    :try_start_12
    monitor-exit p0

    .line 389
    throw v0
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_3
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 390
    :goto_b
    :try_start_13
    iget-object v2, v1, LV7/p;->h:LV7/p$b;

    .line 391
    .line 392
    sget-object v3, LV7/p$e;->a:LV7/p$e;

    .line 393
    .line 394
    invoke-interface {v2, v3, v14, v0}, LV7/p$b;->b(LV7/p$e;LQ7/d;Ljava/lang/Exception;)V

    .line 395
    .line 396
    .line 397
    iget-object v2, v1, LV7/p;->g:LW7/g;

    .line 398
    .line 399
    const-string v3, "Loaded new update but it failed to launch"

    .line 400
    .line 401
    sget-object v4, LW7/b;->n:LW7/b;

    .line 402
    .line 403
    invoke-virtual {v2, v3, v0, v4}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 404
    .line 405
    .line 406
    throw v0
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_4
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    .line 407
    :catch_4
    move-exception v0

    .line 408
    goto/16 :goto_e

    .line 409
    .line 410
    :catchall_4
    move-exception v0

    .line 411
    :goto_c
    move-object/from16 v5, v16

    .line 412
    .line 413
    goto/16 :goto_10

    .line 414
    .line 415
    :catch_5
    move-exception v0

    .line 416
    :goto_d
    move-object/from16 v5, v16

    .line 417
    .line 418
    goto/16 :goto_e

    .line 419
    .line 420
    :catchall_5
    move-exception v0

    .line 421
    move-object/from16 v16, v3

    .line 422
    .line 423
    const/4 v14, 0x0

    .line 424
    goto :goto_c

    .line 425
    :catch_6
    move-exception v0

    .line 426
    move-object/from16 v16, v3

    .line 427
    .line 428
    const/4 v14, 0x0

    .line 429
    goto :goto_d

    .line 430
    :catchall_6
    move-exception v0

    .line 431
    move-object/from16 v16, v3

    .line 432
    .line 433
    move-object v14, v10

    .line 434
    goto :goto_c

    .line 435
    :catch_7
    move-exception v0

    .line 436
    move-object/from16 v16, v3

    .line 437
    .line 438
    move-object v14, v10

    .line 439
    goto :goto_d

    .line 440
    :catchall_7
    move-exception v0

    .line 441
    move-object/from16 v16, v3

    .line 442
    .line 443
    move-object v14, v9

    .line 444
    goto :goto_c

    .line 445
    :catch_8
    move-exception v0

    .line 446
    move-object/from16 v16, v3

    .line 447
    .line 448
    move-object v14, v9

    .line 449
    goto :goto_d

    .line 450
    :catchall_8
    move-exception v0

    .line 451
    move-object/from16 v16, v3

    .line 452
    .line 453
    move-object v14, v8

    .line 454
    goto :goto_c

    .line 455
    :catch_9
    move-exception v0

    .line 456
    move-object/from16 v16, v3

    .line 457
    .line 458
    move-object v14, v8

    .line 459
    goto :goto_d

    .line 460
    :catchall_9
    move-exception v0

    .line 461
    move-object/from16 v16, v3

    .line 462
    .line 463
    move-object v14, v6

    .line 464
    goto :goto_c

    .line 465
    :catch_a
    move-exception v0

    .line 466
    move-object/from16 v16, v3

    .line 467
    .line 468
    move-object v14, v6

    .line 469
    goto :goto_d

    .line 470
    :catchall_a
    move-exception v0

    .line 471
    move-object/from16 v16, v3

    .line 472
    .line 473
    move-object v14, v5

    .line 474
    goto :goto_c

    .line 475
    :catch_b
    move-exception v0

    .line 476
    move-object/from16 v16, v3

    .line 477
    .line 478
    move-object v14, v5

    .line 479
    goto :goto_d

    .line 480
    :catchall_b
    move-exception v0

    .line 481
    move-object/from16 v16, v3

    .line 482
    .line 483
    move-object v14, v4

    .line 484
    goto :goto_c

    .line 485
    :catch_c
    move-exception v0

    .line 486
    move-object/from16 v16, v3

    .line 487
    .line 488
    move-object v14, v4

    .line 489
    goto :goto_d

    .line 490
    :goto_e
    :try_start_14
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    if-eqz v2, :cond_c

    .line 495
    .line 496
    const-string v3, "Loaded new update but it failed to launch"

    .line 497
    .line 498
    const/4 v4, 0x0

    .line 499
    const/4 v6, 0x2

    .line 500
    invoke-static {v2, v3, v4, v6, v14}, Lkotlin/text/StringsKt;->Q(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-ne v2, v15, :cond_c

    .line 505
    .line 506
    goto :goto_f

    .line 507
    :cond_c
    iget-object v2, v1, LV7/p;->h:LV7/p$b;

    .line 508
    .line 509
    sget-object v3, LV7/p$e;->a:LV7/p$e;

    .line 510
    .line 511
    invoke-interface {v2, v3, v14, v0}, LV7/p$b;->b(LV7/p$e;LQ7/d;Ljava/lang/Exception;)V

    .line 512
    .line 513
    .line 514
    iget-object v1, v1, LV7/p;->g:LW7/g;

    .line 515
    .line 516
    const-string v2, "Failed to download remote update"

    .line 517
    .line 518
    sget-object v3, LW7/b;->n:LW7/b;

    .line 519
    .line 520
    invoke-virtual {v1, v2, v0, v3}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 521
    .line 522
    .line 523
    :goto_f
    throw v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    .line 524
    :goto_10
    invoke-static {v5, v14, v15, v14}, LP9/B0$a;->b(LP9/B0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    throw v0
.end method

.method private static final o(LV7/p;D)Lkotlin/Unit;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LV7/p$b;->j(D)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final p(LV7/p;LV7/x;)LV7/j$e;
    .locals 7

    .line 1
    const-string v0, "updateResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LV7/x;->a()LV7/y$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, LV7/y$a;->a()LV7/w;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, v1

    .line 19
    :goto_0
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    instance-of p1, v0, LV7/w$c;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iput-boolean v3, p0, LV7/p;->n:Z

    .line 28
    .line 29
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 30
    .line 31
    new-instance p1, LV7/p$c$b;

    .line 32
    .line 33
    check-cast v0, LV7/w$c;

    .line 34
    .line 35
    invoke-virtual {v0}, LV7/w$c;->b()Ljava/util/Date;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-direct {p1, v0}, LV7/p$c$b;-><init>(Ljava/util/Date;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p0, p1}, LV7/p$b;->f(LV7/p$c;)V

    .line 43
    .line 44
    .line 45
    new-instance p0, LV7/j$e;

    .line 46
    .line 47
    invoke-direct {p0, v2}, LV7/j$e;-><init>(Z)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_1
    instance-of p1, v0, LV7/w$b;

    .line 52
    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    iput-boolean v3, p0, LV7/p;->n:Z

    .line 56
    .line 57
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 58
    .line 59
    new-instance p1, LV7/p$c$a;

    .line 60
    .line 61
    sget-object v0, LV7/p$d;->b:LV7/p$d;

    .line 62
    .line 63
    invoke-direct {p1, v0}, LV7/p$c$a;-><init>(LV7/p$d;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p0, p1}, LV7/p$b;->f(LV7/p$c;)V

    .line 67
    .line 68
    .line 69
    new-instance p0, LV7/j$e;

    .line 70
    .line 71
    invoke-direct {p0, v2}, LV7/j$e;-><init>(Z)V

    .line 72
    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_2
    new-instance p0, Ll8/k;

    .line 76
    .line 77
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 78
    .line 79
    .line 80
    throw p0

    .line 81
    :cond_3
    invoke-virtual {p1}, LV7/x;->b()LV7/y$b;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    invoke-virtual {v0}, LV7/y$b;->a()LX7/q;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    move-object v0, v1

    .line 93
    :goto_1
    if-nez v0, :cond_5

    .line 94
    .line 95
    iput-boolean v3, p0, LV7/p;->n:Z

    .line 96
    .line 97
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 98
    .line 99
    new-instance p1, LV7/p$c$a;

    .line 100
    .line 101
    sget-object v0, LV7/p$d;->b:LV7/p$d;

    .line 102
    .line 103
    invoke-direct {p1, v0}, LV7/p$c$a;-><init>(LV7/p$d;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p0, p1}, LV7/p$b;->f(LV7/p$c;)V

    .line 107
    .line 108
    .line 109
    new-instance p0, LV7/j$e;

    .line 110
    .line 111
    invoke-direct {p0, v2}, LV7/j$e;-><init>(Z)V

    .line 112
    .line 113
    .line 114
    return-object p0

    .line 115
    :cond_5
    iget-object v4, p0, LV7/p;->f:La8/h;

    .line 116
    .line 117
    invoke-interface {v0}, LX7/q;->d()LQ7/d;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    iget-object v6, p0, LV7/p;->p:LU7/b;

    .line 122
    .line 123
    if-eqz v6, :cond_6

    .line 124
    .line 125
    invoke-interface {v6}, LU7/b;->d()LQ7/d;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    goto :goto_2

    .line 130
    :cond_6
    move-object v6, v1

    .line 131
    :goto_2
    invoke-virtual {p1}, LV7/x;->c()LX7/n;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-eqz p1, :cond_7

    .line 136
    .line 137
    invoke-virtual {p1}, LX7/n;->d()Lorg/json/JSONObject;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    :cond_7
    invoke-virtual {v4, v5, v6, v1}, La8/h;->c(LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_8

    .line 146
    .line 147
    iput-boolean v2, p0, LV7/p;->n:Z

    .line 148
    .line 149
    iget-object p1, p0, LV7/p;->h:LV7/p$b;

    .line 150
    .line 151
    invoke-interface {p1, v0}, LV7/p$b;->e(LX7/q;)V

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, LV7/p;->h:LV7/p$b;

    .line 155
    .line 156
    new-instance v1, LV7/p$c$d;

    .line 157
    .line 158
    invoke-interface {v0}, LX7/q;->a()Lz7/d;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Lz7/d;->f()Lorg/json/JSONObject;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-direct {v1, v0}, LV7/p$c$d;-><init>(Lorg/json/JSONObject;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {p1, v1}, LV7/p$b;->f(LV7/p$c;)V

    .line 170
    .line 171
    .line 172
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 173
    .line 174
    invoke-interface {p0}, LV7/p$b;->c()V

    .line 175
    .line 176
    .line 177
    new-instance p0, LV7/j$e;

    .line 178
    .line 179
    invoke-direct {p0, v3}, LV7/j$e;-><init>(Z)V

    .line 180
    .line 181
    .line 182
    return-object p0

    .line 183
    :cond_8
    iput-boolean v3, p0, LV7/p;->n:Z

    .line 184
    .line 185
    iget-object p0, p0, LV7/p;->h:LV7/p$b;

    .line 186
    .line 187
    new-instance p1, LV7/p$c$a;

    .line 188
    .line 189
    sget-object v0, LV7/p$d;->c:LV7/p$d;

    .line 190
    .line 191
    invoke-direct {p1, v0}, LV7/p$c$a;-><init>(LV7/p$d;)V

    .line 192
    .line 193
    .line 194
    invoke-interface {p0, p1}, LV7/p$b;->f(LV7/p$c;)V

    .line 195
    .line 196
    .line 197
    new-instance p0, LV7/j$e;

    .line 198
    .line 199
    invoke-direct {p0, v2}, LV7/j$e;-><init>(Z)V

    .line 200
    .line 201
    .line 202
    return-object p0
.end method

.method private final declared-synchronized q()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LV7/p;->k:Z

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-boolean v0, p0, LV7/p;->l:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, v0}, LV7/p;->i(Ljava/lang/Exception;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw v0
.end method

.method private final r()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LV7/p;->q:LU7/b;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LU7/b;->d()LQ7/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, LV7/p;->c:LO7/c;

    .line 17
    .line 18
    invoke-virtual {v1}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, LV7/p;->b:Lexpo/modules/updates/d;

    .line 23
    .line 24
    iget-object v3, p0, LV7/p;->d:Ljava/io/File;

    .line 25
    .line 26
    iget-object v4, p0, LV7/p;->f:La8/h;

    .line 27
    .line 28
    invoke-static {v2, v1, v3, v0, v4}, LO7/d;->a(Lexpo/modules/updates/d;Lexpo/modules/updates/db/UpdatesDatabase;Ljava/io/File;LQ7/d;La8/h;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_1
    monitor-exit p0

    .line 36
    throw v0
.end method

.method private static final t(LV7/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV7/p;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final declared-synchronized u()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, LV7/p;->l:Z

    .line 4
    .line 5
    iget-object v0, p0, LV7/p;->o:Landroid/os/HandlerThread;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method private final declared-synchronized v()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LV7/p;->l:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LV7/p;->l:Z

    .line 8
    .line 9
    invoke-direct {p0}, LV7/p;->q()V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    invoke-direct {p0}, LV7/p;->u()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw v0
.end method


# virtual methods
.method public final j()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LV7/p;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public final s(Lo8/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p1, LV7/p$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LV7/p$j;

    .line 7
    .line 8
    iget v1, v0, LV7/p$j;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LV7/p$j;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LV7/p$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LV7/p$j;-><init>(LV7/p;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LV7/p$j;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LV7/p$j;->e:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x4

    .line 35
    const/4 v5, 0x3

    .line 36
    const/4 v6, 0x2

    .line 37
    const/4 v7, 0x1

    .line 38
    if-eqz v2, :cond_4

    .line 39
    .line 40
    if-eq v2, v7, :cond_3

    .line 41
    .line 42
    if-eq v2, v6, :cond_2

    .line 43
    .line 44
    if-eq v2, v5, :cond_2

    .line 45
    .line 46
    if-ne v2, v4, :cond_1

    .line 47
    .line 48
    iget-object v0, v0, LV7/p$j;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Ljava/lang/Exception;

    .line 51
    .line 52
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-boolean v2, v0, LV7/p$j;->a:Z

    .line 66
    .line 67
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    goto/16 :goto_7

    .line 71
    .line 72
    :catch_0
    move-exception p1

    .line 73
    goto/16 :goto_3

    .line 74
    .line 75
    :cond_3
    iget-boolean v2, v0, LV7/p$j;->a:Z

    .line 76
    .line 77
    :try_start_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iput-boolean v7, p0, LV7/p;->j:Z

    .line 85
    .line 86
    sget-object p1, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 87
    .line 88
    iget-object v2, p0, LV7/p;->b:Lexpo/modules/updates/d;

    .line 89
    .line 90
    iget-object v8, p0, LV7/p;->g:LW7/g;

    .line 91
    .line 92
    iget-object v9, p0, LV7/p;->a:Landroid/content/Context;

    .line 93
    .line 94
    invoke-virtual {p1, v2, v8, v9}, Lexpo/modules/updates/g;->l(Lexpo/modules/updates/d;LW7/g;Landroid/content/Context;)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    iget-object p1, p0, LV7/p;->b:Lexpo/modules/updates/d;

    .line 99
    .line 100
    invoke-virtual {p1}, Lexpo/modules/updates/d;->l()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-lez p1, :cond_5

    .line 105
    .line 106
    if-eqz v2, :cond_5

    .line 107
    .line 108
    iget-object v8, p0, LV7/p;->o:Landroid/os/HandlerThread;

    .line 109
    .line 110
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    .line 111
    .line 112
    .line 113
    new-instance v8, Landroid/os/Handler;

    .line 114
    .line 115
    iget-object v9, p0, LV7/p;->o:Landroid/os/HandlerThread;

    .line 116
    .line 117
    invoke-virtual {v9}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 118
    .line 119
    .line 120
    move-result-object v9

    .line 121
    invoke-direct {v8, v9}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 122
    .line 123
    .line 124
    new-instance v9, LV7/l;

    .line 125
    .line 126
    invoke-direct {v9, p0}, LV7/l;-><init>(LV7/p;)V

    .line 127
    .line 128
    .line 129
    int-to-long v10, p1

    .line 130
    invoke-virtual {v8, v9, v10, v11}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_5
    iput-boolean v7, p0, LV7/p;->l:Z

    .line 139
    .line 140
    :goto_1
    :try_start_2
    iput-boolean v2, v0, LV7/p$j;->a:Z

    .line 141
    .line 142
    iput v7, v0, LV7/p$j;->e:I

    .line 143
    .line 144
    invoke-direct {p0, v0}, LV7/p;->k(Lo8/c;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    if-ne p1, v1, :cond_6

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_6
    :goto_2
    iget-object p1, p0, LV7/p;->p:LU7/b;

    .line 152
    .line 153
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-interface {p1}, LU7/b;->d()LQ7/d;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    if-eqz p1, :cond_7

    .line 161
    .line 162
    iget-object p1, p0, LV7/p;->h:LV7/p$b;

    .line 163
    .line 164
    iget-object v8, p0, LV7/p;->p:LU7/b;

    .line 165
    .line 166
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v8}, LU7/b;->d()LQ7/d;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-interface {p1, v8}, LV7/p$b;->i(LQ7/d;)Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-nez p1, :cond_7

    .line 181
    .line 182
    invoke-direct {p0}, LV7/p;->u()V

    .line 183
    .line 184
    .line 185
    const/4 p1, 0x0

    .line 186
    iput-object p1, p0, LV7/p;->p:LU7/b;

    .line 187
    .line 188
    iput-boolean v2, v0, LV7/p$j;->a:Z

    .line 189
    .line 190
    iput v6, v0, LV7/p$j;->e:I

    .line 191
    .line 192
    invoke-direct {p0, v0}, LV7/p;->m(Lo8/c;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    if-ne p0, v1, :cond_b

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_7
    monitor-enter p0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 200
    :try_start_3
    iput-boolean v7, p0, LV7/p;->k:Z

    .line 201
    .line 202
    invoke-direct {p0}, LV7/p;->q()V

    .line 203
    .line 204
    .line 205
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 206
    .line 207
    :try_start_4
    monitor-exit p0

    .line 208
    if-eqz v2, :cond_8

    .line 209
    .line 210
    iput-boolean v2, v0, LV7/p$j;->a:Z

    .line 211
    .line 212
    iput v5, v0, LV7/p$j;->e:I

    .line 213
    .line 214
    invoke-direct {p0, v0}, LV7/p;->m(Lo8/c;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    if-ne p0, v1, :cond_b

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_8
    iput-boolean v3, p0, LV7/p;->j:Z

    .line 222
    .line 223
    invoke-direct {p0}, LV7/p;->r()V

    .line 224
    .line 225
    .line 226
    iget-object p1, p0, LV7/p;->h:LV7/p$b;

    .line 227
    .line 228
    invoke-interface {p1}, LV7/p$b;->g()V

    .line 229
    .line 230
    .line 231
    goto :goto_7

    .line 232
    :catchall_0
    move-exception p1

    .line 233
    monitor-exit p0

    .line 234
    throw p1
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 235
    :goto_3
    if-nez v2, :cond_9

    .line 236
    .line 237
    invoke-direct {p0, p1}, LV7/p;->i(Ljava/lang/Exception;)V

    .line 238
    .line 239
    .line 240
    iput-boolean v3, p0, LV7/p;->j:Z

    .line 241
    .line 242
    iget-object v0, p0, LV7/p;->h:LV7/p$b;

    .line 243
    .line 244
    invoke-interface {v0}, LV7/p$b;->g()V

    .line 245
    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_9
    iput-object p1, v0, LV7/p$j;->b:Ljava/lang/Object;

    .line 249
    .line 250
    iput v4, v0, LV7/p$j;->e:I

    .line 251
    .line 252
    invoke-direct {p0, v0}, LV7/p;->m(Lo8/c;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    if-ne v0, v1, :cond_a

    .line 257
    .line 258
    :goto_4
    return-object v1

    .line 259
    :cond_a
    move-object v0, p1

    .line 260
    :goto_5
    move-object p1, v0

    .line 261
    :goto_6
    iget-object p0, p0, LV7/p;->g:LW7/g;

    .line 262
    .line 263
    const-string v0, "Failed to launch embedded or launchable update"

    .line 264
    .line 265
    sget-object v1, LW7/b;->n:LW7/b;

    .line 266
    .line 267
    invoke-virtual {p0, v0, p1, v1}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 268
    .line 269
    .line 270
    :cond_b
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 271
    .line 272
    return-object p0

    .line 273
    :catch_1
    move-exception p0

    .line 274
    throw p0
.end method
