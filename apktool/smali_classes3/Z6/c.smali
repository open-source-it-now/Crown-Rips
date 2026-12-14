.class public final LZ6/c;
.super Li7/f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final k:LV6/d;

.field private final l:Ljava/lang/String;

.field private final m:Lkotlin/reflect/d;

.field private final n:Lq7/b;

.field private o:Le7/r;

.field private final p:Ljava/util/List;

.field private q:Ljava/util/Map;

.field private r:Ljava/util/Map;

.field private s:Ljava/util/Map;

.field private t:Ljava/util/Map;


# direct methods
.method public constructor <init>(LV6/d;Ljava/lang/String;Lkotlin/reflect/d;Lq7/b;Lq7/W;)V
    .locals 1

    .line 1
    const-string v0, "appContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "ownerClass"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "ownerType"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p5}, Li7/f;-><init>(Lq7/W;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LZ6/c;->k:LV6/d;

    .line 25
    .line 26
    iput-object p2, p0, LZ6/c;->l:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p3, p0, LZ6/c;->m:Lkotlin/reflect/d;

    .line 29
    .line 30
    iput-object p4, p0, LZ6/c;->n:Lq7/b;

    .line 31
    .line 32
    new-instance p1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LZ6/c;->p:Ljava/util/List;

    .line 38
    .line 39
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LZ6/c;->q:Ljava/util/Map;

    .line 45
    .line 46
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, LZ6/c;->r:Ljava/util/Map;

    .line 52
    .line 53
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, LZ6/c;->s:Ljava/util/Map;

    .line 59
    .line 60
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 61
    .line 62
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LZ6/c;->t:Ljava/util/Map;

    .line 66
    .line 67
    return-void
.end method

