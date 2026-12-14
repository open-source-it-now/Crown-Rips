.class public final Le4/b;
.super Landroid/graphics/drawable/Drawable;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Lh4/j;

.field private c:Lh4/h;

.field private d:Z

.field private e:Landroid/graphics/Path;

.field private f:Landroid/graphics/RectF;

.field private g:Landroid/graphics/RectF;

.field private h:Ljava/util/List;

.field private i:Ljava/util/List;

.field private j:Ljava/util/List;

.field private k:Ljava/util/List;

.field private final l:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lh4/j;Lh4/h;)V
    .locals 1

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
    iput-object p1, p0, Le4/b;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Le4/b;->b:Lh4/j;

    .line 12
    .line 13
    iput-object p3, p0, Le4/b;->c:Lh4/h;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Le4/b;->d:Z

    .line 17
    .line 18
    new-instance p2, Landroid/graphics/Paint;

    .line 19
    .line 20
    invoke-direct {p2, p1}, Landroid/graphics/Paint;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Le4/b;->l:Landroid/graphics/Paint;

    .line 29
    .line 30
    return-void
.end method

.method private final a(FFFFLh4/e;Lh4/c;)Lkotlin/Pair;
    .locals 4

    .line 1
    instance-of v0, p5, Lh4/e$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p5, Lh4/e$b;

    .line 6
    .line 7
    invoke-virtual {p5}, Lh4/e$b;->a()Lh4/f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lh4/f;->a()Lcom/facebook/react/uimanager/v;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p5}, Lh4/e$b;->a()Lh4/f;

    .line 16
    .line 17
    .line 18
    move-result-object p5

    .line 19
    invoke-virtual {p5}, Lh4/f;->b()Lcom/facebook/react/uimanager/v;

    .line 20
    .line 21
    .line 22
    move-result-object p5

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    if-eqz p5, :cond_0

    .line 26
    .line 27
    invoke-direct {p0, v0, p1}, Le4/b;->e(Lcom/facebook/react/uimanager/v;F)F

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    invoke-direct {p0, p5, p2}, Le4/b;->e(Lcom/facebook/react/uimanager/v;F)F

    .line 32
    .line 33
    .line 34
    move-result p4

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    if-eqz p6, :cond_1

    .line 37
    .line 38
    invoke-virtual {p6}, Lh4/c;->a()Lh4/d;

    .line 39
    .line 40
    .line 41
    move-result-object p5

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move-object p5, p0

    .line 44
    :goto_0
    sget-object v0, Lh4/d;->c:Lh4/d;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    if-ne p5, v0, :cond_2

    .line 48
    .line 49
    cmpl-float p5, p3, v1

    .line 50
    .line 51
    if-lez p5, :cond_2

    .line 52
    .line 53
    rem-float p5, p1, p3

    .line 54
    .line 55
    invoke-static {p5, v1}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 56
    .line 57
    .line 58
    move-result p5

    .line 59
    if-nez p5, :cond_2

    .line 60
    .line 61
    div-float p5, p1, p3

    .line 62
    .line 63
    float-to-double v2, p5

    .line 64
    invoke-static {v2, v3}, Ljava/lang/Math;->rint(D)D

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    double-to-float p5, v2

    .line 69
    cmpl-float v2, p5, v1

    .line 70
    .line 71
    if-lez v2, :cond_2

    .line 72
    .line 73
    div-float p3, p1, p5

    .line 74
    .line 75
    :cond_2
    if-eqz p6, :cond_3

    .line 76
    .line 77
    invoke-virtual {p6}, Lh4/c;->b()Lh4/d;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    :cond_3
    if-ne p0, v0, :cond_4

    .line 82
    .line 83
    cmpl-float p0, p4, v1

    .line 84
    .line 85
    if-lez p0, :cond_4

    .line 86
    .line 87
    rem-float p0, p2, p4

    .line 88
    .line 89
    invoke-static {p0, v1}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-nez p0, :cond_4

    .line 94
    .line 95
    div-float p0, p2, p4

    .line 96
    .line 97
    float-to-double p0, p0

    .line 98
    invoke-static {p0, p1}, Ljava/lang/Math;->rint(D)D

    .line 99
    .line 100
    .line 101
    move-result-wide p0

    .line 102
    double-to-float p0, p0

    .line 103
    cmpl-float p1, p0, v1

    .line 104
    .line 105
    if-lez p1, :cond_4

    .line 106
    .line 107
    div-float p4, p2, p0

    .line 108
    .line 109
    :cond_4
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p0, p1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0
.end method

