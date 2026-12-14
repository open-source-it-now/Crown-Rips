.class public final LO8/T;
.super LO8/s;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LO8/Q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO8/T$a;
    }
.end annotation


# static fields
.field public static final O:LO8/T$a;

.field static final synthetic P:[Lkotlin/reflect/k;


# instance fields
.field private final K:LB9/n;

.field private final L:LL8/l0;

.field private final M:LB9/j;

.field private N:LL8/d;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LO8/T;

    .line 4
    .line 5
    const-string v2, "withDispatchReceiver"

    .line 6
    .line 7
    const-string v3, "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/F;->h(Lkotlin/jvm/internal/w;)Lkotlin/reflect/m;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    new-array v1, v1, [Lkotlin/reflect/k;

    .line 19
    .line 20
    aput-object v0, v1, v4

    .line 21
    .line 22
    sput-object v1, LO8/T;->P:[Lkotlin/reflect/k;

    .line 23
    .line 24
    new-instance v0, LO8/T$a;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, v1}, LO8/T$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LO8/T;->O:LO8/T$a;

    .line 31
    .line 32
    return-void
.end method

.method private constructor <init>(LB9/n;LL8/l0;LL8/d;LO8/Q;LM8/h;LL8/b$a;LL8/h0;)V
    .locals 7

    .line 2
    sget-object v4, Lk9/h;->j:Lk9/f;

    move-object v0, p0

    move-object v1, p2

    move-object v2, p4

    move-object v3, p5

    move-object v5, p6

    move-object v6, p7

    invoke-direct/range {v0 .. v6}, LO8/s;-><init>(LL8/m;LL8/z;LM8/h;Lk9/f;LL8/b$a;LL8/h0;)V

    .line 3
    iput-object p1, v0, LO8/T;->K:LB9/n;

    .line 4
    iput-object v1, v0, LO8/T;->L:LL8/l0;

    .line 5
    invoke-virtual {v0}, LO8/T;->n1()LL8/l0;

    move-result-object p0

    invoke-interface {p0}, LL8/D;->D0()Z

    move-result p0

    invoke-virtual {v0, p0}, LO8/s;->T0(Z)V

    .line 6
    new-instance p0, LO8/S;

    invoke-direct {p0, v0, p3}, LO8/S;-><init>(LO8/T;LL8/d;)V

    invoke-interface {p1, p0}, LB9/n;->f(Lkotlin/jvm/functions/Function0;)LB9/j;

    move-result-object p0

    iput-object p0, v0, LO8/T;->M:LB9/j;

    .line 7
    iput-object p3, v0, LO8/T;->N:LL8/d;

    return-void
.end method

.method public synthetic constructor <init>(LB9/n;LL8/l0;LL8/d;LO8/Q;LM8/h;LL8/b$a;LL8/h0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, LO8/T;-><init>(LB9/n;LL8/l0;LL8/d;LO8/Q;LM8/h;LL8/b$a;LL8/h0;)V

    return-void
.end method

.method static synthetic i1(LO8/T;LL8/d;)LO8/T;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LO8/T;->p1(LO8/T;LL8/d;)LO8/T;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final p1(LO8/T;LL8/d;)LO8/T;
    .locals 9

    .line 1
    new-instance v0, LO8/T;

    .line 2
    .line 3
    iget-object v1, p0, LO8/T;->K:LB9/n;

    .line 4
    .line 5
    invoke-virtual {p0}, LO8/T;->n1()LL8/l0;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {p1}, LM8/a;->getAnnotations()LM8/h;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-interface {p1}, LL8/b;->i()LL8/b$a;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    const-string v3, "getKind(...)"

    .line 18
    .line 19
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LO8/T;->n1()LL8/l0;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-interface {v3}, LL8/p;->j()LL8/h0;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    const-string v3, "getSource(...)"

    .line 31
    .line 32
    invoke-static {v7, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object v4, p0

    .line 36
    move-object v3, p1

    .line 37
    invoke-direct/range {v0 .. v7}, LO8/T;-><init>(LB9/n;LL8/l0;LL8/d;LO8/Q;LM8/h;LL8/b$a;LL8/h0;)V

    .line 38
    .line 39
    .line 40
    sget-object p0, LO8/T;->O:LO8/T$a;

    .line 41
    .line 42
    invoke-virtual {v4}, LO8/T;->n1()LL8/l0;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p0, p1}, LO8/T$a;->a(LO8/T$a;LL8/l0;)LC9/G0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const/4 p1, 0x0

    .line 51
    if-nez p0, :cond_0

    .line 52
    .line 53
    return-object p1

    .line 54
    :cond_0
    invoke-interface {v3}, LL8/a;->b0()LL8/c0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    invoke-interface {v1, p0}, LL8/c0;->c(LC9/G0;)LL8/c0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :cond_1
    move-object v2, p1

    .line 65
    invoke-interface {v3}, LL8/a;->n0()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v1, "getContextReceiverParameters(...)"

    .line 70
    .line 71
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v3, Ljava/util/ArrayList;

    .line 75
    .line 76
    const/16 v1, 0xa

    .line 77
    .line 78
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, LL8/c0;

    .line 100
    .line 101
    invoke-interface {v1, p0}, LL8/c0;->c(LC9/G0;)LL8/c0;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-interface {v3, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    invoke-virtual {v4}, LO8/T;->n1()LL8/l0;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-interface {p0}, LL8/i;->u()Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {v4}, LO8/s;->h()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-virtual {v4}, LO8/T;->getReturnType()LC9/S;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    sget-object v7, LL8/E;->b:LL8/E;

    .line 126
    .line 127
    invoke-virtual {v4}, LO8/T;->n1()LL8/l0;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-interface {p1}, LL8/D;->getVisibility()LL8/u;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    const/4 v1, 0x0

    .line 136
    move-object v4, p0

    .line 137
    invoke-virtual/range {v0 .. v8}, LO8/s;->P0(LL8/c0;LL8/c0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LC9/S;LL8/E;LL8/u;)LO8/s;

    .line 138
    .line 139
    .line 140
    return-object v0
.end method


# virtual methods
.method public A()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/T;->l0()LL8/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LL8/l;->A()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public B()LL8/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO8/T;->l0()LL8/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LL8/l;->B()LL8/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "getConstructedClass(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public bridge synthetic C0(LL8/m;LL8/E;LL8/u;LL8/b$a;Z)LL8/b;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LO8/T;->j1(LL8/m;LL8/E;LL8/u;LL8/b$a;Z)LO8/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic J0(LL8/m;LL8/z;LL8/b$a;Lk9/f;LM8/h;LL8/h0;)LO8/s;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, LO8/T;->k1(LL8/m;LL8/z;LL8/b$a;Lk9/f;LM8/h;LL8/h0;)LO8/T;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic a()LL8/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/T;->m1()LO8/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic a()LL8/b;
    .locals 0

    .line 2
    invoke-virtual {p0}, LO8/T;->m1()LO8/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic a()LL8/m;
    .locals 0

    .line 3
    invoke-virtual {p0}, LO8/T;->m1()LO8/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic a()LL8/z;
    .locals 0

    .line 4
    invoke-virtual {p0}, LO8/T;->m1()LO8/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic b()LL8/i;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/T;->l1()LL8/l0;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic b()LL8/m;
    .locals 0

    .line 2
    invoke-virtual {p0}, LO8/T;->l1()LL8/l0;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic c(LC9/G0;)LL8/l;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO8/T;->o1(LC9/G0;)LO8/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic c(LC9/G0;)LL8/n;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LO8/T;->o1(LC9/G0;)LO8/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic c(LC9/G0;)LL8/z;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, LO8/T;->o1(LC9/G0;)LO8/Q;

    move-result-object p0

    return-object p0
.end method

.method public getReturnType()LC9/S;
    .locals 0

    .line 1
    invoke-super {p0}, LO8/s;->getReturnType()LC9/S;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public j1(LL8/m;LL8/E;LL8/u;LL8/b$a;Z)LO8/Q;
    .locals 1

    .line 1
    const-string v0, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "modality"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "visibility"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "kind"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LO8/s;->t()LL8/z$a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0, p1}, LL8/z$a;->r(LL8/m;)LL8/z$a;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p0, p2}, LL8/z$a;->j(LL8/E;)LL8/z$a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0, p3}, LL8/z$a;->o(LL8/u;)LL8/z$a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-interface {p0, p4}, LL8/z$a;->d(LL8/b$a;)LL8/z$a;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {p0, p5}, LL8/z$a;->i(Z)LL8/z$a;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, LL8/z$a;->build()LL8/z;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 50
    .line 51
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p0, LO8/Q;

    .line 55
    .line 56
    return-object p0
