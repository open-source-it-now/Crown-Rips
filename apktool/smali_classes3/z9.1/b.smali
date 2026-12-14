.class public final Lz9/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LI8/b;


# instance fields
.field private final b:Lz9/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lz9/d;

    .line 5
    .line 6
    invoke-direct {v0}, Lz9/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lz9/b;->b:Lz9/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(LB9/n;LL8/H;Ljava/lang/Iterable;LN8/c;LN8/a;Z)LL8/O;
    .locals 10

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "builtInsModule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "classDescriptorFactories"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "platformDependentDeclarationFilter"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "additionalClassPartsProvider"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v4, LI8/o;->J:Ljava/util/Set;

    .line 27
    .line 28
    new-instance v9, Lz9/b$a;

    .line 29
    .line 30
    iget-object v0, p0, Lz9/b;->b:Lz9/d;

    .line 31
    .line 32
    invoke-direct {v9, v0}, Lz9/b$a;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object v1, p0

    .line 36
    move-object v2, p1

    .line 37
    move-object v3, p2

    .line 38
    move-object v5, p3

    .line 39
    move-object v6, p4

    .line 40
    move-object v7, p5

    .line 41
    move/from16 v8, p6

    .line 42
    .line 43
    invoke-virtual/range {v1 .. v9}, Lz9/b;->b(LB9/n;LL8/H;Ljava/util/Set;Ljava/lang/Iterable;LN8/c;LN8/a;ZLkotlin/jvm/functions/Function1;)LL8/O;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public final b(LB9/n;LL8/H;Ljava/util/Set;Ljava/lang/Iterable;LN8/c;LN8/a;ZLkotlin/jvm/functions/Function1;)LL8/O;
    .locals 24

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v6, p8

    .line 6
    .line 7
    const-string v0, "storageManager"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "module"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "packageFqNames"

    .line 18
    .line 19
    move-object/from16 v3, p3

    .line 20
    .line 21
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "classDescriptorFactories"

    .line 25
    .line 26
    move-object/from16 v11, p4

    .line 27
    .line 28
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "platformDependentDeclarationFilter"

    .line 32
    .line 33
    move-object/from16 v15, p5

    .line 34
    .line 35
    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "additionalClassPartsProvider"

    .line 39
    .line 40
    move-object/from16 v14, p6

    .line 41
    .line 42
    invoke-static {v14, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "loadResource"

    .line 46
    .line 47
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v7, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    :cond_0
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lk9/c;

    .line 70
    .line 71
    sget-object v3, Lz9/a;->r:Lz9/a;

    .line 72
    .line 73
    invoke-virtual {v3, v0}, Lz9/a;->r(Lk9/c;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v6, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    move-object v4, v3

    .line 82
    check-cast v4, Ljava/io/InputStream;

    .line 83
    .line 84
    if-eqz v4, :cond_1

    .line 85
    .line 86
    move-object v1, v0

    .line 87
    sget-object v0, Lz9/c;->u:Lz9/c$a;

    .line 88
    .line 89
    move/from16 v5, p7

    .line 90
    .line 91
    move-object v3, v2

    .line 92
    move-object/from16 v2, p1

    .line 93
    .line 94
    invoke-virtual/range {v0 .. v5}, Lz9/c$a;->a(Lk9/c;LB9/n;LL8/H;Ljava/io/InputStream;Z)Lz9/c;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    move-object v1, v2

    .line 99
    move-object v2, v3

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    const/4 v0, 0x0

    .line 102
    :goto_1
    if-eqz v0, :cond_0

    .line 103
    .line 104
    invoke-interface {v7, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    new-instance v6, LL8/S;

    .line 109
    .line 110
    invoke-direct {v6, v7}, LL8/S;-><init>(Ljava/util/Collection;)V

    .line 111
    .line 112
    .line 113
    new-instance v12, LL8/M;

    .line 114
    .line 115
    invoke-direct {v12, v1, v2}, LL8/M;-><init>(LB9/n;LL8/H;)V

    .line 116
    .line 117
    .line 118
    new-instance v0, Ly9/n;

    .line 119
    .line 120
    sget-object v3, Ly9/o$a;->a:Ly9/o$a;

    .line 121
    .line 122
    new-instance v4, Ly9/q;

    .line 123
    .line 124
    invoke-direct {v4, v6}, Ly9/q;-><init>(LL8/O;)V

    .line 125
    .line 126
    .line 127
    new-instance v5, Ly9/f;

    .line 128
    .line 129
    sget-object v8, Lz9/a;->r:Lz9/a;

    .line 130
    .line 131
    invoke-direct {v5, v2, v12, v8}, Ly9/f;-><init>(LL8/H;LL8/M;Lx9/a;)V

    .line 132
    .line 133
    .line 134
    move-object v9, v7

    .line 135
    sget-object v7, Ly9/B$a;->a:Ly9/B$a;

    .line 136
    .line 137
    move-object v10, v8

    .line 138
    sget-object v8, Ly9/w;->a:Ly9/w;

    .line 139
    .line 140
    const-string v13, "DO_NOTHING"

    .line 141
    .line 142
    invoke-static {v8, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    move-object v13, v9

    .line 146
    sget-object v9, LT8/c$a;->a:LT8/c$a;

    .line 147
    .line 148
    move-object/from16 v16, v10

    .line 149
    .line 150
    sget-object v10, Ly9/x$a;->a:Ly9/x$a;

    .line 151
    .line 152
    sget-object v17, Ly9/m;->a:Ly9/m$a;

    .line 153
    .line 154
    invoke-virtual/range {v17 .. v17}, Ly9/m$a;->a()Ly9/m;

    .line 155
    .line 156
    .line 157
    move-result-object v17

    .line 158
    invoke-virtual/range {v16 .. v16}, Lx9/a;->e()Lm9/g;

    .line 159
    .line 160
    .line 161
    move-result-object v16

    .line 162
    move-object/from16 p0, v0

    .line 163
    .line 164
    new-instance v0, Lu9/b;

    .line 165
    .line 166
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-direct {v0, v1, v2}, Lu9/b;-><init>(LB9/n;Ljava/lang/Iterable;)V

    .line 171
    .line 172
    .line 173
    const/high16 v21, 0xd0000

    .line 174
    .line 175
    const/16 v22, 0x0

    .line 176
    .line 177
    move-object v2, v13

    .line 178
    move-object/from16 v13, v17

    .line 179
    .line 180
    const/16 v17, 0x0

    .line 181
    .line 182
    const/16 v19, 0x0

    .line 183
    .line 184
    const/16 v20, 0x0

    .line 185
    .line 186
    move-object/from16 v18, v0

    .line 187
    .line 188
    move-object/from16 v23, v2

    .line 189
    .line 190
    move-object/from16 v0, p0

    .line 191
    .line 192
    move-object/from16 v2, p2

    .line 193
    .line 194
    invoke-direct/range {v0 .. v22}, Ly9/n;-><init>(LB9/n;LL8/H;Ly9/o;Ly9/j;Ly9/e;LL8/O;Ly9/B;Ly9/w;LT8/c;Ly9/x;Ljava/lang/Iterable;LL8/M;Ly9/m;LN8/a;LN8/c;Lm9/g;LD9/p;Lu9/a;Ljava/util/List;Ly9/v;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 195
    .line 196
    .line 197
    invoke-interface/range {v23 .. v23}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-eqz v2, :cond_3

    .line 206
    .line 207
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    check-cast v2, Lz9/c;

    .line 212
    .line 213
    invoke-virtual {v2, v0}, Ly9/u;->J0(Ly9/n;)V

    .line 214
    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_3
    return-object v6
.end method
