.class public final Ls3/u;
.super Ls3/e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls3/u$a;,
        Ls3/u$b;
    }
.end annotation


# static fields
.field public static final u:Ls3/u$a;


# instance fields
.field private e:J

.field private f:Z

.field private g:D

.field private h:D

.field private i:D

.field private j:D

.field private k:Z

.field private final l:Ls3/u$b;

.field private m:D

.field private n:D

.field private o:D

.field private p:D

.field private q:D

.field private r:I

.field private s:I

.field private t:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ls3/u$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ls3/u$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ls3/u;->u:Ls3/u$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 8

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ls3/e;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ls3/u$b;

    .line 10
    .line 11
    const/4 v6, 0x3

    .line 12
    const/4 v7, 0x0

    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    const-wide/16 v4, 0x0

    .line 16
    .line 17
    invoke-direct/range {v1 .. v7}, Ls3/u$b;-><init>(DDILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Ls3/u;->l:Ls3/u$b;

    .line 21
    .line 22
    const-string v0, "initialVelocity"

    .line 23
    .line 24
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    invoke-virtual {v1, v2, v3}, Ls3/u$b;->d(D)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Ls3/u;->a(Lcom/facebook/react/bridge/ReadableMap;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private final c(D)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct {v0}, Ls3/u;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    const-wide v1, 0x3fb0624dd2f1a9fcL    # 0.064

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmpl-double v3, p1, v1

    .line 17
    .line 18
    if-lez v3, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move-wide/from16 v1, p1

    .line 22
    .line 23
    :goto_0
    iget-wide v3, v0, Ls3/u;->q:D

    .line 24
    .line 25
    add-double/2addr v3, v1

    .line 26
    iput-wide v3, v0, Ls3/u;->q:D

    .line 27
    .line 28
    iget-wide v1, v0, Ls3/u;->h:D

    .line 29
    .line 30
    iget-wide v3, v0, Ls3/u;->i:D

    .line 31
    .line 32
    iget-wide v5, v0, Ls3/u;->g:D

    .line 33
    .line 34
    iget-wide v7, v0, Ls3/u;->j:D

    .line 35
    .line 36
    neg-double v7, v7

    .line 37
    const/4 v9, 0x2

    .line 38
    int-to-double v9, v9

    .line 39
    mul-double v11, v5, v3

    .line 40
    .line 41
    invoke-static {v11, v12}, Ljava/lang/Math;->sqrt(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v11

    .line 45
    mul-double/2addr v9, v11

    .line 46
    div-double/2addr v1, v9

    .line 47
    div-double/2addr v5, v3

    .line 48
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    mul-double v5, v1, v1

    .line 53
    .line 54
    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    .line 55
    .line 56
    sub-double v5, v9, v5

    .line 57
    .line 58
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 59
    .line 60
    .line 61
    move-result-wide v5

    .line 62
    mul-double/2addr v5, v3

    .line 63
    iget-wide v11, v0, Ls3/u;->n:D

    .line 64
    .line 65
    iget-wide v13, v0, Ls3/u;->m:D

    .line 66
    .line 67
    sub-double/2addr v11, v13

    .line 68
    iget-wide v13, v0, Ls3/u;->q:D

    .line 69
    .line 70
    cmpg-double v9, v1, v9

    .line 71
    .line 72
    if-gez v9, :cond_2

    .line 73
    .line 74
    neg-double v9, v1

    .line 75
    mul-double/2addr v9, v3

    .line 76
    mul-double/2addr v9, v13

    .line 77
    invoke-static {v9, v10}, Ljava/lang/Math;->exp(D)D

    .line 78
    .line 79
    .line 80
    move-result-wide v9

    .line 81
    move-wide/from16 p1, v1

    .line 82
    .line 83
    iget-wide v1, v0, Ls3/u;->n:D

    .line 84
    .line 85
    mul-double v3, v3, p1

    .line 86
    .line 87
    mul-double v15, v3, v11

    .line 88
    .line 89
    add-double/2addr v7, v15

    .line 90
    div-double v15, v7, v5

    .line 91
    .line 92
    mul-double/2addr v13, v5

    .line 93
    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    .line 94
    .line 95
    .line 96
    move-result-wide v17

    .line 97
    mul-double v15, v15, v17

    .line 98
    .line 99
    invoke-static {v13, v14}, Ljava/lang/Math;->cos(D)D

    .line 100
    .line 101
    .line 102
    move-result-wide v17

    .line 103
    mul-double v17, v17, v11

    .line 104
    .line 105
    add-double v15, v15, v17

    .line 106
    .line 107
    mul-double/2addr v15, v9

    .line 108
    sub-double/2addr v1, v15

    .line 109
    mul-double/2addr v3, v9

    .line 110
    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    .line 111
    .line 112
    .line 113
    move-result-wide v15

    .line 114
    mul-double/2addr v15, v7

    .line 115
    div-double/2addr v15, v5

    .line 116
    invoke-static {v13, v14}, Ljava/lang/Math;->cos(D)D

    .line 117
    .line 118
    .line 119
    move-result-wide v17

    .line 120
    mul-double v17, v17, v11

    .line 121
    .line 122
    add-double v15, v15, v17

    .line 123
    .line 124
    mul-double/2addr v3, v15

    .line 125
    invoke-static {v13, v14}, Ljava/lang/Math;->cos(D)D

    .line 126
    .line 127
    .line 128
    move-result-wide v15

    .line 129
    mul-double/2addr v15, v7

    .line 130
    mul-double/2addr v5, v11

    .line 131
    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    .line 132
    .line 133
    .line 134
    move-result-wide v7

    .line 135
    mul-double/2addr v5, v7

    .line 136
    sub-double/2addr v15, v5

    .line 137
    mul-double/2addr v9, v15

    .line 138
    sub-double/2addr v3, v9

    .line 139
    goto :goto_1

    .line 140
    :cond_2
    neg-double v1, v3

    .line 141
    mul-double/2addr v1, v13

    .line 142
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 143
    .line 144
    .line 145
    move-result-wide v1

    .line 146
    iget-wide v5, v0, Ls3/u;->n:D

    .line 147
    .line 148
    mul-double v9, v3, v11

    .line 149
    .line 150
    add-double/2addr v9, v7

    .line 151
    mul-double/2addr v9, v13

    .line 152
    add-double/2addr v9, v11

    .line 153
    mul-double/2addr v9, v1

    .line 154
    sub-double/2addr v5, v9

    .line 155
    mul-double v9, v13, v3

    .line 156
    .line 157
    const/4 v15, 0x1

    .line 158
    move-wide/from16 p1, v1

    .line 159
    .line 160
    int-to-double v1, v15

    .line 161
    sub-double/2addr v9, v1

    .line 162
    mul-double/2addr v7, v9

    .line 163
    mul-double/2addr v13, v11

    .line 164
    mul-double/2addr v3, v3

    .line 165
    mul-double/2addr v13, v3

    .line 166
    add-double/2addr v7, v13

    .line 167
    mul-double v3, p1, v7

    .line 168
    .line 169
    move-wide v1, v5

    .line 170
    :goto_1
    iget-object v5, v0, Ls3/u;->l:Ls3/u$b;

    .line 171
    .line 172
    invoke-virtual {v5, v1, v2}, Ls3/u$b;->c(D)V

    .line 173
    .line 174
    .line 175
    iget-object v1, v0, Ls3/u;->l:Ls3/u$b;

    .line 176
    .line 177
    invoke-virtual {v1, v3, v4}, Ls3/u$b;->d(D)V

    .line 178
    .line 179
    .line 180
    invoke-direct {v0}, Ls3/u;->e()Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_4

    .line 185
    .line 186
    iget-boolean v1, v0, Ls3/u;->k:Z

    .line 187
    .line 188
    if-eqz v1, :cond_3

    .line 189
    .line 190
    invoke-direct {v0}, Ls3/u;->f()Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_3

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_3
    :goto_2
    return-void

    .line 198
    :cond_4
    :goto_3
    iget-wide v1, v0, Ls3/u;->g:D

    .line 199
    .line 200
    const-wide/16 v3, 0x0

    .line 201
    .line 202
    cmpl-double v1, v1, v3

    .line 203
    .line 204
    if-lez v1, :cond_5

    .line 205
    .line 206
    iget-wide v1, v0, Ls3/u;->n:D

    .line 207
    .line 208
    iput-wide v1, v0, Ls3/u;->m:D

    .line 209
    .line 210
    iget-object v5, v0, Ls3/u;->l:Ls3/u$b;

    .line 211
    .line 212
    invoke-virtual {v5, v1, v2}, Ls3/u$b;->c(D)V

    .line 213
    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_5
    iget-object v1, v0, Ls3/u;->l:Ls3/u$b;

    .line 217
    .line 218
    invoke-virtual {v1}, Ls3/u$b;->a()D

    .line 219
    .line 220
    .line 221
    move-result-wide v1

    .line 222
    iput-wide v1, v0, Ls3/u;->n:D

    .line 223
    .line 224
    iput-wide v1, v0, Ls3/u;->m:D

    .line 225
    .line 226
    :goto_4
    iget-object v0, v0, Ls3/u;->l:Ls3/u$b;

    .line 227
    .line 228
    invoke-virtual {v0, v3, v4}, Ls3/u$b;->d(D)V

    .line 229
    .line 230
    .line 231
    return-void
.end method

.method private final d(Ls3/u$b;)D
    .locals 2

    .line 1
    iget-wide v0, p0, Ls3/u;->n:D

    .line 2
    .line 3
    invoke-virtual {p1}, Ls3/u$b;->a()D

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    sub-double/2addr v0, p0

    .line 8
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 9
    .line 10
    .line 11
    move-result-wide p0

    .line 12
    return-wide p0
.end method

.method private final e()Z
    .locals 4

    .line 1
    iget-object v0, p0, Ls3/u;->l:Ls3/u$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls3/u$b;->b()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iget-wide v2, p0, Ls3/u;->o:D

    .line 12
    .line 13
    cmpg-double v0, v0, v2

    .line 14
    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Ls3/u;->l:Ls3/u$b;

    .line 18
    .line 19
    invoke-direct {p0, v0}, Ls3/u;->d(Ls3/u$b;)D

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iget-wide v2, p0, Ls3/u;->p:D

    .line 24
    .line 25
    cmpg-double v0, v0, v2

    .line 26
    .line 27
    if-lez v0, :cond_0

    .line 28
    .line 29
    iget-wide v0, p0, Ls3/u;->g:D

    .line 30
    .line 31
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    cmpg-double p0, v0, v2

    .line 34
    .line 35
    if-nez p0, :cond_1

    .line 36
    .line 37
    :cond_0
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_1
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method private final f()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Ls3/u;->g:D

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmpl-double v0, v0, v2

    .line 6
    .line 7
    if-lez v0, :cond_2

    .line 8
    .line 9
    iget-wide v0, p0, Ls3/u;->m:D

    .line 10
    .line 11
    iget-wide v2, p0, Ls3/u;->n:D

    .line 12
    .line 13
    cmpg-double v0, v0, v2

    .line 14
    .line 15
    if-gez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Ls3/u;->l:Ls3/u$b;

    .line 18
    .line 19
    invoke-virtual {v0}, Ls3/u$b;->a()D

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iget-wide v2, p0, Ls3/u;->n:D

    .line 24
    .line 25
    cmpl-double v0, v0, v2

    .line 26
    .line 27
    if-gtz v0, :cond_1

    .line 28
    .line 29
    :cond_0
    iget-wide v0, p0, Ls3/u;->m:D

    .line 30
    .line 31
    iget-wide v2, p0, Ls3/u;->n:D

    .line 32
    .line 33
    cmpl-double v0, v0, v2

    .line 34
    .line 35
    if-lez v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Ls3/u;->l:Ls3/u$b;

    .line 38
    .line 39
    invoke-virtual {v0}, Ls3/u$b;->a()D

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    iget-wide v2, p0, Ls3/u;->n:D

    .line 44
    .line 45
    cmpg-double p0, v0, v2

    .line 46
    .line 47
    if-gez p0, :cond_2

    .line 48
    .line 49
    :cond_1
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_2
    const/4 p0, 0x0

    .line 52
    return p0
.end method


# virtual methods
.method public a(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 3

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "stiffness"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Ls3/u;->g:D

    .line 13
    .line 14
    const-string v0, "damping"

    .line 15
    .line 16
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Ls3/u;->h:D

    .line 21
    .line 22
    const-string v0, "mass"

    .line 23
    .line 24
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p0, Ls3/u;->i:D

    .line 29
    .line 30
    iget-object v0, p0, Ls3/u;->l:Ls3/u$b;

    .line 31
    .line 32
    invoke-virtual {v0}, Ls3/u$b;->b()D

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    iput-wide v0, p0, Ls3/u;->j:D

    .line 37
    .line 38
    const-string v0, "toValue"

    .line 39
    .line 40
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    iput-wide v0, p0, Ls3/u;->n:D

    .line 45
    .line 46
    const-string v0, "restSpeedThreshold"

    .line 47
    .line 48
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    iput-wide v0, p0, Ls3/u;->o:D

    .line 53
    .line 54
    const-string v0, "restDisplacementThreshold"

    .line 55
    .line 56
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    iput-wide v0, p0, Ls3/u;->p:D

    .line 61
    .line 62
    const-string v0, "overshootClamping"

    .line 63
    .line 64
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput-boolean v0, p0, Ls3/u;->k:Z

    .line 69
    .line 70
    const-string v0, "iterations"

    .line 71
    .line 72
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    const/4 v2, 0x1

    .line 77
    if-eqz v1, :cond_0

    .line 78
    .line 79
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    move p1, v2

    .line 85
    :goto_0
    iput p1, p0, Ls3/u;->r:I

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    if-nez p1, :cond_1

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    move v2, v0

    .line 92
    :goto_1
    iput-boolean v2, p0, Ls3/e;->a:Z

    .line 93
    .line 94
    iput v0, p0, Ls3/u;->s:I

    .line 95
    .line 96
    const-wide/16 v1, 0x0

    .line 97
    .line 98
    iput-wide v1, p0, Ls3/u;->q:D

    .line 99
    .line 100
    iput-boolean v0, p0, Ls3/u;->f:Z

    .line 101
    .line 102
    return-void
.end method

.method public b(J)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls3/e;->b:Ls3/z;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const v1, 0xf4240

    .line 6
    .line 7
    .line 8
    int-to-long v1, v1

    .line 9
    div-long/2addr p1, v1

    .line 10
    iget-boolean v1, p0, Ls3/u;->f:Z

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    iget v1, p0, Ls3/u;->s:I

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget-wide v3, v0, Ls3/z;->f:D

    .line 20
    .line 21
    iput-wide v3, p0, Ls3/u;->t:D

    .line 22
    .line 23
    iput v2, p0, Ls3/u;->s:I

    .line 24
    .line 25
    :cond_0
    iget-object v1, p0, Ls3/u;->l:Ls3/u$b;

    .line 26
    .line 27
    iget-wide v3, v0, Ls3/z;->f:D

    .line 28
    .line 29
    invoke-virtual {v1, v3, v4}, Ls3/u$b;->c(D)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Ls3/u;->l:Ls3/u$b;

    .line 33
    .line 34
    invoke-virtual {v1}, Ls3/u$b;->a()D

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    iput-wide v3, p0, Ls3/u;->m:D

    .line 39
    .line 40
    iput-wide p1, p0, Ls3/u;->e:J

    .line 41
    .line 42
    const-wide/16 v3, 0x0

    .line 43
    .line 44
    iput-wide v3, p0, Ls3/u;->q:D

    .line 45
    .line 46
    iput-boolean v2, p0, Ls3/u;->f:Z

    .line 47
    .line 48
    :cond_1
    iget-wide v3, p0, Ls3/u;->e:J

    .line 49
    .line 50
    sub-long v3, p1, v3

    .line 51
    .line 52
    long-to-double v3, v3

    .line 53
    const-wide v5, 0x408f400000000000L    # 1000.0

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    div-double/2addr v3, v5

    .line 59
    invoke-direct {p0, v3, v4}, Ls3/u;->c(D)V

    .line 60
    .line 61
    .line 62
    iput-wide p1, p0, Ls3/u;->e:J

    .line 63
    .line 64
    iget-object p1, p0, Ls3/u;->l:Ls3/u$b;

    .line 65
    .line 66
    invoke-virtual {p1}, Ls3/u$b;->a()D

    .line 67
    .line 68
    .line 69
    move-result-wide p1

    .line 70
    iput-wide p1, v0, Ls3/z;->f:D

    .line 71
    .line 72
    invoke-direct {p0}, Ls3/u;->e()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    iget p1, p0, Ls3/u;->r:I

    .line 79
    .line 80
    const/4 p2, -0x1

    .line 81
    if-eq p1, p2, :cond_3

    .line 82
    .line 83
    iget p2, p0, Ls3/u;->s:I

    .line 84
    .line 85
    if-ge p2, p1, :cond_2

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    iput-boolean v2, p0, Ls3/e;->a:Z

    .line 89
    .line 90
    return-void

    .line 91
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 92
    iput-boolean p1, p0, Ls3/u;->f:Z

    .line 93
    .line 94
    iget-wide p1, p0, Ls3/u;->t:D

    .line 95
    .line 96
    iput-wide p1, v0, Ls3/z;->f:D

    .line 97
    .line 98
    iget p1, p0, Ls3/u;->s:I

    .line 99
    .line 100
    add-int/2addr p1, v2

    .line 101
    iput p1, p0, Ls3/u;->s:I

    .line 102
    .line 103
    :cond_4
    return-void

    .line 104
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    const-string p1, "Animated value should not be null"

    .line 107
    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0
.end method
