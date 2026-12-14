.class public final Ln2/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ln2/a;


# instance fields
.field private final a:Lk2/d;

.field private final b:Ll2/c;

.field private final c:Lp2/k;

.field private final d:Z

.field private final e:Ljava/lang/String;

.field private final f:I

.field private final g:I

.field private h:Lp2/j;

.field private final i:I

.field private j:I

.field private final k:Ln2/f$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lk2/d;Ll2/c;Lp2/k;Z)V
    .locals 1

    .line 1
    const-string v0, "animationInformation"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bitmapFrameRenderer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "frameLoaderFactory"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Ln2/f;->a:Lk2/d;

    .line 20
    .line 21
    iput-object p3, p0, Ln2/f;->b:Ll2/c;

    .line 22
    .line 23
    iput-object p4, p0, Ln2/f;->c:Lp2/k;

    .line 24
    .line 25
    iput-boolean p5, p0, Ln2/f;->d:Z

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_0
    iput-object p1, p0, Ln2/f;->e:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {p2}, Lk2/d;->l()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Ln2/f;->f:I

    .line 44
    .line 45
    invoke-interface {p2}, Lk2/d;->h()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, p0, Ln2/f;->g:I

    .line 50
    .line 51
    invoke-direct {p0, p2}, Ln2/f;->k(Lk2/d;)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    iput p1, p0, Ln2/f;->i:I

    .line 56
    .line 57
    iput p1, p0, Ln2/f;->j:I

    .line 58
    .line 59
    new-instance p1, Ln2/f$a;

    .line 60
    .line 61
    invoke-direct {p1, p0}, Ln2/f$a;-><init>(Ln2/f;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Ln2/f;->k:Ln2/f$a;

    .line 65
    .line 66
    return-void
.end method

.method public static synthetic e()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Ln2/f;->m()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic f(Ln2/f;)I
    .locals 0

    .line 1
    iget p0, p0, Ln2/f;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic g(Ln2/f;)Lp2/j;
    .locals 0

    .line 1
    invoke-direct {p0}, Ln2/f;->l()Lp2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Ln2/f;)I
    .locals 0

    .line 1
    iget p0, p0, Ln2/f;->i:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic i(Ln2/f;I)V
    .locals 0

    .line 1
    iput p1, p0, Ln2/f;->j:I

    .line 2
    .line 3
    return-void
.end method

.method private final j(II)Ln2/g;
    .locals 5

    .line 1
    iget-boolean v0, p0, Ln2/f;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance p1, Ln2/g;

    .line 6
    .line 7
    iget p2, p0, Ln2/f;->f:I

    .line 8
    .line 9
    iget p0, p0, Ln2/f;->g:I

    .line 10
    .line 11
    invoke-direct {p1, p2, p0}, Ln2/g;-><init>(II)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    iget v0, p0, Ln2/f;->f:I

    .line 16
    .line 17
    iget p0, p0, Ln2/f;->g:I

    .line 18
    .line 19
    if-lt p1, v0, :cond_1

    .line 20
    .line 21
    if-ge p2, p0, :cond_3

    .line 22
    .line 23
    :cond_1
    int-to-double v1, v0

    .line 24
    int-to-double v3, p0

    .line 25
    div-double/2addr v1, v3

    .line 26
    if-le p2, p1, :cond_2

    .line 27
    .line 28
    invoke-static {p2, p0}, Lkotlin/ranges/f;->g(II)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    int-to-double p1, p0

    .line 33
    mul-double/2addr p1, v1

    .line 34
    double-to-int v0, p1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1, v0}, Lkotlin/ranges/f;->g(II)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    int-to-double p0, v0

    .line 41
    div-double/2addr p0, v1

    .line 42
    double-to-int p0, p0

    .line 43
    :cond_3
    :goto_0
    new-instance p1, Ln2/g;

    .line 44
    .line 45
    invoke-direct {p1, v0, p0}, Ln2/g;-><init>(II)V

    .line 46
    .line 47
    .line 48
    return-object p1
