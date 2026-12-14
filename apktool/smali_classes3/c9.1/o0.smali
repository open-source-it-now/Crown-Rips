.class final Lc9/o0;
.super Lc9/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LM8/a;

.field private final b:Z

.field private final c:LX8/k;

.field private final d:LU8/c;

.field private final e:Z


# direct methods
.method public constructor <init>(LM8/a;ZLX8/k;LU8/c;Z)V
    .locals 1

    const-string v0, "containerContext"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containerApplicabilityType"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lc9/d;-><init>()V

    .line 3
    iput-object p1, p0, Lc9/o0;->a:LM8/a;

    .line 4
    iput-boolean p2, p0, Lc9/o0;->b:Z

    .line 5
    iput-object p3, p0, Lc9/o0;->c:LX8/k;

    .line 6
    iput-object p4, p0, Lc9/o0;->d:LU8/c;

    .line 7
    iput-boolean p5, p0, Lc9/o0;->e:Z

    return-void
.end method

.method public synthetic constructor <init>(LM8/a;ZLX8/k;LU8/c;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    .line 1
    invoke-direct/range {v0 .. v5}, Lc9/o0;-><init>(LM8/a;ZLX8/k;LU8/c;Z)V

    return-void
.end method


# virtual methods
.method public bridge synthetic A()LG9/r;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lc9/o0;->M()LG9/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public B(LG9/i;)Z
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LC9/S;

    .line 7
    .line 8
    invoke-static {p1}, LI8/i;->e0(LC9/S;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public C()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lc9/o0;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public D(LG9/i;LG9/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "other"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lc9/o0;->c:LX8/k;

    .line 12
    .line 13
    invoke-virtual {p0}, LX8/k;->a()LX8/d;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, LX8/d;->k()LD9/p;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p1, LC9/S;

    .line 22
    .line 23
    check-cast p2, LC9/S;

    .line 24
    .line 25
    invoke-interface {p0, p1, p2}, LD9/e;->d(LC9/S;LC9/S;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method public E(LG9/q;)Z
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p1, LY8/c0;

    .line 7
    .line 8
    return p0
.end method

.method public F(LG9/i;)Z
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LC9/S;

    .line 7
    .line 8
    invoke-virtual {p1}, LC9/S;->O0()LC9/M0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    instance-of p0, p0, Lc9/j;

    .line 13
    .line 14
    return p0
.end method

.method public J(LM8/c;LG9/i;)Z
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LW8/g;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, LW8/g;

    .line 12
    .line 13
    invoke-interface {v0}, LW8/g;->i()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    :cond_0
    instance-of v0, p1, LY8/j;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lc9/o0;->u()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, LY8/j;

    .line 31
    .line 32
    invoke-virtual {v0}, LY8/j;->m()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lc9/o0;->q()LU8/c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, LU8/c;->f:LU8/c;

    .line 43
    .line 44
    if-eq v0, v1, :cond_2

    .line 45
    .line 46
    :cond_1
    if-eqz p2, :cond_3

    .line 47
    .line 48
    check-cast p2, LC9/S;

    .line 49
    .line 50
    invoke-static {p2}, LI8/i;->r0(LC9/S;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, Lc9/o0;->K()LU8/d;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2, p1}, LU8/b;->p(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    iget-object p0, p0, Lc9/o0;->c:LX8/k;

    .line 67
    .line 68
    invoke-virtual {p0}, LX8/k;->a()LX8/d;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, LX8/d;->q()LX8/e;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-interface {p0}, LX8/e;->c()Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-nez p0, :cond_3

    .line 81
    .line 82
    :cond_2
    const/4 p0, 0x1

    .line 83
    return p0

    .line 84
    :cond_3
    const/4 p0, 0x0

    .line 85
    return p0
.end method

.method public K()LU8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/o0;->c:LX8/k;

    .line 2
    .line 3
    invoke-virtual {p0}, LX8/k;->a()LX8/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LX8/d;->a()LU8/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public L(LG9/i;)LC9/S;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LC9/S;

    .line 7
    .line 8
    invoke-static {p1}, LC9/L0;->a(LC9/S;)LC9/S;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public M()LG9/t;
    .locals 0

    .line 1
    sget-object p0, LD9/s;->a:LD9/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic l(Ljava/lang/Object;LG9/i;)Z
    .locals 0

    .line 1
    check-cast p1, LM8/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lc9/o0;->J(LM8/c;LG9/i;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public bridge synthetic m()LU8/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lc9/o0;->K()LU8/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public n(LG9/i;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LC9/S;

    .line 7
    .line 8
    invoke-virtual {p1}, LC9/S;->getAnnotations()LM8/h;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public p()Ljava/lang/Iterable;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/o0;->a:LM8/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LM8/a;->getAnnotations()LM8/h;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public q()LU8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/o0;->d:LU8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public r()LU8/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/o0;->c:LX8/k;

    .line 2
    .line 3
    invoke-virtual {p0}, LX8/k;->b()LU8/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public s()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lc9/o0;->a:LM8/a;

    .line 2
    .line 3
    instance-of v0, p0, LL8/t0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, LL8/t0;

    .line 8
    .line 9
    invoke-interface {p0}, LL8/t0;->g0()LC9/S;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method protected t(Lc9/l;LU8/w;)Lc9/l;
    .locals 3

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    sget-object v0, Lc9/k;->c:Lc9/k;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-static {p1, v0, v1, v2, p0}, Lc9/l;->b(Lc9/l;Lc9/k;ZILjava/lang/Object;)Lc9/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p1

    .line 16
    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p2}, LU8/w;->d()Lc9/l;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :cond_2
    return-object p0
.end method

.method public u()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/o0;->c:LX8/k;

    .line 2
    .line 3
    invoke-virtual {p0}, LX8/k;->a()LX8/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LX8/d;->q()LX8/e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, LX8/e;->d()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public bridge synthetic v(LG9/i;)LG9/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc9/o0;->L(LG9/i;)LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public x(LG9/i;)Lk9/d;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LC9/S;

    .line 7
    .line 8
    invoke-static {p1}, LC9/J0;->f(LC9/S;)LL8/e;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {p0}, Lo9/i;->m(LL8/m;)Lk9/d;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public z()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lc9/o0;->e:Z

    .line 2
    .line 3
    return p0
.end method
