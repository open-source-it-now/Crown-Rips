.class public final LE9/a;
.super LO8/k;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>(Lk9/f;)V
    .locals 12

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LE9/l;->a:LE9/l;

    .line 7
    .line 8
    invoke-virtual {v0}, LE9/l;->i()LL8/H;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v4, LL8/E;->d:LL8/E;

    .line 13
    .line 14
    sget-object v5, LL8/f;->b:LL8/f;

    .line 15
    .line 16
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    sget-object v7, LL8/h0;->a:LL8/h0;

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    sget-object v9, LB9/f;->e:LB9/n;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v3, p1

    .line 27
    invoke-direct/range {v1 .. v9}, LO8/k;-><init>(LL8/m;Lk9/f;LL8/E;LL8/f;Ljava/util/Collection;LL8/h0;ZLB9/n;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, LM8/h;->g:LM8/h$a;

    .line 31
    .line 32
    invoke-virtual {p0}, LM8/h$a;->b()LM8/h;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const/4 p1, 0x1

    .line 37
    invoke-static {v1, p0, p1, v7}, LO8/i;->l1(LL8/e;LM8/h;ZLL8/h0;)LO8/i;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sget-object v2, LL8/t;->d:LL8/u;

    .line 46
    .line 47
    invoke-virtual {p0, p1, v2}, LO8/i;->o1(Ljava/util/List;LL8/u;)LO8/i;

    .line 48
    .line 49
    .line 50
    const-string p1, "apply(...)"

    .line 51
    .line 52
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object p1, LE9/h;->p:LE9/h;

    .line 56
    .line 57
    invoke-virtual {p0}, LO8/m;->getName()Lk9/f;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Lk9/f;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    const-string v3, ""

    .line 66
    .line 67
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-static {p1, v2}, LE9/l;->b(LE9/h;[Ljava/lang/String;)LE9/g;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    new-instance v3, LE9/i;

    .line 76
    .line 77
    sget-object v6, LE9/k;->y0:LE9/k;

    .line 78
    .line 79
    const/4 p1, 0x0

    .line 80
    new-array v2, p1, [Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v6, v2}, LE9/l;->e(LE9/k;[Ljava/lang/String;)LE9/j;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    new-array v9, p1, [Ljava/lang/String;

    .line 87
    .line 88
    const/16 v10, 0x18

    .line 89
    .line 90
    const/4 v11, 0x0

    .line 91
    const/4 v7, 0x0

    .line 92
    invoke-direct/range {v3 .. v11}, LE9/i;-><init>(LC9/v0;Lv9/k;LE9/k;Ljava/util/List;Z[Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v3}, LO8/s;->e1(LC9/S;)V

    .line 96
    .line 97
    .line 98
    invoke-static {p0}, Lkotlin/collections/V;->d(Ljava/lang/Object;)Ljava/util/Set;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {v1, v5, p1, p0}, LO8/k;->I0(Lv9/k;Ljava/util/Set;LL8/d;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method


# virtual methods
.method public E0(LC9/G0;)LL8/e;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic c(LC9/G0;)LL8/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE9/a;->E0(LC9/G0;)LL8/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO8/a;->getName()Lk9/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lk9/f;->b()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "asString(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public x(LC9/E0;LD9/g;)Lv9/k;
    .locals 1

    .line 1
    const-string v0, "typeSubstitution"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kotlinTypeRefiner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p2, LE9/h;->p:LE9/h;

    .line 12
    .line 13
    invoke-virtual {p0}, LO8/a;->getName()Lk9/f;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Lk9/f;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    filled-new-array {p0, p1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p2, p0}, LE9/l;->b(LE9/h;[Ljava/lang/String;)LE9/g;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