.end method

.method private final k(Lk2/d;)I
    .locals 4

    .line 1
    sget-object p0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    const-wide/16 v0, 0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    invoke-interface {p1}, Lk2/d;->i()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-interface {p1}, Lk2/d;->a()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    div-int/2addr p0, p1

    .line 18
    int-to-long p0, p0

    .line 19
    div-long/2addr v2, p0

    .line 20
    invoke-static {v2, v3, v0, v1}, Lkotlin/ranges/f;->d(JJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide p0

    .line 24
    long-to-int p0, p0

    .line 25
    return p0
.end method

.method private final l()Lp2/j;
    .locals 4

    .line 1
    iget-object v0, p0, Ln2/f;->h:Lp2/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ln2/f;->c:Lp2/k;

    .line 6
    .line 7
    iget-object v1, p0, Ln2/f;->e:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Ln2/f;->b:Ll2/c;

    .line 10
    .line 11
    iget-object v3, p0, Ln2/f;->a:Lk2/d;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, v3}, Lp2/k;->b(Ljava/lang/String;Ll2/c;Lk2/d;)Lp2/j;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Ln2/f;->h:Lp2/j;

    .line 18
    .line 19
    :cond_0
    iget-object p0, p0, Ln2/f;->h:Lp2/j;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final m()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(IILkotlin/jvm/functions/Function0;)V
    .locals 1

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    if-lez p2, :cond_2

    .line 4
    .line 5
    iget v0, p0, Ln2/f;->f:I

    .line 6
    .line 7
    if-lez v0, :cond_2

    .line 8
    .line 9
    iget v0, p0, Ln2/f;->g:I

    .line 10
    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-direct {p0, p1, p2}, Ln2/f;->j(II)Ln2/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0}, Ln2/f;->l()Lp2/j;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p1}, Ln2/g;->b()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-virtual {p1}, Ln2/g;->b()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p3, :cond_1

    .line 33
    .line 34
    new-instance p3, Ln2/e;

    .line 35
    .line 36
    invoke-direct {p3}, Ln2/e;-><init>()V

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-interface {p0, p2, p1, p3}, Lp2/j;->a(IILkotlin/jvm/functions/Function0;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method public b(III)LM1/a;
    .locals 2

    .line 1
    invoke-direct {p0, p2, p3}, Ln2/f;->j(II)Ln2/g;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0}, Ln2/f;->l()Lp2/j;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Ln2/g;->b()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p2}, Ln2/g;->a()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-interface {p3, p1, v1, p2}, Lp2/j;->b(III)Lp2/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object p1, v0

    .line 26
    :goto_0
    if-eqz p1, :cond_1

    .line 27
    .line 28
    sget-object p2, Lp2/e;->a:Lp2/e;

    .line 29
    .line 30
    iget-object p0, p0, Ln2/f;->k:Ln2/f$a;

    .line 31
    .line 32
    invoke-virtual {p2, p0, p1}, Lp2/e;->h(Lp2/i;Lp2/l;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Lp2/l;->a()LM1/a;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_2
    return-object v0
.end method

.method public c()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ln2/f;->l()Lp2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v1, Lp2/k;->d:Lp2/k$a;

    .line 8
    .line 9
    iget-object v2, p0, Ln2/f;->e:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v1, v2, v0}, Lp2/k$a;->b(Ljava/lang/String;Lp2/j;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Ln2/f;->h:Lp2/j;

    .line 16
    .line 17
    return-void
.end method

.method public d(Ln2/b;Ll2/b;Lk2/a;ILkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Ln2/a$a;->e(Ln2/a;Ln2/b;Ll2/b;Lk2/a;ILkotlin/jvm/functions/Function0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ln2/f;->l()Lp2/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lp2/j;->onStop()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Ln2/f;->c()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
