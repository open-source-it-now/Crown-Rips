.class public final LG8/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LG8/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG8/n$a;,
        LG8/n$b;
    }
.end annotation


# instance fields
.field private final a:Z

.field private final b:LG8/h;

.field private final c:Ljava/lang/reflect/Member;

.field private final d:LG8/n$a;

.field private final e:[Lkotlin/ranges/IntRange;

.field private final f:Z


# direct methods
.method public constructor <init>(LL8/b;LG8/h;Z)V
    .locals 10

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "oldCaller"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p3, p0, LG8/n;->a:Z

    .line 3
    instance-of v0, p2, LG8/i$h$c;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_6

    .line 4
    invoke-interface {p1}, LL8/a;->h0()LL8/c0;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-interface {p1}, LL8/a;->b0()LL8/c0;

    move-result-object v0

    :cond_0
    if-eqz v0, :cond_1

    invoke-interface {v0}, LL8/s0;->getType()LC9/S;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_6

    .line 5
    invoke-static {v0}, Lo9/k;->i(LC9/S;)Z

    move-result v3

    if-eqz v3, :cond_6

    if-eqz p3, :cond_4

    .line 6
    invoke-interface {p1}, LL8/a;->h()Ljava/util/List;

    move-result-object p3

    const-string v3, "getValueParameters(...)"

    invoke-static {p3, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p3, :cond_2

    .line 7
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_2

    .line 8
    :cond_2
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_3
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LL8/t0;

    .line 9
    invoke-interface {v3}, LL8/t0;->q0()Z

    move-result v3

    if-eqz v3, :cond_3

    .line 10
    :cond_4
    invoke-static {v0}, LC9/F0;->a(LC9/S;)LC9/d0;

    move-result-object p3

    invoke-static {p3}, LG8/o;->n(LC9/d0;)Ljava/util/List;

    move-result-object p3

    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {p3, v3}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 13
    check-cast v3, Ljava/lang/reflect/Method;

    .line 14
    move-object v4, p2

    check-cast v4, LG8/i$h$c;

    invoke-virtual {v4}, LG8/i$h$c;->h()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v4, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 15
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 16
    :cond_5
    new-array p3, v2, [Ljava/lang/Object;

    invoke-interface {v0, p3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p3

    .line 17
    new-instance v0, LG8/i$h$d;

    check-cast p2, LG8/i$h;

    invoke-virtual {p2}, LG8/i;->b()Ljava/lang/reflect/Member;

    move-result-object p2

    check-cast p2, Ljava/lang/reflect/Method;

    invoke-direct {v0, p2, p3}, LG8/i$h$d;-><init>(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V

    move-object p2, v0

    .line 18
    :cond_6
    :goto_2
    iput-object p2, p0, LG8/n;->b:LG8/h;

    .line 19
    invoke-interface {p2}, LG8/h;->b()Ljava/lang/reflect/Member;

    move-result-object p3

    iput-object p3, p0, LG8/n;->c:Ljava/lang/reflect/Member;

    .line 20
    invoke-interface {p1}, LL8/a;->getReturnType()LC9/S;

    move-result-object p3

    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 21
    instance-of v0, p1, LL8/z;

    const/4 v3, 0x1

    if-eqz v0, :cond_8

    move-object v4, p1

    check-cast v4, LL8/z;

    invoke-interface {v4}, LL8/z;->isSuspend()Z

    move-result v4

    if-eqz v4, :cond_8

    .line 22
    invoke-static {p3}, Lo9/k;->j(LC9/S;)LC9/S;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-static {v4}, LI8/i;->t0(LC9/S;)Z

    move-result v4

    if-ne v4, v3, :cond_8

    :cond_7
    move-object p3, v1

    goto :goto_3

    .line 23
    :cond_8
    invoke-static {p3}, LG8/o;->f(LC9/S;)Ljava/lang/Class;

    move-result-object p3

    if-eqz p3, :cond_7

    invoke-static {p3, p1}, LG8/o;->c(Ljava/lang/Class;LL8/b;)Ljava/lang/reflect/Method;

    move-result-object p3

    .line 24
    :goto_3
    invoke-static {p1}, Lo9/k;->a(LL8/a;)Z

    move-result v4

    if-eqz v4, :cond_9

    .line 25
    new-instance p1, LG8/n$a;

    sget-object p2, Lkotlin/ranges/IntRange;->e:Lkotlin/ranges/IntRange$a;

    invoke-virtual {p2}, Lkotlin/ranges/IntRange$a;->a()Lkotlin/ranges/IntRange;

    move-result-object p2

    new-array v0, v2, [Ljava/util/List;

    invoke-direct {p1, p2, v0, p3}, LG8/n$a;-><init>(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V

    goto/16 :goto_d

    .line 26
    :cond_9
    instance-of v4, p2, LG8/i$h$c;

    const/4 v5, -0x1

    if-eqz v4, :cond_a

    move-object v4, p2

    check-cast v4, LG8/i$h$c;

    invoke-virtual {v4}, LG8/i$h$c;->i()Z

    move-result v4

    if-nez v4, :cond_a

    goto :goto_5

    .line 27
    :cond_a
    instance-of v4, p2, LG8/i$h$d;

    if-eqz v4, :cond_b

    goto :goto_5

    .line 28
    :cond_b
    instance-of v4, p1, LL8/l;

    if-eqz v4, :cond_d

    .line 29
    instance-of v4, p2, LG8/g;

    if-eqz v4, :cond_c

    goto :goto_5

    :cond_c
    :goto_4
    move v5, v2

    goto :goto_5

    .line 30
    :cond_d
    invoke-interface {p1}, LL8/a;->b0()LL8/c0;

    move-result-object v4

    if-eqz v4, :cond_c

    instance-of v4, p2, LG8/g;

    if-nez v4, :cond_c

    .line 31
    invoke-interface {p1}, LL8/n;->b()LL8/m;

    move-result-object v4

    const-string v5, "getContainingDeclaration(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Lo9/k;->g(LL8/m;)Z

    move-result v4

    if-eqz v4, :cond_e

    goto :goto_4

    :cond_e
    move v5, v3

    .line 32
    :goto_5
    instance-of v4, p2, LG8/i$h$d;

    if-eqz v4, :cond_f

    move-object v4, p2

    check-cast v4, LG8/i$h$d;

    invoke-virtual {v4}, LG8/i$h$d;->i()I

    move-result v4

    neg-int v4, v4

    goto :goto_6

    :cond_f
    move v4, v5

    .line 33
    :goto_6
    invoke-interface {p2}, LG8/h;->b()Ljava/lang/reflect/Member;

    move-result-object p2

    sget-object v6, LG8/m;->a:LG8/m;

    invoke-static {p1, p2, v6}, LG8/o;->e(LL8/b;Ljava/lang/reflect/Member;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    move-result-object p2

    .line 34
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    move v7, v2

    :goto_7
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_11

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LC9/S;

    invoke-static {v8}, LC9/F0;->a(LC9/S;)LC9/d0;

    move-result-object v8

    invoke-static {v8}, LG8/o;->n(LC9/d0;)Ljava/util/List;

    move-result-object v8

    if-eqz v8, :cond_10

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    goto :goto_8

    :cond_10
    move v8, v3

    :goto_8
    add-int/2addr v7, v8

    goto :goto_7

    .line 35
    :cond_11
    iget-boolean v6, p0, LG8/n;->a:Z

    if-eqz v6, :cond_12

    add-int/lit8 v6, v7, 0x1f

    div-int/lit8 v6, v6, 0x20

    add-int/2addr v6, v3

    goto :goto_9

    :cond_12
    move v6, v2

    :goto_9
    if-eqz v0, :cond_13

    .line 36
    move-object v0, p1

    check-cast v0, LL8/z;

    invoke-interface {v0}, LL8/z;->isSuspend()Z

    move-result v0

    if-eqz v0, :cond_13

    move v0, v3

    goto :goto_a

    :cond_13
    move v0, v2

    :goto_a
    add-int/2addr v6, v0

    add-int/2addr v7, v4

    add-int/2addr v7, v6

    .line 37
    iget-boolean v0, p0, LG8/n;->a:Z

    invoke-static {p0, v7, p1, v0}, LG8/o;->b(LG8/h;ILL8/b;Z)V

    .line 38
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v4

    add-int/2addr v4, v5

    invoke-static {v0, v4}, Lkotlin/ranges/f;->p(II)Lkotlin/ranges/IntRange;

    move-result-object v0

    .line 39
    new-array v4, v7, [Ljava/util/List;

    move v6, v2

    :goto_b
    if-ge v6, v7, :cond_15

    .line 40
    invoke-virtual {v0}, Lkotlin/ranges/c;->a()I

    move-result v8

    invoke-virtual {v0}, Lkotlin/ranges/c;->d()I

    move-result v9

    if-gt v6, v9, :cond_14

    if-gt v8, v6, :cond_14

    sub-int v8, v6, v5

    .line 41
    invoke-interface {p2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LC9/S;

    invoke-static {v8}, LC9/F0;->a(LC9/S;)LC9/d0;

    move-result-object v8

    invoke-static {v8, p1}, LG8/o;->d(LC9/d0;LL8/b;)Ljava/util/List;

    move-result-object v8

    goto :goto_c

    :cond_14
    move-object v8, v1

    .line 42
    :goto_c
    aput-object v8, v4, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_b

    .line 43
    :cond_15
    new-instance p1, LG8/n$a;

    invoke-direct {p1, v0, v4, p3}, LG8/n$a;-><init>(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V

    .line 44
    :goto_d
    iput-object p1, p0, LG8/n;->d:LG8/n$a;

    .line 45
    invoke-static {}, Lkotlin/collections/CollectionsKt;->c()Ljava/util/List;

    move-result-object p2

    .line 46
    iget-object p3, p0, LG8/n;->b:LG8/h;

    .line 47
    instance-of v0, p3, LG8/i$h$d;

    if-eqz v0, :cond_16

    check-cast p3, LG8/i$h$d;

    invoke-virtual {p3}, LG8/i$h$d;->h()[Ljava/lang/Object;

    move-result-object p3

    array-length p3, p3

    goto :goto_e

    .line 48
    :cond_16
    instance-of p3, p3, LG8/i$h$c;

    if-eqz p3, :cond_17

    move p3, v3

    goto :goto_e

    :cond_17
    move p3, v2

    :goto_e
    if-lez p3, :cond_18

    .line 49
    invoke-static {v2, p3}, Lkotlin/ranges/f;->p(II)Lkotlin/ranges/IntRange;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    :cond_18
    invoke-virtual {p1}, LG8/n$a;->c()[Ljava/util/List;

    move-result-object p1

    array-length v0, p1

    move v1, v2

    :goto_f
    if-ge v1, v0, :cond_1a

    aget-object v4, p1, v1

    if-eqz v4, :cond_19

    .line 51
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    goto :goto_10

    :cond_19
    move v4, v3

    :goto_10
    add-int/2addr v4, p3

    .line 52
    invoke-static {p3, v4}, Lkotlin/ranges/f;->p(II)Lkotlin/ranges/IntRange;

    move-result-object p3

    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    move p3, v4

    goto :goto_f

    .line 53
    :cond_1a
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->a(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    .line 54
    new-array p2, v2, [Lkotlin/ranges/IntRange;

    invoke-interface {p1, p2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lkotlin/ranges/IntRange;

    .line 55
    iput-object p1, p0, LG8/n;->e:[Lkotlin/ranges/IntRange;

    .line 56
    iget-object p1, p0, LG8/n;->d:LG8/n$a;

    invoke-virtual {p1}, LG8/n$a;->a()Lkotlin/ranges/IntRange;

    move-result-object p1

    .line 57
    instance-of p2, p1, Ljava/util/Collection;

    if-eqz p2, :cond_1b

    move-object p2, p1

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_1b

    goto :goto_12

    .line 58
    :cond_1b
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1c
    :goto_11
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1e

    move-object p2, p1

    check-cast p2, Lkotlin/collections/I;

    invoke-virtual {p2}, Lkotlin/collections/I;->nextInt()I

    move-result p2

    .line 59
    iget-object p3, p0, LG8/n;->d:LG8/n$a;

    invoke-virtual {p3}, LG8/n$a;->c()[Ljava/util/List;

    move-result-object p3

    aget-object p2, p3, p2

    if-nez p2, :cond_1d

    goto :goto_11

    :cond_1d
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    if-le p2, v3, :cond_1c

    move v2, v3

    :cond_1e
    :goto_12
    iput-boolean v2, p0, LG8/n;->f:Z

    return-void
.end method

.method static synthetic d(LL8/e;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LG8/n;->e(LL8/e;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final e(LL8/e;)Z
    .locals 1

    .line 1
    const-string v0, "$this$makeKotlinParameterTypes"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lo9/k;->g(LL8/m;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LG8/n;->b:LG8/h;

    .line 2
    .line 3
    invoke-interface {p0}, LG8/h;->a()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b()Ljava/lang/reflect/Member;
    .locals 0

    .line 1
    iget-object p0, p0, LG8/n;->c:Ljava/lang/reflect/Member;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Z
    .locals 0

    .line 1
    iget-object p0, p0, LG8/n;->b:LG8/h;

    .line 2
    .line 3
    instance-of p0, p0, LG8/i$h$a;

    .line 4
    .line 5
    return p0
.end method

.method public call([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const-string v0, "args"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG8/n;->d:LG8/n$a;

    .line 7
    .line 8
    invoke-virtual {v0}, LG8/n$a;->a()Lkotlin/ranges/IntRange;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LG8/n;->d:LG8/n$a;

    .line 13
    .line 14
    invoke-virtual {v1}, LG8/n$a;->c()[Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v2, p0, LG8/n;->d:LG8/n$a;

    .line 19
    .line 20
    invoke-virtual {v2}, LG8/n$a;->b()Ljava/lang/reflect/Method;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0}, Lkotlin/ranges/IntRange;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x0

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    goto/16 :goto_8

    .line 32
    .line 33
    :cond_0
    iget-boolean v3, p0, LG8/n;->f:Z

    .line 34
    .line 35
    const-string v5, "getReturnType(...)"

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    if-eqz v3, :cond_7

    .line 39
    .line 40
    array-length v3, p1

    .line 41
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->d(I)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v0}, Lkotlin/ranges/c;->a()I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    move v8, v6

    .line 50
    :goto_0
    if-ge v8, v7, :cond_1

    .line 51
    .line 52
    aget-object v9, p1, v8

    .line 53
    .line 54
    invoke-interface {v3, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    add-int/lit8 v8, v8, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {v0}, Lkotlin/ranges/c;->a()I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    invoke-virtual {v0}, Lkotlin/ranges/c;->d()I

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-gt v7, v8, :cond_5

    .line 69
    .line 70
    :goto_1
    aget-object v9, v1, v7

    .line 71
    .line 72
    aget-object v10, p1, v7

    .line 73
    .line 74
    if-eqz v9, :cond_3

    .line 75
    .line 76
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_4

    .line 85
    .line 86
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v11

    .line 90
    check-cast v11, Ljava/lang/reflect/Method;

    .line 91
    .line 92
    if-eqz v10, :cond_2

    .line 93
    .line 94
    invoke-virtual {v11, v10, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v11

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    invoke-virtual {v11}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    invoke-static {v11, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v11}, LF8/j1;->g(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    :goto_3
    invoke-interface {v3, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_3
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    :cond_4
    if-eq v7, v8, :cond_5

    .line 118
    .line 119
    add-int/lit8 v7, v7, 0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_5
    invoke-virtual {v0}, Lkotlin/ranges/c;->d()I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    add-int/lit8 v0, v0, 0x1

    .line 127
    .line 128
    invoke-static {p1}, Lkotlin/collections/j;->L([Ljava/lang/Object;)I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-gt v0, v1, :cond_6

    .line 133
    .line 134
    :goto_4
    aget-object v5, p1, v0

    .line 135
    .line 136
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    if-eq v0, v1, :cond_6

    .line 140
    .line 141
    add-int/lit8 v0, v0, 0x1

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_6
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->a(Ljava/util/List;)Ljava/util/List;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    new-array v0, v6, [Ljava/lang/Object;

    .line 149
    .line 150
    invoke-interface {p1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    goto :goto_8

    .line 155
    :cond_7
    array-length v3, p1

    .line 156
    new-array v7, v3, [Ljava/lang/Object;

    .line 157
    .line 158
    :goto_5
    if-ge v6, v3, :cond_c

    .line 159
    .line 160
    invoke-virtual {v0}, Lkotlin/ranges/c;->a()I

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    invoke-virtual {v0}, Lkotlin/ranges/c;->d()I

    .line 165
    .line 166
    .line 167
    move-result v9

    .line 168
    if-gt v6, v9, :cond_b

    .line 169
    .line 170
    if-gt v8, v6, :cond_b

    .line 171
    .line 172
    aget-object v8, v1, v6

    .line 173
    .line 174
    if-eqz v8, :cond_8

    .line 175
    .line 176
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->F0(Ljava/util/List;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    check-cast v8, Ljava/lang/reflect/Method;

    .line 181
    .line 182
    goto :goto_6

    .line 183
    :cond_8
    move-object v8, v4

    .line 184
    :goto_6
    aget-object v9, p1, v6

    .line 185
    .line 186
    if-nez v8, :cond_9

    .line 187
    .line 188
    goto :goto_7

    .line 189
    :cond_9
    if-eqz v9, :cond_a

    .line 190
    .line 191
    invoke-virtual {v8, v9, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v9

    .line 195
    goto :goto_7

    .line 196
    :cond_a
    invoke-virtual {v8}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    invoke-static {v8, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-static {v8}, LF8/j1;->g(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    goto :goto_7

    .line 208
    :cond_b
    aget-object v9, p1, v6

    .line 209
    .line 210
    :goto_7
    aput-object v9, v7, v6

    .line 211
    .line 212
    add-int/lit8 v6, v6, 0x1

    .line 213
    .line 214
    goto :goto_5

    .line 215
    :cond_c
    move-object p1, v7

    .line 216
    :goto_8
    iget-object p0, p0, LG8/n;->b:LG8/h;

    .line 217
    .line 218
    invoke-interface {p0, p1}, LG8/h;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    if-ne p0, p1, :cond_d

    .line 227
    .line 228
    goto :goto_9

    .line 229
    :cond_d
    if-eqz v2, :cond_f

    .line 230
    .line 231
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-virtual {v2, v4, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    if-nez p1, :cond_e

    .line 240
    .line 241
    goto :goto_9

    .line 242
    :cond_e
    return-object p1

    .line 243
    :cond_f
    :goto_9
    return-object p0
.end method

.method public final f(I)Lkotlin/ranges/IntRange;
    .locals 2

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LG8/n;->e:[Lkotlin/ranges/IntRange;

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    if-ge p1, v1, :cond_0

    .line 7
    .line 8
    aget-object p0, v0, p1

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object p0, p0, LG8/n;->e:[Lkotlin/ranges/IntRange;

    .line 12
    .line 13
    array-length v0, p0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    new-instance p0, Lkotlin/ranges/IntRange;

    .line 17
    .line 18
    invoke-direct {p0, p1, p1}, Lkotlin/ranges/IntRange;-><init>(II)V

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_1
    array-length v0, p0

    .line 23
    sub-int/2addr p1, v0

    .line 24
    invoke-static {p0}, Lkotlin/collections/j;->o0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lkotlin/ranges/IntRange;

    .line 29
    .line 30
    invoke-virtual {p0}, Lkotlin/ranges/c;->d()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    add-int/lit8 p0, p0, 0x1

    .line 35
    .line 36
    add-int/2addr p1, p0

    .line 37
    new-instance p0, Lkotlin/ranges/IntRange;

    .line 38
    .line 39
    invoke-direct {p0, p1, p1}, Lkotlin/ranges/IntRange;-><init>(II)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public getReturnType()Ljava/lang/reflect/Type;
    .locals 0

    .line 1
    iget-object p0, p0, LG8/n;->b:LG8/h;

    .line 2
    .line 3
    invoke-interface {p0}, LG8/h;->getReturnType()Ljava/lang/reflect/Type;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
