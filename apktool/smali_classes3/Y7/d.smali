.class public final LY7/d;
.super LY7/j;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lexpo/modules/updates/d;

.field private final c:LW7/g;

.field private final d:LO7/c;

.field private final e:Ljava/io/File;

.field private final f:LV7/h;

.field private final g:La8/h;

.field private final h:Lkotlin/jvm/functions/Function0;

.field private final i:LP9/O;

.field private final j:Lkotlin/jvm/functions/Function1;

.field private final k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;LO7/c;Ljava/io/File;LV7/h;La8/h;Lkotlin/jvm/functions/Function0;LP9/O;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "updatesConfiguration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "logger"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "databaseHolder"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "updatesDirectory"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "fileDownloader"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "selectionPolicy"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "getLaunchedUpdate"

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
    const-string v0, "callback"

    .line 47
    .line 48
    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, LY7/j;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LY7/d;->a:Landroid/content/Context;

    .line 55
    .line 56
    iput-object p2, p0, LY7/d;->b:Lexpo/modules/updates/d;

    .line 57
    .line 58
    iput-object p3, p0, LY7/d;->c:LW7/g;

    .line 59
    .line 60
    iput-object p4, p0, LY7/d;->d:LO7/c;

    .line 61
    .line 62
    iput-object p5, p0, LY7/d;->e:Ljava/io/File;

    .line 63
    .line 64
    iput-object p6, p0, LY7/d;->f:LV7/h;

    .line 65
    .line 66
    iput-object p7, p0, LY7/d;->g:La8/h;

    .line 67
    .line 68
    iput-object p8, p0, LY7/d;->h:Lkotlin/jvm/functions/Function0;

    .line 69
    .line 70
    iput-object p9, p0, LY7/d;->i:LP9/O;

    .line 71
    .line 72
    iput-object p10, p0, LY7/d;->j:Lkotlin/jvm/functions/Function1;

    .line 73
    .line 74
    const-string p1, "timer-fetch-update"

    .line 75
    .line 76
    iput-object p1, p0, LY7/d;->k:Ljava/lang/String;

    .line 77
    .line 78
    return-void
.end method

