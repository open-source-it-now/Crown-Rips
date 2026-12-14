.class public LK0/g;
.super LK0/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>(Landroid/content/Context;LP0/a;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, LL0/g;->c(Landroid/content/Context;LP0/a;)LL0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, LL0/g;->d()LL0/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, LK0/c;-><init>(LL0/d;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method b(LN0/p;)Z
    .locals 1

    .line 1
    iget-object p0, p1, LN0/p;->j:Landroidx/work/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/work/c;->b()Landroidx/work/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Landroidx/work/n;->c:Landroidx/work/n;

    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v0, 0x1e

    .line 14
    .line 15
    if-lt p0, v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p1, LN0/p;->j:Landroidx/work/c;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/work/c;->b()Landroidx/work/n;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Landroidx/work/n;->f:Landroidx/work/n;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 31
    return p0
.end method

.method bridge synthetic c(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, LJ0/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK0/g;->i(LJ0/b;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method i(LJ0/b;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LJ0/b;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, LJ0/b;->b()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method
