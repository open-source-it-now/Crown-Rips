.class public final Le4/c;
.super Landroid/graphics/drawable/Drawable;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le4/c$a;
    }
.end annotation


# static fields
.field static final synthetic z:[Lkotlin/reflect/k;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/facebook/react/uimanager/V;

.field private c:Lh4/j;

.field private d:Lh4/h;

.field private final e:LA8/d;

.field private f:[Ljava/lang/Integer;

.field private g:Lh4/m;

.field private h:Lh4/p;

.field private i:I

.field private final j:F

.field private k:Landroid/graphics/Path;

.field private final l:Landroid/graphics/Paint;

.field private m:Z

.field private n:Landroid/graphics/Path;

.field private o:Landroid/graphics/Path;

.field private p:Landroid/graphics/Path;

.field private q:Landroid/graphics/Path;

.field private r:Landroid/graphics/Path;

.field private s:Landroid/graphics/PointF;

.field private t:Landroid/graphics/PointF;

.field private u:Landroid/graphics/PointF;

.field private v:Landroid/graphics/PointF;

.field private w:Landroid/graphics/RectF;

.field private x:Landroid/graphics/RectF;

.field private y:Landroid/graphics/RectF;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/r;

    .line 2
    .line 3
    const-class v1, Le4/c;

    .line 4
    .line 5
    const-string v2, "borderStyle"

    .line 6
    .line 7
    const-string v3, "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/r;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/F;->d(Lkotlin/jvm/internal/q;)Lkotlin/reflect/i;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    new-array v1, v1, [Lkotlin/reflect/k;

    .line 19
    .line 20
    aput-object v0, v1, v4

    .line 21
    .line 22
    sput-object v1, Le4/c;->z:[Lkotlin/reflect/k;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/facebook/react/uimanager/V;Lh4/j;Lh4/h;Lh4/k;)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Le4/c;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Le4/c;->b:Lcom/facebook/react/uimanager/V;

    .line 12
    .line 13
    iput-object p3, p0, Le4/c;->c:Lh4/j;

    .line 14
    .line 15
    iput-object p4, p0, Le4/c;->d:Lh4/h;

    .line 16
    .line 17
    invoke-direct {p0, p5}, Le4/c;->m(Ljava/lang/Object;)LA8/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Le4/c;->e:LA8/d;

    .line 22
    .line 23
    new-instance v0, Lh4/m;

    .line 24
    .line 25
    const/16 v5, 0xf

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-direct/range {v0 .. v6}, Lh4/m;-><init>(IIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Le4/c;->g:Lh4/m;

    .line 36
    .line 37
    const/16 p1, 0xff

    .line 38
    .line 39
    iput p1, p0, Le4/c;->i:I

    .line 40
    .line 41
    const p1, 0x3f4ccccd    # 0.8f

    .line 42
    .line 43
    .line 44
    iput p1, p0, Le4/c;->j:F

    .line 45
    .line 46
    new-instance p1, Landroid/graphics/Paint;

    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Le4/c;->l:Landroid/graphics/Paint;

    .line 53
    .line 54
    iput-boolean p2, p0, Le4/c;->m:Z

    .line 55
    .line 56
    return-void
.end method

.method public static final synthetic a(Le4/c;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Le4/c;->m:Z

    .line 2
    .line 3
    return-void
.end method

.method private final b()Landroid/graphics/RectF;
    .locals 6

    .line 1
    iget-object v0, p0, Le4/c;->d:Lh4/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iget-object p0, p0, Le4/c;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v0, v2, p0}, Lh4/h;->a(ILandroid/content/Context;)Landroid/graphics/RectF;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_4

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/RectF;

    .line 19
    .line 20
    iget v2, p0, Landroid/graphics/RectF;->left:F

    .line 21
    .line 22
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    move v2, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object v2, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 31
    .line 32
    iget v3, p0, Landroid/graphics/RectF;->left:F

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    :goto_0
    iget v3, p0, Landroid/graphics/RectF;->top:F

    .line 39
    .line 40
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    move v3, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    sget-object v3, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 49
    .line 50
    iget v4, p0, Landroid/graphics/RectF;->top:F

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    :goto_1
    iget v4, p0, Landroid/graphics/RectF;->right:F

    .line 57
    .line 58
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    move v4, v1

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    sget-object v4, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 67
    .line 68
    iget v5, p0, Landroid/graphics/RectF;->right:F

    .line 69
    .line 70
    invoke-virtual {v4, v5}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    :goto_2
    iget v5, p0, Landroid/graphics/RectF;->bottom:F

    .line 75
    .line 76
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_3

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    sget-object v1, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 84
    .line 85
    iget p0, p0, Landroid/graphics/RectF;->bottom:F

    .line 86
    .line 87
    invoke-virtual {v1, p0}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    :goto_3
    invoke-direct {v0, v2, v3, v4, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 92
    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_4
    new-instance p0, Landroid/graphics/RectF;

    .line 96
    .line 97
    invoke-direct {p0, v1, v1, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 98
    .line 99
    .line 100
    return-object p0
.end method

.method private final c(Landroid/graphics/Canvas;IFFFFFFFF)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    new-instance v0, Landroid/graphics/Path;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Le4/c;->l:Landroid/graphics/Paint;

    .line 16
    .line 17
    iget v1, p0, Le4/c;->i:I

    .line 18
    .line 19
    invoke-direct {p0, p2, v1}, Le4/c;->n(II)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 27
    .line 28
    if-eqz p2, :cond_2

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/graphics/Path;->reset()V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object p2, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 38
    .line 39
    .line 40
    :cond_3
    iget-object p2, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 41
    .line 42
    if-eqz p2, :cond_4

    .line 43
    .line 44
    invoke-virtual {p2, p5, p6}, Landroid/graphics/Path;->lineTo(FF)V

    .line 45
    .line 46
    .line 47
    :cond_4
    iget-object p2, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 48
    .line 49
    if-eqz p2, :cond_5

    .line 50
    .line 51
    invoke-virtual {p2, p7, p8}, Landroid/graphics/Path;->lineTo(FF)V

    .line 52
    .line 53
    .line 54
    :cond_5
    iget-object p2, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 55
    .line 56
    if-eqz p2, :cond_6

    .line 57
    .line 58
    invoke-virtual {p2, p9, p10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 59
    .line 60
    .line 61
    :cond_6
    iget-object p2, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 62
    .line 63
    if-eqz p2, :cond_7

    .line 64
    .line 65
    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 66
    .line 67
    .line 68
    :cond_7
    iget-object p2, p0, Le4/c;->k:Landroid/graphics/Path;

    .line 69
    .line 70
    if-eqz p2, :cond_8

    .line 71
    .line 72
    iget-object p0, p0, Le4/c;->l:Landroid/graphics/Paint;

    .line 73
    .line 74
    invoke-virtual {p1, p2, p0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 75
    .line 76
    .line 77
    :cond_8
    :goto_0
    return-void
.end method

.method private final d(Landroid/graphics/Canvas;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    invoke-direct {v0}, Le4/c;->b()Landroid/graphics/RectF;

    .line 6
    .line 7
    .line 8
    move-result-object v10

    .line 9
    iget v1, v10, Landroid/graphics/RectF;->left:F

    .line 10
    .line 11
    invoke-static {v1}, Lz8/a;->c(F)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget v2, v10, Landroid/graphics/RectF;->top:F

    .line 16
    .line 17
    invoke-static {v2}, Lz8/a;->c(F)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget v3, v10, Landroid/graphics/RectF;->right:F

    .line 22
    .line 23
    invoke-static {v3}, Lz8/a;->c(F)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget v4, v10, Landroid/graphics/RectF;->bottom:F

    .line 28
    .line 29
    invoke-static {v4}, Lz8/a;->c(F)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-gtz v1, :cond_0

    .line 34
    .line 35
    if-gtz v3, :cond_0

    .line 36
    .line 37
    if-gtz v2, :cond_0

    .line 38
    .line 39
    if-lez v4, :cond_f

    .line 40
    .line 41
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 42
    .line 43
    .line 44
    move-result-object v11

    .line 45
    const-string v5, "getBounds(...)"

    .line 46
    .line 47
    invoke-static {v11, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget v12, v11, Landroid/graphics/Rect;->left:I

    .line 51
    .line 52
    iget v13, v11, Landroid/graphics/Rect;->top:I

    .line 53
    .line 54
    iget-object v5, v0, Le4/c;->g:Lh4/m;

    .line 55
    .line 56
    invoke-virtual {v5}, Lh4/m;->b()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    iget-object v6, v0, Le4/c;->g:Lh4/m;

    .line 61
    .line 62
    invoke-virtual {v6}, Lh4/m;->d()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    iget-object v7, v0, Le4/c;->g:Lh4/m;

    .line 67
    .line 68
    invoke-virtual {v7}, Lh4/m;->c()I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    iget-object v8, v0, Le4/c;->g:Lh4/m;

    .line 73
    .line 74
    invoke-virtual {v8}, Lh4/m;->a()I

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    invoke-direct/range {v0 .. v8}, Le4/c;->f(IIIIIIII)I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    move v14, v1

    .line 83
    move v15, v2

    .line 84
    move/from16 v16, v3

    .line 85
    .line 86
    move/from16 v17, v4

    .line 87
    .line 88
    if-eqz v5, :cond_10

    .line 89
    .line 90
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_f

    .line 95
    .line 96
    iget v1, v11, Landroid/graphics/Rect;->right:I

    .line 97
    .line 98
    iget v2, v11, Landroid/graphics/Rect;->bottom:I

    .line 99
    .line 100
    iget-object v3, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 101
    .line 102
    iget v4, v0, Le4/c;->i:I

    .line 103
    .line 104
    invoke-direct {v0, v5, v4}, Le4/c;->n(II)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 109
    .line 110
    .line 111
    iget-object v3, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 112
    .line 113
    sget-object v4, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 114
    .line 115
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 116
    .line 117
    .line 118
    new-instance v3, Landroid/graphics/Path;

    .line 119
    .line 120
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 121
    .line 122
    .line 123
    iput-object v3, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 124
    .line 125
    if-lez v14, :cond_3

    .line 126
    .line 127
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 128
    .line 129
    .line 130
    iget v3, v10, Landroid/graphics/RectF;->left:F

    .line 131
    .line 132
    invoke-static {v3}, Lz8/a;->c(F)I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    invoke-direct {v0, v3}, Le4/c;->v(I)V

    .line 137
    .line 138
    .line 139
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 140
    .line 141
    int-to-float v5, v3

    .line 142
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 143
    .line 144
    .line 145
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 146
    .line 147
    if-eqz v4, :cond_1

    .line 148
    .line 149
    div-int/lit8 v5, v3, 0x2

    .line 150
    .line 151
    add-int/2addr v5, v12

    .line 152
    int-to-float v5, v5

    .line 153
    int-to-float v6, v13

    .line 154
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 155
    .line 156
    .line 157
    :cond_1
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 158
    .line 159
    if-eqz v4, :cond_2

    .line 160
    .line 161
    div-int/lit8 v3, v3, 0x2

    .line 162
    .line 163
    add-int/2addr v3, v12

    .line 164
    int-to-float v3, v3

    .line 165
    int-to-float v5, v2

    .line 166
    invoke-virtual {v4, v3, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 167
    .line 168
    .line 169
    :cond_2
    iget-object v3, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 170
    .line 171
    if-eqz v3, :cond_3

    .line 172
    .line 173
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 174
    .line 175
    invoke-virtual {v9, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    if-lez v15, :cond_7

    .line 179
    .line 180
    iget-object v3, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 181
    .line 182
    if-eqz v3, :cond_4

    .line 183
    .line 184
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 185
    .line 186
    .line 187
    :cond_4
    iget v3, v10, Landroid/graphics/RectF;->top:F

    .line 188
    .line 189
    invoke-static {v3}, Lz8/a;->c(F)I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    invoke-direct {v0, v3}, Le4/c;->v(I)V

    .line 194
    .line 195
    .line 196
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 197
    .line 198
    int-to-float v5, v3

    .line 199
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 200
    .line 201
    .line 202
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 203
    .line 204
    if-eqz v4, :cond_5

    .line 205
    .line 206
    int-to-float v5, v12

    .line 207
    div-int/lit8 v6, v3, 0x2

    .line 208
    .line 209
    add-int/2addr v6, v13

    .line 210
    int-to-float v6, v6

    .line 211
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 212
    .line 213
    .line 214
    :cond_5
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 215
    .line 216
    if-eqz v4, :cond_6

    .line 217
    .line 218
    int-to-float v5, v1

    .line 219
    div-int/lit8 v3, v3, 0x2

    .line 220
    .line 221
    add-int/2addr v3, v13

    .line 222
    int-to-float v3, v3

    .line 223
    invoke-virtual {v4, v5, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 224
    .line 225
    .line 226
    :cond_6
    iget-object v3, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 227
    .line 228
    if-eqz v3, :cond_7

    .line 229
    .line 230
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 231
    .line 232
    invoke-virtual {v9, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    if-lez v16, :cond_b

    .line 236
    .line 237
    iget-object v3, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 238
    .line 239
    if-eqz v3, :cond_8

    .line 240
    .line 241
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 242
    .line 243
    .line 244
    :cond_8
    iget v3, v10, Landroid/graphics/RectF;->right:F

    .line 245
    .line 246
    invoke-static {v3}, Lz8/a;->c(F)I

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    invoke-direct {v0, v3}, Le4/c;->v(I)V

    .line 251
    .line 252
    .line 253
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 254
    .line 255
    int-to-float v5, v3

    .line 256
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 257
    .line 258
    .line 259
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 260
    .line 261
    if-eqz v4, :cond_9

    .line 262
    .line 263
    div-int/lit8 v5, v3, 0x2

    .line 264
    .line 265
    sub-int v5, v1, v5

    .line 266
    .line 267
    int-to-float v5, v5

    .line 268
    int-to-float v6, v13

    .line 269
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 270
    .line 271
    .line 272
    :cond_9
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 273
    .line 274
    if-eqz v4, :cond_a

    .line 275
    .line 276
    div-int/lit8 v3, v3, 0x2

    .line 277
    .line 278
    sub-int v3, v1, v3

    .line 279
    .line 280
    int-to-float v3, v3

    .line 281
    int-to-float v5, v2

    .line 282
    invoke-virtual {v4, v3, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 283
    .line 284
    .line 285
    :cond_a
    iget-object v3, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 286
    .line 287
    if-eqz v3, :cond_b

    .line 288
    .line 289
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 290
    .line 291
    invoke-virtual {v9, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 292
    .line 293
    .line 294
    :cond_b
    if-lez v17, :cond_f

    .line 295
    .line 296
    iget-object v3, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 297
    .line 298
    if-eqz v3, :cond_c

    .line 299
    .line 300
    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    .line 301
    .line 302
    .line 303
    :cond_c
    iget v3, v10, Landroid/graphics/RectF;->bottom:F

    .line 304
    .line 305
    invoke-static {v3}, Lz8/a;->c(F)I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    invoke-direct {v0, v3}, Le4/c;->v(I)V

    .line 310
    .line 311
    .line 312
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 313
    .line 314
    int-to-float v5, v3

    .line 315
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 316
    .line 317
    .line 318
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 319
    .line 320
    if-eqz v4, :cond_d

    .line 321
    .line 322
    int-to-float v5, v12

    .line 323
    div-int/lit8 v6, v3, 0x2

    .line 324
    .line 325
    sub-int v6, v2, v6

    .line 326
    .line 327
    int-to-float v6, v6

    .line 328
    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 329
    .line 330
    .line 331
    :cond_d
    iget-object v4, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 332
    .line 333
    if-eqz v4, :cond_e

    .line 334
    .line 335
    int-to-float v1, v1

    .line 336
    div-int/lit8 v3, v3, 0x2

    .line 337
    .line 338
    sub-int/2addr v2, v3

    .line 339
    int-to-float v2, v2

    .line 340
    invoke-virtual {v4, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 341
    .line 342
    .line 343
    :cond_e
    iget-object v1, v0, Le4/c;->n:Landroid/graphics/Path;

    .line 344
    .line 345
    if-eqz v1, :cond_f

    .line 346
    .line 347
    iget-object v0, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 348
    .line 349
    invoke-virtual {v9, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 350
    .line 351
    .line 352
    :cond_f
    return-void

    .line 353
    :cond_10
    iget-object v1, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 354
    .line 355
    const/4 v2, 0x0

    .line 356
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v11}, Landroid/graphics/Rect;->width()I

    .line 360
    .line 361
    .line 362
    move-result v18

    .line 363
    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    .line 364
    .line 365
    .line 366
    move-result v11

    .line 367
    if-lez v14, :cond_11

    .line 368
    .line 369
    int-to-float v3, v12

    .line 370
    int-to-float v4, v13

    .line 371
    add-int v1, v12, v14

    .line 372
    .line 373
    int-to-float v5, v1

    .line 374
    add-int v2, v13, v15

    .line 375
    .line 376
    int-to-float v6, v2

    .line 377
    add-int v1, v13, v11

    .line 378
    .line 379
    sub-int v2, v1, v17

    .line 380
    .line 381
    int-to-float v8, v2

    .line 382
    int-to-float v10, v1

    .line 383
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 384
    .line 385
    invoke-virtual {v1}, Lh4/m;->b()I

    .line 386
    .line 387
    .line 388
    move-result v2

    .line 389
    move v7, v5

    .line 390
    move v9, v3

    .line 391
    move-object/from16 v1, p1

    .line 392
    .line 393
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 394
    .line 395
    .line 396
    :cond_11
    if-lez v15, :cond_12

    .line 397
    .line 398
    int-to-float v3, v12

    .line 399
    int-to-float v4, v13

    .line 400
    add-int v1, v12, v14

    .line 401
    .line 402
    int-to-float v5, v1

    .line 403
    add-int v2, v13, v15

    .line 404
    .line 405
    int-to-float v6, v2

    .line 406
    add-int v1, v12, v18

    .line 407
    .line 408
    sub-int v2, v1, v16

    .line 409
    .line 410
    int-to-float v7, v2

    .line 411
    int-to-float v9, v1

    .line 412
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 413
    .line 414
    invoke-virtual {v1}, Lh4/m;->d()I

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    move v8, v6

    .line 419
    move v10, v4

    .line 420
    move-object/from16 v1, p1

    .line 421
    .line 422
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 423
    .line 424
    .line 425
    :cond_12
    if-lez v16, :cond_13

    .line 426
    .line 427
    add-int v1, v12, v18

    .line 428
    .line 429
    int-to-float v3, v1

    .line 430
    int-to-float v4, v13

    .line 431
    add-int v2, v13, v11

    .line 432
    .line 433
    int-to-float v6, v2

    .line 434
    sub-int v1, v1, v16

    .line 435
    .line 436
    int-to-float v7, v1

    .line 437
    sub-int v2, v2, v17

    .line 438
    .line 439
    int-to-float v8, v2

    .line 440
    add-int v2, v13, v15

    .line 441
    .line 442
    int-to-float v10, v2

    .line 443
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 444
    .line 445
    invoke-virtual {v1}, Lh4/m;->c()I

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    move v5, v3

    .line 450
    move v9, v7

    .line 451
    move-object/from16 v1, p1

    .line 452
    .line 453
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 454
    .line 455
    .line 456
    :cond_13
    if-lez v17, :cond_14

    .line 457
    .line 458
    int-to-float v3, v12

    .line 459
    add-int/2addr v13, v11

    .line 460
    int-to-float v4, v13

    .line 461
    add-int v1, v12, v18

    .line 462
    .line 463
    int-to-float v5, v1

    .line 464
    sub-int v1, v1, v16

    .line 465
    .line 466
    int-to-float v7, v1

    .line 467
    sub-int v13, v13, v17

    .line 468
    .line 469
    int-to-float v8, v13

    .line 470
    add-int/2addr v12, v14

    .line 471
    int-to-float v9, v12

    .line 472
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 473
    .line 474
    invoke-virtual {v1}, Lh4/m;->a()I

    .line 475
    .line 476
    .line 477
    move-result v2

    .line 478
    move v6, v4

    .line 479
    move v10, v8

    .line 480
    move-object/from16 v1, p1

    .line 481
    .line 482
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 483
    .line 484
    .line 485
    :cond_14
    iget-object v0, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 486
    .line 487
    const/4 v1, 0x1

    .line 488
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 489
    .line 490
    .line 491
    return-void
.end method

.method private final e(Landroid/graphics/Canvas;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct {v0}, Le4/c;->t()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 9
    .line 10
    .line 11
    iget-object v2, v0, Le4/c;->q:Landroid/graphics/Path;

    .line 12
    .line 13
    const-string v3, "Required value was null."

    .line 14
    .line 15
    if-eqz v2, :cond_10

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 18
    .line 19
    .line 20
    invoke-direct {v0}, Le4/c;->b()Landroid/graphics/RectF;

    .line 21
    .line 22
    .line 23
    move-result-object v11

    .line 24
    iget v2, v11, Landroid/graphics/RectF;->top:F

    .line 25
    .line 26
    const/4 v12, 0x0

    .line 27
    cmpl-float v2, v2, v12

    .line 28
    .line 29
    if-gtz v2, :cond_0

    .line 30
    .line 31
    iget v2, v11, Landroid/graphics/RectF;->bottom:F

    .line 32
    .line 33
    cmpl-float v2, v2, v12

    .line 34
    .line 35
    if-gtz v2, :cond_0

    .line 36
    .line 37
    iget v2, v11, Landroid/graphics/RectF;->left:F

    .line 38
    .line 39
    cmpl-float v2, v2, v12

    .line 40
    .line 41
    if-gtz v2, :cond_0

    .line 42
    .line 43
    iget v2, v11, Landroid/graphics/RectF;->right:F

    .line 44
    .line 45
    cmpl-float v2, v2, v12

    .line 46
    .line 47
    if-lez v2, :cond_9

    .line 48
    .line 49
    :cond_0
    invoke-direct {v0}, Le4/c;->j()F

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    sget-object v4, Lh4/t;->b:Lh4/t;

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Le4/c;->g(Lh4/t;)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    iget v5, v11, Landroid/graphics/RectF;->top:F

    .line 60
    .line 61
    cmpg-float v5, v5, v2

    .line 62
    .line 63
    if-nez v5, :cond_5

    .line 64
    .line 65
    iget v5, v11, Landroid/graphics/RectF;->bottom:F

    .line 66
    .line 67
    cmpg-float v5, v5, v2

    .line 68
    .line 69
    if-nez v5, :cond_5

    .line 70
    .line 71
    iget v5, v11, Landroid/graphics/RectF;->left:F

    .line 72
    .line 73
    cmpg-float v5, v5, v2

    .line 74
    .line 75
    if-nez v5, :cond_5

    .line 76
    .line 77
    iget v5, v11, Landroid/graphics/RectF;->right:F

    .line 78
    .line 79
    cmpg-float v5, v5, v2

    .line 80
    .line 81
    if-nez v5, :cond_5

    .line 82
    .line 83
    iget-object v5, v0, Le4/c;->g:Lh4/m;

    .line 84
    .line 85
    invoke-virtual {v5}, Lh4/m;->b()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-ne v5, v4, :cond_5

    .line 90
    .line 91
    iget-object v5, v0, Le4/c;->g:Lh4/m;

    .line 92
    .line 93
    invoke-virtual {v5}, Lh4/m;->d()I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-ne v5, v4, :cond_5

    .line 98
    .line 99
    iget-object v5, v0, Le4/c;->g:Lh4/m;

    .line 100
    .line 101
    invoke-virtual {v5}, Lh4/m;->c()I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-ne v5, v4, :cond_5

    .line 106
    .line 107
    iget-object v5, v0, Le4/c;->g:Lh4/m;

    .line 108
    .line 109
    invoke-virtual {v5}, Lh4/m;->a()I

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-ne v5, v4, :cond_5

    .line 114
    .line 115
    cmpl-float v5, v2, v12

    .line 116
    .line 117
    if-lez v5, :cond_9

    .line 118
    .line 119
    iget-object v5, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 120
    .line 121
    iget v6, v0, Le4/c;->i:I

    .line 122
    .line 123
    invoke-direct {v0, v4, v6}, Le4/c;->n(II)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 128
    .line 129
    .line 130
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 131
    .line 132
    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 133
    .line 134
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 135
    .line 136
    .line 137
    iget-object v4, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 138
    .line 139
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 140
    .line 141
    .line 142
    iget-object v2, v0, Le4/c;->h:Lh4/p;

    .line 143
    .line 144
    if-eqz v2, :cond_3

    .line 145
    .line 146
    invoke-virtual {v2}, Lh4/p;->f()Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    const/4 v4, 0x1

    .line 151
    if-ne v2, v4, :cond_3

    .line 152
    .line 153
    iget-object v2, v0, Le4/c;->y:Landroid/graphics/RectF;

    .line 154
    .line 155
    if-eqz v2, :cond_9

    .line 156
    .line 157
    iget-object v3, v0, Le4/c;->h:Lh4/p;

    .line 158
    .line 159
    if-eqz v3, :cond_1

    .line 160
    .line 161
    invoke-virtual {v3}, Lh4/p;->c()Lh4/q;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-eqz v3, :cond_1

    .line 166
    .line 167
    invoke-virtual {v3}, Lh4/q;->c()Lh4/q;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    if-eqz v3, :cond_1

    .line 172
    .line 173
    invoke-virtual {v3}, Lh4/q;->a()F

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    goto :goto_0

    .line 178
    :cond_1
    move v3, v12

    .line 179
    :goto_0
    iget v4, v11, Landroid/graphics/RectF;->left:F

    .line 180
    .line 181
    const/high16 v5, 0x3f000000    # 0.5f

    .line 182
    .line 183
    mul-float/2addr v4, v5

    .line 184
    sub-float/2addr v3, v4

    .line 185
    iget-object v4, v0, Le4/c;->h:Lh4/p;

    .line 186
    .line 187
    if-eqz v4, :cond_2

    .line 188
    .line 189
    invoke-virtual {v4}, Lh4/p;->c()Lh4/q;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    if-eqz v4, :cond_2

    .line 194
    .line 195
    invoke-virtual {v4}, Lh4/q;->c()Lh4/q;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    if-eqz v4, :cond_2

    .line 200
    .line 201
    invoke-virtual {v4}, Lh4/q;->b()F

    .line 202
    .line 203
    .line 204
    move-result v12

    .line 205
    :cond_2
    iget v4, v11, Landroid/graphics/RectF;->top:F

    .line 206
    .line 207
    mul-float/2addr v4, v5

    .line 208
    sub-float/2addr v12, v4

    .line 209
    iget-object v0, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 210
    .line 211
    invoke-virtual {v1, v2, v3, v12, v0}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_3

    .line 215
    .line 216
    :cond_3
    iget-object v2, v0, Le4/c;->p:Landroid/graphics/Path;

    .line 217
    .line 218
    if-eqz v2, :cond_4

    .line 219
    .line 220
    iget-object v0, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 221
    .line 222
    invoke-virtual {v1, v2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_3

    .line 226
    .line 227
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 228
    .line 229
    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    throw v0

    .line 233
    :cond_5
    iget-object v2, v0, Le4/c;->l:Landroid/graphics/Paint;

    .line 234
    .line 235
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 236
    .line 237
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 238
    .line 239
    .line 240
    iget-object v2, v0, Le4/c;->r:Landroid/graphics/Path;

    .line 241
    .line 242
    if-eqz v2, :cond_f

    .line 243
    .line 244
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->clipOutPath(Landroid/graphics/Path;)Z

    .line 245
    .line 246
    .line 247
    iget-object v2, v0, Le4/c;->x:Landroid/graphics/RectF;

    .line 248
    .line 249
    move-object v4, v3

    .line 250
    if-eqz v2, :cond_e

    .line 251
    .line 252
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 253
    .line 254
    iget v13, v2, Landroid/graphics/RectF;->right:F

    .line 255
    .line 256
    iget v14, v2, Landroid/graphics/RectF;->top:F

    .line 257
    .line 258
    iget v15, v2, Landroid/graphics/RectF;->bottom:F

    .line 259
    .line 260
    iget-object v2, v0, Le4/c;->u:Landroid/graphics/PointF;

    .line 261
    .line 262
    if-eqz v2, :cond_d

    .line 263
    .line 264
    iget-object v5, v0, Le4/c;->v:Landroid/graphics/PointF;

    .line 265
    .line 266
    if-eqz v5, :cond_c

    .line 267
    .line 268
    iget-object v6, v0, Le4/c;->s:Landroid/graphics/PointF;

    .line 269
    .line 270
    if-eqz v6, :cond_b

    .line 271
    .line 272
    iget-object v7, v0, Le4/c;->t:Landroid/graphics/PointF;

    .line 273
    .line 274
    if-eqz v7, :cond_a

    .line 275
    .line 276
    iget v4, v11, Landroid/graphics/RectF;->left:F

    .line 277
    .line 278
    cmpl-float v4, v4, v12

    .line 279
    .line 280
    if-lez v4, :cond_6

    .line 281
    .line 282
    iget v4, v0, Le4/c;->j:F

    .line 283
    .line 284
    move v8, v4

    .line 285
    sub-float v4, v14, v8

    .line 286
    .line 287
    move-object v9, v5

    .line 288
    iget v5, v2, Landroid/graphics/PointF;->x:F

    .line 289
    .line 290
    iget v10, v2, Landroid/graphics/PointF;->y:F

    .line 291
    .line 292
    sub-float/2addr v10, v8

    .line 293
    move-object/from16 v16, v7

    .line 294
    .line 295
    iget v7, v6, Landroid/graphics/PointF;->x:F

    .line 296
    .line 297
    move/from16 v17, v12

    .line 298
    .line 299
    iget v12, v6, Landroid/graphics/PointF;->y:F

    .line 300
    .line 301
    add-float/2addr v12, v8

    .line 302
    add-float/2addr v8, v15

    .line 303
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 304
    .line 305
    invoke-virtual {v1}, Lh4/m;->b()I

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    move-object/from16 v18, v9

    .line 310
    .line 311
    move v9, v3

    .line 312
    move/from16 v19, v15

    .line 313
    .line 314
    move-object/from16 v15, v16

    .line 315
    .line 316
    move/from16 v16, v13

    .line 317
    .line 318
    move-object/from16 v13, v18

    .line 319
    .line 320
    move/from16 v18, v14

    .line 321
    .line 322
    move-object v14, v6

    .line 323
    move v6, v10

    .line 324
    move v10, v8

    .line 325
    move v8, v12

    .line 326
    move-object v12, v2

    .line 327
    move v2, v1

    .line 328
    move-object/from16 v1, p1

    .line 329
    .line 330
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 331
    .line 332
    .line 333
    :goto_1
    move/from16 v20, v3

    .line 334
    .line 335
    goto :goto_2

    .line 336
    :cond_6
    move/from16 v17, v12

    .line 337
    .line 338
    move/from16 v16, v13

    .line 339
    .line 340
    move/from16 v18, v14

    .line 341
    .line 342
    move/from16 v19, v15

    .line 343
    .line 344
    move-object v12, v2

    .line 345
    move-object v13, v5

    .line 346
    move-object v14, v6

    .line 347
    move-object v15, v7

    .line 348
    goto :goto_1

    .line 349
    :goto_2
    iget v1, v11, Landroid/graphics/RectF;->top:F

    .line 350
    .line 351
    cmpl-float v1, v1, v17

    .line 352
    .line 353
    if-lez v1, :cond_7

    .line 354
    .line 355
    iget v1, v0, Le4/c;->j:F

    .line 356
    .line 357
    sub-float v3, v20, v1

    .line 358
    .line 359
    iget v2, v12, Landroid/graphics/PointF;->x:F

    .line 360
    .line 361
    sub-float v5, v2, v1

    .line 362
    .line 363
    iget v6, v12, Landroid/graphics/PointF;->y:F

    .line 364
    .line 365
    iget v2, v13, Landroid/graphics/PointF;->x:F

    .line 366
    .line 367
    add-float v7, v2, v1

    .line 368
    .line 369
    iget v8, v13, Landroid/graphics/PointF;->y:F

    .line 370
    .line 371
    add-float v9, v16, v1

    .line 372
    .line 373
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 374
    .line 375
    invoke-virtual {v1}, Lh4/m;->d()I

    .line 376
    .line 377
    .line 378
    move-result v2

    .line 379
    move/from16 v10, v18

    .line 380
    .line 381
    move-object/from16 v1, p1

    .line 382
    .line 383
    move/from16 v4, v18

    .line 384
    .line 385
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 386
    .line 387
    .line 388
    :cond_7
    iget v1, v11, Landroid/graphics/RectF;->right:F

    .line 389
    .line 390
    cmpl-float v1, v1, v17

    .line 391
    .line 392
    if-lez v1, :cond_8

    .line 393
    .line 394
    iget v1, v0, Le4/c;->j:F

    .line 395
    .line 396
    sub-float v4, v18, v1

    .line 397
    .line 398
    iget v5, v13, Landroid/graphics/PointF;->x:F

    .line 399
    .line 400
    iget v2, v13, Landroid/graphics/PointF;->y:F

    .line 401
    .line 402
    sub-float v6, v2, v1

    .line 403
    .line 404
    iget v7, v15, Landroid/graphics/PointF;->x:F

    .line 405
    .line 406
    iget v2, v15, Landroid/graphics/PointF;->y:F

    .line 407
    .line 408
    add-float v8, v2, v1

    .line 409
    .line 410
    add-float v10, v19, v1

    .line 411
    .line 412
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 413
    .line 414
    invoke-virtual {v1}, Lh4/m;->c()I

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    move/from16 v9, v16

    .line 419
    .line 420
    move-object/from16 v1, p1

    .line 421
    .line 422
    move/from16 v3, v16

    .line 423
    .line 424
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 425
    .line 426
    .line 427
    :cond_8
    iget v1, v11, Landroid/graphics/RectF;->bottom:F

    .line 428
    .line 429
    cmpl-float v1, v1, v17

    .line 430
    .line 431
    if-lez v1, :cond_9

    .line 432
    .line 433
    iget v1, v0, Le4/c;->j:F

    .line 434
    .line 435
    sub-float v3, v20, v1

    .line 436
    .line 437
    iget v2, v14, Landroid/graphics/PointF;->x:F

    .line 438
    .line 439
    sub-float v5, v2, v1

    .line 440
    .line 441
    iget v6, v14, Landroid/graphics/PointF;->y:F

    .line 442
    .line 443
    iget v2, v15, Landroid/graphics/PointF;->x:F

    .line 444
    .line 445
    add-float v7, v2, v1

    .line 446
    .line 447
    iget v8, v15, Landroid/graphics/PointF;->y:F

    .line 448
    .line 449
    add-float v9, v16, v1

    .line 450
    .line 451
    iget-object v1, v0, Le4/c;->g:Lh4/m;

    .line 452
    .line 453
    invoke-virtual {v1}, Lh4/m;->a()I

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    move/from16 v10, v19

    .line 458
    .line 459
    move-object/from16 v1, p1

    .line 460
    .line 461
    move/from16 v4, v19

    .line 462
    .line 463
    invoke-direct/range {v0 .. v10}, Le4/c;->c(Landroid/graphics/Canvas;IFFFFFFFF)V

    .line 464
    .line 465
    .line 466
    :cond_9
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 467
    .line 468
    .line 469
    return-void

    .line 470
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 471
    .line 472
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    throw v0

    .line 476
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 477
    .line 478
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    throw v0

    .line 482
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 483
    .line 484
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    throw v0

    .line 488
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 489
    .line 490
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    throw v0

    .line 494
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 495
    .line 496
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw v0

    .line 500
    :cond_f
    move-object v4, v3

    .line 501
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 502
    .line 503
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    throw v0

    .line 507
    :cond_10
    move-object v4, v3

    .line 508
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 509
    .line 510
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    throw v0
.end method

.method private final f(IIIIIIII)I
    .locals 3

    .line 1
    invoke-static {p5}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/16 v1, 0xff

    .line 7
    .line 8
    if-lt p0, v1, :cond_9

    .line 9
    .line 10
    invoke-static {p6}, Landroid/graphics/Color;->alpha(I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-lt p0, v1, :cond_9

    .line 15
    .line 16
    invoke-static {p7}, Landroid/graphics/Color;->alpha(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-lt p0, v1, :cond_9

    .line 21
    .line 22
    invoke-static {p8}, Landroid/graphics/Color;->alpha(I)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-ge p0, v1, :cond_0

    .line 27
    .line 28
    goto :goto_7

    .line 29
    :cond_0
    const/4 p0, -0x1

    .line 30
    if-lez p1, :cond_1

    .line 31
    .line 32
    move v1, p5

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move v1, p0

    .line 35
    :goto_0
    if-lez p2, :cond_2

    .line 36
    .line 37
    move v2, p6

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v2, p0

    .line 40
    :goto_1
    and-int/2addr v1, v2

    .line 41
    if-lez p3, :cond_3

    .line 42
    .line 43
    move v2, p7

    .line 44
    goto :goto_2

    .line 45
    :cond_3
    move v2, p0

    .line 46
    :goto_2
    and-int/2addr v1, v2

    .line 47
    if-lez p4, :cond_4

    .line 48
    .line 49
    move p0, p8

    .line 50
    :cond_4
    and-int/2addr p0, v1

    .line 51
    if-lez p1, :cond_5

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_5
    move p5, v0

    .line 55
    :goto_3
    if-lez p2, :cond_6

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_6
    move p6, v0

    .line 59
    :goto_4
    or-int p1, p5, p6

    .line 60
    .line 61
    if-lez p3, :cond_7

    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_7
    move p7, v0

    .line 65
    :goto_5
    or-int/2addr p1, p7

    .line 66
    if-lez p4, :cond_8

    .line 67
    .line 68
    goto :goto_6

    .line 69
    :cond_8
    move p8, v0

    .line 70
    :goto_6
    or-int/2addr p1, p8

    .line 71
    if-ne p0, p1, :cond_9

    .line 72
    .line 73
    return p0

    .line 74
    :cond_9
    :goto_7
    return v0
.end method

.method private final i(DDDDDDDDLandroid/graphics/PointF;)V
    .locals 21

    .line 1
    move-object/from16 v0, p17

    .line 2
    .line 3
    add-double v1, p1, p5

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    int-to-double v3, v3

    .line 7
    div-double/2addr v1, v3

    .line 8
    add-double v5, p3, p7

    .line 9
    .line 10
    div-double/2addr v5, v3

    .line 11
    sub-double v7, p9, v1

    .line 12
    .line 13
    sub-double v9, p11, v5

    .line 14
    .line 15
    sub-double v11, p13, v1

    .line 16
    .line 17
    sub-double v13, p15, v5

    .line 18
    .line 19
    sub-double v15, p5, p1

    .line 20
    .line 21
    invoke-static/range {v15 .. v16}, Ljava/lang/Math;->abs(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v15

    .line 25
    div-double/2addr v15, v3

    .line 26
    sub-double v17, p7, p3

    .line 27
    .line 28
    invoke-static/range {v17 .. v18}, Ljava/lang/Math;->abs(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v17

    .line 32
    div-double v17, v17, v3

    .line 33
    .line 34
    sub-double/2addr v13, v9

    .line 35
    sub-double/2addr v11, v7

    .line 36
    div-double/2addr v13, v11

    .line 37
    mul-double/2addr v7, v13

    .line 38
    sub-double/2addr v9, v7

    .line 39
    mul-double v17, v17, v17

    .line 40
    .line 41
    mul-double v7, v15, v15

    .line 42
    .line 43
    mul-double v11, v7, v13

    .line 44
    .line 45
    mul-double/2addr v11, v13

    .line 46
    add-double v11, v17, v11

    .line 47
    .line 48
    mul-double v19, v3, v15

    .line 49
    .line 50
    mul-double v19, v19, v15

    .line 51
    .line 52
    mul-double v19, v19, v9

    .line 53
    .line 54
    move-wide v15, v1

    .line 55
    mul-double v1, v19, v13

    .line 56
    .line 57
    mul-double v19, v9, v9

    .line 58
    .line 59
    sub-double v19, v19, v17

    .line 60
    .line 61
    mul-double v7, v7, v19

    .line 62
    .line 63
    neg-double v7, v7

    .line 64
    div-double/2addr v7, v11

    .line 65
    mul-double/2addr v3, v11

    .line 66
    div-double v11, v1, v3

    .line 67
    .line 68
    move-wide/from16 p0, v3

    .line 69
    .line 70
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 71
    .line 72
    invoke-static {v11, v12, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 73
    .line 74
    .line 75
    move-result-wide v3

    .line 76
    add-double/2addr v7, v3

    .line 77
    invoke-static {v7, v8}, Ljava/lang/Math;->sqrt(D)D

    .line 78
    .line 79
    .line 80
    move-result-wide v3

    .line 81
    neg-double v1, v1

    .line 82
    div-double v1, v1, p0

    .line 83
    .line 84
    sub-double/2addr v1, v3

    .line 85
    mul-double/2addr v13, v1

    .line 86
    add-double/2addr v13, v9

    .line 87
    add-double/2addr v1, v15

    .line 88
    add-double/2addr v13, v5

    .line 89
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_0

    .line 94
    .line 95
    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-nez v3, :cond_0

    .line 100
    .line 101
    double-to-float v1, v1

    .line 102
    iput v1, v0, Landroid/graphics/PointF;->x:F

    .line 103
    .line 104
    double-to-float v1, v13

    .line 105
    iput v1, v0, Landroid/graphics/PointF;->y:F

    .line 106
    .line 107
    :cond_0
    return-void
.end method

.method private final j()F
    .locals 1

    .line 1
    iget-object p0, p0, Le4/c;->b:Lcom/facebook/react/uimanager/V;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/facebook/react/uimanager/V;->b(I)F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 13
    .line 14
    :goto_0
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    return p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method private final k(FF)F
    .locals 0

    .line 1
    sub-float/2addr p1, p2

    .line 2
    const/4 p0, 0x0

    .line 3
    invoke-static {p1, p0}, Lkotlin/ranges/f;->b(FF)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private final l(Lh4/k;F)Landroid/graphics/PathEffect;
    .locals 6

    .line 1
    sget-object p0, Le4/c$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p0, p0, p1

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    if-eq p0, p1, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x4

    .line 14
    const/4 v2, 0x2

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x3

    .line 17
    if-eq p0, v2, :cond_1

    .line 18
    .line 19
    if-ne p0, v4, :cond_0

    .line 20
    .line 21
    new-instance p0, Landroid/graphics/DashPathEffect;

    .line 22
    .line 23
    new-array v1, v1, [F

    .line 24
    .line 25
    aput p2, v1, v0

    .line 26
    .line 27
    aput p2, v1, p1

    .line 28
    .line 29
    aput p2, v1, v2

    .line 30
    .line 31
    aput p2, v1, v4

    .line 32
    .line 33
    invoke-direct {p0, v1, v3}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_0
    new-instance p0, Ll8/k;

    .line 38
    .line 39
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    new-instance p0, Landroid/graphics/DashPathEffect;

    .line 44
    .line 45
    int-to-float v5, v4

    .line 46
    mul-float/2addr p2, v5

    .line 47
    new-array v1, v1, [F

    .line 48
    .line 49
    aput p2, v1, v0

    .line 50
    .line 51
    aput p2, v1, p1

    .line 52
    .line 53
    aput p2, v1, v2

    .line 54
    .line 55
    aput p2, v1, v4

    .line 56
    .line 57
    invoke-direct {p0, v1, v3}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    const/4 p0, 0x0

    .line 62
    return-object p0
.end method

.method private final m(Ljava/lang/Object;)LA8/d;
    .locals 1

    .line 1
    new-instance v0, Le4/c$b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Le4/c$b;-><init>(Ljava/lang/Object;Le4/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final n(II)I
    .locals 1

    .line 1
    const/16 p0, 0xff

    .line 2
    .line 3
    if-ne p2, p0, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    const p0, 0xffffff

    .line 7
    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    and-int/2addr p0, p1

    .line 12
    return p0

    .line 13
    :cond_1
    shr-int/lit8 v0, p2, 0x7

    .line 14
    .line 15
    add-int/2addr p2, v0

    .line 16
    ushr-int/lit8 v0, p1, 0x18

    .line 17
    .line 18
    shr-int/lit8 p2, p2, 0x7

    .line 19
    .line 20
    mul-int/2addr v0, p2

    .line 21
    shr-int/lit8 p2, v0, 0x8

    .line 22
    .line 23
    shl-int/lit8 p2, p2, 0x18

    .line 24
    .line 25
    and-int/2addr p0, p1

    .line 26
    or-int/2addr p0, p2

    .line 27
    return p0
.end method

.method private final t()V
    .locals 46

    move-object/from16 v0, p0

    .line 1
    iget-boolean v1, v0, Le4/c;->m:Z

    if-nez v1, :cond_0

    goto/16 :goto_f

    :cond_0
    const/4 v1, 0x0

    .line 2
    iput-boolean v1, v0, Le4/c;->m:Z

    .line 3
    iget-object v2, v0, Le4/c;->r:Landroid/graphics/Path;

    if-nez v2, :cond_1

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    :cond_1
    iput-object v2, v0, Le4/c;->r:Landroid/graphics/Path;

    .line 4
    iget-object v2, v0, Le4/c;->q:Landroid/graphics/Path;

    if-nez v2, :cond_2

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    :cond_2
    iput-object v2, v0, Le4/c;->q:Landroid/graphics/Path;

    .line 5
    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, v0, Le4/c;->o:Landroid/graphics/Path;

    .line 6
    iget-object v2, v0, Le4/c;->w:Landroid/graphics/RectF;

    if-nez v2, :cond_3

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    :cond_3
    iput-object v2, v0, Le4/c;->w:Landroid/graphics/RectF;

    .line 7
    iget-object v2, v0, Le4/c;->x:Landroid/graphics/RectF;

    if-nez v2, :cond_4

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    :cond_4
    iput-object v2, v0, Le4/c;->x:Landroid/graphics/RectF;

    .line 8
    iget-object v2, v0, Le4/c;->y:Landroid/graphics/RectF;

    if-nez v2, :cond_5

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    :cond_5
    iput-object v2, v0, Le4/c;->y:Landroid/graphics/RectF;

    .line 9
    iget-object v2, v0, Le4/c;->r:Landroid/graphics/Path;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    :cond_6
    iget-object v2, v0, Le4/c;->q:Landroid/graphics/Path;

    if-eqz v2, :cond_7

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    :cond_7
    iget-object v2, v0, Le4/c;->w:Landroid/graphics/RectF;

    if-eqz v2, :cond_8

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    :cond_8
    iget-object v2, v0, Le4/c;->x:Landroid/graphics/RectF;

    if-eqz v2, :cond_9

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    :cond_9
    iget-object v2, v0, Le4/c;->y:Landroid/graphics/RectF;

    if-eqz v2, :cond_a

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    :cond_a
    invoke-direct {v0}, Le4/c;->b()Landroid/graphics/RectF;

    move-result-object v2

    .line 15
    iget-object v3, v0, Le4/c;->g:Lh4/m;

    invoke-virtual {v3}, Lh4/m;->b()I

    move-result v3

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_b

    .line 16
    iget-object v3, v0, Le4/c;->g:Lh4/m;

    invoke-virtual {v3}, Lh4/m;->d()I

    move-result v3

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    if-nez v3, :cond_b

    .line 17
    iget-object v3, v0, Le4/c;->g:Lh4/m;

    invoke-virtual {v3}, Lh4/m;->c()I

    move-result v3

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    if-nez v3, :cond_b

    .line 18
    iget-object v3, v0, Le4/c;->g:Lh4/m;

    invoke-virtual {v3}, Lh4/m;->a()I

    move-result v3

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    if-eqz v3, :cond_13

    .line 19
    :cond_b
    iget-object v3, v0, Le4/c;->w:Landroid/graphics/RectF;

    if-eqz v3, :cond_d

    if-eqz v3, :cond_c

    .line 20
    iget v5, v3, Landroid/graphics/RectF;->top:F

    iget v6, v2, Landroid/graphics/RectF;->top:F

    add-float/2addr v5, v6

    goto :goto_0

    :cond_c
    move v5, v4

    .line 21
    :goto_0
    iput v5, v3, Landroid/graphics/RectF;->top:F

    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_d
    if-eqz v3, :cond_f

    if-eqz v3, :cond_e

    .line 22
    iget v5, v3, Landroid/graphics/RectF;->bottom:F

    iget v6, v2, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v5, v6

    goto :goto_1

    :cond_e
    move v5, v4

    .line 23
    :goto_1
    iput v5, v3, Landroid/graphics/RectF;->bottom:F

    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_f
    if-eqz v3, :cond_11

    if-eqz v3, :cond_10

    .line 24
    iget v5, v3, Landroid/graphics/RectF;->left:F

    iget v6, v2, Landroid/graphics/RectF;->left:F

    add-float/2addr v5, v6

    goto :goto_2

    :cond_10
    move v5, v4

    .line 25
    :goto_2
    iput v5, v3, Landroid/graphics/RectF;->left:F

    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_11
    if-eqz v3, :cond_13

    if-eqz v3, :cond_12

    .line 26
    iget v5, v3, Landroid/graphics/RectF;->right:F

    iget v6, v2, Landroid/graphics/RectF;->right:F

    sub-float/2addr v5, v6

    goto :goto_3

    :cond_12
    move v5, v4

    .line 27
    :goto_3
    iput v5, v3, Landroid/graphics/RectF;->right:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    :cond_13
    iget-object v3, v0, Le4/c;->y:Landroid/graphics/RectF;

    const/high16 v5, 0x3f000000    # 0.5f

    if-eqz v3, :cond_15

    if-eqz v3, :cond_14

    .line 29
    iget v6, v3, Landroid/graphics/RectF;->top:F

    iget v7, v2, Landroid/graphics/RectF;->top:F

    mul-float/2addr v7, v5

    add-float/2addr v6, v7

    goto :goto_4

    :cond_14
    move v6, v4

    .line 30
    :goto_4
    iput v6, v3, Landroid/graphics/RectF;->top:F

    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_15
    if-eqz v3, :cond_17

    if-eqz v3, :cond_16

    .line 31
    iget v6, v3, Landroid/graphics/RectF;->bottom:F

    iget v7, v2, Landroid/graphics/RectF;->bottom:F

    mul-float/2addr v7, v5

    sub-float/2addr v6, v7

    goto :goto_5

    :cond_16
    move v6, v4

    .line 32
    :goto_5
    iput v6, v3, Landroid/graphics/RectF;->bottom:F

    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_17
    if-eqz v3, :cond_19

    if-eqz v3, :cond_18

    .line 33
    iget v6, v3, Landroid/graphics/RectF;->left:F

    iget v7, v2, Landroid/graphics/RectF;->left:F

    mul-float/2addr v7, v5

    add-float/2addr v6, v7

    goto :goto_6

    :cond_18
    move v6, v4

    .line 34
    :goto_6
    iput v6, v3, Landroid/graphics/RectF;->left:F

    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_19
    if-eqz v3, :cond_1b

    if-eqz v3, :cond_1a

    .line 35
    iget v6, v3, Landroid/graphics/RectF;->right:F

    iget v7, v2, Landroid/graphics/RectF;->right:F

    mul-float/2addr v7, v5

    sub-float/2addr v6, v7

    goto :goto_7

    :cond_1a
    move v6, v4

    .line 36
    :goto_7
    iput v6, v3, Landroid/graphics/RectF;->right:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    :cond_1b
    iget-object v3, v0, Le4/c;->c:Lh4/j;

    if-eqz v3, :cond_1e

    .line 38
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v6

    .line 39
    iget-object v7, v0, Le4/c;->a:Landroid/content/Context;

    .line 40
    iget-object v8, v0, Le4/c;->x:Landroid/graphics/RectF;

    if-eqz v8, :cond_1c

    invoke-virtual {v8}, Landroid/graphics/RectF;->width()F

    move-result v8

    sget-object v9, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    invoke-virtual {v9, v8}, Lcom/facebook/react/uimanager/z;->e(F)F

    move-result v8

    goto :goto_8

    :cond_1c
    move v8, v4

    .line 41
    :goto_8
    iget-object v9, v0, Le4/c;->x:Landroid/graphics/RectF;

    if-eqz v9, :cond_1d

    invoke-virtual {v9}, Landroid/graphics/RectF;->height()F

    move-result v9

    sget-object v10, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    invoke-virtual {v10, v9}, Lcom/facebook/react/uimanager/z;->e(F)F

    move-result v9

    goto :goto_9

    :cond_1d
    move v9, v4

    .line 42
    :goto_9
    invoke-virtual {v3, v6, v7, v8, v9}, Lh4/j;->c(ILandroid/content/Context;FF)Lh4/p;

    move-result-object v3

    goto :goto_a

    :cond_1e
    const/4 v3, 0x0

    .line 43
    :goto_a
    iput-object v3, v0, Le4/c;->h:Lh4/p;

    if-eqz v3, :cond_1f

    .line 44
    invoke-virtual {v3}, Lh4/p;->c()Lh4/q;

    move-result-object v3

    if-eqz v3, :cond_1f

    invoke-virtual {v3}, Lh4/q;->c()Lh4/q;

    move-result-object v3

    if-nez v3, :cond_20

    :cond_1f
    new-instance v3, Lh4/q;

    invoke-direct {v3, v4, v4}, Lh4/q;-><init>(FF)V

    .line 45
    :cond_20
    iget-object v6, v0, Le4/c;->h:Lh4/p;

    if-eqz v6, :cond_21

    invoke-virtual {v6}, Lh4/p;->d()Lh4/q;

    move-result-object v6

    if-eqz v6, :cond_21

    invoke-virtual {v6}, Lh4/q;->c()Lh4/q;

    move-result-object v6

    if-nez v6, :cond_22

    :cond_21
    new-instance v6, Lh4/q;

    invoke-direct {v6, v4, v4}, Lh4/q;-><init>(FF)V

    .line 46
    :cond_22
    iget-object v7, v0, Le4/c;->h:Lh4/p;

    if-eqz v7, :cond_23

    invoke-virtual {v7}, Lh4/p;->a()Lh4/q;

    move-result-object v7

    if-eqz v7, :cond_23

    invoke-virtual {v7}, Lh4/q;->c()Lh4/q;

    move-result-object v7

    if-nez v7, :cond_24

    :cond_23
    new-instance v7, Lh4/q;

    invoke-direct {v7, v4, v4}, Lh4/q;-><init>(FF)V

    .line 47
    :cond_24
    iget-object v8, v0, Le4/c;->h:Lh4/p;

    if-eqz v8, :cond_25

    invoke-virtual {v8}, Lh4/p;->b()Lh4/q;

    move-result-object v8

    if-eqz v8, :cond_25

    invoke-virtual {v8}, Lh4/q;->c()Lh4/q;

    move-result-object v8

    if-nez v8, :cond_26

    :cond_25
    new-instance v8, Lh4/q;

    invoke-direct {v8, v4, v4}, Lh4/q;-><init>(FF)V

    .line 48
    :cond_26
    invoke-virtual {v3}, Lh4/q;->a()F

    move-result v9

    iget v10, v2, Landroid/graphics/RectF;->left:F

    invoke-direct {v0, v9, v10}, Le4/c;->k(FF)F

    move-result v9

    .line 49
    invoke-virtual {v3}, Lh4/q;->b()F

    move-result v10

    iget v11, v2, Landroid/graphics/RectF;->top:F

    invoke-direct {v0, v10, v11}, Le4/c;->k(FF)F

    move-result v10

    .line 50
    invoke-virtual {v6}, Lh4/q;->a()F

    move-result v11

    iget v12, v2, Landroid/graphics/RectF;->right:F

    invoke-direct {v0, v11, v12}, Le4/c;->k(FF)F

    move-result v18

    .line 51
    invoke-virtual {v6}, Lh4/q;->b()F

    move-result v11

    iget v12, v2, Landroid/graphics/RectF;->top:F

    invoke-direct {v0, v11, v12}, Le4/c;->k(FF)F

    move-result v19

    .line 52
    invoke-virtual {v8}, Lh4/q;->a()F

    move-result v11

    iget v12, v2, Landroid/graphics/RectF;->right:F

    invoke-direct {v0, v11, v12}, Le4/c;->k(FF)F

    move-result v20

    .line 53
    invoke-virtual {v8}, Lh4/q;->b()F

    move-result v11

    iget v12, v2, Landroid/graphics/RectF;->bottom:F

    invoke-direct {v0, v11, v12}, Le4/c;->k(FF)F

    move-result v21

    .line 54
    invoke-virtual {v7}, Lh4/q;->a()F

    move-result v11

    iget v12, v2, Landroid/graphics/RectF;->left:F

    invoke-direct {v0, v11, v12}, Le4/c;->k(FF)F

    move-result v22

    .line 55
    invoke-virtual {v7}, Lh4/q;->b()F

    move-result v11

    iget v12, v2, Landroid/graphics/RectF;->bottom:F

    invoke-direct {v0, v11, v12}, Le4/c;->k(FF)F

    move-result v23

    .line 56
    iget-object v11, v0, Le4/c;->w:Landroid/graphics/RectF;

    const/4 v13, 0x6

    const/4 v14, 0x5

    const/4 v15, 0x4

    const/16 v16, 0x3

    move/from16 v17, v1

    const/16 v4, 0x8

    const/16 v25, 0x1

    const/4 v1, 0x2

    move/from16 v26, v5

    if-eqz v11, :cond_27

    .line 57
    iget-object v5, v0, Le4/c;->r:Landroid/graphics/Path;

    if-eqz v5, :cond_27

    const/16 v27, 0x7

    .line 58
    new-array v12, v4, [F

    aput v9, v12, v17

    aput v10, v12, v25

    aput v18, v12, v1

    aput v19, v12, v16

    aput v20, v12, v15

    aput v21, v12, v14

    aput v22, v12, v13

    aput v23, v12, v27

    move/from16 v28, v13

    .line 59
    sget-object v13, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 60
    invoke-virtual {v5, v11, v12, v13}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_b

    :cond_27
    move/from16 v28, v13

    const/16 v27, 0x7

    .line 61
    :goto_b
    iget-object v5, v0, Le4/c;->x:Landroid/graphics/RectF;

    if-eqz v5, :cond_28

    .line 62
    iget-object v11, v0, Le4/c;->q:Landroid/graphics/Path;

    if-eqz v11, :cond_28

    .line 63
    invoke-virtual {v3}, Lh4/q;->a()F

    move-result v12

    .line 64
    invoke-virtual {v3}, Lh4/q;->b()F

    move-result v13

    .line 65
    invoke-virtual {v6}, Lh4/q;->a()F

    move-result v29

    .line 66
    invoke-virtual {v6}, Lh4/q;->b()F

    move-result v30

    .line 67
    invoke-virtual {v8}, Lh4/q;->a()F

    move-result v31

    .line 68
    invoke-virtual {v8}, Lh4/q;->b()F

    move-result v32

    .line 69
    invoke-virtual {v7}, Lh4/q;->a()F

    move-result v33

    .line 70
    invoke-virtual {v7}, Lh4/q;->b()F

    move-result v34

    move/from16 v35, v14

    new-array v14, v4, [F

    aput v12, v14, v17

    aput v13, v14, v25

    aput v29, v14, v1

    aput v30, v14, v16

    aput v31, v14, v15

    aput v32, v14, v35

    aput v33, v14, v28

    aput v34, v14, v27

    .line 71
    sget-object v12, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 72
    invoke-virtual {v11, v5, v14, v12}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_c

    :cond_28
    move/from16 v35, v14

    .line 73
    :goto_c
    iget-object v5, v0, Le4/c;->b:Lcom/facebook/react/uimanager/V;

    if-eqz v5, :cond_29

    .line 74
    invoke-virtual {v5, v4}, Lcom/facebook/react/uimanager/V;->a(I)F

    move-result v5

    const/high16 v11, 0x40000000    # 2.0f

    div-float/2addr v5, v11

    goto :goto_d

    :cond_29
    const/4 v5, 0x0

    .line 75
    :goto_d
    iget-object v11, v0, Le4/c;->o:Landroid/graphics/Path;

    if-eqz v11, :cond_2a

    .line 76
    new-instance v12, Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v13

    invoke-direct {v12, v13}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 77
    invoke-virtual {v3}, Lh4/q;->a()F

    move-result v13

    add-float/2addr v13, v5

    .line 78
    invoke-virtual {v3}, Lh4/q;->b()F

    move-result v14

    add-float/2addr v14, v5

    .line 79
    invoke-virtual {v6}, Lh4/q;->a()F

    move-result v24

    add-float v24, v24, v5

    .line 80
    invoke-virtual {v6}, Lh4/q;->b()F

    move-result v29

    add-float v29, v29, v5

    .line 81
    invoke-virtual {v8}, Lh4/q;->a()F

    move-result v30

    add-float v30, v30, v5

    .line 82
    invoke-virtual {v8}, Lh4/q;->b()F

    move-result v31

    add-float v31, v31, v5

    .line 83
    invoke-virtual {v7}, Lh4/q;->a()F

    move-result v32

    add-float v32, v32, v5

    .line 84
    invoke-virtual {v7}, Lh4/q;->b()F

    move-result v33

    add-float v33, v33, v5

    new-array v5, v4, [F

    aput v13, v5, v17

    aput v14, v5, v25

    aput v24, v5, v1

    aput v29, v5, v16

    aput v30, v5, v15

    aput v31, v5, v35

    aput v32, v5, v28

    aput v33, v5, v27

    .line 85
    sget-object v13, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 86
    invoke-virtual {v11, v12, v5, v13}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    :cond_2a
    iget-object v5, v0, Le4/c;->h:Lh4/p;

    if-eqz v5, :cond_2c

    invoke-virtual {v5}, Lh4/p;->f()Z

    move-result v5

    move/from16 v11, v25

    if-ne v5, v11, :cond_2c

    :cond_2b
    move/from16 v29, v1

    goto/16 :goto_e

    .line 88
    :cond_2c
    iget-object v5, v0, Le4/c;->p:Landroid/graphics/Path;

    if-nez v5, :cond_2d

    new-instance v5, Landroid/graphics/Path;

    invoke-direct {v5}, Landroid/graphics/Path;-><init>()V

    :cond_2d
    iput-object v5, v0, Le4/c;->p:Landroid/graphics/Path;

    .line 89
    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    iget-object v5, v0, Le4/c;->y:Landroid/graphics/RectF;

    if-eqz v5, :cond_2b

    .line 91
    iget-object v11, v0, Le4/c;->p:Landroid/graphics/Path;

    if-eqz v11, :cond_2b

    .line 92
    invoke-virtual {v3}, Lh4/q;->a()F

    move-result v12

    iget v13, v2, Landroid/graphics/RectF;->left:F

    mul-float v13, v13, v26

    sub-float/2addr v12, v13

    .line 93
    invoke-virtual {v3}, Lh4/q;->b()F

    move-result v3

    iget v13, v2, Landroid/graphics/RectF;->top:F

    mul-float v13, v13, v26

    sub-float/2addr v3, v13

    .line 94
    invoke-virtual {v6}, Lh4/q;->a()F

    move-result v13

    iget v14, v2, Landroid/graphics/RectF;->right:F

    mul-float v14, v14, v26

    sub-float/2addr v13, v14

    .line 95
    invoke-virtual {v6}, Lh4/q;->b()F

    move-result v6

    iget v14, v2, Landroid/graphics/RectF;->top:F

    mul-float v14, v14, v26

    sub-float/2addr v6, v14

    .line 96
    invoke-virtual {v8}, Lh4/q;->a()F

    move-result v14

    move/from16 v24, v15

    iget v15, v2, Landroid/graphics/RectF;->right:F

    mul-float v15, v15, v26

    sub-float/2addr v14, v15

    .line 97
    invoke-virtual {v8}, Lh4/q;->b()F

    move-result v8

    iget v15, v2, Landroid/graphics/RectF;->bottom:F

    mul-float v15, v15, v26

    sub-float/2addr v8, v15

    .line 98
    invoke-virtual {v7}, Lh4/q;->a()F

    move-result v15

    move/from16 v29, v1

    iget v1, v2, Landroid/graphics/RectF;->left:F

    mul-float v1, v1, v26

    sub-float/2addr v15, v1

    .line 99
    invoke-virtual {v7}, Lh4/q;->b()F

    move-result v1

    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    mul-float v2, v2, v26

    sub-float/2addr v1, v2

    new-array v2, v4, [F

    aput v12, v2, v17

    const/16 v25, 0x1

    aput v3, v2, v25

    aput v13, v2, v29

    aput v6, v2, v16

    aput v14, v2, v24

    aput v8, v2, v35

    aput v15, v2, v28

    aput v1, v2, v27

    .line 100
    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 101
    invoke-virtual {v11, v5, v2, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    :goto_e
    iget-object v1, v0, Le4/c;->w:Landroid/graphics/RectF;

    .line 103
    iget-object v2, v0, Le4/c;->x:Landroid/graphics/RectF;

    if-eqz v1, :cond_32

    if-eqz v2, :cond_32

    .line 104
    iget-object v3, v0, Le4/c;->u:Landroid/graphics/PointF;

    if-nez v3, :cond_2e

    new-instance v3, Landroid/graphics/PointF;

    invoke-direct {v3}, Landroid/graphics/PointF;-><init>()V

    :cond_2e
    iput-object v3, v0, Le4/c;->u:Landroid/graphics/PointF;

    .line 105
    iget v4, v1, Landroid/graphics/RectF;->left:F

    iput v4, v3, Landroid/graphics/PointF;->x:F

    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    iget v4, v1, Landroid/graphics/RectF;->top:F

    iput v4, v3, Landroid/graphics/PointF;->y:F

    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    iget v4, v1, Landroid/graphics/RectF;->left:F

    float-to-double v5, v4

    .line 108
    iget v7, v1, Landroid/graphics/RectF;->top:F

    float-to-double v11, v7

    move/from16 v8, v29

    int-to-float v13, v8

    mul-float/2addr v9, v13

    add-float/2addr v9, v4

    float-to-double v14, v9

    mul-float/2addr v13, v10

    add-float/2addr v13, v7

    float-to-double v9, v13

    .line 109
    iget v13, v2, Landroid/graphics/RectF;->left:F

    move-wide/from16 v16, v9

    float-to-double v8, v13

    .line 110
    iget v10, v2, Landroid/graphics/RectF;->top:F

    move-object v13, v1

    float-to-double v0, v10

    move-wide/from16 v24, v0

    float-to-double v0, v4

    move-wide/from16 v26, v0

    float-to-double v0, v7

    move-object/from16 v37, v2

    move-wide v9, v8

    move-object/from16 v36, v13

    move-wide/from16 v7, v16

    move-object/from16 v17, v3

    move-wide v3, v11

    move-wide/from16 v11, v24

    move-wide/from16 v42, v0

    move-object/from16 v0, p0

    move-wide v1, v5

    move-wide v5, v14

    move-wide/from16 v13, v26

    move-wide/from16 v15, v42

    .line 111
    invoke-direct/range {v0 .. v17}, Le4/c;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 112
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    iget-object v1, v0, Le4/c;->s:Landroid/graphics/PointF;

    if-nez v1, :cond_2f

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    :cond_2f
    iput-object v1, v0, Le4/c;->s:Landroid/graphics/PointF;

    move-object/from16 v2, v36

    .line 114
    iget v3, v2, Landroid/graphics/RectF;->left:F

    iput v3, v1, Landroid/graphics/PointF;->x:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    iput v3, v1, Landroid/graphics/PointF;->y:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    iget v3, v2, Landroid/graphics/RectF;->left:F

    float-to-double v4, v3

    .line 117
    iget v6, v2, Landroid/graphics/RectF;->bottom:F

    const/4 v7, 0x2

    int-to-float v8, v7

    mul-float v23, v23, v8

    sub-float v9, v6, v23

    float-to-double v9, v9

    mul-float v8, v8, v22

    add-float/2addr v8, v3

    float-to-double v11, v8

    move/from16 v29, v7

    float-to-double v7, v6

    move-object/from16 v13, v37

    .line 118
    iget v14, v13, Landroid/graphics/RectF;->left:F

    float-to-double v14, v14

    .line 119
    iget v0, v13, Landroid/graphics/RectF;->bottom:F

    move-object/from16 v17, v1

    float-to-double v0, v0

    move-wide/from16 v22, v0

    float-to-double v0, v3

    move-wide/from16 v24, v0

    float-to-double v0, v6

    move-object/from16 v38, v2

    move-object/from16 v39, v13

    move-wide/from16 v42, v0

    move-object/from16 v0, p0

    move-wide v1, v4

    move-wide v3, v9

    move-wide v5, v11

    move-wide v9, v14

    move-wide/from16 v11, v22

    move-wide/from16 v13, v24

    move-wide/from16 v15, v42

    .line 120
    invoke-direct/range {v0 .. v17}, Le4/c;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 121
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    iget-object v1, v0, Le4/c;->v:Landroid/graphics/PointF;

    if-nez v1, :cond_30

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    :cond_30
    iput-object v1, v0, Le4/c;->v:Landroid/graphics/PointF;

    move-object/from16 v2, v38

    .line 123
    iget v3, v2, Landroid/graphics/RectF;->right:F

    iput v3, v1, Landroid/graphics/PointF;->x:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    iget v3, v2, Landroid/graphics/RectF;->top:F

    iput v3, v1, Landroid/graphics/PointF;->y:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    iget v3, v2, Landroid/graphics/RectF;->right:F

    const/4 v4, 0x2

    int-to-float v5, v4

    mul-float v18, v18, v5

    sub-float v6, v3, v18

    float-to-double v6, v6

    .line 126
    iget v8, v2, Landroid/graphics/RectF;->top:F

    float-to-double v9, v8

    move-object/from16 v17, v1

    move-object/from16 v36, v2

    move-wide v1, v6

    move v7, v5

    float-to-double v5, v3

    mul-float v7, v7, v19

    add-float/2addr v7, v8

    float-to-double v11, v7

    move-object/from16 v7, v39

    .line 127
    iget v13, v7, Landroid/graphics/RectF;->right:F

    float-to-double v13, v13

    .line 128
    iget v15, v7, Landroid/graphics/RectF;->top:F

    move-wide/from16 v18, v5

    float-to-double v4, v15

    move-wide v15, v1

    float-to-double v0, v3

    float-to-double v2, v8

    move-object/from16 v41, v7

    move-wide v7, v11

    move-object/from16 v40, v36

    move-wide v11, v4

    move-wide/from16 v5, v18

    move-wide/from16 v42, v0

    move-object/from16 v0, p0

    move-wide/from16 v44, v13

    move-wide/from16 v13, v42

    move-wide/from16 v42, v15

    move-wide v15, v2

    move-wide v3, v9

    move-wide/from16 v9, v44

    move-wide/from16 v1, v42

    .line 129
    invoke-direct/range {v0 .. v17}, Le4/c;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 130
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    iget-object v1, v0, Le4/c;->t:Landroid/graphics/PointF;

    if-nez v1, :cond_31

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    :cond_31
    iput-object v1, v0, Le4/c;->t:Landroid/graphics/PointF;

    move-object/from16 v2, v40

    .line 132
    iget v3, v2, Landroid/graphics/RectF;->right:F

    iput v3, v1, Landroid/graphics/PointF;->x:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    iput v3, v1, Landroid/graphics/PointF;->y:F

    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    iget v3, v2, Landroid/graphics/RectF;->right:F

    const/4 v4, 0x2

    int-to-float v4, v4

    mul-float v20, v20, v4

    sub-float v5, v3, v20

    float-to-double v5, v5

    .line 135
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    mul-float v4, v4, v21

    sub-float v4, v2, v4

    float-to-double v7, v4

    move-wide v9, v5

    float-to-double v5, v3

    move-wide v11, v7

    float-to-double v7, v2

    move-object/from16 v13, v41

    .line 136
    iget v4, v13, Landroid/graphics/RectF;->right:F

    float-to-double v14, v4

    .line 137
    iget v4, v13, Landroid/graphics/RectF;->bottom:F

    move-object/from16 v17, v1

    float-to-double v0, v4

    float-to-double v3, v3

    move-wide/from16 v18, v0

    float-to-double v0, v2

    move-wide/from16 v42, v14

    move-wide v15, v0

    move-wide v1, v9

    move-wide/from16 v9, v42

    move-object/from16 v0, p0

    move-wide v13, v3

    move-wide v3, v11

    move-wide/from16 v11, v18

    .line 138
    invoke-direct/range {v0 .. v17}, Le4/c;->i(DDDDDDDDLandroid/graphics/PointF;)V

    .line 139
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_32
    :goto_f
    return-void
.end method

.method private final u()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Le4/c;->h()Lh4/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Le4/c;->h()Lh4/k;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0}, Le4/c;->j()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0, v0, v1}, Le4/c;->l(Lh4/k;F)Landroid/graphics/PathEffect;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    iget-object p0, p0, Le4/c;->l:Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method private final v(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Le4/c;->h()Lh4/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Le4/c;->h()Lh4/k;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    int-to-float p1, p1

    .line 14
    invoke-direct {p0, v0, p1}, Le4/c;->l(Lh4/k;F)Landroid/graphics/PathEffect;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iget-object p0, p0, Le4/c;->l:Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Le4/c;->u()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Le4/c;->f:[Ljava/lang/Integer;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Le4/c;->a:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v0, v1, v2}, Lh4/g;->c([Ljava/lang/Integer;ILandroid/content/Context;)Lh4/m;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Le4/c;->g:Lh4/m;

    .line 26
    .line 27
    :cond_1
    iput-object v0, p0, Le4/c;->g:Lh4/m;

    .line 28
    .line 29
    iget-object v0, p0, Le4/c;->c:Lh4/j;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Lh4/j;->b()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x1

    .line 38
    if-ne v0, v1, :cond_2

    .line 39
    .line 40
    invoke-direct {p0, p1}, Le4/c;->e(Landroid/graphics/Canvas;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    invoke-direct {p0, p1}, Le4/c;->d(Landroid/graphics/Canvas;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final g(Lh4/t;)I
    .locals 1

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Le4/c;->f:[Ljava/lang/Integer;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    aget-object p0, p0, p1

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_0
    const/high16 p0, -0x1000000

    .line 24
    .line 25
    return p0
.end method

.method public getOpacity()I
    .locals 5

    .line 1
    iget-object v0, p0, Le4/c;->g:Lh4/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh4/m;->b()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Le4/c;->i:I

    .line 8
    .line 9
    invoke-direct {p0, v0, v1}, Le4/c;->n(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Le4/c;->g:Lh4/m;

    .line 18
    .line 19
    invoke-virtual {v1}, Lh4/m;->d()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget v2, p0, Le4/c;->i:I

    .line 24
    .line 25
    invoke-direct {p0, v1, v2}, Le4/c;->n(II)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-object v2, p0, Le4/c;->g:Lh4/m;

    .line 34
    .line 35
    invoke-virtual {v2}, Lh4/m;->c()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iget v3, p0, Le4/c;->i:I

    .line 40
    .line 41
    invoke-direct {p0, v2, v3}, Le4/c;->n(II)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iget-object v3, p0, Le4/c;->g:Lh4/m;

    .line 50
    .line 51
    invoke-virtual {v3}, Lh4/m;->a()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iget v4, p0, Le4/c;->i:I

    .line 56
    .line 57
    invoke-direct {p0, v3, v4}, Le4/c;->n(II)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    filled-new-array {v1, v2, v3}, [I

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v0, v1}, Ln8/a;->f(I[I)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_0

    .line 74
    .line 75
    const/4 p0, -0x2

    .line 76
    return p0

    .line 77
    :cond_0
    iget-object v0, p0, Le4/c;->g:Lh4/m;

    .line 78
    .line 79
    invoke-virtual {v0}, Lh4/m;->b()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iget v1, p0, Le4/c;->i:I

    .line 84
    .line 85
    invoke-direct {p0, v0, v1}, Le4/c;->n(II)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iget-object v1, p0, Le4/c;->g:Lh4/m;

    .line 94
    .line 95
    invoke-virtual {v1}, Lh4/m;->d()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    iget v2, p0, Le4/c;->i:I

    .line 100
    .line 101
    invoke-direct {p0, v1, v2}, Le4/c;->n(II)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    iget-object v2, p0, Le4/c;->g:Lh4/m;

    .line 110
    .line 111
    invoke-virtual {v2}, Lh4/m;->c()I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    iget v3, p0, Le4/c;->i:I

    .line 116
    .line 117
    invoke-direct {p0, v2, v3}, Le4/c;->n(II)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    iget-object v3, p0, Le4/c;->g:Lh4/m;

    .line 126
    .line 127
    invoke-virtual {v3}, Lh4/m;->a()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    iget v4, p0, Le4/c;->i:I

    .line 132
    .line 133
    invoke-direct {p0, v3, v4}, Le4/c;->n(II)I

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    filled-new-array {v1, v2, p0}, [I

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {v0, p0}, Ln8/a;->g(I[I)I

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    const/16 v0, 0xff

    .line 150
    .line 151
    if-ne p0, v0, :cond_1

    .line 152
    .line 153
    const/4 p0, -0x1

    .line 154
    return p0

    .line 155
    :cond_1
    const/4 p0, -0x3

    .line 156
    return p0
.end method

.method public final h()Lh4/k;
    .locals 3

    .line 1
    iget-object v0, p0, Le4/c;->e:LA8/d;

    .line 2
    .line 3
    sget-object v1, Le4/c;->z:[Lkotlin/reflect/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-interface {v0, p0, v1}, LA8/d;->a(Ljava/lang/Object;Lkotlin/reflect/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lh4/k;

    .line 13
    .line 14
    return-object p0
.end method

.method public invalidateSelf()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Le4/c;->m:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o(Lh4/t;Ljava/lang/Integer;)V
    .locals 2

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Le4/c;->f:[Ljava/lang/Integer;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0, v1, v0}, Lh4/g;->b([Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)[Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    iput-object v0, p0, Le4/c;->f:[Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    aput-object p2, v0, p1

    .line 25
    .line 26
    :cond_1
    iput-boolean v1, p0, Le4/c;->m:Z

    .line 27
    .line 28
    invoke-virtual {p0}, Le4/c;->invalidateSelf()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    const-string v0, "bounds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Le4/c;->m:Z

    .line 11
    .line 12
    return-void
.end method

.method public final p(Lh4/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le4/c;->d:Lh4/h;

    .line 2
    .line 3
    return-void
.end method

.method public final q(Lh4/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le4/c;->c:Lh4/j;

    .line 2
    .line 3
    return-void
.end method

.method public final r(Lh4/k;)V
    .locals 3

    .line 1
    iget-object v0, p0, Le4/c;->e:LA8/d;

    .line 2
    .line 3
    sget-object v1, Le4/c;->z:[Lkotlin/reflect/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-interface {v0, p0, v1, p1}, LA8/d;->b(Ljava/lang/Object;Lkotlin/reflect/k;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s(IF)V
    .locals 2

    .line 1
    iget-object v0, p0, Le4/c;->b:Lcom/facebook/react/uimanager/V;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/V;->b(I)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lcom/facebook/react/uimanager/m;->b(Ljava/lang/Float;Ljava/lang/Float;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Le4/c;->b:Lcom/facebook/react/uimanager/V;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/uimanager/V;->c(IF)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    const/4 p2, 0x1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    if-eq p1, p2, :cond_2

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    if-eq p1, v0, :cond_2

    .line 39
    .line 40
    const/4 v0, 0x3

    .line 41
    if-eq p1, v0, :cond_2

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    if-eq p1, v0, :cond_2

    .line 45
    .line 46
    const/4 v0, 0x5

    .line 47
    if-eq p1, v0, :cond_2

    .line 48
    .line 49
    const/16 v0, 0x8

    .line 50
    .line 51
    if-eq p1, v0, :cond_2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    iput-boolean p2, p0, Le4/c;->m:Z

    .line 55
    .line 56
    :goto_1
    invoke-virtual {p0}, Le4/c;->invalidateSelf()V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method public setAlpha(I)V
    .locals 0

    .line 1
    iput p1, p0, Le4/c;->i:I

    .line 2
    .line 3
    invoke-virtual {p0}, Le4/c;->invalidateSelf()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method
