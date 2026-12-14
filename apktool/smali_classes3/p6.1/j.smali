.class final Lp6/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:Lp6/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp6/j;

    .line 2
    .line 3
    invoke-direct {v0}, Lp6/j;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp6/j;->a:Lp6/j;

    .line 7
    .line 8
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

.method private final a(I)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 p0, 0x64

    .line 2
    .line 3
    if-eq p1, p0, :cond_8

    .line 4
    .line 5
    const/16 p0, 0x7d

    .line 6
    .line 7
    if-eq p1, p0, :cond_7

    .line 8
    .line 9
    const/16 p0, 0xc8

    .line 10
    .line 11
    if-eq p1, p0, :cond_6

    .line 12
    .line 13
    const/16 p0, 0xe6

    .line 14
    .line 15
    if-eq p1, p0, :cond_5

    .line 16
    .line 17
    const/16 p0, 0x12c

    .line 18
    .line 19
    if-eq p1, p0, :cond_4

    .line 20
    .line 21
    const/16 p0, 0x145

    .line 22
    .line 23
    if-eq p1, p0, :cond_3

    .line 24
    .line 25
    const/16 p0, 0x15e

    .line 26
    .line 27
    if-eq p1, p0, :cond_2

    .line 28
    .line 29
    const/16 p0, 0x190

    .line 30
    .line 31
    if-eq p1, p0, :cond_1

    .line 32
    .line 33
    const/16 p0, 0x3e8

    .line 34
    .line 35
    if-eq p1, p0, :cond_0

    .line 36
    .line 37
    new-instance p0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v0, "importance_"

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_0
    const-string p0, "gone"

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_1
    const-string p0, "cached"

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    const-string p0, "cant_save_state"

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3
    const-string p0, "top_sleeping"

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    const-string p0, "service"

    .line 68
    .line 69
    return-object p0

    .line 70
    :cond_5
    const-string p0, "perceptible"

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_6
    const-string p0, "visible"

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_7
    const-string p0, "foreground_service"

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_8
    const-string p0, "foreground"

    .line 80
    .line 81
    return-object p0
.end method

.method private final c(I)Ljava/lang/String;
    .locals 1

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v0, "reason_"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :pswitch_0
    const-string p0, "package_updated"

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_1
    const-string p0, "package_state_change"

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_2
    const-string p0, "freezer"

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_3
    const-string p0, "other"

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_4
    const-string p0, "dependency_died"

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_5
    const-string p0, "user_stopped"

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_6
    const-string p0, "user_requested"

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_7
    const-string p0, "excessive_resource_usage"

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_8
    const-string p0, "permission_change"

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_9
    const-string p0, "initialization_failure"

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_a
    const-string p0, "anr"

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_b
    const-string p0, "crash_native"

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_c
    const-string p0, "crash"

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_d
    const-string p0, "low_memory"

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_e
    const-string p0, "signaled"

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_f
    const-string p0, "exit_self"

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_10
    const-string p0, "unknown"

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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


