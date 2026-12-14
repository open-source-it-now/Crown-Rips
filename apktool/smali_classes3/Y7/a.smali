.class public final LY7/a;
.super LY7/j;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lexpo/modules/updates/d;

.field private final c:LO7/c;

.field private final d:LW7/g;

.field private final e:LV7/h;

.field private final f:La8/h;

.field private final g:Lkotlin/jvm/functions/Function0;

.field private final h:Lkotlin/jvm/functions/Function1;

.field private final i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lexpo/modules/updates/d;LO7/c;LW7/g;LV7/h;La8/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V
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
    const-string v0, "databaseHolder"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "updatesLogger"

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
    const-string v0, "getLaunchedUpdate"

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
    invoke-direct {p0}, LY7/j;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LY7/a;->a:Landroid/content/Context;

    .line 45
    .line 46
    iput-object p2, p0, LY7/a;->b:Lexpo/modules/updates/d;

    .line 47
    .line 48
    iput-object p3, p0, LY7/a;->c:LO7/c;

    .line 49
    .line 50
    iput-object p4, p0, LY7/a;->d:LW7/g;

    .line 51
    .line 52
    iput-object p5, p0, LY7/a;->e:LV7/h;

    .line 53
    .line 54
    iput-object p6, p0, LY7/a;->f:La8/h;

    .line 55
    .line 56
    iput-object p7, p0, LY7/a;->g:Lkotlin/jvm/functions/Function0;

    .line 57
    .line 58
    iput-object p8, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 59
    .line 60
    const-string p1, "timer-check-for-update"

    .line 61
    .line 62
    iput-object p1, p0, LY7/a;->i:Ljava/lang/String;

    .line 63
    .line 64
    return-void
.end method

