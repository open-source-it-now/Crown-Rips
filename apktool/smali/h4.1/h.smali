.class public final Lh4/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:[Ljava/lang/Float;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lh4/t;->values()[Lh4/t;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    array-length v0, v0

    .line 9
    new-array v0, v0, [Ljava/lang/Float;

    .line 10
    .line 11
    iput-object v0, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(ILandroid/content/Context;)Landroid/graphics/RectF;
    .locals 5

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_26

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne p1, v1, :cond_25

    .line 11
    .line 12
    sget-object p1, Lcom/facebook/react/modules/i18nmanager/a;->a:Lcom/facebook/react/modules/i18nmanager/a$a;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/facebook/react/modules/i18nmanager/a$a;->b()Lcom/facebook/react/modules/i18nmanager/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, p2}, Lcom/facebook/react/modules/i18nmanager/a;->d(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_12

    .line 23
    .line 24
    new-instance p1, Landroid/graphics/RectF;

    .line 25
    .line 26
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 27
    .line 28
    sget-object v1, Lh4/t;->n:Lh4/t;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    aget-object p2, p2, v1

    .line 35
    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    :goto_0
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 44
    .line 45
    sget-object v1, Lh4/t;->d:Lh4/t;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    aget-object p2, p2, v1

    .line 52
    .line 53
    if-eqz p2, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 57
    .line 58
    sget-object v1, Lh4/t;->o:Lh4/t;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    aget-object p2, p2, v1

    .line 65
    .line 66
    if-eqz p2, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 70
    .line 71
    sget-object v1, Lh4/t;->b:Lh4/t;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    aget-object p2, p2, v1

    .line 78
    .line 79
    if-eqz p2, :cond_3

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    move p2, v0

    .line 83
    :goto_1
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 84
    .line 85
    sget-object v2, Lh4/t;->q:Lh4/t;

    .line 86
    .line 87
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    aget-object v1, v1, v2

    .line 92
    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    goto :goto_3

    .line 100
    :cond_4
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 101
    .line 102
    sget-object v2, Lh4/t;->e:Lh4/t;

    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    aget-object v1, v1, v2

    .line 109
    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_5
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 114
    .line 115
    sget-object v2, Lh4/t;->s:Lh4/t;

    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    aget-object v1, v1, v2

    .line 122
    .line 123
    if-eqz v1, :cond_6

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 127
    .line 128
    sget-object v2, Lh4/t;->p:Lh4/t;

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    aget-object v1, v1, v2

    .line 135
    .line 136
    if-eqz v1, :cond_7

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_7
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 140
    .line 141
    sget-object v2, Lh4/t;->b:Lh4/t;

    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    aget-object v1, v1, v2

    .line 148
    .line 149
    if-eqz v1, :cond_8

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_8
    move v1, v0

    .line 153
    :goto_3
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 154
    .line 155
    sget-object v3, Lh4/t;->i:Lh4/t;

    .line 156
    .line 157
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    aget-object v2, v2, v3

    .line 162
    .line 163
    if-eqz v2, :cond_9

    .line 164
    .line 165
    :goto_4
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    goto :goto_5

    .line 170
    :cond_9
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 171
    .line 172
    sget-object v3, Lh4/t;->c:Lh4/t;

    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    aget-object v2, v2, v3

    .line 179
    .line 180
    if-eqz v2, :cond_a

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_a
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 184
    .line 185
    sget-object v3, Lh4/t;->o:Lh4/t;

    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    aget-object v2, v2, v3

    .line 192
    .line 193
    if-eqz v2, :cond_b

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :cond_b
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 197
    .line 198
    sget-object v3, Lh4/t;->b:Lh4/t;

    .line 199
    .line 200
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    aget-object v2, v2, v3

    .line 205
    .line 206
    if-eqz v2, :cond_c

    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_c
    move v2, v0

    .line 210
    :goto_5
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 211
    .line 212
    sget-object v4, Lh4/t;->r:Lh4/t;

    .line 213
    .line 214
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    aget-object v3, v3, v4

    .line 219
    .line 220
    if-eqz v3, :cond_d

    .line 221
    .line 222
    :goto_6
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    goto :goto_7

    .line 227
    :cond_d
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 228
    .line 229
    sget-object v4, Lh4/t;->f:Lh4/t;

    .line 230
    .line 231
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    aget-object v3, v3, v4

    .line 236
    .line 237
    if-eqz v3, :cond_e

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_e
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 241
    .line 242
    sget-object v4, Lh4/t;->s:Lh4/t;

    .line 243
    .line 244
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 245
    .line 246
    .line 247
    move-result v4

    .line 248
    aget-object v3, v3, v4

    .line 249
    .line 250
    if-eqz v3, :cond_f

    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_f
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 254
    .line 255
    sget-object v4, Lh4/t;->p:Lh4/t;

    .line 256
    .line 257
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    aget-object v3, v3, v4

    .line 262
    .line 263
    if-eqz v3, :cond_10

    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_10
    iget-object p0, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 267
    .line 268
    sget-object v3, Lh4/t;->b:Lh4/t;

    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    aget-object p0, p0, v3

    .line 275
    .line 276
    if-eqz p0, :cond_11

    .line 277
    .line 278
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    :cond_11
    :goto_7
    invoke-direct {p1, p2, v1, v2, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 283
    .line 284
    .line 285
    return-object p1

    .line 286
    :cond_12
    new-instance p1, Landroid/graphics/RectF;

    .line 287
    .line 288
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 289
    .line 290
    sget-object v1, Lh4/t;->n:Lh4/t;

    .line 291
    .line 292
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    aget-object p2, p2, v1

    .line 297
    .line 298
    if-eqz p2, :cond_13

    .line 299
    .line 300
    :goto_8
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 301
    .line 302
    .line 303
    move-result p2

    .line 304
    goto :goto_9

    .line 305
    :cond_13
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 306
    .line 307
    sget-object v1, Lh4/t;->c:Lh4/t;

    .line 308
    .line 309
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    aget-object p2, p2, v1

    .line 314
    .line 315
    if-eqz p2, :cond_14

    .line 316
    .line 317
    goto :goto_8

    .line 318
    :cond_14
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 319
    .line 320
    sget-object v1, Lh4/t;->o:Lh4/t;

    .line 321
    .line 322
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    aget-object p2, p2, v1

    .line 327
    .line 328
    if-eqz p2, :cond_15

    .line 329
    .line 330
    goto :goto_8

    .line 331
    :cond_15
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 332
    .line 333
    sget-object v1, Lh4/t;->b:Lh4/t;

    .line 334
    .line 335
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    aget-object p2, p2, v1

    .line 340
    .line 341
    if-eqz p2, :cond_16

    .line 342
    .line 343
    goto :goto_8

    .line 344
    :cond_16
    move p2, v0

    .line 345
    :goto_9
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 346
    .line 347
    sget-object v2, Lh4/t;->q:Lh4/t;

    .line 348
    .line 349
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    aget-object v1, v1, v2

    .line 354
    .line 355
    if-eqz v1, :cond_17

    .line 356
    .line 357
    :goto_a
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 358
    .line 359
    .line 360
    move-result v1

    .line 361
    goto :goto_b

    .line 362
    :cond_17
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 363
    .line 364
    sget-object v2, Lh4/t;->e:Lh4/t;

    .line 365
    .line 366
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 367
    .line 368
    .line 369
    move-result v2

    .line 370
    aget-object v1, v1, v2

    .line 371
    .line 372
    if-eqz v1, :cond_18

    .line 373
    .line 374
    goto :goto_a

    .line 375
    :cond_18
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 376
    .line 377
    sget-object v2, Lh4/t;->s:Lh4/t;

    .line 378
    .line 379
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    aget-object v1, v1, v2

    .line 384
    .line 385
    if-eqz v1, :cond_19

    .line 386
    .line 387
    goto :goto_a

    .line 388
    :cond_19
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 389
    .line 390
    sget-object v2, Lh4/t;->p:Lh4/t;

    .line 391
    .line 392
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    aget-object v1, v1, v2

    .line 397
    .line 398
    if-eqz v1, :cond_1a

    .line 399
    .line 400
    goto :goto_a

    .line 401
    :cond_1a
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 402
    .line 403
    sget-object v2, Lh4/t;->b:Lh4/t;

    .line 404
    .line 405
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 406
    .line 407
    .line 408
    move-result v2

    .line 409
    aget-object v1, v1, v2

    .line 410
    .line 411
    if-eqz v1, :cond_1b

    .line 412
    .line 413
    goto :goto_a

    .line 414
    :cond_1b
    move v1, v0

    .line 415
    :goto_b
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 416
    .line 417
    sget-object v3, Lh4/t;->i:Lh4/t;

    .line 418
    .line 419
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    aget-object v2, v2, v3

    .line 424
    .line 425
    if-eqz v2, :cond_1c

    .line 426
    .line 427
    :goto_c
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    goto :goto_d

    .line 432
    :cond_1c
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 433
    .line 434
    sget-object v3, Lh4/t;->d:Lh4/t;

    .line 435
    .line 436
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 437
    .line 438
    .line 439
    move-result v3

    .line 440
    aget-object v2, v2, v3

    .line 441
    .line 442
    if-eqz v2, :cond_1d

    .line 443
    .line 444
    goto :goto_c

    .line 445
    :cond_1d
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 446
    .line 447
    sget-object v3, Lh4/t;->o:Lh4/t;

    .line 448
    .line 449
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    aget-object v2, v2, v3

    .line 454
    .line 455
    if-eqz v2, :cond_1e

    .line 456
    .line 457
    goto :goto_c

    .line 458
    :cond_1e
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 459
    .line 460
    sget-object v3, Lh4/t;->b:Lh4/t;

    .line 461
    .line 462
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 463
    .line 464
    .line 465
    move-result v3

    .line 466
    aget-object v2, v2, v3

    .line 467
    .line 468
    if-eqz v2, :cond_1f

    .line 469
    .line 470
    goto :goto_c

    .line 471
    :cond_1f
    move v2, v0

    .line 472
    :goto_d
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 473
    .line 474
    sget-object v4, Lh4/t;->r:Lh4/t;

    .line 475
    .line 476
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    aget-object v3, v3, v4

    .line 481
    .line 482
    if-eqz v3, :cond_20

    .line 483
    .line 484
    :goto_e
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    goto :goto_f

    .line 489
    :cond_20
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 490
    .line 491
    sget-object v4, Lh4/t;->f:Lh4/t;

    .line 492
    .line 493
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 494
    .line 495
    .line 496
    move-result v4

    .line 497
    aget-object v3, v3, v4

    .line 498
    .line 499
    if-eqz v3, :cond_21

    .line 500
    .line 501
    goto :goto_e

    .line 502
    :cond_21
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 503
    .line 504
    sget-object v4, Lh4/t;->s:Lh4/t;

    .line 505
    .line 506
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 507
    .line 508
    .line 509
    move-result v4

    .line 510
    aget-object v3, v3, v4

    .line 511
    .line 512
    if-eqz v3, :cond_22

    .line 513
    .line 514
    goto :goto_e

    .line 515
    :cond_22
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 516
    .line 517
    sget-object v4, Lh4/t;->p:Lh4/t;

    .line 518
    .line 519
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 520
    .line 521
    .line 522
    move-result v4

    .line 523
    aget-object v3, v3, v4

    .line 524
    .line 525
    if-eqz v3, :cond_23

    .line 526
    .line 527
    goto :goto_e

    .line 528
    :cond_23
    iget-object p0, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 529
    .line 530
    sget-object v3, Lh4/t;->b:Lh4/t;

    .line 531
    .line 532
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    aget-object p0, p0, v3

    .line 537
    .line 538
    if-eqz p0, :cond_24

    .line 539
    .line 540
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 541
    .line 542
    .line 543
    move-result v0

    .line 544
    :cond_24
    :goto_f
    invoke-direct {p1, p2, v1, v2, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 545
    .line 546
    .line 547
    return-object p1

    .line 548
    :cond_25
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 549
    .line 550
    const-string p1, "Expected resolved layout direction"

    .line 551
    .line 552
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    throw p0

    .line 556
    :cond_26
    new-instance p1, Landroid/graphics/RectF;

    .line 557
    .line 558
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 559
    .line 560
    sget-object v1, Lh4/t;->i:Lh4/t;

    .line 561
    .line 562
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    aget-object p2, p2, v1

    .line 567
    .line 568
    if-eqz p2, :cond_27

    .line 569
    .line 570
    :goto_10
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 571
    .line 572
    .line 573
    move-result p2

    .line 574
    goto :goto_11

    .line 575
    :cond_27
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 576
    .line 577
    sget-object v1, Lh4/t;->c:Lh4/t;

    .line 578
    .line 579
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 580
    .line 581
    .line 582
    move-result v1

    .line 583
    aget-object p2, p2, v1

    .line 584
    .line 585
    if-eqz p2, :cond_28

    .line 586
    .line 587
    goto :goto_10

    .line 588
    :cond_28
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 589
    .line 590
    sget-object v1, Lh4/t;->o:Lh4/t;

    .line 591
    .line 592
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 593
    .line 594
    .line 595
    move-result v1

    .line 596
    aget-object p2, p2, v1

    .line 597
    .line 598
    if-eqz p2, :cond_29

    .line 599
    .line 600
    goto :goto_10

    .line 601
    :cond_29
    iget-object p2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 602
    .line 603
    sget-object v1, Lh4/t;->b:Lh4/t;

    .line 604
    .line 605
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 606
    .line 607
    .line 608
    move-result v1

    .line 609
    aget-object p2, p2, v1

    .line 610
    .line 611
    if-eqz p2, :cond_2a

    .line 612
    .line 613
    goto :goto_10

    .line 614
    :cond_2a
    move p2, v0

    .line 615
    :goto_11
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 616
    .line 617
    sget-object v2, Lh4/t;->q:Lh4/t;

    .line 618
    .line 619
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 620
    .line 621
    .line 622
    move-result v2

    .line 623
    aget-object v1, v1, v2

    .line 624
    .line 625
    if-eqz v1, :cond_2b

    .line 626
    .line 627
    :goto_12
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 628
    .line 629
    .line 630
    move-result v1

    .line 631
    goto :goto_13

    .line 632
    :cond_2b
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 633
    .line 634
    sget-object v2, Lh4/t;->e:Lh4/t;

    .line 635
    .line 636
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 637
    .line 638
    .line 639
    move-result v2

    .line 640
    aget-object v1, v1, v2

    .line 641
    .line 642
    if-eqz v1, :cond_2c

    .line 643
    .line 644
    goto :goto_12

    .line 645
    :cond_2c
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 646
    .line 647
    sget-object v2, Lh4/t;->s:Lh4/t;

    .line 648
    .line 649
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 650
    .line 651
    .line 652
    move-result v2

    .line 653
    aget-object v1, v1, v2

    .line 654
    .line 655
    if-eqz v1, :cond_2d

    .line 656
    .line 657
    goto :goto_12

    .line 658
    :cond_2d
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 659
    .line 660
    sget-object v2, Lh4/t;->p:Lh4/t;

    .line 661
    .line 662
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 663
    .line 664
    .line 665
    move-result v2

    .line 666
    aget-object v1, v1, v2

    .line 667
    .line 668
    if-eqz v1, :cond_2e

    .line 669
    .line 670
    goto :goto_12

    .line 671
    :cond_2e
    iget-object v1, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 672
    .line 673
    sget-object v2, Lh4/t;->b:Lh4/t;

    .line 674
    .line 675
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 676
    .line 677
    .line 678
    move-result v2

    .line 679
    aget-object v1, v1, v2

    .line 680
    .line 681
    if-eqz v1, :cond_2f

    .line 682
    .line 683
    goto :goto_12

    .line 684
    :cond_2f
    move v1, v0

    .line 685
    :goto_13
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 686
    .line 687
    sget-object v3, Lh4/t;->n:Lh4/t;

    .line 688
    .line 689
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 690
    .line 691
    .line 692
    move-result v3

    .line 693
    aget-object v2, v2, v3

    .line 694
    .line 695
    if-eqz v2, :cond_30

    .line 696
    .line 697
    :goto_14
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 698
    .line 699
    .line 700
    move-result v2

    .line 701
    goto :goto_15

    .line 702
    :cond_30
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 703
    .line 704
    sget-object v3, Lh4/t;->d:Lh4/t;

    .line 705
    .line 706
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 707
    .line 708
    .line 709
    move-result v3

    .line 710
    aget-object v2, v2, v3

    .line 711
    .line 712
    if-eqz v2, :cond_31

    .line 713
    .line 714
    goto :goto_14

    .line 715
    :cond_31
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 716
    .line 717
    sget-object v3, Lh4/t;->o:Lh4/t;

    .line 718
    .line 719
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 720
    .line 721
    .line 722
    move-result v3

    .line 723
    aget-object v2, v2, v3

    .line 724
    .line 725
    if-eqz v2, :cond_32

    .line 726
    .line 727
    goto :goto_14

    .line 728
    :cond_32
    iget-object v2, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 729
    .line 730
    sget-object v3, Lh4/t;->b:Lh4/t;

    .line 731
    .line 732
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 733
    .line 734
    .line 735
    move-result v3

    .line 736
    aget-object v2, v2, v3

    .line 737
    .line 738
    if-eqz v2, :cond_33

    .line 739
    .line 740
    goto :goto_14

    .line 741
    :cond_33
    move v2, v0

    .line 742
    :goto_15
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 743
    .line 744
    sget-object v4, Lh4/t;->r:Lh4/t;

    .line 745
    .line 746
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 747
    .line 748
    .line 749
    move-result v4

    .line 750
    aget-object v3, v3, v4

    .line 751
    .line 752
    if-eqz v3, :cond_34

    .line 753
    .line 754
    :goto_16
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 755
    .line 756
    .line 757
    move-result v0

    .line 758
    goto :goto_17

    .line 759
    :cond_34
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 760
    .line 761
    sget-object v4, Lh4/t;->f:Lh4/t;

    .line 762
    .line 763
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 764
    .line 765
    .line 766
    move-result v4

    .line 767
    aget-object v3, v3, v4

    .line 768
    .line 769
    if-eqz v3, :cond_35

    .line 770
    .line 771
    goto :goto_16

    .line 772
    :cond_35
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 773
    .line 774
    sget-object v4, Lh4/t;->s:Lh4/t;

    .line 775
    .line 776
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 777
    .line 778
    .line 779
    move-result v4

    .line 780
    aget-object v3, v3, v4

    .line 781
    .line 782
    if-eqz v3, :cond_36

    .line 783
    .line 784
    goto :goto_16

    .line 785
    :cond_36
    iget-object v3, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 786
    .line 787
    sget-object v4, Lh4/t;->p:Lh4/t;

    .line 788
    .line 789
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 790
    .line 791
    .line 792
    move-result v4

    .line 793
    aget-object v3, v3, v4

    .line 794
    .line 795
    if-eqz v3, :cond_37

    .line 796
    .line 797
    goto :goto_16

    .line 798
    :cond_37
    iget-object p0, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 799
    .line 800
    sget-object v3, Lh4/t;->b:Lh4/t;

    .line 801
    .line 802
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 803
    .line 804
    .line 805
    move-result v3

    .line 806
    aget-object p0, p0, v3

    .line 807
    .line 808
    if-eqz p0, :cond_38

    .line 809
    .line 810
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 811
    .line 812
    .line 813
    move-result v0

    .line 814
    :cond_38
    :goto_17
    invoke-direct {p1, p2, v1, v2, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 815
    .line 816
    .line 817
    return-object p1
.end method

.method public final b(Lh4/t;Ljava/lang/Float;)V
    .locals 1

    .line 1
    const-string v0, "edge"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lh4/h;->a:[Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aput-object p2, p0, p1

    .line 13
    .line 14
    return-void
.end method
