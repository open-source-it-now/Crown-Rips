.class public final LU7/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU7/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU7/a$a;
    }
.end annotation


# static fields
.field public static final p:LU7/a$a;

.field private static final q:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lexpo/modules/updates/d;

.field private final c:Ljava/io/File;

.field private final d:LV7/h;

.field private final e:La8/h;

.field private final f:LW7/g;

.field private final g:LP9/O;

.field private final h:Z

.field private final i:LV7/k;

.field private j:LQ7/d;

.field private k:Ljava/lang/String;

.field private l:Ljava/lang/String;

.field private m:Ljava/util/Map;

.field private n:Ljava/lang/Exception;

.field private o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU7/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU7/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LU7/a;->p:LU7/a$a;

    .line 8
    .line 9
    const-class v0, LU7/a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LU7/a;->q:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lexpo/modules/updates/d;Ljava/io/File;LV7/h;La8/h;LW7/g;LP9/O;Z)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "updatesDirectory"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fileDownloader"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "selectionPolicy"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LU7/a;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, LU7/a;->b:Lexpo/modules/updates/d;

    .line 4
    iput-object p3, p0, LU7/a;->c:Ljava/io/File;

    .line 5
    iput-object p4, p0, LU7/a;->d:LV7/h;

    .line 6
    iput-object p5, p0, LU7/a;->e:La8/h;

    .line 7
    iput-object p6, p0, LU7/a;->f:LW7/g;

    .line 8
    iput-object p7, p0, LU7/a;->g:LP9/O;

    .line 9
    iput-boolean p8, p0, LU7/a;->h:Z

    .line 10
    new-instance p1, LV7/k;

    invoke-direct {p1}, LV7/k;-><init>()V

    iput-object p1, p0, LU7/a;->i:LV7/k;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lexpo/modules/updates/d;Ljava/io/File;LV7/h;La8/h;LW7/g;LP9/O;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 10

    move/from16 v0, p9

    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move v9, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    goto :goto_1

    :cond_0
    move/from16 v9, p8

    goto :goto_0

    .line 11
    :goto_1
    invoke-direct/range {v1 .. v9}, LU7/a;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;Ljava/io/File;LV7/h;La8/h;LW7/g;LP9/O;Z)V

    return-void
.end method

