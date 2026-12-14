.class public LU2/o;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU2/d;


# instance fields
.field protected final a:LU2/v;

.field private final b:I

.field private c:I

.field private final d:LU2/A;

.field private e:I


# direct methods
.method public constructor <init>(IILU2/A;LL1/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LU2/e;

    .line 5
    .line 6
    invoke-direct {v0}, LU2/e;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LU2/o;->a:LU2/v;

    .line 10
    .line 11
    iput p1, p0, LU2/o;->b:I

    .line 12
    .line 13
    iput p2, p0, LU2/o;->c:I

    .line 14
    .line 15
    iput-object p3, p0, LU2/o;->d:LU2/A;

    .line 16
    .line 17
    if-eqz p4, :cond_0

    .line 18
    .line 19
    invoke-interface {p4, p0}, LL1/d;->a(LL1/c;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private h(I)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object p0, p0, LU2/o;->d:LU2/A;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LU2/A;->a(I)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    sget-object v0, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    .line 8
    .line 9
    invoke-static {p0, p1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private declared-synchronized k(I)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :goto_0
    :try_start_0
    iget v0, p0, LU2/o;->e:I

    .line 3
    .line 4
    if-le v0, p1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, LU2/o;->a:LU2/v;

    .line 7
    .line 8
    invoke-interface {v0}, LU2/v;->pop()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/graphics/Bitmap;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v1, p0, LU2/o;->a:LU2/v;

    .line 18
    .line 19
    invoke-interface {v1, v0}, LU2/v;->a(Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget v1, p0, LU2/o;->e:I

    .line 24
    .line 25
    sub-int/2addr v1, v0

    .line 26
    iput v1, p0, LU2/o;->e:I

    .line 27
    .line 28
    iget-object v1, p0, LU2/o;->d:LU2/A;

    .line 29
    .line 30
    invoke-interface {v1, v0}, LU2/A;->e(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    :goto_1
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p1
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU2/o;->j(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU2/o;->i(I)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public declared-synchronized i(I)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LU2/o;->e:I

    .line 3
    .line 4
    iget v1, p0, LU2/o;->b:I

    .line 5
    .line 6
    if-le v0, v1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0, v1}, LU2/o;->k(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    iget-object v0, p0, LU2/o;->a:LU2/v;

    .line 15
    .line 16
    invoke-interface {v0, p1}, LU2/v;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/graphics/Bitmap;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, LU2/o;->a:LU2/v;

    .line 25
    .line 26
    invoke-interface {p1, v0}, LU2/v;->a(Ljava/lang/Object;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iget v1, p0, LU2/o;->e:I

    .line 31
    .line 32
    sub-int/2addr v1, p1

    .line 33
    iput v1, p0, LU2/o;->e:I

    .line 34
    .line 35
    iget-object v1, p0, LU2/o;->d:LU2/A;

    .line 36
    .line 37
    invoke-interface {v1, p1}, LU2/A;->b(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return-object v0

    .line 42
    :cond_1
    :try_start_1
    invoke-direct {p0, p1}, LU2/o;->h(I)Landroid/graphics/Bitmap;

    .line 43
    .line 44
    .line 45
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    monitor-exit p0

    .line 47
    return-object p1

    .line 48
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    throw p1
.end method

.method public j(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, LU2/o;->a:LU2/v;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LU2/v;->a(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LU2/o;->c:I

    .line 8
    .line 9
    if-gt v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, LU2/o;->d:LU2/A;

    .line 12
    .line 13
    invoke-interface {v1, v0}, LU2/A;->g(I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LU2/o;->a:LU2/v;

    .line 17
    .line 18
    invoke-interface {v1, p1}, LU2/v;->put(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    monitor-enter p0

    .line 22
    :try_start_0
    iget p1, p0, LU2/o;->e:I

    .line 23
    .line 24
    add-int/2addr p1, v0

    .line 25
    iput p1, p0, LU2/o;->e:I

    .line 26
    .line 27
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1

    .line 32
    :cond_0
    return-void
.end method
