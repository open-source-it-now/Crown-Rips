.class public Lg2/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Li2/c;


# instance fields
.field private final a:Landroid/graphics/drawable/Drawable;

.field private final b:Landroid/content/res/Resources;

.field private c:Lg2/d;

.field private final d:Lg2/c;

.field private final e:Lf2/f;

.field private final f:Lf2/g;


# direct methods
.method constructor <init>(Lg2/b;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lg2/a;->a:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    invoke-static {}, LY2/b;->d()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const-string v2, "GenericDraweeHierarchy()"

    .line 19
    .line 20
    invoke-static {v2}, LY2/b;->a(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lg2/b;->o()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, p0, Lg2/a;->b:Landroid/content/res/Resources;

    .line 28
    .line 29
    invoke-virtual {p1}, Lg2/b;->r()Lg2/d;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iput-object v2, p0, Lg2/a;->c:Lg2/d;

    .line 34
    .line 35
    new-instance v2, Lf2/g;

    .line 36
    .line 37
    invoke-direct {v2, v0}, Lf2/g;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 38
    .line 39
    .line 40
    iput-object v2, p0, Lg2/a;->f:Lf2/g;

    .line 41
    .line 42
    invoke-virtual {p1}, Lg2/b;->i()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/4 v3, 0x1

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {p1}, Lg2/b;->i()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move v0, v3

    .line 59
    :goto_0
    if-nez v0, :cond_2

    .line 60
    .line 61
    move v0, v3

    .line 62
    :cond_2
    invoke-virtual {p1}, Lg2/b;->l()Landroid/graphics/drawable/Drawable;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    if-eqz v4, :cond_3

    .line 67
    .line 68
    move v4, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move v4, v1

    .line 71
    :goto_1
    add-int/2addr v0, v4

    .line 72
    add-int/lit8 v4, v0, 0x6

    .line 73
    .line 74
    new-array v4, v4, [Landroid/graphics/drawable/Drawable;

    .line 75
    .line 76
    invoke-virtual {p1}, Lg2/b;->e()Landroid/graphics/drawable/Drawable;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    const/4 v6, 0x0

    .line 81
    invoke-direct {p0, v5, v6}, Lg2/a;->h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    aput-object v5, v4, v1

    .line 86
    .line 87
    invoke-virtual {p1}, Lg2/b;->j()Landroid/graphics/drawable/Drawable;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {p1}, Lg2/b;->k()Lf2/q;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    invoke-direct {p0, v5, v7}, Lg2/a;->h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    aput-object v5, v4, v3

    .line 100
    .line 101
    invoke-virtual {p1}, Lg2/b;->d()Lf2/q;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-virtual {p1}, Lg2/b;->c()Landroid/graphics/PointF;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-virtual {p1}, Lg2/b;->b()Landroid/graphics/ColorFilter;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    invoke-direct {p0, v2, v5, v7, v8}, Lg2/a;->g(Landroid/graphics/drawable/Drawable;Lf2/q;Landroid/graphics/PointF;Landroid/graphics/ColorFilter;)Landroid/graphics/drawable/Drawable;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    const/4 v5, 0x2

    .line 118
    aput-object v2, v4, v5

    .line 119
    .line 120
    invoke-virtual {p1}, Lg2/b;->m()Landroid/graphics/drawable/Drawable;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {p1}, Lg2/b;->n()Lf2/q;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    invoke-direct {p0, v2, v7}, Lg2/a;->h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    const/4 v7, 0x3

    .line 133
    aput-object v2, v4, v7

    .line 134
    .line 135
    invoke-virtual {p1}, Lg2/b;->p()Landroid/graphics/drawable/Drawable;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {p1}, Lg2/b;->q()Lf2/q;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    invoke-direct {p0, v2, v7}, Lg2/a;->h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    const/4 v7, 0x4

    .line 148
    aput-object v2, v4, v7

    .line 149
    .line 150
    invoke-virtual {p1}, Lg2/b;->g()Landroid/graphics/drawable/Drawable;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {p1}, Lg2/b;->h()Lf2/q;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    invoke-direct {p0, v2, v7}, Lg2/a;->h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    const/4 v7, 0x5

    .line 163
    aput-object v2, v4, v7

    .line 164
    .line 165
    if-lez v0, :cond_5

    .line 166
    .line 167
    invoke-virtual {p1}, Lg2/b;->i()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    if-eqz v0, :cond_4

    .line 172
    .line 173
    invoke-virtual {p1}, Lg2/b;->i()Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    move v3, v1

    .line 182
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    if-eqz v2, :cond_4

    .line 187
    .line 188
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Landroid/graphics/drawable/Drawable;

    .line 193
    .line 194
    add-int/lit8 v7, v3, 0x1

    .line 195
    .line 196
    add-int/lit8 v3, v3, 0x6

    .line 197
    .line 198
    invoke-direct {p0, v2, v6}, Lg2/a;->h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    aput-object v2, v4, v3

    .line 203
    .line 204
    move v3, v7

    .line 205
    goto :goto_2

    .line 206
    :cond_4
    invoke-virtual {p1}, Lg2/b;->l()Landroid/graphics/drawable/Drawable;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-eqz v0, :cond_5

    .line 211
    .line 212
    add-int/lit8 v3, v3, 0x6

    .line 213
    .line 214
    invoke-virtual {p1}, Lg2/b;->l()Landroid/graphics/drawable/Drawable;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-direct {p0, v0, v6}, Lg2/a;->h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    aput-object v0, v4, v3

    .line 223
    .line 224
    :cond_5
    new-instance v0, Lf2/f;

    .line 225
    .line 226
    invoke-direct {v0, v4, v1, v5}, Lf2/f;-><init>([Landroid/graphics/drawable/Drawable;ZI)V

    .line 227
    .line 228
    .line 229
    iput-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 230
    .line 231
    invoke-virtual {p1}, Lg2/b;->f()I

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    invoke-virtual {v0, p1}, Lf2/f;->u(I)V

    .line 236
    .line 237
    .line 238
    iget-object p1, p0, Lg2/a;->c:Lg2/d;

    .line 239
    .line 240
    invoke-static {v0, p1}, Lg2/e;->e(Landroid/graphics/drawable/Drawable;Lg2/d;)Landroid/graphics/drawable/Drawable;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    new-instance v0, Lg2/c;

    .line 245
    .line 246
    invoke-direct {v0, p1}, Lg2/c;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 247
    .line 248
    .line 249
    iput-object v0, p0, Lg2/a;->d:Lg2/c;

    .line 250
    .line 251
    invoke-virtual {v0}, Lf2/g;->mutate()Landroid/graphics/drawable/Drawable;

    .line 252
    .line 253
    .line 254
    invoke-direct {p0}, Lg2/a;->s()V

    .line 255
    .line 256
    .line 257
    invoke-static {}, LY2/b;->d()Z

    .line 258
    .line 259
    .line 260
    move-result p0

    .line 261
    if-eqz p0, :cond_6

    .line 262
    .line 263
    invoke-static {}, LY2/b;->b()V

    .line 264
    .line 265
    .line 266
    :cond_6
    return-void
.end method

.method private g(Landroid/graphics/drawable/Drawable;Lf2/q;Landroid/graphics/PointF;Landroid/graphics/ColorFilter;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    invoke-virtual {p1, p4}, Landroid/graphics/drawable/Drawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2, p3}, Lg2/e;->g(Landroid/graphics/drawable/Drawable;Lf2/q;Landroid/graphics/PointF;)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method private h(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/a;->c:Lg2/d;

    .line 2
    .line 3
    iget-object p0, p0, Lg2/a;->b:Landroid/content/res/Resources;

    .line 4
    .line 5
    invoke-static {p1, v0, p0}, Lg2/e;->d(Landroid/graphics/drawable/Drawable;Lg2/d;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0, p2}, Lg2/e;->f(Landroid/graphics/drawable/Drawable;Lf2/q;)Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private i(I)V
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lf2/f;->l(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private j()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lg2/a;->k(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-direct {p0, v0}, Lg2/a;->k(I)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    invoke-direct {p0, v0}, Lg2/a;->k(I)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x4

    .line 14
    invoke-direct {p0, v0}, Lg2/a;->k(I)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    invoke-direct {p0, v0}, Lg2/a;->k(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private k(I)V
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lf2/f;->m(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private n(I)Lf2/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/a;->c(I)Lf2/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lf2/c;->s()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Lf2/c;->s()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    instance-of p1, p1, Lf2/o;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Lf2/c;->s()Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lf2/o;

    .line 23
    .line 24
    :cond_0
    return-object p0
.end method

.method private p(I)Lf2/o;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lg2/a;->n(I)Lf2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p1, p0, Lf2/o;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p0, Lf2/o;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p1, Lf2/q;->a:Lf2/q;

    .line 13
    .line 14
    invoke-static {p0, p1}, Lg2/e;->k(Lf2/c;Lf2/q;)Lf2/o;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private q(I)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lg2/a;->n(I)Lf2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p0, p0, Lf2/o;

    .line 6
    .line 7
    return p0
.end method

.method private r()V
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/a;->f:Lf2/g;

    .line 2
    .line 3
    iget-object p0, p0, Lg2/a;->a:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lf2/g;->l(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private s()V
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lf2/f;->h()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 9
    .line 10
    invoke-virtual {v0}, Lf2/f;->k()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lg2/a;->j()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-direct {p0, v0}, Lg2/a;->i(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 21
    .line 22
    invoke-virtual {v0}, Lf2/f;->o()V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 26
    .line 27
    invoke-virtual {p0}, Lf2/f;->j()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method private u(ILandroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-virtual {p0, p1, p2}, Lf2/a;->f(ILandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lg2/a;->c:Lg2/d;

    .line 11
    .line 12
    iget-object v1, p0, Lg2/a;->b:Landroid/content/res/Resources;

    .line 13
    .line 14
    invoke-static {p2, v0, v1}, Lg2/e;->d(Landroid/graphics/drawable/Drawable;Lg2/d;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-direct {p0, p1}, Lg2/a;->n(I)Lf2/c;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0, p2}, Lf2/c;->l(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private x(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Lf2/a;->b(I)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const v2, 0x3f7fbe77    # 0.999f

    .line 12
    .line 13
    .line 14
    cmpl-float v2, p1, v2

    .line 15
    .line 16
    if-ltz v2, :cond_2

    .line 17
    .line 18
    instance-of v2, v0, Landroid/graphics/drawable/Animatable;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    move-object v2, v0

    .line 23
    check-cast v2, Landroid/graphics/drawable/Animatable;

    .line 24
    .line 25
    invoke-interface {v2}, Landroid/graphics/drawable/Animatable;->stop()V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-direct {p0, v1}, Lg2/a;->k(I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    instance-of v2, v0, Landroid/graphics/drawable/Animatable;

    .line 33
    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    move-object v2, v0

    .line 37
    check-cast v2, Landroid/graphics/drawable/Animatable;

    .line 38
    .line 39
    invoke-interface {v2}, Landroid/graphics/drawable/Animatable;->start()V

    .line 40
    .line 41
    .line 42
    :cond_3
    invoke-direct {p0, v1}, Lg2/a;->i(I)V

    .line 43
    .line 44
    .line 45
    :goto_0
    const p0, 0x461c4000    # 10000.0f

    .line 46
    .line 47
    .line 48
    mul-float/2addr p1, p0

    .line 49
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 54
    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/a;->d:Lg2/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/c;->x(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lg2/a;->e:Lf2/f;

    .line 2
    .line 3
    invoke-virtual {p1}, Lf2/f;->h()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lg2/a;->j()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lg2/a;->e:Lf2/f;

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-virtual {p1, v0}, Lf2/a;->b(I)Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-direct {p0, v0}, Lg2/a;->i(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x1

    .line 23
    invoke-direct {p0, p1}, Lg2/a;->i(I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 27
    .line 28
    invoke-virtual {p0}, Lf2/f;->j()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public c(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lg2/a;->e:Lf2/f;

    .line 2
    .line 3
    invoke-virtual {p1}, Lf2/f;->h()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lg2/a;->j()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lg2/a;->e:Lf2/f;

    .line 10
    .line 11
    const/4 v0, 0x5

    .line 12
    invoke-virtual {p1, v0}, Lf2/a;->b(I)Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-direct {p0, v0}, Lg2/a;->i(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x1

    .line 23
    invoke-direct {p0, p1}, Lg2/a;->i(I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 27
    .line 28
    invoke-virtual {p0}, Lf2/f;->j()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public d(FZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Lf2/a;->b(I)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 12
    .line 13
    invoke-virtual {v0}, Lf2/f;->h()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1}, Lg2/a;->x(F)V

    .line 17
    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lg2/a;->e:Lf2/f;

    .line 22
    .line 23
    invoke-virtual {p1}, Lf2/f;->o()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 27
    .line 28
    invoke-virtual {p0}, Lf2/f;->j()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public e()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/a;->d:Lg2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Landroid/graphics/drawable/Drawable;FZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lg2/a;->c:Lg2/d;

    .line 2
    .line 3
    iget-object v1, p0, Lg2/a;->b:Landroid/content/res/Resources;

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lg2/e;->d(Landroid/graphics/drawable/Drawable;Lg2/d;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lg2/a;->f:Lf2/g;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lf2/g;->l(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lg2/a;->e:Lf2/f;

    .line 18
    .line 19
    invoke-virtual {p1}, Lf2/f;->h()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lg2/a;->j()V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    invoke-direct {p0, p1}, Lg2/a;->i(I)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p2}, Lg2/a;->x(F)V

    .line 30
    .line 31
    .line 32
    if-eqz p3, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lg2/a;->e:Lf2/f;

    .line 35
    .line 36
    invoke-virtual {p1}, Lf2/f;->o()V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 40
    .line 41
    invoke-virtual {p0}, Lf2/f;->j()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public getBounds()Landroid/graphics/Rect;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/a;->d:Lg2/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public l()Landroid/graphics/PointF;
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lg2/a;->q(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-direct {p0, v0}, Lg2/a;->p(I)Lf2/o;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lf2/o;->z()Landroid/graphics/PointF;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public m()Lf2/q;
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lg2/a;->q(I)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-direct {p0, v0}, Lg2/a;->p(I)Lf2/o;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lf2/o;->A()Lf2/q;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public o()Lg2/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/a;->c:Lg2/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public reset()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg2/a;->r()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lg2/a;->s()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public t(Lf2/q;)V
    .locals 1

    .line 1
    invoke-static {p1}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    invoke-direct {p0, v0}, Lg2/a;->p(I)Lf2/o;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lf2/o;->C(Lf2/q;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public v(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/a;->e:Lf2/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/f;->u(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w(Landroid/graphics/drawable/Drawable;Lf2/q;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, p1}, Lg2/a;->u(ILandroid/graphics/drawable/Drawable;)V

    .line 3
    .line 4
    .line 5
    invoke-direct {p0, v0}, Lg2/a;->p(I)Lf2/o;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p2}, Lf2/o;->C(Lf2/q;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public y(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0, p1}, Lg2/a;->u(ILandroid/graphics/drawable/Drawable;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public z(Lg2/d;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lg2/a;->c:Lg2/d;

    .line 2
    .line 3
    iget-object v0, p0, Lg2/a;->d:Lg2/c;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lg2/e;->j(Lf2/c;Lg2/d;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget-object v0, p0, Lg2/a;->e:Lf2/f;

    .line 10
    .line 11
    invoke-virtual {v0}, Lf2/a;->e()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ge p1, v0, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lg2/a;->n(I)Lf2/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lg2/a;->c:Lg2/d;

    .line 22
    .line 23
    iget-object v2, p0, Lg2/a;->b:Landroid/content/res/Resources;

    .line 24
    .line 25
    invoke-static {v0, v1, v2}, Lg2/e;->i(Lf2/c;Lg2/d;Landroid/content/res/Resources;)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method
