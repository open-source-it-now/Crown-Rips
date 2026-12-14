.class public final Lf9/j$b;
.super Lm9/i$c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf9/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private d:I

.field private e:I

.field private f:I

.field private i:I

.field private n:Lf9/r;

.field private o:I

.field private p:Ljava/util/List;

.field private q:Lf9/r;

.field private r:I

.field private s:Ljava/util/List;

.field private t:Ljava/util/List;

.field private u:Ljava/util/List;

.field private v:Lf9/u;

.field private w:Ljava/util/List;

.field private x:Lf9/f;

.field private y:Ljava/util/List;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lm9/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x6

    .line 5
    iput v0, p0, Lf9/j$b;->e:I

    .line 6
    .line 7
    iput v0, p0, Lf9/j$b;->f:I

    .line 8
    .line 9
    invoke-static {}, Lf9/r;->Y()Lf9/r;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lf9/j$b;->n:Lf9/r;

    .line 14
    .line 15
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 16
    .line 17
    iput-object v0, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {}, Lf9/r;->Y()Lf9/r;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Lf9/j$b;->q:Lf9/r;

    .line 24
    .line 25
    iput-object v0, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 26
    .line 27
    iput-object v0, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 28
    .line 29
    iput-object v0, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 30
    .line 31
    invoke-static {}, Lf9/u;->x()Lf9/u;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p0, Lf9/j$b;->v:Lf9/u;

    .line 36
    .line 37
    iput-object v0, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 38
    .line 39
    invoke-static {}, Lf9/f;->v()Lf9/f;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lf9/j$b;->x:Lf9/f;

    .line 44
    .line 45
    iput-object v0, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 46
    .line 47
    invoke-direct {p0}, Lf9/j$b;->B()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method private A()V
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x1000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lf9/j$b;->d:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lf9/j$b;->d:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private B()V
    .locals 0

    .line 1
    return-void
.end method

.method static synthetic q()Lf9/j$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/j$b;->u()Lf9/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static u()Lf9/j$b;
    .locals 1

    .line 1
    new-instance v0, Lf9/j$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lf9/j$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private v()V
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x4000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lf9/j$b;->d:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lf9/j$b;->d:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private w()V
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x200

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lf9/j$b;->d:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lf9/j$b;->d:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private x()V
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x100

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lf9/j$b;->d:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lf9/j$b;->d:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private y()V
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lf9/j$b;->d:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lf9/j$b;->d:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private z()V
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x400

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lf9/j$b;->d:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lf9/j$b;->d:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public C(Lf9/f;)Lf9/j$b;
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x2000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lf9/j$b;->x:Lf9/f;

    .line 9
    .line 10
    invoke-static {}, Lf9/f;->v()Lf9/f;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lf9/j$b;->x:Lf9/f;

    .line 17
    .line 18
    invoke-static {v0}, Lf9/f;->A(Lf9/f;)Lf9/f$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lf9/f$b;->t(Lf9/f;)Lf9/f$b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lf9/f$b;->o()Lf9/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lf9/j$b;->x:Lf9/f;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-object p1, p0, Lf9/j$b;->x:Lf9/f;

    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lf9/j$b;->d:I

    .line 36
    .line 37
    or-int/2addr p1, v1

    .line 38
    iput p1, p0, Lf9/j$b;->d:I

    .line 39
    .line 40
    return-object p0
.end method

