.class public final La7/a;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "La7/a;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Landroid/content/Context;",
        "n",
        "()Landroid/content/Context;",
        "context",
        "expo-modules-core_release"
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

.method public static final synthetic m(La7/a;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, La7/a;->n()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final n()Landroid/content/Context;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lh7/c;->a()LV6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LV6/d;->z()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ld7/e;

    .line 13
    .line 14
    invoke-direct {p0}, Ld7/e;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 15

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-class v1, Lexpo/modules/kotlin/jni/JavaScriptObject;

    .line 4
    .line 5
    const-string v2, "get"

    .line 6
    .line 7
    const-class v3, Ljava/util/Map;

    .line 8
    .line 9
    const-class v4, Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v5, ".ModuleDefinition"

    .line 24
    .line 25
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    new-instance v6, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v7, "["

    .line 38
    .line 39
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v7, "ExpoModulesCore"

    .line 43
    .line 44
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v7, "] "

    .line 48
    .line 49
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-static {v5}, Lz0/a;->b(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :try_start_0
    new-instance v5, Lh7/d;

    .line 63
    .line 64
    invoke-direct {v5, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 65
    .line 66
    .line 67
    const-string v6, "expoModulesCoreVersion"

    .line 68
    .line 69
    new-instance v7, Li7/l;

    .line 70
    .line 71
    invoke-direct {v7, v6}, Li7/l;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v8, Le7/r;

    .line 75
    .line 76
    const/4 v9, 0x0

    .line 77
    new-array v10, v9, [Lq7/b;

    .line 78
    .line 79
    sget-object v11, Lq7/U;->a:Lq7/U;

    .line 80
    .line 81
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v12

    .line 85
    invoke-interface {v12, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v12

    .line 89
    check-cast v12, Lq7/S;

    .line 90
    .line 91
    const/4 v13, 0x0

    .line 92
    if-eqz v12, :cond_0

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    invoke-static {v3}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 96
    .line 97
    .line 98
    move-result-object v12

    .line 99
    if-nez v12, :cond_1

    .line 100
    .line 101
    invoke-static {v3, v13}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    :cond_1
    new-instance v14, Lq7/S;

    .line 106
    .line 107
    invoke-direct {v14, v12}, Lq7/S;-><init>(Lq7/G;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 111
    .line 112
    .line 113
    move-result-object v12

    .line 114
    invoke-interface {v12, v3, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-object v12, v14

    .line 118
    :goto_0
    new-instance v14, La7/a$n;

    .line 119
    .line 120
    invoke-direct {v14}, La7/a$n;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-direct {v8, v2, v10, v12, v14}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v7, v8}, Li7/l;->b(Le7/r;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v5}, Li7/f;->o()Ljava/util/Map;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    invoke-interface {v8, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    const-string v6, "cacheDir"

    .line 137
    .line 138
    new-instance v7, Li7/l;

    .line 139
    .line 140
    invoke-direct {v7, v6}, Li7/l;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    new-instance v8, Le7/r;

    .line 144
    .line 145
    new-array v10, v9, [Lq7/b;

    .line 146
    .line 147
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 148
    .line 149
    .line 150
    move-result-object v12

    .line 151
    invoke-interface {v12, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v12

    .line 155
    check-cast v12, Lq7/S;

    .line 156
    .line 157
    if-eqz v12, :cond_2

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_2
    invoke-static {v4}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 161
    .line 162
    .line 163
    move-result-object v12

    .line 164
    if-nez v12, :cond_3

    .line 165
    .line 166
    invoke-static {v4, v13}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 167
    .line 168
    .line 169
    move-result-object v12

    .line 170
    :cond_3
    new-instance v14, Lq7/S;

    .line 171
    .line 172
    invoke-direct {v14, v12}, Lq7/S;-><init>(Lq7/G;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    invoke-interface {v12, v4, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-object v12, v14

    .line 183
    :goto_1
    new-instance v14, La7/a$o;

    .line 184
    .line 185
    invoke-direct {v14, p0}, La7/a$o;-><init>(La7/a;)V

    .line 186
    .line 187
    .line 188
    invoke-direct {v8, v2, v10, v12, v14}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v7, v8}, Li7/l;->b(Le7/r;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v5}, Li7/f;->o()Ljava/util/Map;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    invoke-interface {v8, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    const-string v6, "documentsDir"

    .line 202
    .line 203
    new-instance v7, Li7/l;

    .line 204
    .line 205
    invoke-direct {v7, v6}, Li7/l;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    new-instance v8, Le7/r;

    .line 209
    .line 210
    new-array v10, v9, [Lq7/b;

    .line 211
    .line 212
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 213
    .line 214
    .line 215
    move-result-object v12

    .line 216
    invoke-interface {v12, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v12

    .line 220
    check-cast v12, Lq7/S;

    .line 221
    .line 222
    if-eqz v12, :cond_4

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_4
    invoke-static {v4}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 226
    .line 227
    .line 228
    move-result-object v12

    .line 229
    if-nez v12, :cond_5

    .line 230
    .line 231
    invoke-static {v4, v13}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 232
    .line 233
    .line 234
    move-result-object v12

    .line 235
    :cond_5
    new-instance v14, Lq7/S;

    .line 236
    .line 237
    invoke-direct {v14, v12}, Lq7/S;-><init>(Lq7/G;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 241
    .line 242
    .line 243
    move-result-object v12

    .line 244
    invoke-interface {v12, v4, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-object v12, v14

    .line 248
    :goto_2
    new-instance v14, La7/a$p;

    .line 249
    .line 250
    invoke-direct {v14, p0}, La7/a$p;-><init>(La7/a;)V

    .line 251
    .line 252
    .line 253
    invoke-direct {v8, v2, v10, v12, v14}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v7, v8}, Li7/l;->b(Le7/r;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v5}, Li7/f;->o()Ljava/util/Map;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    invoke-interface {v2, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    const-string v2, "uuidv4"

    .line 267
    .line 268
    new-instance v6, Le7/r;

    .line 269
    .line 270
    new-array v7, v9, [Lq7/b;

    .line 271
    .line 272
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 273
    .line 274
    .line 275
    move-result-object v8

    .line 276
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    check-cast v8, Lq7/S;

    .line 281
    .line 282
    if-eqz v8, :cond_6

    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_6
    invoke-static {v0}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 286
    .line 287
    .line 288
    move-result-object v8

    .line 289
    if-nez v8, :cond_7

    .line 290
    .line 291
    invoke-static {v0, v13}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    :cond_7
    new-instance v10, Lq7/S;

    .line 296
    .line 297
    invoke-direct {v10, v8}, Lq7/S;-><init>(Lq7/G;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v11}, Lq7/U;->a()Ljava/util/Map;

    .line 301
    .line 302
    .line 303
    move-result-object v8

    .line 304
    invoke-interface {v8, v0, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-object v8, v10

    .line 308
    :goto_3
    new-instance v0, La7/a$m;

    .line 309
    .line 310
    invoke-direct {v0}, La7/a$m;-><init>()V

    .line 311
    .line 312
    .line 313
    invoke-direct {v6, v2, v7, v8, v0}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v5}, Li7/f;->p()Ljava/util/Map;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-interface {v0, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    const-string v0, "uuidv5"

    .line 324
    .line 325
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    sget-object v6, Lq7/c;->a:Lq7/c;

    .line 330
    .line 331
    new-instance v7, Lkotlin/Pair;

    .line 332
    .line 333
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 334
    .line 335
    .line 336
    move-result-object v8

    .line 337
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 338
    .line 339
    invoke-direct {v7, v8, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v6}, Lq7/c;->a()Ljava/util/Map;

    .line 343
    .line 344
    .line 345
    move-result-object v6

    .line 346
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    check-cast v6, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    .line 351
    .line 352
    if-eqz v6, :cond_8

    .line 353
    .line 354
    goto :goto_6

    .line 355
    :cond_8
    :try_start_1
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    .line 356
    .line 357
    sget-object v6, Lh8/u;->l:Lh8/p$a;

    .line 358
    .line 359
    invoke-static {v6}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    sget-object v7, La7/a$e;->a:La7/a$e;

    .line 364
    .line 365
    new-instance v8, Lr7/d;

    .line 366
    .line 367
    invoke-direct {v8, v6, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 368
    .line 369
    .line 370
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 374
    goto :goto_4

    .line 375
    :catchall_0
    move-exception v6

    .line 376
    :try_start_2
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 377
    .line 378
    invoke-static {v6}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v6

    .line 386
    :goto_4
    invoke-static {v6}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v7

    .line 390
    if-eqz v7, :cond_9

    .line 391
    .line 392
    move-object v6, v13

    .line 393
    :cond_9
    check-cast v6, Lr7/d;

    .line 394
    .line 395
    if-eqz v6, :cond_a

    .line 396
    .line 397
    goto :goto_5

    .line 398
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 399
    .line 400
    .line 401
    move-result-object v6

    .line 402
    invoke-static {v6}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 403
    .line 404
    .line 405
    move-result-object v6

    .line 406
    :goto_5
    new-instance v7, Lq7/b;

    .line 407
    .line 408
    invoke-direct {v7, v6, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 409
    .line 410
    .line 411
    move-object v6, v7

    .line 412
    :goto_6
    sget-object v7, Lq7/c;->a:Lq7/c;

    .line 413
    .line 414
    new-instance v8, Lkotlin/Pair;

    .line 415
    .line 416
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 417
    .line 418
    .line 419
    move-result-object v10

    .line 420
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 421
    .line 422
    invoke-direct {v8, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v7}, Lq7/c;->a()Ljava/util/Map;

    .line 426
    .line 427
    .line 428
    move-result-object v7

    .line 429
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v7

    .line 433
    check-cast v7, Lq7/b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 434
    .line 435
    if-eqz v7, :cond_b

    .line 436
    .line 437
    goto :goto_9

    .line 438
    :cond_b
    :try_start_3
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 439
    .line 440
    sget-object v7, Lh8/u;->l:Lh8/p$a;

    .line 441
    .line 442
    invoke-static {v7}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 443
    .line 444
    .line 445
    move-result-object v7

    .line 446
    sget-object v8, La7/a$f;->a:La7/a$f;

    .line 447
    .line 448
    new-instance v10, Lr7/d;

    .line 449
    .line 450
    invoke-direct {v10, v7, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 451
    .line 452
    .line 453
    invoke-static {v10}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 457
    goto :goto_7

    .line 458
    :catchall_1
    move-exception v7

    .line 459
    :try_start_4
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 460
    .line 461
    invoke-static {v7}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v7

    .line 465
    invoke-static {v7}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v7

    .line 469
    :goto_7
    invoke-static {v7}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v8

    .line 473
    if-eqz v8, :cond_c

    .line 474
    .line 475
    move-object v7, v13

    .line 476
    :cond_c
    check-cast v7, Lr7/d;

    .line 477
    .line 478
    if-eqz v7, :cond_d

    .line 479
    .line 480
    goto :goto_8

    .line 481
    :cond_d
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 482
    .line 483
    .line 484
    move-result-object v7

    .line 485
    invoke-static {v7}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 486
    .line 487
    .line 488
    move-result-object v7

    .line 489
    :goto_8
    new-instance v8, Lq7/b;

    .line 490
    .line 491
    invoke-direct {v8, v7, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 492
    .line 493
    .line 494
    move-object v7, v8

    .line 495
    :goto_9
    filled-new-array {v6, v7}, [Lq7/b;

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    sget-object v6, Lq7/U;->a:Lq7/U;

    .line 500
    .line 501
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 502
    .line 503
    .line 504
    move-result-object v7

    .line 505
    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v7

    .line 509
    check-cast v7, Lq7/S;

    .line 510
    .line 511
    if-eqz v7, :cond_e

    .line 512
    .line 513
    goto :goto_a

    .line 514
    :cond_e
    invoke-static {v4}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 515
    .line 516
    .line 517
    move-result-object v7

    .line 518
    if-nez v7, :cond_f

    .line 519
    .line 520
    invoke-static {v4, v13}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 521
    .line 522
    .line 523
    move-result-object v7

    .line 524
    :cond_f
    new-instance v8, Lq7/S;

    .line 525
    .line 526
    invoke-direct {v8, v7}, Lq7/S;-><init>(Lq7/G;)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 530
    .line 531
    .line 532
    move-result-object v6

    .line 533
    invoke-interface {v6, v4, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-object v7, v8

    .line 537
    :goto_a
    new-instance v6, La7/a$g;

    .line 538
    .line 539
    invoke-direct {v6}, La7/a$g;-><init>()V

    .line 540
    .line 541
    .line 542
    new-instance v8, Le7/r;

    .line 543
    .line 544
    invoke-direct {v8, v0, v2, v7, v6}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v5}, Li7/f;->p()Ljava/util/Map;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-interface {v2, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    const-string v0, "getViewConfig"

    .line 555
    .line 556
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    sget-object v6, Lq7/c;->a:Lq7/c;

    .line 561
    .line 562
    new-instance v7, Lkotlin/Pair;

    .line 563
    .line 564
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 565
    .line 566
    .line 567
    move-result-object v8

    .line 568
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 569
    .line 570
    invoke-direct {v7, v8, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v6}, Lq7/c;->a()Ljava/util/Map;

    .line 574
    .line 575
    .line 576
    move-result-object v6

    .line 577
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v6

    .line 581
    check-cast v6, Lq7/b;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 582
    .line 583
    if-eqz v6, :cond_10

    .line 584
    .line 585
    goto :goto_d

    .line 586
    :cond_10
    :try_start_5
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    .line 587
    .line 588
    sget-object v6, Lh8/u;->l:Lh8/p$a;

    .line 589
    .line 590
    invoke-static {v6}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 591
    .line 592
    .line 593
    move-result-object v6

    .line 594
    sget-object v7, La7/a$h;->a:La7/a$h;

    .line 595
    .line 596
    new-instance v8, Lr7/d;

    .line 597
    .line 598
    invoke-direct {v8, v6, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 599
    .line 600
    .line 601
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 605
    goto :goto_b

    .line 606
    :catchall_2
    move-exception v6

    .line 607
    :try_start_6
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 608
    .line 609
    invoke-static {v6}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v6

    .line 613
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v6

    .line 617
    :goto_b
    invoke-static {v6}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 618
    .line 619
    .line 620
    move-result v7

    .line 621
    if-eqz v7, :cond_11

    .line 622
    .line 623
    move-object v6, v13

    .line 624
    :cond_11
    check-cast v6, Lr7/d;

    .line 625
    .line 626
    if-eqz v6, :cond_12

    .line 627
    .line 628
    goto :goto_c

    .line 629
    :cond_12
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 630
    .line 631
    .line 632
    move-result-object v6

    .line 633
    invoke-static {v6}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 634
    .line 635
    .line 636
    move-result-object v6

    .line 637
    :goto_c
    new-instance v7, Lq7/b;

    .line 638
    .line 639
    invoke-direct {v7, v6, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 640
    .line 641
    .line 642
    move-object v6, v7

    .line 643
    :goto_d
    sget-object v7, Lq7/c;->a:Lq7/c;

    .line 644
    .line 645
    new-instance v8, Lkotlin/Pair;

    .line 646
    .line 647
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 648
    .line 649
    .line 650
    move-result-object v10

    .line 651
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 652
    .line 653
    invoke-direct {v8, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v7}, Lq7/c;->a()Ljava/util/Map;

    .line 657
    .line 658
    .line 659
    move-result-object v7

    .line 660
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object v7

    .line 664
    check-cast v7, Lq7/b;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 665
    .line 666
    if-eqz v7, :cond_13

    .line 667
    .line 668
    goto :goto_10

    .line 669
    :cond_13
    :try_start_7
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 670
    .line 671
    sget-object v7, Lh8/u;->m:Lh8/p$a;

    .line 672
    .line 673
    invoke-static {v7}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 674
    .line 675
    .line 676
    move-result-object v7

    .line 677
    sget-object v8, La7/a$i;->a:La7/a$i;

    .line 678
    .line 679
    new-instance v10, Lr7/d;

    .line 680
    .line 681
    invoke-direct {v10, v7, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 682
    .line 683
    .line 684
    invoke-static {v10}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v7
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 688
    goto :goto_e

    .line 689
    :catchall_3
    move-exception v7

    .line 690
    :try_start_8
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 691
    .line 692
    invoke-static {v7}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v7

    .line 696
    invoke-static {v7}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object v7

    .line 700
    :goto_e
    invoke-static {v7}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v8

    .line 704
    if-eqz v8, :cond_14

    .line 705
    .line 706
    move-object v7, v13

    .line 707
    :cond_14
    check-cast v7, Lr7/d;

    .line 708
    .line 709
    if-eqz v7, :cond_15

    .line 710
    .line 711
    goto :goto_f

    .line 712
    :cond_15
    invoke-static {v4}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 713
    .line 714
    .line 715
    move-result-object v7

    .line 716
    invoke-static {v7}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 717
    .line 718
    .line 719
    move-result-object v7

    .line 720
    :goto_f
    new-instance v8, Lq7/b;

    .line 721
    .line 722
    invoke-direct {v8, v7, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 723
    .line 724
    .line 725
    move-object v7, v8

    .line 726
    :goto_10
    filled-new-array {v6, v7}, [Lq7/b;

    .line 727
    .line 728
    .line 729
    move-result-object v2

    .line 730
    sget-object v6, Lq7/U;->a:Lq7/U;

    .line 731
    .line 732
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 733
    .line 734
    .line 735
    move-result-object v7

    .line 736
    invoke-interface {v7, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v7

    .line 740
    check-cast v7, Lq7/S;

    .line 741
    .line 742
    if-eqz v7, :cond_16

    .line 743
    .line 744
    goto :goto_11

    .line 745
    :cond_16
    invoke-static {v3}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 746
    .line 747
    .line 748
    move-result-object v7

    .line 749
    if-nez v7, :cond_17

    .line 750
    .line 751
    invoke-static {v3, v13}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 752
    .line 753
    .line 754
    move-result-object v7

    .line 755
    :cond_17
    new-instance v8, Lq7/S;

    .line 756
    .line 757
    invoke-direct {v8, v7}, Lq7/S;-><init>(Lq7/G;)V

    .line 758
    .line 759
    .line 760
    invoke-virtual {v6}, Lq7/U;->a()Ljava/util/Map;

    .line 761
    .line 762
    .line 763
    move-result-object v6

    .line 764
    invoke-interface {v6, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-object v7, v8

    .line 768
    :goto_11
    new-instance v3, La7/a$j;

    .line 769
    .line 770
    invoke-direct {v3, p0}, La7/a$j;-><init>(La7/a;)V

    .line 771
    .line 772
    .line 773
    new-instance v6, Le7/r;

    .line 774
    .line 775
    invoke-direct {v6, v0, v2, v7, v3}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 776
    .line 777
    .line 778
    invoke-virtual {v5}, Li7/f;->p()Ljava/util/Map;

    .line 779
    .line 780
    .line 781
    move-result-object v2

    .line 782
    invoke-interface {v2, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    const-string v0, "reloadAppAsync"

    .line 786
    .line 787
    const-class v2, LV6/s;

    .line 788
    .line 789
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 793
    const-class v3, Lkotlin/Unit;

    .line 794
    .line 795
    if-eqz v2, :cond_18

    .line 796
    .line 797
    :try_start_9
    new-instance v2, Le7/f;

    .line 798
    .line 799
    new-array v4, v9, [Lq7/b;

    .line 800
    .line 801
    new-instance v6, La7/a$b;

    .line 802
    .line 803
    invoke-direct {v6, p0}, La7/a$b;-><init>(La7/a;)V

    .line 804
    .line 805
    .line 806
    invoke-direct {v2, v0, v4, v6}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 807
    .line 808
    .line 809
    goto/16 :goto_16

    .line 810
    .line 811
    :cond_18
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 812
    .line 813
    .line 814
    move-result-object v2

    .line 815
    sget-object v6, Lq7/c;->a:Lq7/c;

    .line 816
    .line 817
    new-instance v7, Lkotlin/Pair;

    .line 818
    .line 819
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 820
    .line 821
    .line 822
    move-result-object v8

    .line 823
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 824
    .line 825
    invoke-direct {v7, v8, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 826
    .line 827
    .line 828
    invoke-virtual {v6}, Lq7/c;->a()Ljava/util/Map;

    .line 829
    .line 830
    .line 831
    move-result-object v6

    .line 832
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v6

    .line 836
    check-cast v6, Lq7/b;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 837
    .line 838
    if-eqz v6, :cond_19

    .line 839
    .line 840
    goto :goto_14

    .line 841
    :cond_19
    :try_start_a
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    .line 842
    .line 843
    sget-object v6, Lh8/u;->l:Lh8/p$a;

    .line 844
    .line 845
    invoke-static {v6}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 846
    .line 847
    .line 848
    move-result-object v6

    .line 849
    sget-object v7, La7/a$c;->a:La7/a$c;

    .line 850
    .line 851
    new-instance v8, Lr7/d;

    .line 852
    .line 853
    invoke-direct {v8, v6, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 854
    .line 855
    .line 856
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v6
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 860
    goto :goto_12

    .line 861
    :catchall_4
    move-exception v6

    .line 862
    :try_start_b
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 863
    .line 864
    invoke-static {v6}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v6

    .line 868
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 869
    .line 870
    .line 871
    move-result-object v6

    .line 872
    :goto_12
    invoke-static {v6}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 873
    .line 874
    .line 875
    move-result v7

    .line 876
    if-eqz v7, :cond_1a

    .line 877
    .line 878
    move-object v6, v13

    .line 879
    :cond_1a
    check-cast v6, Lr7/d;

    .line 880
    .line 881
    if-eqz v6, :cond_1b

    .line 882
    .line 883
    goto :goto_13

    .line 884
    :cond_1b
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 885
    .line 886
    .line 887
    move-result-object v6

    .line 888
    invoke-static {v6}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 889
    .line 890
    .line 891
    move-result-object v6

    .line 892
    :goto_13
    new-instance v7, Lq7/b;

    .line 893
    .line 894
    invoke-direct {v7, v6, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 895
    .line 896
    .line 897
    move-object v6, v7

    .line 898
    :goto_14
    filled-new-array {v6}, [Lq7/b;

    .line 899
    .line 900
    .line 901
    move-result-object v2

    .line 902
    new-instance v6, La7/a$d;

    .line 903
    .line 904
    invoke-direct {v6, p0}, La7/a$d;-><init>(La7/a;)V

    .line 905
    .line 906
    .line 907
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 908
    .line 909
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 910
    .line 911
    .line 912
    move-result v7

    .line 913
    if-eqz v7, :cond_1c

    .line 914
    .line 915
    new-instance v4, Le7/l;

    .line 916
    .line 917
    invoke-direct {v4, v0, v2, v6}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 918
    .line 919
    .line 920
    :goto_15
    move-object v2, v4

    .line 921
    goto :goto_16

    .line 922
    :cond_1c
    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 923
    .line 924
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 925
    .line 926
    .line 927
    move-result v7

    .line 928
    if-eqz v7, :cond_1d

    .line 929
    .line 930
    new-instance v4, Le7/h;

    .line 931
    .line 932
    invoke-direct {v4, v0, v2, v6}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 933
    .line 934
    .line 935
    goto :goto_15

    .line 936
    :cond_1d
    sget-object v7, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 937
    .line 938
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 939
    .line 940
    .line 941
    move-result v7

    .line 942
    if-eqz v7, :cond_1e

    .line 943
    .line 944
    new-instance v4, Le7/i;

    .line 945
    .line 946
    invoke-direct {v4, v0, v2, v6}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 947
    .line 948
    .line 949
    goto :goto_15

    .line 950
    :cond_1e
    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 951
    .line 952
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 953
    .line 954
    .line 955
    move-result v7

    .line 956
    if-eqz v7, :cond_1f

    .line 957
    .line 958
    new-instance v4, Le7/j;

    .line 959
    .line 960
    invoke-direct {v4, v0, v2, v6}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 961
    .line 962
    .line 963
    goto :goto_15

    .line 964
    :cond_1f
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 965
    .line 966
    .line 967
    move-result v4

    .line 968
    if-eqz v4, :cond_20

    .line 969
    .line 970
    new-instance v4, Le7/n;

    .line 971
    .line 972
    invoke-direct {v4, v0, v2, v6}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 973
    .line 974
    .line 975
    goto :goto_15

    .line 976
    :cond_20
    new-instance v4, Le7/s;

    .line 977
    .line 978
    invoke-direct {v4, v0, v2, v6}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 979
    .line 980
    .line 981
    goto :goto_15

    .line 982
    :goto_16
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 983
    .line 984
    .line 985
    move-result-object v4

    .line 986
    invoke-interface {v4, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 987
    .line 988
    .line 989
    const-string v0, "installOnUIRuntime"

    .line 990
    .line 991
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 992
    .line 993
    .line 994
    move-result-object v2

    .line 995
    sget-object v4, Lq7/c;->a:Lq7/c;

    .line 996
    .line 997
    new-instance v6, Lkotlin/Pair;

    .line 998
    .line 999
    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v7

    .line 1003
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1004
    .line 1005
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v4}, Lq7/c;->a()Ljava/util/Map;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v4

    .line 1012
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v4

    .line 1016
    check-cast v4, Lq7/b;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 1017
    .line 1018
    if-eqz v4, :cond_21

    .line 1019
    .line 1020
    goto :goto_19

    .line 1021
    :cond_21
    :try_start_c
    sget-object v4, Ll8/m;->b:Ll8/m$a;

    .line 1022
    .line 1023
    invoke-static {v1, v9, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v4

    .line 1027
    invoke-static {v4}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v4

    .line 1031
    sget-object v6, La7/a$k;->a:La7/a$k;

    .line 1032
    .line 1033
    new-instance v7, Lr7/d;

    .line 1034
    .line 1035
    invoke-direct {v7, v4, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 1036
    .line 1037
    .line 1038
    invoke-static {v7}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v4
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 1042
    goto :goto_17

    .line 1043
    :catchall_5
    move-exception v4

    .line 1044
    :try_start_d
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    .line 1045
    .line 1046
    invoke-static {v4}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v4

    .line 1050
    invoke-static {v4}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v4

    .line 1054
    :goto_17
    invoke-static {v4}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 1055
    .line 1056
    .line 1057
    move-result v6

    .line 1058
    if-eqz v6, :cond_22

    .line 1059
    .line 1060
    move-object v4, v13

    .line 1061
    :cond_22
    check-cast v4, Lr7/d;

    .line 1062
    .line 1063
    if-eqz v4, :cond_23

    .line 1064
    .line 1065
    goto :goto_18

    .line 1066
    :cond_23
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v1

    .line 1070
    invoke-static {v1}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v4

    .line 1074
    :goto_18
    new-instance v1, Lq7/b;

    .line 1075
    .line 1076
    invoke-direct {v1, v4, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 1077
    .line 1078
    .line 1079
    move-object v4, v1

    .line 1080
    :goto_19
    filled-new-array {v4}, [Lq7/b;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v1

    .line 1084
    sget-object v2, Lq7/U;->a:Lq7/U;

    .line 1085
    .line 1086
    invoke-virtual {v2}, Lq7/U;->a()Ljava/util/Map;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v4

    .line 1090
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v4

    .line 1094
    check-cast v4, Lq7/S;

    .line 1095
    .line 1096
    if-eqz v4, :cond_24

    .line 1097
    .line 1098
    goto :goto_1a

    .line 1099
    :cond_24
    invoke-static {v3}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v4

    .line 1103
    if-nez v4, :cond_25

    .line 1104
    .line 1105
    invoke-static {v3, v13}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v4

    .line 1109
    :cond_25
    new-instance v6, Lq7/S;

    .line 1110
    .line 1111
    invoke-direct {v6, v4}, Lq7/S;-><init>(Lq7/G;)V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {v2}, Lq7/U;->a()Ljava/util/Map;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v2

    .line 1118
    invoke-interface {v2, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1119
    .line 1120
    .line 1121
    move-object v4, v6

    .line 1122
    :goto_1a
    new-instance v2, La7/a$l;

    .line 1123
    .line 1124
    invoke-direct {v2, p0}, La7/a$l;-><init>(La7/a;)V

    .line 1125
    .line 1126
    .line 1127
    new-instance p0, Le7/r;

    .line 1128
    .line 1129
    invoke-direct {p0, v0, v1, v4, v2}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 1130
    .line 1131
    .line 1132
    invoke-virtual {v5}, Li7/f;->p()Ljava/util/Map;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v1

    .line 1136
    invoke-interface {v1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1137
    .line 1138
    .line 1139
    invoke-virtual {v5}, Lh7/a;->t()Lh7/e;

    .line 1140
    .line 1141
    .line 1142
    move-result-object p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 1143
    invoke-static {}, Lz0/a;->d()V

    .line 1144
    .line 1145
    .line 1146
    return-object p0

    .line 1147
    :catchall_6
    move-exception p0

    .line 1148
    invoke-static {}, Lz0/a;->d()V

    .line 1149
    .line 1150
    .line 1151
    throw p0
.end method
