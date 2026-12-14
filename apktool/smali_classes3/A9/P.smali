.class public final LA9/P;
.super LO8/g;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LA9/t;


# instance fields
.field private final q:Lf9/s;

.field private final r:Lh9/d;

.field private final s:Lh9/h;

.field private final t:Lh9/i;

.field private final u:LA9/s;

.field private v:LC9/d0;

.field private w:LC9/d0;

.field private x:Ljava/util/List;

.field private y:LC9/d0;


# direct methods
.method public constructor <init>(LB9/n;LL8/m;LM8/h;Lk9/f;LL8/u;Lf9/s;Lh9/d;Lh9/h;Lh9/i;LA9/s;)V
    .locals 11

    .line 1
    move-object/from16 v7, p6

    .line 2
    .line 3
    move-object/from16 v8, p7

    .line 4
    .line 5
    move-object/from16 v9, p8

    .line 6
    .line 7
    move-object/from16 v10, p9

    .line 8
    .line 9
    const-string v0, "storageManager"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "containingDeclaration"

    .line 15
    .line 16
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "annotations"

    .line 20
    .line 21
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "name"

    .line 25
    .line 26
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "visibility"

    .line 30
    .line 31
    move-object/from16 v6, p5

    .line 32
    .line 33
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "proto"

    .line 37
    .line 38
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "nameResolver"

    .line 42
    .line 43
    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "typeTable"

    .line 47
    .line 48
    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "versionRequirementTable"

    .line 52
    .line 53
    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object v5, LL8/h0;->a:LL8/h0;

    .line 57
    .line 58
    const-string v0, "NO_SOURCE"

    .line 59
    .line 60
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    move-object v0, p0

    .line 64
    move-object v1, p1

    .line 65
    move-object v2, p2

    .line 66
    move-object v3, p3

    .line 67
    move-object v4, p4

    .line 68
    invoke-direct/range {v0 .. v6}, LO8/g;-><init>(LB9/n;LL8/m;LM8/h;Lk9/f;LL8/h0;LL8/u;)V

    .line 69
    .line 70
    .line 71
    iput-object v7, p0, LA9/P;->q:Lf9/s;

    .line 72
    .line 73
    iput-object v8, p0, LA9/P;->r:Lh9/d;

    .line 74
    .line 75
    iput-object v9, p0, LA9/P;->s:Lh9/h;

    .line 76
    .line 77
    iput-object v10, p0, LA9/P;->t:Lh9/i;

    .line 78
    .line 79
    move-object/from16 v1, p10

    .line 80
    .line 81
    iput-object v1, p0, LA9/P;->u:LA9/s;

    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public bridge synthetic D()Lm9/p;
    .locals 0

    .line 1
    invoke-virtual {p0}, LA9/P;->S0()Lf9/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected P0()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->x:Ljava/util/List;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-string p0, "typeConstructorParameters"

    .line 6
    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    :cond_0
    return-object p0
.end method

.method public Q()Lh9/h;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->s:Lh9/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public S0()Lf9/s;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->q:Lf9/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public T()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->w:LC9/d0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "expandedType"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public T0()Lh9/i;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->t:Lh9/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final U0(Ljava/util/List;LC9/d0;LC9/d0;)V
    .locals 1

    .line 1
    const-string v0, "declaredTypeParameters"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "underlyingType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "expandedType"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, LO8/g;->Q0(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, LA9/P;->v:LC9/d0;

    .line 20
    .line 21
    iput-object p3, p0, LA9/P;->w:LC9/d0;

    .line 22
    .line 23
    invoke-static {p0}, LL8/q0;->g(LL8/i;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LA9/P;->x:Ljava/util/List;

    .line 28
    .line 29
    invoke-virtual {p0}, LO8/g;->K0()LC9/d0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, LA9/P;->y:LC9/d0;

    .line 34
    .line 35
    return-void
.end method

.method public V0(LC9/G0;)LL8/l0;
    .locals 12

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC9/G0;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v1, LA9/P;

    .line 14
    .line 15
    invoke-virtual {p0}, LO8/g;->e0()LB9/n;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p0}, LO8/n;->b()LL8/m;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const-string v0, "getContainingDeclaration(...)"

    .line 24
    .line 25
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LM8/b;->getAnnotations()LM8/h;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const-string v0, "<get-annotations>(...)"

    .line 33
    .line 34
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, LO8/m;->getName()Lk9/f;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    const-string v0, "getName(...)"

    .line 42
    .line 43
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, LO8/g;->getVisibility()LL8/u;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-virtual {p0}, LA9/P;->S0()Lf9/s;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    invoke-virtual {p0}, LA9/P;->W()Lh9/d;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-virtual {p0}, LA9/P;->Q()Lh9/h;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    invoke-virtual {p0}, LA9/P;->T0()Lh9/i;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    invoke-virtual {p0}, LA9/P;->Y()LA9/s;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    invoke-direct/range {v1 .. v11}, LA9/P;-><init>(LB9/n;LL8/m;LM8/h;Lk9/f;LL8/u;Lf9/s;Lh9/d;Lh9/h;Lh9/i;LA9/s;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, LO8/g;->u()Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p0}, LA9/P;->d0()LC9/d0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    sget-object v3, LC9/N0;->e:LC9/N0;

    .line 82
    .line 83
    invoke-virtual {p1, v2, v3}, LC9/G0;->n(LC9/S;LC9/N0;)LC9/S;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const-string v4, "safeSubstitute(...)"

    .line 88
    .line 89
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v2}, LC9/F0;->a(LC9/S;)LC9/d0;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {p0}, LA9/P;->T()LC9/d0;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p1, p0, v3}, LC9/G0;->n(LC9/S;LC9/N0;)LC9/S;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-static {p0}, LC9/F0;->a(LC9/S;)LC9/d0;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {v1, v0, v2, p0}, LA9/P;->U0(Ljava/util/List;LC9/d0;LC9/d0;)V

    .line 112
    .line 113
    .line 114
    return-object v1
.end method

.method public W()Lh9/d;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->r:Lh9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public Y()LA9/s;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->u:LA9/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic c(LC9/G0;)LL8/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA9/P;->V0(LC9/G0;)LL8/l0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public d0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->v:LC9/d0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "underlyingType"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public q()LL8/e;
    .locals 2

    .line 1
    invoke-virtual {p0}, LA9/P;->T()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LC9/W;->a(LC9/S;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    invoke-virtual {p0}, LA9/P;->T()LC9/d0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, LC9/S;->L0()LC9/v0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p0}, LC9/v0;->q()LL8/h;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of v0, p0, LL8/e;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    check-cast p0, LL8/e;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    return-object v1
.end method

.method public s()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/P;->y:LC9/d0;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-string p0, "defaultTypeImpl"

    .line 6
    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    :cond_0
    return-object p0
.end method