.method private final b(FFLh4/b;)Lkotlin/Pair;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, p0, Le4/b;->f:Landroid/graphics/RectF;

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-static {v1, v1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-virtual {v2}, Landroid/graphics/RectF;->width()F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sub-float/2addr v1, p1

    .line 20
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    sub-float/2addr p1, p2

    .line 25
    const/4 p2, 0x0

    .line 26
    if-eqz p3, :cond_1

    .line 27
    .line 28
    invoke-virtual {p3}, Lh4/b;->b()Lcom/facebook/react/uimanager/v;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v3, p2

    .line 34
    :goto_0
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {p3}, Lh4/b;->b()Lcom/facebook/react/uimanager/v;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-direct {p0, v3, v1}, Le4/b;->e(Lcom/facebook/react/uimanager/v;F)F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    if-eqz p3, :cond_3

    .line 46
    .line 47
    invoke-virtual {p3}, Lh4/b;->c()Lcom/facebook/react/uimanager/v;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    move-object v3, p2

    .line 53
    :goto_1
    if-eqz v3, :cond_4

    .line 54
    .line 55
    invoke-virtual {p3}, Lh4/b;->c()Lcom/facebook/react/uimanager/v;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-direct {p0, v3, v1}, Le4/b;->e(Lcom/facebook/react/uimanager/v;F)F

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    sub-float/2addr v1, v3

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    move v1, v0

    .line 66
    :goto_2
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 67
    .line 68
    add-float/2addr v1, v3

    .line 69
    if-eqz p3, :cond_5

    .line 70
    .line 71
    invoke-virtual {p3}, Lh4/b;->d()Lcom/facebook/react/uimanager/v;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    goto :goto_3

    .line 76
    :cond_5
    move-object v3, p2

    .line 77
    :goto_3
    if-eqz v3, :cond_6

    .line 78
    .line 79
    invoke-virtual {p3}, Lh4/b;->d()Lcom/facebook/react/uimanager/v;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-direct {p0, p2, p1}, Le4/b;->e(Lcom/facebook/react/uimanager/v;F)F

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    if-eqz p3, :cond_7

    .line 89
    .line 90
    invoke-virtual {p3}, Lh4/b;->a()Lcom/facebook/react/uimanager/v;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    :cond_7
    if-eqz p2, :cond_8

    .line 95
    .line 96
    invoke-virtual {p3}, Lh4/b;->a()Lcom/facebook/react/uimanager/v;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-direct {p0, p2, p1}, Le4/b;->e(Lcom/facebook/react/uimanager/v;F)F

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    sub-float v0, p1, p0

    .line 105
    .line 106
    :cond_8
    :goto_4
    iget p0, v2, Landroid/graphics/RectF;->top:F

    .line 107
    .line 108
    add-float/2addr v0, p0

    .line 109
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p0, p1}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0
.end method

