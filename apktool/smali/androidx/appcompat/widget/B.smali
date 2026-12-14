.class Landroidx/appcompat/widget/B;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/widget/B$d;,
        Landroidx/appcompat/widget/B$c;,
        Landroidx/appcompat/widget/B$e;
    }
.end annotation


# instance fields
.field private final a:Landroid/widget/TextView;

.field private b:Landroidx/appcompat/widget/X;

.field private c:Landroidx/appcompat/widget/X;

.field private d:Landroidx/appcompat/widget/X;

.field private e:Landroidx/appcompat/widget/X;

.field private f:Landroidx/appcompat/widget/X;

.field private g:Landroidx/appcompat/widget/X;

.field private h:Landroidx/appcompat/widget/X;

.field private final i:Landroidx/appcompat/widget/D;

.field private j:I

.field private k:I

.field private l:Landroid/graphics/Typeface;

.field private m:Z


# direct methods
.method constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Landroidx/appcompat/widget/B;->k:I

    .line 9
    .line 10
    iput-object p1, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    new-instance v0, Landroidx/appcompat/widget/D;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Landroidx/appcompat/widget/D;-><init>(Landroid/widget/TextView;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 18
    .line 19
    return-void
.end method

.method private B(IF)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/widget/D;->t(IF)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private C(Landroid/content/Context;Landroidx/appcompat/widget/Z;)V
    .locals 8

    .line 1
    sget v0, Lf/j;->E2:I

    .line 2
    .line 3
    iget v1, p0, Landroidx/appcompat/widget/B;->j:I

    .line 4
    .line 5
    invoke-virtual {p2, v0, v1}, Landroidx/appcompat/widget/Z;->k(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 10
    .line 11
    sget v0, Lf/j;->N2:I

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    invoke-virtual {p2, v0, v1}, Landroidx/appcompat/widget/Z;->k(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Landroidx/appcompat/widget/B;->k:I

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    iget v0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 24
    .line 25
    and-int/2addr v0, v2

    .line 26
    iput v0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 27
    .line 28
    :cond_0
    sget v0, Lf/j;->M2:I

    .line 29
    .line 30
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v4, 0x0

    .line 36
    if-nez v0, :cond_5

    .line 37
    .line 38
    sget v0, Lf/j;->O2:I

    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    sget p1, Lf/j;->D2:I

    .line 48
    .line 49
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_e

    .line 54
    .line 55
    iput-boolean v4, p0, Landroidx/appcompat/widget/B;->m:Z

    .line 56
    .line 57
    sget p1, Lf/j;->D2:I

    .line 58
    .line 59
    invoke-virtual {p2, p1, v3}, Landroidx/appcompat/widget/Z;->k(II)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eq p1, v3, :cond_4

    .line 64
    .line 65
    if-eq p1, v2, :cond_3

    .line 66
    .line 67
    const/4 p2, 0x3

    .line 68
    if-eq p1, p2, :cond_2

    .line 69
    .line 70
    goto/16 :goto_6

    .line 71
    .line 72
    :cond_2
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 73
    .line 74
    iput-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 78
    .line 79
    iput-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 80
    .line 81
    return-void

    .line 82
    :cond_4
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 83
    .line 84
    iput-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    :goto_0
    const/4 v0, 0x0

    .line 88
    iput-object v0, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 89
    .line 90
    sget v0, Lf/j;->O2:I

    .line 91
    .line 92
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_6

    .line 97
    .line 98
    sget v0, Lf/j;->O2:I

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_6
    sget v0, Lf/j;->M2:I

    .line 102
    .line 103
    :goto_1
    iget v5, p0, Landroidx/appcompat/widget/B;->k:I

    .line 104
    .line 105
    iget v6, p0, Landroidx/appcompat/widget/B;->j:I

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_b

    .line 112
    .line 113
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 114
    .line 115
    iget-object v7, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 116
    .line 117
    invoke-direct {p1, v7}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v7, Landroidx/appcompat/widget/B$a;

    .line 121
    .line 122
    invoke-direct {v7, p0, v5, v6, p1}, Landroidx/appcompat/widget/B$a;-><init>(Landroidx/appcompat/widget/B;IILjava/lang/ref/WeakReference;)V

    .line 123
    .line 124
    .line 125
    :try_start_0
    iget p1, p0, Landroidx/appcompat/widget/B;->j:I

    .line 126
    .line 127
    invoke-virtual {p2, v0, p1, v7}, Landroidx/appcompat/widget/Z;->j(IILB/k$e;)Landroid/graphics/Typeface;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    if-eqz p1, :cond_9

    .line 132
    .line 133
    iget v5, p0, Landroidx/appcompat/widget/B;->k:I

    .line 134
    .line 135
    if-eq v5, v1, :cond_8

    .line 136
    .line 137
    invoke-static {p1, v4}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iget v5, p0, Landroidx/appcompat/widget/B;->k:I

    .line 142
    .line 143
    iget v6, p0, Landroidx/appcompat/widget/B;->j:I

    .line 144
    .line 145
    and-int/2addr v6, v2

    .line 146
    if-eqz v6, :cond_7

    .line 147
    .line 148
    move v6, v3

    .line 149
    goto :goto_2

    .line 150
    :cond_7
    move v6, v4

    .line 151
    :goto_2
    invoke-static {p1, v5, v6}, Landroidx/appcompat/widget/B$e;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_8
    iput-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 159
    .line 160
    :cond_9
    :goto_3
    iget-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 161
    .line 162
    if-nez p1, :cond_a

    .line 163
    .line 164
    move p1, v3

    .line 165
    goto :goto_4

    .line 166
    :cond_a
    move p1, v4

    .line 167
    :goto_4
    iput-boolean p1, p0, Landroidx/appcompat/widget/B;->m:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 168
    .line 169
    :catch_0
    :cond_b
    iget-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 170
    .line 171
    if-nez p1, :cond_e

    .line 172
    .line 173
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/Z;->o(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-eqz p1, :cond_e

    .line 178
    .line 179
    iget p2, p0, Landroidx/appcompat/widget/B;->k:I

    .line 180
    .line 181
    if-eq p2, v1, :cond_d

    .line 182
    .line 183
    invoke-static {p1, v4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    iget p2, p0, Landroidx/appcompat/widget/B;->k:I

    .line 188
    .line 189
    iget v0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 190
    .line 191
    and-int/2addr v0, v2

    .line 192
    if-eqz v0, :cond_c

    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_c
    move v3, v4

    .line 196
    :goto_5
    invoke-static {p1, p2, v3}, Landroidx/appcompat/widget/B$e;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    iput-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 201
    .line 202
    goto :goto_6

    .line 203
    :cond_d
    iget p2, p0, Landroidx/appcompat/widget/B;->j:I

    .line 204
    .line 205
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iput-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 210
    .line 211
    :cond_e
    :goto_6
    return-void
.end method

.method private a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p1, p2, p0}, Landroidx/appcompat/widget/k;->i(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;[I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private static d(Landroid/content/Context;Landroidx/appcompat/widget/k;I)Landroidx/appcompat/widget/X;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Landroidx/appcompat/widget/k;->f(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    new-instance p1, Landroidx/appcompat/widget/X;

    .line 8
    .line 9
    invoke-direct {p1}, Landroidx/appcompat/widget/X;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    iput-boolean p2, p1, Landroidx/appcompat/widget/X;->d:Z

    .line 14
    .line 15
    iput-object p0, p1, Landroidx/appcompat/widget/X;->a:Landroid/content/res/ColorStateList;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method private y(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x2

    .line 5
    if-nez p5, :cond_b

    .line 6
    .line 7
    if-eqz p6, :cond_0

    .line 8
    .line 9
    goto :goto_8

    .line 10
    :cond_0
    if-nez p1, :cond_2

    .line 11
    .line 12
    if-nez p2, :cond_2

    .line 13
    .line 14
    if-nez p3, :cond_2

    .line 15
    .line 16
    if-eqz p4, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return-void

    .line 20
    :cond_2
    :goto_0
    iget-object p5, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    .line 25
    move-result-object p5

    .line 26
    aget-object p6, p5, v2

    .line 27
    .line 28
    if-nez p6, :cond_8

    .line 29
    .line 30
    aget-object v4, p5, v3

    .line 31
    .line 32
    if-eqz v4, :cond_3

    .line 33
    .line 34
    goto :goto_5

    .line 35
    :cond_3
    iget-object p5, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 36
    .line 37
    invoke-virtual {p5}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    .line 40
    move-result-object p5

    .line 41
    iget-object p0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 42
    .line 43
    if-eqz p1, :cond_4

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_4
    aget-object p1, p5, v2

    .line 47
    .line 48
    :goto_1
    if-eqz p2, :cond_5

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_5
    aget-object p2, p5, v1

    .line 52
    .line 53
    :goto_2
    if-eqz p3, :cond_6

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_6
    aget-object p3, p5, v3

    .line 57
    .line 58
    :goto_3
    if-eqz p4, :cond_7

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_7
    aget-object p4, p5, v0

    .line 62
    .line 63
    :goto_4
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_8
    :goto_5
    if-eqz p2, :cond_9

    .line 68
    .line 69
    goto :goto_6

    .line 70
    :cond_9
    aget-object p2, p5, v1

    .line 71
    .line 72
    :goto_6
    if-eqz p4, :cond_a

    .line 73
    .line 74
    goto :goto_7

    .line 75
    :cond_a
    aget-object p4, p5, v0

    .line 76
    .line 77
    :goto_7
    iget-object p0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 78
    .line 79
    aget-object p1, p5, v3

    .line 80
    .line 81
    invoke-virtual {p0, p6, p2, p1, p4}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_b
    :goto_8
    iget-object p1, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p5, :cond_c

    .line 92
    .line 93
    goto :goto_9

    .line 94
    :cond_c
    aget-object p5, p1, v2

    .line 95
    .line 96
    :goto_9
    if-eqz p2, :cond_d

    .line 97
    .line 98
    goto :goto_a

    .line 99
    :cond_d
    aget-object p2, p1, v1

    .line 100
    .line 101
    :goto_a
    if-eqz p6, :cond_e

    .line 102
    .line 103
    goto :goto_b

    .line 104
    :cond_e
    aget-object p6, p1, v3

    .line 105
    .line 106
    :goto_b
    iget-object p0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 107
    .line 108
    if-eqz p4, :cond_f

    .line 109
    .line 110
    goto :goto_c

    .line 111
    :cond_f
    aget-object p4, p1, v0

    .line 112
    .line 113
    :goto_c
    invoke-virtual {p0, p5, p2, p6, p4}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method private z()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 2
    .line 3
    iput-object v0, p0, Landroidx/appcompat/widget/B;->b:Landroidx/appcompat/widget/X;

    .line 4
    .line 5
    iput-object v0, p0, Landroidx/appcompat/widget/B;->c:Landroidx/appcompat/widget/X;

    .line 6
    .line 7
    iput-object v0, p0, Landroidx/appcompat/widget/B;->d:Landroidx/appcompat/widget/X;

    .line 8
    .line 9
    iput-object v0, p0, Landroidx/appcompat/widget/B;->e:Landroidx/appcompat/widget/X;

    .line 10
    .line 11
    iput-object v0, p0, Landroidx/appcompat/widget/B;->f:Landroidx/appcompat/widget/X;

    .line 12
    .line 13
    iput-object v0, p0, Landroidx/appcompat/widget/B;->g:Landroidx/appcompat/widget/X;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method A(IF)V
    .locals 1

    .line 1
    sget-boolean v0, Landroidx/appcompat/widget/g0;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/widget/B;->l()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/appcompat/widget/B;->B(IF)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method b()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/B;->b:Landroidx/appcompat/widget/X;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/appcompat/widget/B;->c:Landroidx/appcompat/widget/X;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Landroidx/appcompat/widget/B;->d:Landroidx/appcompat/widget/X;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Landroidx/appcompat/widget/B;->e:Landroidx/appcompat/widget/X;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aget-object v3, v0, v2

    .line 26
    .line 27
    iget-object v4, p0, Landroidx/appcompat/widget/B;->b:Landroidx/appcompat/widget/X;

    .line 28
    .line 29
    invoke-direct {p0, v3, v4}, Landroidx/appcompat/widget/B;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;)V

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    aget-object v3, v0, v3

    .line 34
    .line 35
    iget-object v4, p0, Landroidx/appcompat/widget/B;->c:Landroidx/appcompat/widget/X;

    .line 36
    .line 37
    invoke-direct {p0, v3, v4}, Landroidx/appcompat/widget/B;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;)V

    .line 38
    .line 39
    .line 40
    aget-object v3, v0, v1

    .line 41
    .line 42
    iget-object v4, p0, Landroidx/appcompat/widget/B;->d:Landroidx/appcompat/widget/X;

    .line 43
    .line 44
    invoke-direct {p0, v3, v4}, Landroidx/appcompat/widget/B;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x3

    .line 48
    aget-object v0, v0, v3

    .line 49
    .line 50
    iget-object v3, p0, Landroidx/appcompat/widget/B;->e:Landroidx/appcompat/widget/X;

    .line 51
    .line 52
    invoke-direct {p0, v0, v3}, Landroidx/appcompat/widget/B;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Landroidx/appcompat/widget/B;->f:Landroidx/appcompat/widget/X;

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    iget-object v0, p0, Landroidx/appcompat/widget/B;->g:Landroidx/appcompat/widget/X;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    :goto_0
    iget-object v0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    aget-object v2, v0, v2

    .line 72
    .line 73
    iget-object v3, p0, Landroidx/appcompat/widget/B;->f:Landroidx/appcompat/widget/X;

    .line 74
    .line 75
    invoke-direct {p0, v2, v3}, Landroidx/appcompat/widget/B;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;)V

    .line 76
    .line 77
    .line 78
    aget-object v0, v0, v1

    .line 79
    .line 80
    iget-object v1, p0, Landroidx/appcompat/widget/B;->g:Landroidx/appcompat/widget/X;

    .line 81
    .line 82
    invoke-direct {p0, v0, v1}, Landroidx/appcompat/widget/B;->a(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/X;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method c()V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/D;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method e()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/D;->f()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method f()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/D;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method g()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/D;->h()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method h()[I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/D;->i()[I

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method i()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/D;->j()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method j()Landroid/content/res/ColorStateList;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/appcompat/widget/X;->a:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method k()Landroid/graphics/PorterDuff$Mode;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/appcompat/widget/X;->b:Landroid/graphics/PorterDuff$Mode;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method l()Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/D;->n()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method m(Landroid/util/AttributeSet;I)V
    .locals 13

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Landroidx/appcompat/widget/k;->b()Landroidx/appcompat/widget/k;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lf/j;->Y:[I

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v0, p1, v2, p2, v3}, Landroidx/appcompat/widget/Z;->v(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/Z;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v4, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    sget-object v6, Lf/j;->Y:[I

    .line 25
    .line 26
    invoke-virtual {v2}, Landroidx/appcompat/widget/Z;->r()Landroid/content/res/TypedArray;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    const/4 v10, 0x0

    .line 31
    move-object v7, p1

    .line 32
    move v9, p2

    .line 33
    invoke-static/range {v4 .. v10}, LN/W;->g0(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 34
    .line 35
    .line 36
    sget p1, Lf/j;->Z:I

    .line 37
    .line 38
    const/4 p2, -0x1

    .line 39
    invoke-virtual {v2, p1, p2}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    sget v4, Lf/j;->c0:I

    .line 44
    .line 45
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    sget v4, Lf/j;->c0:I

    .line 52
    .line 53
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/B;->d(Landroid/content/Context;Landroidx/appcompat/widget/k;I)Landroidx/appcompat/widget/X;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    iput-object v4, p0, Landroidx/appcompat/widget/B;->b:Landroidx/appcompat/widget/X;

    .line 62
    .line 63
    :cond_0
    sget v4, Lf/j;->a0:I

    .line 64
    .line 65
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_1

    .line 70
    .line 71
    sget v4, Lf/j;->a0:I

    .line 72
    .line 73
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/B;->d(Landroid/content/Context;Landroidx/appcompat/widget/k;I)Landroidx/appcompat/widget/X;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    iput-object v4, p0, Landroidx/appcompat/widget/B;->c:Landroidx/appcompat/widget/X;

    .line 82
    .line 83
    :cond_1
    sget v4, Lf/j;->d0:I

    .line 84
    .line 85
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_2

    .line 90
    .line 91
    sget v4, Lf/j;->d0:I

    .line 92
    .line 93
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/B;->d(Landroid/content/Context;Landroidx/appcompat/widget/k;I)Landroidx/appcompat/widget/X;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    iput-object v4, p0, Landroidx/appcompat/widget/B;->d:Landroidx/appcompat/widget/X;

    .line 102
    .line 103
    :cond_2
    sget v4, Lf/j;->b0:I

    .line 104
    .line 105
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_3

    .line 110
    .line 111
    sget v4, Lf/j;->b0:I

    .line 112
    .line 113
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/B;->d(Landroid/content/Context;Landroidx/appcompat/widget/k;I)Landroidx/appcompat/widget/X;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    iput-object v4, p0, Landroidx/appcompat/widget/B;->e:Landroidx/appcompat/widget/X;

    .line 122
    .line 123
    :cond_3
    sget v4, Lf/j;->e0:I

    .line 124
    .line 125
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-eqz v4, :cond_4

    .line 130
    .line 131
    sget v4, Lf/j;->e0:I

    .line 132
    .line 133
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/B;->d(Landroid/content/Context;Landroidx/appcompat/widget/k;I)Landroidx/appcompat/widget/X;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    iput-object v4, p0, Landroidx/appcompat/widget/B;->f:Landroidx/appcompat/widget/X;

    .line 142
    .line 143
    :cond_4
    sget v4, Lf/j;->f0:I

    .line 144
    .line 145
    invoke-virtual {v2, v4}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-eqz v4, :cond_5

    .line 150
    .line 151
    sget v4, Lf/j;->f0:I

    .line 152
    .line 153
    invoke-virtual {v2, v4, v3}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    invoke-static {v0, v1, v4}, Landroidx/appcompat/widget/B;->d(Landroid/content/Context;Landroidx/appcompat/widget/k;I)Landroidx/appcompat/widget/X;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    iput-object v4, p0, Landroidx/appcompat/widget/B;->g:Landroidx/appcompat/widget/X;

    .line 162
    .line 163
    :cond_5
    invoke-virtual {v2}, Landroidx/appcompat/widget/Z;->x()V

    .line 164
    .line 165
    .line 166
    iget-object v2, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 167
    .line 168
    invoke-virtual {v2}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    instance-of v2, v2, Landroid/text/method/PasswordTransformationMethod;

    .line 173
    .line 174
    const/4 v4, 0x1

    .line 175
    const/4 v5, 0x0

    .line 176
    if-eq p1, p2, :cond_9

    .line 177
    .line 178
    sget-object v6, Lf/j;->B2:[I

    .line 179
    .line 180
    invoke-static {v0, p1, v6}, Landroidx/appcompat/widget/Z;->t(Landroid/content/Context;I[I)Landroidx/appcompat/widget/Z;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-nez v2, :cond_6

    .line 185
    .line 186
    sget v6, Lf/j;->Q2:I

    .line 187
    .line 188
    invoke-virtual {p1, v6}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-eqz v6, :cond_6

    .line 193
    .line 194
    sget v6, Lf/j;->Q2:I

    .line 195
    .line 196
    invoke-virtual {p1, v6, v3}, Landroidx/appcompat/widget/Z;->a(IZ)Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    move v8, v4

    .line 201
    goto :goto_0

    .line 202
    :cond_6
    move v6, v3

    .line 203
    move v8, v6

    .line 204
    :goto_0
    invoke-direct {p0, v0, p1}, Landroidx/appcompat/widget/B;->C(Landroid/content/Context;Landroidx/appcompat/widget/Z;)V

    .line 205
    .line 206
    .line 207
    sget v10, Lf/j;->R2:I

    .line 208
    .line 209
    invoke-virtual {p1, v10}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 210
    .line 211
    .line 212
    move-result v10

    .line 213
    if-eqz v10, :cond_7

    .line 214
    .line 215
    sget v10, Lf/j;->R2:I

    .line 216
    .line 217
    invoke-virtual {p1, v10}, Landroidx/appcompat/widget/Z;->o(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v10

    .line 221
    goto :goto_1

    .line 222
    :cond_7
    move-object v10, v5

    .line 223
    :goto_1
    sget v11, Lf/j;->P2:I

    .line 224
    .line 225
    invoke-virtual {p1, v11}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    if-eqz v11, :cond_8

    .line 230
    .line 231
    sget v11, Lf/j;->P2:I

    .line 232
    .line 233
    invoke-virtual {p1, v11}, Landroidx/appcompat/widget/Z;->o(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v11

    .line 237
    goto :goto_2

    .line 238
    :cond_8
    move-object v11, v5

    .line 239
    :goto_2
    invoke-virtual {p1}, Landroidx/appcompat/widget/Z;->x()V

    .line 240
    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_9
    move v6, v3

    .line 244
    move v8, v6

    .line 245
    move-object v10, v5

    .line 246
    move-object v11, v10

    .line 247
    :goto_3
    sget-object p1, Lf/j;->B2:[I

    .line 248
    .line 249
    invoke-static {v0, v7, p1, v9, v3}, Landroidx/appcompat/widget/Z;->v(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/Z;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    if-nez v2, :cond_a

    .line 254
    .line 255
    sget v12, Lf/j;->Q2:I

    .line 256
    .line 257
    invoke-virtual {p1, v12}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 258
    .line 259
    .line 260
    move-result v12

    .line 261
    if-eqz v12, :cond_a

    .line 262
    .line 263
    sget v6, Lf/j;->Q2:I

    .line 264
    .line 265
    invoke-virtual {p1, v6, v3}, Landroidx/appcompat/widget/Z;->a(IZ)Z

    .line 266
    .line 267
    .line 268
    move-result v6

    .line 269
    goto :goto_4

    .line 270
    :cond_a
    move v4, v8

    .line 271
    :goto_4
    sget v8, Lf/j;->R2:I

    .line 272
    .line 273
    invoke-virtual {p1, v8}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 274
    .line 275
    .line 276
    move-result v8

    .line 277
    if-eqz v8, :cond_b

    .line 278
    .line 279
    sget v8, Lf/j;->R2:I

    .line 280
    .line 281
    invoke-virtual {p1, v8}, Landroidx/appcompat/widget/Z;->o(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    :cond_b
    sget v8, Lf/j;->P2:I

    .line 286
    .line 287
    invoke-virtual {p1, v8}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 288
    .line 289
    .line 290
    move-result v8

    .line 291
    if-eqz v8, :cond_c

    .line 292
    .line 293
    sget v8, Lf/j;->P2:I

    .line 294
    .line 295
    invoke-virtual {p1, v8}, Landroidx/appcompat/widget/Z;->o(I)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v11

    .line 299
    :cond_c
    sget v8, Lf/j;->C2:I

    .line 300
    .line 301
    invoke-virtual {p1, v8}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 302
    .line 303
    .line 304
    move-result v8

    .line 305
    if-eqz v8, :cond_d

    .line 306
    .line 307
    sget v8, Lf/j;->C2:I

    .line 308
    .line 309
    invoke-virtual {p1, v8, p2}, Landroidx/appcompat/widget/Z;->f(II)I

    .line 310
    .line 311
    .line 312
    move-result v8

    .line 313
    if-nez v8, :cond_d

    .line 314
    .line 315
    iget-object v8, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 316
    .line 317
    const/4 v12, 0x0

    .line 318
    invoke-virtual {v8, v3, v12}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 319
    .line 320
    .line 321
    :cond_d
    invoke-direct {p0, v0, p1}, Landroidx/appcompat/widget/B;->C(Landroid/content/Context;Landroidx/appcompat/widget/Z;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p1}, Landroidx/appcompat/widget/Z;->x()V

    .line 325
    .line 326
    .line 327
    if-nez v2, :cond_e

    .line 328
    .line 329
    if-eqz v4, :cond_e

    .line 330
    .line 331
    invoke-virtual {p0, v6}, Landroidx/appcompat/widget/B;->s(Z)V

    .line 332
    .line 333
    .line 334
    :cond_e
    iget-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 335
    .line 336
    if-eqz p1, :cond_10

    .line 337
    .line 338
    iget v2, p0, Landroidx/appcompat/widget/B;->k:I

    .line 339
    .line 340
    if-ne v2, p2, :cond_f

    .line 341
    .line 342
    iget-object v2, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 343
    .line 344
    iget v4, p0, Landroidx/appcompat/widget/B;->j:I

    .line 345
    .line 346
    invoke-virtual {v2, p1, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 347
    .line 348
    .line 349
    goto :goto_5

    .line 350
    :cond_f
    iget-object v2, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 351
    .line 352
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 353
    .line 354
    .line 355
    :cond_10
    :goto_5
    if-eqz v11, :cond_11

    .line 356
    .line 357
    iget-object p1, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 358
    .line 359
    invoke-static {p1, v11}, Landroidx/appcompat/widget/B$d;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 360
    .line 361
    .line 362
    :cond_11
    if-eqz v10, :cond_12

    .line 363
    .line 364
    iget-object p1, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 365
    .line 366
    invoke-static {v10}, Landroidx/appcompat/widget/B$c;->a(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    invoke-static {p1, v2}, Landroidx/appcompat/widget/B$c;->b(Landroid/widget/TextView;Landroid/os/LocaleList;)V

    .line 371
    .line 372
    .line 373
    :cond_12
    iget-object p1, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 374
    .line 375
    invoke-virtual {p1, v7, v9}, Landroidx/appcompat/widget/D;->o(Landroid/util/AttributeSet;I)V

    .line 376
    .line 377
    .line 378
    sget-boolean p1, Landroidx/appcompat/widget/g0;->a:Z

    .line 379
    .line 380
    const/high16 v2, -0x40800000    # -1.0f

    .line 381
    .line 382
    if-eqz p1, :cond_14

    .line 383
    .line 384
    iget-object p1, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 385
    .line 386
    invoke-virtual {p1}, Landroidx/appcompat/widget/D;->j()I

    .line 387
    .line 388
    .line 389
    move-result p1

    .line 390
    if-eqz p1, :cond_14

    .line 391
    .line 392
    iget-object p1, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 393
    .line 394
    invoke-virtual {p1}, Landroidx/appcompat/widget/D;->i()[I

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    array-length v4, p1

    .line 399
    if-lez v4, :cond_14

    .line 400
    .line 401
    iget-object v4, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 402
    .line 403
    invoke-static {v4}, Landroidx/appcompat/widget/B$d;->a(Landroid/widget/TextView;)I

    .line 404
    .line 405
    .line 406
    move-result v4

    .line 407
    int-to-float v4, v4

    .line 408
    cmpl-float v4, v4, v2

    .line 409
    .line 410
    if-eqz v4, :cond_13

    .line 411
    .line 412
    iget-object p1, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 413
    .line 414
    iget-object v4, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 415
    .line 416
    invoke-virtual {v4}, Landroidx/appcompat/widget/D;->g()I

    .line 417
    .line 418
    .line 419
    move-result v4

    .line 420
    iget-object v6, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 421
    .line 422
    invoke-virtual {v6}, Landroidx/appcompat/widget/D;->f()I

    .line 423
    .line 424
    .line 425
    move-result v6

    .line 426
    iget-object v8, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 427
    .line 428
    invoke-virtual {v8}, Landroidx/appcompat/widget/D;->h()I

    .line 429
    .line 430
    .line 431
    move-result v8

    .line 432
    invoke-static {p1, v4, v6, v8, v3}, Landroidx/appcompat/widget/B$d;->b(Landroid/widget/TextView;IIII)V

    .line 433
    .line 434
    .line 435
    goto :goto_6

    .line 436
    :cond_13
    iget-object v4, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 437
    .line 438
    invoke-static {v4, p1, v3}, Landroidx/appcompat/widget/B$d;->c(Landroid/widget/TextView;[II)V

    .line 439
    .line 440
    .line 441
    :cond_14
    :goto_6
    sget-object p1, Lf/j;->g0:[I

    .line 442
    .line 443
    invoke-static {v0, v7, p1}, Landroidx/appcompat/widget/Z;->u(Landroid/content/Context;Landroid/util/AttributeSet;[I)Landroidx/appcompat/widget/Z;

    .line 444
    .line 445
    .line 446
    move-result-object p1

    .line 447
    sget v3, Lf/j;->o0:I

    .line 448
    .line 449
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    if-eq v3, p2, :cond_15

    .line 454
    .line 455
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/k;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    move-object v7, v3

    .line 460
    goto :goto_7

    .line 461
    :cond_15
    move-object v7, v5

    .line 462
    :goto_7
    sget v3, Lf/j;->t0:I

    .line 463
    .line 464
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 465
    .line 466
    .line 467
    move-result v3

    .line 468
    if-eq v3, p2, :cond_16

    .line 469
    .line 470
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/k;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    move-object v8, v3

    .line 475
    goto :goto_8

    .line 476
    :cond_16
    move-object v8, v5

    .line 477
    :goto_8
    sget v3, Lf/j;->p0:I

    .line 478
    .line 479
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 480
    .line 481
    .line 482
    move-result v3

    .line 483
    if-eq v3, p2, :cond_17

    .line 484
    .line 485
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/k;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    move-object v9, v3

    .line 490
    goto :goto_9

    .line 491
    :cond_17
    move-object v9, v5

    .line 492
    :goto_9
    sget v3, Lf/j;->m0:I

    .line 493
    .line 494
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 495
    .line 496
    .line 497
    move-result v3

    .line 498
    if-eq v3, p2, :cond_18

    .line 499
    .line 500
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/k;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 501
    .line 502
    .line 503
    move-result-object v3

    .line 504
    move-object v10, v3

    .line 505
    goto :goto_a

    .line 506
    :cond_18
    move-object v10, v5

    .line 507
    :goto_a
    sget v3, Lf/j;->q0:I

    .line 508
    .line 509
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 510
    .line 511
    .line 512
    move-result v3

    .line 513
    if-eq v3, p2, :cond_19

    .line 514
    .line 515
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/k;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 516
    .line 517
    .line 518
    move-result-object v3

    .line 519
    move-object v11, v3

    .line 520
    goto :goto_b

    .line 521
    :cond_19
    move-object v11, v5

    .line 522
    :goto_b
    sget v3, Lf/j;->n0:I

    .line 523
    .line 524
    invoke-virtual {p1, v3, p2}, Landroidx/appcompat/widget/Z;->n(II)I

    .line 525
    .line 526
    .line 527
    move-result v3

    .line 528
    if-eq v3, p2, :cond_1a

    .line 529
    .line 530
    invoke-virtual {v1, v0, v3}, Landroidx/appcompat/widget/k;->c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    move-object v12, v0

    .line 535
    :goto_c
    move-object v6, p0

    .line 536
    goto :goto_d

    .line 537
    :cond_1a
    move-object v12, v5

    .line 538
    goto :goto_c

    .line 539
    :goto_d
    invoke-direct/range {v6 .. v12}, Landroidx/appcompat/widget/B;->y(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 540
    .line 541
    .line 542
    sget p0, Lf/j;->r0:I

    .line 543
    .line 544
    invoke-virtual {p1, p0}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 545
    .line 546
    .line 547
    move-result p0

    .line 548
    if-eqz p0, :cond_1b

    .line 549
    .line 550
    sget p0, Lf/j;->r0:I

    .line 551
    .line 552
    invoke-virtual {p1, p0}, Landroidx/appcompat/widget/Z;->c(I)Landroid/content/res/ColorStateList;

    .line 553
    .line 554
    .line 555
    move-result-object p0

    .line 556
    iget-object v0, v6, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 557
    .line 558
    invoke-static {v0, p0}, Landroidx/core/widget/i;->e(Landroid/widget/TextView;Landroid/content/res/ColorStateList;)V

    .line 559
    .line 560
    .line 561
    :cond_1b
    sget p0, Lf/j;->s0:I

    .line 562
    .line 563
    invoke-virtual {p1, p0}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 564
    .line 565
    .line 566
    move-result p0

    .line 567
    if-eqz p0, :cond_1c

    .line 568
    .line 569
    sget p0, Lf/j;->s0:I

    .line 570
    .line 571
    invoke-virtual {p1, p0, p2}, Landroidx/appcompat/widget/Z;->k(II)I

    .line 572
    .line 573
    .line 574
    move-result p0

    .line 575
    invoke-static {p0, v5}, Landroidx/appcompat/widget/H;->e(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 576
    .line 577
    .line 578
    move-result-object p0

    .line 579
    iget-object v0, v6, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 580
    .line 581
    invoke-static {v0, p0}, Landroidx/core/widget/i;->f(Landroid/widget/TextView;Landroid/graphics/PorterDuff$Mode;)V

    .line 582
    .line 583
    .line 584
    :cond_1c
    sget p0, Lf/j;->v0:I

    .line 585
    .line 586
    invoke-virtual {p1, p0, p2}, Landroidx/appcompat/widget/Z;->f(II)I

    .line 587
    .line 588
    .line 589
    move-result p0

    .line 590
    sget v0, Lf/j;->w0:I

    .line 591
    .line 592
    invoke-virtual {p1, v0, p2}, Landroidx/appcompat/widget/Z;->f(II)I

    .line 593
    .line 594
    .line 595
    move-result v0

    .line 596
    sget v1, Lf/j;->x0:I

    .line 597
    .line 598
    invoke-virtual {p1, v1}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 599
    .line 600
    .line 601
    move-result v1

    .line 602
    if-eqz v1, :cond_1e

    .line 603
    .line 604
    sget v1, Lf/j;->x0:I

    .line 605
    .line 606
    invoke-virtual {p1, v1}, Landroidx/appcompat/widget/Z;->w(I)Landroid/util/TypedValue;

    .line 607
    .line 608
    .line 609
    move-result-object v1

    .line 610
    if-eqz v1, :cond_1d

    .line 611
    .line 612
    iget v3, v1, Landroid/util/TypedValue;->type:I

    .line 613
    .line 614
    const/4 v4, 0x5

    .line 615
    if-ne v3, v4, :cond_1d

    .line 616
    .line 617
    iget v3, v1, Landroid/util/TypedValue;->data:I

    .line 618
    .line 619
    invoke-static {v3}, LM/i;->a(I)I

    .line 620
    .line 621
    .line 622
    move-result v3

    .line 623
    iget v1, v1, Landroid/util/TypedValue;->data:I

    .line 624
    .line 625
    invoke-static {v1}, Landroid/util/TypedValue;->complexToFloat(I)F

    .line 626
    .line 627
    .line 628
    move-result v1

    .line 629
    goto :goto_e

    .line 630
    :cond_1d
    sget v1, Lf/j;->x0:I

    .line 631
    .line 632
    invoke-virtual {p1, v1, p2}, Landroidx/appcompat/widget/Z;->f(II)I

    .line 633
    .line 634
    .line 635
    move-result v1

    .line 636
    int-to-float v1, v1

    .line 637
    move v3, p2

    .line 638
    goto :goto_e

    .line 639
    :cond_1e
    move v3, p2

    .line 640
    move v1, v2

    .line 641
    :goto_e
    invoke-virtual {p1}, Landroidx/appcompat/widget/Z;->x()V

    .line 642
    .line 643
    .line 644
    if-eq p0, p2, :cond_1f

    .line 645
    .line 646
    iget-object p1, v6, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 647
    .line 648
    invoke-static {p1, p0}, Landroidx/core/widget/i;->g(Landroid/widget/TextView;I)V

    .line 649
    .line 650
    .line 651
    :cond_1f
    if-eq v0, p2, :cond_20

    .line 652
    .line 653
    iget-object p0, v6, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 654
    .line 655
    invoke-static {p0, v0}, Landroidx/core/widget/i;->h(Landroid/widget/TextView;I)V

    .line 656
    .line 657
    .line 658
    :cond_20
    cmpl-float p0, v1, v2

    .line 659
    .line 660
    if-eqz p0, :cond_22

    .line 661
    .line 662
    if-ne v3, p2, :cond_21

    .line 663
    .line 664
    iget-object p0, v6, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 665
    .line 666
    float-to-int p1, v1

    .line 667
    invoke-static {p0, p1}, Landroidx/core/widget/i;->i(Landroid/widget/TextView;I)V

    .line 668
    .line 669
    .line 670
    return-void

    .line 671
    :cond_21
    iget-object p0, v6, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 672
    .line 673
    invoke-static {p0, v3, v1}, Landroidx/core/widget/i;->j(Landroid/widget/TextView;IF)V

    .line 674
    .line 675
    .line 676
    :cond_22
    return-void
.end method

.method n(Ljava/lang/ref/WeakReference;Landroid/graphics/Typeface;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/widget/B;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/widget/TextView;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget v0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 22
    .line 23
    new-instance v1, Landroidx/appcompat/widget/B$b;

    .line 24
    .line 25
    invoke-direct {v1, p0, p1, p2, v0}, Landroidx/appcompat/widget/B$b;-><init>(Landroidx/appcompat/widget/B;Landroid/widget/TextView;Landroid/graphics/Typeface;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget p0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 33
    .line 34
    invoke-virtual {p1, p2, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method o(ZIIII)V
    .locals 0

    .line 1
    sget-boolean p1, Landroidx/appcompat/widget/g0;->a:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/appcompat/widget/B;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method p()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/B;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method q(Landroid/content/Context;I)V
    .locals 3

    .line 1
    sget-object v0, Lf/j;->B2:[I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Landroidx/appcompat/widget/Z;->t(Landroid/content/Context;I[I)Landroidx/appcompat/widget/Z;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    sget v0, Lf/j;->Q2:I

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget v0, Lf/j;->Q2:I

    .line 17
    .line 18
    invoke-virtual {p2, v0, v1}, Landroidx/appcompat/widget/Z;->a(IZ)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/B;->s(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    sget v0, Lf/j;->C2:I

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sget v0, Lf/j;->C2:I

    .line 34
    .line 35
    const/4 v2, -0x1

    .line 36
    invoke-virtual {p2, v0, v2}, Landroidx/appcompat/widget/Z;->f(II)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/appcompat/widget/B;->C(Landroid/content/Context;Landroidx/appcompat/widget/Z;)V

    .line 49
    .line 50
    .line 51
    sget p1, Lf/j;->P2:I

    .line 52
    .line 53
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/Z;->s(I)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    sget p1, Lf/j;->P2:I

    .line 60
    .line 61
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/Z;->o(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    iget-object v0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 68
    .line 69
    invoke-static {v0, p1}, Landroidx/appcompat/widget/B$d;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    :cond_2
    invoke-virtual {p2}, Landroidx/appcompat/widget/Z;->x()V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Landroidx/appcompat/widget/B;->l:Landroid/graphics/Typeface;

    .line 76
    .line 77
    if-eqz p1, :cond_3

    .line 78
    .line 79
    iget-object p2, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 80
    .line 81
    iget p0, p0, Landroidx/appcompat/widget/B;->j:I

    .line 82
    .line 83
    invoke-virtual {p2, p1, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 84
    .line 85
    .line 86
    :cond_3
    return-void
.end method

.method r(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V
    .locals 1

    .line 1
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v0, 0x1e

    .line 4
    .line 5
    if-ge p0, v0, :cond_0

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p3, p0}, LQ/a;->e(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method s(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method t(IIII)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/appcompat/widget/D;->p(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method u([II)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/widget/D;->q([II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method v(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/B;->i:Landroidx/appcompat/widget/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/D;->r(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method w(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/appcompat/widget/X;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/appcompat/widget/X;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 13
    .line 14
    iput-object p1, v0, Landroidx/appcompat/widget/X;->a:Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Landroidx/appcompat/widget/X;->d:Z

    .line 22
    .line 23
    invoke-direct {p0}, Landroidx/appcompat/widget/B;->z()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method x(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/appcompat/widget/X;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/appcompat/widget/X;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/B;->h:Landroidx/appcompat/widget/X;

    .line 13
    .line 14
    iput-object p1, v0, Landroidx/appcompat/widget/X;->b:Landroid/graphics/PorterDuff$Mode;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Landroidx/appcompat/widget/X;->c:Z

    .line 22
    .line 23
    invoke-direct {p0}, Landroidx/appcompat/widget/B;->z()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
