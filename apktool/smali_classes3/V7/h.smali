.class public final LV7/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV7/h$a;,
        LV7/h$b;,
        LV7/h$c;,
        LV7/h$d;,
        LV7/h$e;
    }
.end annotation


# static fields
.field public static final h:LV7/h$b;


# instance fields
.field private final a:Ljava/io/File;

.field private final b:Ljava/lang/String;

.field private final c:Lexpo/modules/updates/d;

.field private final d:LW7/g;

.field private final e:Lexpo/modules/updates/db/UpdatesDatabase;

.field private f:Lokhttp3/OkHttpClient;

.field private g:Lx8/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LV7/h$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LV7/h$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LV7/h;->h:LV7/h$b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljava/lang/String;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;)V
    .locals 2

    .line 1
    const-string v0, "filesDirectory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "easClientID"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "configuration"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "logger"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "database"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LV7/h;->a:Ljava/io/File;

    .line 30
    .line 31
    iput-object p2, p0, LV7/h;->b:Ljava/lang/String;

    .line 32
    .line 33
    iput-object p3, p0, LV7/h;->c:Lexpo/modules/updates/d;

    .line 34
    .line 35
    iput-object p4, p0, LV7/h;->d:LW7/g;

    .line 36
    .line 37
    iput-object p5, p0, LV7/h;->e:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 38
    .line 39
    new-instance p1, Lokhttp3/OkHttpClient$Builder;

    .line 40
    .line 41
    invoke-direct {p1}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0}, LV7/h;->u()Lokhttp3/Cache;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1, p2}, Lokhttp3/OkHttpClient$Builder;->cache(Lokhttp3/Cache;)Lokhttp3/OkHttpClient$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p3}, Lexpo/modules/updates/d;->l()I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    int-to-long p4, p2

    .line 57
    const-wide/16 v0, 0x2710

    .line 58
    .line 59
    invoke-static {p4, p5, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 60
    .line 61
    .line 62
    move-result-wide p4

    .line 63
    sget-object p2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 64
    .line 65
    invoke-virtual {p1, p4, p5, p2}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p3}, Lexpo/modules/updates/d;->l()I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    int-to-long p3, p3

    .line 74
    invoke-static {p3, p4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 75
    .line 76
    .line 77
    move-result-wide p3

    .line 78
    invoke-virtual {p1, p3, p4, p2}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object p2, LV7/a;->a:LV7/a;

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, LV7/h;->f:Lokhttp3/OkHttpClient;

    .line 93
    .line 94
    new-instance p1, LV7/f;

    .line 95
    .line 96
    invoke-direct {p1}, LV7/f;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object p1, p0, LV7/h;->g:Lx8/n;

    .line 100
    .line 101
    return-void
.end method

.method private final A(Lokhttp3/Response;)LV7/h$e;
    .locals 9

    .line 1
    const-string p0, "im"

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    invoke-static {p1, p0, v0, v1, v0}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 p0, 0x0

    .line 10
    if-eqz v2, :cond_3

    .line 11
    .line 12
    const/4 v8, 0x1

    .line 13
    new-array v3, v8, [C

    .line 14
    .line 15
    const/16 v4, 0x2c

    .line 16
    .line 17
    aput-char v4, v3, p0

    .line 18
    .line 19
    const/4 v6, 0x6

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-static/range {v2 .. v7}, Lkotlin/text/StringsKt;->I0(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    new-instance v3, Ljava/util/ArrayList;

    .line 30
    .line 31
    const/16 v4, 0xa

    .line 32
    .line 33
    invoke-static {v2, v4}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_0

    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v4}, Lkotlin/text/StringsKt;->d1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-eqz v3, :cond_3

    .line 84
    .line 85
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    check-cast v3, Ljava/lang/String;

    .line 90
    .line 91
    const-string v4, "bsdiff"

    .line 92
    .line 93
    invoke-static {v3, v4, v8}, Lkotlin/text/StringsKt;->w(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_2

    .line 98
    .line 99
    move p0, v8

    .line 100
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez p0, :cond_4

    .line 105
    .line 106
    const/16 v3, 0xe2

    .line 107
    .line 108
    if-eq v2, v3, :cond_4

    .line 109
    .line 110
    return-object v0

    .line 111
    :cond_4
    new-instance v3, LV7/h$e;

    .line 112
    .line 113
    const-string v4, "expo-base-update-id"

    .line 114
    .line 115
    invoke-static {p1, v4, v0, v1, v0}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-direct {v3, p0, v2, p1}, LV7/h$e;-><init>(ZILjava/lang/String;)V

    .line 120
    .line 121
    .line 122
    return-object v3
.end method

.method private final D(LQ7/a;Ljava/io/File;Ljava/io/File;LQ7/d;Lkotlin/jvm/functions/Function2;)LV7/h$d;
    .locals 7

    .line 1
    invoke-virtual {p1}, LQ7/a;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    invoke-virtual {p4}, LQ7/d;->d()Ljava/util/UUID;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    iget-object v0, p0, LV7/h;->e:Lexpo/modules/updates/db/UpdatesDatabase;

    .line 12
    .line 13
    invoke-virtual {v0}, Lexpo/modules/updates/db/UpdatesDatabase;->Q()LP7/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p4}, LP7/e;->j(Ljava/util/UUID;)LQ7/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_5

    .line 22
    .line 23
    invoke-virtual {v0}, LQ7/a;->m()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    sget-object v2, Lc8/a;->a:Lc8/a;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Lc8/a;->e(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-direct {p0, v0, p2, p5}, LV7/h;->s(LQ7/a;Ljava/io/File;Lkotlin/jvm/functions/Function2;)Ljava/io/File;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p2, Ljava/io/File;

    .line 43
    .line 44
    invoke-direct {p2, p3, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    if-eqz p3, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0}, LQ7/a;->c()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    if-eqz p3, :cond_2

    .line 58
    .line 59
    :try_start_0
    sget-object p5, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 60
    .line 61
    invoke-virtual {p5, p2}, Lexpo/modules/updates/g;->k(Ljava/io/File;)[B

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p5, v0}, Lexpo/modules/updates/g;->m([B)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    goto :goto_1

    .line 70
    :catch_0
    const/4 p5, 0x0

    .line 71
    :goto_1
    if-eqz p5, :cond_2

    .line 72
    .line 73
    invoke-static {p3, p5}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 80
    .line 81
    new-instance v0, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v1, "Asset hash mismatch for update "

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v3, "; expected="

    .line 95
    .line 96
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v4, " actual="

    .line 103
    .line 104
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    sget-object v5, LW7/b;->o:LW7/b;

    .line 115
    .line 116
    invoke-virtual {p4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    invoke-virtual {p1}, LQ7/a;->j()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p0, v0, v5, v6, p1}, LW7/g;->p(Ljava/lang/String;LW7/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    if-eqz v2, :cond_1

    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 130
    .line 131
    .line 132
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 133
    .line 134
    new-instance p1, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :cond_2
    new-instance p0, LV7/h$d;

    .line 166
    .line 167
    invoke-direct {p0, p2, v2}, LV7/h$d;-><init>(Ljava/io/File;Z)V

    .line 168
    .line 169
    .line 170
    return-object p0

    .line 171
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 172
    .line 173
    new-instance p1, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    const-string p3, "Base asset "

    .line 179
    .line 180
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string p2, " is missing; cannot apply patch"

    .line 187
    .line 188
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p0

    .line 199
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 200
    .line 201
    new-instance p1, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 204
    .line 205
    .line 206
    const-string p2, "Launch asset for update "

    .line 207
    .line 208
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string p2, " is missing a relative path"

    .line 215
    .line 216
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p0

    .line 227
    :cond_5
    new-instance p0, Ljava/io/IOException;

    .line 228
    .line 229
    new-instance p1, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 232
    .line 233
    .line 234
    const-string p2, "Launch asset not found for current update "

    .line 235
    .line 236
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :cond_6
    new-instance p0, Ljava/io/IOException;

    .line 251
    .line 252
    invoke-virtual {p1}, LQ7/a;->j()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    new-instance p2, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 259
    .line 260
    .line 261
    const-string p3, "Received patch for non-launch asset "

    .line 262
    .line 263
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw p0
.end method

.method private final E(LV7/h$e;LQ7/d;)Z
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    const-string v0, "toLowerCase(...)"

    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p2}, LQ7/d;->d()Ljava/util/UUID;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 19
    .line 20
    invoke-virtual {p2, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object p2, p0

    .line 29
    :goto_0
    invoke-virtual {p1}, LV7/h$e;->a()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 36
    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p1}, LV7/h$e;->b()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v1, 0x0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, LV7/h$e;->c()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const/16 v0, 0xe2

    .line 56
    .line 57
    if-eq p1, v0, :cond_2

    .line 58
    .line 59
    return v1

    .line 60
    :cond_2
    if-nez p0, :cond_3

    .line 61
    .line 62
    return v1

    .line 63
    :cond_3
    if-eqz p2, :cond_4

    .line 64
    .line 65
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-nez p0, :cond_4

    .line 70
    .line 71
    return v1

    .line 72
    :cond_4
    const/4 p0, 0x1

    .line 73
    return p0
.end method

.method public static synthetic a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV7/h;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;D)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV7/h;->n(Lkotlin/jvm/functions/Function1;D)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(LV7/h;LQ7/a;Lorg/json/JSONObject;LV7/c;Ljava/io/File;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, LV7/h;->t(LQ7/a;Lorg/json/JSONObject;LV7/c;Ljava/io/File;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(LV7/h;)Lokhttp3/OkHttpClient;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/h;->f:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    return-object p0
.end method

.method private final e(Lokhttp3/Request$Builder;Lorg/json/JSONObject;)Lokhttp3/Request$Builder;
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto/16 :goto_2

    .line 4
    .line 5
    :cond_0
    invoke-virtual {p2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "keys(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/sequences/j;->g(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_c

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    const-class v1, Ljava/lang/Object;

    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-class v2, Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const-string v3, "null cannot be cast to non-null type kotlin.Any"

    .line 54
    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 66
    .line 67
    invoke-direct {p0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    sget-object v2, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 72
    .line 73
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 84
    .line 85
    .line 86
    move-result-wide v1

    .line 87
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    goto/16 :goto_1

    .line 92
    .line 93
    :cond_3
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 94
    .line 95
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 104
    .line 105
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    goto :goto_1

    .line 114
    :cond_4
    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 115
    .line 116
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_5

    .line 125
    .line 126
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 127
    .line 128
    .line 129
    move-result-wide v1

    .line 130
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    goto :goto_1

    .line 135
    :cond_5
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 136
    .line 137
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-eqz v2, :cond_6

    .line 146
    .line 147
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    goto :goto_1

    .line 156
    :cond_6
    const-class v2, Lorg/json/JSONArray;

    .line 157
    .line 158
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_8

    .line 167
    .line 168
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-eqz v1, :cond_7

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_7
    new-instance p0, Ljava/lang/NullPointerException;

    .line 176
    .line 177
    invoke-direct {p0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    throw p0

    .line 181
    :cond_8
    const-class v2, Lorg/json/JSONObject;

    .line 182
    .line 183
    invoke-static {v2}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_a

    .line 192
    .line 193
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    if-eqz v1, :cond_9

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_9
    new-instance p0, Ljava/lang/NullPointerException;

    .line 201
    .line 202
    invoke-direct {p0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p0

    .line 206
    :cond_a
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    if-eqz v1, :cond_b

    .line 211
    .line 212
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 217
    .line 218
    .line 219
    goto/16 :goto_0

    .line 220
    .line 221
    :cond_b
    new-instance p0, Ljava/lang/NullPointerException;

    .line 222
    .line 223
    invoke-direct {p0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p0

    .line 227
    :cond_c
    :goto_2
    return-object p1
.end method

.method private static final g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .line 1
    const-string v0, "baseFilePath"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newFilePath"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "patchFilePath"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1, p2}, Lexpo/modules/updates/BSPatch;->applyPatch(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method private final h(LQ7/a;Lokhttp3/ResponseBody;Ljava/io/File;Ljava/io/File;LQ7/d;LQ7/d;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)[B
    .locals 7

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v2, p2

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p8

    .line 8
    invoke-virtual/range {v0 .. v6}, LV7/h;->C(LQ7/a;Lokhttp3/ResponseBody;Ljava/io/File;Ljava/io/File;LQ7/d;Lkotlin/jvm/functions/Function2;)LV7/h$d;

    .line 9
    .line 10
    .line 11
    move-result-object p8

    .line 12
    move-object p5, v1

    .line 13
    :try_start_0
    invoke-virtual {p8}, LV7/h$d;->a()Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p6, :cond_0

    .line 18
    .line 19
    invoke-virtual {p6}, LQ7/d;->d()Ljava/util/UUID;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    if-eqz p4, :cond_0

    .line 24
    .line 25
    invoke-virtual {p4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p4

    .line 29
    :goto_0
    move-object p6, p4

    .line 30
    move-object p4, p7

    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    move-object p0, v0

    .line 34
    goto :goto_2

    .line 35
    :cond_0
    const/4 p4, 0x0

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    invoke-virtual/range {p0 .. p6}, LV7/h;->f(Ljava/io/File;Lokhttp3/ResponseBody;Ljava/io/File;Ljava/lang/String;LQ7/a;Ljava/lang/String;)[B

    .line 38
    .line 39
    .line 40
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    invoke-virtual {p8}, LV7/h$d;->b()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p8}, LV7/h$d;->a()Ljava/io/File;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 52
    .line 53
    .line 54
    :cond_1
    return-object p0

    .line 55
    :goto_2
    invoke-virtual {p8}, LV7/h$d;->b()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p8}, LV7/h$d;->a()Ljava/io/File;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 66
    .line 67
    .line 68
    :cond_2
    throw p0
.end method

.method private final i(Ljava/lang/String;Lorg/json/JSONObject;LX7/n;LX7/o;Lorg/json/JSONObject;Ljava/lang/String;Lexpo/modules/updates/d;LW7/g;)LV7/y$b;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    const-string v0, "isVerified"

    .line 3
    .line 4
    invoke-virtual {p2, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 5
    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p7}, Lexpo/modules/updates/d;->f()LN7/f;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_3

    .line 12
    .line 13
    invoke-virtual {p4}, LX7/o;->a()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v1, "getBytes(...)"

    .line 24
    .line 25
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p4, p1, p6}, LN7/f;->h(Ljava/lang/String;[BLjava/lang/String;)LN7/i;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, LN7/i;->b()LN7/j;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object p4, LN7/j;->b:LN7/j;

    .line 37
    .line 38
    if-eq p1, p4, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0}, LN7/i;->b()LN7/j;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object p4, LN7/j;->c:LN7/j;

    .line 45
    .line 46
    if-eq p1, p4, :cond_3

    .line 47
    .line 48
    sget-object p1, LX7/r;->a:LX7/r;

    .line 49
    .line 50
    invoke-virtual {p1, p2, p3, p5, p7}, LX7/r;->b(Lorg/json/JSONObject;LX7/n;Lorg/json/JSONObject;Lexpo/modules/updates/d;)LX7/q;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1}, LX7/q;->a()Lz7/d;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0}, LN7/i;->a()LN7/g;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-eqz p0, :cond_1

    .line 63
    .line 64
    invoke-virtual {p0}, LN7/g;->a()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p4

    .line 68
    invoke-virtual {p1}, Lz7/d;->a()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p6

    .line 72
    invoke-static {p4, p6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p4

    .line 76
    if-eqz p4, :cond_0

    .line 77
    .line 78
    invoke-virtual {p0}, LN7/g;->b()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p1}, Lz7/d;->g()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-eqz p0, :cond_0

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :catch_0
    move-exception p0

    .line 94
    goto :goto_2

    .line 95
    :cond_0
    new-instance p0, Ljava/security/cert/CertificateException;

    .line 96
    .line 97
    const-string p1, "Code signing certificate project ID or scope key does not match project ID or scope key in response"

    .line 98
    .line 99
    invoke-direct {p0, p1}, Ljava/security/cert/CertificateException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p0

    .line 103
    :cond_1
    :goto_0
    const-string p0, "Manifest code signing signature verified successfully"

    .line 104
    .line 105
    const/4 p1, 0x2

    .line 106
    const/4 p4, 0x0

    .line 107
    invoke-static {p8, p0, p4, p1, p4}, LW7/g;->k(LW7/g;Ljava/lang/String;LW7/b;ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const/4 p0, 0x1

    .line 111
    invoke-virtual {p2, v0, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 116
    .line 117
    const-string p1, "Incorrect signature"

    .line 118
    .line 119
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    :cond_3
    :goto_1
    sget-object p0, LX7/r;->a:LX7/r;

    .line 124
    .line 125
    invoke-virtual {p0, p2, p3, p5, p7}, LX7/r;->b(Lorg/json/JSONObject;LX7/n;Lorg/json/JSONObject;Lexpo/modules/updates/d;)LX7/q;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    sget-object p1, La8/g;->a:La8/g;

    .line 130
    .line 131
    invoke-interface {p0}, LX7/q;->d()LQ7/d;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p3}, LX7/n;->d()Lorg/json/JSONObject;

    .line 139
    .line 140
    .line 141
    move-result-object p3

    .line 142
    invoke-virtual {p1, p2, p3}, La8/g;->a(LQ7/d;Lorg/json/JSONObject;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-eqz p1, :cond_4

    .line 147
    .line 148
    new-instance p1, LV7/y$b;

    .line 149
    .line 150
    invoke-direct {p1, p0}, LV7/y$b;-><init>(LX7/q;)V

    .line 151
    .line 152
    .line 153
    return-object p1

    .line 154
    :cond_4
    new-instance p0, Ljava/lang/Exception;

    .line 155
    .line 156
    const-string p1, "Manifest filters do not match manifest content for downloaded manifest"

    .line 157
    .line 158
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw p0

    .line 162
    :goto_2
    sget-object p1, LW7/b;->i:LW7/b;

    .line 163
    .line 164
    const-string p2, "Code signing verification failed for manifest"

    .line 165
    .line 166
    invoke-virtual {p8, p2, p0, p1}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 167
    .line 168
    .line 169
    new-instance p1, Ljava/io/IOException;

    .line 170
    .line 171
    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    throw p1
.end method

.method public static synthetic m(LV7/h;LQ7/a;Ljava/io/File;Lorg/json/JSONObject;LQ7/d;LQ7/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lo8/c;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    and-int/lit8 p10, p9, 0x20

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p10, :cond_0

    .line 5
    .line 6
    move-object p6, v0

    .line 7
    :cond_0
    and-int/lit8 p9, p9, 0x40

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    move-object p7, v0

    .line 12
    :cond_1
    invoke-virtual/range {p0 .. p8}, LV7/h;->l(LQ7/a;Ljava/io/File;Lorg/json/JSONObject;LQ7/d;LQ7/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/functions/Function1;D)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method

.method private final p(Lokhttp3/Request;LV7/c;Lo8/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LP9/p;

    .line 2
    .line 3
    invoke-static {p3}, Lp8/b;->c(Lo8/c;)Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, LP9/p;-><init>(Lo8/c;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LP9/p;->E()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, LV7/h;->d(LV7/h;)Lokhttp3/OkHttpClient;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0, p1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p1, LV7/h$h;

    .line 23
    .line 24
    invoke-direct {p1, p0}, LV7/h$h;-><init>(Lokhttp3/Call;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, p1}, LP9/n;->f(Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    :try_start_0
    invoke-interface {p0}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const/4 p1, 0x0

    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    new-instance p1, LV7/e;

    .line 44
    .line 45
    invoke-direct {p1, v1, p2}, LV7/e;-><init>(Lokhttp3/ResponseBody;LV7/c;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2, p1}, Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_0

    .line 61
    :catch_0
    move-exception p0

    .line 62
    goto :goto_2

    .line 63
    :cond_0
    :goto_0
    sget-object p2, Ll8/m;->b:Ll8/m$a;

    .line 64
    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move-object p0, p1

    .line 69
    :goto_1
    invoke-static {p0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-interface {v0, p0}, Lo8/c;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :goto_2
    sget-object p1, Ll8/m;->b:Ll8/m$a;

    .line 78
    .line 79
    invoke-static {p0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-interface {v0, p0}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :goto_3
    invoke-virtual {v0}, LP9/p;->y()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p0, p1, :cond_2

    .line 99
    .line 100
    invoke-static {p3}, Lkotlin/coroutines/jvm/internal/h;->c(Lo8/c;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return-object p0
.end method

.method static synthetic q(LV7/h;Lokhttp3/Request;LV7/c;Lo8/c;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LV7/h;->p(Lokhttp3/Request;LV7/c;Lo8/c;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final s(LQ7/a;Ljava/io/File;Lkotlin/jvm/functions/Function2;)Ljava/io/File;
    .locals 1

    .line 1
    if-eqz p3, :cond_3

    .line 2
    .line 3
    new-instance p0, Ljava/io/File;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p2, ".base"

    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-direct {p0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/io/File;->mkdirs()Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    invoke-interface {p3, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    return-object p0

    .line 45
    :goto_1
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 46
    .line 47
    .line 48
    instance-of p0, p1, Ljava/io/IOException;

    .line 49
    .line 50
    if-eqz p0, :cond_1

    .line 51
    .line 52
    move-object p0, p1

    .line 53
    check-cast p0, Ljava/io/IOException;

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    :goto_2
    if-eqz p0, :cond_2

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 61
    .line 62
    const-string p2, "Failed to extract the embedded launch asset"

    .line 63
    .line 64
    invoke-direct {p0, p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    :goto_3
    throw p0

    .line 68
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 69
    .line 70
    const-string p1, "The launch asset lives in the app binary and cannot be extracted without an extractor"

    .line 71
    .line 72
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p0
.end method

.method private final t(LQ7/a;Lorg/json/JSONObject;LV7/c;Ljava/io/File;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p6, LV7/h$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, LV7/h$j;

    .line 7
    .line 8
    iget v1, v0, LV7/h$j;->f:I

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
    iput v1, v0, LV7/h$j;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LV7/h$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, LV7/h$j;-><init>(LV7/h;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p6, v0, LV7/h$j;->d:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LV7/h$j;->f:I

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
    iget-object p0, v0, LV7/h$j;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lokhttp3/Request;

    .line 41
    .line 42
    iget-object p1, v0, LV7/h$j;->b:Ljava/lang/Object;

    .line 43
    .line 44
    move-object p5, p1

    .line 45
    check-cast p5, Ljava/lang/String;

    .line 46
    .line 47
    iget-object p1, v0, LV7/h$j;->a:Ljava/lang/Object;

    .line 48
    .line 49
    move-object p4, p1

    .line 50
    check-cast p4, Ljava/io/File;

    .line 51
    .line 52
    invoke-static {p6}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p6}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p6, p0, LV7/h;->c:Lexpo/modules/updates/d;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-virtual {p0, p1, p2, p6, v2}, LV7/h;->j(LQ7/a;Lorg/json/JSONObject;Lexpo/modules/updates/d;Z)Lokhttp3/Request;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p4, v0, LV7/h$j;->a:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object p5, v0, LV7/h$j;->b:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object p1, v0, LV7/h$j;->c:Ljava/lang/Object;

    .line 79
    .line 80
    iput v3, v0, LV7/h$j;->f:I

    .line 81
    .line 82
    invoke-direct {p0, p1, p3, v0}, LV7/h;->p(Lokhttp3/Request;LV7/c;Lo8/c;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p6

    .line 86
    if-ne p6, v1, :cond_3

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_3
    move-object p0, p1

    .line 90
    :goto_1
    check-cast p6, Lokhttp3/Response;

    .line 91
    .line 92
    :try_start_0
    invoke-virtual {p6}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 93
    .line 94
    .line 95
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    if-eqz p1, :cond_5

    .line 97
    .line 98
    :try_start_1
    invoke-virtual {p6}, Lokhttp3/Response;->isSuccessful()Z

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-eqz p0, :cond_4

    .line 103
    .line 104
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 105
    .line 106
    .line 107
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 108
    :try_start_2
    sget-object p2, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 109
    .line 110
    invoke-virtual {p2, p0, p4, p5}, Lexpo/modules/updates/g;->n(Ljava/io/InputStream;Ljava/io/File;Ljava/lang/String;)[B

    .line 111
    .line 112
    .line 113
    move-result-object p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 114
    const/4 p3, 0x0

    .line 115
    :try_start_3
    invoke-static {p0, p3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 116
    .line 117
    .line 118
    :try_start_4
    invoke-static {p1, p3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 119
    .line 120
    .line 121
    invoke-static {p6, p3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    return-object p2

    .line 125
    :catchall_0
    move-exception p0

    .line 126
    goto :goto_3

    .line 127
    :catchall_1
    move-exception p0

    .line 128
    goto :goto_2

    .line 129
    :catchall_2
    move-exception p2

    .line 130
    :try_start_5
    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 131
    :catchall_3
    move-exception p3

    .line 132
    :try_start_6
    invoke-static {p0, p2}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 133
    .line 134
    .line 135
    throw p3

    .line 136
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 137
    .line 138
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-direct {p0, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 146
    :goto_2
    :try_start_7
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 147
    :catchall_4
    move-exception p2

    .line 148
    :try_start_8
    invoke-static {p1, p0}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    throw p2

    .line 152
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 153
    .line 154
    invoke-virtual {p0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    new-instance p2, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string p3, "Fallback asset download response from "

    .line 164
    .line 165
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string p0, " had no body"

    .line 172
    .line 173
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 184
    :goto_3
    :try_start_9
    throw p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 185
    :catchall_5
    move-exception p1

    .line 186
    invoke-static {p6, p0}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    throw p1
.end method

.method private final u()Lokhttp3/Cache;
    .locals 3

    .line 1
    new-instance v0, Lokhttp3/Cache;

    .line 2
    .line 3
    invoke-direct {p0}, LV7/h;->v()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/high16 v1, 0x3200000

    .line 8
    .line 9
    int-to-long v1, v1

    .line 10
    invoke-direct {v0, p0, v1, v2}, Lokhttp3/Cache;-><init>(Ljava/io/File;J)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method private final v()Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object p0, p0, LV7/h;->a:Ljava/io/File;

    .line 4
    .line 5
    const-string v1, "okhttp"

    .line 6
    .line 7
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method private final w(Ljava/io/File;LQ7/a;LQ7/d;)Z
    .locals 6

    .line 1
    invoke-virtual {p2}, LQ7/a;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :try_start_0
    sget-object v4, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 12
    .line 13
    invoke-virtual {v4, p1}, Lexpo/modules/updates/g;->k(Ljava/io/File;)[B

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    invoke-virtual {v4, v5}, Lexpo/modules/updates/g;->m([B)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 29
    .line 30
    invoke-virtual {p2}, LQ7/a;->j()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1}, Ljava/io/File;->length()J

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    new-instance p1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v1, "Existing file for asset "

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, " did not match expected hash (size "

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v0, " bytes); re-downloading"

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    sget-object v0, LW7/b;->o:LW7/b;

    .line 69
    .line 70
    if-eqz p3, :cond_2

    .line 71
    .line 72
    invoke-virtual {p3}, LQ7/d;->d()Ljava/util/UUID;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    if-eqz p3, :cond_2

    .line 77
    .line 78
    invoke-virtual {p3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    :cond_2
    invoke-virtual {p2}, LQ7/a;->j()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p0, p1, v0, v3, p2}, LW7/g;->p(Ljava/lang/String;LW7/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return v2

    .line 90
    :catch_0
    move-exception p1

    .line 91
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 92
    .line 93
    invoke-virtual {p2}, LQ7/a;->j()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    new-instance v1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v4, "Failed to hash existing file for asset "

    .line 107
    .line 108
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v0, "; re-downloading: "

    .line 115
    .line 116
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    sget-object v0, LW7/b;->o:LW7/b;

    .line 127
    .line 128
    if-eqz p3, :cond_3

    .line 129
    .line 130
    invoke-virtual {p3}, LQ7/d;->d()Ljava/util/UUID;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    if-eqz p3, :cond_3

    .line 135
    .line 136
    invoke-virtual {p3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    :cond_3
    invoke-virtual {p2}, LQ7/a;->j()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    invoke-virtual {p0, p1, v0, v3, p2}, LW7/g;->p(Ljava/lang/String;LW7/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    return v2
.end method

.method private final x(LX7/p;Ljava/lang/String;)LV7/y$a;
    .locals 4

    .line 1
    invoke-virtual {p1}, LX7/p;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    iget-object v1, p0, LV7/h;->c:Lexpo/modules/updates/d;

    .line 6
    .line 7
    invoke-virtual {v1}, Lexpo/modules/updates/d;->f()LN7/f;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    invoke-virtual {p1}, LX7/p;->c()LX7/o;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, LX7/o;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "getBytes(...)"

    .line 28
    .line 29
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p1, v2, p2}, LN7/f;->h(Ljava/lang/String;[BLjava/lang/String;)LN7/i;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, LN7/i;->b()LN7/j;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    sget-object v1, LN7/j;->b:LN7/j;

    .line 41
    .line 42
    if-eq p2, v1, :cond_2

    .line 43
    .line 44
    invoke-virtual {p1}, LN7/i;->b()LN7/j;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v1, LN7/j;->c:LN7/j;

    .line 49
    .line 50
    if-eq p2, v1, :cond_3

    .line 51
    .line 52
    sget-object p2, LV7/w;->b:LV7/w$a;

    .line 53
    .line 54
    invoke-virtual {p2, v0}, LV7/w$a;->a(Ljava/lang/String;)LV7/w;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p1}, LN7/i;->a()LN7/g;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    invoke-virtual {p1}, LN7/g;->a()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p2}, LV7/w;->a()LV7/v;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-eqz v2, :cond_0

    .line 73
    .line 74
    invoke-virtual {v2}, LV7/v;->a()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception p1

    .line 80
    goto :goto_2

    .line 81
    :cond_0
    const/4 v2, 0x0

    .line 82
    :goto_0
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_1

    .line 87
    .line 88
    invoke-virtual {p1}, LN7/g;->b()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p2}, LV7/w;->a()LV7/v;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p2}, LV7/v;->b()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    new-instance p1, Ljava/security/cert/CertificateException;

    .line 108
    .line 109
    const-string p2, "Code signing certificate project ID or scope key does not match project ID or scope key in response part"

    .line 110
    .line 111
    invoke-direct {p1, p2}, Ljava/security/cert/CertificateException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p1

    .line 115
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 116
    .line 117
    const-string p2, "Incorrect signature"

    .line 118
    .line 119
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    :cond_3
    :goto_1
    new-instance p0, LV7/y$a;

    .line 124
    .line 125
    sget-object p1, LV7/w;->b:LV7/w$a;

    .line 126
    .line 127
    invoke-virtual {p1, v0}, LV7/w$a;->a(Ljava/lang/String;)LV7/w;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p0, p1}, LV7/y$a;-><init>(LV7/w;)V

    .line 132
    .line 133
    .line 134
    return-object p0

    .line 135
    :goto_2
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 136
    .line 137
    sget-object p2, LW7/b;->i:LW7/b;

    .line 138
    .line 139
    const-string v0, "Code signing verification failed for directive"

    .line 140
    .line 141
    invoke-virtual {p0, v0, p1, p2}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 142
    .line 143
    .line 144
    new-instance p0, Ljava/io/IOException;

    .line 145
    .line 146
    invoke-direct {p0, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 147
    .line 148
    .line 149
    throw p0
.end method

.method private final y(LX7/p;Lorg/json/JSONObject;Ljava/lang/String;)LV7/y$b;
    .locals 9

    .line 1
    invoke-virtual {p1}, LX7/p;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    new-instance v2, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-virtual {p1}, LX7/p;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LX7/p;->b()LX7/n;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1}, LX7/p;->c()LX7/o;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    iget-object v7, p0, LV7/h;->c:Lexpo/modules/updates/d;

    .line 23
    .line 24
    iget-object v8, p0, LV7/h;->d:LW7/g;

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    move-object v5, p2

    .line 28
    move-object v6, p3

    .line 29
    invoke-direct/range {v0 .. v8}, LV7/h;->i(Ljava/lang/String;Lorg/json/JSONObject;LX7/n;LX7/o;Lorg/json/JSONObject;Ljava/lang/String;Lexpo/modules/updates/d;LW7/g;)LV7/y$b;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private final z(Lokhttp3/Response;Lokhttp3/ResponseBody;LX7/n;)LV7/x;
    .locals 9

    .line 1
    const-wide/16 v0, 0x1

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Lokhttp3/Response;->peekBody(J)Lokhttp3/ResponseBody;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->bytes()[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    array-length p1, p1

    .line 12
    const/4 v0, 0x0

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    move-object p2, v0

    .line 16
    move-object v1, p2

    .line 17
    move-object v2, v1

    .line 18
    move-object v3, v2

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :try_start_0
    new-instance p1, Lokhttp3/MultipartReader;

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lokhttp3/MultipartReader;-><init>(Lokhttp3/ResponseBody;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 23
    .line 24
    .line 25
    move-object p2, v0

    .line 26
    move-object v1, p2

    .line 27
    move-object v2, v1

    .line 28
    move-object v3, v2

    .line 29
    :goto_0
    :try_start_1
    invoke-virtual {p1}, Lokhttp3/MultipartReader;->nextPart()Lokhttp3/MultipartReader$Part;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    if-nez v4, :cond_9

    .line 34
    .line 35
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    :try_start_2
    invoke-static {p1, v0}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 38
    .line 39
    .line 40
    :goto_1
    if-eqz v1, :cond_1

    .line 41
    .line 42
    :try_start_3
    new-instance p1, Lorg/json/JSONObject;

    .line 43
    .line 44
    invoke-direct {p1, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :catch_0
    move-exception p1

    .line 49
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 50
    .line 51
    sget-object p2, LW7/b;->n:LW7/b;

    .line 52
    .line 53
    const-string p3, "Failed to parse multipart remote update extensions part"

    .line 54
    .line 55
    invoke-virtual {p0, p3, p1, p2}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 56
    .line 57
    .line 58
    new-instance p0, Ljava/io/IOException;

    .line 59
    .line 60
    invoke-direct {p0, p3, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_1
    move-object p1, v0

    .line 65
    :goto_2
    iget-object v1, p0, LV7/h;->c:Lexpo/modules/updates/d;

    .line 66
    .line 67
    invoke-virtual {v1}, Lexpo/modules/updates/d;->i()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    if-eqz p2, :cond_2

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 77
    .line 78
    const-string p2, "Multipart response missing manifest part. Manifest is required in version 0 of the expo-updates protocol. This may be due to the response being for a different protocol version."

    .line 79
    .line 80
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 84
    .line 85
    sget-object p2, LW7/b;->n:LW7/b;

    .line 86
    .line 87
    const-string p3, "Invalid update response"

    .line 88
    .line 89
    invoke-virtual {p0, p3, p1, p2}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 90
    .line 91
    .line 92
    new-instance p0, Ljava/io/IOException;

    .line 93
    .line 94
    invoke-direct {p0, p3, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw p0

    .line 98
    :cond_3
    :goto_3
    const-string v1, "expo-signature"

    .line 99
    .line 100
    if-eqz p2, :cond_4

    .line 101
    .line 102
    new-instance v4, LX7/p;

    .line 103
    .line 104
    new-instance v5, LX7/o;

    .line 105
    .line 106
    invoke-virtual {p2}, Lkotlin/Pair;->d()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Lokhttp3/Headers;

    .line 111
    .line 112
    invoke-virtual {v6, v1}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-direct {v5, v6}, LX7/o;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    check-cast p2, Ljava/lang/String;

    .line 124
    .line 125
    invoke-direct {v4, p3, v5, p2}, LX7/p;-><init>(LX7/n;LX7/o;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_4
    move-object v4, v0

    .line 130
    :goto_4
    iget-object p2, p0, LV7/h;->c:Lexpo/modules/updates/d;

    .line 131
    .line 132
    invoke-virtual {p2}, Lexpo/modules/updates/d;->i()Z

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    if-eqz p2, :cond_6

    .line 137
    .line 138
    :cond_5
    move-object p2, v0

    .line 139
    goto :goto_5

    .line 140
    :cond_6
    if-eqz v3, :cond_5

    .line 141
    .line 142
    new-instance p2, LX7/p;

    .line 143
    .line 144
    new-instance v5, LX7/o;

    .line 145
    .line 146
    invoke-virtual {v3}, Lkotlin/Pair;->d()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    check-cast v6, Lokhttp3/Headers;

    .line 151
    .line 152
    invoke-virtual {v6, v1}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-direct {v5, v1}, LX7/o;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    check-cast v1, Ljava/lang/String;

    .line 164
    .line 165
    invoke-direct {p2, p3, v5, v1}, LX7/p;-><init>(LX7/n;LX7/o;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    :goto_5
    if-eqz v4, :cond_7

    .line 169
    .line 170
    invoke-direct {p0, v4, p1, v2}, LV7/h;->y(LX7/p;Lorg/json/JSONObject;Ljava/lang/String;)LV7/y$b;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    goto :goto_6

    .line 175
    :cond_7
    move-object p1, v0

    .line 176
    :goto_6
    if-eqz p2, :cond_8

    .line 177
    .line 178
    invoke-direct {p0, p2, v2}, LV7/h;->x(LX7/p;Ljava/lang/String;)LV7/y$a;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    :cond_8
    new-instance p0, LV7/x;

    .line 183
    .line 184
    invoke-direct {p0, p3, p1, v0}, LV7/x;-><init>(LX7/n;LV7/y$b;LV7/y$a;)V

    .line 185
    .line 186
    .line 187
    return-object p0

    .line 188
    :catch_1
    move-exception p1

    .line 189
    goto/16 :goto_a

    .line 190
    .line 191
    :catchall_0
    move-exception p2

    .line 192
    goto/16 :goto_9

    .line 193
    .line 194
    :cond_9
    :try_start_4
    invoke-virtual {v4}, Lokhttp3/MultipartReader$Part;->headers()Lokhttp3/Headers;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    invoke-virtual {v4}, Lokhttp3/MultipartReader$Part;->body()Lokio/j;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    const-string v7, "content-disposition"

    .line 203
    .line 204
    invoke-virtual {v5, v7}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    if-eqz v7, :cond_e

    .line 209
    .line 210
    sget-object v8, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 211
    .line 212
    invoke-virtual {v8, v7}, Lexpo/modules/updates/g;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    if-eqz v7, :cond_e

    .line 217
    .line 218
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 219
    .line 220
    .line 221
    move-result v8

    .line 222
    sparse-switch v8, :sswitch_data_0

    .line 223
    .line 224
    .line 225
    goto :goto_7

    .line 226
    :sswitch_0
    const-string v8, "manifest"

    .line 227
    .line 228
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    if-nez v7, :cond_a

    .line 233
    .line 234
    goto :goto_7

    .line 235
    :cond_a
    new-instance p2, Lkotlin/Pair;

    .line 236
    .line 237
    invoke-interface {v6}, Lokio/j;->l1()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    invoke-direct {p2, v6, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    goto :goto_7

    .line 245
    :catchall_1
    move-exception p2

    .line 246
    goto :goto_8

    .line 247
    :sswitch_1
    const-string v8, "directive"

    .line 248
    .line 249
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v7

    .line 253
    if-nez v7, :cond_b

    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_b
    new-instance v3, Lkotlin/Pair;

    .line 257
    .line 258
    invoke-interface {v6}, Lokio/j;->l1()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    invoke-direct {v3, v6, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    goto :goto_7

    .line 266
    :sswitch_2
    const-string v5, "certificate_chain"

    .line 267
    .line 268
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    if-nez v5, :cond_c

    .line 273
    .line 274
    goto :goto_7

    .line 275
    :cond_c
    invoke-interface {v6}, Lokio/j;->l1()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    goto :goto_7

    .line 280
    :sswitch_3
    const-string v5, "extensions"

    .line 281
    .line 282
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v5

    .line 286
    if-nez v5, :cond_d

    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_d
    invoke-interface {v6}, Lokio/j;->l1()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    :cond_e
    :goto_7
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 294
    .line 295
    :try_start_5
    invoke-static {v4, v0}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 296
    .line 297
    .line 298
    goto/16 :goto_0

    .line 299
    .line 300
    :goto_8
    :try_start_6
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 301
    :catchall_2
    move-exception p3

    .line 302
    :try_start_7
    invoke-static {v4, p2}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 303
    .line 304
    .line 305
    throw p3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 306
    :goto_9
    :try_start_8
    throw p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 307
    :catchall_3
    move-exception p3

    .line 308
    :try_start_9
    invoke-static {p1, p2}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 309
    .line 310
    .line 311
    throw p3
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    .line 312
    :goto_a
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 313
    .line 314
    sget-object p2, LW7/b;->n:LW7/b;

    .line 315
    .line 316
    const-string p3, "Error while reading multipart remote update response"

    .line 317
    .line 318
    invoke-virtual {p0, p3, p1, p2}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 319
    .line 320
    .line 321
    new-instance p0, Ljava/io/IOException;

    .line 322
    .line 323
    invoke-direct {p0, p3, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 324
    .line 325
    .line 326
    throw p0

    .line 327
    :sswitch_data_0
    .sparse-switch
        -0x6bd993ec -> :sswitch_3
        -0x3e4851e7 -> :sswitch_2
        -0x395ff7b1 -> :sswitch_1
        0x7c92e2f -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public final B(Lokhttp3/Response;)LV7/x;
    .locals 6

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lokhttp3/Response;->headers()Lokhttp3/Headers;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "expo-protocol-version"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "expo-manifest-filters"

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "expo-server-defined-headers"

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v4, LX7/n;

    .line 29
    .line 30
    invoke-direct {v4, v1, v3, v2}, LX7/n;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/16 v3, 0xcc

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    if-eq v2, v3, :cond_3

    .line 45
    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {v1}, Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    invoke-virtual {v2}, Lokhttp3/MediaType;->type()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move-object v2, v5

    .line 61
    :goto_0
    const-string v3, "multipart"

    .line 62
    .line 63
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    invoke-direct {p0, p1, v1, v4}, LV7/h;->z(Lokhttp3/Response;Lokhttp3/ResponseBody;LX7/n;)LV7/x;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_2
    new-instance v1, LX7/p;

    .line 75
    .line 76
    new-instance v2, LX7/o;

    .line 77
    .line 78
    const-string v3, "expo-signature"

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-direct {v2, v0}, LX7/o;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-direct {v1, v4, v2, p1}, LX7/p;-><init>(LX7/n;LX7/o;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-direct {p0, v1, v5, v5}, LV7/h;->y(LX7/p;Lorg/json/JSONObject;Ljava/lang/String;)LV7/y$b;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    new-instance p1, LV7/x;

    .line 106
    .line 107
    invoke-direct {p1, v4, p0, v5}, LV7/x;-><init>(LX7/n;LV7/y$b;LV7/y$a;)V

    .line 108
    .line 109
    .line 110
    return-object p1

    .line 111
    :cond_3
    :goto_1
    invoke-virtual {v4}, LX7/n;->e()Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    invoke-virtual {v4}, LX7/n;->e()Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-lez p1, :cond_4

    .line 126
    .line 127
    new-instance p0, LV7/x;

    .line 128
    .line 129
    invoke-direct {p0, v4, v5, v5}, LV7/x;-><init>(LX7/n;LV7/y$b;LV7/y$a;)V

    .line 130
    .line 131
    .line 132
    return-object p0

    .line 133
    :cond_4
    new-instance p1, Ljava/io/IOException;

    .line 134
    .line 135
    const-string v0, "Empty body"

    .line 136
    .line 137
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 141
    .line 142
    sget-object v0, LW7/b;->n:LW7/b;

    .line 143
    .line 144
    const-string v1, "Invalid update response"

    .line 145
    .line 146
    invoke-virtual {p0, v1, p1, v0}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 147
    .line 148
    .line 149
    new-instance p0, Ljava/io/IOException;

    .line 150
    .line 151
    invoke-direct {p0, v1, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    throw p0
.end method

.method public final C(LQ7/a;Lokhttp3/ResponseBody;Ljava/io/File;Ljava/io/File;LQ7/d;Lkotlin/jvm/functions/Function2;)LV7/h$d;
    .locals 7

    .line 1
    const-string v0, "asset"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "responseBody"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "destination"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "updatesDirectory"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "launchedUpdate"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    move-object v1, p0

    .line 27
    move-object v2, p1

    .line 28
    move-object v3, p3

    .line 29
    move-object v4, p4

    .line 30
    move-object v5, p5

    .line 31
    move-object v6, p6

    .line 32
    :try_start_0
    invoke-direct/range {v1 .. v6}, LV7/h;->D(LQ7/a;Ljava/io/File;Ljava/io/File;LQ7/d;Lkotlin/jvm/functions/Function2;)LV7/h$d;

    .line 33
    .line 34
    .line 35
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    return-object p0

    .line 37
    :catch_0
    move-exception v0

    .line 38
    move-object p0, v0

    .line 39
    invoke-virtual {p2}, Lokhttp3/ResponseBody;->close()V

    .line 40
    .line 41
    .line 42
    instance-of p1, p0, Ljava/io/IOException;

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    throw p0

    .line 47
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 48
    .line 49
    const-string p2, "Failed to prepare asset for diff"

    .line 50
    .line 51
    invoke-direct {p1, p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final f(Ljava/io/File;Lokhttp3/ResponseBody;Ljava/io/File;Ljava/lang/String;LQ7/a;Ljava/lang/String;)[B
    .locals 7

    .line 1
    const-string v0, "getAbsolutePath(...)"

    .line 2
    .line 3
    const-string v1, "baseFile"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "diffBody"

    .line 9
    .line 10
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "destination"

    .line 14
    .line 15
    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "asset"

    .line 19
    .line 20
    invoke-static {p5, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Ljava/io/File;

    .line 24
    .line 25
    invoke-virtual {p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    new-instance v3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, ".patch"

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Ljava/io/File;

    .line 50
    .line 51
    invoke-virtual {p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    new-instance v4, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v3, ".patched"

    .line 64
    .line 65
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const/4 v3, 0x0

    .line 76
    :try_start_0
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    if-eqz v4, :cond_0

    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :catchall_0
    move-exception p0

    .line 87
    goto/16 :goto_3

    .line 88
    .line 89
    :catch_0
    move-exception p1

    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_0
    :goto_0
    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    if-eqz v4, :cond_1

    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    .line 99
    .line 100
    .line 101
    :cond_1
    invoke-virtual {p2}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    .line 102
    .line 103
    .line 104
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    :try_start_1
    new-instance v4, Ljava/io/FileOutputStream;

    .line 106
    .line 107
    invoke-direct {v4, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 108
    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    const/4 v6, 0x2

    .line 112
    :try_start_2
    invoke-static {p2, v4, v5, v6, v3}, Lu8/b;->b(Ljava/io/InputStream;Ljava/io/OutputStream;IILjava/lang/Object;)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 113
    .line 114
    .line 115
    :try_start_3
    invoke-static {v4, v3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 116
    .line 117
    .line 118
    :try_start_4
    invoke-static {p2, v3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    iget-object p2, p0, LV7/h;->g:Lx8/n;

    .line 122
    .line 123
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-interface {p2, p1, v4, v5}, Lx8/n;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    check-cast p1, Ljava/lang/Number;

    .line 149
    .line 150
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-nez p1, :cond_4

    .line 155
    .line 156
    new-instance p1, Ljava/io/FileInputStream;

    .line 157
    .line 158
    invoke-direct {p1, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 159
    .line 160
    .line 161
    :try_start_5
    sget-object p2, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 162
    .line 163
    invoke-virtual {p2, p1, p3, p4}, Lexpo/modules/updates/g;->n(Ljava/io/InputStream;Ljava/io/File;Ljava/lang/String;)[B

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    iget-object p3, p0, LV7/h;->d:LW7/g;

    .line 168
    .line 169
    invoke-virtual {p5}, LQ7/a;->j()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p4

    .line 173
    new-instance v0, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    const-string v4, "Applied diff for asset "

    .line 179
    .line 180
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p4

    .line 190
    sget-object v0, LW7/b;->b:LW7/b;

    .line 191
    .line 192
    invoke-virtual {p5}, LQ7/a;->j()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-virtual {p3, p4, v0, p6, v4}, LW7/g;->j(Ljava/lang/String;LW7/b;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 197
    .line 198
    .line 199
    :try_start_6
    invoke-static {p1, v3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    if-eqz p0, :cond_2

    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 209
    .line 210
    .line 211
    :cond_2
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 212
    .line 213
    .line 214
    move-result p0

    .line 215
    if-eqz p0, :cond_3

    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 218
    .line 219
    .line 220
    :cond_3
    return-object p2

    .line 221
    :catchall_1
    move-exception p2

    .line 222
    :try_start_7
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 223
    :catchall_2
    move-exception p3

    .line 224
    :try_start_8
    invoke-static {p1, p2}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 225
    .line 226
    .line 227
    throw p3

    .line 228
    :cond_4
    new-instance p2, Ljava/io/IOException;

    .line 229
    .line 230
    new-instance p3, Ljava/lang/StringBuilder;

    .line 231
    .line 232
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 233
    .line 234
    .line 235
    const-string p4, "BSPatch exited with code "

    .line 236
    .line 237
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    const-string p1, " while applying patch"

    .line 244
    .line 245
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw p2
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 256
    :catchall_3
    move-exception p1

    .line 257
    goto :goto_1

    .line 258
    :catchall_4
    move-exception p1

    .line 259
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 260
    :catchall_5
    move-exception p3

    .line 261
    :try_start_a
    invoke-static {v4, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 262
    .line 263
    .line 264
    throw p3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 265
    :goto_1
    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 266
    :catchall_6
    move-exception p3

    .line 267
    :try_start_c
    invoke-static {p2, p1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 268
    .line 269
    .line 270
    throw p3
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 271
    :goto_2
    :try_start_d
    instance-of p2, p1, Ljava/io/IOException;

    .line 272
    .line 273
    if-eqz p2, :cond_5

    .line 274
    .line 275
    move-object v3, p1

    .line 276
    check-cast v3, Ljava/io/IOException;

    .line 277
    .line 278
    :cond_5
    if-nez v3, :cond_6

    .line 279
    .line 280
    new-instance v3, Ljava/io/IOException;

    .line 281
    .line 282
    const-string p2, "Failed to apply patch"

    .line 283
    .line 284
    invoke-direct {v3, p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 285
    .line 286
    .line 287
    :cond_6
    iget-object p0, p0, LV7/h;->d:LW7/g;

    .line 288
    .line 289
    invoke-virtual {p5}, LQ7/a;->j()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    new-instance p2, Ljava/lang/StringBuilder;

    .line 294
    .line 295
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 296
    .line 297
    .line 298
    const-string p3, "Failed to apply patch for asset "

    .line 299
    .line 300
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    sget-object p2, LW7/b;->o:LW7/b;

    .line 311
    .line 312
    invoke-virtual {p0, p1, v3, p2}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 313
    .line 314
    .line 315
    throw v3
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 316
    :goto_3
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 317
    .line 318
    .line 319
    move-result p1

    .line 320
    if-eqz p1, :cond_7

    .line 321
    .line 322
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 323
    .line 324
    .line 325
    :cond_7
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    if-eqz p1, :cond_8

    .line 330
    .line 331
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 332
    .line 333
    .line 334
    :cond_8
    throw p0
.end method

.method public final j(LQ7/a;Lorg/json/JSONObject;Lexpo/modules/updates/d;Z)Lokhttp3/Request;
    .locals 3

    .line 1
    const-string v0, "assetEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "extraHeaders"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "configuration"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lokhttp3/Request$Builder;

    .line 17
    .line 18
    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, LQ7/a;->s()Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "toString(...)"

    .line 33
    .line 34
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1}, LQ7/a;->d()Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {p0, v0, v1}, LV7/h;->e(Lokhttp3/Request$Builder;Lorg/json/JSONObject;)Lokhttp3/Request$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-direct {p0, v0, p2}, LV7/h;->e(Lokhttp3/Request$Builder;Lorg/json/JSONObject;)Lokhttp3/Request$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "Expo-Platform"

    .line 54
    .line 55
    const-string v2, "android"

    .line 56
    .line 57
    invoke-virtual {v0, v1, v2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "Expo-Protocol-Version"

    .line 62
    .line 63
    const-string v2, "1"

    .line 64
    .line 65
    invoke-virtual {v0, v1, v2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v1, "Expo-API-Version"

    .line 70
    .line 71
    invoke-virtual {v0, v1, v2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "Expo-Updates-Environment"

    .line 76
    .line 77
    const-string v2, "BARE"

    .line 78
    .line 79
    invoke-virtual {v0, v1, v2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v1, "EAS-Client-ID"

    .line 84
    .line 85
    iget-object p0, p0, LV7/h;->b:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v0, v1, p0}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-eqz p4, :cond_0

    .line 92
    .line 93
    invoke-virtual {p1}, LQ7/a;->t()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_0

    .line 98
    .line 99
    invoke-virtual {p3}, Lexpo/modules/updates/d;->h()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_0

    .line 104
    .line 105
    const/4 p1, 0x1

    .line 106
    goto :goto_0

    .line 107
    :cond_0
    const/4 p1, 0x0

    .line 108
    :goto_0
    const-string p4, "Expo-Current-Update-ID"

    .line 109
    .line 110
    const-string v0, ""

    .line 111
    .line 112
    invoke-virtual {p2, p4, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    const-string p4, "Expo-Requested-Update-ID"

    .line 116
    .line 117
    invoke-virtual {p2, p4, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    const-string p2, "Accept"

    .line 121
    .line 122
    const-string p4, "*/*"

    .line 123
    .line 124
    invoke-virtual {p0, p2, p4}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 125
    .line 126
    .line 127
    const-string p2, "A-IM"

    .line 128
    .line 129
    if-eqz p1, :cond_1

    .line 130
    .line 131
    const-string p1, "bsdiff"

    .line 132
    .line 133
    invoke-virtual {p0, p2, p1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_1
    invoke-virtual {p0, p2}, Lokhttp3/Request$Builder;->removeHeader(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 138
    .line 139
    .line 140
    :goto_1
    invoke-virtual {p3}, Lexpo/modules/updates/d;->r()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-eqz p1, :cond_3

    .line 145
    .line 146
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    if-nez p2, :cond_2

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_2
    const-string p2, "Expo-Runtime-Version"

    .line 154
    .line 155
    invoke-virtual {p0, p2, p1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 156
    .line 157
    .line 158
    :cond_3
    :goto_2
    invoke-virtual {p3}, Lexpo/modules/updates/d;->p()Ljava/util/Map;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    if-eqz p2, :cond_4

    .line 175
    .line 176
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    check-cast p2, Ljava/util/Map$Entry;

    .line 181
    .line 182
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p3

    .line 186
    check-cast p3, Ljava/lang/String;

    .line 187
    .line 188
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    check-cast p2, Ljava/lang/String;

    .line 193
    .line 194
    invoke-virtual {p0, p3, p2}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 195
    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_4
    invoke-virtual {p0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0
.end method

.method public final k(Lorg/json/JSONObject;Lexpo/modules/updates/d;LW7/g;)Lokhttp3/Request;
    .locals 3

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "logger"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lokhttp3/Request$Builder;

    .line 12
    .line 13
    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lexpo/modules/updates/d;->t()Landroid/net/Uri;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "toString(...)"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-direct {p0, v0, p1}, LV7/h;->e(Lokhttp3/Request$Builder;Lorg/json/JSONObject;)Lokhttp3/Request$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string v0, "Accept"

    .line 38
    .line 39
    const-string v1, "multipart/mixed,application/expo+json,application/json"

    .line 40
    .line 41
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-string v0, "Expo-Platform"

    .line 46
    .line 47
    const-string v1, "android"

    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v0, "Expo-Protocol-Version"

    .line 54
    .line 55
    const-string v1, "1"

    .line 56
    .line 57
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string v0, "Expo-API-Version"

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "Expo-Updates-Environment"

    .line 68
    .line 69
    const-string v1, "BARE"

    .line 70
    .line 71
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string v0, "Expo-JSON-Error"

    .line 76
    .line 77
    const-string v1, "true"

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string v0, "EAS-Client-ID"

    .line 84
    .line 85
    iget-object v1, p0, LV7/h;->b:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p1, v0, v1}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p2}, Lexpo/modules/updates/d;->r()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-eqz v0, :cond_1

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_0

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_0
    const-string v1, "Expo-Runtime-Version"

    .line 105
    .line 106
    invoke-virtual {p1, v1, v0}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 107
    .line 108
    .line 109
    :cond_1
    :goto_0
    sget-object v0, LU7/c;->h:LU7/c$b;

    .line 110
    .line 111
    iget-object p0, p0, LV7/h;->a:Ljava/io/File;

    .line 112
    .line 113
    invoke-virtual {v0, p0, p3}, LU7/c$b;->a(Ljava/io/File;LW7/g;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-eqz p0, :cond_2

    .line 118
    .line 119
    const/16 p3, 0x400

    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    .line 126
    .line 127
    .line 128
    move-result p3

    .line 129
    const/4 v0, 0x0

    .line 130
    invoke-virtual {p0, v0, p3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    const-string p3, "substring(...)"

    .line 135
    .line 136
    invoke-static {p0, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string p3, "Expo-Fatal-Error"

    .line 140
    .line 141
    invoke-virtual {p1, p3, p0}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 142
    .line 143
    .line 144
    :cond_2
    invoke-virtual {p2}, Lexpo/modules/updates/d;->p()Ljava/util/Map;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result p3

    .line 160
    if-eqz p3, :cond_3

    .line 161
    .line 162
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p3

    .line 166
    check-cast p3, Ljava/util/Map$Entry;

    .line 167
    .line 168
    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Ljava/lang/String;

    .line 173
    .line 174
    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p3

    .line 178
    check-cast p3, Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {p1, v0, p3}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_3
    invoke-virtual {p2}, Lexpo/modules/updates/d;->f()LN7/f;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    if-eqz p0, :cond_4

    .line 189
    .line 190
    const-string p2, "expo-expect-signature"

    .line 191
    .line 192
    invoke-virtual {p0}, LN7/f;->d()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-virtual {p1, p2, p0}, Lokhttp3/Request$Builder;->header(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 197
    .line 198
    .line 199
    :cond_4
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0
.end method

.method public final l(LQ7/a;Ljava/io/File;Lorg/json/JSONObject;LQ7/d;LQ7/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v11, p5

    .line 6
    .line 7
    move-object/from16 v0, p6

    .line 8
    .line 9
    move-object/from16 v3, p8

    .line 10
    .line 11
    instance-of v4, v3, LV7/h$f;

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    move-object v4, v3

    .line 16
    check-cast v4, LV7/h$f;

    .line 17
    .line 18
    iget v5, v4, LV7/h$f;->e:I

    .line 19
    .line 20
    const/high16 v6, -0x80000000

    .line 21
    .line 22
    and-int v7, v5, v6

    .line 23
    .line 24
    if-eqz v7, :cond_0

    .line 25
    .line 26
    sub-int/2addr v5, v6

    .line 27
    iput v5, v4, LV7/h$f;->e:I

    .line 28
    .line 29
    :goto_0
    move-object v13, v4

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    new-instance v4, LV7/h$f;

    .line 32
    .line 33
    invoke-direct {v4, v1, v3}, LV7/h$f;-><init>(LV7/h;Lo8/c;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :goto_1
    iget-object v3, v13, LV7/h$f;->c:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    iget v4, v13, LV7/h$f;->e:I

    .line 44
    .line 45
    const-string v15, "Failed to download asset "

    .line 46
    .line 47
    const/4 v5, 0x1

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    if-ne v4, v5, :cond_1

    .line 51
    .line 52
    iget-object v0, v13, LV7/h$f;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Ljava/lang/String;

    .line 55
    .line 56
    iget-object v2, v13, LV7/h$f;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, LQ7/a;

    .line 59
    .line 60
    :try_start_0
    invoke-static {v3}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    move-object v4, v3

    .line 64
    move-object v3, v0

    .line 65
    move v0, v5

    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :catch_0
    move-exception v0

    .line 69
    goto/16 :goto_5

    .line 70
    .line 71
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_2
    invoke-static {v3}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, LQ7/a;->s()Landroid/net/Uri;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-eqz v3, :cond_9

    .line 87
    .line 88
    sget-object v3, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    .line 89
    .line 90
    invoke-virtual {v3, v2}, Lexpo/modules/updates/g;->c(LQ7/a;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v3, v4}, Lexpo/modules/updates/g;->g(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_8

    .line 99
    .line 100
    new-instance v6, Ljava/io/File;

    .line 101
    .line 102
    move-object/from16 v7, p2

    .line 103
    .line 104
    invoke-direct {v6, v7, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    const/4 v8, 0x0

    .line 112
    if-eqz v3, :cond_4

    .line 113
    .line 114
    invoke-direct {v1, v6, v2, v11}, LV7/h;->w(Ljava/io/File;LQ7/a;LQ7/d;)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_3

    .line 119
    .line 120
    invoke-virtual {v2, v4}, LQ7/a;->F(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    new-instance v0, LV7/h$a;

    .line 124
    .line 125
    invoke-direct {v0, v2, v8}, LV7/h$a;-><init>(LQ7/a;Z)V

    .line 126
    .line 127
    .line 128
    return-object v0

    .line 129
    :cond_3
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 130
    .line 131
    .line 132
    :cond_4
    invoke-virtual {v2}, LQ7/a;->t()Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-eqz v3, :cond_5

    .line 137
    .line 138
    if-eqz p4, :cond_5

    .line 139
    .line 140
    if-eqz v11, :cond_5

    .line 141
    .line 142
    invoke-virtual/range {p4 .. p4}, LQ7/d;->d()Ljava/util/UUID;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v11}, LQ7/d;->d()Ljava/util/UUID;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-nez v3, :cond_5

    .line 155
    .line 156
    move v9, v5

    .line 157
    goto :goto_2

    .line 158
    :cond_5
    move v9, v8

    .line 159
    :goto_2
    :try_start_1
    iget-object v3, v1, LV7/h;->c:Lexpo/modules/updates/d;

    .line 160
    .line 161
    move-object/from16 v8, p3

    .line 162
    .line 163
    invoke-virtual {v1, v2, v8, v3, v9}, LV7/h;->j(LQ7/a;Lorg/json/JSONObject;Lexpo/modules/updates/d;Z)Lokhttp3/Request;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-virtual {v2}, LQ7/a;->c()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v10
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 171
    if-eqz v0, :cond_6

    .line 172
    .line 173
    :try_start_2
    new-instance v12, LV7/g;

    .line 174
    .line 175
    invoke-direct {v12, v0}, LV7/g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 176
    .line 177
    .line 178
    new-instance v0, LV7/i;

    .line 179
    .line 180
    invoke-direct {v0, v12}, LV7/i;-><init>(Lkotlin/jvm/functions/Function1;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_6
    const/4 v0, 0x0

    .line 185
    :goto_3
    :try_start_3
    iput-object v2, v13, LV7/h$f;->a:Ljava/lang/Object;

    .line 186
    .line 187
    iput-object v4, v13, LV7/h$f;->b:Ljava/lang/Object;

    .line 188
    .line 189
    iput v5, v13, LV7/h$f;->e:I

    .line 190
    .line 191
    move-object/from16 v12, p7

    .line 192
    .line 193
    move-object/from16 p6, v4

    .line 194
    .line 195
    move-object v4, v3

    .line 196
    move-object v3, v8

    .line 197
    move-object v8, v0

    .line 198
    move v0, v5

    .line 199
    move-object v5, v10

    .line 200
    move-object/from16 v10, p4

    .line 201
    .line 202
    invoke-virtual/range {v1 .. v13}, LV7/h;->o(LQ7/a;Lorg/json/JSONObject;Lokhttp3/Request;Ljava/lang/String;Ljava/io/File;Ljava/io/File;LV7/c;ZLQ7/d;LQ7/d;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 206
    if-ne v3, v14, :cond_7

    .line 207
    .line 208
    return-object v14

    .line 209
    :cond_7
    move-object/from16 v2, p1

    .line 210
    .line 211
    move-object v4, v3

    .line 212
    move-object/from16 v3, p6

    .line 213
    .line 214
    :goto_4
    :try_start_4
    check-cast v4, LV7/h$c;

    .line 215
    .line 216
    new-instance v5, Ljava/util/Date;

    .line 217
    .line 218
    invoke-direct {v5}, Ljava/util/Date;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v2, v5}, LQ7/a;->u(Ljava/util/Date;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2, v3}, LQ7/a;->F(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v4}, LV7/h$c;->a()[B

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-virtual {v2, v3}, LQ7/a;->y([B)V

    .line 232
    .line 233
    .line 234
    new-instance v3, LV7/h$a;

    .line 235
    .line 236
    invoke-direct {v3, v2, v0}, LV7/h$a;-><init>(LQ7/a;Z)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 237
    .line 238
    .line 239
    return-object v3

    .line 240
    :catch_1
    move-exception v0

    .line 241
    move-object/from16 v2, p1

    .line 242
    .line 243
    :goto_5
    invoke-virtual {v2}, LQ7/a;->j()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    new-instance v3, Ljava/lang/StringBuilder;

    .line 248
    .line 249
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    iget-object v1, v1, LV7/h;->d:LW7/g;

    .line 263
    .line 264
    sget-object v3, LW7/b;->o:LW7/b;

    .line 265
    .line 266
    invoke-virtual {v1, v2, v0, v3}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 267
    .line 268
    .line 269
    new-instance v1, Ljava/io/IOException;

    .line 270
    .line 271
    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 272
    .line 273
    .line 274
    throw v1

    .line 275
    :cond_8
    move-object/from16 p6, v4

    .line 276
    .line 277
    invoke-virtual/range {p1 .. p1}, LQ7/a;->j()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    new-instance v2, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    new-instance v2, Ljava/io/IOException;

    .line 297
    .line 298
    new-instance v3, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 301
    .line 302
    .line 303
    const-string v4, "Asset filename \""

    .line 304
    .line 305
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    move-object/from16 v4, p6

    .line 309
    .line 310
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const-string v4, "\" would resolve outside the updates directory"

    .line 314
    .line 315
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    iget-object v1, v1, LV7/h;->d:LW7/g;

    .line 326
    .line 327
    sget-object v3, LW7/b;->o:LW7/b;

    .line 328
    .line 329
    invoke-virtual {v1, v0, v2, v3}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 330
    .line 331
    .line 332
    new-instance v1, Ljava/io/IOException;

    .line 333
    .line 334
    invoke-direct {v1, v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 335
    .line 336
    .line 337
    throw v1

    .line 338
    :cond_9
    invoke-virtual/range {p1 .. p1}, LQ7/a;->j()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    new-instance v2, Ljava/lang/StringBuilder;

    .line 343
    .line 344
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    new-instance v2, Ljava/lang/Exception;

    .line 358
    .line 359
    const-string v3, "Asset missing URL"

    .line 360
    .line 361
    invoke-direct {v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    iget-object v1, v1, LV7/h;->d:LW7/g;

    .line 365
    .line 366
    sget-object v3, LW7/b;->o:LW7/b;

    .line 367
    .line 368
    invoke-virtual {v1, v0, v2, v3}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 369
    .line 370
    .line 371
    new-instance v1, Ljava/io/IOException;

    .line 372
    .line 373
    invoke-direct {v1, v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 374
    .line 375
    .line 376
    throw v1
.end method

.method public final o(LQ7/a;Lorg/json/JSONObject;Lokhttp3/Request;Ljava/lang/String;Ljava/io/File;Ljava/io/File;LV7/c;ZLQ7/d;LQ7/d;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    move-object/from16 v0, p7

    move-object/from16 v3, p12

    instance-of v4, v3, LV7/h$g;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, LV7/h$g;

    iget v5, v4, LV7/h$g;->t:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LV7/h$g;->t:I

    goto :goto_0

    :cond_0
    new-instance v4, LV7/h$g;

    invoke-direct {v4, v1, v3}, LV7/h$g;-><init>(LV7/h;Lo8/c;)V

    :goto_0
    iget-object v3, v4, LV7/h$g;->r:Ljava/lang/Object;

    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    move-result-object v5

    .line 1
    iget v6, v4, LV7/h$g;->t:I

    const/4 v7, 0x4

    const/4 v8, 0x3

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v6, :cond_5

    if-eq v6, v10, :cond_4

    if-eq v6, v9, :cond_3

    if-eq v6, v8, :cond_2

    if-ne v6, v7, :cond_1

    iget-object v0, v4, LV7/h$g;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/io/Closeable;

    iget-object v0, v4, LV7/h$g;->c:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/io/Closeable;

    iget-object v0, v4, LV7/h$g;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v4, v4, LV7/h$g;->a:Ljava/lang/Object;

    check-cast v4, Lokhttp3/Request;

    :try_start_0
    invoke-static {v3}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v7, v4

    move-object v4, v1

    goto/16 :goto_d

    :catchall_0
    move-exception v0

    move-object v7, v4

    move-object v4, v1

    :goto_1
    move-object v1, v0

    goto/16 :goto_14

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v4, LV7/h$g;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/io/Closeable;

    iget-object v0, v4, LV7/h$g;->c:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/io/Closeable;

    iget-object v0, v4, LV7/h$g;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v4, v4, LV7/h$g;->a:Ljava/lang/Object;

    check-cast v4, Lokhttp3/Request;

    :try_start_1
    invoke-static {v3}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_a

    :cond_3
    iget-object v0, v4, LV7/h$g;->d:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/io/Closeable;

    iget-object v0, v4, LV7/h$g;->c:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/io/Closeable;

    iget-object v0, v4, LV7/h$g;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v4, v4, LV7/h$g;->a:Ljava/lang/Object;

    check-cast v4, Lokhttp3/Request;

    :try_start_2
    invoke-static {v3}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v7, v4

    move-object v4, v1

    goto/16 :goto_12

    :cond_4
    iget-boolean v0, v4, LV7/h$g;->q:Z

    iget-object v2, v4, LV7/h$g;->p:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/functions/Function2;

    iget-object v6, v4, LV7/h$g;->o:Ljava/lang/Object;

    check-cast v6, LQ7/d;

    iget-object v12, v4, LV7/h$g;->n:Ljava/lang/Object;

    check-cast v12, LQ7/d;

    iget-object v13, v4, LV7/h$g;->i:Ljava/lang/Object;

    check-cast v13, LV7/c;

    iget-object v14, v4, LV7/h$g;->f:Ljava/lang/Object;

    check-cast v14, Ljava/io/File;

    iget-object v15, v4, LV7/h$g;->e:Ljava/lang/Object;

    check-cast v15, Ljava/io/File;

    iget-object v9, v4, LV7/h$g;->d:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    iget-object v7, v4, LV7/h$g;->c:Ljava/lang/Object;

    check-cast v7, Lokhttp3/Request;

    iget-object v8, v4, LV7/h$g;->b:Ljava/lang/Object;

    check-cast v8, Lorg/json/JSONObject;

    iget-object v11, v4, LV7/h$g;->a:Ljava/lang/Object;

    check-cast v11, LQ7/a;

    :try_start_3
    invoke-static {v3}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    move-object/from16 v18, v15

    move-object v15, v3

    move-object v3, v11

    move-object v11, v12

    move-object v12, v6

    move-object v6, v8

    move-object/from16 v8, v18

    goto :goto_3

    :catch_0
    move-exception v0

    move-object v4, v1

    :goto_2
    move-object v2, v7

    goto/16 :goto_16

    :cond_5
    invoke-static {v3}, Ll8/n;->b(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    .line 2
    :try_start_4
    iput-object v3, v4, LV7/h$g;->a:Ljava/lang/Object;

    move-object/from16 v6, p2

    iput-object v6, v4, LV7/h$g;->b:Ljava/lang/Object;

    iput-object v2, v4, LV7/h$g;->c:Ljava/lang/Object;

    move-object/from16 v7, p4

    iput-object v7, v4, LV7/h$g;->d:Ljava/lang/Object;

    move-object/from16 v8, p5

    iput-object v8, v4, LV7/h$g;->e:Ljava/lang/Object;

    move-object/from16 v9, p6

    iput-object v9, v4, LV7/h$g;->f:Ljava/lang/Object;

    iput-object v0, v4, LV7/h$g;->i:Ljava/lang/Object;

    move-object/from16 v11, p9

    iput-object v11, v4, LV7/h$g;->n:Ljava/lang/Object;

    move-object/from16 v12, p10

    iput-object v12, v4, LV7/h$g;->o:Ljava/lang/Object;

    move-object/from16 v13, p11

    iput-object v13, v4, LV7/h$g;->p:Ljava/lang/Object;

    move/from16 v14, p8

    iput-boolean v14, v4, LV7/h$g;->q:Z

    iput v10, v4, LV7/h$g;->t:I

    invoke-direct {v1, v2, v0, v4}, LV7/h;->p(Lokhttp3/Request;LV7/c;Lo8/c;)Ljava/lang/Object;

    move-result-object v15
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    if-ne v15, v5, :cond_6

    goto/16 :goto_11

    :cond_6
    move-object/from16 v18, v13

    move-object v13, v0

    move v0, v14

    move-object v14, v9

    move-object v9, v7

    move-object v7, v2

    move-object/from16 v2, v18

    .line 3
    :goto_3
    :try_start_5
    check-cast v15, Lokhttp3/Response;
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    .line 4
    :try_start_6
    invoke-virtual {v15}, Lokhttp3/Response;->isSuccessful()Z

    move-result v16

    if-nez v16, :cond_9

    .line 5
    const-string v0, "Asset download request not successful"

    .line 6
    new-instance v2, Ljava/io/IOException;

    invoke-virtual {v15}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {v3}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_8

    goto :goto_5

    :catchall_1
    move-exception v0

    move-object v4, v1

    :goto_4
    move-object v1, v0

    goto/16 :goto_15

    :cond_7
    :goto_5
    const-string v3, "Unknown error"

    :cond_8
    invoke-direct {v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 7
    iget-object v3, v1, LV7/h;->d:LW7/g;

    sget-object v4, LW7/b;->o:LW7/b;

    invoke-virtual {v3, v0, v2, v4}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 8
    new-instance v3, Ljava/io/IOException;

    invoke-direct {v3, v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3

    .line 9
    :cond_9
    invoke-virtual {v15}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v10
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-eqz v10, :cond_14

    move/from16 p1, v0

    .line 10
    :try_start_7
    invoke-direct {v1, v15}, LV7/h;->A(Lokhttp3/Response;)LV7/h$e;

    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_d

    if-nez v0, :cond_a

    .line 11
    :try_start_8
    invoke-virtual {v10}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    move-result-object v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 12
    :try_start_9
    sget-object v0, Lexpo/modules/updates/g;->a:Lexpo/modules/updates/g;

    invoke-virtual {v0, v2, v8, v9}, Lexpo/modules/updates/g;->n(Ljava/io/InputStream;Ljava/io/File;Ljava/lang/String;)[B

    move-result-object v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    const/4 v3, 0x0

    .line 13
    :try_start_a
    invoke-static {v2, v3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    move-object v4, v1

    :goto_6
    const/4 v3, 0x0

    goto/16 :goto_13

    :catchall_2
    move-exception v0

    move-object v4, v1

    move-object v2, v10

    :goto_7
    move-object v5, v15

    goto/16 :goto_1

    :catchall_3
    move-exception v0

    move-object v3, v0

    :try_start_b
    throw v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    :catchall_4
    move-exception v0

    :try_start_c
    invoke-static {v2, v3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    :cond_a
    if-eqz v12, :cond_b

    .line 14
    invoke-virtual {v12}, LQ7/d;->d()Ljava/util/UUID;

    move-result-object v17

    if-eqz v17, :cond_b

    invoke-virtual/range {v17 .. v17}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v17

    move-object/from16 p9, v2

    move-object/from16 v2, v17

    goto :goto_8

    :cond_b
    move-object/from16 p9, v2

    const/4 v2, 0x0

    :goto_8
    if-eqz v11, :cond_c

    if-eqz v12, :cond_c

    move-object/from16 p2, v3

    .line 15
    invoke-virtual {v11}, LQ7/d;->d()Ljava/util/UUID;

    move-result-object v3

    move-object/from16 p3, v6

    invoke-virtual {v12}, LQ7/d;->d()Ljava/util/UUID;

    move-result-object v6

    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    if-nez v3, :cond_d

    const/16 v16, 0x1

    goto :goto_9

    :cond_c
    move-object/from16 p2, v3

    move-object/from16 p3, v6

    :cond_d
    const/4 v3, 0x0

    move/from16 v16, v3

    :goto_9
    if-eqz p1, :cond_12

    .line 16
    :try_start_d
    invoke-virtual/range {p2 .. p2}, LQ7/a;->t()Z

    move-result v3

    if-eqz v3, :cond_12

    if-eqz v16, :cond_12

    .line 17
    invoke-direct {v1, v0, v11}, LV7/h;->E(LV7/h$e;LQ7/d;)Z

    move-result v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_d

    if-nez v0, :cond_f

    .line 18
    :try_start_e
    iget-object v0, v1, LV7/h;->d:LW7/g;

    .line 19
    const-string v3, "Patch response missing required headers or had mismatched identifiers; retrying with full asset download"

    .line 20
    sget-object v6, LW7/b;->o:LW7/b;

    .line 21
    invoke-virtual/range {p2 .. p2}, LQ7/a;->j()Ljava/lang/String;

    move-result-object v11

    .line 22
    invoke-virtual {v0, v3, v6, v2, v11}, LW7/g;->p(Ljava/lang/String;LW7/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    iput-object v7, v4, LV7/h$g;->a:Ljava/lang/Object;

    iput-object v8, v4, LV7/h$g;->b:Ljava/lang/Object;

    iput-object v15, v4, LV7/h$g;->c:Ljava/lang/Object;

    iput-object v10, v4, LV7/h$g;->d:Ljava/lang/Object;

    const/4 v3, 0x0

    iput-object v3, v4, LV7/h$g;->e:Ljava/lang/Object;

    iput-object v3, v4, LV7/h$g;->f:Ljava/lang/Object;

    iput-object v3, v4, LV7/h$g;->i:Ljava/lang/Object;

    iput-object v3, v4, LV7/h$g;->n:Ljava/lang/Object;

    iput-object v3, v4, LV7/h$g;->o:Ljava/lang/Object;

    iput-object v3, v4, LV7/h$g;->p:Ljava/lang/Object;

    const/4 v0, 0x3

    iput v0, v4, LV7/h$g;->t:I

    move-object/from16 p1, v1

    move-object/from16 p7, v4

    move-object/from16 p5, v8

    move-object/from16 p6, v9

    move-object/from16 p4, v13

    invoke-direct/range {p1 .. p7}, LV7/h;->t(LQ7/a;Lorg/json/JSONObject;LV7/c;Ljava/io/File;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;

    move-result-object v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    move-object/from16 v8, p5

    if-ne v3, v5, :cond_e

    goto/16 :goto_11

    :cond_e
    move-object v4, v7

    move-object v0, v8

    move-object v2, v10

    move-object v5, v15

    :goto_a
    :try_start_f
    move-object v1, v3

    check-cast v1, [B
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    const/4 v3, 0x0

    move-object v8, v0

    move-object v0, v1

    move-object v10, v2

    move-object v7, v4

    move-object v15, v5

    move-object/from16 v4, p0

    goto/16 :goto_13

    :catchall_5
    move-exception v0

    move-object v1, v0

    move-object v7, v4

    move-object/from16 v4, p0

    goto/16 :goto_14

    :catchall_6
    move-exception v0

    move-object/from16 v4, p0

    move-object v1, v0

    move-object v2, v10

    move-object v5, v15

    goto/16 :goto_14

    :cond_f
    move-object/from16 v3, p2

    move-object/from16 v6, p3

    .line 24
    :try_start_10
    sget-object v0, Ll8/m;->b:Ll8/m$a;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    move-object/from16 p1, p0

    move-object/from16 p4, v8

    move-object/from16 p8, v9

    move-object/from16 p3, v10

    move-object/from16 p6, v11

    move-object/from16 p7, v12

    move-object/from16 p5, v14

    .line 25
    :try_start_11
    invoke-direct/range {p1 .. p9}, LV7/h;->h(LQ7/a;Lokhttp3/ResponseBody;Ljava/io/File;Ljava/io/File;LQ7/d;LQ7/d;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)[B

    move-result-object v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    move-object/from16 v3, p1

    move-object/from16 v11, p2

    move-object/from16 v1, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p8

    .line 26
    :try_start_12
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    goto :goto_c

    :catchall_7
    move-exception v0

    goto :goto_b

    :catchall_8
    move-exception v0

    move-object/from16 v3, p1

    move-object/from16 v11, p2

    move-object/from16 v1, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p8

    goto :goto_b

    :catchall_9
    move-exception v0

    move-object v11, v3

    move-object v1, v10

    move-object/from16 v3, p0

    :goto_b
    :try_start_13
    sget-object v10, Ll8/m;->b:Ll8/m$a;

    invoke-static {v0}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 27
    :goto_c
    invoke-static {v0}, Ll8/m;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v10

    if-nez v10, :cond_10

    move-object v2, v1

    move-object v4, v3

    move-object v5, v15

    goto :goto_e

    .line 28
    :cond_10
    iget-object v0, v3, LV7/h;->d:LW7/g;

    .line 29
    invoke-virtual {v11}, LQ7/a;->j()Ljava/lang/String;

    move-result-object v10

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "Patch application failed for asset "

    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, "; retrying with full asset download"

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    .line 30
    sget-object v12, LW7/b;->o:LW7/b;

    .line 31
    invoke-virtual {v11}, LQ7/a;->j()Ljava/lang/String;

    move-result-object v14

    .line 32
    invoke-virtual {v0, v10, v12, v2, v14}, LW7/g;->p(Ljava/lang/String;LW7/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    iput-object v7, v4, LV7/h$g;->a:Ljava/lang/Object;

    iput-object v8, v4, LV7/h$g;->b:Ljava/lang/Object;

    iput-object v15, v4, LV7/h$g;->c:Ljava/lang/Object;

    iput-object v1, v4, LV7/h$g;->d:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v4, LV7/h$g;->e:Ljava/lang/Object;

    iput-object v2, v4, LV7/h$g;->f:Ljava/lang/Object;

    iput-object v2, v4, LV7/h$g;->i:Ljava/lang/Object;

    iput-object v2, v4, LV7/h$g;->n:Ljava/lang/Object;

    iput-object v2, v4, LV7/h$g;->o:Ljava/lang/Object;

    iput-object v2, v4, LV7/h$g;->p:Ljava/lang/Object;

    const/4 v2, 0x4

    iput v2, v4, LV7/h$g;->t:I
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_c

    move-object/from16 p1, v3

    move-object/from16 p7, v4

    move-object/from16 p3, v6

    move-object/from16 p5, v8

    move-object/from16 p6, v9

    move-object/from16 p2, v11

    move-object/from16 p4, v13

    :try_start_14
    invoke-direct/range {p1 .. p7}, LV7/h;->t(LQ7/a;Lorg/json/JSONObject;LV7/c;Ljava/io/File;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;

    move-result-object v3
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    move-object/from16 v4, p1

    move-object/from16 v8, p5

    if-ne v3, v5, :cond_11

    goto/16 :goto_11

    :cond_11
    move-object v2, v1

    move-object v0, v8

    move-object v5, v15

    .line 34
    :goto_d
    :try_start_15
    move-object v1, v3

    check-cast v1, [B

    move-object v8, v0

    move-object v0, v1

    .line 35
    :goto_e
    check-cast v0, [B
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    :goto_f
    move-object v10, v2

    move-object v15, v5

    goto/16 :goto_6

    :catchall_a
    move-exception v0

    goto/16 :goto_1

    :catchall_b
    move-exception v0

    move-object/from16 v4, p1

    :goto_10
    move-object v2, v1

    goto/16 :goto_7

    :catchall_c
    move-exception v0

    move-object v4, v3

    goto :goto_10

    :catchall_d
    move-exception v0

    move-object v4, v1

    move-object v1, v10

    goto :goto_10

    :cond_12
    move-object/from16 v11, p2

    move-object/from16 v6, p3

    move-object v3, v4

    move-object v4, v1

    move-object v1, v10

    .line 36
    :try_start_16
    iget-object v0, v4, LV7/h;->d:LW7/g;

    .line 37
    const-string v10, "Received patch response even though patch application is disabled; retrying with full asset download"

    .line 38
    sget-object v12, LW7/b;->o:LW7/b;

    .line 39
    invoke-virtual {v11}, LQ7/a;->j()Ljava/lang/String;

    move-result-object v14

    .line 40
    invoke-virtual {v0, v10, v12, v2, v14}, LW7/g;->p(Ljava/lang/String;LW7/b;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    iput-object v7, v3, LV7/h$g;->a:Ljava/lang/Object;

    iput-object v8, v3, LV7/h$g;->b:Ljava/lang/Object;

    iput-object v15, v3, LV7/h$g;->c:Ljava/lang/Object;

    iput-object v1, v3, LV7/h$g;->d:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v3, LV7/h$g;->e:Ljava/lang/Object;

    iput-object v2, v3, LV7/h$g;->f:Ljava/lang/Object;

    iput-object v2, v3, LV7/h$g;->i:Ljava/lang/Object;

    iput-object v2, v3, LV7/h$g;->n:Ljava/lang/Object;

    iput-object v2, v3, LV7/h$g;->o:Ljava/lang/Object;

    iput-object v2, v3, LV7/h$g;->p:Ljava/lang/Object;

    const/4 v0, 0x2

    iput v0, v3, LV7/h$g;->t:I
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_f

    move-object/from16 p7, v3

    move-object/from16 p1, v4

    move-object/from16 p3, v6

    move-object/from16 p5, v8

    move-object/from16 p6, v9

    move-object/from16 p2, v11

    move-object/from16 p4, v13

    :try_start_17
    invoke-direct/range {p1 .. p7}, LV7/h;->t(LQ7/a;Lorg/json/JSONObject;LV7/c;Ljava/io/File;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;

    move-result-object v3
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    move-object/from16 v4, p1

    move-object/from16 v8, p5

    if-ne v3, v5, :cond_13

    :goto_11
    return-object v5

    :cond_13
    move-object v2, v1

    move-object v0, v8

    move-object v5, v15

    :goto_12
    :try_start_18
    move-object v1, v3

    check-cast v1, [B
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_a

    move-object v8, v0

    move-object v0, v1

    goto :goto_f

    .line 42
    :goto_13
    :try_start_19
    invoke-static {v10, v3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_e

    .line 43
    :try_start_1a
    invoke-static {v15, v3}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 44
    new-instance v1, LV7/h$c;

    invoke-direct {v1, v8, v0}, LV7/h$c;-><init>(Ljava/io/File;[B)V
    :try_end_1a
    .catch Ljava/io/IOException; {:try_start_1a .. :try_end_1a} :catch_1

    return-object v1

    :catch_1
    move-exception v0

    goto/16 :goto_2

    :catchall_e
    move-exception v0

    goto/16 :goto_4

    :catchall_f
    move-exception v0

    goto :goto_10

    .line 45
    :goto_14
    :try_start_1b
    throw v1
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_10

    :catchall_10
    move-exception v0

    :try_start_1c
    invoke-static {v2, v1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_11

    :catchall_11
    move-exception v0

    move-object v1, v0

    move-object v15, v5

    goto :goto_15

    :cond_14
    move-object v4, v1

    .line 46
    :try_start_1d
    new-instance v0, Ljava/io/IOException;

    invoke-virtual {v7}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Asset download response from "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " had no body"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 47
    :goto_15
    :try_start_1e
    throw v1
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_12

    :catchall_12
    move-exception v0

    :try_start_1f
    invoke-static {v15, v1}, Lu8/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_1f
    .catch Ljava/io/IOException; {:try_start_1f .. :try_end_1f} :catch_1

    :catch_2
    move-exception v0

    move-object v4, v1

    .line 48
    :goto_16
    invoke-virtual {v2}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Failed to download asset from URL "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 49
    iget-object v2, v4, LV7/h;->d:LW7/g;

    sget-object v3, LW7/b;->o:LW7/b;

    invoke-virtual {v2, v1, v0, v3}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 50
    new-instance v2, Ljava/io/IOException;

    invoke-direct {v2, v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public final r(Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, LV7/h$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LV7/h$i;

    .line 7
    .line 8
    iget v1, v0, LV7/h$i;->c:I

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
    iput v1, v0, LV7/h$i;->c:I

    .line 18
    .line 19
    :goto_0
    move-object v4, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LV7/h$i;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, LV7/h$i;-><init>(LV7/h;Lo8/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v4, LV7/h$i;->a:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget v1, v4, LV7/h$i;->c:I

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    move-object v1, p0

    .line 44
    goto :goto_2

    .line 45
    :catch_0
    move-exception v0

    .line 46
    move-object p1, v0

    .line 47
    move-object v1, p0

    .line 48
    goto :goto_5

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :try_start_1
    iget-object p2, p0, LV7/h;->c:Lexpo/modules/updates/d;

    .line 61
    .line 62
    iget-object v1, p0, LV7/h;->d:LW7/g;

    .line 63
    .line 64
    invoke-virtual {p0, p1, p2, v1}, LV7/h;->k(Lorg/json/JSONObject;Lexpo/modules/updates/d;LW7/g;)Lokhttp3/Request;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput v2, v4, LV7/h$i;->c:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    const/4 v5, 0x2

    .line 72
    const/4 v6, 0x0

    .line 73
    move-object v1, p0

    .line 74
    move-object v2, p1

    .line 75
    :try_start_2
    invoke-static/range {v1 .. v6}, LV7/h;->q(LV7/h;Lokhttp3/Request;LV7/c;Lo8/c;ILjava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-ne p2, v0, :cond_3

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_3
    :goto_2
    check-cast p2, Lokhttp3/Response;

    .line 83
    .line 84
    invoke-virtual {p2}, Lokhttp3/Response;->isSuccessful()Z

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    if-nez p0, :cond_6

    .line 89
    .line 90
    const-string p0, "Remote update request not successful"

    .line 91
    .line 92
    new-instance p1, Ljava/io/IOException;

    .line 93
    .line 94
    invoke-virtual {p2}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    if-eqz p2, :cond_4

    .line 99
    .line 100
    invoke-virtual {p2}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-nez p2, :cond_5

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :catch_1
    move-exception v0

    .line 108
    :goto_3
    move-object p1, v0

    .line 109
    goto :goto_5

    .line 110
    :cond_4
    :goto_4
    const-string p2, "Unknown error"

    .line 111
    .line 112
    :cond_5
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object p2, v1, LV7/h;->d:LW7/g;

    .line 116
    .line 117
    sget-object v0, LW7/b;->n:LW7/b;

    .line 118
    .line 119
    invoke-virtual {p2, p0, p1, v0}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 120
    .line 121
    .line 122
    new-instance p2, Ljava/io/IOException;

    .line 123
    .line 124
    invoke-direct {p2, p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    throw p2

    .line 128
    :cond_6
    invoke-virtual {v1, p2}, LV7/h;->B(Lokhttp3/Response;)LV7/x;

    .line 129
    .line 130
    .line 131
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 132
    return-object p0

    .line 133
    :catch_2
    move-exception v0

    .line 134
    move-object v1, p0

    .line 135
    goto :goto_3

    .line 136
    :goto_5
    iget-object p0, v1, LV7/h;->d:LW7/g;

    .line 137
    .line 138
    sget-object p2, LW7/b;->n:LW7/b;

    .line 139
    .line 140
    const-string v0, "Failed to download remote update"

    .line 141
    .line 142
    invoke-virtual {p0, v0, p1, p2}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 143
    .line 144
    .line 145
    new-instance p0, Ljava/io/IOException;

    .line 146
    .line 147
    invoke-direct {p0, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 148
    .line 149
    .line 150
    throw p0
.end method
