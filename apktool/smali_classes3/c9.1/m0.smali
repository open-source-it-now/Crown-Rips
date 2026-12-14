.class public final Lc9/m0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lc9/g;


# direct methods
.method public constructor <init>(Lc9/g;)V
    .locals 1

    .line 1
    const-string v0, "typeEnhancement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lc9/m0;->a:Lc9/g;

    .line 10
    .line 11
    return-void
.end method

.method static synthetic a(LL8/b;)LC9/S;
    .locals 0

    .line 1
    invoke-static {p0}, Lc9/m0;->n(LL8/b;)LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic b(LL8/t0;LL8/b;)LC9/S;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lc9/m0;->o(LL8/t0;LL8/b;)LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c(LL8/b;)LC9/S;
    .locals 0

    .line 1
    invoke-static {p0}, Lc9/m0;->m(LL8/b;)LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic d(LC9/M0;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lc9/m0;->s(LC9/M0;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic e(LC9/M0;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0}, Lc9/m0;->g(LC9/M0;)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final f(LC9/S;)Z
    .locals 0

    .line 1
    sget-object p0, Lc9/l0;->a:Lc9/l0;

    .line 2
    .line 3
    invoke-static {p1, p0}, LC9/J0;->c(LC9/S;Lkotlin/jvm/functions/Function1;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final g(LC9/M0;)Ljava/lang/Boolean;
    .locals 3

    .line 1
    invoke-virtual {p0}, LC9/S;->L0()LC9/v0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LC9/v0;->q()LL8/h;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-interface {p0}, LL8/J;->getName()Lk9/f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, LK8/c;->a:LK8/c;

    .line 19
    .line 20
    invoke-virtual {v1}, LK8/c;->h()Lk9/c;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lk9/c;->f()Lk9/f;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-static {p0}, Ls9/e;->k(LL8/m;)Lk9/c;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {v1}, LK8/c;->h()Lk9/c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 p0, 0x0

    .line 51
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method private final h(LL8/b;LM8/a;ZLX8/k;LU8/c;Lc9/r0;ZLkotlin/jvm/functions/Function1;)LC9/S;
    .locals 9

    .line 1
    move-object/from16 v0, p8

    .line 2
    .line 3
    new-instance v1, Lc9/o0;

    .line 4
    .line 5
    const/16 v7, 0x10

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    invoke-direct/range {v1 .. v8}, Lc9/o0;-><init>(LM8/a;ZLX8/k;LU8/c;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    move-object v3, p2

    .line 21
    check-cast v3, LC9/S;

    .line 22
    .line 23
    invoke-interface {p1}, LL8/b;->e()Ljava/util/Collection;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string p2, "getOverriddenDescriptors(...)"

    .line 28
    .line 29
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v4, Ljava/util/ArrayList;

    .line 33
    .line 34
    const/16 p2, 0xa

    .line 35
    .line 36
    invoke-static {p1, p2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-direct {v4, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-eqz p2, :cond_0

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    check-cast p2, LL8/b;

    .line 58
    .line 59
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, LC9/S;

    .line 67
    .line 68
    invoke-interface {v4, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    move-object v5, p6

    .line 73
    move/from16 v6, p7

    .line 74
    .line 75
    move-object v2, v1

    .line 76
    move-object v1, p0

    .line 77
    invoke-direct/range {v1 .. v6}, Lc9/m0;->i(Lc9/o0;LC9/S;Ljava/util/List;Lc9/r0;Z)LC9/S;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method private final i(Lc9/o0;LC9/S;Ljava/util/List;Lc9/r0;Z)LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/m0;->a:Lc9/g;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, p4, p5}, Lc9/d;->d(LG9/i;Ljava/lang/Iterable;Lc9/r0;Z)Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p1}, Lc9/o0;->z()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p2, p3, p1}, Lc9/g;->a(LC9/S;Lkotlin/jvm/functions/Function1;Z)LC9/S;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method static synthetic j(Lc9/m0;LL8/b;LM8/a;ZLX8/k;LU8/c;Lc9/r0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)LC9/S;
    .locals 10

    .line 1
    and-int/lit8 v0, p9, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    move v8, v0

    .line 7
    :goto_0
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    move-object/from16 v9, p8

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move/from16 v8, p7

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :goto_1
    invoke-direct/range {v1 .. v9}, Lc9/m0;->h(LL8/b;LM8/a;ZLX8/k;LU8/c;Lc9/r0;ZLkotlin/jvm/functions/Function1;)LC9/S;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method static synthetic k(Lc9/m0;Lc9/o0;LC9/S;Ljava/util/List;Lc9/r0;ZILjava/lang/Object;)LC9/S;
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v4, p4

    .line 7
    and-int/lit8 p4, p6, 0x8

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p5, 0x0

    .line 12
    :cond_1
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move v5, p5

    .line 17
    invoke-direct/range {v0 .. v5}, Lc9/m0;->i(Lc9/o0;LC9/S;Ljava/util/List;Lc9/r0;Z)LC9/S;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private final l(LL8/b;LX8/k;)LL8/b;
    .locals 17

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    instance-of v0, v1, LW8/a;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object v1

    .line 8
    :cond_0
    invoke-interface {v1}, LL8/b;->i()LL8/b$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v2, LL8/b$a;->b:LL8/b$a;

    .line 13
    .line 14
    const/4 v11, 0x1

    .line 15
    if-ne v0, v2, :cond_1

    .line 16
    .line 17
    invoke-interface {v1}, LL8/b;->a()LL8/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, LL8/b;->e()Ljava/util/Collection;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-ne v0, v11, :cond_1

    .line 30
    .line 31
    goto/16 :goto_17

    .line 32
    .line 33
    :cond_1
    invoke-direct/range {p0 .. p2}, Lc9/m0;->u(LL8/b;LX8/k;)LM8/h;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object/from16 v7, p2

    .line 38
    .line 39
    invoke-static {v7, v0}, LX8/c;->k(LX8/k;LM8/h;)LX8/k;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    instance-of v0, v1, LW8/f;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    move-object v0, v1

    .line 48
    check-cast v0, LO8/K;

    .line 49
    .line 50
    invoke-virtual {v0}, LO8/K;->P0()LO8/L;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    if-eqz v2, :cond_2

    .line 55
    .line 56
    invoke-virtual {v2}, LO8/J;->S()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    invoke-virtual {v0}, LO8/K;->P0()LO8/L;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    move-object v8, v0

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    move-object v8, v1

    .line 72
    :goto_0
    invoke-interface {v1}, LL8/a;->h0()LL8/c0;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const/4 v12, 0x0

    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    instance-of v0, v8, LL8/z;

    .line 80
    .line 81
    if-eqz v0, :cond_3

    .line 82
    .line 83
    move-object v0, v8

    .line 84
    check-cast v0, LL8/z;

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    move-object v0, v12

    .line 88
    :goto_1
    if-eqz v0, :cond_4

    .line 89
    .line 90
    sget-object v2, LW8/e;->M:LL8/a$a;

    .line 91
    .line 92
    invoke-interface {v0, v2}, LL8/a;->G(LL8/a$a;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    check-cast v0, LL8/t0;

    .line 97
    .line 98
    move-object v2, v0

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    move-object v2, v12

    .line 101
    :goto_2
    const/4 v5, 0x0

    .line 102
    sget-object v6, Lc9/h0;->a:Lc9/h0;

    .line 103
    .line 104
    const/4 v4, 0x0

    .line 105
    move-object/from16 v0, p0

    .line 106
    .line 107
    invoke-direct/range {v0 .. v6}, Lc9/m0;->t(LL8/b;LL8/t0;LX8/k;Lc9/r0;ZLkotlin/jvm/functions/Function1;)LC9/S;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    move-object v13, v2

    .line 112
    goto :goto_3

    .line 113
    :cond_5
    move-object v13, v12

    .line 114
    :goto_3
    instance-of v0, v1, LW8/e;

    .line 115
    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    move-object v0, v1

    .line 119
    check-cast v0, LW8/e;

    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_6
    move-object v0, v12

    .line 123
    :goto_4
    const/4 v14, 0x0

    .line 124
    if-eqz v0, :cond_b

    .line 125
    .line 126
    sget-object v2, Ld9/F;->a:Ld9/F;

    .line 127
    .line 128
    invoke-virtual {v0}, LO8/n;->b()LL8/m;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 133
    .line 134
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    check-cast v4, LL8/e;

    .line 138
    .line 139
    const/4 v5, 0x3

    .line 140
    invoke-static {v0, v14, v14, v5, v12}, Ld9/C;->c(LL8/z;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {v2, v4, v0}, Ld9/B;->a(Ld9/F;LL8/e;Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-eqz v0, :cond_b

    .line 149
    .line 150
    invoke-static {}, Lc9/f0;->K0()Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lc9/g0;

    .line 159
    .line 160
    if-eqz v0, :cond_a

    .line 161
    .line 162
    invoke-virtual {v0}, Lc9/g0;->a()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    if-eqz v2, :cond_8

    .line 167
    .line 168
    invoke-virtual {v0}, Lc9/g0;->a()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    if-eqz v2, :cond_7

    .line 173
    .line 174
    const-string v4, "2."

    .line 175
    .line 176
    const/4 v5, 0x2

    .line 177
    invoke-static {v2, v4, v14, v5, v12}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-ne v2, v11, :cond_7

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    const-string v1, "Check failed."

    .line 187
    .line 188
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v0

    .line 192
    :cond_8
    :goto_5
    invoke-virtual {v0}, Lc9/g0;->a()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    if-nez v2, :cond_9

    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_9
    invoke-virtual {v0}, Lc9/g0;->d()Lc9/g0;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    goto :goto_6

    .line 204
    :cond_a
    move-object v0, v12

    .line 205
    :goto_6
    move-object v9, v0

    .line 206
    goto :goto_7

    .line 207
    :cond_b
    move-object v9, v12

    .line 208
    :goto_7
    if-eqz v9, :cond_c

    .line 209
    .line 210
    invoke-virtual {v9}, Lc9/g0;->b()Ljava/util/List;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-object v0, v1

    .line 218
    check-cast v0, LW8/e;

    .line 219
    .line 220
    invoke-virtual {v0}, LO8/s;->h()Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 225
    .line 226
    .line 227
    :cond_c
    invoke-virtual {v7}, LX8/k;->a()LX8/d;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {v0}, LX8/d;->i()LU8/D;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {v0}, LU8/V;->c(LU8/D;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-nez v0, :cond_d

    .line 240
    .line 241
    invoke-virtual {v3}, LX8/k;->a()LX8/d;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v0}, LX8/d;->q()LX8/e;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-interface {v0}, LX8/e;->b()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_e

    .line 254
    .line 255
    :cond_d
    invoke-static {v1}, LU8/V;->b(LL8/b;)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_e

    .line 260
    .line 261
    move v5, v11

    .line 262
    goto :goto_8

    .line 263
    :cond_e
    move v5, v14

    .line 264
    :goto_8
    invoke-interface {v8}, LL8/a;->h()Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    const-string v15, "getValueParameters(...)"

    .line 269
    .line 270
    invoke-static {v0, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    new-instance v7, Ljava/util/ArrayList;

    .line 274
    .line 275
    const/16 v10, 0xa

    .line 276
    .line 277
    invoke-static {v0, v10}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    invoke-direct {v7, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 282
    .line 283
    .line 284
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 285
    .line 286
    .line 287
    move-result-object v16

    .line 288
    :goto_9
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_10

    .line 293
    .line 294
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    move-object v2, v0

    .line 299
    check-cast v2, LL8/t0;

    .line 300
    .line 301
    if-eqz v9, :cond_f

    .line 302
    .line 303
    invoke-virtual {v9}, Lc9/g0;->b()Ljava/util/List;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    if-eqz v0, :cond_f

    .line 308
    .line 309
    invoke-interface {v2}, LL8/t0;->getIndex()I

    .line 310
    .line 311
    .line 312
    move-result v4

    .line 313
    invoke-static {v0, v4}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    check-cast v0, Lc9/r0;

    .line 318
    .line 319
    move-object v4, v0

    .line 320
    goto :goto_a

    .line 321
    :cond_f
    move-object v4, v12

    .line 322
    :goto_a
    new-instance v6, Lc9/i0;

    .line 323
    .line 324
    invoke-direct {v6, v2}, Lc9/i0;-><init>(LL8/t0;)V

    .line 325
    .line 326
    .line 327
    move-object/from16 v0, p0

    .line 328
    .line 329
    invoke-direct/range {v0 .. v6}, Lc9/m0;->t(LL8/b;LL8/t0;LX8/k;Lc9/r0;ZLkotlin/jvm/functions/Function1;)LC9/S;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    invoke-interface {v7, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    goto :goto_9

    .line 337
    :cond_10
    instance-of v0, v1, LL8/Z;

    .line 338
    .line 339
    if-eqz v0, :cond_11

    .line 340
    .line 341
    move-object v0, v1

    .line 342
    check-cast v0, LL8/Z;

    .line 343
    .line 344
    goto :goto_b

    .line 345
    :cond_11
    move-object v0, v12

    .line 346
    :goto_b
    if-eqz v0, :cond_12

    .line 347
    .line 348
    invoke-static {v0}, LY8/d;->a(LL8/Z;)Z

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    if-ne v0, v11, :cond_12

    .line 353
    .line 354
    sget-object v0, LU8/c;->d:LU8/c;

    .line 355
    .line 356
    :goto_c
    move-object v5, v0

    .line 357
    goto :goto_d

    .line 358
    :cond_12
    sget-object v0, LU8/c;->b:LU8/c;

    .line 359
    .line 360
    goto :goto_c

    .line 361
    :goto_d
    if-eqz v9, :cond_13

    .line 362
    .line 363
    invoke-virtual {v9}, Lc9/g0;->c()Lc9/r0;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    move-object v6, v0

    .line 368
    :goto_e
    move-object v2, v8

    .line 369
    goto :goto_f

    .line 370
    :cond_13
    move-object v6, v12

    .line 371
    goto :goto_e

    .line 372
    :goto_f
    sget-object v8, Lc9/j0;->a:Lc9/j0;

    .line 373
    .line 374
    const/16 v9, 0x20

    .line 375
    .line 376
    move v0, v10

    .line 377
    const/4 v10, 0x0

    .line 378
    move-object v4, v3

    .line 379
    const/4 v3, 0x1

    .line 380
    move-object/from16 v16, v7

    .line 381
    .line 382
    const/4 v7, 0x0

    .line 383
    move v11, v0

    .line 384
    move-object/from16 p2, v16

    .line 385
    .line 386
    move-object/from16 v0, p0

    .line 387
    .line 388
    invoke-static/range {v0 .. v10}, Lc9/m0;->j(Lc9/m0;LL8/b;LM8/a;ZLX8/k;LU8/c;Lc9/r0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)LC9/S;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-interface {v1}, LL8/a;->getReturnType()LC9/S;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    invoke-direct {v0, v3}, Lc9/m0;->f(LC9/S;)Z

    .line 400
    .line 401
    .line 402
    move-result v3

    .line 403
    const-string v4, "getType(...)"

    .line 404
    .line 405
    if-nez v3, :cond_19

    .line 406
    .line 407
    invoke-interface {v1}, LL8/a;->h0()LL8/c0;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    if-eqz v3, :cond_14

    .line 412
    .line 413
    invoke-interface {v3}, LL8/s0;->getType()LC9/S;

    .line 414
    .line 415
    .line 416
    move-result-object v3

    .line 417
    if-eqz v3, :cond_14

    .line 418
    .line 419
    invoke-direct {v0, v3}, Lc9/m0;->f(LC9/S;)Z

    .line 420
    .line 421
    .line 422
    move-result v3

    .line 423
    goto :goto_10

    .line 424
    :cond_14
    move v3, v14

    .line 425
    :goto_10
    if-nez v3, :cond_19

    .line 426
    .line 427
    invoke-interface {v1}, LL8/a;->h()Ljava/util/List;

    .line 428
    .line 429
    .line 430
    move-result-object v3

    .line 431
    invoke-static {v3, v15}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    if-eqz v3, :cond_16

    .line 435
    .line 436
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 437
    .line 438
    .line 439
    move-result v5

    .line 440
    if-eqz v5, :cond_16

    .line 441
    .line 442
    :cond_15
    move v0, v14

    .line 443
    goto :goto_11

    .line 444
    :cond_16
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 445
    .line 446
    .line 447
    move-result-object v3

    .line 448
    :cond_17
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 449
    .line 450
    .line 451
    move-result v5

    .line 452
    if-eqz v5, :cond_15

    .line 453
    .line 454
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    check-cast v5, LL8/t0;

    .line 459
    .line 460
    invoke-interface {v5}, LL8/s0;->getType()LC9/S;

    .line 461
    .line 462
    .line 463
    move-result-object v5

    .line 464
    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-direct {v0, v5}, Lc9/m0;->f(LC9/S;)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_17

    .line 472
    .line 473
    const/4 v0, 0x1

    .line 474
    :goto_11
    if-eqz v0, :cond_18

    .line 475
    .line 476
    goto :goto_12

    .line 477
    :cond_18
    move v0, v14

    .line 478
    goto :goto_13

    .line 479
    :cond_19
    :goto_12
    const/4 v0, 0x1

    .line 480
    :goto_13
    if-eqz v0, :cond_1a

    .line 481
    .line 482
    invoke-static {}, Lr9/d;->a()LL8/a$a;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    new-instance v3, LU8/n;

    .line 487
    .line 488
    invoke-direct {v3, v1}, LU8/n;-><init>(LL8/m;)V

    .line 489
    .line 490
    .line 491
    invoke-static {v0, v3}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    goto :goto_14

    .line 496
    :cond_1a
    move-object v0, v12

    .line 497
    :goto_14
    if-nez v13, :cond_20

    .line 498
    .line 499
    if-nez v2, :cond_20

    .line 500
    .line 501
    invoke-interface/range {p2 .. p2}, Ljava/util/Collection;->isEmpty()Z

    .line 502
    .line 503
    .line 504
    move-result v3

    .line 505
    if-eqz v3, :cond_1c

    .line 506
    .line 507
    :cond_1b
    move/from16 v16, v14

    .line 508
    .line 509
    goto :goto_16

    .line 510
    :cond_1c
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    :cond_1d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 515
    .line 516
    .line 517
    move-result v5

    .line 518
    if-eqz v5, :cond_1b

    .line 519
    .line 520
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v5

    .line 524
    check-cast v5, LC9/S;

    .line 525
    .line 526
    if-eqz v5, :cond_1e

    .line 527
    .line 528
    const/4 v5, 0x1

    .line 529
    goto :goto_15

    .line 530
    :cond_1e
    move v5, v14

    .line 531
    :goto_15
    if-eqz v5, :cond_1d

    .line 532
    .line 533
    const/16 v16, 0x1

    .line 534
    .line 535
    :goto_16
    if-nez v16, :cond_20

    .line 536
    .line 537
    if-eqz v0, :cond_1f

    .line 538
    .line 539
    goto :goto_18

    .line 540
    :cond_1f
    :goto_17
    return-object v1

    .line 541
    :cond_20
    :goto_18
    move-object v3, v1

    .line 542
    check-cast v3, LW8/a;

    .line 543
    .line 544
    if-nez v13, :cond_21

    .line 545
    .line 546
    invoke-interface {v1}, LL8/a;->h0()LL8/c0;

    .line 547
    .line 548
    .line 549
    move-result-object v5

    .line 550
    if-eqz v5, :cond_22

    .line 551
    .line 552
    invoke-interface {v5}, LL8/s0;->getType()LC9/S;

    .line 553
    .line 554
    .line 555
    move-result-object v12

    .line 556
    goto :goto_19

    .line 557
    :cond_21
    move-object v12, v13

    .line 558
    :cond_22
    :goto_19
    new-instance v5, Ljava/util/ArrayList;

    .line 559
    .line 560
    move-object/from16 v6, p2

    .line 561
    .line 562
    invoke-static {v6, v11}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 563
    .line 564
    .line 565
    move-result v7

    .line 566
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 567
    .line 568
    .line 569
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 570
    .line 571
    .line 572
    move-result-object v6

    .line 573
    :goto_1a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 574
    .line 575
    .line 576
    move-result v7

    .line 577
    if-eqz v7, :cond_25

    .line 578
    .line 579
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v7

    .line 583
    add-int/lit8 v8, v14, 0x1

    .line 584
    .line 585
    if-gez v14, :cond_23

    .line 586
    .line 587
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 588
    .line 589
    .line 590
    :cond_23
    check-cast v7, LC9/S;

    .line 591
    .line 592
    if-nez v7, :cond_24

    .line 593
    .line 594
    invoke-interface {v1}, LL8/a;->h()Ljava/util/List;

    .line 595
    .line 596
    .line 597
    move-result-object v7

    .line 598
    invoke-interface {v7, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v7

    .line 602
    check-cast v7, LL8/t0;

    .line 603
    .line 604
    invoke-interface {v7}, LL8/s0;->getType()LC9/S;

    .line 605
    .line 606
    .line 607
    move-result-object v7

    .line 608
    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 609
    .line 610
    .line 611
    :cond_24
    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 612
    .line 613
    .line 614
    move v14, v8

    .line 615
    goto :goto_1a

    .line 616
    :cond_25
    if-nez v2, :cond_26

    .line 617
    .line 618
    invoke-interface {v1}, LL8/a;->getReturnType()LC9/S;

    .line 619
    .line 620
    .line 621
    move-result-object v2

    .line 622
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 623
    .line 624
    .line 625
    :cond_26
    invoke-interface {v3, v12, v5, v2, v0}, LW8/a;->y(LC9/S;Ljava/util/List;LC9/S;Lkotlin/Pair;)LW8/a;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    const-string v1, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature"

    .line 630
    .line 631
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    return-object v0
.end method

.method private static final m(LL8/b;)LC9/S;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LL8/a;->getReturnType()LC9/S;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method private static final n(LL8/b;)LC9/S;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LL8/a;->h0()LL8/c0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, LL8/s0;->getType()LC9/S;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "getType(...)"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method private static final o(LL8/t0;LL8/b;)LC9/S;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LL8/a;->h()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p0}, LL8/t0;->getIndex()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LL8/t0;

    .line 19
    .line 20
    invoke-interface {p0}, LL8/s0;->getType()LC9/S;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string p1, "getType(...)"

    .line 25
    .line 26
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method private static final s(LC9/M0;)Z
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p0, LC9/c0;

    .line 7
    .line 8
    return p0
.end method

.method private final t(LL8/b;LL8/t0;LX8/k;Lc9/r0;ZLkotlin/jvm/functions/Function1;)LC9/S;
    .locals 10

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, LM8/a;->getAnnotations()LM8/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p3, v0}, LX8/c;->k(LX8/k;LM8/h;)LX8/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v5, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move-object v5, p3

    .line 17
    :goto_1
    sget-object v6, LU8/c;->c:LU8/c;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v1, p0

    .line 21
    move-object v2, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v7, p4

    .line 24
    move v8, p5

    .line 25
    move-object/from16 v9, p6

    .line 26
    .line 27
    invoke-direct/range {v1 .. v9}, Lc9/m0;->h(LL8/b;LM8/a;ZLX8/k;LU8/c;Lc9/r0;ZLkotlin/jvm/functions/Function1;)LC9/S;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method private final u(LL8/b;LX8/k;)LM8/h;
    .locals 4

    .line 1
    invoke-static {p1}, LL8/s;->a(LL8/m;)LL8/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LM8/a;->getAnnotations()LM8/h;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of v0, p0, LY8/n;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p0, LY8/n;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move-object p0, v1

    .line 21
    :goto_0
    if-eqz p0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, LY8/n;->R0()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_2
    if-eqz v1, :cond_5

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_3
    new-instance p0, Ljava/util/ArrayList;

    .line 37
    .line 38
    const/16 v0, 0xa

    .line 39
    .line 40
    invoke-static {v1, v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lb9/a;

    .line 62
    .line 63
    new-instance v2, LY8/j;

    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    invoke-direct {v2, p2, v1, v3}, LY8/j;-><init>(LX8/k;Lb9/a;Z)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    sget-object p2, LM8/h;->g:LM8/h$a;

    .line 74
    .line 75
    invoke-interface {p1}, LM8/a;->getAnnotations()LM8/h;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1, p0}, Lkotlin/collections/CollectionsKt;->A0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p2, p0}, LM8/h$a;->a(Ljava/util/List;)LM8/h;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :cond_5
    :goto_2
    invoke-interface {p1}, LM8/a;->getAnnotations()LM8/h;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method


# virtual methods
.method public final p(LX8/k;Ljava/util/Collection;)Ljava/util/Collection;
    .locals 2

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "platformSignatures"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/16 v1, 0xa

    .line 14
    .line 15
    invoke-static {p2, v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LL8/b;

    .line 37
    .line 38
    invoke-direct {p0, v1, p1}, Lc9/m0;->l(LL8/b;LX8/k;)LL8/b;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method public final q(LC9/S;LX8/k;)LC9/S;
    .locals 9

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lc9/o0;

    .line 12
    .line 13
    sget-object v5, LU8/c;->e:LU8/c;

    .line 14
    .line 15
    const/4 v6, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v4, p2

    .line 19
    invoke-direct/range {v1 .. v6}, Lc9/o0;-><init>(LM8/a;ZLX8/k;LU8/c;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const/16 v7, 0xc

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    move-object v3, p1

    .line 32
    move-object v2, v1

    .line 33
    move-object v1, p0

    .line 34
    invoke-static/range {v1 .. v8}, Lc9/m0;->k(Lc9/m0;Lc9/o0;LC9/S;Ljava/util/List;Lc9/r0;ZILjava/lang/Object;)LC9/S;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-nez p0, :cond_0

    .line 39
    .line 40
    return-object v3

    .line 41
    :cond_0
    return-object p0
.end method

.method public final r(LL8/m0;Ljava/util/List;LX8/k;)Ljava/util/List;
    .locals 11

    .line 1
    const-string v1, "typeParameter"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "bounds"

    .line 7
    .line 8
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "context"

    .line 12
    .line 13
    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    const/16 v2, 0xa

    .line 19
    .line 20
    invoke-static {p2, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    move-object v10, v2

    .line 42
    check-cast v10, LC9/S;

    .line 43
    .line 44
    sget-object v2, Lc9/k0;->a:Lc9/k0;

    .line 45
    .line 46
    invoke-static {v10, v2}, LH9/d;->e(LC9/S;Lkotlin/jvm/functions/Function1;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    move-object v5, v10

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    new-instance v2, Lc9/o0;

    .line 55
    .line 56
    sget-object v6, LU8/c;->f:LU8/c;

    .line 57
    .line 58
    const/16 v8, 0x10

    .line 59
    .line 60
    const/4 v9, 0x0

    .line 61
    const/4 v4, 0x0

    .line 62
    const/4 v7, 0x0

    .line 63
    move-object v3, p1

    .line 64
    move-object v5, p3

    .line 65
    invoke-direct/range {v2 .. v9}, Lc9/o0;-><init>(LM8/a;ZLX8/k;LU8/c;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    const/16 v9, 0xc

    .line 73
    .line 74
    move-object v5, v10

    .line 75
    const/4 v10, 0x0

    .line 76
    const/4 v7, 0x0

    .line 77
    const/4 v8, 0x0

    .line 78
    move-object v3, p0

    .line 79
    move-object v4, v2

    .line 80
    invoke-static/range {v3 .. v10}, Lc9/m0;->k(Lc9/m0;Lc9/o0;LC9/S;Ljava/util/List;Lc9/r0;ZILjava/lang/Object;)LC9/S;

    .line 81
    .line 82
    .line 83
    move-result-object v10

    .line 84
    if-nez v10, :cond_1

    .line 85
    .line 86
    :goto_1
    move-object v10, v5

    .line 87
    :cond_1
    invoke-interface {v1, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    return-object v1
.end method
