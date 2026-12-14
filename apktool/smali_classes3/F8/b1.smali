.class public LF8/b1;
.super Lkotlin/jvm/internal/G;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static k(Lkotlin/jvm/internal/d;)LF8/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlin/jvm/internal/d;->getOwner()Lkotlin/reflect/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, LF8/d0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, LF8/d0;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, LF8/k;->d:LF8/k;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public a(Lkotlin/jvm/internal/j;)Lkotlin/reflect/g;
    .locals 3

    .line 1
    new-instance p0, LF8/i0;

    .line 2
    .line 3
    invoke-static {p1}, LF8/b1;->k(Lkotlin/jvm/internal/d;)LF8/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, LF8/i0;-><init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public b(Ljava/lang/Class;)Lkotlin/reflect/d;
    .locals 0

    .line 1
    invoke-static {p1}, LF8/h;->m(Ljava/lang/Class;)LF8/X;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public c(Ljava/lang/Class;Ljava/lang/String;)Lkotlin/reflect/f;
    .locals 0

    .line 1
    invoke-static {p1}, LF8/h;->n(Ljava/lang/Class;)Lkotlin/reflect/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public d(Lkotlin/jvm/internal/q;)Lkotlin/reflect/i;
    .locals 3

    .line 1
    new-instance p0, LF8/m0;

    .line 2
    .line 3
    invoke-static {p1}, LF8/b1;->k(Lkotlin/jvm/internal/d;)LF8/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, LF8/m0;-><init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public e(Lkotlin/jvm/internal/u;)Lkotlin/reflect/l;
    .locals 3

    .line 1
    new-instance p0, LF8/B0;

    .line 2
    .line 3
    invoke-static {p1}, LF8/b1;->k(Lkotlin/jvm/internal/d;)LF8/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, LF8/B0;-><init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public f(Lkotlin/jvm/internal/w;)Lkotlin/reflect/m;
    .locals 3

    .line 1
    new-instance p0, LF8/E0;

    .line 2
    .line 3
    invoke-static {p1}, LF8/b1;->k(Lkotlin/jvm/internal/d;)LF8/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getBoundReceiver()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, v0, v1, v2, p1}, LF8/E0;-><init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public g(Lkotlin/jvm/internal/y;)Lkotlin/reflect/n;
    .locals 2

    .line 1
    new-instance p0, LF8/H0;

    .line 2
    .line 3
    invoke-static {p1}, LF8/b1;->k(Lkotlin/jvm/internal/d;)LF8/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lkotlin/jvm/internal/d;->getSignature()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, v0, v1, p1}, LF8/H0;-><init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public h(Lkotlin/jvm/internal/i;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p1}, LE8/d;->a(Lkotlin/Function;)Lkotlin/reflect/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, LF8/j1;->c(Ljava/lang/Object;)LF8/i0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object p0, LF8/e1;->a:LF8/e1;

    .line 14
    .line 15
    invoke-virtual {v0}, LF8/i0;->k0()LL8/z;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, LF8/e1;->h(LL8/z;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/i;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public i(Lkotlin/jvm/internal/o;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF8/b1;->h(Lkotlin/jvm/internal/i;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public j(Lkotlin/reflect/e;Ljava/util/List;Z)Lkotlin/reflect/o;
    .locals 0

    .line 1
    instance-of p0, p1, Lkotlin/jvm/internal/e;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lkotlin/jvm/internal/e;

    .line 6
    .line 7
    invoke-interface {p1}, Lkotlin/jvm/internal/e;->b()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0, p2, p3}, LF8/h;->k(Ljava/lang/Class;Ljava/util/List;Z)Lkotlin/reflect/o;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    invoke-static {p1, p2, p3, p0}, LD8/d;->b(Lkotlin/reflect/e;Ljava/util/List;ZLjava/util/List;)Lkotlin/reflect/o;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
