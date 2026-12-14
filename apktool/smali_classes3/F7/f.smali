.class public final LF7/f;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "LF7/f;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "",
        "d",
        "Z",
        "userControlledAutoHideEnabled",
        "expo-splash-screen_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private d:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic m(LF7/f;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LF7/f;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic n(LF7/f;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LF7/f;->d:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 15

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-class v1, LP9/B0;

    .line 4
    .line 5
    const-class v2, Lexpo/modules/splashscreen/SplashScreenOptions;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    new-instance v4, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v3, ".ModuleDefinition"

    .line 20
    .line 21
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v4, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v5, "["

    .line 34
    .line 35
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v5, "ExpoModulesCore"

    .line 39
    .line 40
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v5, "] "

    .line 44
    .line 45
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v3}, Lz0/a;->b(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :try_start_0
    new-instance v3, Lh7/d;

    .line 59
    .line 60
    invoke-direct {v3, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 61
    .line 62
    .line 63
    const-string v4, "ExpoSplashScreen"

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Lh7/a;->r(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v4, "preventAutoHideAsync"

    .line 69
    .line 70
    const/4 v5, 0x0

    .line 71
    new-array v6, v5, [Lq7/b;

    .line 72
    .line 73
    new-instance v7, LF7/f$b;

    .line 74
    .line 75
    invoke-direct {v7, p0}, LF7/f$b;-><init>(LF7/f;)V

    .line 76
    .line 77
    .line 78
    const-class v8, Ljava/lang/Boolean;

    .line 79
    .line 80
    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 81
    .line 82
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 86
    const-class v11, Ljava/lang/String;

    .line 87
    .line 88
    sget-object v12, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 89
    .line 90
    sget-object v13, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 91
    .line 92
    sget-object v14, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 93
    .line 94
    if-eqz v10, :cond_0

    .line 95
    .line 96
    :try_start_1
    new-instance v8, Le7/l;

    .line 97
    .line 98
    invoke-direct {v8, v4, v6, v7}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    invoke-static {v8, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    if-eqz v10, :cond_1

    .line 107
    .line 108
    new-instance v8, Le7/h;

    .line 109
    .line 110
    invoke-direct {v8, v4, v6, v7}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    invoke-static {v8, v13}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    if-eqz v10, :cond_2

    .line 119
    .line 120
    new-instance v8, Le7/i;

    .line 121
    .line 122
    invoke-direct {v8, v4, v6, v7}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    if-eqz v10, :cond_3

    .line 131
    .line 132
    new-instance v8, Le7/j;

    .line 133
    .line 134
    invoke-direct {v8, v4, v6, v7}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_3
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-eqz v8, :cond_4

    .line 143
    .line 144
    new-instance v8, Le7/n;

    .line 145
    .line 146
    invoke-direct {v8, v4, v6, v7}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_4
    new-instance v8, Le7/s;

    .line 151
    .line 152
    invoke-direct {v8, v4, v6, v7}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 153
    .line 154
    .line 155
    :goto_0
    invoke-virtual {v3}, Li7/f;->k()Ljava/util/Map;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    invoke-interface {v6, v4, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    const-string v4, "internalPreventAutoHideAsync"

    .line 163
    .line 164
    new-array v6, v5, [Lq7/b;

    .line 165
    .line 166
    new-instance v7, LF7/f$c;

    .line 167
    .line 168
    invoke-direct {v7}, LF7/f$c;-><init>()V

    .line 169
    .line 170
    .line 171
    const-class v8, Lkotlin/Unit;

    .line 172
    .line 173
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v9

    .line 177
    if-eqz v9, :cond_5

    .line 178
    .line 179
    new-instance v8, Le7/l;

    .line 180
    .line 181
    invoke-direct {v8, v4, v6, v7}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 182
    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_5
    invoke-static {v8, v14}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    if-eqz v9, :cond_6

    .line 190
    .line 191
    new-instance v8, Le7/h;

    .line 192
    .line 193
    invoke-direct {v8, v4, v6, v7}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_6
    invoke-static {v8, v13}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v9

    .line 201
    if-eqz v9, :cond_7

    .line 202
    .line 203
    new-instance v8, Le7/i;

    .line 204
    .line 205
    invoke-direct {v8, v4, v6, v7}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 206
    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_7
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    if-eqz v9, :cond_8

    .line 214
    .line 215
    new-instance v8, Le7/j;

    .line 216
    .line 217
    invoke-direct {v8, v4, v6, v7}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 218
    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_8
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v8

    .line 225
    if-eqz v8, :cond_9

    .line 226
    .line 227
    new-instance v8, Le7/n;

    .line 228
    .line 229
    invoke-direct {v8, v4, v6, v7}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 230
    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_9
    new-instance v8, Le7/s;

    .line 234
    .line 235
    invoke-direct {v8, v4, v6, v7}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 236
    .line 237
    .line 238
    :goto_1
    invoke-virtual {v3}, Li7/f;->k()Ljava/util/Map;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    invoke-interface {v6, v4, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    const-string v4, "setOptions"

    .line 246
    .line 247
    invoke-virtual {v3}, Li7/f;->m()Lq7/W;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    sget-object v7, Lq7/c;->a:Lq7/c;

    .line 252
    .line 253
    new-instance v8, Lkotlin/Pair;

    .line 254
    .line 255
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 260
    .line 261
    invoke-direct {v8, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v7}, Lq7/c;->a()Ljava/util/Map;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    check-cast v7, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 273
    .line 274
    const/4 v8, 0x0

    .line 275
    if-eqz v7, :cond_a

    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_a
    :try_start_2
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 279
    .line 280
    sget-object v7, Lexpo/modules/splashscreen/SplashScreenOptions$a;->b:Lh8/k;

    .line 281
    .line 282
    invoke-static {v2, v5, v7}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    invoke-static {v7}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    sget-object v9, LF7/f$f;->a:LF7/f$f;

    .line 291
    .line 292
    new-instance v10, Lr7/d;

    .line 293
    .line 294
    invoke-direct {v10, v7, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 295
    .line 296
    .line 297
    invoke-static {v10}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 301
    goto :goto_2

    .line 302
    :catchall_0
    move-exception v7

    .line 303
    :try_start_3
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    .line 304
    .line 305
    invoke-static {v7}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-static {v7}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    :goto_2
    invoke-static {v7}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v9

    .line 317
    if-eqz v9, :cond_b

    .line 318
    .line 319
    move-object v7, v8

    .line 320
    :cond_b
    check-cast v7, Lr7/d;

    .line 321
    .line 322
    if-eqz v7, :cond_c

    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    invoke-static {v2}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 330
    .line 331
    .line 332
    move-result-object v7

    .line 333
    :goto_3
    new-instance v2, Lq7/b;

    .line 334
    .line 335
    invoke-direct {v2, v7, v6}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 336
    .line 337
    .line 338
    move-object v7, v2

    .line 339
    :goto_4
    filled-new-array {v7}, [Lq7/b;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    sget-object v6, Lq7/U;->a:Lq7/U;

    .line 344
    .line 345
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 346
    .line 347
    .line 348
    move-result-object v7

    .line 349
    invoke-interface {v7, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v7

    .line 353
    check-cast v7, Lq7/S;

    .line 354
    .line 355
    if-eqz v7, :cond_d

    .line 356
    .line 357
    goto :goto_5

    .line 358
    :cond_d
    invoke-static {v1}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    if-nez v7, :cond_e

    .line 363
    .line 364
    invoke-static {v1, v8}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 365
    .line 366
    .line 367
    move-result-object v7

    .line 368
    :cond_e
    new-instance v9, Lq7/S;

    .line 369
    .line 370
    invoke-direct {v9, v7}, Lq7/S;-><init>(Lq7/G;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    invoke-interface {v7, v1, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-object v7, v9

    .line 381
    :goto_5
    new-instance v1, LF7/f$g;

    .line 382
    .line 383
    invoke-direct {v1, p0}, LF7/f$g;-><init>(LF7/f;)V

    .line 384
    .line 385
    .line 386
    new-instance v9, Le7/r;

    .line 387
    .line 388
    invoke-direct {v9, v4, v2, v7, v1}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v3}, Li7/f;->p()Ljava/util/Map;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-interface {v1, v4, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    const-string v1, "hide"

    .line 399
    .line 400
    new-instance v2, Le7/r;

    .line 401
    .line 402
    new-array v4, v5, [Lq7/b;

    .line 403
    .line 404
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 405
    .line 406
    .line 407
    move-result-object v7

    .line 408
    invoke-interface {v7, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v7

    .line 412
    check-cast v7, Lq7/S;

    .line 413
    .line 414
    if-eqz v7, :cond_f

    .line 415
    .line 416
    goto :goto_6

    .line 417
    :cond_f
    invoke-static {v0}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 418
    .line 419
    .line 420
    move-result-object v7

    .line 421
    if-nez v7, :cond_10

    .line 422
    .line 423
    invoke-static {v0, v8}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 424
    .line 425
    .line 426
    move-result-object v7

    .line 427
    :cond_10
    new-instance v8, Lq7/S;

    .line 428
    .line 429
    invoke-direct {v8, v7}, Lq7/S;-><init>(Lq7/G;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    invoke-interface {v6, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-object v7, v8

    .line 440
    :goto_6
    new-instance v0, LF7/f$h;

    .line 441
    .line 442
    invoke-direct {v0}, LF7/f$h;-><init>()V

    .line 443
    .line 444
    .line 445
    invoke-direct {v2, v1, v4, v7, v0}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v3}, Li7/f;->p()Ljava/util/Map;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    const-string v0, "hideAsync"

    .line 456
    .line 457
    new-array v1, v5, [Lq7/b;

    .line 458
    .line 459
    new-instance v2, LF7/f$d;

    .line 460
    .line 461
    invoke-direct {v2}, LF7/f$d;-><init>()V

    .line 462
    .line 463
    .line 464
    new-instance v4, Le7/s;

    .line 465
    .line 466
    invoke-direct {v4, v0, v1, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v3}, Li7/f;->k()Ljava/util/Map;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    invoke-interface {v1, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    const-string v0, "internalMaybeHideAsync"

    .line 477
    .line 478
    new-array v1, v5, [Lq7/b;

    .line 479
    .line 480
    new-instance v2, LF7/f$e;

    .line 481
    .line 482
    invoke-direct {v2, p0}, LF7/f$e;-><init>(LF7/f;)V

    .line 483
    .line 484
    .line 485
    new-instance p0, Le7/s;

    .line 486
    .line 487
    invoke-direct {p0, v0, v1, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v3}, Li7/f;->k()Ljava/util/Map;

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    invoke-interface {v1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    invoke-virtual {v3}, Lh7/a;->v()Ljava/util/Map;

    .line 498
    .line 499
    .line 500
    move-result-object p0

    .line 501
    sget-object v0, Lc7/e;->b:Lc7/e;

    .line 502
    .line 503
    new-instance v1, Lc7/a;

    .line 504
    .line 505
    new-instance v2, LF7/f$i;

    .line 506
    .line 507
    invoke-direct {v2}, LF7/f$i;-><init>()V

    .line 508
    .line 509
    .line 510
    invoke-direct {v1, v0, v2}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 511
    .line 512
    .line 513
    invoke-interface {p0, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    invoke-virtual {v3}, Lh7/a;->t()Lh7/e;

    .line 517
    .line 518
    .line 519
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 520
    invoke-static {}, Lz0/a;->d()V

    .line 521
    .line 522
    .line 523
    return-object p0

    .line 524
    :catchall_1
    move-exception p0

    .line 525
    invoke-static {}, Lz0/a;->d()V

    .line 526
    .line 527
    .line 528
    throw p0
.end method
