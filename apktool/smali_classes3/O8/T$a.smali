.class public final LO8/T$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO8/T;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO8/T$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(LO8/T$a;LL8/l0;)LC9/G0;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO8/T$a;->c(LL8/l0;)LC9/G0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final c(LL8/l0;)LC9/G0;
    .locals 0

    .line 1
    invoke-interface {p1}, LL8/l0;->q()LL8/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-interface {p1}, LL8/l0;->T()LC9/d0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, LC9/G0;->f(LC9/S;)LC9/G0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final b(LB9/n;LL8/l0;LL8/d;)LO8/Q;
    .locals 21

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    move-object/from16 v9, p3

    .line 4
    .line 5
    const-string v0, "storageManager"

    .line 6
    .line 7
    move-object/from16 v1, p1

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "typeAliasDescriptor"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "constructor"

    .line 18
    .line 19
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    move-object/from16 v0, p0

    .line 23
    .line 24
    invoke-direct {v0, v2}, LO8/T$a;->c(LL8/l0;)LC9/G0;

    .line 25
    .line 26
    .line 27
    move-result-object v10

    .line 28
    const/4 v11, 0x0

    .line 29
    if-nez v10, :cond_0

    .line 30
    .line 31
    return-object v11

    .line 32
    :cond_0
    invoke-interface {v9, v10}, LL8/d;->c(LC9/G0;)LL8/d;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    return-object v11

    .line 39
    :cond_1
    new-instance v12, LO8/T;

    .line 40
    .line 41
    invoke-interface {v9}, LM8/a;->getAnnotations()LM8/h;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-interface {v9}, LL8/b;->i()LL8/b$a;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    const-string v0, "getKind(...)"

    .line 50
    .line 51
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2}, LL8/p;->j()LL8/h0;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const-string v0, "getSource(...)"

    .line 59
    .line 60
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    move-object v0, v12

    .line 66
    invoke-direct/range {v0 .. v8}, LO8/T;-><init>(LB9/n;LL8/l0;LL8/d;LO8/Q;LM8/h;LL8/b$a;LL8/h0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v9}, LL8/a;->h()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v12, v0, v10}, LO8/s;->M0(LL8/z;Ljava/util/List;LC9/G0;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v17

    .line 77
    if-nez v17, :cond_2

    .line 78
    .line 79
    return-object v11

    .line 80
    :cond_2
    invoke-interface {v3}, LL8/l;->getReturnType()LC9/S;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, LC9/S;->O0()LC9/M0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0}, LC9/L;->c(LC9/S;)LC9/d0;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface/range {p2 .. p2}, LL8/h;->s()LC9/d0;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const-string v2, "getDefaultType(...)"

    .line 97
    .line 98
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v0, v1}, LC9/h0;->j(LC9/d0;LC9/d0;)LC9/d0;

    .line 102
    .line 103
    .line 104
    move-result-object v18

    .line 105
    invoke-interface {v9}, LL8/a;->b0()LL8/c0;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    invoke-interface {v0}, LL8/s0;->getType()LC9/S;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sget-object v1, LC9/N0;->e:LC9/N0;

    .line 116
    .line 117
    invoke-virtual {v10, v0, v1}, LC9/G0;->n(LC9/S;LC9/N0;)LC9/S;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    sget-object v1, LM8/h;->g:LM8/h$a;

    .line 122
    .line 123
    invoke-virtual {v1}, LM8/h$a;->b()LM8/h;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {v12, v0, v1}, Lo9/h;->i(LL8/a;LC9/S;LM8/h;)LL8/c0;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    :cond_3
    move-object v13, v11

    .line 132
    invoke-interface/range {p2 .. p2}, LL8/l0;->q()LL8/e;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    invoke-interface {v9}, LL8/a;->n0()Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const-string v2, "getContextReceiverParameters(...)"

    .line 143
    .line 144
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    new-instance v2, Ljava/util/ArrayList;

    .line 148
    .line 149
    const/16 v3, 0xa

    .line 150
    .line 151
    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    const/4 v3, 0x0

    .line 163
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    if-eqz v4, :cond_5

    .line 168
    .line 169
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    add-int/lit8 v5, v3, 0x1

    .line 174
    .line 175
    if-gez v3, :cond_4

    .line 176
    .line 177
    invoke-static {}, Lkotlin/collections/CollectionsKt;->w()V

    .line 178
    .line 179
    .line 180
    :cond_4
    check-cast v4, LL8/c0;

    .line 181
    .line 182
    invoke-interface {v4}, LL8/s0;->getType()LC9/S;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    sget-object v7, LC9/N0;->e:LC9/N0;

    .line 187
    .line 188
    invoke-virtual {v10, v6, v7}, LC9/G0;->n(LC9/S;LC9/N0;)LC9/S;

    .line 189
    .line 190
    .line 191
    move-result-object v6

    .line 192
    invoke-interface {v4}, LL8/c0;->getValue()Lw9/g;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    const-string v7, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"

    .line 197
    .line 198
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    check-cast v4, Lw9/f;

    .line 202
    .line 203
    invoke-interface {v4}, Lw9/f;->a()Lk9/f;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    sget-object v7, LM8/h;->g:LM8/h$a;

    .line 208
    .line 209
    invoke-virtual {v7}, LM8/h$a;->b()LM8/h;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    invoke-static {v0, v6, v4, v7, v3}, Lo9/h;->c(LL8/e;LC9/S;Lk9/f;LM8/h;I)LL8/c0;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move v3, v5

    .line 221
    goto :goto_0

    .line 222
    :cond_5
    :goto_1
    move-object v15, v2

    .line 223
    goto :goto_2

    .line 224
    :cond_6
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    goto :goto_1

    .line 229
    :goto_2
    invoke-interface/range {p2 .. p2}, LL8/i;->u()Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v16

    .line 233
    sget-object v19, LL8/E;->b:LL8/E;

    .line 234
    .line 235
    invoke-interface/range {p2 .. p2}, LL8/D;->getVisibility()LL8/u;

    .line 236
    .line 237
    .line 238
    move-result-object v20

    .line 239
    const/4 v14, 0x0

    .line 240
    invoke-virtual/range {v12 .. v20}, LO8/s;->P0(LL8/c0;LL8/c0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LC9/S;LL8/E;LL8/u;)LO8/s;

    .line 241
    .line 242
    .line 243
    return-object v12
.end method
