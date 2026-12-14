.class public final Lq7/K;
.super Lq7/s;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lr7/d;

.field private final b:Lexpo/modules/kotlin/types/b;


# direct methods
.method public constructor <init>(Lq7/W;Lr7/d;)V
    .locals 7

    .line 1
    const-string v0, "converterProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "listType"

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
    iput-object p2, p0, Lq7/K;->a:Lr7/d;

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
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    instance-of v1, v0, Lr7/a$a;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p2}, Lr7/d;->c()Lr7/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lr7/a$a;

    .line 38
    .line 39
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Ljava/util/ArrayList;

    .line 44
    .line 45
    const/16 v2, 0xa

    .line 46
    .line 47
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const/4 v2, 0x0

    .line 59
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    add-int/lit8 v4, v2, 0x1

    .line 70
    .line 71
    if-gez v2, :cond_1

    .line 72
    .line 73
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 74
    .line 75
    .line 76
    :cond_1
    check-cast v3, Lr7/a;

    .line 77
    .line 78
    new-instance v5, Lr7/d;

    .line 79
    .line 80
    new-instance v6, Lr7/c;

    .line 81
    .line 82
    invoke-direct {v6, p2, v2}, Lr7/c;-><init>(Lr7/d;I)V

    .line 83
    .line 84
    .line 85
    invoke-direct {v5, v3, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move v2, v4

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    move-object p2, v1

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    sget-object p2, Lr7/a$c;->a:Lr7/a$c;

    .line 96
    .line 97
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-eqz p2, :cond_5

    .line 102
    .line 103
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    :goto_1
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    if-eqz p2, :cond_4

    .line 112
    .line 113
    check-cast p2, Lr7/d;

    .line 114
    .line 115
    invoke-interface {p1, p2}, Lq7/W;->a(Lr7/d;)Lexpo/modules/kotlin/types/b;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput-object p1, p0, Lq7/K;->b:Lexpo/modules/kotlin/types/b;

    .line 120
    .line 121
    return-void

    .line 122
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 123
    .line 124
    const-string p1, "The list type should contain the type of elements."

    .line 125
    .line 126
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p0

    .line 130
    :cond_5
    new-instance p0, Ll8/k;

    .line 131
    .line 132
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 133
    .line 134
    .line 135
    throw p0
.end method

.method public static final synthetic g(Lq7/K;)Lexpo/modules/kotlin/types/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lq7/K;->b:Lexpo/modules/kotlin/types/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lq7/K;)Lr7/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lq7/K;->a:Lr7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method private final k(Lcom/facebook/react/bridge/ReadableArray;LV6/d;Z)Ljava/util/List;
    .locals 7

    .line 1
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v3, v0, :cond_7

    .line 13
    .line 14
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableArray;->getDynamic(I)Lcom/facebook/react/bridge/Dynamic;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    :try_start_0
    invoke-static {p0}, Lq7/K;->g(Lq7/K;)Lexpo/modules/kotlin/types/b;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-interface {v5, v4, p2, p3}, Lexpo/modules/kotlin/types/b;->a(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-interface {v4}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    add-int/lit8 v3, v3, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    :try_start_1
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 37
    .line 38
    if-eqz p2, :cond_0

    .line 39
    .line 40
    check-cast p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :catchall_1
    move-exception p0

    .line 44
    goto/16 :goto_5

    .line 45
    .line 46
    :cond_0
    instance-of p2, p1, LC6/a;

    .line 47
    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    .line 51
    .line 52
    move-object p3, p1

    .line 53
    check-cast p3, LC6/a;

    .line 54
    .line 55
    invoke-virtual {p3}, LC6/a;->a()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    move-object v0, p1

    .line 60
    check-cast v0, LC6/a;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast p1, LC6/a;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    :goto_1
    move-object p1, p2

    .line 76
    goto :goto_2

    .line 77
    :cond_1
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 78
    .line 79
    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :goto_2
    invoke-static {p0}, Lq7/K;->h(Lq7/K;)Lr7/d;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-static {p0}, Lq7/K;->h(Lq7/K;)Lr7/d;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    instance-of v0, p3, Lr7/a$b;

    .line 96
    .line 97
    if-nez v0, :cond_5

    .line 98
    .line 99
    instance-of v0, p3, Lr7/a$a;

    .line 100
    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 104
    .line 105
    .line 106
    move-result-object p3

    .line 107
    check-cast p3, Lr7/a$a;

    .line 108
    .line 109
    invoke-virtual {p3}, Lr7/a$a;->d()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    new-instance v0, Ljava/util/ArrayList;

    .line 114
    .line 115
    const/16 v1, 0xa

    .line 116
    .line 117
    invoke-static {p3, v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object p3

    .line 128
    :goto_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_6

    .line 133
    .line 134
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    add-int/lit8 v3, v2, 0x1

    .line 139
    .line 140
    if-gez v2, :cond_2

    .line 141
    .line 142
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 143
    .line 144
    .line 145
    :cond_2
    check-cast v1, Lr7/a;

    .line 146
    .line 147
    new-instance v5, Lr7/d;

    .line 148
    .line 149
    new-instance v6, Lr7/c;

    .line 150
    .line 151
    invoke-direct {v6, p0, v2}, Lr7/c;-><init>(Lr7/d;I)V

    .line 152
    .line 153
    .line 154
    invoke-direct {v5, v1, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 155
    .line 156
    .line 157
    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move v2, v3

    .line 161
    goto :goto_3

    .line 162
    :cond_3
    sget-object p0, Lr7/a$c;->a:Lr7/a$c;

    .line 163
    .line 164
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    if-eqz p0, :cond_4

    .line 169
    .line 170
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    goto :goto_4

    .line 175
    :cond_4
    new-instance p0, Ll8/k;

    .line 176
    .line 177
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 178
    .line 179
    .line 180
    throw p0

    .line 181
    :cond_5
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :cond_6
    :goto_4
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    check-cast p0, Lr7/d;

    .line 190
    .line 191
    invoke-interface {v4}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    new-instance v0, Ld7/a;

    .line 196
    .line 197
    invoke-direct {v0, p2, p0, p3, p1}, Ld7/a;-><init>(Lr7/d;Lr7/d;Lcom/facebook/react/bridge/ReadableType;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 198
    .line 199
    .line 200
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 201
    :goto_5
    invoke-interface {v4}, Lcom/facebook/react/bridge/Dynamic;->recycle()V

    .line 202
    .line 203
    .line 204
    throw p0

    .line 205
    :cond_7
    return-object v1
.end method


# virtual methods
.method public b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lq7/K;->b:Lexpo/modules/kotlin/types/b;

    .line 2
    .line 3
    invoke-interface {p0}, Lexpo/modules/kotlin/types/b;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c()Lexpo/modules/kotlin/jni/ExpectedType;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/kotlin/jni/ExpectedType;->c:Lexpo/modules/kotlin/jni/ExpectedType$a;

    .line 2
    .line 3
    iget-object p0, p0, Lq7/K;->b:Lexpo/modules/kotlin/types/b;

    .line 4
    .line 5
    invoke-interface {p0}, Lexpo/modules/kotlin/types/b;->c()Lexpo/modules/kotlin/jni/ExpectedType;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Lexpo/modules/kotlin/jni/ExpectedType$a;->c(Lexpo/modules/kotlin/jni/ExpectedType;)Lexpo/modules/kotlin/jni/ExpectedType;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public bridge synthetic e(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lq7/K;->i(Ljava/lang/Object;LV6/d;Z)Ljava/util/List;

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
    invoke-virtual {p0, p1, p2, p3}, Lq7/K;->j(Lcom/facebook/react/bridge/Dynamic;LV6/d;Z)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public i(Ljava/lang/Object;LV6/d;Z)Ljava/util/List;
    .locals 7

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq7/K;->b:Lexpo/modules/kotlin/types/b;

    .line 7
    .line 8
    invoke-interface {v0}, Lexpo/modules/kotlin/types/b;->b()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    if-nez p3, :cond_0

    .line 15
    .line 16
    check-cast p1, Ljava/util/List;

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    check-cast p1, Ljava/util/List;

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    const/16 v1, 0xa

    .line 24
    .line 25
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_8

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :try_start_0
    invoke-static {p0}, Lq7/K;->g(Lq7/K;)Lexpo/modules/kotlin/types/b;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-interface {v3, v2, p2, p3}, Lexpo/modules/kotlin/types/b;->a(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    instance-of p2, p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 60
    .line 61
    if-eqz p2, :cond_1

    .line 62
    .line 63
    check-cast p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_1
    instance-of p2, p1, LC6/a;

    .line 67
    .line 68
    if-eqz p2, :cond_2

    .line 69
    .line 70
    new-instance p2, Lexpo/modules/kotlin/exception/CodedException;

    .line 71
    .line 72
    check-cast p1, LC6/a;

    .line 73
    .line 74
    invoke-virtual {p1}, LC6/a;->a()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-direct {p2, p3, v0, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    move-object p1, p2

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    new-instance p2, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 92
    .line 93
    invoke-direct {p2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :goto_2
    invoke-static {p0}, Lq7/K;->h(Lq7/K;)Lr7/d;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-static {p0}, Lq7/K;->h(Lq7/K;)Lr7/d;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    instance-of v0, p3, Lr7/a$b;

    .line 110
    .line 111
    if-nez v0, :cond_6

    .line 112
    .line 113
    instance-of v0, p3, Lr7/a$a;

    .line 114
    .line 115
    if-eqz v0, :cond_4

    .line 116
    .line 117
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 118
    .line 119
    .line 120
    move-result-object p3

    .line 121
    check-cast p3, Lr7/a$a;

    .line 122
    .line 123
    invoke-virtual {p3}, Lr7/a$a;->d()Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    new-instance v0, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-static {p3, v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 134
    .line 135
    .line 136
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object p3

    .line 140
    const/4 v1, 0x0

    .line 141
    :goto_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_7

    .line 146
    .line 147
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    add-int/lit8 v4, v1, 0x1

    .line 152
    .line 153
    if-gez v1, :cond_3

    .line 154
    .line 155
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 156
    .line 157
    .line 158
    :cond_3
    check-cast v3, Lr7/a;

    .line 159
    .line 160
    new-instance v5, Lr7/d;

    .line 161
    .line 162
    new-instance v6, Lr7/c;

    .line 163
    .line 164
    invoke-direct {v6, p0, v1}, Lr7/c;-><init>(Lr7/d;I)V

    .line 165
    .line 166
    .line 167
    invoke-direct {v5, v3, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move v1, v4

    .line 174
    goto :goto_3

    .line 175
    :cond_4
    sget-object p0, Lr7/a$c;->a:Lr7/a$c;

    .line 176
    .line 177
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    if-eqz p0, :cond_5

    .line 182
    .line 183
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    goto :goto_4

    .line 188
    :cond_5
    new-instance p0, Ll8/k;

    .line 189
    .line 190
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 191
    .line 192
    .line 193
    throw p0

    .line 194
    :cond_6
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    :cond_7
    :goto_4
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    check-cast p0, Lr7/d;

    .line 203
    .line 204
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    move-result-object p3

    .line 211
    invoke-static {p3}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 212
    .line 213
    .line 214
    move-result-object p3

    .line 215
    new-instance v0, Ld7/a;

    .line 216
    .line 217
    invoke-direct {v0, p2, p0, p3, p1}, Ld7/a;-><init>(Lr7/d;Lr7/d;Lkotlin/reflect/d;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 218
    .line 219
    .line 220
    throw v0

    .line 221
    :cond_8
    return-object v0
.end method

.method public j(Lcom/facebook/react/bridge/Dynamic;LV6/d;Z)Ljava/util/List;
    .locals 7

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lcom/facebook/react/bridge/ReadableType;->Array:Lcom/facebook/react/bridge/ReadableType;

    .line 11
    .line 12
    if-eq v0, v1, :cond_7

    .line 13
    .line 14
    :try_start_0
    invoke-static {p0}, Lq7/K;->g(Lq7/K;)Lexpo/modules/kotlin/types/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1, p2, p3}, Lexpo/modules/kotlin/types/b;->a(Ljava/lang/Object;LV6/d;Z)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :catchall_0
    move-exception p2

    .line 28
    instance-of p3, p2, Lexpo/modules/kotlin/exception/CodedException;

    .line 29
    .line 30
    if-eqz p3, :cond_0

    .line 31
    .line 32
    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    instance-of p3, p2, LC6/a;

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    new-instance p3, Lexpo/modules/kotlin/exception/CodedException;

    .line 40
    .line 41
    check-cast p2, LC6/a;

    .line 42
    .line 43
    invoke-virtual {p2}, LC6/a;->a()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-direct {p3, v0, v1, p2}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :goto_0
    move-object p2, p3

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    new-instance p3, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 61
    .line 62
    invoke-direct {p3, p2}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :goto_1
    invoke-static {p0}, Lq7/K;->h(Lq7/K;)Lr7/d;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    invoke-static {p0}, Lq7/K;->h(Lq7/K;)Lr7/d;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    instance-of v1, v0, Lr7/a$b;

    .line 79
    .line 80
    if-nez v1, :cond_5

    .line 81
    .line 82
    instance-of v1, v0, Lr7/a$a;

    .line 83
    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    invoke-virtual {p0}, Lr7/d;->c()Lr7/a;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Lr7/a$a;

    .line 91
    .line 92
    invoke-virtual {v0}, Lr7/a$a;->d()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v1, Ljava/util/ArrayList;

    .line 97
    .line 98
    const/16 v2, 0xa

    .line 99
    .line 100
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v2, 0x0

    .line 112
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-eqz v3, :cond_6

    .line 117
    .line 118
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    add-int/lit8 v4, v2, 0x1

    .line 123
    .line 124
    if-gez v2, :cond_2

    .line 125
    .line 126
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 127
    .line 128
    .line 129
    :cond_2
    check-cast v3, Lr7/a;

    .line 130
    .line 131
    new-instance v5, Lr7/d;

    .line 132
    .line 133
    new-instance v6, Lr7/c;

    .line 134
    .line 135
    invoke-direct {v6, p0, v2}, Lr7/c;-><init>(Lr7/d;I)V

    .line 136
    .line 137
    .line 138
    invoke-direct {v5, v3, v6}, Lr7/d;-><init>(Lr7/a;Lkotlin/jvm/functions/Function0;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move v2, v4

    .line 145
    goto :goto_2

    .line 146
    :cond_3
    sget-object p0, Lr7/a$c;->a:Lr7/a$c;

    .line 147
    .line 148
    invoke-static {v0, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    if-eqz p0, :cond_4

    .line 153
    .line 154
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    goto :goto_3

    .line 159
    :cond_4
    new-instance p0, Ll8/k;

    .line 160
    .line 161
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :cond_5
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    :cond_6
    :goto_3
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    check-cast p0, Lr7/d;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-static {p1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    new-instance v0, Ld7/a;

    .line 184
    .line 185
    invoke-direct {v0, p3, p0, p1, p2}, Ld7/a;-><init>(Lr7/d;Lr7/d;Lkotlin/reflect/d;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 186
    .line 187
    .line 188
    throw v0

    .line 189
    :cond_7
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asArray()Lcom/facebook/react/bridge/ReadableArray;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    if-eqz p1, :cond_8

    .line 194
    .line 195
    invoke-direct {p0, p1, p2, p3}, Lq7/K;->k(Lcom/facebook/react/bridge/ReadableArray;LV6/d;Z)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    return-object p0

    .line 200
    :cond_8
    new-instance p0, Lexpo/modules/kotlin/exception/DynamicCastException;

    .line 201
    .line 202
    const-class p1, Lcom/facebook/react/bridge/ReadableArray;

    .line 203
    .line 204
    invoke-static {p1}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-direct {p0, p1}, Lexpo/modules/kotlin/exception/DynamicCastException;-><init>(Lkotlin/reflect/d;)V

    .line 209
    .line 210
    .line 211
    throw p0
.end method
