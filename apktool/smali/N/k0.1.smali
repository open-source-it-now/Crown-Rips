.class public final LN/k0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN/k0$d;,
        LN/k0$e;,
        LN/k0$c;,
        LN/k0$b;,
        LN/k0$a;
    }
.end annotation


# instance fields
.field private a:LN/k0$e;


# direct methods
.method public constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LN/k0$d;

    invoke-direct {v0, p1, p2, p3, p4}, LN/k0$d;-><init>(ILandroid/view/animation/Interpolator;J)V

    iput-object v0, p0, LN/k0;->a:LN/k0$e;

    return-void

    .line 4
    :cond_0
    new-instance v0, LN/k0$c;

    invoke-direct {v0, p1, p2, p3, p4}, LN/k0$c;-><init>(ILandroid/view/animation/Interpolator;J)V

    iput-object v0, p0, LN/k0;->a:LN/k0$e;

    return-void
.end method

.method private constructor <init>(Landroid/view/WindowInsetsAnimation;)V
    .locals 4

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    .line 5
    invoke-direct {p0, v3, v0, v1, v2}, LN/k0;-><init>(ILandroid/view/animation/Interpolator;J)V

    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 7
    new-instance v0, LN/k0$d;

    invoke-direct {v0, p1}, LN/k0$d;-><init>(Landroid/view/WindowInsetsAnimation;)V

    iput-object v0, p0, LN/k0;->a:LN/k0$e;

    :cond_0
    return-void
.end method

.method static d(Landroid/view/View;LN/k0$b;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, LN/k0$d;->h(Landroid/view/View;LN/k0$b;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {p0, p1}, LN/k0$c;->p(Landroid/view/View;LN/k0$b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method static f(Landroid/view/WindowInsetsAnimation;)LN/k0;
    .locals 1

    .line 1
    new-instance v0, LN/k0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LN/k0;-><init>(Landroid/view/WindowInsetsAnimation;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()J
    .locals 2

    .line 1
    iget-object p0, p0, LN/k0;->a:LN/k0$e;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/k0$e;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b()F
    .locals 0

    .line 1
    iget-object p0, p0, LN/k0;->a:LN/k0$e;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/k0$e;->b()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c()I
    .locals 0

    .line 1
    iget-object p0, p0, LN/k0;->a:LN/k0$e;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/k0$e;->c()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public e(F)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/k0;->a:LN/k0$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/k0$e;->d(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
