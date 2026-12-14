.class public final Lq7/P;
.super Lq7/s;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lr7/d;

.field private final b:Ljava/util/List;


# direct methods
.method public constructor <init>(Lq7/W;Lr7/d;)V
    .locals 9

    .line 1
    const-string v0, "converterProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "pairType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lq7/s;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lq7/P;->a:Lr7/d;

    .line 15
    .line 16
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v1, v0, Lr7/a$b;

    .line 21
    .line 22
    const/16 v2, 0xa

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    instance-of v1, v0, Lr7/a$a;

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lr7/a$a;

    .line 41
    .line 42
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    move v4, v3

    .line 60
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_2

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    add-int/lit8 v6, v4, 0x1

    .line 71
    .line 72
    if-gez v4, :cond_1

    .line 73
    .line 74
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 75
    .line 76
    .line 77
    :cond_1
    check-cast v5, Lr7/a;

    .line 78
    .line 79
    new-instance v7, Lr7/d;

    .line 80
    .line 81
    new-instance v8, Lr7/c;

    .line 82
    .line 83
    invoke-direct {v8, p2, v4}, Lr7/c;-><init>(Lr7/d;I)V

    .line 84
    .line 85
    .line 86
    invoke-direct {v7, v5, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v1, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move v4, v6

    .line 93
    goto :goto_0

    .line 94
    :cond_2
    move-object p2, v1

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    sget-object p2, Lr7/a$c;->a:Lr7/a$c;

    .line 97
    .line 98
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_b

    .line 103
    .line 104
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    :goto_1
    invoke-static {p2, v3}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    if-eqz p2, :cond_a

    .line 113
    .line 114
    check-cast p2, Lr7/d;

    .line 115
    .line 116
    invoke-interface {p1, p2}, Lq7/W;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    iget-object v0, p0, Lq7/P;->a:Lr7/d;

    .line 121
    .line 122
    invoke-virtual {v0}, Lr7/d;->c()Lr7/a;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    instance-of v4, v1, Lr7/a$b;

    .line 127
    .line 128
    if-eqz v4, :cond_4

    .line 129
    .line 130
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    goto :goto_3

    .line 135
    :cond_4
    instance-of v4, v1, Lr7/a$a;

    .line 136
    .line 137
    if-eqz v4, :cond_7

    .line 138
    .line 139
    invoke-virtual {v0}, Lr7/d;->c()Lr7/a;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Lr7/a$a;

    .line 144
    .line 145
    invoke-virtual {v1}, Lr7/a$a;->d()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    new-instance v4, Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    move v2, v3

    .line 163
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-eqz v5, :cond_6

    .line 168
    .line 169
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    add-int/lit8 v6, v2, 0x1

    .line 174
    .line 175
    if-gez v2, :cond_5

    .line 176
    .line 177
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 178
    .line 179
    .line 180
    :cond_5
    check-cast v5, Lr7/a;

    .line 181
    .line 182
    new-instance v7, Lr7/d;

    .line 183
    .line 184
    new-instance v8, Lr7/c;

    .line 185
    .line 186
    invoke-direct {v8, v0, v2}, Lr7/c;-><init>(Lr7/d;I)V

    .line 187
    .line 188
    .line 189
    invoke-direct {v7, v5, v8}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v4, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move v2, v6

    .line 196
    goto :goto_2

    .line 197
    :cond_6
    move-object v0, v4

    .line 198
    goto :goto_3

    .line 199
    :cond_7
    sget-object v0, Lr7/a$c;->a:Lr7/a$c;

    .line 200
    .line 201
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_9

    .line 206
    .line 207
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    :goto_3
    const/4 v1, 0x1

    .line 212
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    if-eqz v0, :cond_8

    .line 217
    .line 218
    check-cast v0, Lr7/d;

    .line 219
    .line 220
    invoke-interface {p1, v0}, Lq7/W;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    const/4 v0, 0x2

    .line 225
    new-array v0, v0, [Lexpo/modules/kotlin/types/b;

    .line 226
    .line 227
    aput-object p2, v0, v3

    .line 228
    .line 229
    aput-object p1, v0, v1

    .line 230
    .line 231
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    iput-object p1, p0, Lq7/P;->b:Ljava/util/List;

    .line 236
    .line 237
    return-void

    .line 238
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 239
    .line 240
    const-string p1, "The pair type should contain the type of the second parameter."

    .line 241
    .line 242
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw p0

    .line 246
    :cond_9
    new-instance p0, Ll8/k;

    .line 247
    .line 248
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 249
    .line 250
    .line 251
    throw p0

    .line 252
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 253
    .line 254
    const-string p1, "The pair type should contain the type of the first parameter."

    .line 255
    .line 256
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw p0

    .line 260
    :cond_b
    new-instance p0, Ll8/k;

    .line 261
    .line 262
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 263
    .line 264
    .line 265
    throw p0
.end method

.method public static final synthetic g(Lq7/P;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lq7/P;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lq7/P;)Lr7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lq7/P;->a:Lr7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method private final i(LV6/d;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-interface {p2, p3}, Lcom/facebook/react/bridge/ReadableArray;->getDynamic(I)Lcom/facebook/react/bridge/Dynamic;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :try_start_0
    invoke-static {p0}, Lq7/P;->g(Lq7/P;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lexpo/modules/kotlin/types/b;

    .line 14
    .line 15
    invoke-interface {v0, p2, p1, p4}, Lexpo/modules/kotlin/types/b;->a(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    instance-of p4, p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 25
    .line 26
    if-eqz p4, :cond_0

    .line 27
    .line 28
    check-cast p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catchall_1
    move-exception p0

    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :cond_0
    instance-of p4, p1, LC6/a;

    .line 35
    .line 36
    if-eqz p4, :cond_1

    .line 37
    .line 38
    new-instance p4, Lexpo/modules/kotlin/exception/CodedException;

    .line 39
    .line 40
    move-object v0, p1

    .line 41
    check-cast v0, LC6/a;

    .line 42
    .line 43
    invoke-virtual {v0}, LC6/a;->a()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    move-object v1, p1

    .line 48
    check-cast v1, LC6/a;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast p1, LC6/a;

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-direct {p4, v0, v1, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    move-object p1, p4

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    new-instance p4, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 66
    .line 67
    invoke-direct {p4, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :goto_1
    invoke-static {p0}, Lq7/P;->h(Lq7/P;)Lr7/d;

    .line 72
    .line 73
    .line 74
    move-result-object p4

    .line 75
    invoke-static {p0}, Lq7/P;->h(Lq7/P;)Lr7/d;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    instance-of v1, v0, Lr7/a$b;

    .line 84
    .line 85
    if-nez v1, :cond_5

    .line 86
    .line 87
    instance-of v1, v0, Lr7/a$a;

    .line 88
    .line 89
    if-eqz v1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lr7/a$a;

    .line 96
    .line 97
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v1, Ljava/util/ArrayList;

    .line 102
    .line 103
    const/16 v2, 0xa

    .line 104
    .line 105
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const/4 v2, 0x0

    .line 117
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_6

    .line 122
    .line 123
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    add-int/lit8 v4, v2, 0x1

    .line 128
    .line 129
    if-gez v2, :cond_2

    .line 130
    .line 131
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 132
    .line 133
    .line 134
    :cond_2
    check-cast v3, Lr7/a;

    .line 135
    .line 136
    new-instance v5, Lr7/d;

    .line 137
    .line 138
    new-instance v6, Lr7/c;

    .line 139
    .line 140
    invoke-direct {v6, p0, v2}, Lr7/c;-><init>(Lr7/d;I)V

    .line 141
    .line 142
    .line 143
    invoke-direct {v5, v3, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move v2, v4

    .line 150
    goto :goto_2

    .line 151
    :cond_3
    sget-object p0, Lr7/a$c;->a:Lr7/a$c;

    .line 152
    .line 153
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-eqz p0, :cond_4

    .line 158
    .line 159
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    goto :goto_3

    .line 164
    :cond_4
    new-instance p0, Ll8/k;

    .line 165
    .line 166
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 167
    .line 168
    .line 169
    throw p0

    .line 170
    :cond_5
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    :cond_6
    :goto_3
    invoke-interface {v1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    check-cast p0, Lr7/d;

    .line 179
    .line 180
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    .line 181
    .line 182
    .line 183
    move-result-object p3

    .line 184
    new-instance v0, Ld7/a;

    .line 185
    .line 186
    invoke-direct {v0, p4, p0, p3, p1}, Ld7/a;-><init>(Lr7/d;Lr7/d;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 187
    .line 188
    .line 189
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 190
    :goto_4
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    .line 191
    .line 192
    .line 193
    throw p0
.end method

.method private final l(Lcom/facebook/react/bridge/ReadableArray;LV6/d;Z)Lkotlin/Pair;
    .locals 3

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p2, p1, v1, p3}, Lq7/P;->i(LV6/d;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {p0, p2, p1, v2, p3}, Lq7/P;->i(LV6/d;Lcom/facebook/react/bridge/ReadableArray;IZ)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method


# virtual methods
.method public b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 4

    .line 1
    new-instance p0, Lexpo/modules/kotlin/jni/ExpectedType;

    .line 2
    .line 3
    new-instance v0, Lexpo/modules/kotlin/jni/SingleType;

    .line 4
    .line 5
    sget-object v1, Lf7/a;->r:Lf7/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x2

    .line 9
    invoke-direct {v0, v1, v2, v3, v2}, Lexpo/modules/kotlin/jni/SingleType;-><init>(Lf7/a;[Lexpo/modules/kotlin/jni/ExpectedType;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    .line 11
    .line 12
    filled-new-array {v0}, [Lexpo/modules/kotlin/jni/SingleType;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {p0, v0}, Lexpo/modules/kotlin/jni/ExpectedType;-><init>([Lexpo/modules/kotlin/jni/SingleType;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public bridge synthetic e(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lq7/P;->j(Ljava/lang/Object;LV6/d;Z)Lkotlin/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic f(Lcom/facebook/react/bridge/Dynamic;LV6/d;Z)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lq7/P;->k(Lcom/facebook/react/bridge/Dynamic;LV6/d;Z)Lkotlin/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public j(Ljava/lang/Object;LV6/d;Z)Lkotlin/Pair;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/facebook/react/bridge/ReadableArray;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lcom/facebook/react/bridge/ReadableArray;

    .line 11
    .line 12
    invoke-direct {p0, p1, p2, p3}, Lq7/P;->l(Lcom/facebook/react/bridge/ReadableArray;LV6/d;Z)Lkotlin/Pair;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    check-cast p1, Lkotlin/Pair;

    .line 18
    .line 19
    return-object p1
.end method

.method public k(Lcom/facebook/react/bridge/Dynamic;LV6/d;Z)Lkotlin/Pair;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1, p2, p3}, Lq7/P;->l(Lcom/facebook/react/bridge/ReadableArray;LV6/d;Z)Lkotlin/Pair;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p0, Lexpo/modules/kotlin/exception/DynamicCastException;

    .line 18
    .line 19
    const-class p1, Lcom/facebook/react/bridge/ReadableArray;

    .line 20
    .line 21
    invoke-static {p1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(Lkotlin/reflect/d;)V

    .line 26
    .line 27
    .line 28
    throw p0
.end method
