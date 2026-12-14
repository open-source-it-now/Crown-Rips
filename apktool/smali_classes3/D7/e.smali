.class public abstract LD7/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public static synthetic a(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LD7/e;->f(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LD7/e;->e(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Lh7/d;Lh7/c;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 10

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "module"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "eventName"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "sensorProxyGetter"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    filled-new-array {p3}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p0, p3}, Li7/f;->d([Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance p3, LD7/c;

    .line 29
    .line 30
    invoke-direct {p3, p4, p5}, LD7/c;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p3}, Li7/f;->f(Lkotlin/jvm/functions/Function0;)V

    .line 34
    .line 35
    .line 36
    new-instance p3, LD7/d;

    .line 37
    .line 38
    invoke-direct {p3, p4, p5}, LD7/d;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p3}, Li7/f;->h(Lkotlin/jvm/functions/Function0;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lh7/a;->v()Ljava/util/Map;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    sget-object p4, Lc7/e;->c:Lc7/e;

    .line 49
    .line 50
    new-instance v0, Lc7/a;

    .line 51
    .line 52
    new-instance v1, LD7/e$g;

    .line 53
    .line 54
    invoke-direct {v1, p5}, LD7/e$g;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {v0, p4, v1}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p3, p4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lh7/a;->v()Ljava/util/Map;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    sget-object p4, Lc7/e;->d:Lc7/e;

    .line 68
    .line 69
    new-instance v0, Lc7/a;

    .line 70
    .line 71
    new-instance v1, LD7/e$f;

    .line 72
    .line 73
    invoke-direct {v1, p5}, LD7/e$f;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 74
    .line 75
    .line 76
    invoke-direct {v0, p4, v1}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p3, p4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lh7/a;->v()Ljava/util/Map;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    sget-object p4, Lc7/e;->e:Lc7/e;

    .line 87
    .line 88
    new-instance v0, Lc7/a;

    .line 89
    .line 90
    new-instance v1, LD7/e$e;

    .line 91
    .line 92
    invoke-direct {v1, p5}, LD7/e$e;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {v0, p4, v1}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p3, p4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lh7/a;->v()Ljava/util/Map;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    sget-object p4, Lc7/e;->b:Lc7/e;

    .line 106
    .line 107
    new-instance v0, Lc7/a;

    .line 108
    .line 109
    new-instance v1, LD7/e$h;

    .line 110
    .line 111
    invoke-direct {v1, p5}, LD7/e$h;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 112
    .line 113
    .line 114
    invoke-direct {v0, p4, v1}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {p3, p4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    const-class p3, LV6/s;

    .line 121
    .line 122
    const-class p4, Ljava/lang/Integer;

    .line 123
    .line 124
    invoke-static {p4, p3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p3

    .line 128
    const-class v0, Ljava/lang/String;

    .line 129
    .line 130
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 131
    .line 132
    sget-object v2, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 133
    .line 134
    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 138
    .line 139
    const-string v6, "setUpdateInterval"

    .line 140
    .line 141
    if-eqz p3, :cond_0

    .line 142
    .line 143
    new-instance p3, Le7/f;

    .line 144
    .line 145
    new-array p4, v4, [Lq7/b;

    .line 146
    .line 147
    new-instance v7, LD7/e$a;

    .line 148
    .line 149
    invoke-direct {v7, p5}, LD7/e$a;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 150
    .line 151
    .line 152
    invoke-direct {p3, v6, p4, v7}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 153
    .line 154
    .line 155
    goto/16 :goto_4

    .line 156
    .line 157
    :cond_0
    invoke-virtual {p0}, Li7/f;->m()Lq7/W;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    sget-object v7, Lq7/c;->a:Lq7/c;

    .line 162
    .line 163
    new-instance v8, Lkotlin/Pair;

    .line 164
    .line 165
    invoke-static {p4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 166
    .line 167
    .line 168
    move-result-object p4

    .line 169
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 170
    .line 171
    invoke-direct {v8, p4, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v7}, Lq7/c;->a()Ljava/util/Map;

    .line 175
    .line 176
    .line 177
    move-result-object p4

    .line 178
    invoke-interface {p4, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p4

    .line 182
    check-cast p4, Lq7/b;

    .line 183
    .line 184
    if-eqz p4, :cond_1

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_1
    :try_start_0
    sget-object p4, Ll8/m;->b:Ll8/m$a;

    .line 188
    .line 189
    sget-object p4, Lh8/u;->b:Lh8/p$a;

    .line 190
    .line 191
    invoke-static {p4}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 192
    .line 193
    .line 194
    move-result-object p4

    .line 195
    sget-object v7, LD7/e$b;->a:LD7/e$b;

    .line 196
    .line 197
    new-instance v8, Lr7/d;

    .line 198
    .line 199
    invoke-direct {v8, p4, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 206
    goto :goto_0

    .line 207
    :catchall_0
    move-exception p4

    .line 208
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 209
    .line 210
    invoke-static {p4}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p4

    .line 214
    invoke-static {p4}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p4

    .line 218
    :goto_0
    invoke-static {p4}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    if-eqz v7, :cond_2

    .line 223
    .line 224
    const/4 p4, 0x0

    .line 225
    :cond_2
    check-cast p4, Lr7/d;

    .line 226
    .line 227
    if-eqz p4, :cond_3

    .line 228
    .line 229
    goto :goto_1

    .line 230
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 231
    .line 232
    .line 233
    move-result-object p4

    .line 234
    invoke-static {p4}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 235
    .line 236
    .line 237
    move-result-object p4

    .line 238
    :goto_1
    new-instance v7, Lq7/b;

    .line 239
    .line 240
    invoke-direct {v7, p4, p3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 241
    .line 242
    .line 243
    move-object p4, v7

    .line 244
    :goto_2
    filled-new-array {p4}, [Lq7/b;

    .line 245
    .line 246
    .line 247
    move-result-object p3

    .line 248
    new-instance p4, LD7/e$c;

    .line 249
    .line 250
    invoke-direct {p4, p5}, LD7/e$c;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 251
    .line 252
    .line 253
    const-class p5, Lkotlin/Unit;

    .line 254
    .line 255
    invoke-static {p5, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    if-eqz v7, :cond_4

    .line 260
    .line 261
    new-instance p5, Le7/l;

    .line 262
    .line 263
    invoke-direct {p5, v6, p3, p4}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 264
    .line 265
    .line 266
    :goto_3
    move-object p3, p5

    .line 267
    goto :goto_4

    .line 268
    :cond_4
    invoke-static {p5, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    if-eqz v7, :cond_5

    .line 273
    .line 274
    new-instance p5, Le7/h;

    .line 275
    .line 276
    invoke-direct {p5, v6, p3, p4}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 277
    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_5
    invoke-static {p5, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    if-eqz v7, :cond_6

    .line 285
    .line 286
    new-instance p5, Le7/i;

    .line 287
    .line 288
    invoke-direct {p5, v6, p3, p4}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 289
    .line 290
    .line 291
    goto :goto_3

    .line 292
    :cond_6
    invoke-static {p5, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    if-eqz v7, :cond_7

    .line 297
    .line 298
    new-instance p5, Le7/j;

    .line 299
    .line 300
    invoke-direct {p5, v6, p3, p4}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 301
    .line 302
    .line 303
    goto :goto_3

    .line 304
    :cond_7
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result p5

    .line 308
    if-eqz p5, :cond_8

    .line 309
    .line 310
    new-instance p5, Le7/n;

    .line 311
    .line 312
    invoke-direct {p5, v6, p3, p4}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 313
    .line 314
    .line 315
    goto :goto_3

    .line 316
    :cond_8
    new-instance p5, Le7/s;

    .line 317
    .line 318
    invoke-direct {p5, v6, p3, p4}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 319
    .line 320
    .line 321
    goto :goto_3

    .line 322
    :goto_4
    invoke-virtual {p0}, Li7/f;->k()Ljava/util/Map;

    .line 323
    .line 324
    .line 325
    move-result-object p4

    .line 326
    invoke-interface {p4, v6, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    new-array p3, v4, [Lq7/b;

    .line 330
    .line 331
    new-instance p4, LD7/e$d;

    .line 332
    .line 333
    invoke-direct {p4, p1, p2}, LD7/e$d;-><init>(Lh7/c;I)V

    .line 334
    .line 335
    .line 336
    const-class p1, Ljava/lang/Boolean;

    .line 337
    .line 338
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result p2

    .line 342
    const-string p5, "isAvailableAsync"

    .line 343
    .line 344
    if-eqz p2, :cond_9

    .line 345
    .line 346
    new-instance p1, Le7/l;

    .line 347
    .line 348
    invoke-direct {p1, p5, p3, p4}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 349
    .line 350
    .line 351
    goto :goto_5

    .line 352
    :cond_9
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result p2

    .line 356
    if-eqz p2, :cond_a

    .line 357
    .line 358
    new-instance p1, Le7/h;

    .line 359
    .line 360
    invoke-direct {p1, p5, p3, p4}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 361
    .line 362
    .line 363
    goto :goto_5

    .line 364
    :cond_a
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result p2

    .line 368
    if-eqz p2, :cond_b

    .line 369
    .line 370
    new-instance p1, Le7/i;

    .line 371
    .line 372
    invoke-direct {p1, p5, p3, p4}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 373
    .line 374
    .line 375
    goto :goto_5

    .line 376
    :cond_b
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result p2

    .line 380
    if-eqz p2, :cond_c

    .line 381
    .line 382
    new-instance p1, Le7/j;

    .line 383
    .line 384
    invoke-direct {p1, p5, p3, p4}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 385
    .line 386
    .line 387
    goto :goto_5

    .line 388
    :cond_c
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result p1

    .line 392
    if-eqz p1, :cond_d

    .line 393
    .line 394
    new-instance p1, Le7/n;

    .line 395
    .line 396
    invoke-direct {p1, p5, p3, p4}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 397
    .line 398
    .line 399
    goto :goto_5

    .line 400
    :cond_d
    new-instance p1, Le7/s;

    .line 401
    .line 402
    invoke-direct {p1, p5, p3, p4}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 403
    .line 404
    .line 405
    :goto_5
    invoke-virtual {p0}, Li7/f;->k()Ljava/util/Map;

    .line 406
    .line 407
    .line 408
    move-result-object p0

    .line 409
    invoke-interface {p0, p5, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    return-void
.end method

.method public static synthetic d(Lh7/d;Lh7/c;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p6, p6, 0x8

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-static/range {v0 .. v5}, LD7/e;->c(Lh7/d;Lh7/c;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static final e(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LD7/b;

    .line 11
    .line 12
    invoke-virtual {p0}, LD7/b;->h()V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final f(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LD7/b;

    .line 11
    .line 12
    invoke-virtual {p0}, LD7/b;->i()V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method
