.class public final Lexpo/modules/fetch/NativeRequestInit$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lexpo/modules/fetch/NativeRequestInit;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lexpo/modules/fetch/NativeRequestInit$a;

.field public static final b:Lh8/k;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    new-instance v6, Lexpo/modules/fetch/NativeRequestInit$a;

    .line 2
    .line 3
    invoke-direct {v6}, Lexpo/modules/fetch/NativeRequestInit$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v6, Lexpo/modules/fetch/NativeRequestInit$a;->a:Lexpo/modules/fetch/NativeRequestInit$a;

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
    const-class v1, Lexpo/modules/fetch/NativeRequestCredentials;

    .line 45
    .line 46
    const/4 v13, 0x0

    .line 47
    const/4 v14, 0x0

    .line 48
    invoke-static {v1, v13, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const/4 v8, 0x1

    .line 53
    const/4 v9, 0x0

    .line 54
    const-string v1, "credentials"

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 59
    .line 60
    .line 61
    move-object v15, v0

    .line 62
    new-instance v0, Lh8/m;

    .line 63
    .line 64
    new-instance v1, Lh8/h;

    .line 65
    .line 66
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-direct {v1, v12, v3}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 71
    .line 72
    .line 73
    filled-new-array {v1}, [Lh8/h;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    sget-object v16, Lh8/u;->l:Lh8/p$a;

    .line 78
    .line 79
    const/4 v1, 0x2

    .line 80
    new-array v1, v1, [Lh8/p;

    .line 81
    .line 82
    aput-object v16, v1, v13

    .line 83
    .line 84
    const/4 v4, 0x1

    .line 85
    aput-object v16, v1, v4

    .line 86
    .line 87
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-class v5, Lkotlin/Pair;

    .line 92
    .line 93
    invoke-static {v5, v13, v1, v14}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    new-array v4, v4, [Lh8/p;

    .line 98
    .line 99
    aput-object v1, v4, v13

    .line 100
    .line 101
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-class v4, Ljava/util/List;

    .line 106
    .line 107
    invoke-static {v4, v13, v1, v14}, Lh8/u;->i(Ljava/lang/Class;ZLjava/util/List;Lh8/k;)Lh8/p$a$a;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    const-string v1, "headers"

    .line 112
    .line 113
    const/4 v5, 0x1

    .line 114
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 115
    .line 116
    .line 117
    new-instance v1, Lh8/m;

    .line 118
    .line 119
    new-instance v3, Lh8/h;

    .line 120
    .line 121
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-direct {v3, v12, v4}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 126
    .line 127
    .line 128
    filled-new-array {v3}, [Lh8/h;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    move-object v4, v0

    .line 133
    move-object v0, v1

    .line 134
    const-string v1, "method"

    .line 135
    .line 136
    const/4 v5, 0x2

    .line 137
    move-object/from16 v17, v4

    .line 138
    .line 139
    move-object/from16 v4, v16

    .line 140
    .line 141
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 142
    .line 143
    .line 144
    new-instance v1, Lh8/m;

    .line 145
    .line 146
    new-instance v3, Lh8/h;

    .line 147
    .line 148
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-direct {v3, v12, v4}, Lh8/h;-><init>(Ljava/lang/Class;Ljava/util/Map;)V

    .line 153
    .line 154
    .line 155
    filled-new-array {v3}, [Lh8/h;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    const-class v4, Lexpo/modules/fetch/NativeRequestRedirect;

    .line 160
    .line 161
    invoke-static {v4, v13, v14}, Lh8/u;->h(Ljava/lang/Class;ZLh8/k;)Lh8/p$a;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    move-object v5, v0

    .line 166
    move-object v0, v1

    .line 167
    const-string v1, "redirect"

    .line 168
    .line 169
    move-object v7, v5

    .line 170
    const/4 v5, 0x3

    .line 171
    move-object v12, v7

    .line 172
    const/4 v7, 0x0

    .line 173
    invoke-direct/range {v0 .. v9}, Lh8/m;-><init>(Ljava/lang/String;Lh8/v;[Lh8/h;Lh8/p;ILh8/n;ZZZ)V

    .line 174
    .line 175
    .line 176
    move-object v1, v0

    .line 177
    move-object/from16 v0, v17

    .line 178
    .line 179
    filled-new-array {v15, v0, v12, v1}, [Lh8/m;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    new-instance v12, Lh8/j;

    .line 184
    .line 185
    const-string v0, "component1"

    .line 186
    .line 187
    invoke-direct {v12, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 188
    .line 189
    .line 190
    new-instance v13, Lh8/j;

    .line 191
    .line 192
    const-string v0, "component2"

    .line 193
    .line 194
    invoke-direct {v13, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 195
    .line 196
    .line 197
    new-instance v14, Lh8/j;

    .line 198
    .line 199
    const-string v0, "component3"

    .line 200
    .line 201
    invoke-direct {v14, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 202
    .line 203
    .line 204
    new-instance v15, Lh8/j;

    .line 205
    .line 206
    const-string v0, "component4"

    .line 207
    .line 208
    invoke-direct {v15, v0, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 209
    .line 210
    .line 211
    new-instance v0, Lh8/j;

    .line 212
    .line 213
    const-string v1, "copy"

    .line 214
    .line 215
    invoke-direct {v0, v1, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 216
    .line 217
    .line 218
    new-instance v1, Lh8/j;

    .line 219
    .line 220
    const-string v4, "toString"

    .line 221
    .line 222
    invoke-direct {v1, v4, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 223
    .line 224
    .line 225
    new-instance v4, Lh8/j;

    .line 226
    .line 227
    const-string v5, "hashCode"

    .line 228
    .line 229
    invoke-direct {v4, v5, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 230
    .line 231
    .line 232
    new-instance v5, Lh8/j;

    .line 233
    .line 234
    const-string v6, "equals"

    .line 235
    .line 236
    invoke-direct {v5, v6, v2}, Lh8/j;-><init>(Ljava/lang/String;Lh8/v;)V

    .line 237
    .line 238
    .line 239
    move-object/from16 v16, v0

    .line 240
    .line 241
    move-object/from16 v17, v1

    .line 242
    .line 243
    move-object/from16 v18, v4

    .line 244
    .line 245
    move-object/from16 v19, v5

    .line 246
    .line 247
    filled-new-array/range {v12 .. v19}, [Lh8/j;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    const/4 v5, 0x0

    .line 252
    const-class v1, Lexpo/modules/fetch/NativeRequestInit;

    .line 253
    .line 254
    move-object v0, v10

    .line 255
    move-object v2, v11

    .line 256
    invoke-direct/range {v0 .. v5}, Lh8/k;-><init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V

    .line 257
    .line 258
    .line 259
    sput-object v0, Lexpo/modules/fetch/NativeRequestInit$a;->b:Lh8/k;

    .line 260
    .line 261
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
    const-string p0, "null cannot be cast to non-null type expo.modules.fetch.NativeRequestInit"

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p2, v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 18
    .line 19
    invoke-virtual {p1}, Lexpo/modules/fetch/NativeRequestInit;->getRedirect()Lexpo/modules/fetch/NativeRequestRedirect;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 25
    .line 26
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 38
    .line 39
    invoke-virtual {p1}, Lexpo/modules/fetch/NativeRequestInit;->getMethod()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 48
    .line 49
    invoke-virtual {p1}, Lexpo/modules/fetch/NativeRequestInit;->getHeaders()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 58
    .line 59
    invoke-virtual {p1}, Lexpo/modules/fetch/NativeRequestInit;->getCredentials()Lexpo/modules/fetch/NativeRequestCredentials;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public b(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 1

    .line 1
    const-string p0, "null cannot be cast to non-null type expo.modules.fetch.NativeRequestInit"

    .line 2
    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p2, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p2, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p2, v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 18
    .line 19
    const-string p0, "null cannot be cast to non-null type expo.modules.fetch.NativeRequestRedirect"

    .line 20
    .line 21
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p3, Lexpo/modules/fetch/NativeRequestRedirect;

    .line 25
    .line 26
    iput-object p3, p1, Lexpo/modules/fetch/NativeRequestInit;->redirect:Lexpo/modules/fetch/NativeRequestRedirect;

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 30
    .line 31
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 43
    .line 44
    const-string p0, "null cannot be cast to non-null type kotlin.String"

    .line 45
    .line 46
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast p3, Ljava/lang/String;

    .line 50
    .line 51
    iput-object p3, p1, Lexpo/modules/fetch/NativeRequestInit;->method:Ljava/lang/String;

    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 58
    .line 59
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Pair<kotlin.String, kotlin.String>>"

    .line 60
    .line 61
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    check-cast p3, Ljava/util/List;

    .line 65
    .line 66
    iput-object p3, p1, Lexpo/modules/fetch/NativeRequestInit;->headers:Ljava/util/List;

    .line 67
    .line 68
    return-void

    .line 69
    :cond_3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    check-cast p1, Lexpo/modules/fetch/NativeRequestInit;

    .line 73
    .line 74
    const-string p0, "null cannot be cast to non-null type expo.modules.fetch.NativeRequestCredentials"

    .line 75
    .line 76
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast p3, Lexpo/modules/fetch/NativeRequestCredentials;

    .line 80
    .line 81
    iput-object p3, p1, Lexpo/modules/fetch/NativeRequestInit;->credentials:Lexpo/modules/fetch/NativeRequestCredentials;

    .line 82
    .line 83
    return-void
.end method
