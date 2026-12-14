.class public final Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 22

    .line 1
    new-instance v6, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;->a:Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;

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
    sget-object v4, Lh8/u;->m:Lh8/p$a;

    .line 45
    .line 46
    const/4 v8, 0x1

    .line 47
    const/4 v9, 0x0

    .line 48
    const-string v1, "backgroundColor"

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
    const-class v1, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 72
    .line 73
    const/4 v14, 0x1

    .line 74
    const/4 v15, 0x0

    .line 75
    invoke-static {v1, v14, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const-string v1, "image"

    .line 80
    .line 81
    const/4 v5, 0x1

    .line 82
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 83
    .line 84
    .line 85
    move-object/from16 v16, v0

    .line 86
    .line 87
    new-instance v0, Lh8/m;

    .line 88
    .line 89
    new-instance v1, Lh8/h;

    .line 90
    .line 91
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 96
    .line 97
    .line 98
    filled-new-array {v1}, [Lh8/h;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    const-class v1, Lexpo/modules/updates/reloadscreen/ImageResizeMode;

    .line 103
    .line 104
    invoke-static {v1, v14, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    const-string v1, "imageResizeMode"

    .line 109
    .line 110
    const/4 v5, 0x2

    .line 111
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 112
    .line 113
    .line 114
    move-object/from16 v17, v0

    .line 115
    .line 116
    new-instance v0, Lh8/m;

    .line 117
    .line 118
    new-instance v1, Lh8/h;

    .line 119
    .line 120
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 125
    .line 126
    .line 127
    filled-new-array {v1}, [Lh8/h;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    sget-object v4, Lh8/u;->o:Lh8/p$a;

    .line 132
    .line 133
    const-string v1, "imageFullScreen"

    .line 134
    .line 135
    const/4 v5, 0x3

    .line 136
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 137
    .line 138
    .line 139
    move-object/from16 v18, v0

    .line 140
    .line 141
    new-instance v0, Lh8/m;

    .line 142
    .line 143
    new-instance v1, Lh8/h;

    .line 144
    .line 145
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 150
    .line 151
    .line 152
    filled-new-array {v1}, [Lh8/h;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    const-string v1, "fade"

    .line 157
    .line 158
    const/4 v5, 0x4

    .line 159
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 160
    .line 161
    .line 162
    move-object/from16 v19, v0

    .line 163
    .line 164
    new-instance v0, Lh8/m;

    .line 165
    .line 166
    new-instance v1, Lh8/h;

    .line 167
    .line 168
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 173
    .line 174
    .line 175
    filled-new-array {v1}, [Lh8/h;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    const-class v1, Lexpo/modules/updates/reloadscreen/SpinnerOptions;

    .line 180
    .line 181
    invoke-static {v1, v14, v15}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    const-string v1, "spinner"

    .line 186
    .line 187
    const/4 v5, 0x5

    .line 188
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 189
    .line 190
    .line 191
    move-object v5, v0

    .line 192
    move-object v6, v2

    .line 193
    move-object v0, v13

    .line 194
    move-object/from16 v1, v16

    .line 195
    .line 196
    move-object/from16 v2, v17

    .line 197
    .line 198
    move-object/from16 v3, v18

    .line 199
    .line 200
    move-object/from16 v4, v19

    .line 201
    .line 202
    filled-new-array/range {v0 .. v5}, [Lh8/m;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    new-instance v12, Lh8/j;

    .line 207
    .line 208
    const-string v0, "component1"

    .line 209
    .line 210
    invoke-direct {v12, v0, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 211
    .line 212
    .line 213
    new-instance v13, Lh8/j;

    .line 214
    .line 215
    const-string v0, "component2"

    .line 216
    .line 217
    invoke-direct {v13, v0, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 218
    .line 219
    .line 220
    new-instance v14, Lh8/j;

    .line 221
    .line 222
    const-string v0, "component3"

    .line 223
    .line 224
    invoke-direct {v14, v0, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 225
    .line 226
    .line 227
    new-instance v15, Lh8/j;

    .line 228
    .line 229
    const-string v0, "component4"

    .line 230
    .line 231
    invoke-direct {v15, v0, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 232
    .line 233
    .line 234
    new-instance v0, Lh8/j;

    .line 235
    .line 236
    const-string v1, "component5"

    .line 237
    .line 238
    invoke-direct {v0, v1, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 239
    .line 240
    .line 241
    new-instance v1, Lh8/j;

    .line 242
    .line 243
    const-string v2, "component6"

    .line 244
    .line 245
    invoke-direct {v1, v2, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 246
    .line 247
    .line 248
    new-instance v2, Lh8/j;

    .line 249
    .line 250
    const-string v4, "copy"

    .line 251
    .line 252
    invoke-direct {v2, v4, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 253
    .line 254
    .line 255
    new-instance v4, Lh8/j;

    .line 256
    .line 257
    const-string v5, "toString"

    .line 258
    .line 259
    invoke-direct {v4, v5, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 260
    .line 261
    .line 262
    new-instance v5, Lh8/j;

    .line 263
    .line 264
    const-string v7, "hashCode"

    .line 265
    .line 266
    invoke-direct {v5, v7, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 267
    .line 268
    .line 269
    new-instance v7, Lh8/j;

    .line 270
    .line 271
    const-string v8, "equals"

    .line 272
    .line 273
    invoke-direct {v7, v8, v6}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 274
    .line 275
    .line 276
    move-object/from16 v16, v0

    .line 277
    .line 278
    move-object/from16 v17, v1

    .line 279
    .line 280
    move-object/from16 v18, v2

    .line 281
    .line 282
    move-object/from16 v19, v4

    .line 283
    .line 284
    move-object/from16 v20, v5

    .line 285
    .line 286
    move-object/from16 v21, v7

    .line 287
    .line 288
    filled-new-array/range {v12 .. v21}, [Lh8/j;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    const/4 v5, 0x0

    .line 293
    const-class v1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 294
    .line 295
    move-object v0, v10

    .line 296
    move-object v2, v11

    .line 297
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 298
    .line 299
    .line 300
    sput-object v0, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;->b:Lh8/k;

    .line 301
    .line 302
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
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenOptions"

    .line 2
    .line 3
    if-eqz p2, :cond_5

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_4

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_3

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-eq p2, v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-eq p2, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    if-ne p2, v0, :cond_0

    .line 19
    .line 20
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 24
    .line 25
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->getSpinner()Lexpo/modules/updates/reloadscreen/SpinnerOptions;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 31
    .line 32
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 44
    .line 45
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->getFade()Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 54
    .line 55
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->getImageFullScreen()Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 64
    .line 65
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->getImageResizeMode()Lexpo/modules/updates/reloadscreen/ImageResizeMode;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_4
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 74
    .line 75
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->getImage()Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 84
    .line 85
    invoke-virtual {p1}, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->getBackgroundColor()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.updates.reloadscreen.ReloadScreenOptions"

    .line 2
    .line 3
    if-eqz p2, :cond_5

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_4

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_3

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-eq p2, v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-eq p2, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    if-ne p2, v0, :cond_0

    .line 19
    .line 20
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 24
    .line 25
    check-cast p3, Lexpo/modules/updates/reloadscreen/SpinnerOptions;

    .line 26
    .line 27
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->spinner:Lexpo/modules/updates/reloadscreen/SpinnerOptions;

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 31
    .line 32
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 44
    .line 45
    check-cast p3, Ljava/lang/Boolean;

    .line 46
    .line 47
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->fade:Ljava/lang/Boolean;

    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 54
    .line 55
    check-cast p3, Ljava/lang/Boolean;

    .line 56
    .line 57
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->imageFullScreen:Ljava/lang/Boolean;

    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 64
    .line 65
    check-cast p3, Lexpo/modules/updates/reloadscreen/ImageResizeMode;

    .line 66
    .line 67
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->imageResizeMode:Lexpo/modules/updates/reloadscreen/ImageResizeMode;

    .line 68
    .line 69
    return-void

    .line 70
    :cond_4
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 74
    .line 75
    check-cast p3, Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 76
    .line 77
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->image:Lexpo/modules/updates/reloadscreen/ReloadScreenImageSource;

    .line 78
    .line 79
    return-void

    .line 80
    :cond_5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 84
    .line 85
    check-cast p3, Ljava/lang/String;

    .line 86
    .line 87
    iput-object p3, p1, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;->backgroundColor:Ljava/lang/String;

    .line 88
    .line 89
    return-void
.end method
