.class public final LU6/e;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001b\u0010\u000c\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "LU6/e;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "LU6/c;",
        "d",
        "Lkotlin/Lazy;",
        "o",
        "()LU6/c;",
        "keepAwakeManager",
        "expo-keep-awake_release"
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
.field private final d:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LU6/d;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LU6/d;-><init>(LU6/e;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LU6/e;->d:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic m(LU6/e;)LU6/c;
    .locals 0

    .line 1
    invoke-static {p0}, LU6/e;->p(LU6/e;)LU6/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(LU6/e;)LU6/c;
    .locals 0

    .line 1
    invoke-direct {p0}, LU6/e;->o()LU6/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final o()LU6/c;
    .locals 0

    .line 1
    iget-object p0, p0, LU6/e;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU6/c;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final p(LU6/e;)LU6/c;
    .locals 1

    .line 1
    new-instance v0, LU6/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lh7/c;->a()LV6/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, LU6/c;-><init>(LV6/d;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-class v2, LV6/s;

    .line 4
    .line 5
    const-class v3, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v4, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ".ModuleDefinition"

    .line 20
    .line 21
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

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
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lz0/a;->b(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :try_start_0
    new-instance v4, Lh7/d;

    .line 59
    .line 60
    invoke-direct {v4, v1}, Lh7/d;-><init>(Lh7/c;)V

    .line 61
    .line 62
    .line 63
    const-string v0, "ExpoKeepAwake"

    .line 64
    .line 65
    invoke-virtual {v4, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v5, "activate"

    .line 69
    .line 70
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 74
    const-class v6, Lkotlin/Unit;

    .line 75
    .line 76
    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 77
    .line 78
    sget-object v9, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 79
    .line 80
    sget-object v10, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 81
    .line 82
    sget-object v11, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 83
    .line 84
    const/4 v12, 0x0

    .line 85
    if-eqz v0, :cond_0

    .line 86
    .line 87
    :try_start_1
    new-instance v0, Le7/f;

    .line 88
    .line 89
    new-array v13, v12, [Lq7/b;

    .line 90
    .line 91
    new-instance v14, LU6/e$a;

    .line 92
    .line 93
    invoke-direct {v14, v1}, LU6/e$a;-><init>(LU6/e;)V

    .line 94
    .line 95
    .line 96
    invoke-direct {v0, v5, v13, v14}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 97
    .line 98
    .line 99
    goto/16 :goto_4

    .line 100
    .line 101
    :cond_0
    invoke-virtual {v4}, Li7/f;->m()Lq7/W;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 106
    .line 107
    new-instance v14, Lkotlin/Pair;

    .line 108
    .line 109
    invoke-static {v3}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 110
    .line 111
    .line 112
    move-result-object v15

    .line 113
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-direct {v14, v15, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 127
    .line 128
    if-eqz v0, :cond_1

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_1
    :try_start_2
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 132
    .line 133
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 134
    .line 135
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    sget-object v7, LU6/e$b;->a:LU6/e$b;

    .line 140
    .line 141
    new-instance v14, Lr7/d;

    .line 142
    .line 143
    invoke-direct {v14, v0, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 150
    goto :goto_0

    .line 151
    :catchall_0
    move-exception v0

    .line 152
    :try_start_3
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 153
    .line 154
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    :goto_0
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v7

    .line 166
    if-eqz v7, :cond_2

    .line 167
    .line 168
    const/4 v0, 0x0

    .line 169
    :cond_2
    check-cast v0, Lr7/d;

    .line 170
    .line 171
    if-eqz v0, :cond_3

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    :goto_1
    new-instance v7, Lq7/b;

    .line 183
    .line 184
    invoke-direct {v7, v0, v13}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 185
    .line 186
    .line 187
    move-object v0, v7

    .line 188
    :goto_2
    filled-new-array {v0}, [Lq7/b;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    new-instance v7, LU6/e$c;

    .line 193
    .line 194
    invoke-direct {v7, v1}, LU6/e$c;-><init>(LU6/e;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v6, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v13

    .line 201
    if-eqz v13, :cond_4

    .line 202
    .line 203
    new-instance v13, Le7/l;

    .line 204
    .line 205
    invoke-direct {v13, v5, v0, v7}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 206
    .line 207
    .line 208
    :goto_3
    move-object v0, v13

    .line 209
    goto :goto_4

    .line 210
    :cond_4
    invoke-static {v6, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v13

    .line 214
    if-eqz v13, :cond_5

    .line 215
    .line 216
    new-instance v13, Le7/h;

    .line 217
    .line 218
    invoke-direct {v13, v5, v0, v7}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_5
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v13

    .line 226
    if-eqz v13, :cond_6

    .line 227
    .line 228
    new-instance v13, Le7/i;

    .line 229
    .line 230
    invoke-direct {v13, v5, v0, v7}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 231
    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_6
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v13

    .line 238
    if-eqz v13, :cond_7

    .line 239
    .line 240
    new-instance v13, Le7/j;

    .line 241
    .line 242
    invoke-direct {v13, v5, v0, v7}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 243
    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_7
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    if-eqz v13, :cond_8

    .line 251
    .line 252
    new-instance v13, Le7/n;

    .line 253
    .line 254
    invoke-direct {v13, v5, v0, v7}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 255
    .line 256
    .line 257
    goto :goto_3

    .line 258
    :cond_8
    new-instance v13, Le7/s;

    .line 259
    .line 260
    invoke-direct {v13, v5, v0, v7}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 261
    .line 262
    .line 263
    goto :goto_3

    .line 264
    :goto_4
    invoke-virtual {v4}, Li7/f;->k()Ljava/util/Map;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    invoke-interface {v7, v5, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    const-string v5, "deactivate"

    .line 272
    .line 273
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_9

    .line 278
    .line 279
    new-instance v0, Le7/f;

    .line 280
    .line 281
    new-array v2, v12, [Lq7/b;

    .line 282
    .line 283
    new-instance v6, LU6/e$d;

    .line 284
    .line 285
    invoke-direct {v6, v1}, LU6/e$d;-><init>(LU6/e;)V

    .line 286
    .line 287
    .line 288
    invoke-direct {v0, v5, v2, v6}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 289
    .line 290
    .line 291
    goto/16 :goto_a

    .line 292
    .line 293
    :cond_9
    invoke-virtual {v4}, Li7/f;->m()Lq7/W;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 298
    .line 299
    new-instance v7, Lkotlin/Pair;

    .line 300
    .line 301
    invoke-static {v3}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 302
    .line 303
    .line 304
    move-result-object v13

    .line 305
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 306
    .line 307
    invoke-direct {v7, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    check-cast v0, Lq7/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 319
    .line 320
    if-eqz v0, :cond_a

    .line 321
    .line 322
    goto :goto_8

    .line 323
    :cond_a
    :try_start_4
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 324
    .line 325
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 326
    .line 327
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    sget-object v7, LU6/e$e;->a:LU6/e$e;

    .line 332
    .line 333
    new-instance v13, Lr7/d;

    .line 334
    .line 335
    invoke-direct {v13, v0, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 336
    .line 337
    .line 338
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 342
    goto :goto_5

    .line 343
    :catchall_1
    move-exception v0

    .line 344
    :try_start_5
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 345
    .line 346
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    :goto_5
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    if-eqz v7, :cond_b

    .line 359
    .line 360
    const/4 v7, 0x0

    .line 361
    goto :goto_6

    .line 362
    :cond_b
    move-object v7, v0

    .line 363
    :goto_6
    check-cast v7, Lr7/d;

    .line 364
    .line 365
    if-eqz v7, :cond_c

    .line 366
    .line 367
    goto :goto_7

    .line 368
    :cond_c
    invoke-static {v3}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    :goto_7
    new-instance v0, Lq7/b;

    .line 377
    .line 378
    invoke-direct {v0, v7, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 379
    .line 380
    .line 381
    :goto_8
    filled-new-array {v0}, [Lq7/b;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    new-instance v2, LU6/e$f;

    .line 386
    .line 387
    invoke-direct {v2, v1}, LU6/e$f;-><init>(LU6/e;)V

    .line 388
    .line 389
    .line 390
    invoke-static {v6, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v7

    .line 394
    if-eqz v7, :cond_d

    .line 395
    .line 396
    new-instance v6, Le7/l;

    .line 397
    .line 398
    invoke-direct {v6, v5, v0, v2}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 399
    .line 400
    .line 401
    :goto_9
    move-object v0, v6

    .line 402
    goto :goto_a

    .line 403
    :cond_d
    invoke-static {v6, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v7

    .line 407
    if-eqz v7, :cond_e

    .line 408
    .line 409
    new-instance v6, Le7/h;

    .line 410
    .line 411
    invoke-direct {v6, v5, v0, v2}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 412
    .line 413
    .line 414
    goto :goto_9

    .line 415
    :cond_e
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v7

    .line 419
    if-eqz v7, :cond_f

    .line 420
    .line 421
    new-instance v6, Le7/i;

    .line 422
    .line 423
    invoke-direct {v6, v5, v0, v2}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 424
    .line 425
    .line 426
    goto :goto_9

    .line 427
    :cond_f
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v7

    .line 431
    if-eqz v7, :cond_10

    .line 432
    .line 433
    new-instance v6, Le7/j;

    .line 434
    .line 435
    invoke-direct {v6, v5, v0, v2}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 436
    .line 437
    .line 438
    goto :goto_9

    .line 439
    :cond_10
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v6

    .line 443
    if-eqz v6, :cond_11

    .line 444
    .line 445
    new-instance v6, Le7/n;

    .line 446
    .line 447
    invoke-direct {v6, v5, v0, v2}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 448
    .line 449
    .line 450
    goto :goto_9

    .line 451
    :cond_11
    new-instance v6, Le7/s;

    .line 452
    .line 453
    invoke-direct {v6, v5, v0, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 454
    .line 455
    .line 456
    goto :goto_9

    .line 457
    :goto_a
    invoke-virtual {v4}, Li7/f;->k()Ljava/util/Map;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    invoke-interface {v2, v5, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    const-string v0, "isActivated"

    .line 465
    .line 466
    new-array v2, v12, [Lq7/b;

    .line 467
    .line 468
    new-instance v5, LU6/e$g;

    .line 469
    .line 470
    invoke-direct {v5, v1}, LU6/e$g;-><init>(LU6/e;)V

    .line 471
    .line 472
    .line 473
    const-class v1, Ljava/lang/Boolean;

    .line 474
    .line 475
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v6

    .line 479
    if-eqz v6, :cond_12

    .line 480
    .line 481
    new-instance v1, Le7/l;

    .line 482
    .line 483
    invoke-direct {v1, v0, v2, v5}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 484
    .line 485
    .line 486
    goto :goto_b

    .line 487
    :cond_12
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    move-result v6

    .line 491
    if-eqz v6, :cond_13

    .line 492
    .line 493
    new-instance v1, Le7/h;

    .line 494
    .line 495
    invoke-direct {v1, v0, v2, v5}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 496
    .line 497
    .line 498
    goto :goto_b

    .line 499
    :cond_13
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-result v6

    .line 503
    if-eqz v6, :cond_14

    .line 504
    .line 505
    new-instance v1, Le7/i;

    .line 506
    .line 507
    invoke-direct {v1, v0, v2, v5}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 508
    .line 509
    .line 510
    goto :goto_b

    .line 511
    :cond_14
    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    move-result v6

    .line 515
    if-eqz v6, :cond_15

    .line 516
    .line 517
    new-instance v1, Le7/j;

    .line 518
    .line 519
    invoke-direct {v1, v0, v2, v5}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 520
    .line 521
    .line 522
    goto :goto_b

    .line 523
    :cond_15
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v1

    .line 527
    if-eqz v1, :cond_16

    .line 528
    .line 529
    new-instance v1, Le7/n;

    .line 530
    .line 531
    invoke-direct {v1, v0, v2, v5}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 532
    .line 533
    .line 534
    goto :goto_b

    .line 535
    :cond_16
    new-instance v1, Le7/s;

    .line 536
    .line 537
    invoke-direct {v1, v0, v2, v5}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 538
    .line 539
    .line 540
    :goto_b
    invoke-virtual {v4}, Li7/f;->k()Ljava/util/Map;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v4}, Lh7/a;->t()Lh7/e;

    .line 548
    .line 549
    .line 550
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 551
    invoke-static {}, Lz0/a;->d()V

    .line 552
    .line 553
    .line 554
    return-object v0

    .line 555
    :catchall_2
    move-exception v0

    .line 556
    invoke-static {}, Lz0/a;->d()V

    .line 557
    .line 558
    .line 559
    throw v0
.end method
