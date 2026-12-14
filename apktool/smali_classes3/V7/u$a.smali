.class public final LV7/u$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV7/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV7/u$a;-><init>()V

    return-void
.end method

.method public static synthetic a(LV7/x;)LV7/j$e;
    .locals 0

    .line 1
    invoke-static {p0}, LV7/u$a;->d(LV7/x;)LV7/j$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LV7/u$a;Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/w$c;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, LV7/u$a;->c(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/w$c;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final c(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/w$c;Lo8/c;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object/from16 v4, p4

    .line 2
    .line 3
    move-object/from16 v9, p8

    .line 4
    .line 5
    move-object/from16 v0, p9

    .line 6
    .line 7
    instance-of v1, v0, LV7/u$a$a;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    move-object v1, v0

    .line 12
    check-cast v1, LV7/u$a$a;

    .line 13
    .line 14
    iget v3, v1, LV7/u$a$a;->f:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v3, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v3, v5

    .line 23
    iput v3, v1, LV7/u$a$a;->f:I

    .line 24
    .line 25
    :goto_0
    move-object p0, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance v1, LV7/u$a$a;

    .line 28
    .line 29
    invoke-direct {v1, p0, v0}, LV7/u$a$a;-><init>(LV7/u$a;Lo8/c;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v0, p0, LV7/u$a$a;->d:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    iget v1, p0, LV7/u$a$a;->f:I

    .line 40
    .line 41
    const/4 v11, 0x0

    .line 42
    const/4 v12, 0x1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    if-ne v1, v12, :cond_1

    .line 46
    .line 47
    iget-object p1, p0, LV7/u$a$a;->c:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, LV7/w$c;

    .line 50
    .line 51
    iget-object v1, p0, LV7/u$a$a;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v1, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 54
    .line 55
    iget-object p0, p0, LV7/u$a$a;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, LW7/g;

    .line 58
    .line 59
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    goto/16 :goto_2

    .line 63
    .line 64
    :catch_0
    move-exception v0

    .line 65
    move-object p1, v0

    .line 66
    move-object v3, p0

    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_2
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2}, Lexpo/modules/updates/d;->j()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_3

    .line 85
    .line 86
    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_3
    sget-object v0, LX7/a;->a:LX7/a;

    .line 92
    .line 93
    invoke-virtual {v0, p1, p2}, LX7/a;->b(Landroid/content/Context;Lexpo/modules/updates/d;)LX7/d;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, LX7/d;->d()LQ7/d;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    sget-object v1, LX7/k;->a:LX7/k;

    .line 105
    .line 106
    invoke-virtual {v1, v4, p2}, LX7/k;->f(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;)Lorg/json/JSONObject;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    move-object/from16 v3, p5

    .line 111
    .line 112
    move-object/from16 v5, p7

    .line 113
    .line 114
    invoke-virtual {v3, v9, v0, v5, v1}, La8/h;->d(LV7/w$c;LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-nez v1, :cond_4

    .line 119
    .line 120
    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0

    .line 125
    :cond_4
    invoke-virtual {v9}, LV7/w$c;->b()Ljava/util/Date;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, LQ7/d;->p(Ljava/util/Date;)V

    .line 130
    .line 131
    .line 132
    :try_start_1
    new-instance v0, LV7/b;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 133
    .line 134
    const/16 v7, 0x20

    .line 135
    .line 136
    const/4 v8, 0x0

    .line 137
    const/4 v6, 0x0

    .line 138
    move-object v1, p1

    .line 139
    move-object v2, p2

    .line 140
    move-object/from16 v3, p3

    .line 141
    .line 142
    move-object/from16 v5, p6

    .line 143
    .line 144
    :try_start_2
    invoke-direct/range {v0 .. v8}, LV7/b;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;Ljava/io/File;LP9/O;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 145
    .line 146
    .line 147
    :try_start_3
    new-instance p1, LV7/t;

    .line 148
    .line 149
    invoke-direct {p1}, LV7/t;-><init>()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 150
    .line 151
    .line 152
    move-object/from16 v3, p3

    .line 153
    .line 154
    :try_start_4
    iput-object v3, p0, LV7/u$a$a;->a:Ljava/lang/Object;

    .line 155
    .line 156
    iput-object v4, p0, LV7/u$a$a;->b:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object v9, p0, LV7/u$a$a;->c:Ljava/lang/Object;

    .line 159
    .line 160
    iput v12, p0, LV7/u$a$a;->f:I

    .line 161
    .line 162
    invoke-virtual {v0, p1, p0}, LV7/j;->o(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 166
    if-ne v0, v10, :cond_5

    .line 167
    .line 168
    return-object v10

    .line 169
    :cond_5
    move-object p0, v3

    .line 170
    move-object v1, v4

    .line 171
    move-object p1, v9

    .line 172
    :goto_2
    :try_start_5
    check-cast v0, LV7/j$d;

    .line 173
    .line 174
    invoke-virtual {v0}, LV7/j$d;->b()LQ7/d;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v1}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, LV7/w$c;->b()Ljava/util/Date;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {v1, v0, p1}, LP7/e;->v(LQ7/d;Ljava/util/Date;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 190
    .line 191
    .line 192
    move v11, v12

    .line 193
    goto :goto_5

    .line 194
    :catch_1
    move-exception v0

    .line 195
    :goto_3
    move-object p1, v0

    .line 196
    goto :goto_4

    .line 197
    :catch_2
    move-exception v0

    .line 198
    move-object/from16 v3, p3

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :goto_4
    const-string p0, "Embedded update erroneously null when applying roll back to embedded directive"

    .line 202
    .line 203
    sget-object v0, LW7/b;->n:LW7/b;

    .line 204
    .line 205
    invoke-virtual {v3, p0, p1, v0}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 206
    .line 207
    .line 208
    :goto_5
    invoke-static {v11}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    return-object p0
.end method

.method private static final d(LV7/x;)LV7/j$e;
    .locals 1

    .line 1
    const-string v0, "it"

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


# virtual methods
.method public final e(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/j$d;Lo8/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p9, LV7/u$a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p9

    .line 6
    check-cast v0, LV7/u$a$b;

    .line 7
    .line 8
    iget v1, v0, LV7/u$a$b;->c:I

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
    iput v1, v0, LV7/u$a$b;->c:I

    .line 18
    .line 19
    :goto_0
    move-object p9, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LV7/u$a$b;

    .line 22
    .line 23
    invoke-direct {v0, p0, p9}, LV7/u$a$b;-><init>(LV7/u$a;Lo8/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v0, p9, LV7/u$a$b;->a:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget v2, p9, LV7/u$a$b;->c:I

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p8}, LV7/j$d;->b()LQ7/d;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p8}, LV7/j$d;->a()LV7/w;

    .line 60
    .line 61
    .line 62
    move-result-object p8

    .line 63
    if-eqz p8, :cond_4

    .line 64
    .line 65
    instance-of v2, p8, LV7/w$c;

    .line 66
    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    check-cast p8, LV7/w$c;

    .line 70
    .line 71
    iput v3, p9, LV7/u$a$b;->c:I

    .line 72
    .line 73
    invoke-direct/range {p0 .. p9}, LV7/u$a;->c(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/w$c;Lo8/c;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-ne v0, v1, :cond_3

    .line 78
    .line 79
    return-object v1

    .line 80
    :cond_3
    :goto_2
    check-cast v0, Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    new-instance p1, LV7/q;

    .line 87
    .line 88
    const/4 p2, 0x0

    .line 89
    invoke-direct {p1, p2, p0}, LV7/q;-><init>(LQ7/d;Z)V

    .line 90
    .line 91
    .line 92
    return-object p1

    .line 93
    :cond_4
    new-instance p0, LV7/q;

    .line 94
    .line 95
    const/4 p1, 0x0

    .line 96
    invoke-direct {p0, v0, p1}, LV7/q;-><init>(LQ7/d;Z)V

    .line 97
    .line 98
    .line 99
    return-object p0
.end method