.method public D(Lf9/j;)Lf9/j$b;
    .locals 2

    .line 1
    invoke-static {}, Lf9/j;->f0()Lf9/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lf9/j;->x0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lf9/j;->h0()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0, v0}, Lf9/j$b;->I(I)Lf9/j$b;

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p1}, Lf9/j;->z0()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Lf9/j;->j0()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0, v0}, Lf9/j$b;->K(I)Lf9/j$b;

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {p1}, Lf9/j;->y0()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1}, Lf9/j;->i0()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, v0}, Lf9/j$b;->J(I)Lf9/j$b;

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-virtual {p1}, Lf9/j;->C0()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    invoke-virtual {p1}, Lf9/j;->m0()Lf9/r;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p0, v0}, Lf9/j$b;->G(Lf9/r;)Lf9/j$b;

    .line 58
    .line 59
    .line 60
    :cond_4
    invoke-virtual {p1}, Lf9/j;->D0()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_5

    .line 65
    .line 66
    invoke-virtual {p1}, Lf9/j;->n0()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-virtual {p0, v0}, Lf9/j$b;->M(I)Lf9/j$b;

    .line 71
    .line 72
    .line 73
    :cond_5
    invoke-static {p1}, Lf9/j;->G(Lf9/j;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_7

    .line 82
    .line 83
    iget-object v0, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 84
    .line 85
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    invoke-static {p1}, Lf9/j;->G(Lf9/j;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iput-object v0, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 96
    .line 97
    iget v0, p0, Lf9/j$b;->d:I

    .line 98
    .line 99
    and-int/lit8 v0, v0, -0x21

    .line 100
    .line 101
    iput v0, p0, Lf9/j$b;->d:I

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_6
    invoke-direct {p0}, Lf9/j$b;->y()V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 108
    .line 109
    invoke-static {p1}, Lf9/j;->G(Lf9/j;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 114
    .line 115
    .line 116
    :cond_7
    :goto_0
    invoke-virtual {p1}, Lf9/j;->A0()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_8

    .line 121
    .line 122
    invoke-virtual {p1}, Lf9/j;->k0()Lf9/r;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {p0, v0}, Lf9/j$b;->F(Lf9/r;)Lf9/j$b;

    .line 127
    .line 128
    .line 129
    :cond_8
    invoke-virtual {p1}, Lf9/j;->B0()Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_9

    .line 134
    .line 135
    invoke-virtual {p1}, Lf9/j;->l0()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    invoke-virtual {p0, v0}, Lf9/j$b;->L(I)Lf9/j$b;

    .line 140
    .line 141
    .line 142
    :cond_9
    invoke-static {p1}, Lf9/j;->K(Lf9/j;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-nez v0, :cond_b

    .line 151
    .line 152
    iget-object v0, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 153
    .line 154
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_a

    .line 159
    .line 160
    invoke-static {p1}, Lf9/j;->K(Lf9/j;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iput-object v0, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 165
    .line 166
    iget v0, p0, Lf9/j$b;->d:I

    .line 167
    .line 168
    and-int/lit16 v0, v0, -0x101

    .line 169
    .line 170
    iput v0, p0, Lf9/j$b;->d:I

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_a
    invoke-direct {p0}, Lf9/j$b;->x()V

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 177
    .line 178
    invoke-static {p1}, Lf9/j;->K(Lf9/j;)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 183
    .line 184
    .line 185
    :cond_b
    :goto_1
    invoke-static {p1}, Lf9/j;->M(Lf9/j;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_d

    .line 194
    .line 195
    iget-object v0, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 196
    .line 197
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_c

    .line 202
    .line 203
    invoke-static {p1}, Lf9/j;->M(Lf9/j;)Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    iput-object v0, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 208
    .line 209
    iget v0, p0, Lf9/j$b;->d:I

    .line 210
    .line 211
    and-int/lit16 v0, v0, -0x201

    .line 212
    .line 213
    iput v0, p0, Lf9/j$b;->d:I

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_c
    invoke-direct {p0}, Lf9/j$b;->w()V

    .line 217
    .line 218
    .line 219
    iget-object v0, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 220
    .line 221
    invoke-static {p1}, Lf9/j;->M(Lf9/j;)Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 226
    .line 227
    .line 228
    :cond_d
    :goto_2
    invoke-static {p1}, Lf9/j;->O(Lf9/j;)Ljava/util/List;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-nez v0, :cond_f

    .line 237
    .line 238
    iget-object v0, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 239
    .line 240
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-eqz v0, :cond_e

    .line 245
    .line 246
    invoke-static {p1}, Lf9/j;->O(Lf9/j;)Ljava/util/List;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    iput-object v0, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 251
    .line 252
    iget v0, p0, Lf9/j$b;->d:I

    .line 253
    .line 254
    and-int/lit16 v0, v0, -0x401

    .line 255
    .line 256
    iput v0, p0, Lf9/j$b;->d:I

    .line 257
    .line 258
    goto :goto_3

    .line 259
    :cond_e
    invoke-direct {p0}, Lf9/j$b;->z()V

    .line 260
    .line 261
    .line 262
    iget-object v0, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 263
    .line 264
    invoke-static {p1}, Lf9/j;->O(Lf9/j;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_f
    :goto_3
    invoke-virtual {p1}, Lf9/j;->E0()Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_10

    .line 276
    .line 277
    invoke-virtual {p1}, Lf9/j;->r0()Lf9/u;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {p0, v0}, Lf9/j$b;->H(Lf9/u;)Lf9/j$b;

    .line 282
    .line 283
    .line 284
    :cond_10
    invoke-static {p1}, Lf9/j;->R(Lf9/j;)Ljava/util/List;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-nez v0, :cond_12

    .line 293
    .line 294
    iget-object v0, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 295
    .line 296
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_11

    .line 301
    .line 302
    invoke-static {p1}, Lf9/j;->R(Lf9/j;)Ljava/util/List;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    iput-object v0, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 307
    .line 308
    iget v0, p0, Lf9/j$b;->d:I

    .line 309
    .line 310
    and-int/lit16 v0, v0, -0x1001

    .line 311
    .line 312
    iput v0, p0, Lf9/j$b;->d:I

    .line 313
    .line 314
    goto :goto_4

    .line 315
    :cond_11
    invoke-direct {p0}, Lf9/j$b;->A()V

    .line 316
    .line 317
    .line 318
    iget-object v0, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 319
    .line 320
    invoke-static {p1}, Lf9/j;->R(Lf9/j;)Ljava/util/List;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 325
    .line 326
    .line 327
    :cond_12
    :goto_4
    invoke-virtual {p1}, Lf9/j;->w0()Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_13

    .line 332
    .line 333
    invoke-virtual {p1}, Lf9/j;->e0()Lf9/f;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {p0, v0}, Lf9/j$b;->C(Lf9/f;)Lf9/j$b;

    .line 338
    .line 339
    .line 340
    :cond_13
    invoke-static {p1}, Lf9/j;->U(Lf9/j;)Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    if-nez v0, :cond_15

    .line 349
    .line 350
    iget-object v0, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 351
    .line 352
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_14

    .line 357
    .line 358
    invoke-static {p1}, Lf9/j;->U(Lf9/j;)Ljava/util/List;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    iput-object v0, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 363
    .line 364
    iget v0, p0, Lf9/j$b;->d:I

    .line 365
    .line 366
    and-int/lit16 v0, v0, -0x4001

    .line 367
    .line 368
    iput v0, p0, Lf9/j$b;->d:I

    .line 369
    .line 370
    goto :goto_5

    .line 371
    :cond_14
    invoke-direct {p0}, Lf9/j$b;->v()V

    .line 372
    .line 373
    .line 374
    iget-object v0, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 375
    .line 376
    invoke-static {p1}, Lf9/j;->U(Lf9/j;)Ljava/util/List;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 381
    .line 382
    .line 383
    :cond_15
    :goto_5
    invoke-virtual {p0, p1}, Lm9/i$c;->p(Lm9/i$d;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {p0}, Lm9/i$b;->j()Lm9/d;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    invoke-static {p1}, Lf9/j;->X(Lf9/j;)Lm9/d;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    invoke-virtual {v0, p1}, Lm9/d;->b(Lm9/d;)Lm9/d;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    invoke-virtual {p0, p1}, Lm9/i$b;->l(Lm9/d;)Lm9/i$b;

    .line 399
    .line 400
    .line 401
    return-object p0
.end method

.method public E(Lm9/e;Lm9/g;)Lf9/j$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lf9/j;->D:Lm9/r;

    .line 3
    .line 4
    invoke-interface {v1, p1, p2}, Lm9/r;->c(Lm9/e;Lm9/g;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lf9/j;
    :try_end_0
    .catch Lm9/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lf9/j$b;->D(Lf9/j;)Lf9/j$b;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    invoke-virtual {p1}, Lm9/k;->a()Lm9/p;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lf9/j;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    move-object v0, p2

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lf9/j$b;->D(Lf9/j;)Lf9/j$b;

    .line 31
    .line 32
    .line 33
    :cond_1
    throw p1
.end method

.method public F(Lf9/r;)Lf9/j$b;
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x40

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lf9/j$b;->q:Lf9/r;

    .line 9
    .line 10
    invoke-static {}, Lf9/r;->Y()Lf9/r;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lf9/j$b;->q:Lf9/r;

    .line 17
    .line 18
    invoke-static {v0}, Lf9/r;->z0(Lf9/r;)Lf9/r$c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lf9/r$c;->z(Lf9/r;)Lf9/r$c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lf9/r$c;->s()Lf9/r;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lf9/j$b;->q:Lf9/r;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-object p1, p0, Lf9/j$b;->q:Lf9/r;

    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lf9/j$b;->d:I

    .line 36
    .line 37
    or-int/2addr p1, v1

    .line 38
    iput p1, p0, Lf9/j$b;->d:I

    .line 39
    .line 40
    return-object p0
.end method

.method public G(Lf9/r;)Lf9/j$b;
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lf9/j$b;->n:Lf9/r;

    .line 9
    .line 10
    invoke-static {}, Lf9/r;->Y()Lf9/r;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lf9/j$b;->n:Lf9/r;

    .line 17
    .line 18
    invoke-static {v0}, Lf9/r;->z0(Lf9/r;)Lf9/r$c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lf9/r$c;->z(Lf9/r;)Lf9/r$c;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lf9/r$c;->s()Lf9/r;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lf9/j$b;->n:Lf9/r;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-object p1, p0, Lf9/j$b;->n:Lf9/r;

    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lf9/j$b;->d:I

    .line 36
    .line 37
    or-int/2addr p1, v1

    .line 38
    iput p1, p0, Lf9/j$b;->d:I

    .line 39
    .line 40
    return-object p0
.end method

.method public H(Lf9/u;)Lf9/j$b;
    .locals 3

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    const/16 v1, 0x800

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lf9/j$b;->v:Lf9/u;

    .line 9
    .line 10
    invoke-static {}, Lf9/u;->x()Lf9/u;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lf9/j$b;->v:Lf9/u;

    .line 17
    .line 18
    invoke-static {v0}, Lf9/u;->F(Lf9/u;)Lf9/u$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lf9/u$b;->t(Lf9/u;)Lf9/u$b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lf9/u$b;->o()Lf9/u;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lf9/j$b;->v:Lf9/u;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-object p1, p0, Lf9/j$b;->v:Lf9/u;

    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lf9/j$b;->d:I

    .line 36
    .line 37
    or-int/2addr p1, v1

    .line 38
    iput p1, p0, Lf9/j$b;->d:I

    .line 39
    .line 40
    return-object p0
.end method

.method public I(I)Lf9/j$b;
    .locals 1

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lf9/j$b;->d:I

    .line 6
    .line 7
    iput p1, p0, Lf9/j$b;->e:I

    .line 8
    .line 9
    return-object p0
.end method

.method public J(I)Lf9/j$b;
    .locals 1

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, Lf9/j$b;->d:I

    .line 6
    .line 7
    iput p1, p0, Lf9/j$b;->i:I

    .line 8
    .line 9
    return-object p0
.end method

.method public K(I)Lf9/j$b;
    .locals 1

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lf9/j$b;->d:I

    .line 6
    .line 7
    iput p1, p0, Lf9/j$b;->f:I

    .line 8
    .line 9
    return-object p0
.end method

.method public L(I)Lf9/j$b;
    .locals 1

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    iput v0, p0, Lf9/j$b;->d:I

    .line 6
    .line 7
    iput p1, p0, Lf9/j$b;->r:I

    .line 8
    .line 9
    return-object p0
.end method

.method public M(I)Lf9/j$b;
    .locals 1

    .line 1
    iget v0, p0, Lf9/j$b;->d:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    iput v0, p0, Lf9/j$b;->d:I

    .line 6
    .line 7
    iput p1, p0, Lf9/j$b;->o:I

    .line 8
    .line 9
    return-object p0
.end method

.method public bridge synthetic build()Lm9/p;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/j$b;->r()Lf9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/j$b;->t()Lf9/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic i(Lm9/e;Lm9/g;)Lm9/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lf9/j$b;->E(Lm9/e;Lm9/g;)Lf9/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic k(Lm9/i;)Lm9/i$b;
    .locals 0

    .line 1
    check-cast p1, Lf9/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf9/j$b;->D(Lf9/j;)Lf9/j$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public r()Lf9/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lf9/j$b;->s()Lf9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lf9/j;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {p0}, Lm9/a$a;->h(Lm9/p;)Lm9/v;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    throw p0
.end method

.method public s()Lf9/j;
    .locals 5

    .line 1
    new-instance v0, Lf9/j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lf9/j;-><init>(Lm9/i$c;Lf9/a;)V

    .line 5
    .line 6
    .line 7
    iget v1, p0, Lf9/j$b;->d:I

    .line 8
    .line 9
    and-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    iget v2, p0, Lf9/j$b;->e:I

    .line 17
    .line 18
    invoke-static {v0, v2}, Lf9/j;->B(Lf9/j;I)I

    .line 19
    .line 20
    .line 21
    and-int/lit8 v2, v1, 0x2

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    if-ne v2, v4, :cond_1

    .line 25
    .line 26
    or-int/lit8 v3, v3, 0x2

    .line 27
    .line 28
    :cond_1
    iget v2, p0, Lf9/j$b;->f:I

    .line 29
    .line 30
    invoke-static {v0, v2}, Lf9/j;->C(Lf9/j;I)I

    .line 31
    .line 32
    .line 33
    and-int/lit8 v2, v1, 0x4

    .line 34
    .line 35
    const/4 v4, 0x4

    .line 36
    if-ne v2, v4, :cond_2

    .line 37
    .line 38
    or-int/lit8 v3, v3, 0x4

    .line 39
    .line 40
    :cond_2
    iget v2, p0, Lf9/j$b;->i:I

    .line 41
    .line 42
    invoke-static {v0, v2}, Lf9/j;->D(Lf9/j;I)I

    .line 43
    .line 44
    .line 45
    and-int/lit8 v2, v1, 0x8

    .line 46
    .line 47
    const/16 v4, 0x8

    .line 48
    .line 49
    if-ne v2, v4, :cond_3

    .line 50
    .line 51
    or-int/lit8 v3, v3, 0x8

    .line 52
    .line 53
    :cond_3
    iget-object v2, p0, Lf9/j$b;->n:Lf9/r;

    .line 54
    .line 55
    invoke-static {v0, v2}, Lf9/j;->E(Lf9/j;Lf9/r;)Lf9/r;

    .line 56
    .line 57
    .line 58
    and-int/lit8 v2, v1, 0x10

    .line 59
    .line 60
    const/16 v4, 0x10

    .line 61
    .line 62
    if-ne v2, v4, :cond_4

    .line 63
    .line 64
    or-int/lit8 v3, v3, 0x10

    .line 65
    .line 66
    :cond_4
    iget v2, p0, Lf9/j$b;->o:I

    .line 67
    .line 68
    invoke-static {v0, v2}, Lf9/j;->F(Lf9/j;I)I

    .line 69
    .line 70
    .line 71
    iget v2, p0, Lf9/j$b;->d:I

    .line 72
    .line 73
    const/16 v4, 0x20

    .line 74
    .line 75
    and-int/2addr v2, v4

    .line 76
    if-ne v2, v4, :cond_5

    .line 77
    .line 78
    iget-object v2, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 79
    .line 80
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    iput-object v2, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 85
    .line 86
    iget v2, p0, Lf9/j$b;->d:I

    .line 87
    .line 88
    and-int/lit8 v2, v2, -0x21

    .line 89
    .line 90
    iput v2, p0, Lf9/j$b;->d:I

    .line 91
    .line 92
    :cond_5
    iget-object v2, p0, Lf9/j$b;->p:Ljava/util/List;

    .line 93
    .line 94
    invoke-static {v0, v2}, Lf9/j;->H(Lf9/j;Ljava/util/List;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    and-int/lit8 v2, v1, 0x40

    .line 98
    .line 99
    const/16 v4, 0x40

    .line 100
    .line 101
    if-ne v2, v4, :cond_6

    .line 102
    .line 103
    or-int/lit8 v3, v3, 0x20

    .line 104
    .line 105
    :cond_6
    iget-object v2, p0, Lf9/j$b;->q:Lf9/r;

    .line 106
    .line 107
    invoke-static {v0, v2}, Lf9/j;->I(Lf9/j;Lf9/r;)Lf9/r;

    .line 108
    .line 109
    .line 110
    and-int/lit16 v2, v1, 0x80

    .line 111
    .line 112
    const/16 v4, 0x80

    .line 113
    .line 114
    if-ne v2, v4, :cond_7

    .line 115
    .line 116
    or-int/lit8 v3, v3, 0x40

    .line 117
    .line 118
    :cond_7
    iget v2, p0, Lf9/j$b;->r:I

    .line 119
    .line 120
    invoke-static {v0, v2}, Lf9/j;->J(Lf9/j;I)I

    .line 121
    .line 122
    .line 123
    iget v2, p0, Lf9/j$b;->d:I

    .line 124
    .line 125
    const/16 v4, 0x100

    .line 126
    .line 127
    and-int/2addr v2, v4

    .line 128
    if-ne v2, v4, :cond_8

    .line 129
    .line 130
    iget-object v2, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 131
    .line 132
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iput-object v2, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 137
    .line 138
    iget v2, p0, Lf9/j$b;->d:I

    .line 139
    .line 140
    and-int/lit16 v2, v2, -0x101

    .line 141
    .line 142
    iput v2, p0, Lf9/j$b;->d:I

    .line 143
    .line 144
    :cond_8
    iget-object v2, p0, Lf9/j$b;->s:Ljava/util/List;

    .line 145
    .line 146
    invoke-static {v0, v2}, Lf9/j;->L(Lf9/j;Ljava/util/List;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    iget v2, p0, Lf9/j$b;->d:I

    .line 150
    .line 151
    const/16 v4, 0x200

    .line 152
    .line 153
    and-int/2addr v2, v4

    .line 154
    if-ne v2, v4, :cond_9

    .line 155
    .line 156
    iget-object v2, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 157
    .line 158
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iput-object v2, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 163
    .line 164
    iget v2, p0, Lf9/j$b;->d:I

    .line 165
    .line 166
    and-int/lit16 v2, v2, -0x201

    .line 167
    .line 168
    iput v2, p0, Lf9/j$b;->d:I

    .line 169
    .line 170
    :cond_9
    iget-object v2, p0, Lf9/j$b;->t:Ljava/util/List;

    .line 171
    .line 172
    invoke-static {v0, v2}, Lf9/j;->N(Lf9/j;Ljava/util/List;)Ljava/util/List;

    .line 173
    .line 174
    .line 175
    iget v2, p0, Lf9/j$b;->d:I

    .line 176
    .line 177
    const/16 v4, 0x400

    .line 178
    .line 179
    and-int/2addr v2, v4

    .line 180
    if-ne v2, v4, :cond_a

    .line 181
    .line 182
    iget-object v2, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 183
    .line 184
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    iput-object v2, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 189
    .line 190
    iget v2, p0, Lf9/j$b;->d:I

    .line 191
    .line 192
    and-int/lit16 v2, v2, -0x401

    .line 193
    .line 194
    iput v2, p0, Lf9/j$b;->d:I

    .line 195
    .line 196
    :cond_a
    iget-object v2, p0, Lf9/j$b;->u:Ljava/util/List;

    .line 197
    .line 198
    invoke-static {v0, v2}, Lf9/j;->P(Lf9/j;Ljava/util/List;)Ljava/util/List;

    .line 199
    .line 200
    .line 201
    and-int/lit16 v2, v1, 0x800

    .line 202
    .line 203
    const/16 v4, 0x800

    .line 204
    .line 205
    if-ne v2, v4, :cond_b

    .line 206
    .line 207
    or-int/lit16 v3, v3, 0x80

    .line 208
    .line 209
    :cond_b
    iget-object v2, p0, Lf9/j$b;->v:Lf9/u;

    .line 210
    .line 211
    invoke-static {v0, v2}, Lf9/j;->Q(Lf9/j;Lf9/u;)Lf9/u;

    .line 212
    .line 213
    .line 214
    iget v2, p0, Lf9/j$b;->d:I

    .line 215
    .line 216
    const/16 v4, 0x1000

    .line 217
    .line 218
    and-int/2addr v2, v4

    .line 219
    if-ne v2, v4, :cond_c

    .line 220
    .line 221
    iget-object v2, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 222
    .line 223
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    iput-object v2, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 228
    .line 229
    iget v2, p0, Lf9/j$b;->d:I

    .line 230
    .line 231
    and-int/lit16 v2, v2, -0x1001

    .line 232
    .line 233
    iput v2, p0, Lf9/j$b;->d:I

    .line 234
    .line 235
    :cond_c
    iget-object v2, p0, Lf9/j$b;->w:Ljava/util/List;

    .line 236
    .line 237
    invoke-static {v0, v2}, Lf9/j;->S(Lf9/j;Ljava/util/List;)Ljava/util/List;

    .line 238
    .line 239
    .line 240
    const/16 v2, 0x2000

    .line 241
    .line 242
    and-int/2addr v1, v2

    .line 243
    if-ne v1, v2, :cond_d

    .line 244
    .line 245
    or-int/lit16 v3, v3, 0x100

    .line 246
    .line 247
    :cond_d
    iget-object v1, p0, Lf9/j$b;->x:Lf9/f;

    .line 248
    .line 249
    invoke-static {v0, v1}, Lf9/j;->T(Lf9/j;Lf9/f;)Lf9/f;

    .line 250
    .line 251
    .line 252
    iget v1, p0, Lf9/j$b;->d:I

    .line 253
    .line 254
    const/16 v2, 0x4000

    .line 255
    .line 256
    and-int/2addr v1, v2

    .line 257
    if-ne v1, v2, :cond_e

    .line 258
    .line 259
    iget-object v1, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 260
    .line 261
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    iput-object v1, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 266
    .line 267
    iget v1, p0, Lf9/j$b;->d:I

    .line 268
    .line 269
    and-int/lit16 v1, v1, -0x4001

    .line 270
    .line 271
    iput v1, p0, Lf9/j$b;->d:I

    .line 272
    .line 273
    :cond_e
    iget-object p0, p0, Lf9/j$b;->y:Ljava/util/List;

    .line 274
    .line 275
    invoke-static {v0, p0}, Lf9/j;->V(Lf9/j;Ljava/util/List;)Ljava/util/List;

    .line 276
    .line 277
    .line 278
    invoke-static {v0, v3}, Lf9/j;->W(Lf9/j;I)I

    .line 279
    .line 280
    .line 281
    return-object v0
.end method

.method public t()Lf9/j$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/j$b;->u()Lf9/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lf9/j$b;->s()Lf9/j;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Lf9/j$b;->D(Lf9/j;)Lf9/j$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
