.class public final LZ8/i;
.super LC9/E0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ8/i$a;
    }
.end annotation


# static fields
.field public static final e:LZ8/i$a;

.field private static final f:LZ8/a;

.field private static final g:LZ8/a;


# instance fields
.field private final c:LZ8/g;

.field private final d:LC9/A0;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LZ8/i$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LZ8/i$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LZ8/i;->e:LZ8/i$a;

    .line 8
    .line 9
    sget-object v2, LC9/I0;->b:LC9/I0;

    .line 10
    .line 11
    const/4 v6, 0x5

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x1

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-static/range {v2 .. v7}, LZ8/b;->b(LC9/I0;ZZLL8/m0;ILjava/lang/Object;)LZ8/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LZ8/c;->c:LZ8/c;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, LZ8/a;->l(LZ8/c;)LZ8/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, LZ8/i;->f:LZ8/a;

    .line 27
    .line 28
    invoke-static/range {v2 .. v7}, LZ8/b;->b(LC9/I0;ZZLL8/m0;ILjava/lang/Object;)LZ8/a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, LZ8/c;->b:LZ8/c;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LZ8/a;->l(LZ8/c;)LZ8/a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, LZ8/i;->g:LZ8/a;

    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>(LC9/A0;)V
    .locals 3

    .line 1
    invoke-direct {p0}, LC9/E0;-><init>()V

    .line 2
    new-instance v0, LZ8/g;

    invoke-direct {v0}, LZ8/g;-><init>()V

    iput-object v0, p0, LZ8/i;->c:LZ8/g;

    if-nez p1, :cond_0

    .line 3
    new-instance p1, LC9/A0;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {p1, v0, v2, v1, v2}, LC9/A0;-><init>(LC9/F;LC9/x0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_0
    iput-object p1, p0, LZ8/i;->d:LC9/A0;

    return-void
.end method

.method public synthetic constructor <init>(LC9/A0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1}, LZ8/i;-><init>(LC9/A0;)V

    return-void
.end method

.method static synthetic i(LL8/e;LZ8/i;LC9/d0;LZ8/a;LD9/g;)LC9/d0;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LZ8/i;->k(LL8/e;LZ8/i;LC9/d0;LZ8/a;LD9/g;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final j(LC9/d0;LL8/e;LZ8/a;)Lkotlin/Pair;
    .locals 14

    .line 1
    move-object/from16 v1, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    invoke-virtual {p1}, LC9/S;->L0()LC9/v0;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, LC9/v0;->getParameters()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-static {p1, p0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-static {p1}, LI8/i;->d0(LC9/S;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, LC9/S;->J0()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, LC9/B0;

    .line 42
    .line 43
    new-instance v2, LC9/D0;

    .line 44
    .line 45
    invoke-interface {v1}, LC9/B0;->b()LC9/N0;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-interface {v1}, LC9/B0;->getType()LC9/S;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v5, "getType(...)"

    .line 54
    .line 55
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {p0, v1, v4}, LZ8/i;->l(LC9/S;LZ8/a;)LC9/S;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-direct {v2, v3, p0}, LC9/D0;-><init>(LC9/N0;LC9/S;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {p1}, LC9/S;->K0()LC9/r0;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {p1}, LC9/S;->L0()LC9/v0;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {p1}, LC9/S;->M0()Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    const/16 v9, 0x10

    .line 82
    .line 83
    const/4 v10, 0x0

    .line 84
    const/4 v8, 0x0

    .line 85
    invoke-static/range {v4 .. v10}, LC9/V;->k(LC9/r0;LC9/v0;Ljava/util/List;ZLD9/g;ILjava/lang/Object;)LC9/d0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-static {p0, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_1
    invoke-static {p1}, LC9/W;->a(LC9/S;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_2

    .line 101
    .line 102
    sget-object p0, LE9/k;->P:LE9/k;

    .line 103
    .line 104
    invoke-virtual {p1}, LC9/S;->L0()LC9/v0;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    filled-new-array {v0}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {p0, v0}, LE9/l;->d(LE9/k;[Ljava/lang/String;)LE9/i;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 121
    .line 122
    invoke-static {p0, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 127
    :cond_2
    invoke-interface {v1, p0}, LL8/e;->w(LC9/E0;)Lv9/k;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    const-string v2, "getMemberScope(...)"

    .line 132
    .line 133
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1}, LC9/S;->K0()LC9/r0;

    .line 137
    .line 138
    .line 139
    move-result-object v10

    .line 140
    invoke-interface {v1}, LL8/h;->k()LC9/v0;

    .line 141
    .line 142
    .line 143
    move-result-object v11

    .line 144
    const-string v2, "getTypeConstructor(...)"

    .line 145
    .line 146
    invoke-static {v11, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v1}, LL8/h;->k()LC9/v0;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-interface {v2}, LC9/v0;->getParameters()Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    const-string v3, "getParameters(...)"

    .line 158
    .line 159
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    new-instance v12, Ljava/util/ArrayList;

    .line 163
    .line 164
    const/16 v3, 0xa

    .line 165
    .line 166
    invoke-static {v2, v3}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    invoke-direct {v12, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    :goto_0
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_3

    .line 182
    .line 183
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    move-object v3, v2

    .line 188
    check-cast v3, LL8/m0;

    .line 189
    .line 190
    iget-object v2, p0, LZ8/i;->c:LZ8/g;

    .line 191
    .line 192
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    iget-object v5, p0, LZ8/i;->d:LC9/A0;

    .line 196
    .line 197
    const/16 v7, 0x8

    .line 198
    .line 199
    const/4 v8, 0x0

    .line 200
    const/4 v6, 0x0

    .line 201
    invoke-static/range {v2 .. v8}, LC9/F;->b(LC9/F;LL8/m0;LC9/G;LC9/A0;LC9/S;ILjava/lang/Object;)LC9/B0;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-interface {v12, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_3
    invoke-virtual {p1}, LC9/S;->M0()Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    new-instance v5, LZ8/h;

    .line 214
    .line 215
    invoke-direct {v5, v1, p0, p1, v4}, LZ8/h;-><init>(LL8/e;LZ8/i;LC9/d0;LZ8/a;)V

    .line 216
    .line 217
    .line 218
    move-object v4, v9

    .line 219
    move-object v0, v10

    .line 220
    move-object v1, v11

    .line 221
    move-object v2, v12

    .line 222
    invoke-static/range {v0 .. v5}, LC9/V;->n(LC9/r0;LC9/v0;Ljava/util/List;ZLv9/k;Lkotlin/jvm/functions/Function1;)LC9/d0;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 227
    .line 228
    invoke-static {p0, v0}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    return-object p0
.end method

.method private static final k(LL8/e;LZ8/i;LC9/d0;LZ8/a;LD9/g;)LC9/d0;
    .locals 2

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ls9/e;->n(LL8/h;)Lk9/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    invoke-virtual {p4, v0}, LD9/g;->b(Lk9/b;)LL8/e;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    if-nez p4, :cond_1

    .line 19
    .line 20
    return-object v1

    .line 21
    :cond_1
    invoke-static {p4, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_2
    invoke-direct {p1, p2, p4, p3}, LZ8/i;->j(LC9/d0;LL8/e;LZ8/a;)Lkotlin/Pair;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, LC9/d0;

    .line 37
    .line 38
    return-object p0
.end method

.method private final l(LC9/S;LZ8/a;)LC9/S;
    .locals 3

    .line 1
    invoke-virtual {p1}, LC9/S;->L0()LC9/v0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LC9/v0;->q()LL8/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, LL8/m0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, LZ8/i;->d:LC9/A0;

    .line 14
    .line 15
    check-cast v0, LL8/m0;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {p2, v1}, LZ8/a;->j(Z)LZ8/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1, v0, v1}, LC9/A0;->e(LL8/m0;LC9/G;)LC9/S;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1, p2}, LZ8/i;->l(LC9/S;LZ8/a;)LC9/S;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    instance-of p2, v0, LL8/e;

    .line 32
    .line 33
    if-eqz p2, :cond_4

    .line 34
    .line 35
    invoke-static {p1}, LC9/L;->d(LC9/S;)LC9/d0;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2}, LC9/S;->L0()LC9/v0;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-interface {p2}, LC9/v0;->q()LL8/h;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    instance-of v1, p2, LL8/e;

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    invoke-static {p1}, LC9/L;->c(LC9/S;)LC9/d0;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v0, LL8/e;

    .line 56
    .line 57
    sget-object v2, LZ8/i;->f:LZ8/a;

    .line 58
    .line 59
    invoke-direct {p0, v1, v0, v2}, LZ8/i;->j(LC9/d0;LL8/e;LZ8/a;)Lkotlin/Pair;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, LC9/d0;

    .line 68
    .line 69
    invoke-virtual {v0}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Ljava/lang/Boolean;

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-static {p1}, LC9/L;->d(LC9/S;)LC9/d0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p2, LL8/e;

    .line 84
    .line 85
    sget-object v2, LZ8/i;->g:LZ8/a;

    .line 86
    .line 87
    invoke-direct {p0, p1, p2, v2}, LZ8/i;->j(LC9/d0;LL8/e;LZ8/a;)Lkotlin/Pair;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p0}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, LC9/d0;

    .line 96
    .line 97
    invoke-virtual {p0}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Ljava/lang/Boolean;

    .line 102
    .line 103
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-nez v0, :cond_2

    .line 108
    .line 109
    if-eqz p0, :cond_1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    invoke-static {v1, p1}, LC9/V;->e(LC9/d0;LC9/d0;)LC9/M0;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_2
    :goto_0
    new-instance p0, LZ8/k;

    .line 118
    .line 119
    invoke-direct {p0, v1, p1}, LZ8/k;-><init>(LC9/d0;LC9/d0;)V

    .line 120
    .line 121
    .line 122
    return-object p0

    .line 123
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string p1, "For some reason declaration for upper bound is not a class but \""

    .line 129
    .line 130
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p1, "\" while for lower it\'s \""

    .line 137
    .line 138
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const/16 p1, 0x22

    .line 145
    .line 146
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p1

    .line 163
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 164
    .line 165
    new-instance p1, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string p2, "Unexpected declaration kind: "

    .line 171
    .line 172
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw p0
.end method

.method static synthetic m(LZ8/i;LC9/S;LZ8/a;ILjava/lang/Object;)LC9/S;
    .locals 9

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance v0, LZ8/a;

    .line 6
    .line 7
    sget-object v1, LC9/I0;->b:LC9/I0;

    .line 8
    .line 9
    const/16 v7, 0x3e

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    invoke-direct/range {v0 .. v8}, LZ8/a;-><init>(LC9/I0;LZ8/c;ZZLjava/util/Set;LC9/d0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    .line 19
    .line 20
    move-object p2, v0

    .line 21
    :cond_0
    invoke-direct {p0, p1, p2}, LZ8/i;->l(LC9/S;LZ8/a;)LC9/S;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method


# virtual methods
.method public bridge synthetic e(LC9/S;)LC9/B0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ8/i;->n(LC9/S;)LC9/D0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public f()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public n(LC9/S;)LC9/D0;
    .locals 3

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/D0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-static {p0, p1, v1, v2, v1}, LZ8/i;->m(LZ8/i;LC9/S;LZ8/a;ILjava/lang/Object;)LC9/S;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LC9/D0;-><init>(LC9/S;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
