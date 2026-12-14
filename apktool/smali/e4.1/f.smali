.class public final Le4/f;
.super Landroid/graphics/drawable/LayerDrawable;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le4/f$a;
    }
.end annotation


# static fields
.field public static final r:Le4/f$a;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/graphics/drawable/Drawable;

.field private final c:Ljava/util/List;

.field private final d:Le4/a;

.field private final e:Le4/b;

.field private final f:Le4/c;

.field private final i:Landroid/graphics/drawable/Drawable;

.field private final n:Ljava/util/List;

.field private final o:Le4/i;

.field private p:Lh4/h;

.field private q:Lh4/j;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Le4/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Le4/f$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Le4/f;->r:Le4/f$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V
    .locals 9

    move-object/from16 v7, p8

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outerShadows"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "innerShadows"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Le4/f;->r:Le4/f$a;

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move-object v5, p6

    move-object/from16 v6, p7

    move-object/from16 v8, p9

    invoke-static/range {v0 .. v8}, Le4/f$a;->a(Le4/f$a;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;)[Landroid/graphics/drawable/Drawable;

    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 6
    iput-object p1, p0, Le4/f;->a:Landroid/content/Context;

    .line 7
    iput-object p2, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 8
    iput-object p3, p0, Le4/f;->c:Ljava/util/List;

    .line 9
    iput-object p4, p0, Le4/f;->d:Le4/a;

    .line 10
    iput-object p5, p0, Le4/f;->e:Le4/b;

    .line 11
    iput-object p6, p0, Le4/f;->f:Le4/c;

    .line 12
    iput-object v6, p0, Le4/f;->i:Landroid/graphics/drawable/Drawable;

    .line 13
    iput-object v7, p0, Le4/f;->n:Ljava/util/List;

    .line 14
    iput-object v8, p0, Le4/f;->o:Le4/i;

    move-object/from16 p1, p10

    .line 15
    iput-object p1, p0, Le4/f;->p:Lh4/h;

    move-object/from16 p1, p11

    .line 16
    iput-object p1, p0, Le4/f;->q:Lh4/j;

    const/4 p1, 0x1

    .line 17
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/LayerDrawable;->setPaddingMode(I)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p13, p12, 0x2

    const/4 v0, 0x0

    if-eqz p13, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p13, p12, 0x4

    if-eqz p13, :cond_1

    .line 1
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    move-result-object p3

    :cond_1
    and-int/lit8 p13, p12, 0x8

    if-eqz p13, :cond_2

    move-object p4, v0

    :cond_2
    and-int/lit8 p13, p12, 0x10

    if-eqz p13, :cond_3

    move-object p5, v0

    :cond_3
    and-int/lit8 p13, p12, 0x20

    if-eqz p13, :cond_4

    move-object p6, v0

    :cond_4
    and-int/lit8 p13, p12, 0x40

    if-eqz p13, :cond_5

    move-object p7, v0

    :cond_5
    and-int/lit16 p13, p12, 0x80

    if-eqz p13, :cond_6

    .line 2
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    move-result-object p8

    :cond_6
    and-int/lit16 p13, p12, 0x100

    if-eqz p13, :cond_7

    move-object p9, v0

    :cond_7
    and-int/lit16 p13, p12, 0x200

    if-eqz p13, :cond_8

    move-object p10, v0

    :cond_8
    and-int/lit16 p12, p12, 0x400

    if-eqz p12, :cond_9

    move-object p11, v0

    .line 3
    :cond_9
    invoke-direct/range {p0 .. p11}, Le4/f;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V

    return-void
.end method


# virtual methods
.method public final a()Le4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->d:Le4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Le4/b;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->e:Le4/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Le4/c;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->f:Le4/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lh4/h;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->p:Lh4/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Lh4/j;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->q:Lh4/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOutline(Landroid/graphics/Outline;)V
    .locals 14

    .line 1
    const-string v0, "outline"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Le4/f;->q:Lh4/j;

    .line 7
    .line 8
    if-eqz v0, :cond_c

    .line 9
    .line 10
    invoke-virtual {v0}, Lh4/j;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_c

    .line 16
    .line 17
    new-instance v0, Landroid/graphics/Path;

    .line 18
    .line 19
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Le4/f;->q:Lh4/j;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    iget-object v5, p0, Le4/f;->a:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    int-to-float v6, v6

    .line 42
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v7}, Landroid/graphics/Rect;->height()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    int-to-float v7, v7

    .line 51
    invoke-virtual {v2, v4, v5, v6, v7}, Lh4/j;->c(ILandroid/content/Context;FF)Lh4/p;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v2, v3

    .line 57
    :goto_0
    iget-object v4, p0, Le4/f;->p:Lh4/h;

    .line 58
    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    iget-object v5, p0, Le4/f;->a:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v4, v3, v5}, Lh4/h;->a(ILandroid/content/Context;)Landroid/graphics/RectF;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    :cond_1
    if-eqz v2, :cond_a

    .line 72
    .line 73
    new-instance v4, Landroid/graphics/RectF;

    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-direct {v4, p0}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 83
    .line 84
    invoke-virtual {v2}, Lh4/p;->c()Lh4/q;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {v5}, Lh4/q;->a()F

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    const/4 v6, 0x0

    .line 93
    if-eqz v3, :cond_2

    .line 94
    .line 95
    iget v7, v3, Landroid/graphics/RectF;->left:F

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    move v7, v6

    .line 99
    :goto_1
    add-float/2addr v5, v7

    .line 100
    invoke-virtual {p0, v5}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    invoke-virtual {v2}, Lh4/p;->c()Lh4/q;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-virtual {v7}, Lh4/q;->b()F

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-eqz v3, :cond_3

    .line 113
    .line 114
    iget v8, v3, Landroid/graphics/RectF;->top:F

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_3
    move v8, v6

    .line 118
    :goto_2
    add-float/2addr v7, v8

    .line 119
    invoke-virtual {p0, v7}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    invoke-virtual {v2}, Lh4/p;->d()Lh4/q;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-virtual {v8}, Lh4/q;->a()F

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-eqz v3, :cond_4

    .line 132
    .line 133
    iget v9, v3, Landroid/graphics/RectF;->right:F

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_4
    move v9, v6

    .line 137
    :goto_3
    add-float/2addr v8, v9

    .line 138
    invoke-virtual {p0, v8}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    invoke-virtual {v2}, Lh4/p;->d()Lh4/q;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    invoke-virtual {v9}, Lh4/q;->b()F

    .line 147
    .line 148
    .line 149
    move-result v9

    .line 150
    if-eqz v3, :cond_5

    .line 151
    .line 152
    iget v10, v3, Landroid/graphics/RectF;->top:F

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_5
    move v10, v6

    .line 156
    :goto_4
    add-float/2addr v9, v10

    .line 157
    invoke-virtual {p0, v9}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 158
    .line 159
    .line 160
    move-result v9

    .line 161
    invoke-virtual {v2}, Lh4/p;->b()Lh4/q;

    .line 162
    .line 163
    .line 164
    move-result-object v10

    .line 165
    invoke-virtual {v10}, Lh4/q;->a()F

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    if-eqz v3, :cond_6

    .line 170
    .line 171
    iget v11, v3, Landroid/graphics/RectF;->right:F

    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_6
    move v11, v6

    .line 175
    :goto_5
    add-float/2addr v10, v11

    .line 176
    invoke-virtual {p0, v10}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 177
    .line 178
    .line 179
    move-result v10

    .line 180
    invoke-virtual {v2}, Lh4/p;->b()Lh4/q;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    invoke-virtual {v11}, Lh4/q;->b()F

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-eqz v3, :cond_7

    .line 189
    .line 190
    iget v12, v3, Landroid/graphics/RectF;->bottom:F

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_7
    move v12, v6

    .line 194
    :goto_6
    add-float/2addr v11, v12

    .line 195
    invoke-virtual {p0, v11}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 196
    .line 197
    .line 198
    move-result v11

    .line 199
    invoke-virtual {v2}, Lh4/p;->a()Lh4/q;

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    invoke-virtual {v12}, Lh4/q;->a()F

    .line 204
    .line 205
    .line 206
    move-result v12

    .line 207
    if-eqz v3, :cond_8

    .line 208
    .line 209
    iget v13, v3, Landroid/graphics/RectF;->left:F

    .line 210
    .line 211
    goto :goto_7

    .line 212
    :cond_8
    move v13, v6

    .line 213
    :goto_7
    add-float/2addr v12, v13

    .line 214
    invoke-virtual {p0, v12}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 215
    .line 216
    .line 217
    move-result v12

    .line 218
    invoke-virtual {v2}, Lh4/p;->a()Lh4/q;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v2}, Lh4/q;->b()F

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eqz v3, :cond_9

    .line 227
    .line 228
    iget v6, v3, Landroid/graphics/RectF;->bottom:F

    .line 229
    .line 230
    :cond_9
    add-float/2addr v2, v6

    .line 231
    invoke-virtual {p0, v2}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 232
    .line 233
    .line 234
    move-result p0

    .line 235
    const/16 v2, 0x8

    .line 236
    .line 237
    new-array v2, v2, [F

    .line 238
    .line 239
    const/4 v3, 0x0

    .line 240
    aput v5, v2, v3

    .line 241
    .line 242
    aput v7, v2, v1

    .line 243
    .line 244
    const/4 v1, 0x2

    .line 245
    aput v8, v2, v1

    .line 246
    .line 247
    const/4 v1, 0x3

    .line 248
    aput v9, v2, v1

    .line 249
    .line 250
    const/4 v1, 0x4

    .line 251
    aput v10, v2, v1

    .line 252
    .line 253
    const/4 v1, 0x5

    .line 254
    aput v11, v2, v1

    .line 255
    .line 256
    const/4 v1, 0x6

    .line 257
    aput v12, v2, v1

    .line 258
    .line 259
    const/4 v1, 0x7

    .line 260
    aput p0, v2, v1

    .line 261
    .line 262
    sget-object p0, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 263
    .line 264
    invoke-virtual {v0, v4, v2, p0}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 265
    .line 266
    .line 267
    :cond_a
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 268
    .line 269
    const/16 v1, 0x1e

    .line 270
    .line 271
    if-lt p0, v1, :cond_b

    .line 272
    .line 273
    invoke-static {p1, v0}, Le4/e;->a(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    .line 274
    .line 275
    .line 276
    return-void

    .line 277
    :cond_b
    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :cond_c
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    invoke-virtual {p1, p0}, Landroid/graphics/Outline;->setRect(Landroid/graphics/Rect;)V

    .line 286
    .line 287
    .line 288
    return-void
.end method

.method public final h()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()Le4/i;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/f;->o:Le4/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j(Lh4/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le4/f;->p:Lh4/h;

    .line 2
    .line 3
    return-void
.end method

.method public final k(Lh4/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le4/f;->q:Lh4/j;

    .line 2
    .line 3
    return-void
.end method

.method public final l(Le4/a;)Le4/f;
    .locals 12

    .line 1
    new-instance v0, Le4/f;

    .line 2
    .line 3
    iget-object v1, p0, Le4/f;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    iget-object v3, p0, Le4/f;->c:Ljava/util/List;

    .line 8
    .line 9
    iget-object v5, p0, Le4/f;->e:Le4/b;

    .line 10
    .line 11
    iget-object v6, p0, Le4/f;->f:Le4/c;

    .line 12
    .line 13
    iget-object v7, p0, Le4/f;->i:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v8, p0, Le4/f;->n:Ljava/util/List;

    .line 16
    .line 17
    iget-object v9, p0, Le4/f;->o:Le4/i;

    .line 18
    .line 19
    iget-object v10, p0, Le4/f;->p:Lh4/h;

    .line 20
    .line 21
    iget-object v11, p0, Le4/f;->q:Lh4/j;

    .line 22
    .line 23
    move-object v4, p1

    .line 24
    invoke-direct/range {v0 .. v11}, Le4/f;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public final m(Le4/b;)Le4/f;
    .locals 12

    .line 1
    new-instance v0, Le4/f;

    .line 2
    .line 3
    iget-object v1, p0, Le4/f;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    iget-object v3, p0, Le4/f;->c:Ljava/util/List;

    .line 8
    .line 9
    iget-object v4, p0, Le4/f;->d:Le4/a;

    .line 10
    .line 11
    iget-object v6, p0, Le4/f;->f:Le4/c;

    .line 12
    .line 13
    iget-object v7, p0, Le4/f;->i:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    iget-object v8, p0, Le4/f;->n:Ljava/util/List;

    .line 16
    .line 17
    iget-object v9, p0, Le4/f;->o:Le4/i;

    .line 18
    .line 19
    iget-object v10, p0, Le4/f;->p:Lh4/h;

    .line 20
    .line 21
    iget-object v11, p0, Le4/f;->q:Lh4/j;

    .line 22
    .line 23
    move-object v5, p1

    .line 24
    invoke-direct/range {v0 .. v11}, Le4/f;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public final n(Le4/c;)Le4/f;
    .locals 13

    .line 1
    const-string v0, "border"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Le4/f;

    .line 7
    .line 8
    iget-object v2, p0, Le4/f;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v3, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    iget-object v4, p0, Le4/f;->c:Ljava/util/List;

    .line 13
    .line 14
    iget-object v5, p0, Le4/f;->d:Le4/a;

    .line 15
    .line 16
    iget-object v6, p0, Le4/f;->e:Le4/b;

    .line 17
    .line 18
    iget-object v8, p0, Le4/f;->i:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    iget-object v9, p0, Le4/f;->n:Ljava/util/List;

    .line 21
    .line 22
    iget-object v10, p0, Le4/f;->o:Le4/i;

    .line 23
    .line 24
    iget-object v11, p0, Le4/f;->p:Lh4/h;

    .line 25
    .line 26
    iget-object v12, p0, Le4/f;->q:Lh4/j;

    .line 27
    .line 28
    move-object v7, p1

    .line 29
    invoke-direct/range {v1 .. v12}, Le4/f;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public final o(Landroid/graphics/drawable/Drawable;)Le4/f;
    .locals 12

    .line 1
    new-instance v0, Le4/f;

    .line 2
    .line 3
    iget-object v1, p0, Le4/f;->a:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    iget-object v3, p0, Le4/f;->c:Ljava/util/List;

    .line 8
    .line 9
    iget-object v4, p0, Le4/f;->d:Le4/a;

    .line 10
    .line 11
    iget-object v5, p0, Le4/f;->e:Le4/b;

    .line 12
    .line 13
    iget-object v6, p0, Le4/f;->f:Le4/c;

    .line 14
    .line 15
    iget-object v8, p0, Le4/f;->n:Ljava/util/List;

    .line 16
    .line 17
    iget-object v9, p0, Le4/f;->o:Le4/i;

    .line 18
    .line 19
    iget-object v10, p0, Le4/f;->p:Lh4/h;

    .line 20
    .line 21
    iget-object v11, p0, Le4/f;->q:Lh4/j;

    .line 22
    .line 23
    move-object v7, p1

    .line 24
    invoke-direct/range {v0 .. v11}, Le4/f;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public final p(Le4/i;)Le4/f;
    .locals 13

    .line 1
    const-string v0, "outline"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Le4/f;

    .line 7
    .line 8
    iget-object v2, p0, Le4/f;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v3, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    iget-object v4, p0, Le4/f;->c:Ljava/util/List;

    .line 13
    .line 14
    iget-object v5, p0, Le4/f;->d:Le4/a;

    .line 15
    .line 16
    iget-object v6, p0, Le4/f;->e:Le4/b;

    .line 17
    .line 18
    iget-object v7, p0, Le4/f;->f:Le4/c;

    .line 19
    .line 20
    iget-object v8, p0, Le4/f;->i:Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    iget-object v9, p0, Le4/f;->n:Ljava/util/List;

    .line 23
    .line 24
    iget-object v11, p0, Le4/f;->p:Lh4/h;

    .line 25
    .line 26
    iget-object v12, p0, Le4/f;->q:Lh4/j;

    .line 27
    .line 28
    move-object v10, p1

    .line 29
    invoke-direct/range {v1 .. v12}, Le4/f;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public final q(Ljava/util/List;Ljava/util/List;)Le4/f;
    .locals 13

    .line 1
    const-string v0, "outerShadows"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "innerShadows"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Le4/f;

    .line 12
    .line 13
    iget-object v2, p0, Le4/f;->a:Landroid/content/Context;

    .line 14
    .line 15
    iget-object v3, p0, Le4/f;->b:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    iget-object v5, p0, Le4/f;->d:Le4/a;

    .line 18
    .line 19
    iget-object v6, p0, Le4/f;->e:Le4/b;

    .line 20
    .line 21
    iget-object v7, p0, Le4/f;->f:Le4/c;

    .line 22
    .line 23
    iget-object v8, p0, Le4/f;->i:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    iget-object v10, p0, Le4/f;->o:Le4/i;

    .line 26
    .line 27
    iget-object v11, p0, Le4/f;->p:Lh4/h;

    .line 28
    .line 29
    iget-object v12, p0, Le4/f;->q:Lh4/j;

    .line 30
    .line 31
    move-object v4, p1

    .line 32
    move-object v9, p2

    .line 33
    invoke-direct/range {v1 .. v12}, Le4/f;-><init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/a;Le4/b;Le4/c;Landroid/graphics/drawable/Drawable;Ljava/util/List;Le4/i;Lh4/h;Lh4/j;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method
