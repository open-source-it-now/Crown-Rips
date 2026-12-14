.class public final Lcom/facebook/react/fabric/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/bridge/UIManagerListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/fabric/n$a;
    }
.end annotation


# static fields
.field public static final i:Lcom/facebook/react/fabric/n$a;


# instance fields
.field private final a:Lcom/facebook/react/fabric/FabricUIManager;

.field private final b:LF3/h;

.field private final c:Ljava/util/LinkedHashMap;

.field private final d:Ljava/util/LinkedHashMap;

.field private e:Z

.field private final f:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/fabric/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/fabric/n$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/fabric/n;->i:Lcom/facebook/react/fabric/n$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/fabric/FabricUIManager;LF3/h;)V
    .locals 1

    .line 1
    const-string v0, "uiManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mountingManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/facebook/react/fabric/n;->a:Lcom/facebook/react/fabric/FabricUIManager;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/facebook/react/fabric/n;->b:LF3/h;

    .line 17
    .line 18
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/facebook/react/fabric/n;->c:Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/facebook/react/fabric/n;->d:Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    new-instance p1, Landroid/os/Handler;

    .line 33
    .line 34
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/facebook/react/fabric/n;->f:Landroid/os/Handler;

    .line 42
    .line 43
    return-void
.end method

.method public static synthetic a(IILandroid/graphics/Bitmap;IILcom/facebook/react/fabric/n;ILandroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/facebook/react/fabric/n;->f(IILandroid/graphics/Bitmap;IILcom/facebook/react/fabric/n;ILandroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/facebook/react/fabric/n;II)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/facebook/react/fabric/n;->n(Lcom/facebook/react/fabric/n;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/facebook/react/fabric/n;II)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/facebook/react/fabric/n;->h(Lcom/facebook/react/fabric/n;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/facebook/react/fabric/n;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/react/fabric/n;->j(Lcom/facebook/react/fabric/n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final e(Landroid/view/View;ILandroid/view/Window;)V
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-lez v2, :cond_2

    .line 16
    .line 17
    if-gtz v3, :cond_0

    .line 18
    .line 19
    goto/16 :goto_0

    .line 20
    .line 21
    :cond_0
    new-instance v1, Landroid/graphics/Rect;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    aget v5, v0, v4

    .line 25
    .line 26
    const/4 v6, 0x1

    .line 27
    aget v0, v0, v6

    .line 28
    .line 29
    add-int v6, v5, v2

    .line 30
    .line 31
    add-int v7, v0, v3

    .line 32
    .line 33
    invoke-direct {v1, v5, v0, v6, v7}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    new-instance v10, Landroid/graphics/Rect;

    .line 53
    .line 54
    iget v6, v1, Landroid/graphics/Rect;->left:I

    .line 55
    .line 56
    invoke-static {v6, v4}, Lkotlin/ranges/f;->c(II)I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    iget v7, v1, Landroid/graphics/Rect;->top:I

    .line 61
    .line 62
    invoke-static {v7, v4}, Lkotlin/ranges/f;->c(II)I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    iget v7, v1, Landroid/graphics/Rect;->right:I

    .line 67
    .line 68
    invoke-static {v7, v0}, Lkotlin/ranges/f;->g(II)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iget v7, v1, Landroid/graphics/Rect;->bottom:I

    .line 73
    .line 74
    invoke-static {v7, v5}, Lkotlin/ranges/f;->g(II)I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-direct {v10, v6, v4, v0, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v10}, Landroid/graphics/Rect;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {v10}, Landroid/graphics/Rect;->height()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 97
    .line 98
    invoke-static {v0, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    iget v0, v10, Landroid/graphics/Rect;->left:I

    .line 103
    .line 104
    iget v5, v1, Landroid/graphics/Rect;->left:I

    .line 105
    .line 106
    sub-int v5, v0, v5

    .line 107
    .line 108
    iget v0, v10, Landroid/graphics/Rect;->top:I

    .line 109
    .line 110
    iget v1, v1, Landroid/graphics/Rect;->top:I

    .line 111
    .line 112
    sub-int v6, v0, v1

    .line 113
    .line 114
    :try_start_0
    new-instance v1, Lcom/facebook/react/fabric/m;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    move-object v7, p0

    .line 117
    move-object v9, p1

    .line 118
    move v8, p2

    .line 119
    :try_start_1
    invoke-direct/range {v1 .. v9}, Lcom/facebook/react/fabric/m;-><init>(IILandroid/graphics/Bitmap;IILcom/facebook/react/fabric/n;ILandroid/view/View;)V

    .line 120
    .line 121
    .line 122
    iget-object p0, v7, Lcom/facebook/react/fabric/n;->f:Landroid/os/Handler;

    .line 123
    .line 124
    invoke-static {p3, v10, v4, v1, p0}, Landroid/view/PixelCopy;->request(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :catch_0
    move-object v7, p0

    .line 129
    move-object v9, p1

    .line 130
    move v8, p2

    .line 131
    :catch_1
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->recycle()V

    .line 132
    .line 133
    .line 134
    sget-object p0, Lcom/facebook/react/fabric/n;->i:Lcom/facebook/react/fabric/n$a;

    .line 135
    .line 136
    invoke-static {p0, v9}, Lcom/facebook/react/fabric/n$a;->a(Lcom/facebook/react/fabric/n$a;Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-eqz p0, :cond_2

    .line 141
    .line 142
    invoke-direct {v7, v8, p0}, Lcom/facebook/react/fabric/n;->l(ILandroid/graphics/Bitmap;)V

    .line 143
    .line 144
    .line 145
    :cond_2
    :goto_0
    return-void
.end method

.method private static final f(IILandroid/graphics/Bitmap;IILcom/facebook/react/fabric/n;ILandroid/view/View;I)V
    .locals 0

    .line 1
    if-nez p8, :cond_0

    .line 2
    .line 3
    sget-object p7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 4
    .line 5
    invoke-static {p0, p1, p7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance p1, Landroid/graphics/Canvas;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 12
    .line 13
    .line 14
    int-to-float p3, p3

    .line 15
    int-to-float p4, p4

    .line 16
    const/4 p7, 0x0

    .line 17
    invoke-virtual {p1, p2, p3, p4, p7}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->recycle()V

    .line 21
    .line 22
    .line 23
    invoke-direct {p5, p6, p0}, Lcom/facebook/react/fabric/n;->l(ILandroid/graphics/Bitmap;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->recycle()V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lcom/facebook/react/fabric/n;->i:Lcom/facebook/react/fabric/n$a;

    .line 31
    .line 32
    invoke-static {p0, p7}, Lcom/facebook/react/fabric/n$a;->a(Lcom/facebook/react/fabric/n$a;Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-direct {p5, p6, p0}, Lcom/facebook/react/fabric/n;->l(ILandroid/graphics/Bitmap;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method private static final h(Lcom/facebook/react/fabric/n;II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/fabric/n;->b:LF3/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LF3/h;->e(I)LF3/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1, p2}, LF3/m;->x(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    invoke-virtual {p1, p2}, LF3/m;->w(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_6

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-gtz v0, :cond_2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    instance-of v1, v0, Lcom/facebook/react/bridge/ReactContext;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    move-object v0, v2

    .line 47
    :goto_0
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    :cond_4
    if-eqz v2, :cond_5

    .line 60
    .line 61
    invoke-direct {p0, p1, p2, v2}, Lcom/facebook/react/fabric/n;->e(Landroid/view/View;ILandroid/view/Window;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_5
    sget-object v0, Lcom/facebook/react/fabric/n;->i:Lcom/facebook/react/fabric/n$a;

    .line 66
    .line 67
    invoke-static {v0, p1}, Lcom/facebook/react/fabric/n$a;->a(Lcom/facebook/react/fabric/n$a;Landroid/view/View;)Landroid/graphics/Bitmap;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-eqz p1, :cond_6

    .line 72
    .line 73
    invoke-direct {p0, p2, p1}, Lcom/facebook/react/fabric/n;->l(ILandroid/graphics/Bitmap;)V

    .line 74
    .line 75
    .line 76
    :cond_6
    :goto_1
    return-void
.end method

.method private static final j(Lcom/facebook/react/fabric/n;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/fabric/n;->c:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/react/fabric/n;->d:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/facebook/react/fabric/n;->e:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/facebook/react/fabric/n;->e:Z

    .line 17
    .line 18
    iget-object v0, p0, Lcom/facebook/react/fabric/n;->a:Lcom/facebook/react/fabric/FabricUIManager;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/facebook/react/fabric/FabricUIManager;->removeUIManagerEventListener(Lcom/facebook/react/bridge/UIManagerListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private final k()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/fabric/n;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/facebook/react/fabric/n;->e:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/facebook/react/fabric/n;->a:Lcom/facebook/react/fabric/FabricUIManager;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lcom/facebook/react/fabric/FabricUIManager;->addUIManagerEventListener(Lcom/facebook/react/bridge/UIManagerListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private final l(ILandroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/facebook/react/fabric/n;->c:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-interface {v1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Lcom/facebook/react/fabric/n;->d:Ljava/util/LinkedHashMap;

    .line 15
    .line 16
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-direct {p0}, Lcom/facebook/react/fabric/n;->k()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private static final n(Lcom/facebook/react/fabric/n;II)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object v1, p0, Lcom/facebook/react/fabric/n;->d:Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    invoke-interface {v1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object p2, p0, Lcom/facebook/react/fabric/n;->c:Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/facebook/react/fabric/n;->k()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method


# virtual methods
.method public didDispatchMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 0

    .line 1
    const-string p0, "uiManager"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public didMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 4

    .line 1
    const-string v0, "uiManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/facebook/react/fabric/n;->d:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/Number;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Number;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iget-object v2, p0, Lcom/facebook/react/fabric/n;->b:LF3/h;

    .line 49
    .line 50
    invoke-virtual {v2, v0}, LF3/h;->g(I)LF3/m;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    if-nez v2, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object v3, p0, Lcom/facebook/react/fabric/n;->c:Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v3, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Landroid/graphics/Bitmap;

    .line 68
    .line 69
    if-nez v1, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-virtual {v2, v0, v1}, LF3/m;->j(ILandroid/graphics/Bitmap;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    return-void
.end method

.method public didScheduleMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 0

    .line 1
    const-string p0, "uiManager"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(II)V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/fabric/k;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lcom/facebook/react/fabric/k;-><init>(Lcom/facebook/react/fabric/n;II)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final i()V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/fabric/l;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/facebook/react/fabric/l;-><init>(Lcom/facebook/react/fabric/n;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final m(II)V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/fabric/j;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/facebook/react/fabric/j;-><init>(Lcom/facebook/react/fabric/n;II)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public willDispatchViewUpdates(Lcom/facebook/react/bridge/UIManager;)V
    .locals 0

    .line 1
    const-string p0, "uiManager"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public willMountItems(Lcom/facebook/react/bridge/UIManager;)V
    .locals 0

    .line 1
    const-string p0, "uiManager"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