.method public static synthetic c(LY7/d;LQ7/d;LV7/x;)LV7/j$e;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LY7/d;->j(LY7/d;LQ7/d;LV7/x;)LV7/j$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(LY7/j$a;D)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LY7/d;->i(LY7/j$a;D)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(LY7/d;LV7/j$d;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LY7/d;->g(LV7/j$d;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(LY7/d;Lexpo/modules/updates/db/UpdatesDatabase;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LY7/d;->h(Lexpo/modules/updates/db/UpdatesDatabase;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final g(LV7/j$d;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p4, LY7/d$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LY7/d$a;

    .line 7
    .line 8
    iget v1, v0, LY7/d$a;->d:I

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
    iput v1, v0, LY7/d$a;->d:I

    .line 18
    .line 19
    :goto_0
    move-object v10, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LY7/d$a;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4}, LY7/d$a;-><init>(LY7/d;Lo8/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v10, LY7/d$a;->b:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, v10, LY7/d$a;->d:I

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    iget-object p1, v10, LY7/d$a;->a:Ljava/lang/Object;

    .line 41
    .line 42
    move-object p2, p1

    .line 43
    check-cast p2, LY7/j$a;

    .line 44
    .line 45
    invoke-static {p4}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p4}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object v1, LV7/u;->w:LV7/u$a;

    .line 61
    .line 62
    move p4, v2

    .line 63
    iget-object v2, p0, LY7/d;->a:Landroid/content/Context;

    .line 64
    .line 65
    iget-object v3, p0, LY7/d;->b:Lexpo/modules/updates/d;

    .line 66
    .line 67
    iget-object v4, p0, LY7/d;->c:LW7/g;

    .line 68
    .line 69
    iget-object v5, p0, LY7/d;->d:LO7/c;

    .line 70
    .line 71
    invoke-virtual {v5}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    iget-object v6, p0, LY7/d;->g:La8/h;

    .line 76
    .line 77
    iget-object v7, p0, LY7/d;->e:Ljava/io/File;

    .line 78
    .line 79
    iput-object p2, v10, LY7/d$a;->a:Ljava/lang/Object;

    .line 80
    .line 81
    iput p4, v10, LY7/d$a;->d:I

    .line 82
    .line 83
    move-object v9, p1

    .line 84
    move-object v8, p3

    .line 85
    invoke-virtual/range {v1 .. v10}, LV7/u$a;->e(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/j$d;Lo8/c;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p4

    .line 89
    if-ne p4, v0, :cond_3

    .line 90
    .line 91
    return-object v0

    .line 92
    :cond_3
    :goto_2
    check-cast p4, LV7/q;

    .line 93
    .line 94
    invoke-virtual {p4}, LV7/q;->a()LQ7/d;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p4}, LV7/q;->b()Z

    .line 99
    .line 100
    .line 101
    move-result p3

    .line 102
    if-eqz p3, :cond_4

    .line 103
    .line 104
    new-instance p1, Lb8/e$h;

    .line 105
    .line 106
    invoke-direct {p1}, Lb8/e$h;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 110
    .line 111
    .line 112
    iget-object p0, p0, LY7/d;->j:Lkotlin/jvm/functions/Function1;

    .line 113
    .line 114
    new-instance p1, Lexpo/modules/updates/c$b$c;

    .line 115
    .line 116
    invoke-direct {p1}, Lexpo/modules/updates/c$b$c;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_4
    if-nez p1, :cond_5

    .line 124
    .line 125
    new-instance p1, Lb8/e$g;

    .line 126
    .line 127
    invoke-direct {p1}, Lb8/e$g;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 131
    .line 132
    .line 133
    iget-object p0, p0, LY7/d;->j:Lkotlin/jvm/functions/Function1;

    .line 134
    .line 135
    new-instance p1, Lexpo/modules/updates/c$b$b;

    .line 136
    .line 137
    invoke-direct {p1}, Lexpo/modules/updates/c$b$b;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    new-instance p3, Lb8/e$i;

    .line 145
    .line 146
    invoke-virtual {p1}, LQ7/d;->i()Lorg/json/JSONObject;

    .line 147
    .line 148
    .line 149
    move-result-object p4

    .line 150
    invoke-direct {p3, p4}, Lb8/e$i;-><init>(Lorg/json/JSONObject;)V

    .line 151
    .line 152
    .line 153
    invoke-interface {p2, p3}, LY7/j$b;->b(Lb8/e;)V

    .line 154
    .line 155
    .line 156
    iget-object p0, p0, LY7/d;->j:Lkotlin/jvm/functions/Function1;

    .line 157
    .line 158
    new-instance p2, Lexpo/modules/updates/c$b$e;

    .line 159
    .line 160
    invoke-direct {p2, p1}, Lexpo/modules/updates/c$b$e;-><init>(LQ7/d;)V

    .line 161
    .line 162
    .line 163
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0
.end method

.method private final h(Lexpo/modules/updates/db/UpdatesDatabase;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    instance-of v1, v0, LY7/d$c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LY7/d$c;

    .line 9
    .line 10
    iget v2, v1, LY7/d$c;->c:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, LY7/d$c;->c:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LY7/d$c;

    .line 23
    .line 24
    invoke-direct {v1, p0, v0}, LY7/d$c;-><init>(LY7/d;Lo8/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, LY7/d$c;->a:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget v3, v1, LY7/d$c;->c:I

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    if-ne v3, v4, :cond_1

    .line 39
    .line 40
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception v0

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance v5, LV7/u;

    .line 58
    .line 59
    iget-object v6, p0, LY7/d;->a:Landroid/content/Context;

    .line 60
    .line 61
    iget-object v7, p0, LY7/d;->b:Lexpo/modules/updates/d;

    .line 62
    .line 63
    iget-object v8, p0, LY7/d;->c:LW7/g;

    .line 64
    .line 65
    iget-object v10, p0, LY7/d;->f:LV7/h;

    .line 66
    .line 67
    iget-object v11, p0, LY7/d;->e:Ljava/io/File;

    .line 68
    .line 69
    iget-object v13, p0, LY7/d;->i:LP9/O;

    .line 70
    .line 71
    move-object v9, p1

    .line 72
    move-object/from16 v12, p3

    .line 73
    .line 74
    invoke-direct/range {v5 .. v13}, LV7/u;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;LV7/h;Ljava/io/File;LQ7/d;LP9/O;)V

    .line 75
    .line 76
    .line 77
    new-instance v0, LY7/b;

    .line 78
    .line 79
    move-object/from16 v3, p2

    .line 80
    .line 81
    invoke-direct {v0, v3}, LY7/b;-><init>(LY7/j$a;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5, v0}, LV7/j;->u(Lkotlin/jvm/functions/Function1;)V

    .line 85
    .line 86
    .line 87
    :try_start_1
    new-instance v0, LY7/c;

    .line 88
    .line 89
    move-object/from16 v12, p3

    .line 90
    .line 91
    invoke-direct {v0, p0, v12}, LY7/c;-><init>(LY7/d;LQ7/d;)V

    .line 92
    .line 93
    .line 94
    iput v4, v1, LY7/d$c;->c:I

    .line 95
    .line 96
    invoke-virtual {v5, v0, v1}, LV7/j;->o(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-ne v0, v2, :cond_3

    .line 101
    .line 102
    return-object v2

    .line 103
    :cond_3
    :goto_1
    check-cast v0, LV7/j$d;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 104
    .line 105
    return-object v0

    .line 106
    :goto_2
    iget-object p0, p0, LY7/d;->c:LW7/g;

    .line 107
    .line 108
    const-string v1, "Remote loader cancelled during fetch update procedure"

    .line 109
    .line 110
    const/4 v2, 0x2

    .line 111
    const/4 v3, 0x0

    .line 112
    invoke-static {p0, v1, v3, v2, v3}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    throw v0
.end method

.method private static final i(LY7/j$a;D)Lkotlin/Unit;
    .locals 1

    .line 1
    new-instance v0, Lb8/e$k;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lb8/e$k;-><init>(D)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LY7/j$b;->b(Lb8/e;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final j(LY7/d;LQ7/d;LV7/x;)LV7/j$e;
    .locals 3

    .line 1
    const-string v0, "updateResponse"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, LV7/x;->a()LV7/y$a;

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
    if-eqz v0, :cond_3

    .line 21
    .line 22
    new-instance p0, LV7/j$e;

    .line 23
    .line 24
    instance-of p1, v0, LV7/w$c;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    instance-of p1, v0, LV7/w$b;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    :goto_1
    invoke-direct {p0, v2}, LV7/j$e;-><init>(Z)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_2
    new-instance p0, Ll8/k;

    .line 38
    .line 39
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_3
    invoke-virtual {p2}, LV7/x;->b()LV7/y$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_6

    .line 48
    .line 49
    invoke-virtual {v0}, LV7/y$b;->a()LX7/q;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-nez v0, :cond_4

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    new-instance v2, LV7/j$e;

    .line 57
    .line 58
    iget-object p0, p0, LY7/d;->g:La8/h;

    .line 59
    .line 60
    invoke-interface {v0}, LX7/q;->d()LQ7/d;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p2}, LV7/x;->c()LX7/n;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    if-eqz p2, :cond_5

    .line 69
    .line 70
    invoke-virtual {p2}, LX7/n;->d()Lorg/json/JSONObject;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    :cond_5
    invoke-virtual {p0, v0, p1, v1}, La8/h;->c(LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    invoke-direct {v2, p0}, LV7/j$e;-><init>(Z)V

    .line 79
    .line 80
    .line 81
    return-object v2

    .line 82
    :cond_6
    :goto_2
    new-instance p0, LV7/j$e;

    .line 83
    .line 84
    invoke-direct {p0, v2}, LV7/j$e;-><init>(Z)V

    .line 85
    .line 86
    .line 87
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/d;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(LY7/j$a;Lo8/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, LY7/d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LY7/d$b;

    .line 7
    .line 8
    iget v1, v0, LY7/d$b;->e:I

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
    iput v1, v0, LY7/d$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LY7/d$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LY7/d$b;-><init>(LY7/d;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LY7/d$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LY7/d$b;->e:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, LY7/d$b;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, LY7/j$a;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :catchall_0
    move-exception v0

    .line 51
    move-object p0, v0

    .line 52
    goto/16 :goto_8

    .line 53
    .line 54
    :catch_0
    move-exception v0

    .line 55
    move-object p2, v0

    .line 56
    :goto_1
    move-object v2, p2

    .line 57
    goto/16 :goto_5

    .line 58
    .line 59
    :catch_1
    move-exception v0

    .line 60
    move-object p0, v0

    .line 61
    goto/16 :goto_7

    .line 62
    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    iget-object p1, v0, LY7/d$b;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p1, LQ7/d;

    .line 74
    .line 75
    iget-object v2, v0, LY7/d$b;->a:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, LY7/j$a;

    .line 78
    .line 79
    :try_start_1
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 80
    .line 81
    .line 82
    move-object v6, p2

    .line 83
    move-object p2, p1

    .line 84
    move-object p1, v2

    .line 85
    move-object v2, v6

    .line 86
    goto :goto_2

    .line 87
    :catchall_1
    move-exception v0

    .line 88
    move-object p0, v0

    .line 89
    move-object p1, v2

    .line 90
    goto/16 :goto_8

    .line 91
    .line 92
    :catch_2
    move-exception v0

    .line 93
    move-object p2, v0

    .line 94
    move-object p1, v2

    .line 95
    goto :goto_1

    .line 96
    :catch_3
    move-exception v0

    .line 97
    move-object p0, v0

    .line 98
    move-object p1, v2

    .line 99
    goto :goto_7

    .line 100
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    new-instance p2, Lb8/e$f;

    .line 104
    .line 105
    invoke-direct {p2}, Lb8/e$f;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-interface {p1, p2}, LY7/j$b;->b(Lb8/e;)V

    .line 109
    .line 110
    .line 111
    iget-object p2, p0, LY7/d;->h:Lkotlin/jvm/functions/Function0;

    .line 112
    .line 113
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    check-cast p2, LQ7/d;

    .line 118
    .line 119
    iget-object v2, p0, LY7/d;->d:LO7/c;

    .line 120
    .line 121
    invoke-virtual {v2}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    :try_start_2
    iput-object p1, v0, LY7/d$b;->a:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object p2, v0, LY7/d$b;->b:Ljava/lang/Object;

    .line 128
    .line 129
    iput v4, v0, LY7/d$b;->e:I

    .line 130
    .line 131
    invoke-direct {p0, v2, p1, p2, v0}, LY7/d;->h(Lexpo/modules/updates/db/UpdatesDatabase;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    if-ne v2, v1, :cond_4

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_4
    :goto_2
    check-cast v2, LV7/j$d;

    .line 139
    .line 140
    iput-object p1, v0, LY7/d$b;->a:Ljava/lang/Object;

    .line 141
    .line 142
    const/4 v4, 0x0

    .line 143
    iput-object v4, v0, LY7/d$b;->b:Ljava/lang/Object;

    .line 144
    .line 145
    iput v3, v0, LY7/d$b;->e:I

    .line 146
    .line 147
    invoke-direct {p0, v2, p1, p2, v0}, LY7/d;->g(LV7/j$d;LY7/j$a;LQ7/d;Lo8/c;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 151
    if-ne p0, v1, :cond_5

    .line 152
    .line 153
    :goto_3
    return-object v1

    .line 154
    :cond_5
    :goto_4
    invoke-interface {p1}, LY7/j$a;->onComplete()V

    .line 155
    .line 156
    .line 157
    goto :goto_6

    .line 158
    :goto_5
    :try_start_3
    iget-object v0, p0, LY7/d;->c:LW7/g;

    .line 159
    .line 160
    const-string v1, "Failed to download new update"

    .line 161
    .line 162
    const/4 v4, 0x4

    .line 163
    const/4 v5, 0x0

    .line 164
    const/4 v3, 0x0

    .line 165
    invoke-static/range {v0 .. v5}, LW7/g;->h(LW7/g;Ljava/lang/String;Ljava/lang/Exception;LW7/b;ILjava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    new-instance p2, Lb8/e$j;

    .line 169
    .line 170
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    new-instance v1, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v3, "Failed to download new update: "

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-direct {p2, v0}, Lb8/e$j;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-interface {p1, p2}, LY7/j$b;->b(Lb8/e;)V

    .line 195
    .line 196
    .line 197
    iget-object p0, p0, LY7/d;->j:Lkotlin/jvm/functions/Function1;

    .line 198
    .line 199
    new-instance p2, Lexpo/modules/updates/c$b$a;

    .line 200
    .line 201
    invoke-direct {p2, v2}, Lexpo/modules/updates/c$b$a;-><init>(Ljava/lang/Exception;)V

    .line 202
    .line 203
    .line 204
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 205
    .line 206
    .line 207
    goto :goto_4

    .line 208
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0

    .line 211
    :goto_7
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 212
    :goto_8
    invoke-interface {p1}, LY7/j$a;->onComplete()V

    .line 213
    .line 214
    .line 215
    throw p0
.end method
