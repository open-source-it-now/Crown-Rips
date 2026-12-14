.class public final Lu6/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LV6/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu6/d$a;
    }
.end annotation


# static fields
.field public static final Companion:Lu6/d$a;

.field private static final a:Ljava/util/List;

.field private static final b:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 38

    .line 1
    new-instance v0, Lu6/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu6/d$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lu6/d;->Companion:Lu6/d$a;

    .line 8
    .line 9
    new-instance v0, Lexpo/modules/logbox/ExpoLogBoxPackage;

    .line 10
    .line 11
    invoke-direct {v0}, Lexpo/modules/logbox/ExpoLogBoxPackage;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lexpo/modules/adapters/react/ReactAdapterPackage;

    .line 15
    .line 16
    invoke-direct {v2}, Lexpo/modules/adapters/react/ReactAdapterPackage;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v3, Lexpo/modules/core/BasePackage;

    .line 20
    .line 21
    invoke-direct {v3}, Lexpo/modules/core/BasePackage;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v4, Lexpo/modules/kotlin/edgeToEdge/EdgeToEdgePackage;

    .line 25
    .line 26
    invoke-direct {v4}, Lexpo/modules/kotlin/edgeToEdge/EdgeToEdgePackage;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v5, Lexpo/modules/navigationbar/NavigationBarPackage;

    .line 30
    .line 31
    invoke-direct {v5}, Lexpo/modules/navigationbar/NavigationBarPackage;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v6, Lexpo/modules/statusbar/StatusBarPackage;

    .line 35
    .line 36
    invoke-direct {v6}, Lexpo/modules/statusbar/StatusBarPackage;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v7, Lexpo/modules/systemui/SystemUIPackage;

    .line 40
    .line 41
    invoke-direct {v7}, Lexpo/modules/systemui/SystemUIPackage;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v8, Lexpo/modules/updates/UpdatesPackage;

    .line 45
    .line 46
    invoke-direct {v8}, Lexpo/modules/updates/UpdatesPackage;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v9, Lexpo/modules/webbrowser/WebBrowserPackage;

    .line 50
    .line 51
    invoke-direct {v9}, Lexpo/modules/webbrowser/WebBrowserPackage;-><init>()V

    .line 52
    .line 53
    .line 54
    const/16 v10, 0x9

    .line 55
    .line 56
    new-array v10, v10, [LD6/g;

    .line 57
    .line 58
    const/4 v11, 0x0

    .line 59
    aput-object v0, v10, v11

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    aput-object v2, v10, v0

    .line 63
    .line 64
    const/4 v0, 0x2

    .line 65
    aput-object v3, v10, v0

    .line 66
    .line 67
    const/4 v0, 0x3

    .line 68
    aput-object v4, v10, v0

    .line 69
    .line 70
    const/4 v0, 0x4

    .line 71
    aput-object v5, v10, v0

    .line 72
    .line 73
    const/4 v0, 0x5

    .line 74
    aput-object v6, v10, v0

    .line 75
    .line 76
    const/4 v0, 0x6

    .line 77
    aput-object v7, v10, v0

    .line 78
    .line 79
    const/4 v0, 0x7

    .line 80
    aput-object v8, v10, v0

    .line 81
    .line 82
    const/16 v0, 0x8

    .line 83
    .line 84
    aput-object v9, v10, v0

    .line 85
    .line 86
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    sput-object v0, Lu6/d;->a:Ljava/util/List;

    .line 91
    .line 92
    const-class v0, Lf8/f;

    .line 93
    .line 94
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    const-class v0, LK6/e;

    .line 99
    .line 100
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    const-class v0, Lx6/a;

    .line 105
    .line 106
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    const-class v0, Ly6/b;

    .line 111
    .line 112
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    const-class v0, Lz6/a;

    .line 117
    .line 118
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    const-class v0, Lexpo/modules/crypto/a;

    .line 123
    .line 124
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    const-class v0, LH6/b;

    .line 129
    .line 130
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    const-class v0, LJ6/c;

    .line 135
    .line 136
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    const-class v0, LL6/n;

    .line 141
    .line 142
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    const-class v0, LN6/k;

    .line 147
    .line 148
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    const-class v0, LP6/b;

    .line 153
    .line 154
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    const-class v0, LP6/c;

    .line 159
    .line 160
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 161
    .line 162
    .line 163
    move-result-object v13

    .line 164
    const-class v0, LQ6/a;

    .line 165
    .line 166
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 167
    .line 168
    .line 169
    move-result-object v14

    .line 170
    const-class v0, LU6/e;

    .line 171
    .line 172
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 173
    .line 174
    .line 175
    move-result-object v15

    .line 176
    const-class v0, LA7/b;

    .line 177
    .line 178
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 179
    .line 180
    .line 181
    move-result-object v16

    .line 182
    const-class v0, LB7/i;

    .line 183
    .line 184
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 185
    .line 186
    .line 187
    move-result-object v17

    .line 188
    const-class v0, LE7/b;

    .line 189
    .line 190
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 191
    .line 192
    .line 193
    move-result-object v18

    .line 194
    const-class v0, LE7/d;

    .line 195
    .line 196
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 197
    .line 198
    .line 199
    move-result-object v19

    .line 200
    const-class v0, LE7/k;

    .line 201
    .line 202
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 203
    .line 204
    .line 205
    move-result-object v20

    .line 206
    const-class v0, LE7/m;

    .line 207
    .line 208
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 209
    .line 210
    .line 211
    move-result-object v21

    .line 212
    const-class v0, LE7/g;

    .line 213
    .line 214
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 215
    .line 216
    .line 217
    move-result-object v22

    .line 218
    const-class v0, LE7/o;

    .line 219
    .line 220
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 221
    .line 222
    .line 223
    move-result-object v23

    .line 224
    const-class v0, LE7/q;

    .line 225
    .line 226
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 227
    .line 228
    .line 229
    move-result-object v24

    .line 230
    const-class v0, LE7/t;

    .line 231
    .line 232
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 233
    .line 234
    .line 235
    move-result-object v25

    .line 236
    const-class v0, LF7/f;

    .line 237
    .line 238
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 239
    .line 240
    .line 241
    move-result-object v26

    .line 242
    const-class v0, LH7/e;

    .line 243
    .line 244
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 245
    .line 246
    .line 247
    move-result-object v27

    .line 248
    const-class v0, LJ7/b;

    .line 249
    .line 250
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 251
    .line 252
    .line 253
    move-result-object v28

    .line 254
    const-class v0, LL7/a;

    .line 255
    .line 256
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 257
    .line 258
    .line 259
    move-result-object v29

    .line 260
    const-class v0, Lexpo/modules/updates/UpdatesModule;

    .line 261
    .line 262
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 263
    .line 264
    .line 265
    move-result-object v30

    .line 266
    const-class v0, Le8/l;

    .line 267
    .line 268
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 269
    .line 270
    .line 271
    move-result-object v31

    .line 272
    const-class v0, Ln6/h;

    .line 273
    .line 274
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 275
    .line 276
    .line 277
    move-result-object v32

    .line 278
    const-class v0, Lo6/h;

    .line 279
    .line 280
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 281
    .line 282
    .line 283
    move-result-object v33

    .line 284
    const-class v0, Lp6/k;

    .line 285
    .line 286
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 287
    .line 288
    .line 289
    move-result-object v34

    .line 290
    const-class v0, Lq6/a;

    .line 291
    .line 292
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 293
    .line 294
    .line 295
    move-result-object v35

    .line 296
    const-class v0, Lr6/b;

    .line 297
    .line 298
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 299
    .line 300
    .line 301
    move-result-object v36

    .line 302
    const-class v0, Ls6/e;

    .line 303
    .line 304
    invoke-static {v0, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 305
    .line 306
    .line 307
    move-result-object v37

    .line 308
    filled-new-array/range {v2 .. v37}, [Lkotlin/Pair;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-static {v0}, Lkotlin/collections/L;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    sput-object v0, Lu6/d;->b:Ljava/util/Map;

    .line 317
    .line 318
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getModulesMap$cp()Ljava/util/Map;
    .locals 1

    .line 1
    sget-object v0, Lu6/d;->b:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getPackagesList$cp()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lu6/d;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getPackageList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LD6/g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lu6/d;->Companion:Lu6/d$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lu6/d$a;->a()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public getModulesMap()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Lh7/c;",
            ">;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lu6/d;->b:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getServices()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lexpo/modules/kotlin/services/Service;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-class p0, Lexpo/modules/constants/ConstantsService;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