# virtual methods
.method public final b(Landroid/content/Context;JI)Ljava/util/Map;
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "context"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "activity"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    instance-of v2, v1, Landroid/app/ActivityManager;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    check-cast v1, Landroid/app/ActivityManager;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v1, v3

    .line 23
    :goto_0
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lp6/l;->a()Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/16 v4, 0x10

    .line 39
    .line 40
    const/4 v5, 0x1

    .line 41
    move/from16 v6, p4

    .line 42
    .line 43
    invoke-static {v6, v5, v4}, Lkotlin/ranges/f;->k(III)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    const/4 v6, 0x0

    .line 48
    invoke-static {v1, v0, v6, v4}, LO0/c;->a(Landroid/app/ActivityManager;Ljava/lang/String;II)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "getHistoricalProcessExitReasons(...)"

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance v1, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_3

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-static {v4}, LO0/d;->a(Ljava/lang/Object;)Landroid/app/ApplicationExitInfo;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    invoke-static {v7}, Lp6/e;->a(Landroid/app/ApplicationExitInfo;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v7

    .line 84
    cmp-long v7, v7, p2

    .line 85
    .line 86
    if-ltz v7, :cond_2

    .line 87
    .line 88
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 93
    .line 94
    const/16 v4, 0xa

    .line 95
    .line 96
    invoke-static {v1, v4}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_6

    .line 112
    .line 113
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-static {v4}, LO0/d;->a(Ljava/lang/Object;)Landroid/app/ApplicationExitInfo;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    const-string v7, "process"

    .line 122
    .line 123
    invoke-static {v4}, Lp6/g;->a(Landroid/app/ApplicationExitInfo;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-static {v7, v8}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    invoke-static {v4}, Lp6/g;->a(Landroid/app/ApplicationExitInfo;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    invoke-static {v7, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    if-nez v7, :cond_5

    .line 140
    .line 141
    invoke-static {v4}, Lp6/g;->a(Landroid/app/ApplicationExitInfo;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    const-string v8, "getProcessName(...)"

    .line 146
    .line 147
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    new-instance v8, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v10, ":"

    .line 159
    .line 160
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    const/4 v10, 0x2

    .line 168
    invoke-static {v7, v8, v6, v10, v3}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-eqz v7, :cond_4

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_4
    move v7, v6

    .line 176
    goto :goto_4

    .line 177
    :cond_5
    :goto_3
    move v7, v5

    .line 178
    :goto_4
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    const-string v8, "own"

    .line 183
    .line 184
    invoke-static {v8, v7}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    invoke-static {v4}, Lp6/h;->a(Landroid/app/ApplicationExitInfo;)I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    const-string v8, "pid"

    .line 197
    .line 198
    invoke-static {v8, v7}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 199
    .line 200
    .line 201
    move-result-object v11

    .line 202
    sget-object v7, Lp6/j;->a:Lp6/j;

    .line 203
    .line 204
    invoke-static {v4}, LO0/e;->a(Landroid/app/ApplicationExitInfo;)I

    .line 205
    .line 206
    .line 207
    move-result v8

    .line 208
    invoke-direct {v7, v8}, Lp6/j;->c(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v8

    .line 212
    const-string v12, "reason"

    .line 213
    .line 214
    invoke-static {v12, v8}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 215
    .line 216
    .line 217
    move-result-object v12

    .line 218
    invoke-static {v4}, Lp6/i;->a(Landroid/app/ApplicationExitInfo;)I

    .line 219
    .line 220
    .line 221
    move-result v8

    .line 222
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    const-string v13, "status"

    .line 227
    .line 228
    invoke-static {v13, v8}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    const-string v8, "description"

    .line 233
    .line 234
    invoke-static {v4}, Lp6/a;->a(Landroid/app/ApplicationExitInfo;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v14

    .line 238
    invoke-static {v8, v14}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 239
    .line 240
    .line 241
    move-result-object v14

    .line 242
    invoke-static {v4}, Lp6/b;->a(Landroid/app/ApplicationExitInfo;)I

    .line 243
    .line 244
    .line 245
    move-result v8

    .line 246
    invoke-direct {v7, v8}, Lp6/j;->a(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    const-string v8, "importance"

    .line 251
    .line 252
    invoke-static {v8, v7}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 253
    .line 254
    .line 255
    move-result-object v15

    .line 256
    invoke-static {v4}, Lp6/c;->a(Landroid/app/ApplicationExitInfo;)J

    .line 257
    .line 258
    .line 259
    move-result-wide v7

    .line 260
    long-to-double v7, v7

    .line 261
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 262
    .line 263
    .line 264
    move-result-object v7

    .line 265
    const-string v8, "pssKb"

    .line 266
    .line 267
    invoke-static {v8, v7}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 268
    .line 269
    .line 270
    move-result-object v16

    .line 271
    invoke-static {v4}, Lp6/d;->a(Landroid/app/ApplicationExitInfo;)J

    .line 272
    .line 273
    .line 274
    move-result-wide v7

    .line 275
    long-to-double v7, v7

    .line 276
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    const-string v8, "rssKb"

    .line 281
    .line 282
    invoke-static {v8, v7}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 283
    .line 284
    .line 285
    move-result-object v17

    .line 286
    invoke-static {v4}, Lp6/e;->a(Landroid/app/ApplicationExitInfo;)J

    .line 287
    .line 288
    .line 289
    move-result-wide v7

    .line 290
    long-to-double v7, v7

    .line 291
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    const-string v7, "timestamp"

    .line 296
    .line 297
    invoke-static {v7, v4}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 298
    .line 299
    .line 300
    move-result-object v18

    .line 301
    filled-new-array/range {v9 .. v18}, [Lkotlin/Pair;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    invoke-static {v4}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 306
    .line 307
    .line 308
    move-result-object v4

    .line 309
    invoke-interface {v0, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    goto/16 :goto_2

    .line 313
    .line 314
    :cond_6
    const-string v1, "supported"

    .line 315
    .line 316
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 317
    .line 318
    invoke-static {v1, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-static {}, Lp6/f;->a()Z

    .line 323
    .line 324
    .line 325
    move-result v2

    .line 326
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    const-string v3, "lmkReported"

    .line 331
    .line 332
    invoke-static {v3, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    const-string v3, "exits"

    .line 337
    .line 338
    invoke-static {v3, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    filled-new-array {v1, v2, v0}, [Lkotlin/Pair;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-static {v0}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    return-object v0
.end method
