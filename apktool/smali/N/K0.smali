.class public final LN/K0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN/K0$f;,
        LN/K0$g;,
        LN/K0$d;,
        LN/K0$c;,
        LN/K0$b;,
        LN/K0$a;,
        LN/K0$e;
    }
.end annotation


# instance fields
.field private final a:LN/K0$g;


# direct methods
.method public constructor <init>(Landroid/view/Window;Landroid/view/View;)V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, LN/L;

    invoke-direct {v0, p2}, LN/L;-><init>(Landroid/view/View;)V

    .line 7
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt p2, v1, :cond_0

    .line 8
    new-instance p2, LN/K0$f;

    invoke-direct {p2, p1, p0, v0}, LN/K0$f;-><init>(Landroid/view/Window;LN/K0;LN/L;)V

    iput-object p2, p0, LN/K0;->a:LN/K0$g;

    return-void

    :cond_0
    const/16 v1, 0x1e

    if-lt p2, v1, :cond_1

    .line 9
    new-instance p2, LN/K0$d;

    invoke-direct {p2, p1, p0, v0}, LN/K0$d;-><init>(Landroid/view/Window;LN/K0;LN/L;)V

    iput-object p2, p0, LN/K0;->a:LN/K0$g;

    return-void

    .line 10
    :cond_1
    new-instance p2, LN/K0$c;

    invoke-direct {p2, p1, v0}, LN/K0$c;-><init>(Landroid/view/Window;LN/L;)V

    iput-object p2, p0, LN/K0;->a:LN/K0$g;

    return-void
.end method

.method private constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LN/K0$f;

    new-instance v1, LN/L;

    invoke-direct {v1, p1}, LN/L;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, p0, v1}, LN/K0$f;-><init>(Landroid/view/WindowInsetsController;LN/K0;LN/L;)V

    iput-object v0, p0, LN/K0;->a:LN/K0$g;

    return-void

    .line 4
    :cond_0
    new-instance v0, LN/K0$d;

    new-instance v1, LN/L;

    invoke-direct {v1, p1}, LN/L;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, p0, v1}, LN/K0$d;-><init>(Landroid/view/WindowInsetsController;LN/K0;LN/L;)V

    iput-object v0, p0, LN/K0;->a:LN/K0$g;

    return-void
.end method

.method public static h(Landroid/view/WindowInsetsController;)LN/K0;
    .locals 1

    .line 1
    new-instance v0, LN/K0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LN/K0;-><init>(Landroid/view/WindowInsetsController;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/K0;->a:LN/K0$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/K0$g;->a(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LN/K0;->a:LN/K0$g;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/K0$g;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c()Z
    .locals 0

    .line 1
    iget-object p0, p0, LN/K0;->a:LN/K0$g;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/K0$g;->c()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public d(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/K0;->a:LN/K0$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/K0$g;->d(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/K0;->a:LN/K0$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/K0$g;->e(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/K0;->a:LN/K0$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/K0$g;->f(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/K0;->a:LN/K0$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN/K0$g;->g(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
