.class public final Ls6/e;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Ls6/e;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "webview-start-up_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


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


# virtual methods
.method public e()Lh7/e;
    .locals 11

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-class v1, LV6/s;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v2, ".ModuleDefinition"

    .line 18
    .line 19
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "["

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v4, "ExpoModulesCore"

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v4, "] "

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2}, Lz0/a;->b(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :try_start_0
    new-instance v2, Lh7/d;

    .line 57
    .line 58
    invoke-direct {v2, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 59
    .line 60
    .line 61
    const-string v3, "WebViewStartUp"

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Lh7/a;->r(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v3, "awaitOutcome"

    .line 67
    .line 68
    invoke-static {v1, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v6, 0x0

    .line 74
    if-eqz v4, :cond_0

    .line 75
    .line 76
    new-instance v1, Le7/f;

    .line 77
    .line 78
    new-array v4, v6, [Lq7/b;

    .line 79
    .line 80
    new-instance v7, Ls6/e$b;

    .line 81
    .line 82
    invoke-direct {v7}, Ls6/e$b;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-direct {v1, v3, v4, v7}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_4

    .line 89
    .line 90
    :cond_0
    invoke-virtual {v2}, Li7/f;->m()Lq7/W;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    sget-object v7, Lq7/c;->a:Lq7/c;

    .line 95
    .line 96
    new-instance v8, Lkotlin/Pair;

    .line 97
    .line 98
    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 103
    .line 104
    invoke-direct {v8, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v7}, Lq7/c;->a()Ljava/util/Map;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    check-cast v7, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 116
    .line 117
    if-eqz v7, :cond_1

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_1
    :try_start_1
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 121
    .line 122
    const-string v7, "P0"

    .line 123
    .line 124
    const/4 v8, 0x6

    .line 125
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->j(ILjava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lh8/w;->a()Lh8/p;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    const-string v8, "io.github.lukmccall.pika.typeDescriptorOf"

    .line 133
    .line 134
    invoke-static {v8}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v7}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    sget-object v8, Ls6/e$c;->a:Ls6/e$c;

    .line 142
    .line 143
    new-instance v9, Lr7/d;

    .line 144
    .line 145
    invoke-direct {v9, v7, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 152
    goto :goto_0

    .line 153
    :catchall_0
    move-exception v7

    .line 154
    :try_start_2
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 155
    .line 156
    invoke-static {v7}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-static {v7}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    :goto_0
    invoke-static {v7}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-eqz v8, :cond_2

    .line 169
    .line 170
    move-object v7, v5

    .line 171
    :cond_2
    check-cast v7, Lr7/d;

    .line 172
    .line 173
    if-eqz v7, :cond_3

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-static {v1}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    :goto_1
    new-instance v1, Lq7/b;

    .line 185
    .line 186
    invoke-direct {v1, v7, v4}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 187
    .line 188
    .line 189
    move-object v7, v1

    .line 190
    :goto_2
    filled-new-array {v7}, [Lq7/b;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    new-instance v4, Ls6/e$d;

    .line 195
    .line 196
    invoke-direct {v4}, Ls6/e$d;-><init>()V

    .line 197
    .line 198
    .line 199
    const-class v7, Lkotlin/Unit;

    .line 200
    .line 201
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 202
    .line 203
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v8

    .line 207
    if-eqz v8, :cond_4

    .line 208
    .line 209
    new-instance v7, Le7/l;

    .line 210
    .line 211
    invoke-direct {v7, v3, v1, v4}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 212
    .line 213
    .line 214
    :goto_3
    move-object v1, v7

    .line 215
    goto :goto_4

    .line 216
    :cond_4
    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 217
    .line 218
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v8

    .line 222
    if-eqz v8, :cond_5

    .line 223
    .line 224
    new-instance v7, Le7/h;

    .line 225
    .line 226
    invoke-direct {v7, v3, v1, v4}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 227
    .line 228
    .line 229
    goto :goto_3

    .line 230
    :cond_5
    sget-object v8, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 231
    .line 232
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v8

    .line 236
    if-eqz v8, :cond_6

    .line 237
    .line 238
    new-instance v7, Le7/i;

    .line 239
    .line 240
    invoke-direct {v7, v3, v1, v4}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 241
    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_6
    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 245
    .line 246
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v8

    .line 250
    if-eqz v8, :cond_7

    .line 251
    .line 252
    new-instance v7, Le7/j;

    .line 253
    .line 254
    invoke-direct {v7, v3, v1, v4}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 255
    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_7
    const-class v8, Ljava/lang/String;

    .line 259
    .line 260
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    if-eqz v7, :cond_8

    .line 265
    .line 266
    new-instance v7, Le7/n;

    .line 267
    .line 268
    invoke-direct {v7, v3, v1, v4}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 269
    .line 270
    .line 271
    goto :goto_3

    .line 272
    :cond_8
    new-instance v7, Le7/s;

    .line 273
    .line 274
    invoke-direct {v7, v3, v1, v4}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 275
    .line 276
    .line 277
    goto :goto_3

    .line 278
    :goto_4
    invoke-virtual {v2}, Li7/f;->k()Ljava/util/Map;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    invoke-interface {v4, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    const-string v1, "claimReport"

    .line 286
    .line 287
    new-instance v3, Le7/r;

    .line 288
    .line 289
    new-array v4, v6, [Lq7/b;

    .line 290
    .line 291
    sget-object v7, Lq7/U;->a:Lq7/U;

    .line 292
    .line 293
    invoke-virtual {v7}, Lq7/U;->a()Ljava/util/Map;

    .line 294
    .line 295
    .line 296
    move-result-object v8

    .line 297
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v8

    .line 301
    check-cast v8, Lq7/S;

    .line 302
    .line 303
    if-eqz v8, :cond_9

    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_9
    invoke-static {v0}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 307
    .line 308
    .line 309
    move-result-object v8

    .line 310
    if-nez v8, :cond_a

    .line 311
    .line 312
    invoke-static {v0, v5}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    :cond_a
    new-instance v9, Lq7/S;

    .line 317
    .line 318
    invoke-direct {v9, v8}, Lq7/S;-><init>(Lq7/G;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v7}, Lq7/U;->a()Ljava/util/Map;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    invoke-interface {v8, v0, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-object v8, v9

    .line 329
    :goto_5
    new-instance v9, Ls6/e$e;

    .line 330
    .line 331
    invoke-direct {v9}, Ls6/e$e;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-direct {v3, v1, v4, v8, v9}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v2}, Li7/f;->p()Ljava/util/Map;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    invoke-interface {v4, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    const-string v1, "readProvider"

    .line 345
    .line 346
    new-instance v3, Le7/r;

    .line 347
    .line 348
    new-array v4, v6, [Lq7/b;

    .line 349
    .line 350
    invoke-virtual {v7}, Lq7/U;->a()Ljava/util/Map;

    .line 351
    .line 352
    .line 353
    move-result-object v6

    .line 354
    invoke-interface {v6, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v6

    .line 358
    check-cast v6, Lq7/S;

    .line 359
    .line 360
    if-eqz v6, :cond_b

    .line 361
    .line 362
    goto :goto_6

    .line 363
    :cond_b
    invoke-static {v0}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 364
    .line 365
    .line 366
    move-result-object v6

    .line 367
    if-nez v6, :cond_c

    .line 368
    .line 369
    invoke-static {v0, v5}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 370
    .line 371
    .line 372
    move-result-object v6

    .line 373
    :cond_c
    new-instance v5, Lq7/S;

    .line 374
    .line 375
    invoke-direct {v5, v6}, Lq7/S;-><init>(Lq7/G;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v7}, Lq7/U;->a()Ljava/util/Map;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    invoke-interface {v6, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-object v6, v5

    .line 386
    :goto_6
    new-instance v0, Ls6/e$f;

    .line 387
    .line 388
    invoke-direct {v0, p0}, Ls6/e$f;-><init>(Ls6/e;)V

    .line 389
    .line 390
    .line 391
    invoke-direct {v3, v1, v4, v6, v0}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v2}, Li7/f;->p()Ljava/util/Map;

    .line 395
    .line 396
    .line 397
    move-result-object p0

    .line 398
    invoke-interface {p0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v2}, Lh7/a;->t()Lh7/e;

    .line 402
    .line 403
    .line 404
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 405
    invoke-static {}, Lz0/a;->d()V

    .line 406
    .line 407
    .line 408
    return-object p0

    .line 409
    :catchall_1
    move-exception p0

    .line 410
    invoke-static {}, Lz0/a;->d()V

    .line 411
    .line 412
    .line 413
    throw p0
.end method
