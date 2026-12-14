.class public final Lexpo/modules/webbrowser/OpenBrowserOptions$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/webbrowser/OpenBrowserOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/webbrowser/OpenBrowserOptions$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 25

    .line 1
    new-instance v6, Lexpo/modules/webbrowser/OpenBrowserOptions$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/webbrowser/OpenBrowserOptions$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/webbrowser/OpenBrowserOptions$a;->a:Lexpo/modules/webbrowser/OpenBrowserOptions$a;

    .line 7
    .line 8
    new-instance v10, Lh8/k;

    .line 9
    .line 10
    new-instance v0, Lh8/h;

    .line 11
    .line 12
    const-class v1, Lq7/O;

    .line 13
    .line 14
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {v0, v1, v2}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    filled-new-array {v0}, [Lh8/h;

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    new-instance v0, Lh8/m;

    .line 26
    .line 27
    sget-object v2, Lh8/v;->a:Lh8/v;

    .line 28
    .line 29
    new-instance v1, Lh8/h;

    .line 30
    .line 31
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const-class v12, Lk7/a;

    .line 36
    .line 37
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    filled-new-array {v1}, [Lh8/h;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Lh8/u;->c:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "toolbarColor"

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 53
    .line 54
    .line 55
    move-object v13, v0

    .line 56
    new-instance v0, Lh8/m;

    .line 57
    .line 58
    new-instance v1, Lh8/h;

    .line 59
    .line 60
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 65
    .line 66
    .line 67
    filled-new-array {v1}, [Lh8/h;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const-string v1, "secondaryToolbarColor"

    .line 72
    .line 73
    const/4 v5, 0x1

    .line 74
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 75
    .line 76
    .line 77
    move-object v14, v13

    .line 78
    move-object v13, v0

    .line 79
    new-instance v0, Lh8/m;

    .line 80
    .line 81
    new-instance v1, Lh8/h;

    .line 82
    .line 83
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 88
    .line 89
    .line 90
    filled-new-array {v1}, [Lh8/h;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    sget-object v4, Lh8/u;->m:Lh8/p$a;

    .line 95
    .line 96
    const-string v1, "browserPackage"

    .line 97
    .line 98
    const/4 v5, 0x2

    .line 99
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 100
    .line 101
    .line 102
    move-object v15, v14

    .line 103
    move-object v14, v0

    .line 104
    new-instance v0, Lh8/m;

    .line 105
    .line 106
    new-instance v1, Lh8/h;

    .line 107
    .line 108
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 113
    .line 114
    .line 115
    filled-new-array {v1}, [Lh8/h;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    sget-object v4, Lh8/u;->n:Lh8/p$a;

    .line 120
    .line 121
    const-string v1, "showTitle"

    .line 122
    .line 123
    const/4 v5, 0x3

    .line 124
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 125
    .line 126
    .line 127
    move-object/from16 v16, v15

    .line 128
    .line 129
    move-object v15, v0

    .line 130
    new-instance v0, Lh8/m;

    .line 131
    .line 132
    new-instance v1, Lh8/h;

    .line 133
    .line 134
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 139
    .line 140
    .line 141
    filled-new-array {v1}, [Lh8/h;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    const-string v1, "enableDefaultShareMenuItem"

    .line 146
    .line 147
    const/4 v5, 0x4

    .line 148
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 149
    .line 150
    .line 151
    move-object/from16 v17, v16

    .line 152
    .line 153
    move-object/from16 v16, v0

    .line 154
    .line 155
    new-instance v0, Lh8/m;

    .line 156
    .line 157
    new-instance v1, Lh8/h;

    .line 158
    .line 159
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 164
    .line 165
    .line 166
    filled-new-array {v1}, [Lh8/h;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    const-string v1, "enableBarCollapsing"

    .line 171
    .line 172
    const/4 v5, 0x5

    .line 173
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 174
    .line 175
    .line 176
    move-object/from16 v18, v17

    .line 177
    .line 178
    move-object/from16 v17, v0

    .line 179
    .line 180
    new-instance v0, Lh8/m;

    .line 181
    .line 182
    new-instance v1, Lh8/h;

    .line 183
    .line 184
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 189
    .line 190
    .line 191
    filled-new-array {v1}, [Lh8/h;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    const-string v1, "showInRecents"

    .line 196
    .line 197
    const/4 v5, 0x6

    .line 198
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 199
    .line 200
    .line 201
    move-object/from16 v19, v18

    .line 202
    .line 203
    move-object/from16 v18, v0

    .line 204
    .line 205
    new-instance v0, Lh8/m;

    .line 206
    .line 207
    new-instance v1, Lh8/h;

    .line 208
    .line 209
    const-string v3, "key"

    .line 210
    .line 211
    const-string v5, "createTask"

    .line 212
    .line 213
    invoke-static {v3, v5}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    filled-new-array {v3}, [Lkotlin/Pair;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-static {v3}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 226
    .line 227
    .line 228
    filled-new-array {v1}, [Lh8/h;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    const-string v1, "shouldCreateTask"

    .line 233
    .line 234
    const/4 v5, 0x7

    .line 235
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 236
    .line 237
    .line 238
    move-object/from16 v20, v19

    .line 239
    .line 240
    move-object/from16 v19, v0

    .line 241
    .line 242
    new-instance v0, Lh8/m;

    .line 243
    .line 244
    new-instance v1, Lh8/h;

    .line 245
    .line 246
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 251
    .line 252
    .line 253
    filled-new-array {v1}, [Lh8/h;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    const-string v1, "useProxyActivity"

    .line 258
    .line 259
    const/16 v5, 0x8

    .line 260
    .line 261
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 262
    .line 263
    .line 264
    move-object/from16 v12, v20

    .line 265
    .line 266
    move-object/from16 v20, v0

    .line 267
    .line 268
    filled-new-array/range {v12 .. v20}, [Lh8/m;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    new-instance v12, Lh8/j;

    .line 273
    .line 274
    const-string v0, "component1"

    .line 275
    .line 276
    invoke-direct {v12, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 277
    .line 278
    .line 279
    new-instance v13, Lh8/j;

    .line 280
    .line 281
    const-string v0, "component2"

    .line 282
    .line 283
    invoke-direct {v13, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 284
    .line 285
    .line 286
    new-instance v14, Lh8/j;

    .line 287
    .line 288
    const-string v0, "component3"

    .line 289
    .line 290
    invoke-direct {v14, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 291
    .line 292
    .line 293
    new-instance v15, Lh8/j;

    .line 294
    .line 295
    const-string v0, "component4"

    .line 296
    .line 297
    invoke-direct {v15, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 298
    .line 299
    .line 300
    new-instance v0, Lh8/j;

    .line 301
    .line 302
    const-string v1, "component5"

    .line 303
    .line 304
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 305
    .line 306
    .line 307
    new-instance v1, Lh8/j;

    .line 308
    .line 309
    const-string v4, "component6"

    .line 310
    .line 311
    invoke-direct {v1, v4, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 312
    .line 313
    .line 314
    new-instance v4, Lh8/j;

    .line 315
    .line 316
    const-string v5, "component7"

    .line 317
    .line 318
    invoke-direct {v4, v5, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 319
    .line 320
    .line 321
    new-instance v5, Lh8/j;

    .line 322
    .line 323
    const-string v6, "component8"

    .line 324
    .line 325
    invoke-direct {v5, v6, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 326
    .line 327
    .line 328
    new-instance v6, Lh8/j;

    .line 329
    .line 330
    const-string v7, "component9"

    .line 331
    .line 332
    invoke-direct {v6, v7, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 333
    .line 334
    .line 335
    new-instance v7, Lh8/j;

    .line 336
    .line 337
    const-string v8, "copy"

    .line 338
    .line 339
    invoke-direct {v7, v8, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 340
    .line 341
    .line 342
    new-instance v8, Lh8/j;

    .line 343
    .line 344
    const-string v9, "toString"

    .line 345
    .line 346
    invoke-direct {v8, v9, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 347
    .line 348
    .line 349
    new-instance v9, Lh8/j;

    .line 350
    .line 351
    move-object/from16 v16, v0

    .line 352
    .line 353
    const-string v0, "hashCode"

    .line 354
    .line 355
    invoke-direct {v9, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 356
    .line 357
    .line 358
    new-instance v0, Lh8/j;

    .line 359
    .line 360
    move-object/from16 v17, v1

    .line 361
    .line 362
    const-string v1, "equals"

    .line 363
    .line 364
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 365
    .line 366
    .line 367
    move-object/from16 v24, v0

    .line 368
    .line 369
    move-object/from16 v18, v4

    .line 370
    .line 371
    move-object/from16 v19, v5

    .line 372
    .line 373
    move-object/from16 v20, v6

    .line 374
    .line 375
    move-object/from16 v21, v7

    .line 376
    .line 377
    move-object/from16 v22, v8

    .line 378
    .line 379
    move-object/from16 v23, v9

    .line 380
    .line 381
    filled-new-array/range {v12 .. v24}, [Lh8/j;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    const/4 v5, 0x0

    .line 386
    const-class v1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 387
    .line 388
    move-object v0, v10

    .line 389
    move-object v2, v11

    .line 390
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 391
    .line 392
    .line 393
    sput-object v0, Lexpo/modules/webbrowser/OpenBrowserOptions$a;->b:Lh8/k;

    .line 394
    .line 395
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
.method public a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.webbrowser.OpenBrowserOptions"

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0

    .line 16
    :pswitch_0
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 20
    .line 21
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getUseProxyActivity()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 34
    .line 35
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getShouldCreateTask()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :pswitch_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 48
    .line 49
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getShowInRecents()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 62
    .line 63
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getEnableBarCollapsing()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_4
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 76
    .line 77
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getEnableDefaultShareMenuItem()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 90
    .line 91
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getShowTitle()Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :pswitch_6
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 104
    .line 105
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getBrowserPackage()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :pswitch_7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 114
    .line 115
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getSecondaryToolbarColor()Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0

    .line 120
    :pswitch_8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 124
    .line 125
    invoke-virtual {p1}, Lexpo/modules/webbrowser/OpenBrowserOptions;->getToolbarColor()Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    return-object p0

    .line 130
    nop

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type kotlin.Boolean"

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type expo.modules.webbrowser.OpenBrowserOptions"

    .line 4
    .line 5
    packed-switch p2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 9
    .line 10
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 22
    .line 23
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p3, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    iput-boolean p0, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->useProxyActivity:Z

    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_1
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 39
    .line 40
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p3, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    iput-boolean p0, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->shouldCreateTask:Z

    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_2
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 56
    .line 57
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast p3, Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    iput-boolean p0, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->showInRecents:Z

    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 73
    .line 74
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    check-cast p3, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    iput-boolean p0, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->enableBarCollapsing:Z

    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 90
    .line 91
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    check-cast p3, Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    iput-boolean p0, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->enableDefaultShareMenuItem:Z

    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 107
    .line 108
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    check-cast p3, Ljava/lang/Boolean;

    .line 112
    .line 113
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    iput-boolean p0, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->showTitle:Z

    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 124
    .line 125
    check-cast p3, Ljava/lang/String;

    .line 126
    .line 127
    iput-object p3, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->browserPackage:Ljava/lang/String;

    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 134
    .line 135
    check-cast p3, Ljava/lang/Integer;

    .line 136
    .line 137
    iput-object p3, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->secondaryToolbarColor:Ljava/lang/Integer;

    .line 138
    .line 139
    return-void

    .line 140
    :pswitch_8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    check-cast p1, Lexpo/modules/webbrowser/OpenBrowserOptions;

    .line 144
    .line 145
    check-cast p3, Ljava/lang/Integer;

    .line 146
    .line 147
    iput-object p3, p1, Lexpo/modules/webbrowser/OpenBrowserOptions;->toolbarColor:Ljava/lang/Integer;

    .line 148
    .line 149
    return-void

    .line 150
    nop

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