.end method

.method protected k1(LL8/m;LL8/z;LL8/b$a;Lk9/f;LM8/h;LL8/h0;)LO8/T;
    .locals 8

    .line 1
    const-string p2, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "kind"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "annotations"

    .line 12
    .line 13
    invoke-static {p5, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "source"

    .line 17
    .line 18
    invoke-static {p6, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v6, LL8/b$a;->a:LL8/b$a;

    .line 22
    .line 23
    if-eq p3, v6, :cond_0

    .line 24
    .line 25
    sget-object p1, LL8/b$a;->d:LL8/b$a;

    .line 26
    .line 27
    :cond_0
    new-instance v0, LO8/T;

    .line 28
    .line 29
    iget-object v1, p0, LO8/T;->K:LB9/n;

    .line 30
    .line 31
    invoke-virtual {p0}, LO8/T;->n1()LL8/l0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p0}, LO8/T;->l0()LL8/d;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    move-object v4, p0

    .line 40
    move-object v5, p5

    .line 41
    move-object v7, p6

    .line 42
    invoke-direct/range {v0 .. v7}, LO8/T;-><init>(LB9/n;LL8/l0;LL8/d;LO8/Q;LM8/h;LL8/b$a;LL8/h0;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public l0()LL8/d;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/T;->N:LL8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public l1()LL8/l0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/T;->n1()LL8/l0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public m1()LO8/Q;
    .locals 1

    .line 1
    invoke-super {p0}, LO8/s;->a()LL8/z;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p0, LO8/Q;

    .line 11
    .line 12
    return-object p0
.end method

.method public n1()LL8/l0;
    .locals 0

    .line 1
    iget-object p0, p0, LO8/T;->L:LL8/l0;

    .line 2
    .line 3
    return-object p0
.end method

.method public o1(LC9/G0;)LO8/Q;
    .locals 2

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LO8/s;->c(LC9/G0;)LL8/z;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, LO8/T;

    .line 16
    .line 17
    invoke-virtual {p1}, LO8/T;->getReturnType()LC9/S;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, LC9/G0;->f(LC9/S;)LC9/G0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "create(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LO8/T;->l0()LL8/d;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p0}, LL8/d;->a()LL8/d;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0, v0}, LL8/d;->c(LC9/G0;)LL8/d;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-nez p0, :cond_0

    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    return-object p0

    .line 46
    :cond_0
    iput-object p0, p1, LO8/T;->N:LL8/d;

    .line 47
    .line 48
    return-object p1
.end method

.method public bridge synthetic y0()LL8/p;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/T;->m1()LO8/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
