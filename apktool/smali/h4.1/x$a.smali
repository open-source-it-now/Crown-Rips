.class public final Lh4/x$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh4/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh4/x$a$a;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lh4/x$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReadableMap;Landroid/content/Context;)Lh4/r;
    .locals 13

    .line 1
    const-string p0, "gradientMap"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "context"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "shape"

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    move-object v0, p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-interface {v0, p0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    sget-object v0, Lh4/x$d;->a:Lh4/x$d$a;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Lh4/x$d$a;->a(Ljava/lang/String;)Lh4/x$d;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object p0, v1

    .line 39
    :goto_1
    const-string v0, "size"

    .line 40
    .line 41
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    move-object v2, p1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    move-object v2, v1

    .line 50
    :goto_2
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x2

    .line 52
    if-eqz v2, :cond_6

    .line 53
    .line 54
    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    sget-object v6, Lh4/x$a$a;->a:[I

    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    aget v5, v6, v5

    .line 65
    .line 66
    const/4 v6, 0x1

    .line 67
    if-eq v5, v6, :cond_5

    .line 68
    .line 69
    if-eq v5, v4, :cond_3

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_3
    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    const-string v2, "x"

    .line 79
    .line 80
    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    const-string v6, "y"

    .line 85
    .line 86
    if-eqz v5, :cond_4

    .line 87
    .line 88
    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_4

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    move-object v0, v1

    .line 96
    :goto_3
    if-eqz v0, :cond_6

    .line 97
    .line 98
    sget-object v5, Lcom/facebook/react/uimanager/v;->c:Lcom/facebook/react/uimanager/v$a;

    .line 99
    .line 100
    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-static {v5, v2, v3, v4, v1}, Lcom/facebook/react/uimanager/v$a;->b(Lcom/facebook/react/uimanager/v$a;Lcom/facebook/react/bridge/Dynamic;ZILjava/lang/Object;)Lcom/facebook/react/uimanager/v;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v0, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v5, v0, v3, v4, v1}, Lcom/facebook/react/uimanager/v$a;->b(Lcom/facebook/react/uimanager/v$a;Lcom/facebook/react/bridge/Dynamic;ZILjava/lang/Object;)Lcom/facebook/react/uimanager/v;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-eqz v2, :cond_6

    .line 117
    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    new-instance v5, Lh4/x$b$a;

    .line 121
    .line 122
    invoke-direct {v5, v2, v0}, Lh4/x$b$a;-><init>(Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;)V

    .line 123
    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_5
    sget-object v5, Lh4/x$b$c;->b:Lh4/x$b$c$a;

    .line 127
    .line 128
    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v5, v0}, Lh4/x$b$c$a;->a(Ljava/lang/String;)Lh4/x$b$c;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    new-instance v2, Lh4/x$b$b;

    .line 139
    .line 140
    invoke-direct {v2, v0}, Lh4/x$b$b;-><init>(Lh4/x$b$c;)V

    .line 141
    .line 142
    .line 143
    move-object v5, v2

    .line 144
    goto :goto_5

    .line 145
    :cond_6
    :goto_4
    move-object v5, v1

    .line 146
    :goto_5
    const-string v0, "position"

    .line 147
    .line 148
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_7

    .line 153
    .line 154
    move-object v2, p1

    .line 155
    goto :goto_6

    .line 156
    :cond_7
    move-object v2, v1

    .line 157
    :goto_6
    if-eqz v2, :cond_c

    .line 158
    .line 159
    invoke-interface {v2, v0}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    if-nez v2, :cond_8

    .line 164
    .line 165
    return-object v1

    .line 166
    :cond_8
    const-string v6, "top"

    .line 167
    .line 168
    invoke-interface {v2, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-eqz v7, :cond_9

    .line 173
    .line 174
    invoke-interface {v2, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    sget-object v7, Lcom/facebook/react/uimanager/v;->c:Lcom/facebook/react/uimanager/v$a;

    .line 179
    .line 180
    invoke-static {v7, v6, v3, v4, v1}, Lcom/facebook/react/uimanager/v$a;->b(Lcom/facebook/react/uimanager/v$a;Lcom/facebook/react/bridge/Dynamic;ZILjava/lang/Object;)Lcom/facebook/react/uimanager/v;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    move-object v7, v1

    .line 185
    goto :goto_7

    .line 186
    :cond_9
    const-string v6, "bottom"

    .line 187
    .line 188
    invoke-interface {v2, v6}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    if-eqz v7, :cond_b

    .line 193
    .line 194
    invoke-interface {v2, v6}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    sget-object v7, Lcom/facebook/react/uimanager/v;->c:Lcom/facebook/react/uimanager/v$a;

    .line 199
    .line 200
    invoke-static {v7, v6, v3, v4, v1}, Lcom/facebook/react/uimanager/v$a;->b(Lcom/facebook/react/uimanager/v$a;Lcom/facebook/react/bridge/Dynamic;ZILjava/lang/Object;)Lcom/facebook/react/uimanager/v;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    move-object v7, v6

    .line 205
    move-object v6, v1

    .line 206
    :goto_7
    const-string v8, "left"

    .line 207
    .line 208
    invoke-interface {v2, v8}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 209
    .line 210
    .line 211
    move-result v9

    .line 212
    if-eqz v9, :cond_a

    .line 213
    .line 214
    invoke-interface {v2, v8}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    sget-object v8, Lcom/facebook/react/uimanager/v;->c:Lcom/facebook/react/uimanager/v$a;

    .line 219
    .line 220
    invoke-static {v8, v2, v3, v4, v1}, Lcom/facebook/react/uimanager/v$a;->b(Lcom/facebook/react/uimanager/v$a;Lcom/facebook/react/bridge/Dynamic;ZILjava/lang/Object;)Lcom/facebook/react/uimanager/v;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    move-object v8, v1

    .line 225
    goto :goto_8

    .line 226
    :cond_a
    const-string v8, "right"

    .line 227
    .line 228
    invoke-interface {v2, v8}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    if-eqz v9, :cond_b

    .line 233
    .line 234
    invoke-interface {v2, v8}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    sget-object v8, Lcom/facebook/react/uimanager/v;->c:Lcom/facebook/react/uimanager/v$a;

    .line 239
    .line 240
    invoke-static {v8, v2, v3, v4, v1}, Lcom/facebook/react/uimanager/v$a;->b(Lcom/facebook/react/uimanager/v$a;Lcom/facebook/react/bridge/Dynamic;ZILjava/lang/Object;)Lcom/facebook/react/uimanager/v;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    move-object v8, v2

    .line 245
    move-object v2, v1

    .line 246
    :goto_8
    new-instance v9, Lh4/x$c;

    .line 247
    .line 248
    invoke-direct {v9, v6, v2, v8, v7}, Lh4/x$c;-><init>(Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;Lcom/facebook/react/uimanager/v;)V

    .line 249
    .line 250
    .line 251
    goto :goto_9

    .line 252
    :cond_b
    return-object v1

    .line 253
    :cond_c
    move-object v9, v1

    .line 254
    :goto_9
    const-string v2, "colorStops"

    .line 255
    .line 256
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    if-eqz v6, :cond_d

    .line 261
    .line 262
    goto :goto_a

    .line 263
    :cond_d
    move-object p1, v1

    .line 264
    :goto_a
    if-eqz p1, :cond_13

    .line 265
    .line 266
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    if-nez p1, :cond_e

    .line 271
    .line 272
    return-object v1

    .line 273
    :cond_e
    new-instance v2, Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 280
    .line 281
    .line 282
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 283
    .line 284
    .line 285
    move-result v6

    .line 286
    move v7, v3

    .line 287
    :goto_b
    if-ge v7, v6, :cond_14

    .line 288
    .line 289
    invoke-interface {p1, v7}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    if-nez v8, :cond_f

    .line 294
    .line 295
    goto :goto_e

    .line 296
    :cond_f
    const-string v10, "color"

    .line 297
    .line 298
    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 299
    .line 300
    .line 301
    move-result v11

    .line 302
    if-eqz v11, :cond_12

    .line 303
    .line 304
    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    .line 305
    .line 306
    .line 307
    move-result v11

    .line 308
    if-eqz v11, :cond_10

    .line 309
    .line 310
    goto :goto_c

    .line 311
    :cond_10
    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    .line 312
    .line 313
    .line 314
    move-result-object v11

    .line 315
    sget-object v12, Lcom/facebook/react/bridge/ReadableType;->Map:Lcom/facebook/react/bridge/ReadableType;

    .line 316
    .line 317
    if-ne v11, v12, :cond_11

    .line 318
    .line 319
    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 320
    .line 321
    .line 322
    move-result-object v10

    .line 323
    invoke-static {v10, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 324
    .line 325
    .line 326
    move-result-object v10

    .line 327
    goto :goto_d

    .line 328
    :cond_11
    invoke-interface {v8, v10}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 329
    .line 330
    .line 331
    move-result v10

    .line 332
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    .line 334
    .line 335
    move-result-object v10

    .line 336
    goto :goto_d

    .line 337
    :cond_12
    :goto_c
    move-object v10, v1

    .line 338
    :goto_d
    sget-object v11, Lcom/facebook/react/uimanager/v;->c:Lcom/facebook/react/uimanager/v$a;

    .line 339
    .line 340
    invoke-interface {v8, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 341
    .line 342
    .line 343
    move-result-object v8

    .line 344
    invoke-static {v11, v8, v3, v4, v1}, Lcom/facebook/react/uimanager/v$a;->b(Lcom/facebook/react/uimanager/v$a;Lcom/facebook/react/bridge/Dynamic;ZILjava/lang/Object;)Lcom/facebook/react/uimanager/v;

    .line 345
    .line 346
    .line 347
    move-result-object v8

    .line 348
    new-instance v11, Lh4/n;

    .line 349
    .line 350
    invoke-direct {v11, v10, v8}, Lh4/n;-><init>(Ljava/lang/Integer;Lcom/facebook/react/uimanager/v;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    :goto_e
    add-int/lit8 v7, v7, 0x1

    .line 357
    .line 358
    goto :goto_b

    .line 359
    :cond_13
    move-object v2, v1

    .line 360
    :cond_14
    if-eqz p0, :cond_15

    .line 361
    .line 362
    if-eqz v5, :cond_15

    .line 363
    .line 364
    if-eqz v9, :cond_15

    .line 365
    .line 366
    if-eqz v2, :cond_15

    .line 367
    .line 368
    new-instance p1, Lh4/x;

    .line 369
    .line 370
    invoke-direct {p1, p0, v5, v9, v2}, Lh4/x;-><init>(Lh4/x$d;Lh4/x$b;Lh4/x$c;Ljava/util/List;)V

    .line 371
    .line 372
    .line 373
    return-object p1

    .line 374
    :cond_15
    return-object v1
.end method
