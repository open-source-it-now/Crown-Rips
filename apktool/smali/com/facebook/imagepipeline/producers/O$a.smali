.class Lcom/facebook/imagepipeline/producers/O$a;
.super Lcom/facebook/imagepipeline/producers/j0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/O;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic f:Lcom/facebook/imagepipeline/producers/d0;

.field final synthetic i:Lcom/facebook/imagepipeline/producers/b0;

.field final synthetic n:LX2/b;

.field final synthetic o:Landroid/os/CancellationSignal;

.field final synthetic p:Lcom/facebook/imagepipeline/producers/O;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/O;Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/b0;LX2/b;Landroid/os/CancellationSignal;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/O$a;->p:Lcom/facebook/imagepipeline/producers/O;

    .line 2
    .line 3
    iput-object p6, p0, Lcom/facebook/imagepipeline/producers/O$a;->f:Lcom/facebook/imagepipeline/producers/d0;

    .line 4
    .line 5
    iput-object p7, p0, Lcom/facebook/imagepipeline/producers/O$a;->i:Lcom/facebook/imagepipeline/producers/b0;

    .line 6
    .line 7
    iput-object p8, p0, Lcom/facebook/imagepipeline/producers/O$a;->n:LX2/b;

    .line 8
    .line 9
    iput-object p9, p0, Lcom/facebook/imagepipeline/producers/O$a;->o:Landroid/os/CancellationSignal;

    .line 10
    .line 11
    invoke-direct {p0, p2, p3, p4, p5}, Lcom/facebook/imagepipeline/producers/j0;-><init>(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method protected bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LM1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/producers/O$a;->j(LM1/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected bridge synthetic c()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/O$a;->l()LM1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected d()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/facebook/imagepipeline/producers/j0;->d()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/O$a;->o:Landroid/os/CancellationSignal;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/os/CancellationSignal;->cancel()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method protected e(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/imagepipeline/producers/j0;->e(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/facebook/imagepipeline/producers/O$a;->f:Lcom/facebook/imagepipeline/producers/d0;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/O$a;->i:Lcom/facebook/imagepipeline/producers/b0;

    .line 7
    .line 8
    const-string v1, "LocalThumbnailBitmapSdk29Producer"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-interface {p1, v0, v1, v2}, Lcom/facebook/imagepipeline/producers/d0;->c(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;Z)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/O$a;->i:Lcom/facebook/imagepipeline/producers/b0;

    .line 15
    .line 16
    const-string p1, "local"

    .line 17
    .line 18
    const-string v0, "thumbnail_bitmap"

    .line 19
    .line 20
    invoke-interface {p0, p1, v0}, Lcom/facebook/imagepipeline/producers/b0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method protected bridge synthetic f(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LM1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/producers/O$a;->m(LM1/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected bridge synthetic i(Ljava/lang/Object;)Ljava/util/Map;
    .locals 0

    .line 1
    check-cast p1, LM1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/producers/O$a;->k(LM1/a;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method protected j(LM1/a;)V
    .locals 0

    .line 1
    invoke-static {p1}, LM1/a;->v(LM1/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method protected k(LM1/a;)Ljava/util/Map;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    invoke-static {p0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "createdThumbnail"

    .line 11
    .line 12
    invoke-static {p1, p0}, LI1/g;->of(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method protected l()LM1/a;
    .locals 5

    .line 1
    new-instance v0, Landroid/util/Size;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/O$a;->n:LX2/b;

    .line 4
    .line 5
    invoke-virtual {v1}, LX2/b;->n()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/O$a;->n:LX2/b;

    .line 10
    .line 11
    invoke-virtual {v2}, LX2/b;->m()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-direct {v0, v1, v2}, Landroid/util/Size;-><init>(II)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :try_start_0
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/O$a;->p:Lcom/facebook/imagepipeline/producers/O;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/O$a;->n:LX2/b;

    .line 22
    .line 23
    invoke-static {v2, v3}, Lcom/facebook/imagepipeline/producers/O;->d(Lcom/facebook/imagepipeline/producers/O;LX2/b;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-object v2, v1

    .line 29
    :goto_0
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-static {v2}, LK1/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3}, LK1/a;->c(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    new-instance v3, Ljava/io/File;

    .line 42
    .line 43
    invoke-direct {v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/O$a;->o:Landroid/os/CancellationSignal;

    .line 47
    .line 48
    invoke-static {v3, v0, v2}, Landroid/media/ThumbnailUtils;->createVideoThumbnail(Ljava/io/File;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    new-instance v3, Ljava/io/File;

    .line 54
    .line 55
    invoke-direct {v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/O$a;->o:Landroid/os/CancellationSignal;

    .line 59
    .line 60
    invoke-static {v3, v0, v2}, Landroid/media/ThumbnailUtils;->createImageThumbnail(Ljava/io/File;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object v2, v1

    .line 66
    :goto_1
    if-nez v2, :cond_2

    .line 67
    .line 68
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/O$a;->p:Lcom/facebook/imagepipeline/producers/O;

    .line 69
    .line 70
    invoke-static {v2}, Lcom/facebook/imagepipeline/producers/O;->c(Lcom/facebook/imagepipeline/producers/O;)Landroid/content/ContentResolver;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/O$a;->n:LX2/b;

    .line 75
    .line 76
    invoke-virtual {v3}, LX2/b;->v()Landroid/net/Uri;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    iget-object v4, p0, Lcom/facebook/imagepipeline/producers/O$a;->o:Landroid/os/CancellationSignal;

    .line 81
    .line 82
    invoke-virtual {v2, v3, v0, v4}, Landroid/content/ContentResolver;->loadThumbnail(Landroid/net/Uri;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :cond_2
    if-nez v2, :cond_3

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_3
    invoke-static {}, LJ2/f;->b()LJ2/f;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sget-object v1, LR2/o;->d:LR2/p;

    .line 94
    .line 95
    const/4 v3, 0x0

    .line 96
    invoke-static {v2, v0, v1, v3}, LR2/f;->U0(Landroid/graphics/Bitmap;LM1/h;LR2/p;I)LR2/f;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/O$a;->i:Lcom/facebook/imagepipeline/producers/b0;

    .line 101
    .line 102
    const-string v2, "image_format"

    .line 103
    .line 104
    const-string v3, "thumbnail"

    .line 105
    .line 106
    invoke-interface {v1, v2, v3}, Lu2/a;->F(Ljava/lang/String;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/O$a;->i:Lcom/facebook/imagepipeline/producers/b0;

    .line 110
    .line 111
    invoke-interface {p0}, Lu2/a;->getExtras()Ljava/util/Map;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-interface {v0, p0}, Lu2/a;->p(Ljava/util/Map;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v0}, LM1/a;->C0(Ljava/io/Closeable;)LM1/a;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method

.method protected m(LM1/a;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/imagepipeline/producers/j0;->f(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/O$a;->f:Lcom/facebook/imagepipeline/producers/d0;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/O$a;->i:Lcom/facebook/imagepipeline/producers/b0;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    const-string v2, "LocalThumbnailBitmapSdk29Producer"

    .line 14
    .line 15
    invoke-interface {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/d0;->c(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/O$a;->i:Lcom/facebook/imagepipeline/producers/b0;

    .line 19
    .line 20
    const-string p1, "local"

    .line 21
    .line 22
    const-string v0, "thumbnail_bitmap"

    .line 23
    .line 24
    invoke-interface {p0, p1, v0}, Lcom/facebook/imagepipeline/producers/b0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
