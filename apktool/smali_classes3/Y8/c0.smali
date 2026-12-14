.class public final LY8/c0;
.super LO8/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final q:LX8/k;

.field private final r:Lb9/y;


# direct methods
.method public constructor <init>(LX8/k;Lb9/y;ILL8/m;)V
    .locals 11

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "javaTypeParameter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "containingDeclaration"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, LX8/k;->e()LB9/n;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    new-instance v3, LX8/g;

    .line 21
    .line 22
    const/4 v7, 0x4

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v4, p1

    .line 26
    move-object v5, p2

    .line 27
    invoke-direct/range {v3 .. v8}, LX8/g;-><init>(LX8/k;Lb9/d;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p2}, Lb9/t;->getName()Lk9/f;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    sget-object v6, LC9/N0;->e:LC9/N0;

    .line 35
    .line 36
    sget-object v9, LL8/h0;->a:LL8/h0;

    .line 37
    .line 38
    invoke-virtual {p1}, LX8/k;->a()LX8/d;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, LX8/d;->v()LL8/k0;

    .line 43
    .line 44
    .line 45
    move-result-object v10

    .line 46
    const/4 v7, 0x0

    .line 47
    move-object v1, p0

    .line 48
    move v8, p3

    .line 49
    move-object v4, v3

    .line 50
    move-object v3, p4

    .line 51
    invoke-direct/range {v1 .. v10}, LO8/b;-><init>(LB9/n;LL8/m;LM8/h;Lk9/f;LC9/N0;ZILL8/h0;LL8/k0;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, v1, LY8/c0;->q:LX8/k;

    .line 55
    .line 56
    iput-object p2, v1, LY8/c0;->r:Lb9/y;

    .line 57
    .line 58
    return-void
.end method

.method private final K0()Ljava/util/List;
    .locals 10

    .line 1
    iget-object v0, p0, LY8/c0;->r:Lb9/y;

    .line 2
    .line 3
    invoke-interface {v0}, Lb9/y;->getUpperBounds()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LY8/c0;->q:LX8/k;

    .line 14
    .line 15
    invoke-virtual {v0}, LX8/k;->d()LL8/H;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, LL8/H;->o()LI8/i;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LI8/i;->i()LC9/d0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "getAnyType(...)"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LY8/c0;->q:LX8/k;

    .line 33
    .line 34
    invoke-virtual {p0}, LX8/k;->d()LL8/H;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, LL8/H;->o()LI8/i;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, LI8/i;->J()LC9/d0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string v1, "getNullableAnyType(...)"

    .line 47
    .line 48
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0, p0}, LC9/V;->e(LC9/d0;LC9/d0;)LC9/M0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 61
    .line 62
    const/16 v2, 0xa

    .line 63
    .line 64
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_1

    .line 80
    .line 81
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lb9/j;

    .line 86
    .line 87
    iget-object v3, p0, LY8/c0;->q:LX8/k;

    .line 88
    .line 89
    invoke-virtual {v3}, LX8/k;->g()LZ8/e;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    sget-object v4, LC9/I0;->b:LC9/I0;

    .line 94
    .line 95
    const/4 v8, 0x3

    .line 96
    const/4 v9, 0x0

    .line 97
    const/4 v5, 0x0

    .line 98
    const/4 v6, 0x0

    .line 99
    move-object v7, p0

    .line 100
    invoke-static/range {v4 .. v9}, LZ8/b;->b(LC9/I0;ZZLL8/m0;ILjava/lang/Object;)LZ8/a;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {v3, v2, p0}, LZ8/e;->p(Lb9/x;LZ8/a;)LC9/S;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-interface {v1, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-object p0, v7

    .line 112
    goto :goto_0

    .line 113
    :cond_1
    return-object v1
.end method


# virtual methods
.method protected E0(Ljava/util/List;)Ljava/util/List;
    .locals 2

    .line 1
    const-string v0, "bounds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LY8/c0;->q:LX8/k;

    .line 7
    .line 8
    invoke-virtual {v0}, LX8/k;->a()LX8/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LX8/d;->r()Lc9/m0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LY8/c0;->q:LX8/k;

    .line 17
    .line 18
    invoke-virtual {v0, p0, p1, v1}, Lc9/m0;->r(LL8/m0;Ljava/util/List;LX8/k;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method protected I0(LC9/S;)V
    .locals 0

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected J0()Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, LY8/c0;->K0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
