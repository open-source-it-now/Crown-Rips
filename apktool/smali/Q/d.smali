.class public final LQ/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ/d$a;,
        LQ/d$b;
    }
.end annotation


# instance fields
.field private final a:LQ/d$b;


# direct methods
.method private constructor <init>(LQ/d$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ/d;->a:LQ/d$b;

    .line 5
    .line 6
    return-void
.end method

.method public static f(Ljava/lang/Object;)LQ/d;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, LQ/d;

    .line 6
    .line 7
    new-instance v1, LQ/d$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LQ/d$a;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, LQ/d;-><init>(LQ/d$b;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public a()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, LQ/d;->a:LQ/d$b;

    .line 2
    .line 3
    invoke-interface {p0}, LQ/d$b;->a()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b()Landroid/content/ClipDescription;
    .locals 0

    .line 1
    iget-object p0, p0, LQ/d;->a:LQ/d$b;

    .line 2
    .line 3
    invoke-interface {p0}, LQ/d$b;->getDescription()Landroid/content/ClipDescription;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public c()Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, LQ/d;->a:LQ/d$b;

    .line 2
    .line 3
    invoke-interface {p0}, LQ/d$b;->c()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public d()V
    .locals 0

    .line 1
    iget-object p0, p0, LQ/d;->a:LQ/d$b;

    .line 2
    .line 3
    invoke-interface {p0}, LQ/d$b;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LQ/d;->a:LQ/d$b;

    .line 2
    .line 3
    invoke-interface {p0}, LQ/d$b;->d()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