.method private final c()Landroid/graphics/RectF;
    .locals 6

    .line 1
    iget-object v0, p0, Le4/b;->c:Lh4/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object p0, p0, Le4/b;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p0}, Lh4/h;->a(ILandroid/content/Context;)Landroid/graphics/RectF;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    new-instance v0, Landroid/graphics/RectF;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget v2, p0, Landroid/graphics/RectF;->left:F

    .line 23
    .line 24
    sget-object v3, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 25
    .line 26
    invoke-virtual {v3, v2}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v1

    .line 32
    :goto_1
    if-eqz p0, :cond_2

    .line 33
    .line 34
    iget v3, p0, Landroid/graphics/RectF;->top:F

    .line 35
    .line 36
    sget-object v4, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 37
    .line 38
    invoke-virtual {v4, v3}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move v3, v1

    .line 44
    :goto_2
    if-eqz p0, :cond_3

    .line 45
    .line 46
    iget v4, p0, Landroid/graphics/RectF;->right:F

    .line 47
    .line 48
    sget-object v5, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 49
    .line 50
    invoke-virtual {v5, v4}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    move v4, v1

    .line 56
    :goto_3
    if-eqz p0, :cond_4

    .line 57
    .line 58
    iget p0, p0, Landroid/graphics/RectF;->bottom:F

    .line 59
    .line 60
    sget-object v1, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 61
    .line 62
    invoke-virtual {v1, p0}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    :cond_4
    invoke-direct {v0, v2, v3, v4, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 67
    .line 68
    .line 69
    return-object v0
.end method

.method private final d(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p0, v0}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-nez p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    cmpg-float p0, p0, v0

    .line 17
    .line 18
    if-ltz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-static {p0, v0}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    cmpg-float p0, p0, v0

    .line 35
    .line 36
    if-ltz p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-static {p0, v0}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    cmpg-float p0, p0, v0

    .line 53
    .line 54
    if-ltz p0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    invoke-static {p0, v0}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-nez p0, :cond_1

    .line 65
    .line 66
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    cmpg-float p0, p0, v0

    .line 71
    .line 72
    if-gez p0, :cond_0

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const/4 p0, 0x0

    .line 76
    return p0

    .line 77
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 78
    return p0
.end method

.method private final e(Lcom/facebook/react/uimanager/v;F)F
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/facebook/react/uimanager/v;->a()Lcom/facebook/react/uimanager/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/facebook/react/uimanager/w;->b:Lcom/facebook/react/uimanager/w;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/facebook/react/uimanager/v;->b(F)F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    sget-object p0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lcom/facebook/react/uimanager/v;->b(F)F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0, p1}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method private final l()V
    .locals 13

    .line 1
    iget-boolean v0, p0, Le4/b;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_8

    .line 6
    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Le4/b;->d:Z

    .line 9
    .line 10
    invoke-direct {p0}, Le4/b;->c()Landroid/graphics/RectF;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Landroid/graphics/RectF;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget v3, v3, Landroid/graphics/Rect;->left:I

    .line 21
    .line 22
    int-to-float v3, v3

    .line 23
    iget v4, v1, Landroid/graphics/RectF;->left:F

    .line 24
    .line 25
    add-float/2addr v3, v4

    .line 26
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget v4, v4, Landroid/graphics/Rect;->top:I

    .line 31
    .line 32
    int-to-float v4, v4

    .line 33
    iget v5, v1, Landroid/graphics/RectF;->top:F

    .line 34
    .line 35
    add-float/2addr v4, v5

    .line 36
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    iget v5, v5, Landroid/graphics/Rect;->right:I

    .line 41
    .line 42
    int-to-float v5, v5

    .line 43
    iget v6, v1, Landroid/graphics/RectF;->right:F

    .line 44
    .line 45
    sub-float/2addr v5, v6

    .line 46
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    .line 51
    .line 52
    int-to-float v6, v6

    .line 53
    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    .line 54
    .line 55
    sub-float/2addr v6, v1

    .line 56
    invoke-direct {v2, v3, v4, v5, v6}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 57
    .line 58
    .line 59
    iput-object v2, p0, Le4/b;->f:Landroid/graphics/RectF;

    .line 60
    .line 61
    new-instance v1, Landroid/graphics/RectF;

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {v1, v2}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 68
    .line 69
    .line 70
    iput-object v1, p0, Le4/b;->g:Landroid/graphics/RectF;

    .line 71
    .line 72
    iget-object v1, p0, Le4/b;->b:Lh4/j;

    .line 73
    .line 74
    if-eqz v1, :cond_1

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    iget-object v3, p0, Le4/b;->a:Landroid/content/Context;

    .line 81
    .line 82
    sget-object v4, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 83
    .line 84
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    invoke-virtual {v4, v5}, Lcom/facebook/react/uimanager/z;->f(I)F

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v6}, Landroid/graphics/Rect;->height()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-virtual {v4, v6}, Lcom/facebook/react/uimanager/z;->f(I)F

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    invoke-virtual {v1, v2, v3, v5, v4}, Lh4/j;->c(ILandroid/content/Context;FF)Lh4/p;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    goto :goto_0

    .line 113
    :cond_1
    const/4 v1, 0x0

    .line 114
    :goto_0
    iget-object v2, p0, Le4/b;->b:Lh4/j;

    .line 115
    .line 116
    if-eqz v2, :cond_b

    .line 117
    .line 118
    invoke-virtual {v2}, Lh4/j;->b()Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    const/4 v3, 0x1

    .line 123
    if-ne v2, v3, :cond_b

    .line 124
    .line 125
    iget-object v2, p0, Le4/b;->g:Landroid/graphics/RectF;

    .line 126
    .line 127
    if-nez v2, :cond_2

    .line 128
    .line 129
    goto/16 :goto_8

    .line 130
    .line 131
    :cond_2
    new-instance v4, Landroid/graphics/Path;

    .line 132
    .line 133
    invoke-direct {v4}, Landroid/graphics/Path;-><init>()V

    .line 134
    .line 135
    .line 136
    iput-object v4, p0, Le4/b;->e:Landroid/graphics/Path;

    .line 137
    .line 138
    const/4 p0, 0x0

    .line 139
    if-eqz v1, :cond_3

    .line 140
    .line 141
    invoke-virtual {v1}, Lh4/p;->c()Lh4/q;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    if-eqz v5, :cond_3

    .line 146
    .line 147
    invoke-virtual {v5}, Lh4/q;->a()F

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    sget-object v6, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 152
    .line 153
    invoke-virtual {v6, v5}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 154
    .line 155
    .line 156
    move-result v5

    .line 157
    goto :goto_1

    .line 158
    :cond_3
    move v5, p0

    .line 159
    :goto_1
    if-eqz v1, :cond_4

    .line 160
    .line 161
    invoke-virtual {v1}, Lh4/p;->c()Lh4/q;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    if-eqz v6, :cond_4

    .line 166
    .line 167
    invoke-virtual {v6}, Lh4/q;->b()F

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    sget-object v7, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 172
    .line 173
    invoke-virtual {v7, v6}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    goto :goto_2

    .line 178
    :cond_4
    move v6, p0

    .line 179
    :goto_2
    if-eqz v1, :cond_5

    .line 180
    .line 181
    invoke-virtual {v1}, Lh4/p;->d()Lh4/q;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    if-eqz v7, :cond_5

    .line 186
    .line 187
    invoke-virtual {v7}, Lh4/q;->a()F

    .line 188
    .line 189
    .line 190
    move-result v7

    .line 191
    sget-object v8, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 192
    .line 193
    invoke-virtual {v8, v7}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 194
    .line 195
    .line 196
    move-result v7

    .line 197
    goto :goto_3

    .line 198
    :cond_5
    move v7, p0

    .line 199
    :goto_3
    if-eqz v1, :cond_6

    .line 200
    .line 201
    invoke-virtual {v1}, Lh4/p;->d()Lh4/q;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    if-eqz v8, :cond_6

    .line 206
    .line 207
    invoke-virtual {v8}, Lh4/q;->b()F

    .line 208
    .line 209
    .line 210
    move-result v8

    .line 211
    sget-object v9, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 212
    .line 213
    invoke-virtual {v9, v8}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    goto :goto_4

    .line 218
    :cond_6
    move v8, p0

    .line 219
    :goto_4
    if-eqz v1, :cond_7

    .line 220
    .line 221
    invoke-virtual {v1}, Lh4/p;->b()Lh4/q;

    .line 222
    .line 223
    .line 224
    move-result-object v9

    .line 225
    if-eqz v9, :cond_7

    .line 226
    .line 227
    invoke-virtual {v9}, Lh4/q;->a()F

    .line 228
    .line 229
    .line 230
    move-result v9

    .line 231
    sget-object v10, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 232
    .line 233
    invoke-virtual {v10, v9}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 234
    .line 235
    .line 236
    move-result v9

    .line 237
    goto :goto_5

    .line 238
    :cond_7
    move v9, p0

    .line 239
    :goto_5
    if-eqz v1, :cond_8

    .line 240
    .line 241
    invoke-virtual {v1}, Lh4/p;->b()Lh4/q;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    if-eqz v10, :cond_8

    .line 246
    .line 247
    invoke-virtual {v10}, Lh4/q;->b()F

    .line 248
    .line 249
    .line 250
    move-result v10

    .line 251
    sget-object v11, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 252
    .line 253
    invoke-virtual {v11, v10}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 254
    .line 255
    .line 256
    move-result v10

    .line 257
    goto :goto_6

    .line 258
    :cond_8
    move v10, p0

    .line 259
    :goto_6
    if-eqz v1, :cond_9

    .line 260
    .line 261
    invoke-virtual {v1}, Lh4/p;->a()Lh4/q;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    if-eqz v11, :cond_9

    .line 266
    .line 267
    invoke-virtual {v11}, Lh4/q;->a()F

    .line 268
    .line 269
    .line 270
    move-result v11

    .line 271
    sget-object v12, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 272
    .line 273
    invoke-virtual {v12, v11}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 274
    .line 275
    .line 276
    move-result v11

    .line 277
    goto :goto_7

    .line 278
    :cond_9
    move v11, p0

    .line 279
    :goto_7
    if-eqz v1, :cond_a

    .line 280
    .line 281
    invoke-virtual {v1}, Lh4/p;->a()Lh4/q;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    if-eqz v1, :cond_a

    .line 286
    .line 287
    invoke-virtual {v1}, Lh4/q;->b()F

    .line 288
    .line 289
    .line 290
    move-result p0

    .line 291
    sget-object v1, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 292
    .line 293
    invoke-virtual {v1, p0}, Lcom/facebook/react/uimanager/z;->b(F)F

    .line 294
    .line 295
    .line 296
    move-result p0

    .line 297
    :cond_a
    const/16 v1, 0x8

    .line 298
    .line 299
    new-array v1, v1, [F

    .line 300
    .line 301
    aput v5, v1, v0

    .line 302
    .line 303
    aput v6, v1, v3

    .line 304
    .line 305
    const/4 v0, 0x2

    .line 306
    aput v7, v1, v0

    .line 307
    .line 308
    const/4 v0, 0x3

    .line 309
    aput v8, v1, v0

    .line 310
    .line 311
    const/4 v0, 0x4

    .line 312
    aput v9, v1, v0

    .line 313
    .line 314
    const/4 v0, 0x5

    .line 315
    aput v10, v1, v0

    .line 316
    .line 317
    const/4 v0, 0x6

    .line 318
    aput v11, v1, v0

    .line 319
    .line 320
    const/4 v0, 0x7

    .line 321
    aput p0, v1, v0

    .line 322
    .line 323
    sget-object p0, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 324
    .line 325
    invoke-virtual {v4, v2, v1, p0}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :cond_b
    iget-object v0, p0, Le4/b;->g:Landroid/graphics/RectF;

    .line 330
    .line 331
    if-nez v0, :cond_c

    .line 332
    .line 333
    :goto_8
    return-void

    .line 334
    :cond_c
    new-instance v1, Landroid/graphics/Path;

    .line 335
    .line 336
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 337
    .line 338
    .line 339
    iput-object v1, p0, Le4/b;->e:Landroid/graphics/Path;

    .line 340
    .line 341
    sget-object p0, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 342
    .line 343
    invoke-virtual {v1, v0, p0}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    .line 344
    .line 345
    .line 346
    return-void
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const-string v1, "canvas"

    .line 6
    .line 7
    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Le4/b;->h:Ljava/util/List;

    .line 11
    .line 12
    if-eqz v1, :cond_20

    .line 13
    .line 14
    const/4 v8, 0x1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-ne v1, v8, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-direct {v0}, Le4/b;->l()V

    .line 25
    .line 26
    .line 27
    iget-object v9, v0, Le4/b;->g:Landroid/graphics/RectF;

    .line 28
    .line 29
    if-nez v9, :cond_1

    .line 30
    .line 31
    goto/16 :goto_13

    .line 32
    .line 33
    :cond_1
    iget-object v10, v0, Le4/b;->f:Landroid/graphics/RectF;

    .line 34
    .line 35
    if-nez v10, :cond_2

    .line 36
    .line 37
    goto/16 :goto_13

    .line 38
    .line 39
    :cond_2
    invoke-direct {v0, v10, v9}, Le4/b;->d(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    goto/16 :goto_13

    .line 46
    .line 47
    :cond_3
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 48
    .line 49
    .line 50
    iget-object v1, v0, Le4/b;->e:Landroid/graphics/Path;

    .line 51
    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    invoke-virtual {v7, v1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 55
    .line 56
    .line 57
    :cond_4
    iget-object v11, v0, Le4/b;->h:Ljava/util/List;

    .line 58
    .line 59
    if-eqz v11, :cond_1f

    .line 60
    .line 61
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    add-int/lit8 v1, v1, -0x1

    .line 66
    .line 67
    if-ltz v1, :cond_1f

    .line 68
    .line 69
    :goto_0
    add-int/lit8 v12, v1, -0x1

    .line 70
    .line 71
    invoke-interface {v11, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    move-object v13, v2

    .line 76
    check-cast v13, Lh4/a;

    .line 77
    .line 78
    iget-object v2, v0, Le4/b;->i:Ljava/util/List;

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    if-eqz v2, :cond_6

    .line 82
    .line 83
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-nez v4, :cond_5

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    move-object v2, v3

    .line 91
    :goto_1
    if-eqz v2, :cond_6

    .line 92
    .line 93
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    rem-int v4, v1, v4

    .line 98
    .line 99
    invoke-static {v2, v4}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Lh4/e;

    .line 104
    .line 105
    move-object v5, v2

    .line 106
    goto :goto_2

    .line 107
    :cond_6
    move-object v5, v3

    .line 108
    :goto_2
    iget-object v2, v0, Le4/b;->k:Ljava/util/List;

    .line 109
    .line 110
    if-eqz v2, :cond_8

    .line 111
    .line 112
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-nez v4, :cond_7

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_7
    move-object v2, v3

    .line 120
    :goto_3
    if-eqz v2, :cond_8

    .line 121
    .line 122
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    rem-int v4, v1, v4

    .line 127
    .line 128
    invoke-static {v2, v4}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Lh4/c;

    .line 133
    .line 134
    move-object v6, v2

    .line 135
    goto :goto_4

    .line 136
    :cond_8
    move-object v6, v3

    .line 137
    :goto_4
    iget-object v2, v0, Le4/b;->j:Ljava/util/List;

    .line 138
    .line 139
    if-eqz v2, :cond_a

    .line 140
    .line 141
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-nez v4, :cond_9

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_9
    move-object v2, v3

    .line 149
    :goto_5
    if-eqz v2, :cond_a

    .line 150
    .line 151
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    rem-int/2addr v1, v3

    .line 156
    invoke-static {v2, v1}, Lkotlin/collections/CollectionsKt;->l0(Ljava/util/List;I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    move-object v3, v1

    .line 161
    check-cast v3, Lh4/b;

    .line 162
    .line 163
    :cond_a
    move-object v14, v3

    .line 164
    invoke-virtual {v10}, Landroid/graphics/RectF;->width()F

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    invoke-virtual {v10}, Landroid/graphics/RectF;->height()F

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-virtual {v10}, Landroid/graphics/RectF;->width()F

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    invoke-virtual {v10}, Landroid/graphics/RectF;->height()F

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    invoke-direct/range {v0 .. v6}, Le4/b;->a(FFFFLh4/e;Lh4/c;)Lkotlin/Pair;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    move-object v2, v6

    .line 185
    move-object v6, v0

    .line 186
    invoke-virtual {v1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    check-cast v0, Ljava/lang/Number;

    .line 191
    .line 192
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    invoke-virtual {v1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Ljava/lang/Number;

    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    const/4 v0, 0x0

    .line 207
    cmpg-float v1, v3, v0

    .line 208
    .line 209
    if-lez v1, :cond_b

    .line 210
    .line 211
    cmpg-float v1, v4, v0

    .line 212
    .line 213
    if-gtz v1, :cond_c

    .line 214
    .line 215
    :cond_b
    move/from16 v16, v8

    .line 216
    .line 217
    move-object v8, v9

    .line 218
    move-object v13, v10

    .line 219
    goto/16 :goto_11

    .line 220
    .line 221
    :cond_c
    iget-object v1, v6, Le4/b;->l:Landroid/graphics/Paint;

    .line 222
    .line 223
    invoke-virtual {v13, v3, v4}, Lh4/a;->a(FF)Landroid/graphics/Shader;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 228
    .line 229
    .line 230
    invoke-direct {v6, v3, v4, v14}, Le4/b;->b(FFLh4/b;)Lkotlin/Pair;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-virtual {v1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    check-cast v5, Ljava/lang/Number;

    .line 239
    .line 240
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    invoke-virtual {v1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    check-cast v1, Ljava/lang/Number;

    .line 249
    .line 250
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    if-eqz v2, :cond_d

    .line 255
    .line 256
    invoke-virtual {v2}, Lh4/c;->a()Lh4/d;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    if-nez v13, :cond_e

    .line 261
    .line 262
    :cond_d
    sget-object v13, Lh4/d;->a:Lh4/d;

    .line 263
    .line 264
    :cond_e
    sget-object v14, Lh4/d;->b:Lh4/d;

    .line 265
    .line 266
    const/4 v15, 0x2

    .line 267
    if-ne v13, v14, :cond_12

    .line 268
    .line 269
    int-to-float v13, v15

    .line 270
    mul-float/2addr v13, v3

    .line 271
    invoke-virtual {v9}, Landroid/graphics/RectF;->width()F

    .line 272
    .line 273
    .line 274
    move-result v16

    .line 275
    sub-float v13, v16, v13

    .line 276
    .line 277
    move/from16 v16, v8

    .line 278
    .line 279
    move-object/from16 v17, v9

    .line 280
    .line 281
    float-to-double v8, v3

    .line 282
    invoke-static {v8, v9}, Ljava/lang/Math;->rint(D)D

    .line 283
    .line 284
    .line 285
    move-result-wide v8

    .line 286
    double-to-float v8, v8

    .line 287
    cmpl-float v9, v8, v0

    .line 288
    .line 289
    if-lez v9, :cond_10

    .line 290
    .line 291
    cmpl-float v9, v13, v0

    .line 292
    .line 293
    if-gtz v9, :cond_f

    .line 294
    .line 295
    invoke-static {v13, v0}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 296
    .line 297
    .line 298
    move-result v9

    .line 299
    if-eqz v9, :cond_10

    .line 300
    .line 301
    :cond_f
    move v9, v0

    .line 302
    move/from16 v18, v1

    .line 303
    .line 304
    goto :goto_6

    .line 305
    :cond_10
    move v9, v0

    .line 306
    move/from16 v18, v1

    .line 307
    .line 308
    move-object/from16 v8, v17

    .line 309
    .line 310
    goto :goto_7

    .line 311
    :goto_6
    float-to-double v0, v13

    .line 312
    invoke-static {v0, v1}, Ljava/lang/Math;->rint(D)D

    .line 313
    .line 314
    .line 315
    move-result-wide v0

    .line 316
    double-to-float v0, v0

    .line 317
    div-float/2addr v0, v8

    .line 318
    float-to-double v0, v0

    .line 319
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 320
    .line 321
    .line 322
    move-result-wide v0

    .line 323
    double-to-float v0, v0

    .line 324
    float-to-int v0, v0

    .line 325
    int-to-float v1, v0

    .line 326
    mul-float/2addr v1, v3

    .line 327
    sub-float/2addr v13, v1

    .line 328
    add-int/lit8 v1, v0, 0x2

    .line 329
    .line 330
    add-int/lit8 v0, v0, 0x1

    .line 331
    .line 332
    int-to-float v0, v0

    .line 333
    div-float v0, v13, v0

    .line 334
    .line 335
    move-object/from16 v8, v17

    .line 336
    .line 337
    iget v5, v8, Landroid/graphics/RectF;->left:F

    .line 338
    .line 339
    move-object/from16 v17, v2

    .line 340
    .line 341
    move/from16 v19, v9

    .line 342
    .line 343
    move-object v13, v10

    .line 344
    move v10, v0

    .line 345
    move v0, v1

    .line 346
    goto :goto_a

    .line 347
    :cond_11
    :goto_7
    move-object/from16 v17, v2

    .line 348
    .line 349
    move/from16 v19, v9

    .line 350
    .line 351
    move-object v13, v10

    .line 352
    move/from16 v0, v16

    .line 353
    .line 354
    :goto_8
    move/from16 v10, v19

    .line 355
    .line 356
    goto :goto_a

    .line 357
    :cond_12
    move/from16 v18, v1

    .line 358
    .line 359
    move/from16 v16, v8

    .line 360
    .line 361
    move-object v8, v9

    .line 362
    move v9, v0

    .line 363
    sget-object v0, Lh4/d;->c:Lh4/d;

    .line 364
    .line 365
    if-eq v13, v0, :cond_13

    .line 366
    .line 367
    sget-object v0, Lh4/d;->a:Lh4/d;

    .line 368
    .line 369
    if-ne v13, v0, :cond_11

    .line 370
    .line 371
    :cond_13
    float-to-double v0, v3

    .line 372
    invoke-static {v0, v1}, Ljava/lang/Math;->rint(D)D

    .line 373
    .line 374
    .line 375
    move-result-wide v0

    .line 376
    double-to-float v0, v0

    .line 377
    cmpl-float v1, v0, v9

    .line 378
    .line 379
    if-lez v1, :cond_14

    .line 380
    .line 381
    move v1, v9

    .line 382
    move-object v13, v10

    .line 383
    float-to-double v9, v5

    .line 384
    invoke-static {v9, v10}, Ljava/lang/Math;->rint(D)D

    .line 385
    .line 386
    .line 387
    move-result-wide v9

    .line 388
    double-to-float v9, v9

    .line 389
    div-float/2addr v9, v0

    .line 390
    float-to-double v9, v9

    .line 391
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 392
    .line 393
    .line 394
    move-result-wide v9

    .line 395
    double-to-float v9, v9

    .line 396
    float-to-int v9, v9

    .line 397
    invoke-virtual {v8}, Landroid/graphics/RectF;->width()F

    .line 398
    .line 399
    .line 400
    move-result v10

    .line 401
    sub-float/2addr v10, v5

    .line 402
    move/from16 v19, v1

    .line 403
    .line 404
    move-object/from16 v17, v2

    .line 405
    .line 406
    float-to-double v1, v10

    .line 407
    invoke-static {v1, v2}, Ljava/lang/Math;->rint(D)D

    .line 408
    .line 409
    .line 410
    move-result-wide v1

    .line 411
    double-to-float v1, v1

    .line 412
    div-float/2addr v1, v0

    .line 413
    float-to-double v0, v1

    .line 414
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 415
    .line 416
    .line 417
    move-result-wide v0

    .line 418
    double-to-float v0, v0

    .line 419
    float-to-int v0, v0

    .line 420
    add-int/2addr v0, v9

    .line 421
    int-to-float v1, v9

    .line 422
    mul-float/2addr v1, v3

    .line 423
    sub-float/2addr v5, v1

    .line 424
    move v1, v0

    .line 425
    goto :goto_9

    .line 426
    :cond_14
    move-object/from16 v17, v2

    .line 427
    .line 428
    move/from16 v19, v9

    .line 429
    .line 430
    move-object v13, v10

    .line 431
    move/from16 v1, v16

    .line 432
    .line 433
    :goto_9
    move v0, v1

    .line 434
    goto :goto_8

    .line 435
    :goto_a
    if-eqz v17, :cond_15

    .line 436
    .line 437
    invoke-virtual/range {v17 .. v17}, Lh4/c;->b()Lh4/d;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    if-nez v1, :cond_16

    .line 442
    .line 443
    :cond_15
    sget-object v1, Lh4/d;->a:Lh4/d;

    .line 444
    .line 445
    :cond_16
    if-ne v1, v14, :cond_19

    .line 446
    .line 447
    int-to-float v1, v15

    .line 448
    mul-float/2addr v1, v4

    .line 449
    invoke-virtual {v8}, Landroid/graphics/RectF;->height()F

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    sub-float/2addr v2, v1

    .line 454
    float-to-double v14, v4

    .line 455
    invoke-static {v14, v15}, Ljava/lang/Math;->rint(D)D

    .line 456
    .line 457
    .line 458
    move-result-wide v14

    .line 459
    double-to-float v1, v14

    .line 460
    cmpl-float v9, v1, v19

    .line 461
    .line 462
    if-lez v9, :cond_18

    .line 463
    .line 464
    cmpl-float v9, v2, v19

    .line 465
    .line 466
    if-gtz v9, :cond_17

    .line 467
    .line 468
    move/from16 v9, v19

    .line 469
    .line 470
    invoke-static {v2, v9}, Lcom/facebook/react/uimanager/m;->a(FF)Z

    .line 471
    .line 472
    .line 473
    move-result v14

    .line 474
    if-eqz v14, :cond_18

    .line 475
    .line 476
    :cond_17
    float-to-double v14, v2

    .line 477
    invoke-static {v14, v15}, Ljava/lang/Math;->rint(D)D

    .line 478
    .line 479
    .line 480
    move-result-wide v14

    .line 481
    double-to-float v9, v14

    .line 482
    div-float/2addr v9, v1

    .line 483
    float-to-double v14, v9

    .line 484
    invoke-static {v14, v15}, Ljava/lang/Math;->floor(D)D

    .line 485
    .line 486
    .line 487
    move-result-wide v14

    .line 488
    double-to-float v1, v14

    .line 489
    float-to-int v1, v1

    .line 490
    int-to-float v9, v1

    .line 491
    mul-float/2addr v9, v4

    .line 492
    sub-float/2addr v2, v9

    .line 493
    add-int/lit8 v9, v1, 0x2

    .line 494
    .line 495
    add-int/lit8 v1, v1, 0x1

    .line 496
    .line 497
    int-to-float v1, v1

    .line 498
    div-float v1, v2, v1

    .line 499
    .line 500
    iget v2, v8, Landroid/graphics/RectF;->top:F

    .line 501
    .line 502
    move/from16 v18, v2

    .line 503
    .line 504
    move/from16 v17, v10

    .line 505
    .line 506
    move v10, v9

    .line 507
    move v9, v1

    .line 508
    goto :goto_e

    .line 509
    :cond_18
    move/from16 v17, v10

    .line 510
    .line 511
    move/from16 v10, v16

    .line 512
    .line 513
    :goto_b
    const/4 v9, 0x0

    .line 514
    goto :goto_e

    .line 515
    :cond_19
    sget-object v2, Lh4/d;->c:Lh4/d;

    .line 516
    .line 517
    if-eq v1, v2, :cond_1a

    .line 518
    .line 519
    sget-object v2, Lh4/d;->a:Lh4/d;

    .line 520
    .line 521
    if-ne v1, v2, :cond_18

    .line 522
    .line 523
    :cond_1a
    float-to-double v1, v4

    .line 524
    invoke-static {v1, v2}, Ljava/lang/Math;->rint(D)D

    .line 525
    .line 526
    .line 527
    move-result-wide v1

    .line 528
    double-to-float v1, v1

    .line 529
    const/4 v9, 0x0

    .line 530
    cmpl-float v2, v1, v9

    .line 531
    .line 532
    if-lez v2, :cond_1b

    .line 533
    .line 534
    move/from16 v2, v18

    .line 535
    .line 536
    float-to-double v14, v2

    .line 537
    invoke-static {v14, v15}, Ljava/lang/Math;->rint(D)D

    .line 538
    .line 539
    .line 540
    move-result-wide v14

    .line 541
    double-to-float v14, v14

    .line 542
    div-float/2addr v14, v1

    .line 543
    float-to-double v14, v14

    .line 544
    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    .line 545
    .line 546
    .line 547
    move-result-wide v14

    .line 548
    double-to-float v14, v14

    .line 549
    float-to-int v14, v14

    .line 550
    invoke-virtual {v8}, Landroid/graphics/RectF;->height()F

    .line 551
    .line 552
    .line 553
    move-result v15

    .line 554
    sub-float/2addr v15, v2

    .line 555
    move/from16 v17, v10

    .line 556
    .line 557
    float-to-double v9, v15

    .line 558
    invoke-static {v9, v10}, Ljava/lang/Math;->rint(D)D

    .line 559
    .line 560
    .line 561
    move-result-wide v9

    .line 562
    double-to-float v9, v9

    .line 563
    div-float/2addr v9, v1

    .line 564
    float-to-double v9, v9

    .line 565
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 566
    .line 567
    .line 568
    move-result-wide v9

    .line 569
    double-to-float v1, v9

    .line 570
    float-to-int v1, v1

    .line 571
    add-int/2addr v1, v14

    .line 572
    int-to-float v9, v14

    .line 573
    mul-float/2addr v9, v4

    .line 574
    sub-float/2addr v2, v9

    .line 575
    move v9, v1

    .line 576
    :goto_c
    move v1, v2

    .line 577
    goto :goto_d

    .line 578
    :cond_1b
    move/from16 v17, v10

    .line 579
    .line 580
    move/from16 v2, v18

    .line 581
    .line 582
    move/from16 v9, v16

    .line 583
    .line 584
    goto :goto_c

    .line 585
    :goto_d
    move/from16 v18, v1

    .line 586
    .line 587
    move v10, v9

    .line 588
    goto :goto_b

    .line 589
    :goto_e
    const/4 v14, 0x0

    .line 590
    move v15, v5

    .line 591
    move v1, v14

    .line 592
    :goto_f
    if-ge v1, v0, :cond_1d

    .line 593
    .line 594
    move v2, v14

    .line 595
    move/from16 v5, v18

    .line 596
    .line 597
    :goto_10
    if-ge v2, v10, :cond_1c

    .line 598
    .line 599
    invoke-virtual {v7}, Landroid/graphics/Canvas;->save()I

    .line 600
    .line 601
    .line 602
    invoke-virtual {v7, v15, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 603
    .line 604
    .line 605
    move/from16 v19, v2

    .line 606
    .line 607
    const/4 v2, 0x0

    .line 608
    move/from16 v20, v5

    .line 609
    .line 610
    iget-object v5, v6, Le4/b;->l:Landroid/graphics/Paint;

    .line 611
    .line 612
    move/from16 v21, v1

    .line 613
    .line 614
    const/4 v1, 0x0

    .line 615
    move-object/from16 v22, v7

    .line 616
    .line 617
    move v7, v0

    .line 618
    move-object/from16 v0, v22

    .line 619
    .line 620
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 621
    .line 622
    .line 623
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 624
    .line 625
    .line 626
    add-float v0, v4, v9

    .line 627
    .line 628
    add-float v5, v20, v0

    .line 629
    .line 630
    add-int/lit8 v2, v19, 0x1

    .line 631
    .line 632
    move v0, v7

    .line 633
    move/from16 v1, v21

    .line 634
    .line 635
    move-object/from16 v7, p1

    .line 636
    .line 637
    goto :goto_10

    .line 638
    :cond_1c
    move v7, v0

    .line 639
    move/from16 v21, v1

    .line 640
    .line 641
    add-float v0, v3, v17

    .line 642
    .line 643
    add-float/2addr v15, v0

    .line 644
    add-int/lit8 v1, v21, 0x1

    .line 645
    .line 646
    move v0, v7

    .line 647
    move-object/from16 v7, p1

    .line 648
    .line 649
    goto :goto_f

    .line 650
    :cond_1d
    :goto_11
    if-gez v12, :cond_1e

    .line 651
    .line 652
    goto :goto_12

    .line 653
    :cond_1e
    move-object/from16 v7, p1

    .line 654
    .line 655
    move-object v0, v6

    .line 656
    move-object v9, v8

    .line 657
    move v1, v12

    .line 658
    move-object v10, v13

    .line 659
    move/from16 v8, v16

    .line 660
    .line 661
    goto/16 :goto_0

    .line 662
    .line 663
    :cond_1f
    :goto_12
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 664
    .line 665
    .line 666
    :cond_20
    :goto_13
    return-void
.end method

.method public final f(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Le4/b;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Le4/b;->h:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {p0}, Le4/b;->invalidateSelf()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final g(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Le4/b;->j:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Le4/b;->j:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {p0}, Le4/b;->invalidateSelf()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public getOpacity()I
    .locals 2

    .line 1
    iget-object p0, p0, Le4/b;->l:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Paint;->getAlpha()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/16 v0, 0xff

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, -0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 v1, 0x1

    .line 14
    if-gt v1, p0, :cond_1

    .line 15
    .line 16
    if-ge p0, v0, :cond_1

    .line 17
    .line 18
    const/4 p0, -0x3

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, -0x2

    .line 21
    return p0
.end method

.method public final h(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Le4/b;->k:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Le4/b;->k:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {p0}, Le4/b;->invalidateSelf()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final i(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Le4/b;->i:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Le4/b;->i:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {p0}, Le4/b;->invalidateSelf()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public invalidateSelf()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Le4/b;->d:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final j(Lh4/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le4/b;->c:Lh4/h;

    .line 2
    .line 3
    return-void
.end method

.method public final k(Lh4/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le4/b;->b:Lh4/j;

    .line 2
    .line 3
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
    iput-boolean p1, p0, Le4/b;->d:Z

    .line 11
    .line 12
    return-void
.end method

.method public setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Le4/b;->l:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Le4/b;->invalidateSelf()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    .line 1
    return-void
.end method
