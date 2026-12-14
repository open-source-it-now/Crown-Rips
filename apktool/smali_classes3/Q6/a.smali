.class public final LQ6/a;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000c8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "LQ6/a;",
        "Lh7/c;",
        "<init>",
        "()V",
        "LR6/g;",
        "type",
        "",
        "p",
        "(LR6/g;)V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Landroid/content/Context;",
        "n",
        "()Landroid/content/Context;",
        "context",
        "Landroid/os/Vibrator;",
        "o",
        "()Landroid/os/Vibrator;",
        "vibrator",
        "expo-haptics_release"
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

.method public static final synthetic m(LQ6/a;LR6/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LQ6/a;->p(LR6/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final n()Landroid/content/Context;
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

.method private final o()Landroid/os/Vibrator;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, LQ6/a;->n()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "vibrator_manager"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "null cannot be cast to non-null type android.os.VibratorManager"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, LW3/a;->a(Ljava/lang/Object;)Landroid/os/VibratorManager;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, LW3/b;->a(Landroid/os/VibratorManager;)Landroid/os/Vibrator;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    invoke-direct {p0}, LQ6/a;->n()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string v0, "vibrator"

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string v0, "null cannot be cast to non-null type android.os.Vibrator"

    .line 45
    .line 46
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast p0, Landroid/os/Vibrator;

    .line 50
    .line 51
    return-object p0
.end method

.method private final p(LR6/g;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LQ6/a;->o()Landroid/os/Vibrator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, LR6/g;->b()[J

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, LR6/g;->a()[I

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v1, -0x1

    .line 14
    invoke-static {v0, p1, v1}, Landroid/os/VibrationEffect;->createWaveform([J[II)Landroid/os/VibrationEffect;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Landroid/os/Vibrator;->vibrate(Landroid/os/VibrationEffect;)V

    .line 19
    .line 20
    .line 21
    return-void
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
    const-class v3, Lexpo/modules/haptics/HapticType;

    .line 6
    .line 7
    const-class v4, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ".ModuleDefinition"

    .line 22
    .line 23
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v5, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v6, "["

    .line 36
    .line 37
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v6, "ExpoModulesCore"

    .line 41
    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v6, "] "

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Lz0/a;->b(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :try_start_0
    new-instance v5, Lh7/d;

    .line 61
    .line 62
    invoke-direct {v5, v1}, Lh7/d;-><init>(Lh7/c;)V

    .line 63
    .line 64
    .line 65
    const-string v0, "ExpoHaptics"

    .line 66
    .line 67
    invoke-virtual {v5, v0}, Lh7/a;->r(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v6, "notificationAsync"

    .line 71
    .line 72
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 76
    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 77
    .line 78
    sget-object v8, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 79
    .line 80
    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 81
    .line 82
    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 83
    .line 84
    const-class v11, Lkotlin/Unit;

    .line 85
    .line 86
    const/4 v13, 0x0

    .line 87
    if-eqz v0, :cond_0

    .line 88
    .line 89
    :try_start_1
    new-instance v0, Le7/f;

    .line 90
    .line 91
    new-array v14, v13, [Lq7/b;

    .line 92
    .line 93
    new-instance v15, LQ6/a$b;

    .line 94
    .line 95
    invoke-direct {v15, v1}, LQ6/a$b;-><init>(LQ6/a;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {v0, v6, v14, v15}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 99
    .line 100
    .line 101
    goto/16 :goto_4

    .line 102
    .line 103
    :cond_0
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 104
    .line 105
    .line 106
    move-result-object v14

    .line 107
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 108
    .line 109
    new-instance v15, Lkotlin/Pair;

    .line 110
    .line 111
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 112
    .line 113
    .line 114
    move-result-object v12

    .line 115
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 116
    .line 117
    invoke-direct {v15, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Lq7/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 129
    .line 130
    if-eqz v0, :cond_1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_1
    :try_start_2
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 134
    .line 135
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 136
    .line 137
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    sget-object v12, LQ6/a$c;->a:LQ6/a$c;

    .line 142
    .line 143
    new-instance v13, Lr7/d;

    .line 144
    .line 145
    invoke-direct {v13, v0, v12}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 152
    goto :goto_0

    .line 153
    :catchall_0
    move-exception v0

    .line 154
    :try_start_3
    sget-object v12, Ll8/m;->b:Ll8/m$a;

    .line 155
    .line 156
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    :goto_0
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v12

    .line 168
    if-eqz v12, :cond_2

    .line 169
    .line 170
    const/4 v0, 0x0

    .line 171
    :cond_2
    check-cast v0, Lr7/d;

    .line 172
    .line 173
    if-eqz v0, :cond_3

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_3
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    :goto_1
    new-instance v12, Lq7/b;

    .line 185
    .line 186
    invoke-direct {v12, v0, v14}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 187
    .line 188
    .line 189
    move-object v0, v12

    .line 190
    :goto_2
    filled-new-array {v0}, [Lq7/b;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    new-instance v12, LQ6/a$d;

    .line 195
    .line 196
    invoke-direct {v12, v1}, LQ6/a$d;-><init>(LQ6/a;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v11, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v13

    .line 203
    if-eqz v13, :cond_4

    .line 204
    .line 205
    new-instance v13, Le7/l;

    .line 206
    .line 207
    invoke-direct {v13, v6, v0, v12}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 208
    .line 209
    .line 210
    :goto_3
    move-object v0, v13

    .line 211
    goto :goto_4

    .line 212
    :cond_4
    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v13

    .line 216
    if-eqz v13, :cond_5

    .line 217
    .line 218
    new-instance v13, Le7/h;

    .line 219
    .line 220
    invoke-direct {v13, v6, v0, v12}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 221
    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_5
    invoke-static {v11, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v13

    .line 228
    if-eqz v13, :cond_6

    .line 229
    .line 230
    new-instance v13, Le7/i;

    .line 231
    .line 232
    invoke-direct {v13, v6, v0, v12}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 233
    .line 234
    .line 235
    goto :goto_3

    .line 236
    :cond_6
    invoke-static {v11, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v13

    .line 240
    if-eqz v13, :cond_7

    .line 241
    .line 242
    new-instance v13, Le7/j;

    .line 243
    .line 244
    invoke-direct {v13, v6, v0, v12}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_7
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v13

    .line 252
    if-eqz v13, :cond_8

    .line 253
    .line 254
    new-instance v13, Le7/n;

    .line 255
    .line 256
    invoke-direct {v13, v6, v0, v12}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 257
    .line 258
    .line 259
    goto :goto_3

    .line 260
    :cond_8
    new-instance v13, Le7/s;

    .line 261
    .line 262
    invoke-direct {v13, v6, v0, v12}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 263
    .line 264
    .line 265
    goto :goto_3

    .line 266
    :goto_4
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 267
    .line 268
    .line 269
    move-result-object v12

    .line 270
    invoke-interface {v12, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    const-string v0, "selectionAsync"

    .line 274
    .line 275
    const/4 v6, 0x0

    .line 276
    new-array v12, v6, [Lq7/b;

    .line 277
    .line 278
    new-instance v6, LQ6/a$e;

    .line 279
    .line 280
    invoke-direct {v6, v1}, LQ6/a$e;-><init>(LQ6/a;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v11, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v13

    .line 287
    if-eqz v13, :cond_9

    .line 288
    .line 289
    new-instance v13, Le7/l;

    .line 290
    .line 291
    invoke-direct {v13, v0, v12, v6}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 292
    .line 293
    .line 294
    goto :goto_5

    .line 295
    :cond_9
    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v13

    .line 299
    if-eqz v13, :cond_a

    .line 300
    .line 301
    new-instance v13, Le7/h;

    .line 302
    .line 303
    invoke-direct {v13, v0, v12, v6}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 304
    .line 305
    .line 306
    goto :goto_5

    .line 307
    :cond_a
    invoke-static {v11, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v13

    .line 311
    if-eqz v13, :cond_b

    .line 312
    .line 313
    new-instance v13, Le7/i;

    .line 314
    .line 315
    invoke-direct {v13, v0, v12, v6}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 316
    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_b
    invoke-static {v11, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v13

    .line 323
    if-eqz v13, :cond_c

    .line 324
    .line 325
    new-instance v13, Le7/j;

    .line 326
    .line 327
    invoke-direct {v13, v0, v12, v6}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 328
    .line 329
    .line 330
    goto :goto_5

    .line 331
    :cond_c
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v13

    .line 335
    if-eqz v13, :cond_d

    .line 336
    .line 337
    new-instance v13, Le7/n;

    .line 338
    .line 339
    invoke-direct {v13, v0, v12, v6}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 340
    .line 341
    .line 342
    goto :goto_5

    .line 343
    :cond_d
    new-instance v13, Le7/s;

    .line 344
    .line 345
    invoke-direct {v13, v0, v12, v6}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 346
    .line 347
    .line 348
    :goto_5
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 349
    .line 350
    .line 351
    move-result-object v6

    .line 352
    invoke-interface {v6, v0, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    const-string v6, "impactAsync"

    .line 356
    .line 357
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-eqz v0, :cond_e

    .line 362
    .line 363
    new-instance v0, Le7/f;

    .line 364
    .line 365
    const/4 v4, 0x0

    .line 366
    new-array v7, v4, [Lq7/b;

    .line 367
    .line 368
    new-instance v4, LQ6/a$f;

    .line 369
    .line 370
    invoke-direct {v4, v1}, LQ6/a$f;-><init>(LQ6/a;)V

    .line 371
    .line 372
    .line 373
    invoke-direct {v0, v6, v7, v4}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 374
    .line 375
    .line 376
    goto/16 :goto_a

    .line 377
    .line 378
    :cond_e
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 379
    .line 380
    .line 381
    move-result-object v12

    .line 382
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 383
    .line 384
    new-instance v13, Lkotlin/Pair;

    .line 385
    .line 386
    invoke-static {v4}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 387
    .line 388
    .line 389
    move-result-object v14

    .line 390
    sget-object v15, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 391
    .line 392
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    check-cast v0, Lq7/b;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 404
    .line 405
    if-eqz v0, :cond_f

    .line 406
    .line 407
    goto :goto_8

    .line 408
    :cond_f
    :try_start_4
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 409
    .line 410
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 411
    .line 412
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    sget-object v13, LQ6/a$g;->a:LQ6/a$g;

    .line 417
    .line 418
    new-instance v14, Lr7/d;

    .line 419
    .line 420
    invoke-direct {v14, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 421
    .line 422
    .line 423
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 427
    goto :goto_6

    .line 428
    :catchall_1
    move-exception v0

    .line 429
    :try_start_5
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    .line 430
    .line 431
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    :goto_6
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v13

    .line 443
    if-eqz v13, :cond_10

    .line 444
    .line 445
    const/4 v0, 0x0

    .line 446
    :cond_10
    check-cast v0, Lr7/d;

    .line 447
    .line 448
    if-eqz v0, :cond_11

    .line 449
    .line 450
    goto :goto_7

    .line 451
    :cond_11
    invoke-static {v4}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    :goto_7
    new-instance v13, Lq7/b;

    .line 460
    .line 461
    invoke-direct {v13, v0, v12}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 462
    .line 463
    .line 464
    move-object v0, v13

    .line 465
    :goto_8
    filled-new-array {v0}, [Lq7/b;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    new-instance v12, LQ6/a$h;

    .line 470
    .line 471
    invoke-direct {v12, v1}, LQ6/a$h;-><init>(LQ6/a;)V

    .line 472
    .line 473
    .line 474
    invoke-static {v11, v10}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v10

    .line 478
    if-eqz v10, :cond_12

    .line 479
    .line 480
    new-instance v4, Le7/l;

    .line 481
    .line 482
    invoke-direct {v4, v6, v0, v12}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 483
    .line 484
    .line 485
    :goto_9
    move-object v0, v4

    .line 486
    goto :goto_a

    .line 487
    :cond_12
    invoke-static {v11, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    move-result v9

    .line 491
    if-eqz v9, :cond_13

    .line 492
    .line 493
    new-instance v4, Le7/h;

    .line 494
    .line 495
    invoke-direct {v4, v6, v0, v12}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 496
    .line 497
    .line 498
    goto :goto_9

    .line 499
    :cond_13
    invoke-static {v11, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-result v8

    .line 503
    if-eqz v8, :cond_14

    .line 504
    .line 505
    new-instance v4, Le7/i;

    .line 506
    .line 507
    invoke-direct {v4, v6, v0, v12}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 508
    .line 509
    .line 510
    goto :goto_9

    .line 511
    :cond_14
    invoke-static {v11, v7}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    move-result v7

    .line 515
    if-eqz v7, :cond_15

    .line 516
    .line 517
    new-instance v4, Le7/j;

    .line 518
    .line 519
    invoke-direct {v4, v6, v0, v12}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 520
    .line 521
    .line 522
    goto :goto_9

    .line 523
    :cond_15
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v4

    .line 527
    if-eqz v4, :cond_16

    .line 528
    .line 529
    new-instance v4, Le7/n;

    .line 530
    .line 531
    invoke-direct {v4, v6, v0, v12}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 532
    .line 533
    .line 534
    goto :goto_9

    .line 535
    :cond_16
    new-instance v4, Le7/s;

    .line 536
    .line 537
    invoke-direct {v4, v6, v0, v12}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 538
    .line 539
    .line 540
    goto :goto_9

    .line 541
    :goto_a
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 542
    .line 543
    .line 544
    move-result-object v4

    .line 545
    invoke-interface {v4, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    const-string v4, "performHapticsAsync"

    .line 549
    .line 550
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    move-result v0

    .line 554
    if-eqz v0, :cond_17

    .line 555
    .line 556
    new-instance v0, Le7/f;

    .line 557
    .line 558
    const/4 v6, 0x0

    .line 559
    new-array v2, v6, [Lq7/b;

    .line 560
    .line 561
    new-instance v3, LQ6/a$i;

    .line 562
    .line 563
    invoke-direct {v3, v1}, LQ6/a$i;-><init>(LQ6/a;)V

    .line 564
    .line 565
    .line 566
    invoke-direct {v0, v4, v2, v3}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 567
    .line 568
    .line 569
    goto/16 :goto_10

    .line 570
    .line 571
    :cond_17
    invoke-virtual {v5}, Li7/f;->m()Lq7/W;

    .line 572
    .line 573
    .line 574
    move-result-object v2

    .line 575
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 576
    .line 577
    new-instance v6, Lkotlin/Pair;

    .line 578
    .line 579
    invoke-static {v3}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 580
    .line 581
    .line 582
    move-result-object v7

    .line 583
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 584
    .line 585
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 589
    .line 590
    .line 591
    move-result-object v0

    .line 592
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    check-cast v0, Lq7/b;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 597
    .line 598
    if-eqz v0, :cond_18

    .line 599
    .line 600
    goto :goto_f

    .line 601
    :cond_18
    :try_start_6
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 602
    .line 603
    const/4 v6, 0x0

    .line 604
    const/4 v7, 0x0

    .line 605
    :try_start_7
    invoke-static {v3, v7, v6}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    sget-object v7, LQ6/a$j;->a:LQ6/a$j;

    .line 614
    .line 615
    new-instance v8, Lr7/d;

    .line 616
    .line 617
    invoke-direct {v8, v0, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 618
    .line 619
    .line 620
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 624
    goto :goto_c

    .line 625
    :catchall_2
    move-exception v0

    .line 626
    goto :goto_b

    .line 627
    :catchall_3
    move-exception v0

    .line 628
    const/4 v6, 0x0

    .line 629
    :goto_b
    :try_start_8
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 630
    .line 631
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    :goto_c
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 640
    .line 641
    .line 642
    move-result v7

    .line 643
    if-eqz v7, :cond_19

    .line 644
    .line 645
    move-object v12, v6

    .line 646
    goto :goto_d

    .line 647
    :cond_19
    move-object v12, v0

    .line 648
    :goto_d
    check-cast v12, Lr7/d;

    .line 649
    .line 650
    if-eqz v12, :cond_1a

    .line 651
    .line 652
    goto :goto_e

    .line 653
    :cond_1a
    invoke-static {v3}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 654
    .line 655
    .line 656
    move-result-object v0

    .line 657
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 658
    .line 659
    .line 660
    move-result-object v12

    .line 661
    :goto_e
    new-instance v0, Lq7/b;

    .line 662
    .line 663
    invoke-direct {v0, v12, v2}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 664
    .line 665
    .line 666
    :goto_f
    filled-new-array {v0}, [Lq7/b;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    new-instance v2, LQ6/a$a;

    .line 671
    .line 672
    invoke-direct {v2, v1}, LQ6/a$a;-><init>(LQ6/a;)V

    .line 673
    .line 674
    .line 675
    new-instance v1, Le7/s;

    .line 676
    .line 677
    invoke-direct {v1, v4, v0, v2}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 678
    .line 679
    .line 680
    move-object v0, v1

    .line 681
    :goto_10
    invoke-virtual {v5}, Li7/f;->k()Ljava/util/Map;

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    invoke-interface {v1, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    sget-object v1, Le7/m;->a:Le7/m;

    .line 689
    .line 690
    invoke-virtual {v0, v1}, Le7/g;->n(Le7/m;)Le7/g;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v5}, Lh7/a;->t()Lh7/e;

    .line 694
    .line 695
    .line 696
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 697
    invoke-static {}, Lz0/a;->d()V

    .line 698
    .line 699
    .line 700
    return-object v0

    .line 701
    :catchall_4
    move-exception v0

    .line 702
    invoke-static {}, Lz0/a;->d()V

    .line 703
    .line 704
    .line 705
    throw v0
.end method
