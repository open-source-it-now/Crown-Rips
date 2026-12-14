.class final LM6/f$b;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/f;->a(LO6/g;LO6/g;Lkotlin/jvm/functions/Function2;ILo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:LO6/g;

.field final synthetic d:LO6/g;

.field final synthetic e:I

.field final synthetic f:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(LO6/g;LO6/g;ILkotlin/jvm/functions/Function2;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/f$b;->c:LO6/g;

    .line 2
    .line 3
    iput-object p2, p0, LM6/f$b;->d:LO6/g;

    .line 4
    .line 5
    iput p3, p0, LM6/f$b;->e:I

    .line 6
    .line 7
    iput-object p4, p0, LM6/f$b;->f:Lkotlin/jvm/functions/Function2;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final synthetic a(LY9/h;LP9/O;Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LM6/f$b;->j(LY9/h;LP9/O;Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j(LY9/h;LP9/O;Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;Lo8/c;)Ljava/lang/Object;
    .locals 15

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    instance-of v1, v0, LM6/f$b$a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LM6/f$b$a;

    .line 9
    .line 10
    iget v2, v1, LM6/f$b$a;->o:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, LM6/f$b$a;->o:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, LM6/f$b$a;

    .line 23
    .line 24
    invoke-direct {v1, v0}, LM6/f$b$a;-><init>(Lo8/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v1, LM6/f$b$a;->n:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget v3, v1, LM6/f$b$a;->o:I

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    const/4 v5, 0x2

    .line 37
    const/4 v6, 0x0

    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    if-eq v3, v4, :cond_2

    .line 41
    .line 42
    if-ne v3, v5, :cond_1

    .line 43
    .line 44
    iget-object v3, v1, LM6/f$b$a;->i:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v3, Ljava/lang/String;

    .line 47
    .line 48
    iget-object v7, v1, LM6/f$b$a;->f:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v7, LO6/g;

    .line 51
    .line 52
    iget-object v8, v1, LM6/f$b$a;->e:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v8, Ljava/util/Iterator;

    .line 55
    .line 56
    iget-object v9, v1, LM6/f$b$a;->d:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v9, LO6/g;

    .line 59
    .line 60
    iget-object v10, v1, LM6/f$b$a;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v10, Lkotlin/jvm/functions/Function2;

    .line 63
    .line 64
    iget-object v11, v1, LM6/f$b$a;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v11, LP9/O;

    .line 67
    .line 68
    iget-object v12, v1, LM6/f$b$a;->a:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v12, LY9/h;

    .line 71
    .line 72
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 80
    .line 81
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :cond_2
    iget-object v3, v1, LM6/f$b$a;->e:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v3, Ljava/util/Iterator;

    .line 88
    .line 89
    iget-object v7, v1, LM6/f$b$a;->d:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v7, LO6/g;

    .line 92
    .line 93
    iget-object v8, v1, LM6/f$b$a;->c:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v8, Lkotlin/jvm/functions/Function2;

    .line 96
    .line 97
    iget-object v9, v1, LM6/f$b$a;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v9, LP9/O;

    .line 100
    .line 101
    iget-object v10, v1, LM6/f$b$a;->a:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v10, LY9/h;

    .line 104
    .line 105
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :cond_3
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-interface/range {p3 .. p3}, LO6/g;->J()Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    move-object/from16 v3, p2

    .line 122
    .line 123
    move-object/from16 v7, p4

    .line 124
    .line 125
    move-object v9, v0

    .line 126
    move-object v8, v1

    .line 127
    move-object v0, p0

    .line 128
    move-object/from16 v1, p1

    .line 129
    .line 130
    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    if-eqz v10, :cond_b

    .line 135
    .line 136
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v10

    .line 140
    check-cast v10, LO6/g;

    .line 141
    .line 142
    invoke-interface {v10}, LO6/g;->getFileName()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    if-eqz v11, :cond_a

    .line 147
    .line 148
    invoke-interface {v10}, LO6/g;->isDirectory()Z

    .line 149
    .line 150
    .line 151
    move-result v12

    .line 152
    if-eqz v12, :cond_6

    .line 153
    .line 154
    invoke-interface {v7, v11}, LO6/g;->G(Ljava/lang/String;)LO6/g;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    if-eqz v12, :cond_5

    .line 159
    .line 160
    iput-object v0, v8, LM6/f$b$a;->a:Ljava/lang/Object;

    .line 161
    .line 162
    iput-object v1, v8, LM6/f$b$a;->b:Ljava/lang/Object;

    .line 163
    .line 164
    iput-object v3, v8, LM6/f$b$a;->c:Ljava/lang/Object;

    .line 165
    .line 166
    iput-object v7, v8, LM6/f$b$a;->d:Ljava/lang/Object;

    .line 167
    .line 168
    iput-object v9, v8, LM6/f$b$a;->e:Ljava/lang/Object;

    .line 169
    .line 170
    iput-object v6, v8, LM6/f$b$a;->f:Ljava/lang/Object;

    .line 171
    .line 172
    iput-object v6, v8, LM6/f$b$a;->i:Ljava/lang/Object;

    .line 173
    .line 174
    iput v4, v8, LM6/f$b$a;->o:I

    .line 175
    .line 176
    move-object p0, v0

    .line 177
    move-object/from16 p1, v1

    .line 178
    .line 179
    move-object/from16 p2, v3

    .line 180
    .line 181
    move-object/from16 p5, v8

    .line 182
    .line 183
    move-object/from16 p3, v10

    .line 184
    .line 185
    move-object/from16 p4, v12

    .line 186
    .line 187
    invoke-static/range {p0 .. p5}, LM6/f$b;->j(LY9/h;LP9/O;Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;Lo8/c;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    move-object v12, p0

    .line 192
    move-object/from16 v3, p1

    .line 193
    .line 194
    move-object/from16 v10, p2

    .line 195
    .line 196
    move-object/from16 v1, p5

    .line 197
    .line 198
    if-ne v0, v2, :cond_4

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_4
    move-object v8, v9

    .line 202
    move-object v9, v3

    .line 203
    move-object v3, v8

    .line 204
    move-object v8, v10

    .line 205
    move-object v10, v12

    .line 206
    :goto_2
    move-object v0, v8

    .line 207
    move-object v8, v1

    .line 208
    move-object v1, v9

    .line 209
    move-object v9, v3

    .line 210
    move-object v3, v0

    .line 211
    move-object v0, v10

    .line 212
    goto :goto_1

    .line 213
    :cond_5
    new-instance v0, Ld7/g;

    .line 214
    .line 215
    new-instance v1, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    const-string v2, "Failed to create directory: "

    .line 221
    .line 222
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-direct {v0, v1, v6, v5, v6}, Ld7/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    :cond_6
    move-object v12, v0

    .line 237
    move-object v0, v10

    .line 238
    move-object v10, v3

    .line 239
    move-object v3, v1

    .line 240
    move-object v1, v8

    .line 241
    iput-object v12, v1, LM6/f$b$a;->a:Ljava/lang/Object;

    .line 242
    .line 243
    iput-object v3, v1, LM6/f$b$a;->b:Ljava/lang/Object;

    .line 244
    .line 245
    iput-object v10, v1, LM6/f$b$a;->c:Ljava/lang/Object;

    .line 246
    .line 247
    iput-object v7, v1, LM6/f$b$a;->d:Ljava/lang/Object;

    .line 248
    .line 249
    iput-object v9, v1, LM6/f$b$a;->e:Ljava/lang/Object;

    .line 250
    .line 251
    iput-object v0, v1, LM6/f$b$a;->f:Ljava/lang/Object;

    .line 252
    .line 253
    iput-object v11, v1, LM6/f$b$a;->i:Ljava/lang/Object;

    .line 254
    .line 255
    iput v5, v1, LM6/f$b$a;->o:I

    .line 256
    .line 257
    invoke-interface {v12, v1}, LY9/h;->d(Lo8/c;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    if-ne v8, v2, :cond_7

    .line 262
    .line 263
    :goto_3
    return-object v2

    .line 264
    :cond_7
    move-object v8, v11

    .line 265
    move-object v11, v3

    .line 266
    move-object v3, v8

    .line 267
    move-object v8, v9

    .line 268
    move-object v9, v7

    .line 269
    move-object v7, v0

    .line 270
    :goto_4
    :try_start_0
    invoke-interface {v7}, LO6/g;->getType()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    if-nez v0, :cond_8

    .line 275
    .line 276
    const-string v0, "*/*"

    .line 277
    .line 278
    goto :goto_5

    .line 279
    :catchall_0
    move-exception v0

    .line 280
    goto :goto_6

    .line 281
    :cond_8
    :goto_5
    invoke-interface {v9, v0, v3}, LO6/g;->L(Ljava/lang/String;Ljava/lang/String;)LO6/g;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    if-eqz v0, :cond_9

    .line 286
    .line 287
    invoke-static {}, LP9/f0;->b()LP9/K;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    new-instance v13, LM6/f$b$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 292
    .line 293
    const/4 v14, 0x0

    .line 294
    move-object/from16 p3, v0

    .line 295
    .line 296
    move-object/from16 p2, v7

    .line 297
    .line 298
    move-object/from16 p1, v10

    .line 299
    .line 300
    move-object/from16 p4, v12

    .line 301
    .line 302
    move-object p0, v13

    .line 303
    move-object/from16 p5, v14

    .line 304
    .line 305
    :try_start_1
    invoke-direct/range {p0 .. p5}, LM6/f$b$b;-><init>(Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;LY9/h;Lo8/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 306
    .line 307
    .line 308
    move-object v0, p0

    .line 309
    const/4 v7, 0x2

    .line 310
    const/4 v13, 0x0

    .line 311
    const/4 v14, 0x0

    .line 312
    move-object/from16 p3, v0

    .line 313
    .line 314
    move-object/from16 p1, v3

    .line 315
    .line 316
    move/from16 p4, v7

    .line 317
    .line 318
    move-object p0, v11

    .line 319
    move-object/from16 p5, v13

    .line 320
    .line 321
    move-object/from16 p2, v14

    .line 322
    .line 323
    :try_start_2
    invoke-static/range {p0 .. p5}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 324
    .line 325
    .line 326
    move-object v7, v9

    .line 327
    move-object v3, v10

    .line 328
    move-object v0, v12

    .line 329
    move-object v9, v8

    .line 330
    move-object v8, v1

    .line 331
    move-object v1, v11

    .line 332
    goto/16 :goto_1

    .line 333
    .line 334
    :catchall_1
    move-exception v0

    .line 335
    move-object/from16 v12, p4

    .line 336
    .line 337
    goto :goto_6

    .line 338
    :cond_9
    new-instance v0, Ld7/g;

    .line 339
    .line 340
    new-instance v1, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 343
    .line 344
    .line 345
    const-string v2, "Failed to create file: "

    .line 346
    .line 347
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-direct {v0, v1, v6, v5, v6}, Ld7/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 358
    .line 359
    .line 360
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 361
    :goto_6
    invoke-interface {v12}, LY9/h;->release()V

    .line 362
    .line 363
    .line 364
    throw v0

    .line 365
    :cond_a
    new-instance v0, Ld7/f;

    .line 366
    .line 367
    const-string v1, "Child has no file name"

    .line 368
    .line 369
    invoke-direct {v0, v1, v6, v5, v6}, Ld7/f;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 370
    .line 371
    .line 372
    throw v0

    .line 373
    :cond_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 374
    .line 375
    return-object v0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 6

    .line 1
    new-instance v0, LM6/f$b;

    .line 2
    .line 3
    iget-object v1, p0, LM6/f$b;->c:LO6/g;

    .line 4
    .line 5
    iget-object v2, p0, LM6/f$b;->d:LO6/g;

    .line 6
    .line 7
    iget v3, p0, LM6/f$b;->e:I

    .line 8
    .line 9
    iget-object v4, p0, LM6/f$b;->f:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LM6/f$b;-><init>(LO6/g;LO6/g;ILkotlin/jvm/functions/Function2;Lo8/c;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LM6/f$b;->b:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/f$b;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LM6/f$b;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LM6/f$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LM6/f$b;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM6/f$b;->a:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LM6/f$b;->b:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    check-cast v4, LP9/O;

    .line 31
    .line 32
    iget-object p1, p0, LM6/f$b;->c:LO6/g;

    .line 33
    .line 34
    invoke-interface {p1}, LO6/g;->isDirectory()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_4

    .line 39
    .line 40
    iget-object p1, p0, LM6/f$b;->d:LO6/g;

    .line 41
    .line 42
    invoke-interface {p1}, LO6/g;->isDirectory()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    iget p1, p0, LM6/f$b;->e:I

    .line 49
    .line 50
    const/4 v1, 0x2

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-static {p1, v5, v1, v3}, LY9/l;->b(IIILjava/lang/Object;)LY9/h;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    iget-object v5, p0, LM6/f$b;->f:Lkotlin/jvm/functions/Function2;

    .line 58
    .line 59
    iget-object v6, p0, LM6/f$b;->c:LO6/g;

    .line 60
    .line 61
    iget-object v7, p0, LM6/f$b;->d:LO6/g;

    .line 62
    .line 63
    iput v2, p0, LM6/f$b;->a:I

    .line 64
    .line 65
    move-object v8, p0

    .line 66
    invoke-static/range {v3 .. v8}, LM6/f$b;->j(LY9/h;LP9/O;Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;Lo8/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-ne p0, v0, :cond_2

    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 77
    .line 78
    const-string p1, "Dest must be directory"

    .line 79
    .line 80
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 85
    .line 86
    const-string p1, "Source must be directory"

    .line 87
    .line 88
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p0
.end method
