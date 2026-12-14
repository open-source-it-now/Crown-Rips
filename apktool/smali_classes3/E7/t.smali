.class public final LE7/t;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "LE7/t;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "",
        "d",
        "Ljava/lang/Integer;",
        "stepsAtTheBeginning",
        "LD7/b;",
        "Lkotlin/Lazy;",
        "q",
        "()LD7/b;",
        "sensorProxy",
        "expo-sensors_release"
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
.field private d:Ljava/lang/Integer;

.field private final e:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LE7/s;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LE7/s;-><init>(LE7/t;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LE7/t;->e:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic m(LE7/t;)LD7/b;
    .locals 0

    .line 1
    invoke-static {p0}, LE7/t;->r(LE7/t;)LD7/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(LE7/t;)LD7/b;
    .locals 0

    .line 1
    invoke-direct {p0}, LE7/t;->q()LD7/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(LE7/t;)Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LE7/t;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic p(LE7/t;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/t;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method private final q()LD7/b;
    .locals 0

    .line 1
    iget-object p0, p0, LE7/t;->e:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LD7/b;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final r(LE7/t;)LD7/b;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lh7/c;->a()LV6/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, LE7/t$l;

    .line 11
    .line 12
    const-string v3, "Exponent.pedometerUpdate"

    .line 13
    .line 14
    invoke-direct {v2, v1, v3, p0}, LE7/t$l;-><init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;LE7/t;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, LD7/b;

    .line 18
    .line 19
    const/16 v1, 0x13

    .line 20
    .line 21
    invoke-direct {p0, v1, v0, v2}, LD7/b;-><init>(ILV6/d;Lkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 16

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    const-class v7, Ljava/lang/Integer;

    .line 4
    .line 5
    const-class v8, LV6/s;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ".ModuleDefinition"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v3, "["

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v3, "ExpoModulesCore"

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v3, "] "

    .line 44
    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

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
    new-instance v1, Lh7/d;

    .line 59
    .line 60
    invoke-direct {v1, v2}, Lh7/d;-><init>(Lh7/c;)V

    .line 61
    .line 62
    .line 63
    const-string v0, "ExponentPedometer"

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v4, "Exponent.pedometerUpdate"

    .line 69
    .line 70
    new-instance v5, LE7/t$a;

    .line 71
    .line 72
    invoke-direct {v5, v2}, LE7/t$a;-><init>(LE7/t;)V

    .line 73
    .line 74
    .line 75
    new-instance v6, LE7/t$b;

    .line 76
    .line 77
    invoke-direct {v6, v2}, LE7/t$b;-><init>(LE7/t;)V

    .line 78
    .line 79
    .line 80
    const/16 v3, 0x13

    .line 81
    .line 82
    invoke-static/range {v1 .. v6}, LD7/e;->c(Lh7/d;Lh7/c;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 83
    .line 84
    .line 85
    const-string v3, "getPermissionsAsync"

    .line 86
    .line 87
    invoke-static {v8, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 91
    const-class v4, Ljava/lang/String;

    .line 92
    .line 93
    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 94
    .line 95
    sget-object v6, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 96
    .line 97
    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 98
    .line 99
    const-class v10, Lkotlin/Unit;

    .line 100
    .line 101
    const/4 v11, 0x0

    .line 102
    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 103
    .line 104
    if-eqz v0, :cond_0

    .line 105
    .line 106
    :try_start_1
    new-instance v0, Le7/f;

    .line 107
    .line 108
    new-array v14, v11, [Lq7/b;

    .line 109
    .line 110
    new-instance v15, LE7/t$c;

    .line 111
    .line 112
    invoke-direct {v15, v2}, LE7/t$c;-><init>(LE7/t;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {v0, v3, v14, v15}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_5

    .line 119
    .line 120
    :cond_0
    invoke-virtual {v1}, Li7/f;->m()Lq7/W;

    .line 121
    .line 122
    .line 123
    move-result-object v14

    .line 124
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 125
    .line 126
    new-instance v15, Lkotlin/Pair;

    .line 127
    .line 128
    invoke-static {v8}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 129
    .line 130
    .line 131
    move-result-object v11

    .line 132
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 133
    .line 134
    invoke-direct {v15, v11, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 146
    .line 147
    if-eqz v0, :cond_1

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_1
    :try_start_2
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 151
    .line 152
    const/4 v11, 0x0

    .line 153
    const/4 v13, 0x0

    .line 154
    invoke-static {v8, v11, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    sget-object v11, LE7/t$d;->a:LE7/t$d;

    .line 163
    .line 164
    new-instance v13, Lr7/d;

    .line 165
    .line 166
    invoke-direct {v13, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 173
    :goto_0
    move-object v13, v0

    .line 174
    goto :goto_1

    .line 175
    :catchall_0
    move-exception v0

    .line 176
    :try_start_3
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    .line 177
    .line 178
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    goto :goto_0

    .line 187
    :goto_1
    invoke-static {v13}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_2

    .line 192
    .line 193
    const/4 v13, 0x0

    .line 194
    :cond_2
    check-cast v13, Lr7/d;

    .line 195
    .line 196
    if-eqz v13, :cond_3

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_3
    invoke-static {v8}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 204
    .line 205
    .line 206
    move-result-object v13

    .line 207
    :goto_2
    new-instance v0, Lq7/b;

    .line 208
    .line 209
    invoke-direct {v0, v13, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 210
    .line 211
    .line 212
    :goto_3
    filled-new-array {v0}, [Lq7/b;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    new-instance v11, LE7/t$e;

    .line 217
    .line 218
    invoke-direct {v11, v2}, LE7/t$e;-><init>(LE7/t;)V

    .line 219
    .line 220
    .line 221
    invoke-static {v10, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v13

    .line 225
    if-eqz v13, :cond_4

    .line 226
    .line 227
    new-instance v13, Le7/l;

    .line 228
    .line 229
    invoke-direct {v13, v3, v0, v11}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 230
    .line 231
    .line 232
    :goto_4
    move-object v0, v13

    .line 233
    goto :goto_5

    .line 234
    :cond_4
    invoke-static {v10, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v13

    .line 238
    if-eqz v13, :cond_5

    .line 239
    .line 240
    new-instance v13, Le7/h;

    .line 241
    .line 242
    invoke-direct {v13, v3, v0, v11}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 243
    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_5
    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    if-eqz v13, :cond_6

    .line 251
    .line 252
    new-instance v13, Le7/i;

    .line 253
    .line 254
    invoke-direct {v13, v3, v0, v11}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 255
    .line 256
    .line 257
    goto :goto_4

    .line 258
    :cond_6
    invoke-static {v10, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v13

    .line 262
    if-eqz v13, :cond_7

    .line 263
    .line 264
    new-instance v13, Le7/j;

    .line 265
    .line 266
    invoke-direct {v13, v3, v0, v11}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 267
    .line 268
    .line 269
    goto :goto_4

    .line 270
    :cond_7
    invoke-static {v10, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v13

    .line 274
    if-eqz v13, :cond_8

    .line 275
    .line 276
    new-instance v13, Le7/n;

    .line 277
    .line 278
    invoke-direct {v13, v3, v0, v11}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 279
    .line 280
    .line 281
    goto :goto_4

    .line 282
    :cond_8
    new-instance v13, Le7/s;

    .line 283
    .line 284
    invoke-direct {v13, v3, v0, v11}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 285
    .line 286
    .line 287
    goto :goto_4

    .line 288
    :goto_5
    invoke-virtual {v1}, Li7/f;->k()Ljava/util/Map;

    .line 289
    .line 290
    .line 291
    move-result-object v11

    .line 292
    invoke-interface {v11, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    const-string v3, "requestPermissionsAsync"

    .line 296
    .line 297
    invoke-static {v8, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    if-eqz v0, :cond_9

    .line 302
    .line 303
    new-instance v0, Le7/f;

    .line 304
    .line 305
    const/4 v11, 0x0

    .line 306
    new-array v8, v11, [Lq7/b;

    .line 307
    .line 308
    new-instance v11, LE7/t$f;

    .line 309
    .line 310
    invoke-direct {v11, v2}, LE7/t$f;-><init>(LE7/t;)V

    .line 311
    .line 312
    .line 313
    invoke-direct {v0, v3, v8, v11}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 314
    .line 315
    .line 316
    const/4 v13, 0x0

    .line 317
    goto/16 :goto_b

    .line 318
    .line 319
    :cond_9
    invoke-virtual {v1}, Li7/f;->m()Lq7/W;

    .line 320
    .line 321
    .line 322
    move-result-object v11

    .line 323
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 324
    .line 325
    new-instance v13, Lkotlin/Pair;

    .line 326
    .line 327
    invoke-static {v8}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 328
    .line 329
    .line 330
    move-result-object v14

    .line 331
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 332
    .line 333
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    check-cast v0, Lq7/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 345
    .line 346
    if-eqz v0, :cond_a

    .line 347
    .line 348
    const/4 v13, 0x0

    .line 349
    goto :goto_9

    .line 350
    :cond_a
    :try_start_4
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 351
    .line 352
    const/4 v13, 0x0

    .line 353
    const/4 v14, 0x0

    .line 354
    :try_start_5
    invoke-static {v8, v14, v13}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    sget-object v14, LE7/t$g;->a:LE7/t$g;

    .line 363
    .line 364
    new-instance v15, Lr7/d;

    .line 365
    .line 366
    invoke-direct {v15, v0, v14}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 367
    .line 368
    .line 369
    invoke-static {v15}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 373
    goto :goto_7

    .line 374
    :catchall_1
    move-exception v0

    .line 375
    goto :goto_6

    .line 376
    :catchall_2
    move-exception v0

    .line 377
    const/4 v13, 0x0

    .line 378
    :goto_6
    :try_start_6
    sget-object v14, Ll8/m;->b:Ll8/m$a;

    .line 379
    .line 380
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    :goto_7
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v14

    .line 392
    if-eqz v14, :cond_b

    .line 393
    .line 394
    move-object v0, v13

    .line 395
    :cond_b
    check-cast v0, Lr7/d;

    .line 396
    .line 397
    if-eqz v0, :cond_c

    .line 398
    .line 399
    goto :goto_8

    .line 400
    :cond_c
    invoke-static {v8}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    :goto_8
    new-instance v8, Lq7/b;

    .line 409
    .line 410
    invoke-direct {v8, v0, v11}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 411
    .line 412
    .line 413
    move-object v0, v8

    .line 414
    :goto_9
    filled-new-array {v0}, [Lq7/b;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    new-instance v8, LE7/t$h;

    .line 419
    .line 420
    invoke-direct {v8, v2}, LE7/t$h;-><init>(LE7/t;)V

    .line 421
    .line 422
    .line 423
    invoke-static {v10, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result v2

    .line 427
    if-eqz v2, :cond_d

    .line 428
    .line 429
    new-instance v2, Le7/l;

    .line 430
    .line 431
    invoke-direct {v2, v3, v0, v8}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 432
    .line 433
    .line 434
    :goto_a
    move-object v0, v2

    .line 435
    goto :goto_b

    .line 436
    :cond_d
    invoke-static {v10, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    if-eqz v2, :cond_e

    .line 441
    .line 442
    new-instance v2, Le7/h;

    .line 443
    .line 444
    invoke-direct {v2, v3, v0, v8}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 445
    .line 446
    .line 447
    goto :goto_a

    .line 448
    :cond_e
    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    if-eqz v2, :cond_f

    .line 453
    .line 454
    new-instance v2, Le7/i;

    .line 455
    .line 456
    invoke-direct {v2, v3, v0, v8}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 457
    .line 458
    .line 459
    goto :goto_a

    .line 460
    :cond_f
    invoke-static {v10, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    move-result v2

    .line 464
    if-eqz v2, :cond_10

    .line 465
    .line 466
    new-instance v2, Le7/j;

    .line 467
    .line 468
    invoke-direct {v2, v3, v0, v8}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 469
    .line 470
    .line 471
    goto :goto_a

    .line 472
    :cond_10
    invoke-static {v10, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v2

    .line 476
    if-eqz v2, :cond_11

    .line 477
    .line 478
    new-instance v2, Le7/n;

    .line 479
    .line 480
    invoke-direct {v2, v3, v0, v8}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 481
    .line 482
    .line 483
    goto :goto_a

    .line 484
    :cond_11
    new-instance v2, Le7/s;

    .line 485
    .line 486
    invoke-direct {v2, v3, v0, v8}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 487
    .line 488
    .line 489
    goto :goto_a

    .line 490
    :goto_b
    invoke-virtual {v1}, Li7/f;->k()Ljava/util/Map;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    invoke-interface {v2, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    const-string v2, "getStepCountAsync"

    .line 498
    .line 499
    invoke-virtual {v1}, Li7/f;->m()Lq7/W;

    .line 500
    .line 501
    .line 502
    move-result-object v3

    .line 503
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 504
    .line 505
    new-instance v8, Lkotlin/Pair;

    .line 506
    .line 507
    invoke-static {v7}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 508
    .line 509
    .line 510
    move-result-object v11

    .line 511
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 512
    .line 513
    invoke-direct {v8, v11, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    check-cast v0, Lq7/b;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 525
    .line 526
    if-eqz v0, :cond_12

    .line 527
    .line 528
    move-object v8, v0

    .line 529
    goto :goto_e

    .line 530
    :cond_12
    :try_start_7
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 531
    .line 532
    sget-object v0, Lh8/u;->b:Lh8/p$a;

    .line 533
    .line 534
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    sget-object v8, LE7/t$i;->a:LE7/t$i;

    .line 539
    .line 540
    new-instance v11, Lr7/d;

    .line 541
    .line 542
    invoke-direct {v11, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 543
    .line 544
    .line 545
    invoke-static {v11}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 549
    goto :goto_c

    .line 550
    :catchall_3
    move-exception v0

    .line 551
    :try_start_8
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 552
    .line 553
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    :goto_c
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v8

    .line 565
    if-eqz v8, :cond_13

    .line 566
    .line 567
    move-object v0, v13

    .line 568
    :cond_13
    check-cast v0, Lr7/d;

    .line 569
    .line 570
    if-eqz v0, :cond_14

    .line 571
    .line 572
    goto :goto_d

    .line 573
    :cond_14
    invoke-static {v12}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    :goto_d
    new-instance v8, Lq7/b;

    .line 582
    .line 583
    invoke-direct {v8, v0, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 584
    .line 585
    .line 586
    :goto_e
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 587
    .line 588
    new-instance v11, Lkotlin/Pair;

    .line 589
    .line 590
    invoke-static {v7}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 591
    .line 592
    .line 593
    move-result-object v7

    .line 594
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 595
    .line 596
    invoke-direct {v11, v7, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    check-cast v0, Lq7/b;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 608
    .line 609
    if-eqz v0, :cond_15

    .line 610
    .line 611
    goto :goto_12

    .line 612
    :cond_15
    :try_start_9
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 613
    .line 614
    sget-object v0, Lh8/u;->b:Lh8/p$a;

    .line 615
    .line 616
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    sget-object v7, LE7/t$j;->a:LE7/t$j;

    .line 621
    .line 622
    new-instance v11, Lr7/d;

    .line 623
    .line 624
    invoke-direct {v11, v0, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 625
    .line 626
    .line 627
    invoke-static {v11}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 631
    goto :goto_f

    .line 632
    :catchall_4
    move-exception v0

    .line 633
    :try_start_a
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 634
    .line 635
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v0

    .line 643
    :goto_f
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 644
    .line 645
    .line 646
    move-result v7

    .line 647
    if-eqz v7, :cond_16

    .line 648
    .line 649
    goto :goto_10

    .line 650
    :cond_16
    move-object v13, v0

    .line 651
    :goto_10
    check-cast v13, Lr7/d;

    .line 652
    .line 653
    if-eqz v13, :cond_17

    .line 654
    .line 655
    goto :goto_11

    .line 656
    :cond_17
    invoke-static {v12}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 657
    .line 658
    .line 659
    move-result-object v0

    .line 660
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 661
    .line 662
    .line 663
    move-result-object v13

    .line 664
    :goto_11
    new-instance v0, Lq7/b;

    .line 665
    .line 666
    invoke-direct {v0, v13, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 667
    .line 668
    .line 669
    :goto_12
    filled-new-array {v8, v0}, [Lq7/b;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    new-instance v3, LE7/t$k;

    .line 674
    .line 675
    invoke-direct {v3}, LE7/t$k;-><init>()V

    .line 676
    .line 677
    .line 678
    invoke-static {v10, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 679
    .line 680
    .line 681
    move-result v7

    .line 682
    if-eqz v7, :cond_18

    .line 683
    .line 684
    new-instance v4, Le7/l;

    .line 685
    .line 686
    invoke-direct {v4, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 687
    .line 688
    .line 689
    goto :goto_13

    .line 690
    :cond_18
    invoke-static {v10, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 691
    .line 692
    .line 693
    move-result v7

    .line 694
    if-eqz v7, :cond_19

    .line 695
    .line 696
    new-instance v4, Le7/h;

    .line 697
    .line 698
    invoke-direct {v4, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 699
    .line 700
    .line 701
    goto :goto_13

    .line 702
    :cond_19
    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    move-result v6

    .line 706
    if-eqz v6, :cond_1a

    .line 707
    .line 708
    new-instance v4, Le7/i;

    .line 709
    .line 710
    invoke-direct {v4, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 711
    .line 712
    .line 713
    goto :goto_13

    .line 714
    :cond_1a
    invoke-static {v10, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 715
    .line 716
    .line 717
    move-result v5

    .line 718
    if-eqz v5, :cond_1b

    .line 719
    .line 720
    new-instance v4, Le7/j;

    .line 721
    .line 722
    invoke-direct {v4, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 723
    .line 724
    .line 725
    goto :goto_13

    .line 726
    :cond_1b
    invoke-static {v10, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    move-result v4

    .line 730
    if-eqz v4, :cond_1c

    .line 731
    .line 732
    new-instance v4, Le7/n;

    .line 733
    .line 734
    invoke-direct {v4, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 735
    .line 736
    .line 737
    goto :goto_13

    .line 738
    :cond_1c
    new-instance v4, Le7/s;

    .line 739
    .line 740
    invoke-direct {v4, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 741
    .line 742
    .line 743
    :goto_13
    invoke-virtual {v1}, Li7/f;->k()Ljava/util/Map;

    .line 744
    .line 745
    .line 746
    move-result-object v0

    .line 747
    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 748
    .line 749
    .line 750
    invoke-virtual {v1}, Lh7/a;->t()Lh7/e;

    .line 751
    .line 752
    .line 753
    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 754
    invoke-static {}, Lz0/a;->d()V

    .line 755
    .line 756
    .line 757
    return-object v0

    .line 758
    :catchall_5
    move-exception v0

    .line 759
    invoke-static {}, Lz0/a;->d()V

    .line 760
    .line 761
    .line 762
    throw v0
.end method
