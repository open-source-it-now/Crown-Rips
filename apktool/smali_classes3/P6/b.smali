.class public LP6/b;
.super Lh7/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "LP6/b;",
        "Lh7/c;",
        "<init>",
        "()V",
        "",
        "",
        "p",
        "()Ljava/util/List;",
        "Lh7/e;",
        "e",
        "()Lh7/e;",
        "Landroid/content/Context;",
        "o",
        "()Landroid/content/Context;",
        "context",
        "expo-font_release"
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

.method public static final synthetic m(Lkotlin/jvm/internal/E;LP6/b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP6/b;->n(Lkotlin/jvm/internal/E;LP6/b;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/internal/E;LP6/b;)Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/List;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p1}, LP6/b;->p()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    return-object v0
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

.method private final p()Ljava/util/List;
    .locals 9

    .line 1
    invoke-direct {p0}, LP6/b;->o()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Lkotlin/text/Regex;

    .line 10
    .line 11
    const-string v1, "^(.+?)(_bold|_italic|_bold_italic)?\\.(ttf|otf)$"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lw3/a;->c:Lw3/a$b;

    .line 17
    .line 18
    invoke-virtual {v1}, Lw3/a$b;->c()Lw3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Lw3/a;->d()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "fonts/"

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const/4 v2, 0x0

    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    new-instance v3, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    array-length v4, p0

    .line 41
    const/4 v5, 0x0

    .line 42
    move v6, v5

    .line 43
    :goto_0
    if-ge v6, v4, :cond_2

    .line 44
    .line 45
    aget-object v7, p0, v6

    .line 46
    .line 47
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 v8, 0x2

    .line 51
    invoke-static {v0, v7, v5, v8, v2}, Lkotlin/text/Regex;->b(Lkotlin/text/Regex;Ljava/lang/CharSequence;IILjava/lang/Object;)Lkotlin/text/MatchResult;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    if-eqz v7, :cond_0

    .line 56
    .line 57
    invoke-interface {v7}, Lkotlin/text/MatchResult;->b()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    if-eqz v7, :cond_0

    .line 62
    .line 63
    const/4 v8, 0x1

    .line 64
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    check-cast v7, Ljava/lang/String;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_0
    move-object v7, v2

    .line 72
    :goto_1
    if-eqz v7, :cond_1

    .line 73
    .line 74
    invoke-interface {v3, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move-object v2, v3

    .line 81
    :cond_3
    if-nez v2, :cond_4

    .line 82
    .line 83
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    :cond_4
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->Z0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    new-instance v0, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_6

    .line 105
    .line 106
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    move-object v2, v1

    .line 111
    check-cast v2, Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {v2}, Lkotlin/text/StringsKt;->f0(Ljava/lang/CharSequence;)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_5

    .line 118
    .line 119
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_6
    return-object v0
.end method


# virtual methods
.method public e()Lh7/e;
    .locals 11

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-class v1, Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v2, ".ModuleDefinition"

    .line 18
    .line 19
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "["

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v4, "ExpoModulesCore"

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v4, "] "

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2}, Lz0/a;->b(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :try_start_0
    new-instance v2, Lh7/d;

    .line 57
    .line 58
    invoke-direct {v2, p0}, Lh7/d;-><init>(Lh7/c;)V

    .line 59
    .line 60
    .line 61
    new-instance v3, Lkotlin/jvm/internal/E;

    .line 62
    .line 63
    invoke-direct {v3}, Lkotlin/jvm/internal/E;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v4, "ExpoFontLoader"

    .line 67
    .line 68
    invoke-virtual {v2, v4}, Lh7/a;->r(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v4, "getLoadedFonts"

    .line 72
    .line 73
    new-instance v5, Le7/r;

    .line 74
    .line 75
    const/4 v6, 0x0

    .line 76
    new-array v6, v6, [Lq7/b;

    .line 77
    .line 78
    sget-object v7, Lq7/U;->a:Lq7/U;

    .line 79
    .line 80
    invoke-virtual {v7}, Lq7/U;->a()Ljava/util/Map;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    invoke-interface {v8, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    check-cast v8, Lq7/S;

    .line 89
    .line 90
    const/4 v9, 0x0

    .line 91
    if-eqz v8, :cond_0

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    invoke-static {v0}, Lq7/T;->a(Ljava/lang/Class;)Lq7/G;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    if-nez v8, :cond_1

    .line 99
    .line 100
    invoke-static {v0, v9}, Lq7/T;->b(Ljava/lang/Class;Lh8/k;)Lq7/G;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    :cond_1
    new-instance v10, Lq7/S;

    .line 105
    .line 106
    invoke-direct {v10, v8}, Lq7/S;-><init>(Lq7/G;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v7}, Lq7/U;->a()Ljava/util/Map;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    invoke-interface {v7, v0, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-object v8, v10

    .line 117
    :goto_0
    new-instance v0, LP6/b$d;

    .line 118
    .line 119
    invoke-direct {v0, v3, p0}, LP6/b$d;-><init>(Lkotlin/jvm/internal/E;LP6/b;)V

    .line 120
    .line 121
    .line 122
    invoke-direct {v5, v4, v6, v8, v0}, Le7/r;-><init>(Ljava/lang/String;[Lq7/b;Lq7/S;Lkotlin/jvm/functions/Function1;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2}, Li7/f;->p()Ljava/util/Map;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    const-string v0, "loadAsync"

    .line 133
    .line 134
    invoke-virtual {v2}, Li7/f;->m()Lq7/W;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    sget-object v5, Lq7/c;->a:Lq7/c;

    .line 139
    .line 140
    new-instance v6, Lkotlin/Pair;

    .line 141
    .line 142
    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 147
    .line 148
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v5}, Lq7/c;->a()Ljava/util/Map;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    check-cast v5, Lq7/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 160
    .line 161
    if-eqz v5, :cond_2

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_2
    :try_start_1
    sget-object v5, Ll8/m;->b:Ll8/m$a;

    .line 165
    .line 166
    sget-object v5, Lh8/u;->l:Lh8/p$a;

    .line 167
    .line 168
    invoke-static {v5}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    sget-object v6, LP6/b$a;->a:LP6/b$a;

    .line 173
    .line 174
    new-instance v7, Lr7/d;

    .line 175
    .line 176
    invoke-direct {v7, v5, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v7}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 183
    goto :goto_1

    .line 184
    :catchall_0
    move-exception v5

    .line 185
    :try_start_2
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    .line 186
    .line 187
    invoke-static {v5}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-static {v5}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    :goto_1
    invoke-static {v5}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-eqz v6, :cond_3

    .line 200
    .line 201
    move-object v5, v9

    .line 202
    :cond_3
    check-cast v5, Lr7/d;

    .line 203
    .line 204
    if-eqz v5, :cond_4

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-static {v5}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    :goto_2
    new-instance v6, Lq7/b;

    .line 216
    .line 217
    invoke-direct {v6, v5, v4}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 218
    .line 219
    .line 220
    move-object v5, v6

    .line 221
    :goto_3
    sget-object v6, Lq7/c;->a:Lq7/c;

    .line 222
    .line 223
    new-instance v7, Lkotlin/Pair;

    .line 224
    .line 225
    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 226
    .line 227
    .line 228
    move-result-object v8

    .line 229
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 230
    .line 231
    invoke-direct {v7, v8, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v6}, Lq7/c;->a()Ljava/util/Map;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    check-cast v6, Lq7/b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 243
    .line 244
    if-eqz v6, :cond_5

    .line 245
    .line 246
    goto :goto_7

    .line 247
    :cond_5
    :try_start_3
    sget-object v6, Ll8/m;->b:Ll8/m$a;

    .line 248
    .line 249
    sget-object v6, Lh8/u;->l:Lh8/p$a;

    .line 250
    .line 251
    invoke-static {v6}, Lr7/h;->a(Lh8/p;)Lr7/a;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    sget-object v7, LP6/b$b;->a:LP6/b$b;

    .line 256
    .line 257
    new-instance v8, Lr7/d;

    .line 258
    .line 259
    invoke-direct {v8, v6, v7}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v8}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 266
    goto :goto_4

    .line 267
    :catchall_1
    move-exception v6

    .line 268
    :try_start_4
    sget-object v7, Ll8/m;->b:Ll8/m$a;

    .line 269
    .line 270
    invoke-static {v6}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v6

    .line 274
    invoke-static {v6}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v6

    .line 278
    :goto_4
    invoke-static {v6}, Ll8/m;->f(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v7

    .line 282
    if-eqz v7, :cond_6

    .line 283
    .line 284
    goto :goto_5

    .line 285
    :cond_6
    move-object v9, v6

    .line 286
    :goto_5
    check-cast v9, Lr7/d;

    .line 287
    .line 288
    if-eqz v9, :cond_7

    .line 289
    .line 290
    goto :goto_6

    .line 291
    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/F;->l(Ljava/lang/Class;)Lkotlin/reflect/o;

    .line 292
    .line 293
    .line 294
    move-result-object v6

    .line 295
    invoke-static {v6}, Lr7/g;->c(Lkotlin/reflect/o;)Lr7/d;

    .line 296
    .line 297
    .line 298
    move-result-object v9

    .line 299
    :goto_6
    new-instance v6, Lq7/b;

    .line 300
    .line 301
    invoke-direct {v6, v9, v4}, Lq7/b;-><init>(Lr7/d;Lq7/W;)V

    .line 302
    .line 303
    .line 304
    :goto_7
    filled-new-array {v5, v6}, [Lq7/b;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    new-instance v5, LP6/b$c;

    .line 309
    .line 310
    invoke-direct {v5, p0, v3}, LP6/b$c;-><init>(LP6/b;Lkotlin/jvm/internal/E;)V

    .line 311
    .line 312
    .line 313
    const-class p0, Lkotlin/Unit;

    .line 314
    .line 315
    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 316
    .line 317
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    if-eqz v3, :cond_8

    .line 322
    .line 323
    new-instance p0, Le7/l;

    .line 324
    .line 325
    invoke-direct {p0, v0, v4, v5}, Le7/l;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 326
    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_8
    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 330
    .line 331
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    if-eqz v3, :cond_9

    .line 336
    .line 337
    new-instance p0, Le7/h;

    .line 338
    .line 339
    invoke-direct {p0, v0, v4, v5}, Le7/h;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 340
    .line 341
    .line 342
    goto :goto_8

    .line 343
    :cond_9
    sget-object v3, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 344
    .line 345
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v3

    .line 349
    if-eqz v3, :cond_a

    .line 350
    .line 351
    new-instance p0, Le7/i;

    .line 352
    .line 353
    invoke-direct {p0, v0, v4, v5}, Le7/i;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 354
    .line 355
    .line 356
    goto :goto_8

    .line 357
    :cond_a
    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 358
    .line 359
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    move-result v3

    .line 363
    if-eqz v3, :cond_b

    .line 364
    .line 365
    new-instance p0, Le7/j;

    .line 366
    .line 367
    invoke-direct {p0, v0, v4, v5}, Le7/j;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 368
    .line 369
    .line 370
    goto :goto_8

    .line 371
    :cond_b
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result p0

    .line 375
    if-eqz p0, :cond_c

    .line 376
    .line 377
    new-instance p0, Le7/n;

    .line 378
    .line 379
    invoke-direct {p0, v0, v4, v5}, Le7/n;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 380
    .line 381
    .line 382
    goto :goto_8

    .line 383
    :cond_c
    new-instance p0, Le7/s;

    .line 384
    .line 385
    invoke-direct {p0, v0, v4, v5}, Le7/s;-><init>(Ljava/lang/String;[Lq7/b;Lkotlin/jvm/functions/Function1;)V

    .line 386
    .line 387
    .line 388
    :goto_8
    invoke-virtual {v2}, Li7/f;->k()Ljava/util/Map;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-interface {v1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v2}, Lh7/a;->t()Lh7/e;

    .line 396
    .line 397
    .line 398
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 399
    invoke-static {}, Lz0/a;->d()V

    .line 400
    .line 401
    .line 402
    return-object p0

    .line 403
    :catchall_2
    move-exception p0

    .line 404
    invoke-static {}, Lz0/a;->d()V

    .line 405
    .line 406
    .line 407
    throw p0
.end method
