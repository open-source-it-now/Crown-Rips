.class public abstract LK2/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public static a(LI1/n;LL1/d;LK2/x$a;)LK2/n;
    .locals 7

    .line 1
    new-instance v1, LK2/r$a;

    .line 2
    .line 3
    invoke-direct {v1}, LK2/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, LK2/w;

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    move-object v3, p0

    .line 12
    move-object v2, p2

    .line 13
    invoke-direct/range {v0 .. v6}, LK2/w;-><init>(LK2/D;LK2/x$a;LI1/n;LK2/n$b;ZZ)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, LL1/d;->a(LL1/c;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
