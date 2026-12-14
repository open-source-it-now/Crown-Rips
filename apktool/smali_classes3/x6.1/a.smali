.class public final Lx6/a;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\tR\u001c\u0010\u000f\u001a\n \u000c*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000eR\u001c\u0010\u0013\u001a\n \u000c*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lx6/a;",
        "Lh7/c;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Landroid/content/Context;",
        "p",
        "()Landroid/content/Context;",
        "context",
        "",
        "kotlin.jvm.PlatformType",
        "r",
        "()Ljava/lang/String;",
        "packageName",
        "Landroid/content/pm/PackageManager;",
        "q",
        "()Landroid/content/pm/PackageManager;",
        "packageManager",
        "expo-application_release"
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

.method public static final synthetic m(Lx6/a;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lx6/a;->p()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(Lx6/a;)Landroid/content/pm/PackageManager;
    .locals 0

    .line 1
    invoke-direct {p0}, Lx6/a;->q()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Lx6/a;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lx6/a;->r()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final p()Landroid/content/Context;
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
    new-instance p0, Ld7/j;

    .line 13
    .line 14
    invoke-direct {p0}, Ld7/j;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method private final q()Landroid/content/pm/PackageManager;
    .locals 0

    .line 1
    invoke-direct {p0}, Lx6/a;->p()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final r()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lx6/a;->p()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 14

    .line 1
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Double;

    .line 4
    .line 5
    const-class v2, LV6/s;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    new-instance v4, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v3, ".ModuleDefinition"

    .line 20
    .line 21
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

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
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v3}, Lz0/a;->b(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :try_start_0
    new-instance v3, Lh7/d;

    .line 59
    .line 60
    invoke-direct {v3, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 61
    .line 62
    .line 63
    const-string v4, "ExpoApplication"

    .line 64
    .line 65
    invoke-virtual {v3, v4}, Lh7/a;->r(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v4, "applicationName"

    .line 69
    .line 70
    new-instance v5, Li7/c;

    .line 71
    .line 72
    invoke-direct {v5, v4}, Li7/c;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v6, Lx6/a$g;

    .line 76
    .line 77
    invoke-direct {v6, p0}, Lx6/a$g;-><init>(Lx6/a;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v5, v6}, Li7/c;->b(Lkotlin/jvm/functions/Function0;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Li7/f;->l()Ljava/util/Map;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-interface {v6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    const-string v4, "applicationId"

    .line 91
    .line 92
    new-instance v5, Li7/c;

    .line 93
    .line 94
    invoke-direct {v5, v4}, Li7/c;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v6, Lx6/a$h;

    .line 98
    .line 99
    invoke-direct {v6, p0}, Lx6/a$h;-><init>(Lx6/a;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v6}, Li7/c;->b(Lkotlin/jvm/functions/Function0;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3}, Li7/f;->l()Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-interface {v6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    const-string v4, "nativeApplicationVersion"

    .line 113
    .line 114
    new-instance v5, Li7/c;

    .line 115
    .line 116
    invoke-direct {v5, v4}, Li7/c;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    new-instance v6, Lx6/a$i;

    .line 120
    .line 121
    invoke-direct {v6, p0}, Lx6/a$i;-><init>(Lx6/a;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v6}, Li7/c;->b(Lkotlin/jvm/functions/Function0;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3}, Li7/f;->l()Ljava/util/Map;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-interface {v6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    const-string v4, "nativeBuildVersion"

    .line 135
    .line 136
    new-instance v5, Li7/c;

    .line 137
    .line 138
    invoke-direct {v5, v4}, Li7/c;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    new-instance v6, Lx6/a$j;

    .line 142
    .line 143
    invoke-direct {v6, p0}, Lx6/a$j;-><init>(Lx6/a;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v5, v6}, Li7/c;->b(Lkotlin/jvm/functions/Function0;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3}, Li7/f;->l()Ljava/util/Map;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    invoke-interface {v6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    const-string v4, "androidId"

    .line 157
    .line 158
    new-instance v5, Li7/c;

    .line 159
    .line 160
    invoke-direct {v5, v4}, Li7/c;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    new-instance v6, Lx6/a$k;

    .line 164
    .line 165
    invoke-direct {v6, p0}, Lx6/a$k;-><init>(Lx6/a;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5, v6}, Li7/c;->b(Lkotlin/jvm/functions/Function0;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3}, Li7/f;->l()Ljava/util/Map;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-interface {v6, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    const-string v4, "getInstallationTimeAsync"

    .line 179
    .line 180
    const/4 v5, 0x0

    .line 181
    new-array v6, v5, [Lq7/b;

    .line 182
    .line 183
    new-instance v7, Lx6/a$b;

    .line 184
    .line 185
    invoke-direct {v7, p0}, Lx6/a$b;-><init>(Lx6/a;)V

    .line 186
    .line 187
    .line 188
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 192
    const-class v9, Ljava/lang/String;

    .line 193
    .line 194
    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 195
    .line 196
    sget-object v11, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 197
    .line 198
    sget-object v12, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 199
    .line 200
    if-eqz v8, :cond_0

    .line 201
    .line 202
    :try_start_1
    new-instance v8, Le7/l;

    .line 203
    .line 204
    invoke-direct {v8, v4, v6, v7}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_0
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    if-eqz v8, :cond_1

    .line 213
    .line 214
    new-instance v8, Le7/h;

    .line 215
    .line 216
    invoke-direct {v8, v4, v6, v7}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 217
    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_1
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    if-eqz v8, :cond_2

    .line 225
    .line 226
    new-instance v8, Le7/i;

    .line 227
    .line 228
    invoke-direct {v8, v4, v6, v7}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 229
    .line 230
    .line 231
    goto :goto_0

    .line 232
    :cond_2
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v8

    .line 236
    if-eqz v8, :cond_3

    .line 237
    .line 238
    new-instance v8, Le7/j;

    .line 239
    .line 240
    invoke-direct {v8, v4, v6, v7}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 241
    .line 242
    .line 243
    goto :goto_0

    .line 244
    :cond_3
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    if-eqz v8, :cond_4

    .line 249
    .line 250
    new-instance v8, Le7/n;

    .line 251
    .line 252
    invoke-direct {v8, v4, v6, v7}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 253
    .line 254
    .line 255
    goto :goto_0

    .line 256
    :cond_4
    new-instance v8, Le7/s;

    .line 257
    .line 258
    invoke-direct {v8, v4, v6, v7}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 259
    .line 260
    .line 261
    :goto_0
    invoke-virtual {v3}, Li7/f;->k()Ljava/util/Map;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    invoke-interface {v6, v4, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    const-string v4, "getLastUpdateTimeAsync"

    .line 269
    .line 270
    new-array v6, v5, [Lq7/b;

    .line 271
    .line 272
    new-instance v7, Lx6/a$c;

    .line 273
    .line 274
    invoke-direct {v7, p0}, Lx6/a$c;-><init>(Lx6/a;)V

    .line 275
    .line 276
    .line 277
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v8

    .line 281
    if-eqz v8, :cond_5

    .line 282
    .line 283
    new-instance v1, Le7/l;

    .line 284
    .line 285
    invoke-direct {v1, v4, v6, v7}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 286
    .line 287
    .line 288
    goto :goto_1

    .line 289
    :cond_5
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v8

    .line 293
    if-eqz v8, :cond_6

    .line 294
    .line 295
    new-instance v1, Le7/h;

    .line 296
    .line 297
    invoke-direct {v1, v4, v6, v7}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 298
    .line 299
    .line 300
    goto :goto_1

    .line 301
    :cond_6
    invoke-static {v1, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v8

    .line 305
    if-eqz v8, :cond_7

    .line 306
    .line 307
    new-instance v1, Le7/i;

    .line 308
    .line 309
    invoke-direct {v1, v4, v6, v7}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 310
    .line 311
    .line 312
    goto :goto_1

    .line 313
    :cond_7
    invoke-static {v1, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v8

    .line 317
    if-eqz v8, :cond_8

    .line 318
    .line 319
    new-instance v1, Le7/j;

    .line 320
    .line 321
    invoke-direct {v1, v4, v6, v7}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 322
    .line 323
    .line 324
    goto :goto_1

    .line 325
    :cond_8
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-eqz v1, :cond_9

    .line 330
    .line 331
    new-instance v1, Le7/n;

    .line 332
    .line 333
    invoke-direct {v1, v4, v6, v7}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 334
    .line 335
    .line 336
    goto :goto_1

    .line 337
    :cond_9
    new-instance v1, Le7/s;

    .line 338
    .line 339
    invoke-direct {v1, v4, v6, v7}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 340
    .line 341
    .line 342
    :goto_1
    invoke-virtual {v3}, Li7/f;->k()Ljava/util/Map;

    .line 343
    .line 344
    .line 345
    move-result-object v6

    .line 346
    invoke-interface {v6, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    const-string v1, "getInstallReferrerAsync"

    .line 350
    .line 351
    invoke-static {v2, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    if-eqz v4, :cond_a

    .line 356
    .line 357
    new-instance v0, Le7/f;

    .line 358
    .line 359
    new-array v2, v5, [Lq7/b;

    .line 360
    .line 361
    new-instance v4, Lx6/a$d;

    .line 362
    .line 363
    invoke-direct {v4, p0}, Lx6/a$d;-><init>(Lx6/a;)V

    .line 364
    .line 365
    .line 366
    invoke-direct {v0, v1, v2, v4}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 367
    .line 368
    .line 369
    goto/16 :goto_7

    .line 370
    .line 371
    :cond_a
    invoke-virtual {v3}, Li7/f;->m()Lq7/W;

    .line 372
    .line 373
    .line 374
    move-result-object v4

    .line 375
    sget-object v6, Lq7/c;->a:Lq7/c;

    .line 376
    .line 377
    new-instance v7, Lkotlin/Pair;

    .line 378
    .line 379
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 380
    .line 381
    .line 382
    move-result-object v8

    .line 383
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 384
    .line 385
    invoke-direct {v7, v8, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v6}, Lq7/c;->a()Ljava/util/Map;

    .line 389
    .line 390
    .line 391
    move-result-object v6

    .line 392
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v6

    .line 396
    check-cast v6, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 397
    .line 398
    if-eqz v6, :cond_b

    .line 399
    .line 400
    goto :goto_5

    .line 401
    :cond_b
    const/4 v6, 0x0

    .line 402
    :try_start_2
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 403
    .line 404
    invoke-static {v2, v5, v6}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 405
    .line 406
    .line 407
    move-result-object v5

    .line 408
    invoke-static {v5}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 409
    .line 410
    .line 411
    move-result-object v5

    .line 412
    sget-object v7, Lx6/a$e;->a:Lx6/a$e;

    .line 413
    .line 414
    new-instance v8, Lr7/d;

    .line 415
    .line 416
    invoke-direct {v8, v5, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 417
    .line 418
    .line 419
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 423
    goto :goto_2

    .line 424
    :catchall_0
    move-exception v5

    .line 425
    :try_start_3
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 426
    .line 427
    invoke-static {v5}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v5

    .line 431
    invoke-static {v5}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v5

    .line 435
    :goto_2
    invoke-static {v5}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v7

    .line 439
    if-eqz v7, :cond_c

    .line 440
    .line 441
    goto :goto_3

    .line 442
    :cond_c
    move-object v6, v5

    .line 443
    :goto_3
    check-cast v6, Lr7/d;

    .line 444
    .line 445
    if-eqz v6, :cond_d

    .line 446
    .line 447
    goto :goto_4

    .line 448
    :cond_d
    invoke-static {v2}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    invoke-static {v2}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    :goto_4
    new-instance v2, Lq7/b;

    .line 457
    .line 458
    invoke-direct {v2, v6, v4}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 459
    .line 460
    .line 461
    move-object v6, v2

    .line 462
    :goto_5
    filled-new-array {v6}, [Lq7/b;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    new-instance v4, Lx6/a$f;

    .line 467
    .line 468
    invoke-direct {v4, p0}, Lx6/a$f;-><init>(Lx6/a;)V

    .line 469
    .line 470
    .line 471
    const-class p0, Lkotlin/Unit;

    .line 472
    .line 473
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v0

    .line 477
    if-eqz v0, :cond_e

    .line 478
    .line 479
    new-instance p0, Le7/l;

    .line 480
    .line 481
    invoke-direct {p0, v1, v2, v4}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 482
    .line 483
    .line 484
    :goto_6
    move-object v0, p0

    .line 485
    goto :goto_7

    .line 486
    :cond_e
    invoke-static {p0, v12}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    if-eqz v0, :cond_f

    .line 491
    .line 492
    new-instance p0, Le7/h;

    .line 493
    .line 494
    invoke-direct {p0, v1, v2, v4}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 495
    .line 496
    .line 497
    goto :goto_6

    .line 498
    :cond_f
    invoke-static {p0, v11}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-eqz v0, :cond_10

    .line 503
    .line 504
    new-instance p0, Le7/i;

    .line 505
    .line 506
    invoke-direct {p0, v1, v2, v4}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 507
    .line 508
    .line 509
    goto :goto_6

    .line 510
    :cond_10
    invoke-static {p0, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 511
    .line 512
    .line 513
    move-result v0

    .line 514
    if-eqz v0, :cond_11

    .line 515
    .line 516
    new-instance p0, Le7/j;

    .line 517
    .line 518
    invoke-direct {p0, v1, v2, v4}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 519
    .line 520
    .line 521
    goto :goto_6

    .line 522
    :cond_11
    invoke-static {p0, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result p0

    .line 526
    if-eqz p0, :cond_12

    .line 527
    .line 528
    new-instance p0, Le7/n;

    .line 529
    .line 530
    invoke-direct {p0, v1, v2, v4}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 531
    .line 532
    .line 533
    goto :goto_6

    .line 534
    :cond_12
    new-instance p0, Le7/s;

    .line 535
    .line 536
    invoke-direct {p0, v1, v2, v4}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 537
    .line 538
    .line 539
    goto :goto_6

    .line 540
    :goto_7
    invoke-virtual {v3}, Li7/f;->k()Ljava/util/Map;

    .line 541
    .line 542
    .line 543
    move-result-object p0

    .line 544
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v3}, Lh7/a;->t()Lh7/e;

    .line 548
    .line 549
    .line 550
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 551
    invoke-static {}, Lz0/a;->d()V

    .line 552
    .line 553
    .line 554
    return-object p0

    .line 555
    :catchall_1
    move-exception p0

    .line 556
    invoke-static {}, Lz0/a;->d()V

    .line 557
    .line 558
    .line 559
    throw p0
.end method
