.class public final LU8/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LU8/j;

.field private static final b:Ljava/util/Map;

.field private static final c:Ljava/util/Map;

.field private static final d:Ljava/util/Set;

.field private static final e:Ljava/util/Set;

.field private static final f:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, LU8/j;

    .line 2
    .line 3
    invoke-direct {v0}, LU8/j;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LU8/j;->a:LU8/j;

    .line 7
    .line 8
    sget-object v0, LI8/o$a;->s:Lk9/d;

    .line 9
    .line 10
    const-string v1, "name"

    .line 11
    .line 12
    invoke-static {v0, v1}, LU8/k;->b(Lk9/d;Ljava/lang/String;)Lk9/c;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, LI8/o;->m:Lk9/f;

    .line 17
    .line 18
    invoke-static {v1, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-string v1, "ordinal"

    .line 23
    .line 24
    invoke-static {v0, v1}, LU8/k;->b(Lk9/d;Ljava/lang/String;)Lk9/c;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v1}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    sget-object v0, LI8/o$a;->X:Lk9/c;

    .line 37
    .line 38
    const-string v1, "size"

    .line 39
    .line 40
    invoke-static {v0, v1}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v1}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v0, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    sget-object v0, LI8/o$a;->b0:Lk9/c;

    .line 53
    .line 54
    invoke-static {v0, v1}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v1}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-static {v2, v6}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    sget-object v2, LI8/o$a;->g:Lk9/d;

    .line 67
    .line 68
    const-string v7, "length"

    .line 69
    .line 70
    invoke-static {v2, v7}, LU8/k;->b(Lk9/d;Ljava/lang/String;)Lk9/c;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v7}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-static {v2, v8}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const-string v8, "keys"

    .line 83
    .line 84
    invoke-static {v0, v8}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    const-string v9, "keySet"

    .line 89
    .line 90
    invoke-static {v9}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    invoke-static {v8, v9}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    const-string v9, "values"

    .line 99
    .line 100
    invoke-static {v0, v9}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    invoke-static {v9}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    invoke-static {v10, v9}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    const-string v10, "entries"

    .line 113
    .line 114
    invoke-static {v0, v10}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const-string v10, "entrySet"

    .line 119
    .line 120
    invoke-static {v10}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    invoke-static {v0, v10}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    sget-object v0, LI8/o$a;->P0:Lk9/c;

    .line 129
    .line 130
    invoke-static {v0, v1}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-static {v7}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    invoke-static {v0, v11}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 139
    .line 140
    .line 141
    move-result-object v11

    .line 142
    sget-object v0, LI8/o$a;->Q0:Lk9/c;

    .line 143
    .line 144
    invoke-static {v0, v1}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-static {v7}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 149
    .line 150
    .line 151
    move-result-object v12

    .line 152
    invoke-static {v0, v12}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 153
    .line 154
    .line 155
    move-result-object v12

    .line 156
    sget-object v0, LI8/o$a;->R0:Lk9/c;

    .line 157
    .line 158
    invoke-static {v0, v1}, LU8/k;->a(Lk9/c;Ljava/lang/String;)Lk9/c;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {v7}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 167
    .line 168
    .line 169
    move-result-object v13

    .line 170
    move-object v7, v2

    .line 171
    filled-new-array/range {v3 .. v13}, [Lkotlin/Pair;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-static {v0}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    sput-object v0, LU8/j;->b:Ljava/util/Map;

    .line 180
    .line 181
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    new-instance v1, Ljava/util/ArrayList;

    .line 186
    .line 187
    const/16 v2, 0xa

    .line 188
    .line 189
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-eqz v3, :cond_0

    .line 205
    .line 206
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    check-cast v3, Ljava/util/Map$Entry;

    .line 211
    .line 212
    new-instance v4, Lkotlin/Pair;

    .line 213
    .line 214
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    check-cast v5, Lk9/c;

    .line 219
    .line 220
    invoke-virtual {v5}, Lk9/c;->f()Lk9/f;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    goto :goto_0

    .line 235
    :cond_0
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 236
    .line 237
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v3

    .line 248
    if-eqz v3, :cond_2

    .line 249
    .line 250
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    check-cast v3, Lkotlin/Pair;

    .line 255
    .line 256
    invoke-virtual {v3}, Lkotlin/Pair;->d()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    check-cast v4, Lk9/f;

    .line 261
    .line 262
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    if-nez v5, :cond_1

    .line 267
    .line 268
    new-instance v5, Ljava/util/ArrayList;

    .line 269
    .line 270
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 271
    .line 272
    .line 273
    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    :cond_1
    check-cast v5, Ljava/util/List;

    .line 277
    .line 278
    invoke-virtual {v3}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    check-cast v3, Lk9/f;

    .line 283
    .line 284
    invoke-interface {v5, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    goto :goto_1

    .line 288
    :cond_2
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 289
    .line 290
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 291
    .line 292
    .line 293
    move-result v3

    .line 294
    invoke-static {v3}, Lkotlin/collections/L;->e(I)I

    .line 295
    .line 296
    .line 297
    move-result v3

    .line 298
    invoke-direct {v1, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 299
    .line 300
    .line 301
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-eqz v3, :cond_3

    .line 314
    .line 315
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    check-cast v3, Ljava/util/Map$Entry;

    .line 320
    .line 321
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    check-cast v3, Ljava/lang/Iterable;

    .line 330
    .line 331
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->Z(Ljava/lang/Iterable;)Ljava/util/List;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    goto :goto_2

    .line 339
    :cond_3
    sput-object v1, LU8/j;->c:Ljava/util/Map;

    .line 340
    .line 341
    sget-object v0, LU8/j;->b:Ljava/util/Map;

    .line 342
    .line 343
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 344
    .line 345
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 346
    .line 347
    .line 348
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    if-eqz v3, :cond_4

    .line 361
    .line 362
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    check-cast v3, Ljava/util/Map$Entry;

    .line 367
    .line 368
    sget-object v4, LK8/c;->a:LK8/c;

    .line 369
    .line 370
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v5

    .line 374
    check-cast v5, Lk9/c;

    .line 375
    .line 376
    invoke-virtual {v5}, Lk9/c;->d()Lk9/c;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    invoke-virtual {v5}, Lk9/c;->i()Lk9/d;

    .line 381
    .line 382
    .line 383
    move-result-object v5

    .line 384
    invoke-virtual {v4, v5}, LK8/c;->n(Lk9/d;)Lk9/b;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v4}, Lk9/b;->a()Lk9/c;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    check-cast v3, Lk9/f;

    .line 400
    .line 401
    invoke-virtual {v4, v3}, Lk9/c;->b(Lk9/f;)Lk9/c;

    .line 402
    .line 403
    .line 404
    move-result-object v3

    .line 405
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    goto :goto_3

    .line 409
    :cond_4
    sput-object v1, LU8/j;->d:Ljava/util/Set;

    .line 410
    .line 411
    sget-object v0, LU8/j;->b:Ljava/util/Map;

    .line 412
    .line 413
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    sput-object v0, LU8/j;->e:Ljava/util/Set;

    .line 418
    .line 419
    new-instance v1, Ljava/util/ArrayList;

    .line 420
    .line 421
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 426
    .line 427
    .line 428
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 433
    .line 434
    .line 435
    move-result v2

    .line 436
    if-eqz v2, :cond_5

    .line 437
    .line 438
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    check-cast v2, Lk9/c;

    .line 443
    .line 444
    invoke-virtual {v2}, Lk9/c;->f()Lk9/f;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    goto :goto_4

    .line 452
    :cond_5
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    sput-object v0, LU8/j;->f:Ljava/util/Set;

    .line 457
    .line 458
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 0

    .line 1
    sget-object p0, LU8/j;->b:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Lk9/f;)Ljava/util/List;
    .locals 0

    .line 1
    const-string p0, "name1"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LU8/j;->c:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/List;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_0
    return-object p0
.end method

.method public final c()Ljava/util/Set;
    .locals 0

    .line 1
    sget-object p0, LU8/j;->e:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Ljava/util/Set;
    .locals 0

    .line 1
    sget-object p0, LU8/j;->f:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method
