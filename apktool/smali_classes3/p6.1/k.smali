.class public final Lp6/k;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lp6/k;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "process-exit_release"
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
    .locals 12

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v0, ".ModuleDefinition"

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "["

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v2, "ExpoModulesCore"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, "] "

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lz0/a;->b(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :try_start_0
    new-instance v0, Lh7/d;

    .line 53
    .line 54
    invoke-direct {v0, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 55
    .line 56
    .line 57
    const-string v1, "ProcessExit"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lh7/a;->r(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v1, "recentExits"

    .line 63
    .line 64
    invoke-virtual {v0}, Li7/f;->m()Lq7/W;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    sget-object v3, Lq7/c;->a:Lq7/c;

    .line 69
    .line 70
    new-instance v4, Lkotlin/Pair;

    .line 71
    .line 72
    const-class v5, Ljava/lang/Double;

    .line 73
    .line 74
    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Lq7/c;->a()Ljava/util/Map;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 92
    .line 93
    sget-object v4, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 94
    .line 95
    const/4 v5, 0x0

    .line 96
    const-string v6, "io.github.lukmccall.pika.typeDescriptorOf"

    .line 97
    .line 98
    const/4 v7, 0x6

    .line 99
    if-eqz v3, :cond_0

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_0
    :try_start_1
    sget-object v3, Ll8/m;->b:Ll8/m$a;

    .line 103
    .line 104
    const-string v3, "P0"

    .line 105
    .line 106
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->j(ILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lh8/w;->a()Lh8/p;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-static {v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v3}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    sget-object v8, Lp6/k$a;->a:Lp6/k$a;

    .line 121
    .line 122
    new-instance v9, Lr7/d;

    .line 123
    .line 124
    invoke-direct {v9, v3, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 131
    goto :goto_0

    .line 132
    :catchall_0
    move-exception v3

    .line 133
    :try_start_2
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 134
    .line 135
    invoke-static {v3}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-static {v3}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    :goto_0
    invoke-static {v3}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-eqz v8, :cond_1

    .line 148
    .line 149
    move-object v3, v5

    .line 150
    :cond_1
    check-cast v3, Lr7/d;

    .line 151
    .line 152
    if-eqz v3, :cond_2

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-static {v3}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    :goto_1
    new-instance v8, Lq7/b;

    .line 164
    .line 165
    invoke-direct {v8, v3, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 166
    .line 167
    .line 168
    move-object v3, v8

    .line 169
    :goto_2
    sget-object v8, Lq7/c;->a:Lq7/c;

    .line 170
    .line 171
    new-instance v9, Lkotlin/Pair;

    .line 172
    .line 173
    const-class v10, Ljava/lang/Integer;

    .line 174
    .line 175
    invoke-static {v10}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 176
    .line 177
    .line 178
    move-result-object v10

    .line 179
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 180
    .line 181
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v8}, Lq7/c;->a()Ljava/util/Map;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    check-cast v8, Lq7/b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 193
    .line 194
    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 195
    .line 196
    if-eqz v8, :cond_3

    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_3
    :try_start_3
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 200
    .line 201
    const-string v8, "P1"

    .line 202
    .line 203
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->j(ILjava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-static {}, Lh8/w;->a()Lh8/p;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    invoke-static {v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v7}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    sget-object v7, Lp6/k$b;->a:Lp6/k$b;

    .line 218
    .line 219
    new-instance v8, Lr7/d;

    .line 220
    .line 221
    invoke-direct {v8, v6, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 222
    .line 223
    .line 224
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 228
    goto :goto_3

    .line 229
    :catchall_1
    move-exception v6

    .line 230
    :try_start_4
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 231
    .line 232
    invoke-static {v6}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    :goto_3
    invoke-static {v6}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    if-eqz v7, :cond_4

    .line 245
    .line 246
    goto :goto_4

    .line 247
    :cond_4
    move-object v5, v6

    .line 248
    :goto_4
    check-cast v5, Lr7/d;

    .line 249
    .line 250
    if-eqz v5, :cond_5

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_5
    invoke-static {v9}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    invoke-static {v5}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    :goto_5
    new-instance v8, Lq7/b;

    .line 262
    .line 263
    invoke-direct {v8, v5, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 264
    .line 265
    .line 266
    :goto_6
    filled-new-array {v3, v8}, [Lq7/b;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    new-instance v3, Lp6/k$c;

    .line 271
    .line 272
    invoke-direct {v3, p0}, Lp6/k$c;-><init>(Lp6/k;)V

    .line 273
    .line 274
    .line 275
    const-class p0, Ljava/util/Map;

    .line 276
    .line 277
    invoke-static {p0, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v5

    .line 281
    if-eqz v5, :cond_6

    .line 282
    .line 283
    new-instance p0, Le7/l;

    .line 284
    .line 285
    invoke-direct {p0, v1, v2, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 286
    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_6
    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 290
    .line 291
    invoke-static {p0, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    if-eqz v5, :cond_7

    .line 296
    .line 297
    new-instance p0, Le7/h;

    .line 298
    .line 299
    invoke-direct {p0, v1, v2, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 300
    .line 301
    .line 302
    goto :goto_7

    .line 303
    :cond_7
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    if-eqz v4, :cond_8

    .line 308
    .line 309
    new-instance p0, Le7/i;

    .line 310
    .line 311
    invoke-direct {p0, v1, v2, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 312
    .line 313
    .line 314
    goto :goto_7

    .line 315
    :cond_8
    sget-object v4, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 316
    .line 317
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    if-eqz v4, :cond_9

    .line 322
    .line 323
    new-instance p0, Le7/j;

    .line 324
    .line 325
    invoke-direct {p0, v1, v2, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 326
    .line 327
    .line 328
    goto :goto_7

    .line 329
    :cond_9
    const-class v4, Ljava/lang/String;

    .line 330
    .line 331
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result p0

    .line 335
    if-eqz p0, :cond_a

    .line 336
    .line 337
    new-instance p0, Le7/n;

    .line 338
    .line 339
    invoke-direct {p0, v1, v2, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 340
    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_a
    new-instance p0, Le7/s;

    .line 344
    .line 345
    invoke-direct {p0, v1, v2, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 346
    .line 347
    .line 348
    :goto_7
    invoke-virtual {v0}, Li7/f;->k()Ljava/util/Map;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    invoke-interface {v2, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0}, Lh7/a;->t()Lh7/e;

    .line 356
    .line 357
    .line 358
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 359
    invoke-static {}, Lz0/a;->d()V

    .line 360
    .line 361
    .line 362
    return-object p0

    .line 363
    :catchall_2
    move-exception p0

    .line 364
    invoke-static {}, Lz0/a;->d()V

    .line 365
    .line 366
    .line 367
    throw p0
.end method