.method private final a()Ljava/util/Map;
    .locals 13

    .line 1
    sget-object v0, LX7/a;->a:LX7/a;

    .line 2
    .line 3
    iget-object v1, p0, LU7/a;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, LU7/a;->b:Lexpo/modules/updates/d;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LX7/a;->b(Landroid/content/Context;Lexpo/modules/updates/d;)LX7/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, LX7/d;->b()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_1
    iget-object v1, p0, LU7/a;->f:LW7/g;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    new-instance v3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v4, "embeddedAssetFileMap: embeddedAssets count = "

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x2

    .line 48
    invoke-static {v1, v2, v3, v4, v3}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_7

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, LQ7/a;

    .line 71
    .line 72
    invoke-virtual {v2}, LQ7/a;->t()Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_2

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    iget-boolean v5, p0, LU7/a;->h:Z

    .line 80
    .line 81
    const-string v6, "embeddedAssetFileMap: no file for "

    .line 82
    .line 83
    const-string v7, "Missing embedded asset"

    .line 84
    .line 85
    const-string v8, " => "

    .line 86
    .line 87
    const-string v9, "embeddedAssetFileMap: "

    .line 88
    .line 89
    const-string v10, ","

    .line 90
    .line 91
    if-nez v5, :cond_4

    .line 92
    .line 93
    sget-object v5, Lc8/a;->a:Lc8/a;

    .line 94
    .line 95
    invoke-virtual {v5, v2}, Lc8/a;->a(LQ7/a;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    if-eqz v5, :cond_3

    .line 100
    .line 101
    invoke-virtual {v2, v5}, LQ7/a;->F(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {v1, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    iget-object v5, p0, LU7/a;->f:LW7/g;

    .line 108
    .line 109
    invoke-virtual {v2}, LQ7/a;->j()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-virtual {v2}, LQ7/a;->r()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    new-instance v11, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-static {v5, v2, v3, v4, v3}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_3
    new-instance v5, Ljava/lang/Exception;

    .line 153
    .line 154
    invoke-direct {v5, v7}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iget-object v7, p0, LU7/a;->f:LW7/g;

    .line 158
    .line 159
    invoke-virtual {v2}, LQ7/a;->j()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-virtual {v2}, LQ7/a;->r()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    new-instance v9, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    sget-object v6, LW7/b;->o:LW7/b;

    .line 189
    .line 190
    invoke-virtual {v7, v2, v5, v6}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 191
    .line 192
    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :cond_4
    sget-object v5, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 196
    .line 197
    invoke-virtual {v5, v2}, Lexpo/modules/updates/g;->c(LQ7/a;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    invoke-virtual {v2, v5}, LQ7/a;->F(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    new-instance v11, Ljava/io/File;

    .line 205
    .line 206
    iget-object v12, p0, LU7/a;->c:Ljava/io/File;

    .line 207
    .line 208
    invoke-direct {v11, v12, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    if-nez v5, :cond_5

    .line 216
    .line 217
    iget-object v5, p0, LU7/a;->i:LV7/k;

    .line 218
    .line 219
    iget-object v12, p0, LU7/a;->a:Landroid/content/Context;

    .line 220
    .line 221
    invoke-virtual {v5, v2, v11, v12}, LV7/k;->a(LQ7/a;Ljava/io/File;Landroid/content/Context;)[B

    .line 222
    .line 223
    .line 224
    :cond_5
    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_6

    .line 229
    .line 230
    invoke-static {v11}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-interface {v1, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    iget-object v5, p0, LU7/a;->f:LW7/g;

    .line 242
    .line 243
    invoke-virtual {v2}, LQ7/a;->j()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    invoke-virtual {v2}, LQ7/a;->r()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    new-instance v11, Ljava/lang/StringBuilder;

    .line 256
    .line 257
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    invoke-static {v5, v2, v3, v4, v3}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    goto/16 :goto_0

    .line 286
    .line 287
    :cond_6
    new-instance v5, Ljava/lang/Exception;

    .line 288
    .line 289
    invoke-direct {v5, v7}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    iget-object v7, p0, LU7/a;->f:LW7/g;

    .line 293
    .line 294
    invoke-virtual {v2}, LQ7/a;->j()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    invoke-virtual {v2}, LQ7/a;->r()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    new-instance v9, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    sget-object v6, LW7/b;->o:LW7/b;

    .line 324
    .line 325
    invoke-virtual {v7, v2, v5, v6}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 326
    .line 327
    .line 328
    goto/16 :goto_0

    .line 329
    .line 330
    :cond_7
    return-object v1
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LQ7/d;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->j:LQ7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LU7/a;->m:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LU7/a;->e()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final g(LQ7/a;Lexpo/modules/updates/db/UpdatesDatabase;LX7/d;Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p5

    .line 4
    .line 5
    instance-of v2, v0, LU7/a$b;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, LU7/a$b;

    .line 11
    .line 12
    iget v3, v2, LU7/a$b;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LU7/a$b;->e:I

    .line 22
    .line 23
    :goto_0
    move-object v11, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, LU7/a$b;

    .line 26
    .line 27
    invoke-direct {v2, v1, v0}, LU7/a$b;-><init>(LU7/a;Lo8/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v11, LU7/a$b;->c:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget v3, v11, LU7/a$b;->e:I

    .line 38
    .line 39
    const/4 v14, 0x0

    .line 40
    const/4 v4, 0x1

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    if-ne v3, v4, :cond_1

    .line 44
    .line 45
    iget-object v2, v11, LU7/a$b;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v2, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 48
    .line 49
    iget-object v3, v11, LU7/a$b;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v3, LQ7/a;

    .line 52
    .line 53
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    move-object v15, v2

    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :catch_0
    move-exception v0

    .line 60
    goto/16 :goto_5

    .line 61
    .line 62
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v3, Ljava/io/File;

    .line 74
    .line 75
    iget-object v0, v1, LU7/a;->c:Ljava/io/File;

    .line 76
    .line 77
    invoke-virtual/range {p1 .. p1}, LQ7/a;->m()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    if-nez v5, :cond_3

    .line 82
    .line 83
    const-string v5, ""

    .line 84
    .line 85
    :cond_3
    invoke-direct {v3, v0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-nez v5, :cond_6

    .line 93
    .line 94
    if-eqz p3, :cond_6

    .line 95
    .line 96
    invoke-virtual/range {p3 .. p3}, LX7/d;->b()Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_5

    .line 109
    .line 110
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    check-cast v6, LQ7/a;

    .line 115
    .line 116
    invoke-virtual {v6}, LQ7/a;->j()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    if-eqz v7, :cond_4

    .line 121
    .line 122
    invoke-virtual {v6}, LQ7/a;->j()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-virtual/range {p1 .. p1}, LQ7/a;->j()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-eqz v7, :cond_4

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    move-object v6, v14

    .line 138
    :goto_2
    if-eqz v6, :cond_6

    .line 139
    .line 140
    :try_start_1
    iget-object v0, v1, LU7/a;->i:LV7/k;

    .line 141
    .line 142
    iget-object v7, v1, LU7/a;->a:Landroid/content/Context;

    .line 143
    .line 144
    invoke-virtual {v0, v6, v3, v7}, LV7/k;->a(LQ7/a;Ljava/io/File;Landroid/content/Context;)[B

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual/range {p1 .. p1}, LQ7/a;->f()[B

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    invoke-static {v0, v6}, Ljava/util/Arrays;->equals([B[B)Z

    .line 153
    .line 154
    .line 155
    move-result v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 156
    if-eqz v0, :cond_6

    .line 157
    .line 158
    move v5, v4

    .line 159
    goto :goto_3

    .line 160
    :catch_1
    move-exception v0

    .line 161
    iget-object v6, v1, LU7/a;->f:LW7/g;

    .line 162
    .line 163
    const-string v7, "Failed to copy matching embedded asset"

    .line 164
    .line 165
    sget-object v8, LW7/b;->o:LW7/b;

    .line 166
    .line 167
    invoke-virtual {v6, v7, v0, v8}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 168
    .line 169
    .line 170
    :cond_6
    :goto_3
    if-nez v5, :cond_9

    .line 171
    .line 172
    :try_start_2
    iget-object v3, v1, LU7/a;->d:LV7/h;

    .line 173
    .line 174
    iget-object v5, v1, LU7/a;->c:Ljava/io/File;

    .line 175
    .line 176
    invoke-virtual {v1}, LU7/a;->d()LQ7/d;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    move-object/from16 v6, p1

    .line 181
    .line 182
    iput-object v6, v11, LU7/a$b;->a:Ljava/lang/Object;

    .line 183
    .line 184
    move-object/from16 v15, p2

    .line 185
    .line 186
    iput-object v15, v11, LU7/a$b;->b:Ljava/lang/Object;

    .line 187
    .line 188
    iput v4, v11, LU7/a$b;->e:I

    .line 189
    .line 190
    const/4 v8, 0x0

    .line 191
    const/4 v9, 0x0

    .line 192
    const/4 v10, 0x0

    .line 193
    const/16 v12, 0x60

    .line 194
    .line 195
    const/4 v13, 0x0

    .line 196
    move-object v4, v6

    .line 197
    move-object/from16 v6, p4

    .line 198
    .line 199
    invoke-static/range {v3 .. v13}, LV7/h;->m(LV7/h;LQ7/a;Ljava/io/File;Lorg/json/JSONObject;LQ7/d;LQ7/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lo8/c;ILjava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 203
    if-ne v0, v2, :cond_7

    .line 204
    .line 205
    return-object v2

    .line 206
    :cond_7
    move-object/from16 v3, p1

    .line 207
    .line 208
    :goto_4
    :try_start_3
    check-cast v0, LV7/h$a;

    .line 209
    .line 210
    invoke-virtual {v15}, Lexpo/modules/updates/db/UpdatesDatabase;->O()LP7/a;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-virtual {v0}, LV7/h$a;->a()LQ7/a;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    invoke-virtual {v2, v4}, LP7/a;->q(LQ7/a;)V

    .line 219
    .line 220
    .line 221
    new-instance v2, Ljava/io/File;

    .line 222
    .line 223
    iget-object v4, v1, LU7/a;->c:Ljava/io/File;

    .line 224
    .line 225
    invoke-virtual {v0}, LV7/h$a;->a()LQ7/a;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0}, LQ7/a;->m()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-direct {v2, v4, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 240
    .line 241
    .line 242
    move-result v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 243
    if-eqz v0, :cond_8

    .line 244
    .line 245
    move-object v14, v2

    .line 246
    goto :goto_6

    .line 247
    :catch_2
    move-exception v0

    .line 248
    move-object/from16 v3, p1

    .line 249
    .line 250
    :goto_5
    iget-object v2, v1, LU7/a;->f:LW7/g;

    .line 251
    .line 252
    const-string v4, "Failed to load asset from disk or network"

    .line 253
    .line 254
    sget-object v5, LW7/b;->o:LW7/b;

    .line 255
    .line 256
    invoke-virtual {v2, v4, v0, v5}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v3}, LQ7/a;->t()Z

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    if-eqz v2, :cond_8

    .line 264
    .line 265
    iput-object v0, v1, LU7/a;->n:Ljava/lang/Exception;

    .line 266
    .line 267
    :cond_8
    :goto_6
    move-object v3, v14

    .line 268
    :cond_9
    return-object v3
.end method

.method public final h(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-virtual {p1}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, LU7/a;->b:Lexpo/modules/updates/d;

    .line 6
    .line 7
    invoke-virtual {v0}, Lexpo/modules/updates/d;->s()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p2, v0}, LP7/e;->m(Ljava/lang/String;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget-object v0, LX7/a;->a:LX7/a;

    .line 16
    .line 17
    iget-object v1, p0, LU7/a;->a:Landroid/content/Context;

    .line 18
    .line 19
    iget-object v2, p0, LU7/a;->b:Lexpo/modules/updates/d;

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, LX7/a;->c(Landroid/content/Context;Lexpo/modules/updates/d;)LX7/d;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_5

    .line 39
    .line 40
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, LQ7/d;

    .line 45
    .line 46
    invoke-virtual {v2}, LQ7/d;->m()LR7/b;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    sget-object v4, LR7/b;->c:LR7/b;

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    if-ne v3, v4, :cond_1

    .line 54
    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    invoke-virtual {v0}, LX7/d;->d()LQ7/d;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    if-eqz v3, :cond_0

    .line 62
    .line 63
    invoke-virtual {v3}, LQ7/d;->d()Ljava/util/UUID;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    move-object v3, v5

    .line 69
    :goto_1
    invoke-virtual {v2}, LQ7/d;->d()Ljava/util/UUID;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-nez v3, :cond_1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object v3, p0, LU7/a;->b:Lexpo/modules/updates/d;

    .line 81
    .line 82
    invoke-virtual {v3}, Lexpo/modules/updates/d;->j()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_3

    .line 87
    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    invoke-virtual {v0}, LX7/d;->d()LQ7/d;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    if-eqz v3, :cond_2

    .line 95
    .line 96
    invoke-virtual {v3}, LQ7/d;->d()Ljava/util/UUID;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    goto :goto_2

    .line 101
    :cond_2
    move-object v3, v5

    .line 102
    :goto_2
    invoke-virtual {v2}, LQ7/d;->d()Ljava/util/UUID;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eqz v3, :cond_3

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    invoke-virtual {v2}, LQ7/d;->m()LR7/b;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    sget-object v4, LR7/b;->d:LR7/b;

    .line 118
    .line 119
    if-eq v3, v4, :cond_4

    .line 120
    .line 121
    invoke-virtual {p1}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v2}, LQ7/d;->d()Ljava/util/UUID;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v3, v4}, LP7/e;->j(Ljava/util/UUID;)LQ7/a;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    if-nez v3, :cond_4

    .line 134
    .line 135
    iget-object v3, p0, LU7/a;->f:LW7/g;

    .line 136
    .line 137
    invoke-virtual {v2}, LQ7/d;->a()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    new-instance v4, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    const-string v6, "Skipping launchable update with no launch asset. Debug info: "

    .line 147
    .line 148
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const/4 v4, 0x2

    .line 159
    invoke-static {v3, v2, v5, v4, v5}, LW7/g;->q(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_4
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    goto/16 :goto_0

    .line 168
    .line 169
    :cond_5
    sget-object p2, LX7/k;->a:LX7/k;

    .line 170
    .line 171
    iget-object v0, p0, LU7/a;->b:Lexpo/modules/updates/d;

    .line 172
    .line 173
    invoke-virtual {p2, p1, v0}, LX7/k;->f(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;)Lorg/json/JSONObject;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    iget-object p0, p0, LU7/a;->e:La8/h;

    .line 178
    .line 179
    invoke-virtual {p0, v1, p1}, La8/h;->a(Ljava/util/List;Lorg/json/JSONObject;)LQ7/d;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    return-object p0
.end method

.method public final i(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    instance-of v3, v2, LU7/a$c;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, LU7/a$c;

    .line 13
    .line 14
    iget v4, v3, LU7/a$c;->i:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, LU7/a$c;->i:I

    .line 24
    .line 25
    :goto_0
    move-object v5, v3

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance v3, LU7/a$c;

    .line 28
    .line 29
    invoke-direct {v3, v0, v2}, LU7/a$c;-><init>(LU7/a;Lo8/c;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    iget-object v2, v5, LU7/a$c;->e:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    iget v3, v5, LU7/a$c;->i:I

    .line 40
    .line 41
    const/4 v8, 0x3

    .line 42
    const/4 v4, 0x2

    .line 43
    const/4 v6, 0x1

    .line 44
    const/4 v9, 0x0

    .line 45
    if-eqz v3, :cond_4

    .line 46
    .line 47
    if-eq v3, v6, :cond_3

    .line 48
    .line 49
    if-eq v3, v4, :cond_2

    .line 50
    .line 51
    if-ne v3, v8, :cond_1

    .line 52
    .line 53
    iget-object v0, v5, LU7/a$c;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, LU7/a;

    .line 56
    .line 57
    iget-object v1, v5, LU7/a$c;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Ljava/util/Map;

    .line 60
    .line 61
    iget-object v3, v5, LU7/a$c;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v3, Ljava/util/Map;

    .line 64
    .line 65
    invoke-static {v2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_9

    .line 69
    .line 70
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 73
    .line 74
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_2
    iget-object v1, v5, LU7/a$c;->d:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v1, Lorg/json/JSONObject;

    .line 81
    .line 82
    iget-object v3, v5, LU7/a$c;->c:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v3, LX7/d;

    .line 85
    .line 86
    iget-object v4, v5, LU7/a$c;->b:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v4, LQ7/a;

    .line 89
    .line 90
    iget-object v6, v5, LU7/a$c;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v6, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 93
    .line 94
    invoke-static {v2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object v10, v4

    .line 98
    move-object v11, v5

    .line 99
    move-object v5, v1

    .line 100
    move-object v4, v3

    .line 101
    move-object v3, v6

    .line 102
    goto/16 :goto_6

    .line 103
    .line 104
    :cond_3
    iget-object v1, v5, LU7/a$c;->b:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v1, LU7/a;

    .line 107
    .line 108
    iget-object v3, v5, LU7/a$c;->a:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v3, Lexpo/modules/updates/db/UpdatesDatabase;

    .line 111
    .line 112
    invoke-static {v2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    move-object/from16 v21, v3

    .line 116
    .line 117
    move-object v3, v2

    .line 118
    move-object/from16 v2, v21

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    invoke-static {v2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-boolean v2, v0, LU7/a;->o:Z

    .line 125
    .line 126
    if-nez v2, :cond_19

    .line 127
    .line 128
    iput-boolean v6, v0, LU7/a;->o:Z

    .line 129
    .line 130
    iput-object v1, v5, LU7/a$c;->a:Ljava/lang/Object;

    .line 131
    .line 132
    iput-object v0, v5, LU7/a$c;->b:Ljava/lang/Object;

    .line 133
    .line 134
    iput v6, v5, LU7/a$c;->i:I

    .line 135
    .line 136
    invoke-virtual {v0, v1, v5}, LU7/a;->h(Lexpo/modules/updates/db/UpdatesDatabase;Lo8/c;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    if-ne v2, v7, :cond_5

    .line 141
    .line 142
    goto/16 :goto_8

    .line 143
    .line 144
    :cond_5
    move-object v3, v2

    .line 145
    move-object v2, v1

    .line 146
    move-object v1, v0

    .line 147
    :goto_2
    check-cast v3, LQ7/d;

    .line 148
    .line 149
    iput-object v3, v1, LU7/a;->j:LQ7/d;

    .line 150
    .line 151
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    if-eqz v1, :cond_18

    .line 156
    .line 157
    invoke-virtual {v2}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1, v3}, LP7/e;->q(LQ7/d;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, LQ7/d;->m()LR7/b;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    sget-object v3, LR7/b;->d:LR7/b;

    .line 183
    .line 184
    if-ne v1, v3, :cond_6

    .line 185
    .line 186
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    .line 188
    return-object v0

    .line 189
    :cond_6
    invoke-virtual {v2}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v3}, LQ7/d;->d()Ljava/util/UUID;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-virtual {v1, v3}, LP7/e;->j(Ljava/util/UUID;)LQ7/a;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    if-eqz v1, :cond_17

    .line 209
    .line 210
    invoke-virtual {v1}, LQ7/a;->m()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    if-eqz v3, :cond_16

    .line 215
    .line 216
    sget-object v3, LX7/a;->a:LX7/a;

    .line 217
    .line 218
    iget-object v6, v0, LU7/a;->a:Landroid/content/Context;

    .line 219
    .line 220
    iget-object v10, v0, LU7/a;->b:Lexpo/modules/updates/d;

    .line 221
    .line 222
    invoke-virtual {v3, v6, v10}, LX7/a;->b(Landroid/content/Context;Lexpo/modules/updates/d;)LX7/d;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    sget-object v6, LV7/h;->h:LV7/h$b;

    .line 227
    .line 228
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    if-eqz v3, :cond_7

    .line 233
    .line 234
    invoke-virtual {v3}, LX7/d;->d()LQ7/d;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    goto :goto_3

    .line 239
    :cond_7
    move-object v11, v9

    .line 240
    :goto_3
    invoke-virtual {v6, v10, v11, v9}, LV7/h$b;->a(LQ7/d;LQ7/d;LQ7/d;)Lorg/json/JSONObject;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    iget-boolean v10, v0, LU7/a;->h:Z

    .line 245
    .line 246
    if-nez v10, :cond_a

    .line 247
    .line 248
    if-eqz v3, :cond_a

    .line 249
    .line 250
    invoke-virtual {v3}, LX7/d;->b()Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v10

    .line 254
    if-eqz v10, :cond_a

    .line 255
    .line 256
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 257
    .line 258
    .line 259
    move-result-object v10

    .line 260
    :cond_8
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 261
    .line 262
    .line 263
    move-result v11

    .line 264
    if-eqz v11, :cond_9

    .line 265
    .line 266
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v11

    .line 270
    move-object v12, v11

    .line 271
    check-cast v12, LQ7/a;

    .line 272
    .line 273
    invoke-virtual {v12}, LQ7/a;->j()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v12

    .line 277
    invoke-virtual {v1}, LQ7/a;->j()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v13

    .line 281
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v12

    .line 285
    if-eqz v12, :cond_8

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_9
    move-object v11, v9

    .line 289
    :goto_4
    check-cast v11, LQ7/a;

    .line 290
    .line 291
    if-eqz v11, :cond_a

    .line 292
    .line 293
    invoke-virtual {v11}, LQ7/a;->b()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v10

    .line 297
    if-eqz v10, :cond_a

    .line 298
    .line 299
    new-instance v11, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 302
    .line 303
    .line 304
    const-string v12, "assets://"

    .line 305
    .line 306
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v10

    .line 316
    goto :goto_5

    .line 317
    :cond_a
    move-object v10, v9

    .line 318
    :goto_5
    if-nez v10, :cond_c

    .line 319
    .line 320
    iput-object v2, v5, LU7/a$c;->a:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v1, v5, LU7/a$c;->b:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v3, v5, LU7/a$c;->c:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v6, v5, LU7/a$c;->d:Ljava/lang/Object;

    .line 327
    .line 328
    iput v4, v5, LU7/a$c;->i:I

    .line 329
    .line 330
    move-object v4, v6

    .line 331
    invoke-virtual/range {v0 .. v5}, LU7/a;->g(LQ7/a;Lexpo/modules/updates/db/UpdatesDatabase;LX7/d;Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v6

    .line 335
    move-object v11, v5

    .line 336
    if-ne v6, v7, :cond_b

    .line 337
    .line 338
    goto/16 :goto_8

    .line 339
    .line 340
    :cond_b
    move-object v10, v1

    .line 341
    move-object v5, v4

    .line 342
    move-object v4, v3

    .line 343
    move-object v3, v2

    .line 344
    move-object v2, v6

    .line 345
    goto :goto_6

    .line 346
    :cond_c
    move-object v11, v5

    .line 347
    move-object v4, v6

    .line 348
    move-object v5, v4

    .line 349
    move-object v4, v3

    .line 350
    move-object v3, v2

    .line 351
    move-object v2, v10

    .line 352
    move-object v10, v1

    .line 353
    :goto_6
    if-eqz v2, :cond_14

    .line 354
    .line 355
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    iput-object v1, v0, LU7/a;->k:Ljava/lang/String;

    .line 360
    .line 361
    invoke-virtual {v3}, Lexpo/modules/updates/db/UpdatesDatabase;->O()LP7/a;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v2}, LQ7/d;->d()Ljava/util/UUID;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-virtual {v1, v2}, LP7/a;->i(Ljava/util/UUID;)Ljava/util/List;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    invoke-direct {v0}, LU7/a;->a()Ljava/util/Map;

    .line 381
    .line 382
    .line 383
    move-result-object v12

    .line 384
    new-instance v13, Ljava/util/ArrayList;

    .line 385
    .line 386
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 387
    .line 388
    .line 389
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 390
    .line 391
    .line 392
    move-result-object v14

    .line 393
    :goto_7
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    if-eqz v1, :cond_10

    .line 398
    .line 399
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    move-object v2, v1

    .line 404
    check-cast v2, LQ7/a;

    .line 405
    .line 406
    invoke-virtual {v2}, LQ7/a;->i()J

    .line 407
    .line 408
    .line 409
    move-result-wide v15

    .line 410
    invoke-virtual {v10}, LQ7/a;->i()J

    .line 411
    .line 412
    .line 413
    move-result-wide v17

    .line 414
    cmp-long v1, v15, v17

    .line 415
    .line 416
    if-nez v1, :cond_d

    .line 417
    .line 418
    goto :goto_7

    .line 419
    :cond_d
    invoke-virtual {v2}, LQ7/a;->m()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v1

    .line 423
    if-nez v1, :cond_e

    .line 424
    .line 425
    goto :goto_7

    .line 426
    :cond_e
    sget-object v6, Lc8/a;->a:Lc8/a;

    .line 427
    .line 428
    invoke-virtual {v6, v1}, Lc8/a;->e(Ljava/lang/String;)Z

    .line 429
    .line 430
    .line 431
    move-result v6

    .line 432
    if-nez v6, :cond_f

    .line 433
    .line 434
    iget-object v15, v0, LU7/a;->g:LP9/O;

    .line 435
    .line 436
    new-instance v18, LU7/a$d;

    .line 437
    .line 438
    const/4 v6, 0x0

    .line 439
    move-object v1, v0

    .line 440
    move-object/from16 v0, v18

    .line 441
    .line 442
    invoke-direct/range {v0 .. v6}, LU7/a$d;-><init>(LU7/a;LQ7/a;Lexpo/modules/updates/db/UpdatesDatabase;LX7/d;Lorg/json/JSONObject;Lo8/c;)V

    .line 443
    .line 444
    .line 445
    move-object v0, v1

    .line 446
    const/16 v19, 0x3

    .line 447
    .line 448
    const/16 v20, 0x0

    .line 449
    .line 450
    const/16 v16, 0x0

    .line 451
    .line 452
    const/16 v17, 0x0

    .line 453
    .line 454
    invoke-static/range {v15 .. v20}, LP9/i;->b(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/W;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    invoke-interface {v13, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    move-result v1

    .line 462
    invoke-static {v1}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 463
    .line 464
    .line 465
    goto :goto_7

    .line 466
    :cond_f
    invoke-interface {v12, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    goto :goto_7

    .line 470
    :cond_10
    iput-object v12, v11, LU7/a$c;->a:Ljava/lang/Object;

    .line 471
    .line 472
    iput-object v12, v11, LU7/a$c;->b:Ljava/lang/Object;

    .line 473
    .line 474
    iput-object v0, v11, LU7/a$c;->c:Ljava/lang/Object;

    .line 475
    .line 476
    iput-object v9, v11, LU7/a$c;->d:Ljava/lang/Object;

    .line 477
    .line 478
    iput v8, v11, LU7/a$c;->i:I

    .line 479
    .line 480
    invoke-static {v13, v11}, LP9/f;->a(Ljava/util/Collection;Lo8/c;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v2

    .line 484
    if-ne v2, v7, :cond_11

    .line 485
    .line 486
    :goto_8
    return-object v7

    .line 487
    :cond_11
    move-object v1, v12

    .line 488
    move-object v3, v1

    .line 489
    :goto_9
    check-cast v2, Ljava/lang/Iterable;

    .line 490
    .line 491
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 492
    .line 493
    .line 494
    move-result-object v2

    .line 495
    :cond_12
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 496
    .line 497
    .line 498
    move-result v4

    .line 499
    if-eqz v4, :cond_13

    .line 500
    .line 501
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    check-cast v4, Lkotlin/Pair;

    .line 506
    .line 507
    invoke-virtual {v4}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    check-cast v5, LQ7/a;

    .line 512
    .line 513
    invoke-virtual {v4}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    check-cast v4, Ljava/io/File;

    .line 518
    .line 519
    if-eqz v4, :cond_12

    .line 520
    .line 521
    invoke-static {v4}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 522
    .line 523
    .line 524
    move-result-object v4

    .line 525
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    goto :goto_a

    .line 533
    :cond_13
    iput-object v3, v0, LU7/a;->m:Ljava/util/Map;

    .line 534
    .line 535
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 536
    .line 537
    return-object v0

    .line 538
    :cond_14
    iget-object v0, v0, LU7/a;->n:Ljava/lang/Exception;

    .line 539
    .line 540
    if-eqz v0, :cond_15

    .line 541
    .line 542
    goto :goto_b

    .line 543
    :cond_15
    new-instance v0, Ljava/lang/Exception;

    .line 544
    .line 545
    const-string v1, "Launch asset file was null after download attempt"

    .line 546
    .line 547
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    :goto_b
    throw v0

    .line 551
    :cond_16
    new-instance v1, Ljava/lang/Exception;

    .line 552
    .line 553
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v0}, LQ7/d;->a()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    new-instance v2, Ljava/lang/StringBuilder;

    .line 565
    .line 566
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 567
    .line 568
    .line 569
    const-string v3, "Launch asset relative path should not be null. Debug info: "

    .line 570
    .line 571
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 572
    .line 573
    .line 574
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    throw v1

    .line 585
    :cond_17
    new-instance v1, Ljava/lang/Exception;

    .line 586
    .line 587
    invoke-virtual {v0}, LU7/a;->d()LQ7/d;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v0}, LQ7/d;->a()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    new-instance v2, Ljava/lang/StringBuilder;

    .line 599
    .line 600
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 601
    .line 602
    .line 603
    const-string v3, "Launch asset not found for update. The update row has no launch asset; an interrupted registration in an older version of expo-updates can leave an update in this state, and it is replaced once a newer update is downloaded. Debug info: "

    .line 604
    .line 605
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 606
    .line 607
    .line 608
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 609
    .line 610
    .line 611
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v0

    .line 615
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    throw v1

    .line 619
    :cond_18
    new-instance v0, Ljava/lang/Exception;

    .line 620
    .line 621
    const-string v1, "No launchable update was found. If this is a generic app, ensure expo-updates is configured correctly."

    .line 622
    .line 623
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    throw v0

    .line 627
    :cond_19
    new-instance v0, Ljava/lang/AssertionError;

    .line 628
    .line 629
    const-string v1, "DatabaseLauncher has already started. Create a new instance in order to launch a new version."

    .line 630
    .line 631
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 632
    .line 633
    .line 634
    throw v0
.end method
