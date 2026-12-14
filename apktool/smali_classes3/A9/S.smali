.class public final LA9/S;
.super LO8/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final q:Ly9/p;

.field private final r:Lf9/t;

.field private final s:LA9/a;


# direct methods
.method public constructor <init>(Ly9/p;Lf9/t;I)V
    .locals 11

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "proto"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ly9/p;->h()LB9/n;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Ly9/p;->e()LL8/m;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v0, LM8/h;->g:LM8/h$a;

    .line 20
    .line 21
    invoke-virtual {v0}, LM8/h$a;->b()LM8/h;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {p1}, Ly9/p;->g()Lh9/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p2}, Lf9/t;->O()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v0, v1}, Ly9/L;->b(Lh9/d;I)Lk9/f;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    sget-object v0, Ly9/O;->a:Ly9/O;

    .line 38
    .line 39
    invoke-virtual {p2}, Lf9/t;->U()Lf9/t$c;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v6, "getVariance(...)"

    .line 44
    .line 45
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ly9/O;->d(Lf9/t$c;)LC9/N0;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {p2}, Lf9/t;->P()Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    sget-object v9, LL8/h0;->a:LL8/h0;

    .line 57
    .line 58
    sget-object v10, LL8/k0$a;->a:LL8/k0$a;

    .line 59
    .line 60
    move-object v1, p0

    .line 61
    move v8, p3

    .line 62
    invoke-direct/range {v1 .. v10}, LO8/b;-><init>(LB9/n;LL8/m;LM8/h;Lk9/f;LC9/N0;ZILL8/h0;LL8/k0;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, v1, LA9/S;->q:Ly9/p;

    .line 66
    .line 67
    iput-object p2, v1, LA9/S;->r:Lf9/t;

    .line 68
    .line 69
    new-instance p0, LA9/a;

    .line 70
    .line 71
    invoke-virtual {p1}, Ly9/p;->h()LB9/n;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance p2, LA9/Q;

    .line 76
    .line 77
    invoke-direct {p2, v1}, LA9/Q;-><init>(LA9/S;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0, p1, p2}, LA9/a;-><init>(LB9/n;Lkotlin/jvm/functions/Function0;)V

    .line 81
    .line 82
    .line 83
    iput-object p0, v1, LA9/S;->s:LA9/a;

    .line 84
    .line 85
    return-void
.end method

.method static synthetic K0(LA9/S;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, LA9/S;->L0(LA9/S;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final L0(LA9/S;)Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, LA9/S;->q:Ly9/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly9/p;->c()Ly9/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ly9/n;->d()Ly9/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LA9/S;->r:Lf9/t;

    .line 12
    .line 13
    iget-object p0, p0, LA9/S;->q:Ly9/p;

    .line 14
    .line 15
    invoke-virtual {p0}, Ly9/p;->g()Lh9/d;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {v0, v1, p0}, Ly9/h;->i(Lf9/t;Lh9/d;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->T0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method


# virtual methods
.method public bridge synthetic I0(LC9/S;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA9/S;->N0(LC9/S;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method protected J0()Ljava/util/List;
    .locals 3

    .line 1
    iget-object v0, p0, LA9/S;->r:Lf9/t;

    .line 2
    .line 3
    iget-object v1, p0, LA9/S;->q:Ly9/p;

    .line 4
    .line 5
    invoke-virtual {v1}, Ly9/p;->j()Lh9/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lh9/g;->s(Lf9/t;Lh9/h;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {p0}, Ls9/e;->m(LL8/m;)LI8/i;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, LI8/i;->z()LC9/d0;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    iget-object p0, p0, LA9/S;->q:Ly9/p;

    .line 33
    .line 34
    invoke-virtual {p0}, Ly9/p;->i()Ly9/X;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    new-instance v1, Ljava/util/ArrayList;

    .line 39
    .line 40
    const/16 v2, 0xa

    .line 41
    .line 42
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lf9/r;

    .line 64
    .line 65
    invoke-virtual {p0, v2}, Ly9/X;->u(Lf9/r;)LC9/S;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    return-object v1
.end method

.method public M0()LA9/a;
    .locals 0

    .line 1
    iget-object p0, p0, LA9/S;->s:LA9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method protected N0(LC9/S;)Ljava/lang/Void;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "There should be no cycles for deserialized type parameters, but found for: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public bridge synthetic getAnnotations()LM8/h;
    .locals 0

    .line 1
    invoke-virtual {p0}, LA9/S;->M0()LA9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
