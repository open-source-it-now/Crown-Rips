.class public LN/x0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN/x0$m;,
        LN/x0$n;,
        LN/x0$l;,
        LN/x0$k;,
        LN/x0$j;,
        LN/x0$i;,
        LN/x0$h;,
        LN/x0$g;,
        LN/x0$o;,
        LN/x0$a;,
        LN/x0$q;,
        LN/x0$p;,
        LN/x0$e;,
        LN/x0$d;,
        LN/x0$c;,
        LN/x0$b;,
        LN/x0$f;
    }
.end annotation


# static fields
.field public static final b:LN/x0;


# instance fields
.field private final a:LN/x0$n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, LN/x0$m;->s:LN/x0;

    .line 8
    .line 9
    sput-object v0, LN/x0;->b:LN/x0;

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/16 v1, 0x1e

    .line 13
    .line 14
    if-lt v0, v1, :cond_1

    .line 15
    .line 16
    sget-object v0, LN/x0$k;->r:LN/x0;

    .line 17
    .line 18
    sput-object v0, LN/x0;->b:LN/x0;

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    sget-object v0, LN/x0$n;->b:LN/x0;

    .line 22
    .line 23
    sput-object v0, LN/x0;->b:LN/x0;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(LN/x0;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_7

    .line 8
    iget-object p1, p1, LN/x0;->a:LN/x0$n;

    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    instance-of v1, p1, LN/x0$m;

    if-eqz v1, :cond_0

    .line 10
    new-instance v0, LN/x0$m;

    move-object v1, p1

    check-cast v1, LN/x0$m;

    invoke-direct {v0, p0, v1}, LN/x0$m;-><init>(LN/x0;LN/x0$m;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    goto/16 :goto_0

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    .line 11
    instance-of v1, p1, LN/x0$l;

    if-eqz v1, :cond_1

    .line 12
    new-instance v0, LN/x0$l;

    move-object v1, p1

    check-cast v1, LN/x0$l;

    invoke-direct {v0, p0, v1}, LN/x0$l;-><init>(LN/x0;LN/x0$l;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    goto :goto_0

    :cond_1
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    .line 13
    instance-of v0, p1, LN/x0$k;

    if-eqz v0, :cond_2

    .line 14
    new-instance v0, LN/x0$k;

    move-object v1, p1

    check-cast v1, LN/x0$k;

    invoke-direct {v0, p0, v1}, LN/x0$k;-><init>(LN/x0;LN/x0$k;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    goto :goto_0

    .line 15
    :cond_2
    instance-of v0, p1, LN/x0$j;

    if-eqz v0, :cond_3

    .line 16
    new-instance v0, LN/x0$j;

    move-object v1, p1

    check-cast v1, LN/x0$j;

    invoke-direct {v0, p0, v1}, LN/x0$j;-><init>(LN/x0;LN/x0$j;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    goto :goto_0

    .line 17
    :cond_3
    instance-of v0, p1, LN/x0$i;

    if-eqz v0, :cond_4

    .line 18
    new-instance v0, LN/x0$i;

    move-object v1, p1

    check-cast v1, LN/x0$i;

    invoke-direct {v0, p0, v1}, LN/x0$i;-><init>(LN/x0;LN/x0$i;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    goto :goto_0

    .line 19
    :cond_4
    instance-of v0, p1, LN/x0$h;

    if-eqz v0, :cond_5

    .line 20
    new-instance v0, LN/x0$h;

    move-object v1, p1

    check-cast v1, LN/x0$h;

    invoke-direct {v0, p0, v1}, LN/x0$h;-><init>(LN/x0;LN/x0$h;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    goto :goto_0

    .line 21
    :cond_5
    instance-of v0, p1, LN/x0$g;

    if-eqz v0, :cond_6

    .line 22
    new-instance v0, LN/x0$g;

    move-object v1, p1

    check-cast v1, LN/x0$g;

    invoke-direct {v0, p0, v1}, LN/x0$g;-><init>(LN/x0;LN/x0$g;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    goto :goto_0

    .line 23
    :cond_6
    new-instance v0, LN/x0$n;

    invoke-direct {v0, p0}, LN/x0$n;-><init>(LN/x0;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    .line 24
    :goto_0
    invoke-virtual {p1, p0}, LN/x0$n;->e(LN/x0;)V

    return-void

    .line 25
    :cond_7
    new-instance p1, LN/x0$n;

    invoke-direct {p1, p0}, LN/x0$n;-><init>(LN/x0;)V

    iput-object p1, p0, LN/x0;->a:LN/x0$n;

    return-void
.end method

.method private constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LN/x0$m;

    invoke-direct {v0, p0, p1}, LN/x0$m;-><init>(LN/x0;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    return-void

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, LN/x0$l;

    invoke-direct {v0, p0, p1}, LN/x0$l;-><init>(LN/x0;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    return-void

    :cond_1
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, LN/x0$k;

    invoke-direct {v0, p0, p1}, LN/x0$k;-><init>(LN/x0;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    return-void

    .line 6
    :cond_2
    new-instance v0, LN/x0$j;

    invoke-direct {v0, p0, p1}, LN/x0$j;-><init>(LN/x0;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LN/x0;->a:LN/x0$n;

    return-void
.end method

.method static n(LC/e;IIII)LC/e;
    .locals 5

    .line 1
    iget v0, p0, LC/e;->a:I

    .line 2
    .line 3
    sub-int/2addr v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v2, p0, LC/e;->b:I

    .line 10
    .line 11
    sub-int/2addr v2, p2

    .line 12
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget v3, p0, LC/e;->c:I

    .line 17
    .line 18
    sub-int/2addr v3, p3

    .line 19
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iget v4, p0, LC/e;->d:I

    .line 24
    .line 25
    sub-int/2addr v4, p4

    .line 26
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ne v0, p1, :cond_0

    .line 31
    .line 32
    if-ne v2, p2, :cond_0

    .line 33
    .line 34
    if-ne v3, p3, :cond_0

    .line 35
    .line 36
    if-ne v1, p4, :cond_0

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    invoke-static {v0, v2, v3, v1}, LC/e;->b(IIII)LC/e;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static w(Landroid/view/WindowInsets;)LN/x0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, LN/x0;->x(Landroid/view/WindowInsets;Landroid/view/View;)LN/x0;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static x(Landroid/view/WindowInsets;Landroid/view/View;)LN/x0;
    .locals 1

    .line 1
    new-instance v0, LN/x0;

    .line 2
    .line 3
    invoke-static {p0}, LM/f;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/view/WindowInsets;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LN/x0;-><init>(Landroid/view/WindowInsets;)V

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, LN/W;->D(Landroid/view/View;)LN/x0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v0, p0}, LN/x0;->t(LN/x0;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, LN/x0;->d(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    invoke-virtual {v0, p0}, LN/x0;->u(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a()LN/x0;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->a()LN/x0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b()LN/x0;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->b()LN/x0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public c()LN/x0;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->c()LN/x0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method d(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/x0$n;->d(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()LN/q;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->f()LN/q;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, LN/x0;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, LN/x0;

    .line 12
    .line 13
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 14
    .line 15
    iget-object p1, p1, LN/x0;->a:LN/x0$n;

    .line 16
    .line 17
    invoke-static {p0, p1}, LM/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public f(I)LC/e;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/x0$n;->g(I)LC/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public g()LC/e;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->i()LC/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public h()LC/e;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->j()LC/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, LN/x0$n;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public i()I
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->k()LC/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, LC/e;->d:I

    .line 8
    .line 9
    return p0
.end method

.method public j()I
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->k()LC/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, LC/e;->a:I

    .line 8
    .line 9
    return p0
.end method

.method public k()I
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->k()LC/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, LC/e;->c:I

    .line 8
    .line 9
    return p0
.end method

.method public l()I
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->k()LC/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, LC/e;->b:I

    .line 8
    .line 9
    return p0
.end method

.method public m(IIII)LN/x0;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LN/x0$n;->m(IIII)LN/x0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public o()Z
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$n;->n()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public p(I)Z
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/x0$n;->p(I)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public q(IIII)LN/x0;
    .locals 1

    .line 1
    new-instance v0, LN/x0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LN/x0$a;-><init>(LN/x0;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2, p3, p4}, LC/e;->b(IIII)LC/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LN/x0$a;->d(LC/e;)LN/x0$a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, LN/x0$a;->a()LN/x0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method r([LC/e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/x0$n;->q([LC/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method s(LC/e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/x0$n;->r(LC/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method t(LN/x0;)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/x0$n;->s(LN/x0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method u(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/x0$n;->t(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v()Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object p0, p0, LN/x0;->a:LN/x0$n;

    .line 2
    .line 3
    instance-of v0, p0, LN/x0$g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, LN/x0$g;

    .line 8
    .line 9
    iget-object p0, p0, LN/x0$g;->c:Landroid/view/WindowInsets;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method
