.class public final Lexpo/modules/updates/UpdatesModule;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LT7/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/updates/UpdatesModule$a;,
        Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0002\u0015\u0016B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00118BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0017"
    }
    d2 = {
        "Lexpo/modules/updates/UpdatesModule;",
        "Lh7/c;",
        "LT7/b;",
        "<init>",
        "()V",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Lb8/b;",
        "context",
        "",
        "b",
        "(Lb8/b;)V",
        "LW7/g;",
        "p",
        "()LW7/g;",
        "logger",
        "Landroid/content/Context;",
        "o",
        "()Landroid/content/Context;",
        "d",
        "a",
        "UpdatesConfigurationOverrideParam",
        "expo-updates_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final d:Lexpo/modules/updates/UpdatesModule$a;

.field private static final e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lexpo/modules/updates/UpdatesModule$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lexpo/modules/updates/UpdatesModule$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lexpo/modules/updates/UpdatesModule;->d:Lexpo/modules/updates/UpdatesModule$a;

    .line 8
    .line 9
    const-class v0, Lexpo/modules/updates/UpdatesModule;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lexpo/modules/updates/UpdatesModule;->e:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lh7/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic m(Lexpo/modules/updates/UpdatesModule;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/updates/UpdatesModule;->o()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(Lexpo/modules/updates/UpdatesModule;)LW7/g;
    .locals 0

    .line 1
    invoke-direct {p0}, Lexpo/modules/updates/UpdatesModule;->p()LW7/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final o()Landroid/content/Context;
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

.method private final p()LW7/g;
    .locals 2

    .line 1
    new-instance v0, LW7/g;

    .line 2
    .line 3
    invoke-direct {p0}, Lexpo/modules/updates/UpdatesModule;->o()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v1, "getFilesDir(...)"

    .line 12
    .line 13
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, p0}, LW7/g;-><init>(Ljava/io/File;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method


# virtual methods
.method public b(Lb8/b;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lb8/b;->f()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v1, v0, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    const-string p1, "Expo.nativeUpdatesStateChangeEvent"

    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, Lh7/c;->i(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public e()Lh7/e;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-class v2, Ljava/util/Map;

    .line 4
    .line 5
    const-class v3, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;

    .line 6
    .line 7
    const-string v0, "Expo.nativeUpdatesStateChangeEvent"

    .line 8
    .line 9
    const-class v4, Lkotlin/Unit;

    .line 10
    .line 11
    const-class v5, Ljava/lang/String;

    .line 12
    .line 13
    const-class v6, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    new-instance v8, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v7, ".ModuleDefinition"

    .line 28
    .line 29
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    new-instance v8, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v9, "["

    .line 42
    .line 43
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v9, "ExpoModulesCore"

    .line 47
    .line 48
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v9, "] "

    .line 52
    .line 53
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-static {v7}, Lz0/a;->b(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :try_start_0
    new-instance v7, Lh7/d;

    .line 67
    .line 68
    invoke-direct {v7, v1}, Lh7/d;-><init>(Lh7/c;)V

    .line 69
    .line 70
    .line 71
    const-string v8, "ExpoUpdates"

    .line 72
    .line 73
    invoke-virtual {v7, v8}, Lh7/a;->r(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    filled-new-array {v0}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v7, v8}, Li7/f;->d([Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v8, Lexpo/modules/updates/UpdatesModule$c;

    .line 84
    .line 85
    invoke-direct {v8, v1}, Lexpo/modules/updates/UpdatesModule$c;-><init>(Lexpo/modules/updates/UpdatesModule;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v7, v8}, Li7/f;->c(Lkotlin/jvm/functions/Function0;)V

    .line 89
    .line 90
    .line 91
    new-instance v8, Lexpo/modules/updates/UpdatesModule$d;

    .line 92
    .line 93
    invoke-direct {v8, v1}, Lexpo/modules/updates/UpdatesModule$d;-><init>(Lexpo/modules/updates/UpdatesModule;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v7, v0, v8}, Li7/f;->e(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 97
    .line 98
    .line 99
    sget-object v8, Lexpo/modules/updates/UpdatesModule$e;->a:Lexpo/modules/updates/UpdatesModule$e;

    .line 100
    .line 101
    invoke-virtual {v7, v0, v8}, Li7/f;->g(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v7}, Lh7/a;->v()Ljava/util/Map;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sget-object v8, Lc7/e;->b:Lc7/e;

    .line 109
    .line 110
    new-instance v9, Lc7/a;

    .line 111
    .line 112
    new-instance v10, Lexpo/modules/updates/UpdatesModule$y;

    .line 113
    .line 114
    invoke-direct {v10}, Lexpo/modules/updates/UpdatesModule$y;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-direct {v9, v8, v10}, Lc7/a;-><init>(Lc7/e;Lkotlin/jvm/functions/Function0;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    const-string v0, "reload"

    .line 124
    .line 125
    invoke-virtual {v7, v0}, Li7/f;->b(Ljava/lang/String;)Le7/b;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    invoke-virtual {v8}, Le7/b;->c()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    invoke-virtual {v8}, Le7/b;->b()Lq7/W;

    .line 134
    .line 135
    .line 136
    move-result-object v10

    .line 137
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 138
    .line 139
    new-instance v11, Lkotlin/Pair;

    .line 140
    .line 141
    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 146
    .line 147
    invoke-direct {v11, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 159
    .line 160
    const/4 v11, 0x1

    .line 161
    const/4 v12, 0x0

    .line 162
    if-eqz v0, :cond_0

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_0
    :try_start_1
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 166
    .line 167
    sget-object v0, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;->b:Lh8/k;

    .line 168
    .line 169
    invoke-static {v6, v11, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    sget-object v13, Lexpo/modules/updates/UpdatesModule$l;->a:Lexpo/modules/updates/UpdatesModule$l;

    .line 178
    .line 179
    new-instance v14, Lr7/d;

    .line 180
    .line 181
    invoke-direct {v14, v0, v13}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 182
    .line 183
    .line 184
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 188
    goto :goto_0

    .line 189
    :catchall_0
    move-exception v0

    .line 190
    :try_start_2
    sget-object v13, Ll8/m;->b:Ll8/m$a;

    .line 191
    .line 192
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    :goto_0
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v13

    .line 204
    if-eqz v13, :cond_1

    .line 205
    .line 206
    move-object v0, v12

    .line 207
    :cond_1
    check-cast v0, Lr7/d;

    .line 208
    .line 209
    if-eqz v0, :cond_2

    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_2
    invoke-static {v6}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    :goto_1
    new-instance v13, Lq7/b;

    .line 221
    .line 222
    invoke-direct {v13, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 223
    .line 224
    .line 225
    move-object v0, v13

    .line 226
    :goto_2
    filled-new-array {v0}, [Lq7/b;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    new-instance v10, Lexpo/modules/updates/UpdatesModule$m;

    .line 231
    .line 232
    invoke-direct {v10, v12}, Lexpo/modules/updates/UpdatesModule$m;-><init>(Lo8/c;)V

    .line 233
    .line 234
    .line 235
    new-instance v13, Le7/p;

    .line 236
    .line 237
    invoke-direct {v13, v9, v0, v10}, Le7/p;-><init>(Ljava/lang/String;[Lq7/b;Lx8/n;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v8, v13}, Le7/b;->d(Le7/g;)V

    .line 241
    .line 242
    .line 243
    const-string v0, "checkForUpdateAsync"

    .line 244
    .line 245
    invoke-virtual {v7, v0}, Li7/f;->b(Ljava/lang/String;)Le7/b;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    new-instance v8, Le7/p;

    .line 250
    .line 251
    invoke-virtual {v0}, Le7/b;->c()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v9

    .line 255
    const/4 v10, 0x0

    .line 256
    new-array v13, v10, [Lq7/b;

    .line 257
    .line 258
    new-instance v14, Lexpo/modules/updates/UpdatesModule$n;

    .line 259
    .line 260
    invoke-direct {v14, v12}, Lexpo/modules/updates/UpdatesModule$n;-><init>(Lo8/c;)V

    .line 261
    .line 262
    .line 263
    invoke-direct {v8, v9, v13, v14}, Le7/p;-><init>(Ljava/lang/String;[Lq7/b;Lx8/n;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v8}, Le7/b;->d(Le7/g;)V

    .line 267
    .line 268
    .line 269
    const-string v0, "fetchUpdateAsync"

    .line 270
    .line 271
    invoke-virtual {v7, v0}, Li7/f;->b(Ljava/lang/String;)Le7/b;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    new-instance v8, Le7/p;

    .line 276
    .line 277
    invoke-virtual {v0}, Le7/b;->c()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    new-array v13, v10, [Lq7/b;

    .line 282
    .line 283
    new-instance v14, Lexpo/modules/updates/UpdatesModule$o;

    .line 284
    .line 285
    invoke-direct {v14, v12}, Lexpo/modules/updates/UpdatesModule$o;-><init>(Lo8/c;)V

    .line 286
    .line 287
    .line 288
    invoke-direct {v8, v9, v13, v14}, Le7/p;-><init>(Ljava/lang/String;[Lq7/b;Lx8/n;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v0, v8}, Le7/b;->d(Le7/g;)V

    .line 292
    .line 293
    .line 294
    const-string v0, "getExtraParamsAsync"

    .line 295
    .line 296
    invoke-virtual {v7, v0}, Li7/f;->b(Ljava/lang/String;)Le7/b;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    new-instance v8, Le7/p;

    .line 301
    .line 302
    invoke-virtual {v0}, Le7/b;->c()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v9

    .line 306
    new-array v13, v10, [Lq7/b;

    .line 307
    .line 308
    new-instance v14, Lexpo/modules/updates/UpdatesModule$p;

    .line 309
    .line 310
    invoke-direct {v14, v12, v1}, Lexpo/modules/updates/UpdatesModule$p;-><init>(Lo8/c;Lexpo/modules/updates/UpdatesModule;)V

    .line 311
    .line 312
    .line 313
    invoke-direct {v8, v9, v13, v14}, Le7/p;-><init>(Ljava/lang/String;[Lq7/b;Lx8/n;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v8}, Le7/b;->d(Le7/g;)V

    .line 317
    .line 318
    .line 319
    const-string v0, "setExtraParamAsync"

    .line 320
    .line 321
    invoke-virtual {v7, v0}, Li7/f;->b(Ljava/lang/String;)Le7/b;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    invoke-virtual {v8}, Le7/b;->c()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v9

    .line 329
    invoke-virtual {v8}, Le7/b;->b()Lq7/W;

    .line 330
    .line 331
    .line 332
    move-result-object v13

    .line 333
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 334
    .line 335
    new-instance v14, Lkotlin/Pair;

    .line 336
    .line 337
    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 338
    .line 339
    .line 340
    move-result-object v15

    .line 341
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 342
    .line 343
    invoke-direct {v14, v15, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    check-cast v0, Lq7/b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 355
    .line 356
    if-eqz v0, :cond_3

    .line 357
    .line 358
    move-object v11, v0

    .line 359
    goto :goto_5

    .line 360
    :cond_3
    :try_start_3
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 361
    .line 362
    sget-object v0, Lh8/u;->l:Lh8/p$a;

    .line 363
    .line 364
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    sget-object v11, Lexpo/modules/updates/UpdatesModule$q;->a:Lexpo/modules/updates/UpdatesModule$q;

    .line 369
    .line 370
    new-instance v14, Lr7/d;

    .line 371
    .line 372
    invoke-direct {v14, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 373
    .line 374
    .line 375
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 379
    goto :goto_3

    .line 380
    :catchall_1
    move-exception v0

    .line 381
    :try_start_4
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    .line 382
    .line 383
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    :goto_3
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v11

    .line 395
    if-eqz v11, :cond_4

    .line 396
    .line 397
    move-object v0, v12

    .line 398
    :cond_4
    check-cast v0, Lr7/d;

    .line 399
    .line 400
    if-eqz v0, :cond_5

    .line 401
    .line 402
    goto :goto_4

    .line 403
    :cond_5
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    :goto_4
    new-instance v11, Lq7/b;

    .line 412
    .line 413
    invoke-direct {v11, v0, v13}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 414
    .line 415
    .line 416
    :goto_5
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 417
    .line 418
    new-instance v14, Lkotlin/Pair;

    .line 419
    .line 420
    invoke-static {v5}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 421
    .line 422
    .line 423
    move-result-object v15

    .line 424
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 425
    .line 426
    invoke-direct {v14, v15, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    check-cast v0, Lq7/b;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_7

    .line 438
    .line 439
    if-eqz v0, :cond_6

    .line 440
    .line 441
    goto :goto_8

    .line 442
    :cond_6
    :try_start_5
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 443
    .line 444
    sget-object v0, Lh8/u;->m:Lh8/p$a;

    .line 445
    .line 446
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    sget-object v10, Lexpo/modules/updates/UpdatesModule$r;->a:Lexpo/modules/updates/UpdatesModule$r;

    .line 451
    .line 452
    new-instance v14, Lr7/d;

    .line 453
    .line 454
    invoke-direct {v14, v0, v10}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 455
    .line 456
    .line 457
    invoke-static {v14}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 461
    goto :goto_6

    .line 462
    :catchall_2
    move-exception v0

    .line 463
    :try_start_6
    sget-object v10, Ll8/m;->b:Ll8/m$a;

    .line 464
    .line 465
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    :goto_6
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v10

    .line 477
    if-eqz v10, :cond_7

    .line 478
    .line 479
    move-object v0, v12

    .line 480
    :cond_7
    check-cast v0, Lr7/d;

    .line 481
    .line 482
    if-eqz v0, :cond_8

    .line 483
    .line 484
    goto :goto_7

    .line 485
    :cond_8
    invoke-static {v5}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    :goto_7
    new-instance v10, Lq7/b;

    .line 494
    .line 495
    invoke-direct {v10, v0, v13}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 496
    .line 497
    .line 498
    move-object v0, v10

    .line 499
    :goto_8
    filled-new-array {v11, v0}, [Lq7/b;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    new-instance v10, Lexpo/modules/updates/UpdatesModule$s;

    .line 504
    .line 505
    invoke-direct {v10, v12, v1}, Lexpo/modules/updates/UpdatesModule$s;-><init>(Lo8/c;Lexpo/modules/updates/UpdatesModule;)V

    .line 506
    .line 507
    .line 508
    new-instance v11, Le7/p;

    .line 509
    .line 510
    invoke-direct {v11, v9, v0, v10}, Le7/p;-><init>(Ljava/lang/String;[Lq7/b;Lx8/n;)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v8, v11}, Le7/b;->d(Le7/g;)V

    .line 514
    .line 515
    .line 516
    const-string v0, "readLogEntriesAsync"

    .line 517
    .line 518
    invoke-virtual {v7, v0}, Li7/f;->b(Ljava/lang/String;)Le7/b;

    .line 519
    .line 520
    .line 521
    move-result-object v8

    .line 522
    invoke-virtual {v8}, Le7/b;->c()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v9

    .line 526
    invoke-virtual {v8}, Le7/b;->b()Lq7/W;

    .line 527
    .line 528
    .line 529
    move-result-object v10

    .line 530
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 531
    .line 532
    new-instance v11, Lkotlin/Pair;

    .line 533
    .line 534
    const-class v13, Ljava/lang/Long;

    .line 535
    .line 536
    invoke-static {v13}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 537
    .line 538
    .line 539
    move-result-object v13

    .line 540
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 541
    .line 542
    invoke-direct {v11, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    check-cast v0, Lq7/b;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    .line 554
    .line 555
    if-eqz v0, :cond_9

    .line 556
    .line 557
    goto :goto_b

    .line 558
    :cond_9
    :try_start_7
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 559
    .line 560
    sget-object v0, Lh8/u;->d:Lh8/p$a;

    .line 561
    .line 562
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 563
    .line 564
    .line 565
    move-result-object v0

    .line 566
    sget-object v11, Lexpo/modules/updates/UpdatesModule$t;->a:Lexpo/modules/updates/UpdatesModule$t;

    .line 567
    .line 568
    new-instance v13, Lr7/d;

    .line 569
    .line 570
    invoke-direct {v13, v0, v11}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 571
    .line 572
    .line 573
    invoke-static {v13}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 577
    goto :goto_9

    .line 578
    :catchall_3
    move-exception v0

    .line 579
    :try_start_8
    sget-object v11, Ll8/m;->b:Ll8/m$a;

    .line 580
    .line 581
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    :goto_9
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v11

    .line 593
    if-eqz v11, :cond_a

    .line 594
    .line 595
    move-object v0, v12

    .line 596
    :cond_a
    check-cast v0, Lr7/d;

    .line 597
    .line 598
    if-eqz v0, :cond_b

    .line 599
    .line 600
    goto :goto_a

    .line 601
    :cond_b
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 602
    .line 603
    invoke-static {v0}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    :goto_a
    new-instance v11, Lq7/b;

    .line 612
    .line 613
    invoke-direct {v11, v0, v10}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 614
    .line 615
    .line 616
    move-object v0, v11

    .line 617
    :goto_b
    filled-new-array {v0}, [Lq7/b;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    new-instance v10, Lexpo/modules/updates/UpdatesModule$j;

    .line 622
    .line 623
    invoke-direct {v10, v12, v1}, Lexpo/modules/updates/UpdatesModule$j;-><init>(Lo8/c;Lexpo/modules/updates/UpdatesModule;)V

    .line 624
    .line 625
    .line 626
    new-instance v11, Le7/p;

    .line 627
    .line 628
    invoke-direct {v11, v9, v0, v10}, Le7/p;-><init>(Ljava/lang/String;[Lq7/b;Lx8/n;)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v8, v11}, Le7/b;->d(Le7/g;)V

    .line 632
    .line 633
    .line 634
    const-string v0, "clearLogEntriesAsync"

    .line 635
    .line 636
    invoke-virtual {v7, v0}, Li7/f;->b(Ljava/lang/String;)Le7/b;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    new-instance v8, Le7/p;

    .line 641
    .line 642
    invoke-virtual {v0}, Le7/b;->c()Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object v9

    .line 646
    const/4 v10, 0x0

    .line 647
    new-array v11, v10, [Lq7/b;

    .line 648
    .line 649
    new-instance v10, Lexpo/modules/updates/UpdatesModule$k;

    .line 650
    .line 651
    invoke-direct {v10, v12, v1}, Lexpo/modules/updates/UpdatesModule$k;-><init>(Lo8/c;Lexpo/modules/updates/UpdatesModule;)V

    .line 652
    .line 653
    .line 654
    invoke-direct {v8, v9, v11, v10}, Le7/p;-><init>(Ljava/lang/String;[Lq7/b;Lx8/n;)V

    .line 655
    .line 656
    .line 657
    invoke-virtual {v0, v8}, Le7/b;->d(Le7/g;)V

    .line 658
    .line 659
    .line 660
    const-string v8, "setUpdateURLAndRequestHeadersOverride"

    .line 661
    .line 662
    invoke-virtual {v7}, Li7/f;->m()Lq7/W;

    .line 663
    .line 664
    .line 665
    move-result-object v9

    .line 666
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 667
    .line 668
    new-instance v10, Lkotlin/Pair;

    .line 669
    .line 670
    invoke-static {v3}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 671
    .line 672
    .line 673
    move-result-object v11

    .line 674
    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 675
    .line 676
    invoke-direct {v10, v11, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 677
    .line 678
    .line 679
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    check-cast v0, Lq7/b;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    .line 688
    .line 689
    if-eqz v0, :cond_c

    .line 690
    .line 691
    goto :goto_e

    .line 692
    :cond_c
    :try_start_9
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 693
    .line 694
    sget-object v0, Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam$a;->b:Lh8/k;

    .line 695
    .line 696
    const/4 v10, 0x1

    .line 697
    invoke-static {v3, v10, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    sget-object v10, Lexpo/modules/updates/UpdatesModule$u;->a:Lexpo/modules/updates/UpdatesModule$u;

    .line 706
    .line 707
    new-instance v11, Lr7/d;

    .line 708
    .line 709
    invoke-direct {v11, v0, v10}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 710
    .line 711
    .line 712
    invoke-static {v11}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 713
    .line 714
    .line 715
    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 716
    goto :goto_c

    .line 717
    :catchall_4
    move-exception v0

    .line 718
    :try_start_a
    sget-object v10, Ll8/m;->b:Ll8/m$a;

    .line 719
    .line 720
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v0

    .line 728
    :goto_c
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    move-result v10

    .line 732
    if-eqz v10, :cond_d

    .line 733
    .line 734
    move-object v0, v12

    .line 735
    :cond_d
    check-cast v0, Lr7/d;

    .line 736
    .line 737
    if-eqz v0, :cond_e

    .line 738
    .line 739
    goto :goto_d

    .line 740
    :cond_e
    invoke-static {v3}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 745
    .line 746
    .line 747
    move-result-object v0

    .line 748
    :goto_d
    new-instance v3, Lq7/b;

    .line 749
    .line 750
    invoke-direct {v3, v0, v9}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 751
    .line 752
    .line 753
    move-object v0, v3

    .line 754
    :goto_e
    filled-new-array {v0}, [Lq7/b;

    .line 755
    .line 756
    .line 757
    move-result-object v0

    .line 758
    sget-object v3, Lq7/U;->a:Lq7/U;

    .line 759
    .line 760
    invoke-virtual {v3}, Lq7/U;->a()Ljava/util/Map;

    .line 761
    .line 762
    .line 763
    move-result-object v9

    .line 764
    invoke-interface {v9, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v9

    .line 768
    check-cast v9, Lq7/S;

    .line 769
    .line 770
    if-eqz v9, :cond_f

    .line 771
    .line 772
    goto :goto_f

    .line 773
    :cond_f
    invoke-static {v4}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 774
    .line 775
    .line 776
    move-result-object v9

    .line 777
    if-nez v9, :cond_10

    .line 778
    .line 779
    invoke-static {v4, v12}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 780
    .line 781
    .line 782
    move-result-object v9

    .line 783
    :cond_10
    new-instance v10, Lq7/S;

    .line 784
    .line 785
    invoke-direct {v10, v9}, Lq7/S;-><init>(Lq7/G;)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v3}, Lq7/U;->a()Ljava/util/Map;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    invoke-interface {v3, v4, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-object v9, v10

    .line 796
    :goto_f
    new-instance v3, Lexpo/modules/updates/UpdatesModule$v;

    .line 797
    .line 798
    invoke-direct {v3}, Lexpo/modules/updates/UpdatesModule$v;-><init>()V

    .line 799
    .line 800
    .line 801
    new-instance v10, Le7/r;

    .line 802
    .line 803
    invoke-direct {v10, v8, v0, v9, v3}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {v7}, Li7/f;->p()Ljava/util/Map;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    invoke-interface {v0, v8, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    const-string v3, "setUpdateRequestHeadersOverride"

    .line 814
    .line 815
    invoke-virtual {v7}, Li7/f;->m()Lq7/W;

    .line 816
    .line 817
    .line 818
    move-result-object v8

    .line 819
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 820
    .line 821
    new-instance v9, Lkotlin/Pair;

    .line 822
    .line 823
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 824
    .line 825
    .line 826
    move-result-object v10

    .line 827
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 828
    .line 829
    invoke-direct {v9, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 833
    .line 834
    .line 835
    move-result-object v0

    .line 836
    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 837
    .line 838
    .line 839
    move-result-object v0

    .line 840
    check-cast v0, Lq7/b;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 841
    .line 842
    if-eqz v0, :cond_11

    .line 843
    .line 844
    goto :goto_12

    .line 845
    :cond_11
    :try_start_b
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 846
    .line 847
    const/4 v0, 0x2

    .line 848
    new-array v0, v0, [Lh8/p;

    .line 849
    .line 850
    sget-object v9, Lh8/u;->l:Lh8/p$a;

    .line 851
    .line 852
    const/16 v16, 0x0

    .line 853
    .line 854
    aput-object v9, v0, v16

    .line 855
    .line 856
    const/4 v10, 0x1

    .line 857
    aput-object v9, v0, v10

    .line 858
    .line 859
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    invoke-static {v2, v10, v0, v12}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    .line 864
    .line 865
    .line 866
    move-result-object v0

    .line 867
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    sget-object v9, Lexpo/modules/updates/UpdatesModule$w;->a:Lexpo/modules/updates/UpdatesModule$w;

    .line 872
    .line 873
    new-instance v10, Lr7/d;

    .line 874
    .line 875
    invoke-direct {v10, v0, v9}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 876
    .line 877
    .line 878
    invoke-static {v10}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 882
    goto :goto_10

    .line 883
    :catchall_5
    move-exception v0

    .line 884
    :try_start_c
    sget-object v9, Ll8/m;->b:Ll8/m$a;

    .line 885
    .line 886
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v0

    .line 890
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    :goto_10
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 895
    .line 896
    .line 897
    move-result v9

    .line 898
    if-eqz v9, :cond_12

    .line 899
    .line 900
    move-object v0, v12

    .line 901
    :cond_12
    check-cast v0, Lr7/d;

    .line 902
    .line 903
    if-eqz v0, :cond_13

    .line 904
    .line 905
    goto :goto_11

    .line 906
    :cond_13
    sget-object v0, Lkotlin/reflect/KTypeProjection;->c:Lkotlin/reflect/KTypeProjection$a;

    .line 907
    .line 908
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 909
    .line 910
    .line 911
    move-result-object v9

    .line 912
    invoke-virtual {v0, v9}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    .line 913
    .line 914
    .line 915
    move-result-object v9

    .line 916
    invoke-static {v5}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 917
    .line 918
    .line 919
    move-result-object v10

    .line 920
    invoke-virtual {v0, v10}, Lkotlin/reflect/KTypeProjection$a;->d(Lkotlin/reflect/o;)Lkotlin/reflect/KTypeProjection;

    .line 921
    .line 922
    .line 923
    move-result-object v0

    .line 924
    invoke-static {v2, v9, v0}, Lkotlin/jvm/internal/F;->f(Ljava/lang/Class;Lkotlin/reflect/KTypeProjection;Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/o;

    .line 925
    .line 926
    .line 927
    move-result-object v0

    .line 928
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 929
    .line 930
    .line 931
    move-result-object v0

    .line 932
    :goto_11
    new-instance v2, Lq7/b;

    .line 933
    .line 934
    invoke-direct {v2, v0, v8}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 935
    .line 936
    .line 937
    move-object v0, v2

    .line 938
    :goto_12
    filled-new-array {v0}, [Lq7/b;

    .line 939
    .line 940
    .line 941
    move-result-object v0

    .line 942
    sget-object v2, Lq7/U;->a:Lq7/U;

    .line 943
    .line 944
    invoke-virtual {v2}, Lq7/U;->a()Ljava/util/Map;

    .line 945
    .line 946
    .line 947
    move-result-object v8

    .line 948
    invoke-interface {v8, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 949
    .line 950
    .line 951
    move-result-object v8

    .line 952
    check-cast v8, Lq7/S;

    .line 953
    .line 954
    if-eqz v8, :cond_14

    .line 955
    .line 956
    goto :goto_13

    .line 957
    :cond_14
    invoke-static {v4}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 958
    .line 959
    .line 960
    move-result-object v8

    .line 961
    if-nez v8, :cond_15

    .line 962
    .line 963
    invoke-static {v4, v12}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 964
    .line 965
    .line 966
    move-result-object v8

    .line 967
    :cond_15
    new-instance v9, Lq7/S;

    .line 968
    .line 969
    invoke-direct {v9, v8}, Lq7/S;-><init>(Lq7/G;)V

    .line 970
    .line 971
    .line 972
    invoke-virtual {v2}, Lq7/U;->a()Ljava/util/Map;

    .line 973
    .line 974
    .line 975
    move-result-object v2

    .line 976
    invoke-interface {v2, v4, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 977
    .line 978
    .line 979
    move-object v8, v9

    .line 980
    :goto_13
    new-instance v2, Lexpo/modules/updates/UpdatesModule$x;

    .line 981
    .line 982
    invoke-direct {v2}, Lexpo/modules/updates/UpdatesModule$x;-><init>()V

    .line 983
    .line 984
    .line 985
    new-instance v9, Le7/r;

    .line 986
    .line 987
    invoke-direct {v9, v3, v0, v8, v2}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 988
    .line 989
    .line 990
    invoke-virtual {v7}, Li7/f;->p()Ljava/util/Map;

    .line 991
    .line 992
    .line 993
    move-result-object v0

    .line 994
    invoke-interface {v0, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 995
    .line 996
    .line 997
    const-string v2, "showReloadScreen"

    .line 998
    .line 999
    const-class v0, LV6/s;

    .line 1000
    .line 1001
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v0

    .line 1005
    if-eqz v0, :cond_16

    .line 1006
    .line 1007
    new-instance v0, Le7/f;

    .line 1008
    .line 1009
    const/4 v10, 0x0

    .line 1010
    new-array v3, v10, [Lq7/b;

    .line 1011
    .line 1012
    new-instance v4, Lexpo/modules/updates/UpdatesModule$f;

    .line 1013
    .line 1014
    invoke-direct {v4, v1}, Lexpo/modules/updates/UpdatesModule$f;-><init>(Lexpo/modules/updates/UpdatesModule;)V

    .line 1015
    .line 1016
    .line 1017
    invoke-direct {v0, v2, v3, v4}, Le7/f;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function2;)V

    .line 1018
    .line 1019
    .line 1020
    goto/16 :goto_19

    .line 1021
    .line 1022
    :cond_16
    invoke-virtual {v7}, Li7/f;->m()Lq7/W;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v3

    .line 1026
    sget-object v0, Lq7/c;->a:Lq7/c;

    .line 1027
    .line 1028
    new-instance v8, Lkotlin/Pair;

    .line 1029
    .line 1030
    invoke-static {v6}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v9

    .line 1034
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1035
    .line 1036
    invoke-direct {v8, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v0}, Lq7/c;->a()Ljava/util/Map;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v0

    .line 1043
    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v0

    .line 1047
    check-cast v0, Lq7/b;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 1048
    .line 1049
    if-eqz v0, :cond_17

    .line 1050
    .line 1051
    goto :goto_17

    .line 1052
    :cond_17
    :try_start_d
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 1053
    .line 1054
    sget-object v0, Lexpo/modules/updates/reloadscreen/ReloadScreenOptions$a;->b:Lh8/k;

    .line 1055
    .line 1056
    const/4 v10, 0x1

    .line 1057
    invoke-static {v6, v10, v0}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0

    .line 1061
    invoke-static {v0}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v0

    .line 1065
    sget-object v8, Lexpo/modules/updates/UpdatesModule$g;->a:Lexpo/modules/updates/UpdatesModule$g;

    .line 1066
    .line 1067
    new-instance v9, Lr7/d;

    .line 1068
    .line 1069
    invoke-direct {v9, v0, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 1070
    .line 1071
    .line 1072
    invoke-static {v9}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 1076
    goto :goto_14

    .line 1077
    :catchall_6
    move-exception v0

    .line 1078
    :try_start_e
    sget-object v8, Ll8/m;->b:Ll8/m$a;

    .line 1079
    .line 1080
    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v0

    .line 1084
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v0

    .line 1088
    :goto_14
    invoke-static {v0}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 1089
    .line 1090
    .line 1091
    move-result v8

    .line 1092
    if-eqz v8, :cond_18

    .line 1093
    .line 1094
    goto :goto_15

    .line 1095
    :cond_18
    move-object v12, v0

    .line 1096
    :goto_15
    check-cast v12, Lr7/d;

    .line 1097
    .line 1098
    if-eqz v12, :cond_19

    .line 1099
    .line 1100
    goto :goto_16

    .line 1101
    :cond_19
    invoke-static {v6}, Lkotlin/jvm/internal/F;->e(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    invoke-static {v0}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 1106
    .line 1107
    .line 1108
    move-result-object v12

    .line 1109
    :goto_16
    new-instance v0, Lq7/b;

    .line 1110
    .line 1111
    invoke-direct {v0, v12, v3}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 1112
    .line 1113
    .line 1114
    :goto_17
    filled-new-array {v0}, [Lq7/b;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v0

    .line 1118
    new-instance v3, Lexpo/modules/updates/UpdatesModule$h;

    .line 1119
    .line 1120
    invoke-direct {v3, v1}, Lexpo/modules/updates/UpdatesModule$h;-><init>(Lexpo/modules/updates/UpdatesModule;)V

    .line 1121
    .line 1122
    .line 1123
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 1124
    .line 1125
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1126
    .line 1127
    .line 1128
    move-result v1

    .line 1129
    if-eqz v1, :cond_1a

    .line 1130
    .line 1131
    new-instance v1, Le7/l;

    .line 1132
    .line 1133
    invoke-direct {v1, v2, v0, v3}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1134
    .line 1135
    .line 1136
    :goto_18
    move-object v0, v1

    .line 1137
    goto :goto_19

    .line 1138
    :cond_1a
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 1139
    .line 1140
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1141
    .line 1142
    .line 1143
    move-result v1

    .line 1144
    if-eqz v1, :cond_1b

    .line 1145
    .line 1146
    new-instance v1, Le7/h;

    .line 1147
    .line 1148
    invoke-direct {v1, v2, v0, v3}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1149
    .line 1150
    .line 1151
    goto :goto_18

    .line 1152
    :cond_1b
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 1153
    .line 1154
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1155
    .line 1156
    .line 1157
    move-result v1

    .line 1158
    if-eqz v1, :cond_1c

    .line 1159
    .line 1160
    new-instance v1, Le7/i;

    .line 1161
    .line 1162
    invoke-direct {v1, v2, v0, v3}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1163
    .line 1164
    .line 1165
    goto :goto_18

    .line 1166
    :cond_1c
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 1167
    .line 1168
    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1169
    .line 1170
    .line 1171
    move-result v1

    .line 1172
    if-eqz v1, :cond_1d

    .line 1173
    .line 1174
    new-instance v1, Le7/j;

    .line 1175
    .line 1176
    invoke-direct {v1, v2, v0, v3}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1177
    .line 1178
    .line 1179
    goto :goto_18

    .line 1180
    :cond_1d
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1181
    .line 1182
    .line 1183
    move-result v1

    .line 1184
    if-eqz v1, :cond_1e

    .line 1185
    .line 1186
    new-instance v1, Le7/n;

    .line 1187
    .line 1188
    invoke-direct {v1, v2, v0, v3}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1189
    .line 1190
    .line 1191
    goto :goto_18

    .line 1192
    :cond_1e
    new-instance v1, Le7/s;

    .line 1193
    .line 1194
    invoke-direct {v1, v2, v0, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1195
    .line 1196
    .line 1197
    goto :goto_18

    .line 1198
    :goto_19
    invoke-virtual {v7}, Li7/f;->k()Ljava/util/Map;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v1

    .line 1202
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1203
    .line 1204
    .line 1205
    sget-object v1, Le7/m;->a:Le7/m;

    .line 1206
    .line 1207
    invoke-virtual {v0, v1}, Le7/g;->n(Le7/m;)Le7/g;

    .line 1208
    .line 1209
    .line 1210
    const-string v0, "hideReloadScreen"

    .line 1211
    .line 1212
    const/4 v10, 0x0

    .line 1213
    new-array v2, v10, [Lq7/b;

    .line 1214
    .line 1215
    new-instance v3, Lexpo/modules/updates/UpdatesModule$i;

    .line 1216
    .line 1217
    invoke-direct {v3}, Lexpo/modules/updates/UpdatesModule$i;-><init>()V

    .line 1218
    .line 1219
    .line 1220
    new-instance v4, Le7/s;

    .line 1221
    .line 1222
    invoke-direct {v4, v0, v2, v3}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 1223
    .line 1224
    .line 1225
    invoke-virtual {v7}, Li7/f;->k()Ljava/util/Map;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v2

    .line 1229
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1230
    .line 1231
    .line 1232
    invoke-virtual {v4, v1}, Le7/g;->n(Le7/m;)Le7/g;

    .line 1233
    .line 1234
    .line 1235
    invoke-virtual {v7}, Lh7/a;->t()Lh7/e;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 1239
    invoke-static {}, Lz0/a;->d()V

    .line 1240
    .line 1241
    .line 1242
    return-object v0

    .line 1243
    :catchall_7
    move-exception v0

    .line 1244
    invoke-static {}, Lz0/a;->d()V

    .line 1245
    .line 1246
    .line 1247
    throw v0
.end method
