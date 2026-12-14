.class public final Lq7/u;
.super Lexpo/modules/kotlin/types/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lr7/d;

.field private final b:Lr7/d;

.field private final c:Lr7/d;

.field private final d:Lexpo/modules/kotlin/types/b;

.field private final e:Lexpo/modules/kotlin/types/b;

.field private final f:Lexpo/modules/kotlin/types/b;

.field private final g:Lexpo/modules/kotlin/jni/ExpectedType;

.field private final h:Lexpo/modules/kotlin/jni/ExpectedType;

.field private final i:Lexpo/modules/kotlin/jni/ExpectedType;


# direct methods
.method public constructor <init>(Lq7/W;Lr7/d;)V
    .locals 10

    .line 1
    const-string v0, "converterProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eitherTypeDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lexpo/modules/kotlin/types/a;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v1, v0, Lr7/a$b;

    .line 19
    .line 20
    const/16 v2, 0xa

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    instance-of v1, v0, Lr7/a$a;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lr7/a$a;

    .line 39
    .line 40
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    move v4, v3

    .line 58
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    add-int/lit8 v6, v4, 0x1

    .line 69
    .line 70
    if-gez v4, :cond_1

    .line 71
    .line 72
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 73
    .line 74
    .line 75
    :cond_1
    check-cast v5, Lr7/a;

    .line 76
    .line 77
    new-instance v7, Lr7/d;

    .line 78
    .line 79
    new-instance v8, Lr7/c;

    .line 80
    .line 81
    invoke-direct {v8, p2, v4}, Lr7/c;-><init>(Lr7/d;I)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v7, v5, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v1, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move v4, v6

    .line 91
    goto :goto_0

    .line 92
    :cond_2
    move-object v0, v1

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    sget-object v1, Lr7/a$c;->a:Lr7/a$c;

    .line 95
    .line 96
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_11

    .line 101
    .line 102
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    :goto_1
    invoke-static {v0, v3}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const-string v1, "Required value was null."

    .line 111
    .line 112
    if-eqz v0, :cond_10

    .line 113
    .line 114
    check-cast v0, Lr7/d;

    .line 115
    .line 116
    iput-object v0, p0, Lq7/u;->a:Lr7/d;

    .line 117
    .line 118
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    instance-of v4, v0, Lr7/a$b;

    .line 123
    .line 124
    if-eqz v4, :cond_4

    .line 125
    .line 126
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    goto :goto_3

    .line 131
    :cond_4
    instance-of v4, v0, Lr7/a$a;

    .line 132
    .line 133
    if-eqz v4, :cond_7

    .line 134
    .line 135
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Lr7/a$a;

    .line 140
    .line 141
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    new-instance v4, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 152
    .line 153
    .line 154
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    move v5, v3

    .line 159
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-eqz v6, :cond_6

    .line 164
    .line 165
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    add-int/lit8 v7, v5, 0x1

    .line 170
    .line 171
    if-gez v5, :cond_5

    .line 172
    .line 173
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 174
    .line 175
    .line 176
    :cond_5
    check-cast v6, Lr7/a;

    .line 177
    .line 178
    new-instance v8, Lr7/d;

    .line 179
    .line 180
    new-instance v9, Lr7/c;

    .line 181
    .line 182
    invoke-direct {v9, p2, v5}, Lr7/c;-><init>(Lr7/d;I)V

    .line 183
    .line 184
    .line 185
    invoke-direct {v8, v6, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v4, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move v5, v7

    .line 192
    goto :goto_2

    .line 193
    :cond_6
    move-object v0, v4

    .line 194
    goto :goto_3

    .line 195
    :cond_7
    sget-object v4, Lr7/a$c;->a:Lr7/a$c;

    .line 196
    .line 197
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_f

    .line 202
    .line 203
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    :goto_3
    const/4 v4, 0x1

    .line 208
    invoke-static {v0, v4}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    if-eqz v0, :cond_e

    .line 213
    .line 214
    check-cast v0, Lr7/d;

    .line 215
    .line 216
    iput-object v0, p0, Lq7/u;->b:Lr7/d;

    .line 217
    .line 218
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    instance-of v4, v0, Lr7/a$b;

    .line 223
    .line 224
    if-eqz v4, :cond_8

    .line 225
    .line 226
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    goto :goto_5

    .line 231
    :cond_8
    instance-of v4, v0, Lr7/a$a;

    .line 232
    .line 233
    if-eqz v4, :cond_b

    .line 234
    .line 235
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, Lr7/a$a;

    .line 240
    .line 241
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    new-instance v4, Ljava/util/ArrayList;

    .line 246
    .line 247
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 252
    .line 253
    .line 254
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-eqz v2, :cond_a

    .line 263
    .line 264
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    add-int/lit8 v5, v3, 0x1

    .line 269
    .line 270
    if-gez v3, :cond_9

    .line 271
    .line 272
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 273
    .line 274
    .line 275
    :cond_9
    check-cast v2, Lr7/a;

    .line 276
    .line 277
    new-instance v6, Lr7/d;

    .line 278
    .line 279
    new-instance v7, Lr7/c;

    .line 280
    .line 281
    invoke-direct {v7, p2, v3}, Lr7/c;-><init>(Lr7/d;I)V

    .line 282
    .line 283
    .line 284
    invoke-direct {v6, v2, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 285
    .line 286
    .line 287
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move v3, v5

    .line 291
    goto :goto_4

    .line 292
    :cond_a
    move-object p2, v4

    .line 293
    goto :goto_5

    .line 294
    :cond_b
    sget-object p2, Lr7/a$c;->a:Lr7/a$c;

    .line 295
    .line 296
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result p2

    .line 300
    if-eqz p2, :cond_d

    .line 301
    .line 302
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 303
    .line 304
    .line 305
    move-result-object p2

    .line 306
    :goto_5
    const/4 v0, 0x2

    .line 307
    invoke-static {p2, v0}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    if-eqz p2, :cond_c

    .line 312
    .line 313
    check-cast p2, Lr7/d;

    .line 314
    .line 315
    iput-object p2, p0, Lq7/u;->c:Lr7/d;

    .line 316
    .line 317
    iget-object v0, p0, Lq7/u;->a:Lr7/d;

    .line 318
    .line 319
    invoke-interface {p1, v0}, Lq7/W;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    iput-object v0, p0, Lq7/u;->d:Lexpo/modules/kotlin/types/b;

    .line 324
    .line 325
    iget-object v1, p0, Lq7/u;->b:Lr7/d;

    .line 326
    .line 327
    invoke-interface {p1, v1}, Lq7/W;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    iput-object v1, p0, Lq7/u;->e:Lexpo/modules/kotlin/types/b;

    .line 332
    .line 333
    invoke-interface {p1, p2}, Lq7/W;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    iput-object p1, p0, Lq7/u;->f:Lexpo/modules/kotlin/types/b;

    .line 338
    .line 339
    invoke-interface {v0}, Lexpo/modules/kotlin/types/b;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    iput-object p2, p0, Lq7/u;->g:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 344
    .line 345
    invoke-interface {v1}, Lexpo/modules/kotlin/types/b;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    iput-object p2, p0, Lq7/u;->h:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 350
    .line 351
    invoke-interface {p1}, Lexpo/modules/kotlin/types/b;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    .line 352
    .line 353
    .line 354
    move-result-object p1

    .line 355
    iput-object p1, p0, Lq7/u;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 356
    .line 357
    return-void

    .line 358
    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 359
    .line 360
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    throw p0

    .line 364
    :cond_d
    new-instance p0, Ll8/k;

    .line 365
    .line 366
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 367
    .line 368
    .line 369
    throw p0

    .line 370
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 371
    .line 372
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    throw p0

    .line 376
    :cond_f
    new-instance p0, Ll8/k;

    .line 377
    .line 378
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 379
    .line 380
    .line 381
    throw p0

    .line 382
    :cond_10
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 383
    .line 384
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw p0

    .line 388
    :cond_11
    new-instance p0, Ll8/k;

    .line 389
    .line 390
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 391
    .line 392
    .line 393
    throw p0
.end method


# virtual methods
.method public b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 3

    .line 1
    sget-object v0, Lexpo/modules/kotlin/jni/ExpectedType;->c:Lexpo/modules/kotlin/jni/ExpectedType$a;

    .line 2
    .line 3
    iget-object v1, p0, Lq7/u;->g:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 4
    .line 5
    iget-object v2, p0, Lq7/u;->h:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 6
    .line 7
    iget-object p0, p0, Lq7/u;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 8
    .line 9
    filled-new-array {v1, v2, p0}, [Lexpo/modules/kotlin/jni/ExpectedType;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, p0}, Lexpo/modules/kotlin/jni/ExpectedType$a;->f([Lexpo/modules/kotlin/jni/ExpectedType;)Lexpo/modules/kotlin/jni/ExpectedType;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public bridge synthetic d(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lq7/u;->e(Ljava/lang/Object;LV6/d;Z)Lexpo/modules/kotlin/types/EitherOfThree;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public e(Ljava/lang/Object;LV6/d;Z)Lexpo/modules/kotlin/types/EitherOfThree;
    .locals 3

    .line 1
    const-string p3, "value"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p3, p0, Lq7/u;->a:Lr7/d;

    .line 7
    .line 8
    iget-object v0, p0, Lq7/u;->b:Lr7/d;

    .line 9
    .line 10
    iget-object v1, p0, Lq7/u;->c:Lr7/d;

    .line 11
    .line 12
    filled-new-array {p3, v0, v1}, [Lr7/d;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-static {p3}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    iget-object v0, p0, Lq7/u;->g:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 21
    .line 22
    iget-object v1, p0, Lq7/u;->d:Lexpo/modules/kotlin/types/b;

    .line 23
    .line 24
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lq7/u;->h:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 29
    .line 30
    iget-object v2, p0, Lq7/u;->e:Lexpo/modules/kotlin/types/b;

    .line 31
    .line 32
    invoke-static {v1, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, Lq7/u;->i:Lexpo/modules/kotlin/jni/ExpectedType;

    .line 37
    .line 38
    iget-object p0, p0, Lq7/u;->f:Lexpo/modules/kotlin/types/b;

    .line 39
    .line 40
    invoke-static {v2, p0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    filled-new-array {v0, v1, p0}, [Lkotlin/Pair;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p1, p2, p0, p3}, Lq7/x;->b(Ljava/lang/Object;LV6/d;Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance p2, Lexpo/modules/kotlin/types/EitherOfThree;

    .line 57
    .line 58
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->W0(Ljava/util/Collection;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-direct {p2, p1, p0, p3}, Lexpo/modules/kotlin/types/EitherOfThree;-><init>(Ljava/lang/Object;Ljava/util/List;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    return-object p2
.end method
