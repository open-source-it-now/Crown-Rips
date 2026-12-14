.class public LN/J;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN/J$b;,
        LN/J$d;,
        LN/J$c;
    }
.end annotation


# instance fields
.field private final a:LN/J$d;


# direct methods
.method private constructor <init>(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x23

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    new-instance v0, LN/J$b;

    .line 11
    .line 12
    invoke-direct {v0, p1}, LN/J$b;-><init>(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LN/J;->a:LN/J$d;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, LN/J$c;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-direct {p1, v0}, LN/J$c;-><init>(LN/J$a;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LN/J;->a:LN/J$d;

    .line 25
    .line 26
    return-void
.end method

.method public static a(Landroid/view/View;)LN/J;
    .locals 1

    .line 1
    new-instance v0, LN/J;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LN/J;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public b(IIIZ)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/J;->a:LN/J$d;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, LN/J$d;->onScrollLimit(IIIZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(IIII)V
    .locals 0

    .line 1
    iget-object p0, p0, LN/J;->a:LN/J$d;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, LN/J$d;->onScrollProgress(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
