.class public final LU8/q;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lo9/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU8/q$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic c(LL8/t0;)LC9/S;
    .locals 0

    .line 1
    invoke-static {p0}, LU8/q;->d(LL8/t0;)LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(LL8/t0;)LC9/S;
    .locals 0

    .line 1
    invoke-interface {p0}, LL8/s0;->getType()LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a()Lo9/j$a;
    .locals 0

    .line 1
    sget-object p0, Lo9/j$a;->b:Lo9/j$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(LL8/a;LL8/a;LL8/e;)Lo9/j$b;
    .locals 3

    .line 1
    const-string p0, "superDescriptor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "subDescriptor"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of p0, p2, LW8/e;

    .line 12
    .line 13
    if-eqz p0, :cond_9

    .line 14
    .line 15
    move-object p0, p2

    .line 16
    check-cast p0, LW8/e;

    .line 17
    .line 18
    invoke-virtual {p0}, LO8/s;->getTypeParameters()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    const-string v0, "getTypeParameters(...)"

    .line 23
    .line 24
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    if-nez p3, :cond_0

    .line 32
    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :cond_0
    invoke-static {p1, p2}, Lo9/o;->w(LL8/a;LL8/a;)Lo9/o$i;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    const/4 v1, 0x0

    .line 40
    if-eqz p3, :cond_1

    .line 41
    .line 42
    invoke-virtual {p3}, Lo9/o$i;->c()Lo9/o$i$a;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object p3, v1

    .line 48
    :goto_0
    if-eqz p3, :cond_2

    .line 49
    .line 50
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_2
    invoke-virtual {p0}, LO8/s;->h()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    const-string v2, "getValueParameters(...)"

    .line 58
    .line 59
    invoke-static {p3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p3}, Lkotlin/collections/CollectionsKt;->X(Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    sget-object v2, LU8/p;->a:LU8/p;

    .line 67
    .line 68
    invoke-static {p3, v2}, Lkotlin/sequences/j;->I(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-virtual {p0}, LO8/s;->getReturnType()LC9/S;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-static {p3, v2}, Lkotlin/sequences/j;->L(Lkotlin/sequences/Sequence;Ljava/lang/Object;)Lkotlin/sequences/Sequence;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    invoke-virtual {p0}, LO8/s;->h0()LL8/c0;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-eqz p0, :cond_3

    .line 88
    .line 89
    invoke-interface {p0}, LL8/s0;->getType()LC9/S;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    move-object p0, v1

    .line 95
    :goto_1
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->q(Ljava/lang/Object;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-static {p3, p0}, Lkotlin/sequences/j;->K(Lkotlin/sequences/Sequence;Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-interface {p0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 108
    .line 109
    .line 110
    move-result p3

    .line 111
    if-eqz p3, :cond_5

    .line 112
    .line 113
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p3

    .line 117
    check-cast p3, LC9/S;

    .line 118
    .line 119
    invoke-virtual {p3}, LC9/S;->J0()Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-nez v2, :cond_4

    .line 128
    .line 129
    invoke-virtual {p3}, LC9/S;->O0()LC9/M0;

    .line 130
    .line 131
    .line 132
    move-result-object p3

    .line 133
    instance-of p3, p3, LZ8/k;

    .line 134
    .line 135
    if-nez p3, :cond_4

    .line 136
    .line 137
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_5
    new-instance p0, LZ8/i;

    .line 141
    .line 142
    const/4 p3, 0x1

    .line 143
    invoke-direct {p0, v1, p3, v1}, LZ8/i;-><init>(LC9/A0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, LC9/E0;->c()LC9/G0;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-interface {p1, p0}, LL8/j0;->c(LC9/G0;)LL8/n;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    check-cast p0, LL8/a;

    .line 155
    .line 156
    if-nez p0, :cond_6

    .line 157
    .line 158
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 159
    .line 160
    return-object p0

    .line 161
    :cond_6
    instance-of p1, p0, LL8/g0;

    .line 162
    .line 163
    if-eqz p1, :cond_7

    .line 164
    .line 165
    move-object p1, p0

    .line 166
    check-cast p1, LL8/g0;

    .line 167
    .line 168
    invoke-interface {p1}, LL8/a;->getTypeParameters()Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-nez v0, :cond_7

    .line 180
    .line 181
    invoke-interface {p1}, LL8/g0;->t()LL8/z$a;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-interface {p0, p1}, LL8/z$a;->m(Ljava/util/List;)LL8/z$a;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    invoke-interface {p0}, LL8/z$a;->build()LL8/z;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :cond_7
    sget-object p1, Lo9/o;->f:Lo9/o;

    .line 201
    .line 202
    const/4 v0, 0x0

    .line 203
    invoke-virtual {p1, p0, p2, v0}, Lo9/o;->F(LL8/a;LL8/a;Z)Lo9/o$i;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    invoke-virtual {p0}, Lo9/o$i;->c()Lo9/o$i$a;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    const-string p1, "getResult(...)"

    .line 212
    .line 213
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    sget-object p1, LU8/q$a;->a:[I

    .line 217
    .line 218
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    aget p0, p1, p0

    .line 223
    .line 224
    if-ne p0, p3, :cond_8

    .line 225
    .line 226
    sget-object p0, Lo9/j$b;->a:Lo9/j$b;

    .line 227
    .line 228
    return-object p0

    .line 229
    :cond_8
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 230
    .line 231
    return-object p0

    .line 232
    :cond_9
    :goto_2
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 233
    .line 234
    return-object p0
.end method
