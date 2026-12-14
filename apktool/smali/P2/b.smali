.class public LP2/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LP2/c;


# instance fields
.field private final a:LP2/c;

.field private final b:LP2/c;

.field private final c:LP2/c;

.field private final d:LV2/c;

.field private final e:LI1/n;

.field private final f:LP2/c;

.field private final g:Ljava/util/Map;


# direct methods
.method public constructor <init>(LP2/c;LP2/c;LP2/c;LV2/c;)V
    .locals 6

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v5}, LP2/b;-><init>(LP2/c;LP2/c;LP2/c;LV2/c;Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(LP2/c;LP2/c;LP2/c;LV2/c;Ljava/util/Map;)V
    .locals 7

    .line 2
    sget-object v6, LI1/o;->b:LI1/n;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v6}, LP2/b;-><init>(LP2/c;LP2/c;LP2/c;LV2/c;Ljava/util/Map;LI1/n;)V

    return-void
.end method

.method public constructor <init>(LP2/c;LP2/c;LP2/c;LV2/c;Ljava/util/Map;LI1/n;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, LP2/b$a;

    invoke-direct {v0, p0}, LP2/b$a;-><init>(LP2/b;)V

    iput-object v0, p0, LP2/b;->f:LP2/c;

    .line 5
    iput-object p1, p0, LP2/b;->a:LP2/c;

    .line 6
    iput-object p2, p0, LP2/b;->b:LP2/c;

    .line 7
    iput-object p3, p0, LP2/b;->c:LP2/c;

    .line 8
    iput-object p4, p0, LP2/b;->d:LV2/c;

    .line 9
    iput-object p5, p0, LP2/b;->g:Ljava/util/Map;

    .line 10
    iput-object p6, p0, LP2/b;->e:LI1/n;

    return-void
.end method

.method static bridge synthetic b(LP2/b;)LI1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LP2/b;->e:LI1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic c(LP2/b;LR2/k;ILR2/p;LL2/c;)LR2/e;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LP2/b;->h(LR2/k;ILR2/p;LL2/c;)LR2/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private h(LR2/k;ILR2/p;LL2/c;)LR2/e;
    .locals 0

    .line 1
    iget-object p0, p0, LP2/b;->c:LP2/c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2, p3, p4}, LP2/c;->a(LR2/k;ILR2/p;LL2/c;)LR2/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method


# virtual methods
.method public a(LR2/k;ILR2/p;LL2/c;)LR2/e;
    .locals 2

    .line 1
    iget-object v0, p4, LL2/c;->j:LP2/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, LP2/c;->a(LR2/k;ILR2/p;LL2/c;)LR2/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p1}, LR2/k;->A()LD2/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object v1, LD2/c;->d:LD2/c;

    .line 17
    .line 18
    if-ne v0, v1, :cond_2

    .line 19
    .line 20
    :cond_1
    invoke-virtual {p1}, LR2/k;->B()Ljava/io/InputStream;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-static {v1}, LD2/e;->d(Ljava/io/InputStream;)LD2/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, LR2/k;->N1(LD2/c;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object v1, p0, LP2/b;->g:Ljava/util/Map;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, LP2/c;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-interface {v0, p1, p2, p3, p4}, LP2/c;->a(LR2/k;ILR2/p;LL2/c;)LR2/e;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_3
    iget-object p0, p0, LP2/b;->f:LP2/c;

    .line 51
    .line 52
    invoke-interface {p0, p1, p2, p3, p4}, LP2/c;->a(LR2/k;ILR2/p;LL2/c;)LR2/e;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public d(LR2/k;ILR2/p;LL2/c;)LR2/e;
    .locals 1

    .line 1
    iget-boolean v0, p4, LL2/c;->g:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LP2/b;->b:LP2/c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, LP2/c;->a(LR2/k;ILR2/p;LL2/c;)LR2/e;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p4}, LP2/b;->g(LR2/k;LL2/c;)LR2/f;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public e(LR2/k;ILR2/p;LL2/c;)LR2/e;
    .locals 2

    .line 1
    invoke-virtual {p1}, LR2/k;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, LR2/k;->getHeight()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p4, LL2/c;->g:Z

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, LP2/b;->a:LP2/c;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0, p1, p2, p3, p4}, LP2/c;->a(LR2/k;ILR2/p;LL2/c;)LR2/e;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    invoke-virtual {p0, p1, p4}, LP2/b;->g(LR2/k;LL2/c;)LR2/f;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    new-instance p0, LP2/a;

    .line 33
    .line 34
    const-string p2, "image width or height is incorrect"

    .line 35
    .line 36
    invoke-direct {p0, p2, p1}, LP2/a;-><init>(Ljava/lang/String;LR2/k;)V

    .line 37
    .line 38
    .line 39
    throw p0
.end method

.method public f(LR2/k;ILR2/p;LL2/c;Landroid/graphics/ColorSpace;)LR2/f;
    .locals 6

    .line 1
    iget-object v0, p0, LP2/b;->d:LV2/c;

    .line 2
    .line 3
    iget-object v2, p4, LL2/c;->h:Landroid/graphics/Bitmap$Config;

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v1, p1

    .line 7
    move v4, p2

    .line 8
    move-object v5, p5

    .line 9
    invoke-interface/range {v0 .. v5}, LV2/c;->a(LR2/k;Landroid/graphics/Bitmap$Config;Landroid/graphics/Rect;ILandroid/graphics/ColorSpace;)LM1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 p1, 0x0

    .line 14
    :try_start_0
    invoke-static {p1, p0}, La3/b;->a(La3/a;LM1/a;)Z

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, LR2/k;->c0()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {v1}, LR2/k;->F1()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-static {p0, p3, p1, p2}, LR2/f;->W0(LM1/a;LR2/p;II)LR2/f;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p2, "is_rounded"

    .line 33
    .line 34
    const/4 p3, 0x0

    .line 35
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-interface {p1, p2, p3}, Lu2/a;->F(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, LM1/a;->v(LM1/a;)V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p1, v0

    .line 48
    invoke-static {p0}, LM1/a;->v(LM1/a;)V

    .line 49
    .line 50
    .line 51
    throw p1
.end method

.method public g(LR2/k;LL2/c;)LR2/f;
    .locals 2

    .line 1
    iget-object p0, p0, LP2/b;->d:LV2/c;

    .line 2
    .line 3
    iget-object v0, p2, LL2/c;->h:Landroid/graphics/Bitmap$Config;

    .line 4
    .line 5
    iget-object p2, p2, LL2/c;->k:Landroid/graphics/ColorSpace;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {p0, p1, v0, v1, p2}, LV2/c;->b(LR2/k;Landroid/graphics/Bitmap$Config;Landroid/graphics/Rect;Landroid/graphics/ColorSpace;)LM1/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :try_start_0
    invoke-static {v1, p0}, La3/b;->a(La3/a;LM1/a;)Z

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object p2, LR2/o;->d:LR2/p;

    .line 19
    .line 20
    invoke-virtual {p1}, LR2/k;->c0()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p1}, LR2/k;->F1()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {p0, p2, v0, p1}, LR2/f;->W0(LM1/a;LR2/p;II)LR2/f;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p2, "is_rounded"

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p1, p2, v0}, Lu2/a;->F(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, LM1/a;->v(LM1/a;)V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    invoke-static {p0}, LM1/a;->v(LM1/a;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method