.method public static synthetic r([Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, LZ6/c;->v([Ljava/lang/Object;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic s(Lkotlin/reflect/g;[Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LZ6/c;->u(Lkotlin/reflect/g;[Ljava/lang/Object;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final u(Lkotlin/reflect/g;[Ljava/lang/Object;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object v0, p1, v0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    aget-object p1, p1, v1

    .line 11
    .line 12
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 13
    .line 14
    invoke-interface {p0, v0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final v([Ljava/lang/Object;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method


# virtual methods
.method public final t()LZ6/d;
    .locals 15

    .line 1
    iget-object v0, p0, LZ6/c;->m:Lkotlin/reflect/d;

    .line 2
    .line 3
    const-class v1, Lkotlin/Unit;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x1

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LZ6/c;->m:Lkotlin/reflect/d;

    .line 18
    .line 19
    invoke-static {v0}, Lo7/d;->a(Lkotlin/reflect/d;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    move v0, v4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v0, v3

    .line 28
    :goto_0
    if-nez v2, :cond_1

    .line 29
    .line 30
    iget-object v5, p0, LZ6/c;->m:Lkotlin/reflect/d;

    .line 31
    .line 32
    invoke-static {v5}, Lo7/g;->a(Lkotlin/reflect/d;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    move v12, v4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v12, v3

    .line 41
    :goto_1
    invoke-virtual {p0}, Li7/f;->n()Lc7/f;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    const/4 v6, 0x0

    .line 46
    if-eqz v5, :cond_7

    .line 47
    .line 48
    if-eqz v0, :cond_7

    .line 49
    .line 50
    const-string v0, "__expo_onStartListeningToEvent"

    .line 51
    .line 52
    sget-object v5, LZ6/c$a;->a:LZ6/c$a;

    .line 53
    .line 54
    invoke-static {v0, v5}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v5, "__expo_onStopListeningToEvent"

    .line 59
    .line 60
    sget-object v7, LZ6/c$b;->a:LZ6/c$b;

    .line 61
    .line 62
    invoke-static {v5, v7}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    filled-new-array {v0, v5}, [Lkotlin/Pair;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_7

    .line 83
    .line 84
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lkotlin/Pair;

    .line 89
    .line 90
    invoke-virtual {v0}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    check-cast v7, Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v0}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    move-object v8, v0

    .line 101
    check-cast v8, Lkotlin/reflect/g;

    .line 102
    .line 103
    iget-object v9, p0, LZ6/c;->n:Lq7/b;

    .line 104
    .line 105
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 106
    .line 107
    new-instance v10, Lkotlin/Pair;

    .line 108
    .line 109
    const-class v11, Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {v11}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 112
    .line 113
    .line 114
    move-result-object v13

    .line 115
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 116
    .line 117
    invoke-direct {v10, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Lq7/b;

    .line 129
    .line 130
    if-eqz v0, :cond_2

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_2
    :try_start_0
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 134
    .line 135
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 136
    .line 137
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    sget-object v10, LZ6/c$c;->a:LZ6/c$c;

    .line 142
    .line 143
    new-instance v13, Lr7/d;

    .line 144
    .line 145
    invoke-direct {v13, v0, v10}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 152
    goto :goto_3

    .line 153
    :catchall_0
    move-exception v0

    .line 154
    sget-object v10, Ll8/m;->b:Ll8/m$a;

    .line 155
    .line 156
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    :goto_3
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    if-eqz v10, :cond_3

    .line 169
    .line 170
    move-object v0, v6

    .line 171
    :cond_3
    check-cast v0, Lr7/d;

    .line 172
    .line 173
    if-eqz v0, :cond_4

    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_4
    invoke-static {v11}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    :goto_4
    new-instance v10, Lq7/b;

    .line 185
    .line 186
    invoke-direct {v10, v0, v6}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 187
    .line 188
    .line 189
    move-object v0, v10

    .line 190
    :goto_5
    filled-new-array {v9, v0}, [Lq7/b;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    sget-object v9, Lq7/U;->a:Lq7/U;

    .line 195
    .line 196
    invoke-virtual {v9}, Lq7/U;->a()Ljava/util/Map;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    invoke-interface {v10, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    check-cast v10, Lq7/S;

    .line 205
    .line 206
    if-eqz v10, :cond_5

    .line 207
    .line 208
    goto :goto_6

    .line 209
    :cond_5
    invoke-static {v1}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 210
    .line 211
    .line 212
    move-result-object v10

    .line 213
    if-nez v10, :cond_6

    .line 214
    .line 215
    invoke-static {v1, v6}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 216
    .line 217
    .line 218
    move-result-object v10

    .line 219
    :cond_6
    new-instance v11, Lq7/S;

    .line 220
    .line 221
    invoke-direct {v11, v10}, Lq7/S;-><init>(Lq7/G;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v9}, Lq7/U;->a()Ljava/util/Map;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    invoke-interface {v9, v1, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-object v10, v11

    .line 232
    :goto_6
    new-instance v9, LZ6/a;

    .line 233
    .line 234
    invoke-direct {v9, v8}, LZ6/a;-><init>(Lkotlin/reflect/g;)V

    .line 235
    .line 236
    .line 237
    new-instance v8, Le7/r;

    .line 238
    .line 239
    invoke-direct {v8, v7, v0, v10, v9}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v8, v3}, Le7/a;->d(Z)Le7/a;

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0}, Li7/f;->p()Ljava/util/Map;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-interface {v0, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    goto/16 :goto_2

    .line 253
    .line 254
    :cond_7
    invoke-virtual {p0}, Li7/f;->j()Li7/h;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    iget-object v5, p0, LZ6/c;->p:Ljava/util/List;

    .line 259
    .line 260
    new-instance v7, Ljava/util/ArrayList;

    .line 261
    .line 262
    const/16 v8, 0xa

    .line 263
    .line 264
    invoke-static {v5, v8}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 265
    .line 266
    .line 267
    move-result v8

    .line 268
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v8

    .line 279
    if-nez v8, :cond_12

    .line 280
    .line 281
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 286
    .line 287
    .line 288
    move-result v7

    .line 289
    if-nez v7, :cond_8

    .line 290
    .line 291
    move-object v7, v6

    .line 292
    goto :goto_8

    .line 293
    :cond_8
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 298
    .line 299
    .line 300
    move-result v8

    .line 301
    if-eqz v8, :cond_9

    .line 302
    .line 303
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    check-cast v8, Li7/h;

    .line 308
    .line 309
    check-cast v7, Li7/h;

    .line 310
    .line 311
    invoke-virtual {v7, v8}, Li7/h;->i(Li7/h;)Li7/h;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    goto :goto_7

    .line 316
    :cond_9
    :goto_8
    check-cast v7, Li7/h;

    .line 317
    .line 318
    invoke-virtual {v0, v7}, Li7/h;->i(Li7/h;)Li7/h;

    .line 319
    .line 320
    .line 321
    move-result-object v11

    .line 322
    invoke-virtual {v11}, Li7/h;->e()LV6/e;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    if-eqz v5, :cond_a

    .line 331
    .line 332
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    check-cast v5, Le7/a;

    .line 337
    .line 338
    iget-object v7, p0, LZ6/c;->n:Lq7/b;

    .line 339
    .line 340
    invoke-virtual {v7}, Lq7/b;->g()Lr7/d;

    .line 341
    .line 342
    .line 343
    move-result-object v7

    .line 344
    invoke-virtual {v5, v7}, Le7/a;->l(Lr7/d;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v5, v4}, Le7/a;->k(Z)V

    .line 348
    .line 349
    .line 350
    goto :goto_9

    .line 351
    :cond_a
    if-nez v2, :cond_c

    .line 352
    .line 353
    iget-object v0, p0, LZ6/c;->o:Le7/r;

    .line 354
    .line 355
    if-nez v0, :cond_c

    .line 356
    .line 357
    if-eqz v12, :cond_b

    .line 358
    .line 359
    goto :goto_a

    .line 360
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 361
    .line 362
    const-string v0, "constructor cannot be null"

    .line 363
    .line 364
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    throw p0

    .line 368
    :cond_c
    :goto_a
    iget-object v0, p0, LZ6/c;->o:Le7/r;

    .line 369
    .line 370
    if-nez v0, :cond_f

    .line 371
    .line 372
    new-instance v0, Le7/r;

    .line 373
    .line 374
    new-array v2, v3, [Lq7/b;

    .line 375
    .line 376
    sget-object v3, Lq7/U;->a:Lq7/U;

    .line 377
    .line 378
    invoke-virtual {v3}, Lq7/U;->a()Ljava/util/Map;

    .line 379
    .line 380
    .line 381
    move-result-object v5

    .line 382
    invoke-interface {v5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v5

    .line 386
    check-cast v5, Lq7/S;

    .line 387
    .line 388
    if-eqz v5, :cond_d

    .line 389
    .line 390
    goto :goto_b

    .line 391
    :cond_d
    invoke-static {v1}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    if-nez v5, :cond_e

    .line 396
    .line 397
    invoke-static {v1, v6}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    :cond_e
    new-instance v7, Lq7/S;

    .line 402
    .line 403
    invoke-direct {v7, v5}, Lq7/S;-><init>(Lq7/G;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v3}, Lq7/U;->a()Ljava/util/Map;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-interface {v3, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-object v5, v7

    .line 414
    :goto_b
    new-instance v1, LZ6/b;

    .line 415
    .line 416
    invoke-direct {v1}, LZ6/b;-><init>()V

    .line 417
    .line 418
    .line 419
    const-string v3, "constructor"

    .line 420
    .line 421
    invoke-direct {v0, v3, v2, v5, v1}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 422
    .line 423
    .line 424
    :cond_f
    move-object v8, v0

    .line 425
    invoke-virtual {v8, v4}, Le7/a;->k(Z)V

    .line 426
    .line 427
    .line 428
    iget-object v0, p0, LZ6/c;->n:Lq7/b;

    .line 429
    .line 430
    invoke-virtual {v0}, Lq7/b;->g()Lr7/d;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-virtual {v8, v0}, Le7/a;->l(Lr7/d;)V

    .line 435
    .line 436
    .line 437
    iget-object v7, p0, LZ6/c;->l:Ljava/lang/String;

    .line 438
    .line 439
    iget-object v0, p0, LZ6/c;->q:Ljava/util/Map;

    .line 440
    .line 441
    iget-object v1, p0, LZ6/c;->r:Ljava/util/Map;

    .line 442
    .line 443
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 444
    .line 445
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    invoke-static {v3}, Lkotlin/collections/L;->e(I)I

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    invoke-direct {v2, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 454
    .line 455
    .line 456
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 465
    .line 466
    .line 467
    move-result v3

    .line 468
    if-nez v3, :cond_11

    .line 469
    .line 470
    invoke-static {v0, v2}, Lkotlin/collections/L;->o(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    .line 471
    .line 472
    .line 473
    move-result-object v9

    .line 474
    iget-object v0, p0, LZ6/c;->s:Ljava/util/Map;

    .line 475
    .line 476
    iget-object p0, p0, LZ6/c;->t:Ljava/util/Map;

    .line 477
    .line 478
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 479
    .line 480
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 481
    .line 482
    .line 483
    move-result v2

    .line 484
    invoke-static {v2}, Lkotlin/collections/L;->e(I)I

    .line 485
    .line 486
    .line 487
    move-result v2

    .line 488
    invoke-direct {v1, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 489
    .line 490
    .line 491
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 492
    .line 493
    .line 494
    move-result-object p0

    .line 495
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 496
    .line 497
    .line 498
    move-result-object p0

    .line 499
    :goto_c
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 500
    .line 501
    .line 502
    move-result v2

    .line 503
    if-eqz v2, :cond_10

    .line 504
    .line 505
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    check-cast v2, Ljava/util/Map$Entry;

    .line 510
    .line 511
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v3

    .line 515
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    check-cast v2, Le7/b;

    .line 520
    .line 521
    invoke-virtual {v2}, Le7/b;->a()Le7/g;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    goto :goto_c

    .line 529
    :cond_10
    invoke-static {v0, v1}, Lkotlin/collections/L;->o(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    .line 530
    .line 531
    .line 532
    move-result-object v10

    .line 533
    new-instance v6, LZ6/d;

    .line 534
    .line 535
    invoke-direct/range {v6 .. v12}, LZ6/d;-><init>(Ljava/lang/String;Le7/r;Ljava/util/Map;Ljava/util/Map;Li7/h;Z)V

    .line 536
    .line 537
    .line 538
    return-object v6

    .line 539
    :cond_11
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object p0

    .line 543
    check-cast p0, Ljava/util/Map$Entry;

    .line 544
    .line 545
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object p0

    .line 552
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 553
    .line 554
    .line 555
    throw v6

    .line 556
    :cond_12
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object p0

    .line 560
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 561
    .line 562
    .line 563
    throw v6
.end method

.method public final w()Lq7/b;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/c;->n:Lq7/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/c;->s:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final y()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/c;->q:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z(Le7/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/c;->o:Le7/r;

    .line 2
    .line 3
    return-void
.end method
