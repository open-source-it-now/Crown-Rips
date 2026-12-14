.class public abstract LV7/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV7/j$a;,
        LV7/j$b;,
        LV7/j$c;,
        LV7/j$d;,
        LV7/j$e;,
        LV7/j$f;
    }
.end annotation


# static fields
.field public static final r:LV7/j$c;

.field private static final s:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lexpo/modules/updates/d;

.field private final c:LW7/g;

.field private final d:Lexpo/modules/updates/db/UpdatesDatabase;

.field private final e:Ljava/io/File;

.field private final f:LV7/k;

.field private g:LP9/O;

.field private h:LV7/x;

.field private i:LQ7/d;

.field private j:I

.field private k:Ljava/util/List;

.field private l:Ljava/util/List;

.field private m:Ljava/util/List;

.field private final n:LS9/m;

.field private o:Ljava/util/Map;

.field private p:Lkotlin/jvm/functions/Function1;

.field private final q:LS9/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LV7/j$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LV7/j$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LV7/j;->r:LV7/j$c;

    .line 8
    .line 9
    const-class v0, LV7/j;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LV7/j;->s:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method protected constructor <init>(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;Ljava/io/File;LV7/k;LP9/O;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configuration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "logger"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "database"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "updatesDirectory"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "loaderFiles"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "scope"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LV7/j;->a:Landroid/content/Context;

    .line 40
    .line 41
    iput-object p2, p0, LV7/j;->b:Lexpo/modules/updates/d;

    .line 42
    .line 43
    iput-object p3, p0, LV7/j;->c:LW7/g;

    .line 44
    .line 45
    iput-object p4, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 46
    .line 47
    iput-object p5, p0, LV7/j;->e:Ljava/io/File;

    .line 48
    .line 49
    iput-object p6, p0, LV7/j;->f:LV7/k;

    .line 50
    .line 51
    iput-object p7, p0, LV7/j;->g:LP9/O;

    .line 52
    .line 53
    new-instance p1, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string p2, "synchronizedList(...)"

    .line 63
    .line 64
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, LV7/j;->k:Ljava/util/List;

    .line 68
    .line 69
    new-instance p1, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-static {p1}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, LV7/j;->l:Ljava/util/List;

    .line 82
    .line 83
    new-instance p1, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-static {p1}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iput-object p1, p0, LV7/j;->m:Ljava/util/List;

    .line 96
    .line 97
    const/4 p1, 0x0

    .line 98
    const/4 p2, 0x7

    .line 99
    const/4 p3, 0x0

    .line 100
    invoke-static {p3, p3, p1, p2, p1}, LS9/s;->b(IILR9/a;ILjava/lang/Object;)LS9/m;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    iput-object p1, p0, LV7/j;->n:LS9/m;

    .line 105
    .line 106
    new-instance p2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 107
    .line 108
    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, LV7/j;->o:Ljava/util/Map;

    .line 112
    .line 113
    invoke-static {p1}, LS9/d;->a(LS9/m;)LS9/q;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iput-object p1, p0, LV7/j;->q:LS9/b;

    .line 118
    .line 119
    return-void
.end method

.method public static final synthetic a(LV7/j;LX7/q;ZLo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LV7/j;->j(LX7/q;ZLo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LV7/j;)Lexpo/modules/updates/d;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->b:Lexpo/modules/updates/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LV7/j;)Lexpo/modules/updates/db/UpdatesDatabase;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LV7/j;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LV7/j;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->m:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LV7/j;)LQ7/d;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->i:LQ7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LV7/j;)Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->e:Ljava/io/File;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LV7/j;LQ7/a;LV7/j$b;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LV7/j;->n(LQ7/a;LV7/j$b;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final j(LX7/q;ZLo8/c;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    instance-of v2, v0, LV7/j$g;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, LV7/j$g;

    .line 11
    .line 12
    iget v3, v2, LV7/j$g;->n:I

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
    iput v3, v2, LV7/j$g;->n:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LV7/j$g;

    .line 25
    .line 26
    invoke-direct {v2, v1, v0}, LV7/j$g;-><init>(LV7/j;Lo8/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v2, LV7/j$g;->f:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    iget v3, v2, LV7/j$g;->n:I

    .line 36
    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x2

    .line 39
    const/4 v9, 0x1

    .line 40
    const/4 v10, 0x0

    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    if-eq v3, v9, :cond_3

    .line 44
    .line 45
    if-eq v3, v8, :cond_2

    .line 46
    .line 47
    if-ne v3, v7, :cond_1

    .line 48
    .line 49
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_6

    .line 53
    .line 54
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_2
    iget-boolean v3, v2, LV7/j$g;->e:Z

    .line 63
    .line 64
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_3
    iget-boolean v3, v2, LV7/j$g;->e:Z

    .line 70
    .line 71
    iget-object v4, v2, LV7/j$g;->d:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v4, Ljava/util/Iterator;

    .line 74
    .line 75
    iget-object v5, v2, LV7/j$g;->c:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v5, Ljava/util/List;

    .line 78
    .line 79
    iget-object v11, v2, LV7/j$g;->b:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v11, LX7/q;

    .line 82
    .line 83
    iget-object v12, v2, LV7/j$g;->a:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v12, LX7/q;

    .line 86
    .line 87
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    move-object v13, v4

    .line 91
    move-object v14, v5

    .line 92
    move-object v4, v11

    .line 93
    move v11, v3

    .line 94
    move-object v3, v12

    .line 95
    move-object v12, v2

    .line 96
    goto/16 :goto_3

    .line 97
    .line 98
    :cond_4
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-interface/range {p1 .. p1}, LX7/q;->b()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    new-instance v3, Ljava/util/HashSet;

    .line 106
    .line 107
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 108
    .line 109
    .line 110
    new-instance v4, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    :cond_5
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_6

    .line 124
    .line 125
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    move-object v11, v5

    .line 130
    check-cast v11, LQ7/a;

    .line 131
    .line 132
    invoke-virtual {v11}, LQ7/a;->j()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    invoke-virtual {v3, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    if-eqz v11, :cond_5

    .line 141
    .line 142
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    iput v0, v1, LV7/j;->j:I

    .line 151
    .line 152
    iget-object v0, v1, LV7/j;->f:LV7/k;

    .line 153
    .line 154
    iget-object v3, v1, LV7/j;->a:Landroid/content/Context;

    .line 155
    .line 156
    iget-object v5, v1, LV7/j;->b:Lexpo/modules/updates/d;

    .line 157
    .line 158
    invoke-virtual {v0, v3, v5}, LV7/k;->e(Landroid/content/Context;Lexpo/modules/updates/d;)LX7/q;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    new-instance v3, Ljava/util/ArrayList;

    .line 163
    .line 164
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    move/from16 v11, p2

    .line 172
    .line 173
    move-object v12, v2

    .line 174
    move-object v14, v3

    .line 175
    move-object v13, v4

    .line 176
    move-object/from16 v3, p1

    .line 177
    .line 178
    move-object v4, v0

    .line 179
    :goto_2
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_a

    .line 184
    .line 185
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    check-cast v0, LQ7/a;

    .line 190
    .line 191
    new-instance v2, Lkotlin/jvm/internal/E;

    .line 192
    .line 193
    invoke-direct {v2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 194
    .line 195
    .line 196
    iput-object v0, v2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 197
    .line 198
    iget-object v0, v1, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 199
    .line 200
    invoke-virtual {v0}, Lexpo/modules/updates/db/UpdatesDatabase;->O()LP7/a;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    iget-object v5, v2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v5, LQ7/a;

    .line 207
    .line 208
    invoke-virtual {v5}, LQ7/a;->j()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    invoke-virtual {v0, v5}, LP7/a;->g(Ljava/lang/String;)LQ7/a;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    if-eqz v0, :cond_7

    .line 217
    .line 218
    iget-object v5, v1, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 219
    .line 220
    invoke-virtual {v5}, Lexpo/modules/updates/db/UpdatesDatabase;->O()LP7/a;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    iget-object v15, v2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v15, LQ7/a;

    .line 227
    .line 228
    invoke-virtual {v5, v0, v15}, LP7/a;->l(LQ7/a;LQ7/a;)V

    .line 229
    .line 230
    .line 231
    iput-object v0, v2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 232
    .line 233
    :cond_7
    iget-object v0, v2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v0, LQ7/a;

    .line 236
    .line 237
    invoke-virtual {v0}, LQ7/a;->m()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    if-eqz v0, :cond_9

    .line 242
    .line 243
    iget-object v0, v1, LV7/j;->f:LV7/k;

    .line 244
    .line 245
    iget-object v5, v1, LV7/j;->a:Landroid/content/Context;

    .line 246
    .line 247
    iget-object v15, v1, LV7/j;->e:Ljava/io/File;

    .line 248
    .line 249
    iget-object v7, v2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v7, LQ7/a;

    .line 252
    .line 253
    invoke-virtual {v7}, LQ7/a;->m()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v7

    .line 257
    invoke-virtual {v0, v5, v15, v7}, LV7/k;->d(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_9

    .line 262
    .line 263
    iget-object v0, v2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v0, LQ7/a;

    .line 266
    .line 267
    sget-object v2, LV7/j$b;->b:LV7/j$b;

    .line 268
    .line 269
    iput-object v3, v12, LV7/j$g;->a:Ljava/lang/Object;

    .line 270
    .line 271
    iput-object v4, v12, LV7/j$g;->b:Ljava/lang/Object;

    .line 272
    .line 273
    iput-object v14, v12, LV7/j$g;->c:Ljava/lang/Object;

    .line 274
    .line 275
    iput-object v13, v12, LV7/j$g;->d:Ljava/lang/Object;

    .line 276
    .line 277
    iput-boolean v11, v12, LV7/j$g;->e:Z

    .line 278
    .line 279
    iput v9, v12, LV7/j$g;->n:I

    .line 280
    .line 281
    invoke-direct {v1, v0, v2, v12}, LV7/j;->n(LQ7/a;LV7/j$b;Lo8/c;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    if-ne v0, v6, :cond_8

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_8
    :goto_3
    const/4 v7, 0x3

    .line 289
    goto :goto_2

    .line 290
    :cond_9
    iget-object v15, v1, LV7/j;->g:LP9/O;

    .line 291
    .line 292
    new-instance v0, LV7/j$i;

    .line 293
    .line 294
    const/4 v5, 0x0

    .line 295
    invoke-direct/range {v0 .. v5}, LV7/j$i;-><init>(LV7/j;Lkotlin/jvm/internal/E;LX7/q;LX7/q;Lo8/c;)V

    .line 296
    .line 297
    .line 298
    const/16 v19, 0x3

    .line 299
    .line 300
    const/16 v20, 0x0

    .line 301
    .line 302
    const/16 v16, 0x0

    .line 303
    .line 304
    const/16 v17, 0x0

    .line 305
    .line 306
    move-object/from16 v18, v0

    .line 307
    .line 308
    invoke-static/range {v15 .. v20}, LP9/i;->b(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/W;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-interface {v14, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    goto :goto_3

    .line 316
    :cond_a
    iput-object v10, v12, LV7/j$g;->a:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object v10, v12, LV7/j$g;->b:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object v10, v12, LV7/j$g;->c:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v10, v12, LV7/j$g;->d:Ljava/lang/Object;

    .line 323
    .line 324
    iput-boolean v11, v12, LV7/j$g;->e:Z

    .line 325
    .line 326
    iput v8, v12, LV7/j$g;->n:I

    .line 327
    .line 328
    invoke-static {v14, v12}, LP9/f;->a(Ljava/util/Collection;Lo8/c;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    if-ne v0, v6, :cond_b

    .line 333
    .line 334
    goto :goto_5

    .line 335
    :cond_b
    move v3, v11

    .line 336
    move-object v2, v12

    .line 337
    :goto_4
    :try_start_1
    iget-object v0, v1, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 338
    .line 339
    new-instance v4, LV7/j$h;

    .line 340
    .line 341
    invoke-direct {v4, v3, v1, v10}, LV7/j$h;-><init>(ZLV7/j;Lo8/c;)V

    .line 342
    .line 343
    .line 344
    const/4 v3, 0x3

    .line 345
    iput v3, v2, LV7/j$g;->n:I

    .line 346
    .line 347
    invoke-static {v0, v4, v2}, Lq0/r;->d(Lq0/q;Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 351
    if-ne v0, v6, :cond_c

    .line 352
    .line 353
    :goto_5
    return-object v6

    .line 354
    :cond_c
    :goto_6
    invoke-direct {v1}, LV7/j;->k()LV7/j$d;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    return-object v0

    .line 359
    :catch_0
    move-exception v0

    .line 360
    new-instance v1, Ljava/io/IOException;

    .line 361
    .line 362
    const-string v2, "Error while adding new update to database"

    .line 363
    .line 364
    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 365
    .line 366
    .line 367
    throw v1

    .line 368
    :catch_1
    move-exception v0

    .line 369
    throw v0
.end method

.method private final k()LV7/j$d;
    .locals 4

    .line 1
    iget-object v0, p0, LV7/j;->h:LV7/x;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LV7/x;->c()LX7/n;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object v1, LX7/k;->a:LX7/k;

    .line 13
    .line 14
    iget-object v2, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 15
    .line 16
    iget-object v3, p0, LV7/j;->b:Lexpo/modules/updates/d;

    .line 17
    .line 18
    invoke-virtual {v1, v0, v2, v3}, LX7/k;->h(LX7/n;Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, LV7/j;->h:LV7/x;

    .line 22
    .line 23
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LV7/x;->a()LV7/y$a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, LV7/y$a;->a()LV7/w;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    :goto_0
    new-instance v1, LV7/j$d;

    .line 39
    .line 40
    iget-object v2, p0, LV7/j;->i:LQ7/d;

    .line 41
    .line 42
    invoke-direct {v1, v2, v0}, LV7/j$d;-><init>(LQ7/d;LV7/w;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, LV7/j;->t()V

    .line 46
    .line 47
    .line 48
    return-object v1
.end method

.method private final n(LQ7/a;LV7/j$b;Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, LV7/j$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LV7/j$j;

    .line 7
    .line 8
    iget v1, v0, LV7/j$j;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LV7/j$j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LV7/j$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LV7/j$j;-><init>(LV7/j;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LV7/j$j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LV7/j$j;->d:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, LV7/j$j;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LV7/j$b;

    .line 41
    .line 42
    invoke-static {p3}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    sget-object p3, LV7/j$f;->a:[I

    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    aget p3, p3, v2

    .line 64
    .line 65
    if-eq p3, v3, :cond_5

    .line 66
    .line 67
    const/4 v2, 0x2

    .line 68
    if-eq p3, v2, :cond_4

    .line 69
    .line 70
    const/4 v2, 0x3

    .line 71
    if-ne p3, v2, :cond_3

    .line 72
    .line 73
    iget-object p3, p0, LV7/j;->k:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    new-instance p0, Ll8/k;

    .line 80
    .line 81
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p0

    .line 85
    :cond_4
    iget-object p3, p0, LV7/j;->l:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_5
    iget-object p3, p0, LV7/j;->m:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    :goto_1
    sget-object p3, LV7/j$b;->a:LV7/j$b;

    .line 97
    .line 98
    if-eq p2, p3, :cond_6

    .line 99
    .line 100
    sget-object p3, LV7/j$b;->b:LV7/j$b;

    .line 101
    .line 102
    if-ne p2, p3, :cond_7

    .line 103
    .line 104
    :cond_6
    iget-object p3, p0, LV7/j;->o:Ljava/util/Map;

    .line 105
    .line 106
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 107
    .line 108
    invoke-static {v4, v5}, Lkotlin/coroutines/jvm/internal/b;->b(D)Ljava/lang/Double;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-interface {p3, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    invoke-direct {p0}, LV7/j;->r()V

    .line 116
    .line 117
    .line 118
    :cond_7
    iget-object p3, p0, LV7/j;->n:LS9/m;

    .line 119
    .line 120
    new-instance v2, LV7/j$a;

    .line 121
    .line 122
    iget-object v4, p0, LV7/j;->m:Ljava/util/List;

    .line 123
    .line 124
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    iget-object v5, p0, LV7/j;->l:Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    add-int/2addr v4, v5

    .line 135
    iget-object v5, p0, LV7/j;->k:Ljava/util/List;

    .line 136
    .line 137
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    iget p0, p0, LV7/j;->j:I

    .line 142
    .line 143
    invoke-direct {v2, p1, v4, v5, p0}, LV7/j$a;-><init>(LQ7/a;III)V

    .line 144
    .line 145
    .line 146
    iput-object p2, v0, LV7/j$j;->a:Ljava/lang/Object;

    .line 147
    .line 148
    iput v3, v0, LV7/j$j;->d:I

    .line 149
    .line 150
    invoke-interface {p3, v2, v0}, LS9/m;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    if-ne p0, v1, :cond_8

    .line 155
    .line 156
    return-object v1

    .line 157
    :cond_8
    return-object p2
.end method

.method private final r()V
    .locals 4

    .line 1
    iget v0, p0, LV7/j;->j:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LV7/j;->o:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L0(Ljava/lang/Iterable;)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget v2, p0, LV7/j;->j:I

    .line 16
    .line 17
    int-to-double v2, v2

    .line 18
    div-double/2addr v0, v2

    .line 19
    iget-object p0, p0, LV7/j;->p:Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method private final s(LX7/q;Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-interface {p1}, LX7/q;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LX7/q;->d()LQ7/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 12
    .line 13
    invoke-virtual {p2}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, LP7/e;->g(LQ7/d;)V

    .line 21
    .line 22
    .line 23
    iget-object p2, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 24
    .line 25
    invoke-virtual {p2}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2, p1}, LP7/e;->s(LQ7/d;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LV7/j;->i:LQ7/d;

    .line 33
    .line 34
    invoke-direct {p0}, LV7/j;->k()LV7/j$d;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_0
    invoke-interface {p1}, LX7/q;->d()LQ7/d;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 44
    .line 45
    invoke-virtual {v1}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, LQ7/d;->d()Ljava/util/UUID;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v1, v2}, LP7/e;->o(Ljava/util/UUID;)LQ7/d;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    invoke-virtual {v1}, LQ7/d;->l()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v0}, LQ7/d;->l()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_1

    .line 75
    .line 76
    iget-object v2, p0, LV7/j;->c:LW7/g;

    .line 77
    .line 78
    const-string v3, "Loaded an update with the same ID but a different scopeKey than one we already have on disk. This is a server error. Overwriting the scopeKey and loading the existing update."

    .line 79
    .line 80
    const/4 v4, 0x2

    .line 81
    const/4 v5, 0x0

    .line 82
    invoke-static {v2, v3, v5, v4, v5}, LW7/g;->q(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 86
    .line 87
    invoke-virtual {v2}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v0}, LQ7/d;->l()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v2, v1, v3}, LP7/e;->x(LQ7/d;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_1
    if-eqz v1, :cond_2

    .line 99
    .line 100
    invoke-virtual {v1}, LQ7/d;->m()LR7/b;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    sget-object v3, LR7/b;->a:LR7/b;

    .line 105
    .line 106
    if-ne v2, v3, :cond_2

    .line 107
    .line 108
    iget-object v2, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 109
    .line 110
    invoke-virtual {v2}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v1}, LQ7/d;->d()Ljava/util/UUID;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v2, v3}, LP7/e;->j(Ljava/util/UUID;)LQ7/a;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    if-eqz v2, :cond_2

    .line 123
    .line 124
    iput-object v1, p0, LV7/j;->i:LQ7/d;

    .line 125
    .line 126
    invoke-direct {p0}, LV7/j;->k()LV7/j$d;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_2
    const/4 v2, 0x0

    .line 132
    if-nez v1, :cond_4

    .line 133
    .line 134
    iput-object v0, p0, LV7/j;->i:LQ7/d;

    .line 135
    .line 136
    invoke-virtual {v0}, LQ7/d;->m()LR7/b;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sget-object v1, LR7/b;->c:LR7/b;

    .line 141
    .line 142
    if-ne v0, v1, :cond_3

    .line 143
    .line 144
    const/4 v2, 0x1

    .line 145
    :cond_3
    if-nez v2, :cond_5

    .line 146
    .line 147
    iget-object v0, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 148
    .line 149
    invoke-virtual {v0}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iget-object v1, p0, LV7/j;->i:LQ7/d;

    .line 154
    .line 155
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v1}, LP7/e;->g(LQ7/d;)V

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_4
    iput-object v1, p0, LV7/j;->i:LQ7/d;

    .line 163
    .line 164
    :cond_5
    :goto_0
    invoke-direct {p0, p1, v2, p2}, LV7/j;->j(LX7/q;ZLo8/c;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    return-object p0
.end method

.method private final t()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LV7/j;->h:LV7/x;

    .line 3
    .line 4
    iput-object v0, p0, LV7/j;->i:LQ7/d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, p0, LV7/j;->j:I

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {v1}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "synchronizedList(...)"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, LV7/j;->k:Ljava/util/List;

    .line 24
    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-static {v1}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, LV7/j;->l:Ljava/util/List;

    .line 38
    .line 39
    new-instance v1, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-static {v1}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iput-object v1, p0, LV7/j;->m:Ljava/util/List;

    .line 52
    .line 53
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v1, p0, LV7/j;->o:Ljava/util/Map;

    .line 59
    .line 60
    iput-object v0, p0, LV7/j;->p:Lkotlin/jvm/functions/Function1;

    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final i(LQ7/a;D)V
    .locals 1

    .line 1
    const-string v0, "asset"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object p3, p0, LV7/j;->o:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {p3, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, LV7/j;->r()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method protected final l()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m()LS9/b;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/j;->q:LS9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p2, LV7/j$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LV7/j$k;

    .line 7
    .line 8
    iget v1, v0, LV7/j$k;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LV7/j$k;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LV7/j$k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LV7/j$k;-><init>(LV7/j;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LV7/j$k;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LV7/j$k;->d:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    return-object p2

    .line 45
    :catch_0
    move-exception p1

    .line 46
    goto :goto_4

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p1, v0, LV7/j$k;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 58
    .line 59
    :try_start_1
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :try_start_2
    iget-object p2, p0, LV7/j;->d:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 67
    .line 68
    iget-object v2, p0, LV7/j;->b:Lexpo/modules/updates/d;

    .line 69
    .line 70
    iput-object p1, v0, LV7/j$k;->a:Ljava/lang/Object;

    .line 71
    .line 72
    iput v4, v0, LV7/j$k;->d:I

    .line 73
    .line 74
    invoke-virtual {p0, p2, v2, v0}, LV7/j;->q(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;Lo8/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-ne p2, v1, :cond_4

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_4
    :goto_1
    check-cast p2, LV7/x;

    .line 82
    .line 83
    iput-object p2, p0, LV7/j;->h:LV7/x;

    .line 84
    .line 85
    invoke-virtual {p2}, LV7/x;->b()LV7/y$b;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    const/4 v4, 0x0

    .line 90
    if-eqz v2, :cond_5

    .line 91
    .line 92
    invoke-virtual {v2}, LV7/y$b;->a()LX7/q;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    move-object v2, v4

    .line 98
    :goto_2
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, LV7/j$e;

    .line 103
    .line 104
    if-eqz v2, :cond_7

    .line 105
    .line 106
    invoke-virtual {p1}, LV7/j$e;->a()Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_7

    .line 111
    .line 112
    iput-object v4, v0, LV7/j$k;->a:Ljava/lang/Object;

    .line 113
    .line 114
    iput v3, v0, LV7/j$k;->d:I

    .line 115
    .line 116
    invoke-direct {p0, v2, v0}, LV7/j;->s(LX7/q;Lo8/c;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-ne p0, v1, :cond_6

    .line 121
    .line 122
    :goto_3
    return-object v1

    .line 123
    :cond_6
    return-object p0

    .line 124
    :cond_7
    iput-object v4, p0, LV7/j;->i:LQ7/d;

    .line 125
    .line 126
    invoke-direct {p0}, LV7/j;->k()LV7/j$d;

    .line 127
    .line 128
    .line 129
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 130
    return-object p0

    .line 131
    :goto_4
    iget-object p0, p0, LV7/j;->c:LW7/g;

    .line 132
    .line 133
    const-string p2, "Load error"

    .line 134
    .line 135
    sget-object v0, LW7/b;->n:LW7/b;

    .line 136
    .line 137
    invoke-virtual {p0, p2, p1, v0}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 138
    .line 139
    .line 140
    throw p1
.end method

.method protected abstract p(LQ7/a;Ljava/io/File;Lexpo/modules/updates/d;LQ7/d;LQ7/d;Lo8/c;)Ljava/lang/Object;
.end method

.method protected abstract q(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;Lo8/c;)Ljava/lang/Object;
.end method

.method public final u(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV7/j;->p:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-void
.end method