.method public static final synthetic c(LY7/a;Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LY7/a;->d(Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d(Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, LY7/a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LY7/a$a;

    .line 7
    .line 8
    iget v1, v0, LY7/a$a;->c:I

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
    iput v1, v0, LY7/a$a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LY7/a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LY7/a$a;-><init>(LY7/a;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LY7/a$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LY7/a$a;->c:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    return-object p2

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_1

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
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_1
    iget-object p2, p0, LY7/a;->e:LV7/h;

    .line 56
    .line 57
    iput v3, v0, LY7/a$a;->c:I

    .line 58
    .line 59
    invoke-virtual {p2, p1, v0}, LV7/h;->r(Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    if-ne p0, v1, :cond_3

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_3
    return-object p0

    .line 67
    :goto_1
    iget-object p0, p0, LY7/a;->d:LW7/g;

    .line 68
    .line 69
    const-string p2, "Download cancelled for remote update check"

    .line 70
    .line 71
    const/4 v0, 0x2

    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-static {p0, p2, v1, v0, v1}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    throw p1
.end method

.method private final e(LV7/x;LY7/j$a;LQ7/d;LQ7/d;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, LV7/x;->a()LV7/y$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LV7/y$a;->a()LV7/w;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    invoke-virtual {p1}, LV7/x;->b()LV7/y$b;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2}, LV7/y$b;->a()LX7/q;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object v2, v1

    .line 26
    :goto_1
    if-eqz v0, :cond_8

    .line 27
    .line 28
    instance-of v2, v0, LV7/w$b;

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    new-instance p1, Lb8/e$b;

    .line 33
    .line 34
    invoke-direct {p1}, Lb8/e$b;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 41
    .line 42
    new-instance p1, Lexpo/modules/updates/c$a$b;

    .line 43
    .line 44
    sget-object p3, LV7/p$d;->b:LV7/p$d;

    .line 45
    .line 46
    invoke-direct {p1, p3}, Lexpo/modules/updates/c$a$b;-><init>(LV7/p$d;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    instance-of v2, v0, LV7/w$c;

    .line 57
    .line 58
    if-eqz v2, :cond_7

    .line 59
    .line 60
    iget-object v2, p0, LY7/a;->b:Lexpo/modules/updates/d;

    .line 61
    .line 62
    invoke-virtual {v2}, Lexpo/modules/updates/d;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_3

    .line 67
    .line 68
    new-instance p1, Lb8/e$b;

    .line 69
    .line 70
    invoke-direct {p1}, Lb8/e$b;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 74
    .line 75
    .line 76
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 77
    .line 78
    new-instance p1, Lexpo/modules/updates/c$a$b;

    .line 79
    .line 80
    sget-object p3, LV7/p$d;->f:LV7/p$d;

    .line 81
    .line 82
    invoke-direct {p1, p3}, Lexpo/modules/updates/c$a$b;-><init>(LV7/p$d;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    if-nez p3, :cond_4

    .line 93
    .line 94
    new-instance p1, Lb8/e$b;

    .line 95
    .line 96
    invoke-direct {p1}, Lb8/e$b;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 100
    .line 101
    .line 102
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 103
    .line 104
    new-instance p1, Lexpo/modules/updates/c$a$b;

    .line 105
    .line 106
    sget-object p3, LV7/p$d;->f:LV7/p$d;

    .line 107
    .line 108
    invoke-direct {p1, p3}, Lexpo/modules/updates/c$a$b;-><init>(LV7/p$d;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_4
    iget-object v2, p0, LY7/a;->f:La8/h;

    .line 119
    .line 120
    check-cast v0, LV7/w$c;

    .line 121
    .line 122
    invoke-virtual {p1}, LV7/x;->c()LX7/n;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-eqz p1, :cond_5

    .line 127
    .line 128
    invoke-virtual {p1}, LX7/n;->d()Lorg/json/JSONObject;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    :cond_5
    invoke-virtual {v2, v0, p3, p4, v1}, La8/h;->d(LV7/w$c;LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-nez p1, :cond_6

    .line 137
    .line 138
    new-instance p1, Lb8/e$b;

    .line 139
    .line 140
    invoke-direct {p1}, Lb8/e$b;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 144
    .line 145
    .line 146
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 147
    .line 148
    new-instance p1, Lexpo/modules/updates/c$a$b;

    .line 149
    .line 150
    sget-object p3, LV7/p$d;->e:LV7/p$d;

    .line 151
    .line 152
    invoke-direct {p1, p3}, Lexpo/modules/updates/c$a$b;-><init>(LV7/p$d;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_6
    new-instance p1, Lb8/e$c;

    .line 163
    .line 164
    invoke-virtual {v0}, LV7/w$c;->b()Ljava/util/Date;

    .line 165
    .line 166
    .line 167
    move-result-object p3

    .line 168
    invoke-direct {p1, p3}, Lb8/e$c;-><init>(Ljava/util/Date;)V

    .line 169
    .line 170
    .line 171
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 172
    .line 173
    .line 174
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 175
    .line 176
    new-instance p1, Lexpo/modules/updates/c$a$c;

    .line 177
    .line 178
    invoke-virtual {v0}, LV7/w$c;->b()Ljava/util/Date;

    .line 179
    .line 180
    .line 181
    move-result-object p3

    .line 182
    invoke-direct {p1, p3}, Lexpo/modules/updates/c$a$c;-><init>(Ljava/util/Date;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :cond_7
    new-instance p0, Ll8/k;

    .line 193
    .line 194
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 195
    .line 196
    .line 197
    throw p0

    .line 198
    :cond_8
    if-nez v2, :cond_9

    .line 199
    .line 200
    new-instance p1, Lb8/e$b;

    .line 201
    .line 202
    invoke-direct {p1}, Lb8/e$b;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 206
    .line 207
    .line 208
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 209
    .line 210
    new-instance p1, Lexpo/modules/updates/c$a$b;

    .line 211
    .line 212
    sget-object p3, LV7/p$d;->b:LV7/p$d;

    .line 213
    .line 214
    invoke-direct {p1, p3}, Lexpo/modules/updates/c$a$b;-><init>(LV7/p$d;)V

    .line 215
    .line 216
    .line 217
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :cond_9
    if-nez p4, :cond_a

    .line 225
    .line 226
    new-instance p1, Lb8/e$d;

    .line 227
    .line 228
    invoke-interface {v2}, LX7/q;->a()Lz7/d;

    .line 229
    .line 230
    .line 231
    move-result-object p3

    .line 232
    invoke-virtual {p3}, Lz7/d;->f()Lorg/json/JSONObject;

    .line 233
    .line 234
    .line 235
    move-result-object p3

    .line 236
    invoke-direct {p1, p3}, Lb8/e$d;-><init>(Lorg/json/JSONObject;)V

    .line 237
    .line 238
    .line 239
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 240
    .line 241
    .line 242
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 243
    .line 244
    new-instance p1, Lexpo/modules/updates/c$a$e;

    .line 245
    .line 246
    invoke-direct {p1, v2}, Lexpo/modules/updates/c$a$e;-><init>(LX7/q;)V

    .line 247
    .line 248
    .line 249
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_a
    iget-object p3, p0, LY7/a;->f:La8/h;

    .line 257
    .line 258
    invoke-interface {v2}, LX7/q;->d()LQ7/d;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-virtual {p1}, LV7/x;->c()LX7/n;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    if-eqz p1, :cond_b

    .line 267
    .line 268
    invoke-virtual {p1}, LX7/n;->d()Lorg/json/JSONObject;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    goto :goto_2

    .line 273
    :cond_b
    move-object p1, v1

    .line 274
    :goto_2
    invoke-virtual {p3, v0, p4, p1}, La8/h;->c(LQ7/d;LQ7/d;Lorg/json/JSONObject;)Z

    .line 275
    .line 276
    .line 277
    move-result p1

    .line 278
    const/4 p3, 0x0

    .line 279
    const/4 p4, 0x1

    .line 280
    if-eqz p1, :cond_e

    .line 281
    .line 282
    invoke-interface {v2}, LX7/q;->d()LQ7/d;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    if-eqz p1, :cond_d

    .line 287
    .line 288
    iget-object v0, p0, LY7/a;->c:LO7/c;

    .line 289
    .line 290
    invoke-virtual {v0}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {v0}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-virtual {v0, v3}, LP7/e;->o(Ljava/util/UUID;)LQ7/d;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    if-eqz v0, :cond_d

    .line 307
    .line 308
    invoke-virtual {v0}, LQ7/d;->c()I

    .line 309
    .line 310
    .line 311
    move-result v3

    .line 312
    if-nez v3, :cond_c

    .line 313
    .line 314
    move p3, p4

    .line 315
    :cond_c
    iget-object v3, p0, LY7/a;->d:LW7/g;

    .line 316
    .line 317
    invoke-virtual {p1}, LQ7/d;->d()Ljava/util/UUID;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    invoke-virtual {v0}, LQ7/d;->c()I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    new-instance v4, Ljava/lang/StringBuilder;

    .line 326
    .line 327
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 328
    .line 329
    .line 330
    const-string v5, "Stored update found: ID = "

    .line 331
    .line 332
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    const-string p1, ", failureCount = "

    .line 339
    .line 340
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    const/4 v0, 0x2

    .line 351
    invoke-static {v3, p1, v1, v0, v1}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    xor-int/lit8 p1, p3, 0x1

    .line 355
    .line 356
    goto :goto_3

    .line 357
    :cond_d
    move p1, p3

    .line 358
    move p3, p4

    .line 359
    goto :goto_3

    .line 360
    :cond_e
    move p1, p3

    .line 361
    :goto_3
    if-eqz p3, :cond_f

    .line 362
    .line 363
    new-instance p1, Lb8/e$d;

    .line 364
    .line 365
    invoke-interface {v2}, LX7/q;->a()Lz7/d;

    .line 366
    .line 367
    .line 368
    move-result-object p3

    .line 369
    invoke-virtual {p3}, Lz7/d;->f()Lorg/json/JSONObject;

    .line 370
    .line 371
    .line 372
    move-result-object p3

    .line 373
    invoke-direct {p1, p3}, Lb8/e$d;-><init>(Lorg/json/JSONObject;)V

    .line 374
    .line 375
    .line 376
    invoke-interface {p2, p1}, LY7/j$b;->b(Lb8/e;)V

    .line 377
    .line 378
    .line 379
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 380
    .line 381
    new-instance p1, Lexpo/modules/updates/c$a$e;

    .line 382
    .line 383
    invoke-direct {p1, v2}, Lexpo/modules/updates/c$a$e;-><init>(LX7/q;)V

    .line 384
    .line 385
    .line 386
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 390
    .line 391
    .line 392
    return-void

    .line 393
    :cond_f
    if-ne p1, p4, :cond_10

    .line 394
    .line 395
    sget-object p1, LV7/p$d;->d:LV7/p$d;

    .line 396
    .line 397
    goto :goto_4

    .line 398
    :cond_10
    sget-object p1, LV7/p$d;->c:LV7/p$d;

    .line 399
    .line 400
    :goto_4
    new-instance p3, Lb8/e$b;

    .line 401
    .line 402
    invoke-direct {p3}, Lb8/e$b;-><init>()V

    .line 403
    .line 404
    .line 405
    invoke-interface {p2, p3}, LY7/j$b;->b(Lb8/e;)V

    .line 406
    .line 407
    .line 408
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 409
    .line 410
    new-instance p3, Lexpo/modules/updates/c$a$b;

    .line 411
    .line 412
    invoke-direct {p3, p1}, Lexpo/modules/updates/c$a$b;-><init>(LV7/p$d;)V

    .line 413
    .line 414
    .line 415
    invoke-interface {p0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    invoke-interface {p2}, LY7/j$a;->onComplete()V

    .line 419
    .line 420
    .line 421
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/a;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(LY7/j$a;Lo8/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, LY7/a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LY7/a$b;

    .line 7
    .line 8
    iget v1, v0, LY7/a$b;->f:I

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
    iput v1, v0, LY7/a$b;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LY7/a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LY7/a$b;-><init>(LY7/a;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LY7/a$b;->d:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LY7/a$b;->f:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, LY7/a$b;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LQ7/d;

    .line 41
    .line 42
    iget-object v1, v0, LY7/a$b;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, LQ7/d;

    .line 45
    .line 46
    iget-object v0, v0, LY7/a$b;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, LY7/j$a;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    move-object v2, p1

    .line 54
    move-object p1, v0

    .line 55
    goto :goto_2

    .line 56
    :catch_0
    move-exception p1

    .line 57
    goto :goto_3

    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance p2, Lb8/e$a;

    .line 70
    .line 71
    invoke-direct {p2}, Lb8/e$a;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, p2}, LY7/j$b;->b(Lb8/e;)V

    .line 75
    .line 76
    .line 77
    iget-object p2, p0, LY7/a;->g:Lkotlin/jvm/functions/Function0;

    .line 78
    .line 79
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, LQ7/d;

    .line 84
    .line 85
    sget-object v2, LX7/a;->a:LX7/a;

    .line 86
    .line 87
    iget-object v4, p0, LY7/a;->a:Landroid/content/Context;

    .line 88
    .line 89
    iget-object v5, p0, LY7/a;->b:Lexpo/modules/updates/d;

    .line 90
    .line 91
    invoke-virtual {v2, v4, v5}, LX7/a;->b(Landroid/content/Context;Lexpo/modules/updates/d;)LX7/d;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {v2}, LX7/d;->d()LQ7/d;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    const/4 v2, 0x0

    .line 103
    :goto_1
    sget-object v4, LV7/h;->h:LV7/h$b;

    .line 104
    .line 105
    iget-object v5, p0, LY7/a;->c:LO7/c;

    .line 106
    .line 107
    invoke-virtual {v5}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    iget-object v6, p0, LY7/a;->b:Lexpo/modules/updates/d;

    .line 112
    .line 113
    invoke-virtual {v4, v5, v6, p2, v2}, LV7/h$b;->b(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;LQ7/d;LQ7/d;)Lorg/json/JSONObject;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    :try_start_1
    iput-object p1, v0, LY7/a$b;->a:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p2, v0, LY7/a$b;->b:Ljava/lang/Object;

    .line 120
    .line 121
    iput-object v2, v0, LY7/a$b;->c:Ljava/lang/Object;

    .line 122
    .line 123
    iput v3, v0, LY7/a$b;->f:I

    .line 124
    .line 125
    invoke-direct {p0, v4, v0}, LY7/a;->d(Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-ne v0, v1, :cond_4

    .line 130
    .line 131
    return-object v1

    .line 132
    :cond_4
    move-object v1, p2

    .line 133
    move-object p2, v0

    .line 134
    :goto_2
    check-cast p2, LV7/x;

    .line 135
    .line 136
    invoke-direct {p0, p2, p1, v2, v1}, LY7/a;->e(LV7/x;LY7/j$a;LQ7/d;LQ7/d;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 137
    .line 138
    .line 139
    goto :goto_4

    .line 140
    :catch_1
    move-exception p2

    .line 141
    move-object v0, p1

    .line 142
    move-object p1, p2

    .line 143
    :goto_3
    new-instance p2, Lb8/e$e;

    .line 144
    .line 145
    invoke-static {p1}, LF6/f;->a(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-direct {p2, v1}, Lb8/e$e;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v0, p2}, LY7/j$b;->b(Lb8/e;)V

    .line 153
    .line 154
    .line 155
    iget-object p0, p0, LY7/a;->h:Lkotlin/jvm/functions/Function1;

    .line 156
    .line 157
    new-instance p2, Lexpo/modules/updates/c$a$a;

    .line 158
    .line 159
    invoke-direct {p2, p1}, Lexpo/modules/updates/c$a$a;-><init>(Ljava/lang/Exception;)V

    .line 160
    .line 161
    .line 162
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    invoke-interface {v0}, LY7/j$a;->onComplete()V

    .line 166
    .line 167
    .line 168
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 169
    .line 170
    return-object p0

    .line 171
    :catch_2
    move-exception p0

    .line 172
    throw p0
.end method
