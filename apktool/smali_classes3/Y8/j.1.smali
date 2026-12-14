.class public final LY8/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LW8/g;


# static fields
.field static final synthetic i:[Lkotlin/reflect/k;


# instance fields
.field private final a:LX8/k;

.field private final b:Lb9/a;

.field private final c:LB9/j;

.field private final d:LB9/i;

.field private final e:La9/a;

.field private final f:LB9/i;

.field private final g:Z

.field private final h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LY8/j;

    .line 4
    .line 5
    const-string v2, "fqName"

    .line 6
    .line 7
    const-string v3, "getFqName()Lorg/jetbrains/kotlin/name/FqName;"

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
    new-instance v2, Lkotlin/jvm/internal/x;

    .line 18
    .line 19
    const-string v3, "type"

    .line 20
    .line 21
    const-string v5, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

    .line 22
    .line 23
    invoke-direct {v2, v1, v3, v5, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Lkotlin/jvm/internal/F;->h(Lkotlin/jvm/internal/w;)Lkotlin/reflect/m;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Lkotlin/jvm/internal/x;

    .line 31
    .line 32
    const-string v5, "allValueArguments"

    .line 33
    .line 34
    const-string v6, "getAllValueArguments()Ljava/util/Map;"

    .line 35
    .line 36
    invoke-direct {v3, v1, v5, v6, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lkotlin/jvm/internal/F;->h(Lkotlin/jvm/internal/w;)Lkotlin/reflect/m;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const/4 v3, 0x3

    .line 44
    new-array v3, v3, [Lkotlin/reflect/k;

    .line 45
    .line 46
    aput-object v0, v3, v4

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    aput-object v2, v3, v0

    .line 50
    .line 51
    const/4 v0, 0x2

    .line 52
    aput-object v1, v3, v0

    .line 53
    .line 54
    sput-object v3, LY8/j;->i:[Lkotlin/reflect/k;

    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(LX8/k;Lb9/a;Z)V
    .locals 2

    const-string v0, "c"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaAnnotation"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LY8/j;->a:LX8/k;

    .line 3
    iput-object p2, p0, LY8/j;->b:Lb9/a;

    .line 4
    invoke-virtual {p1}, LX8/k;->e()LB9/n;

    move-result-object v0

    new-instance v1, LY8/g;

    invoke-direct {v1, p0}, LY8/g;-><init>(LY8/j;)V

    invoke-interface {v0, v1}, LB9/n;->f(Lkotlin/jvm/functions/Function0;)LB9/j;

    move-result-object v0

    iput-object v0, p0, LY8/j;->c:LB9/j;

    .line 5
    invoke-virtual {p1}, LX8/k;->e()LB9/n;

    move-result-object v0

    new-instance v1, LY8/h;

    invoke-direct {v1, p0}, LY8/h;-><init>(LY8/j;)V

    invoke-interface {v0, v1}, LB9/n;->d(Lkotlin/jvm/functions/Function0;)LB9/i;

    move-result-object v0

    iput-object v0, p0, LY8/j;->d:LB9/i;

    .line 6
    invoke-virtual {p1}, LX8/k;->a()LX8/d;

    move-result-object v0

    invoke-virtual {v0}, LX8/d;->t()La9/b;

    move-result-object v0

    invoke-interface {v0, p2}, La9/b;->a(Lb9/l;)La9/a;

    move-result-object v0

    iput-object v0, p0, LY8/j;->e:La9/a;

    .line 7
    invoke-virtual {p1}, LX8/k;->e()LB9/n;

    move-result-object p1

    new-instance v0, LY8/i;

    invoke-direct {v0, p0}, LY8/i;-><init>(LY8/j;)V

    invoke-interface {p1, v0}, LB9/n;->d(Lkotlin/jvm/functions/Function0;)LB9/i;

    move-result-object p1

    iput-object p1, p0, LY8/j;->f:LB9/i;

    .line 8
    invoke-interface {p2}, Lb9/a;->i()Z

    move-result p1

    iput-boolean p1, p0, LY8/j;->g:Z

    .line 9
    invoke-interface {p2}, Lb9/a;->w()Z

    move-result p1

    if-nez p1, :cond_1

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    iput-boolean p1, p0, LY8/j;->h:Z

    return-void
.end method

.method public synthetic constructor <init>(LX8/k;Lb9/a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LY8/j;-><init>(LX8/k;Lb9/a;Z)V

    return-void
.end method

.method static synthetic b(LY8/j;)Lk9/c;
    .locals 0

    .line 1
    invoke-static {p0}, LY8/j;->h(LY8/j;)Lk9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c(LY8/j;)LC9/d0;
    .locals 0

    .line 1
    invoke-static {p0}, LY8/j;->s(LY8/j;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic e(LY8/j;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-static {p0}, LY8/j;->f(LY8/j;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(LY8/j;)Ljava/util/Map;
    .locals 4

    .line 1
    iget-object v0, p0, LY8/j;->b:Lb9/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lb9/a;->e()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lb9/b;

    .line 27
    .line 28
    invoke-interface {v2}, Lb9/b;->getName()Lk9/f;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    sget-object v3, LU8/I;->c:Lk9/f;

    .line 35
    .line 36
    :cond_1
    invoke-direct {p0, v2}, LY8/j;->n(Lb9/b;)Lq9/g;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-static {v3, v2}, Ll8/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const/4 v2, 0x0

    .line 48
    :goto_1
    if-eqz v2, :cond_0

    .line 49
    .line 50
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-static {v1}, Lkotlin/collections/L;->r(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method

.method private final g(Lk9/c;)LL8/e;
    .locals 2

    .line 1
    iget-object v0, p0, LY8/j;->a:LX8/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LX8/k;->d()LL8/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lk9/b;->d:Lk9/b$a;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p0, p0, LY8/j;->a:LX8/k;

    .line 14
    .line 15
    invoke-virtual {p0}, LX8/k;->a()LX8/d;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, LX8/d;->b()Ld9/n;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Ld9/n;->f()Ly9/n;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Ly9/n;->r()LL8/M;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {v0, p1, p0}, LL8/y;->d(LL8/H;Lk9/b;LL8/M;)LL8/e;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method private static final h(LY8/j;)Lk9/c;
    .locals 0

    .line 1
    iget-object p0, p0, LY8/j;->b:Lb9/a;

    .line 2
    .line 3
    invoke-interface {p0}, Lb9/a;->g()Lk9/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lk9/b;->a()Lk9/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method private final n(Lb9/b;)Lq9/g;
    .locals 2

    .line 1
    instance-of v0, p1, Lb9/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object p0, Lq9/i;->a:Lq9/i;

    .line 7
    .line 8
    check-cast p1, Lb9/o;

    .line 9
    .line 10
    invoke-interface {p1}, Lb9/o;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x2

    .line 15
    invoke-static {p0, p1, v1, v0, v1}, Lq9/i;->f(Lq9/i;Ljava/lang/Object;LL8/H;ILjava/lang/Object;)Lq9/g;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    instance-of v0, p1, Lb9/m;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    check-cast p1, Lb9/m;

    .line 25
    .line 26
    invoke-interface {p1}, Lb9/m;->b()Lk9/b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p1}, Lb9/m;->d()Lk9/f;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, v0, p1}, LY8/j;->q(Lk9/b;Lk9/f;)Lq9/g;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_1
    instance-of v0, p1, Lb9/e;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    check-cast p1, Lb9/e;

    .line 44
    .line 45
    invoke-interface {p1}, Lb9/b;->getName()Lk9/f;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    sget-object v0, LU8/I;->c:Lk9/f;

    .line 52
    .line 53
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Lb9/e;->e()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-direct {p0, v0, p1}, LY8/j;->p(Lk9/f;Ljava/util/List;)Lq9/g;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :cond_3
    instance-of v0, p1, Lb9/c;

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    check-cast p1, Lb9/c;

    .line 70
    .line 71
    invoke-interface {p1}, Lb9/c;->a()Lb9/a;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {p0, p1}, LY8/j;->o(Lb9/a;)Lq9/g;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :cond_4
    instance-of v0, p1, Lb9/h;

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    check-cast p1, Lb9/h;

    .line 85
    .line 86
    invoke-interface {p1}, Lb9/h;->c()Lb9/x;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-direct {p0, p1}, LY8/j;->r(Lb9/x;)Lq9/g;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :cond_5
    return-object v1
.end method

.method private final o(Lb9/a;)Lq9/g;
    .locals 7

    .line 1
    new-instance v0, Lq9/a;

    .line 2
    .line 3
    new-instance v1, LY8/j;

    .line 4
    .line 5
    iget-object v2, p0, LY8/j;->a:LX8/k;

    .line 6
    .line 7
    const/4 v5, 0x4

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v3, p1

    .line 11
    invoke-direct/range {v1 .. v6}, LY8/j;-><init>(LX8/k;Lb9/a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq9/a;-><init>(LM8/c;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method private final p(Lk9/f;Ljava/util/List;)Lq9/g;
    .locals 3

    .line 1
    invoke-virtual {p0}, LY8/j;->l()LC9/d0;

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
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {p0}, Ls9/e;->l(LM8/c;)LL8/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v0}, LV8/a;->b(Lk9/f;LL8/e;)LL8/t0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, LL8/s0;->getType()LC9/S;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-nez p1, :cond_2

    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, LY8/j;->a:LX8/k;

    .line 33
    .line 34
    invoke-virtual {p1}, LX8/k;->a()LX8/d;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, LX8/d;->m()LL8/H;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1}, LL8/H;->o()LI8/i;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    sget-object v0, LC9/N0;->e:LC9/N0;

    .line 47
    .line 48
    sget-object v1, LE9/k;->J0:LE9/k;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    new-array v2, v2, [Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v1, v2}, LE9/l;->d(LE9/k;[Ljava/lang/String;)LE9/i;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p1, v0, v1}, LI8/i;->m(LC9/N0;LC9/S;)LC9/d0;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string v0, "getArrayType(...)"

    .line 62
    .line 63
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 67
    .line 68
    const/16 v1, 0xa

    .line 69
    .line 70
    invoke-static {p2, v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;I)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_4

    .line 86
    .line 87
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Lb9/b;

    .line 92
    .line 93
    invoke-direct {p0, v1}, LY8/j;->n(Lb9/b;)Lq9/g;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-nez v1, :cond_3

    .line 98
    .line 99
    new-instance v1, Lq9/u;

    .line 100
    .line 101
    invoke-direct {v1}, Lq9/u;-><init>()V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    sget-object p0, Lq9/i;->a:Lq9/i;

    .line 109
    .line 110
    invoke-virtual {p0, v0, p1}, Lq9/i;->b(Ljava/util/List;LC9/S;)Lq9/b;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0
.end method

.method private final q(Lk9/b;Lk9/f;)Lq9/g;
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance p0, Lq9/k;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lq9/k;-><init>(Lk9/b;Lk9/f;)V

    .line 9
    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method private final r(Lb9/x;)Lq9/g;
    .locals 7

    .line 1
    sget-object v0, Lq9/s;->b:Lq9/s$a;

    .line 2
    .line 3
    iget-object p0, p0, LY8/j;->a:LX8/k;

    .line 4
    .line 5
    invoke-virtual {p0}, LX8/k;->g()LZ8/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, LC9/I0;->b:LC9/I0;

    .line 10
    .line 11
    const/4 v5, 0x7

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-static/range {v1 .. v6}, LZ8/b;->b(LC9/I0;ZZLL8/m0;ILjava/lang/Object;)LZ8/a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0, p1, v1}, LZ8/e;->p(Lb9/x;LZ8/a;)LC9/S;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v0, p0}, Lq9/s$a;->a(LC9/S;)Lq9/g;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private static final s(LY8/j;)LC9/d0;
    .locals 6

    .line 1
    invoke-virtual {p0}, LY8/j;->d()Lk9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    sget-object v0, LE9/k;->K0:LE9/k;

    .line 8
    .line 9
    iget-object p0, p0, LY8/j;->b:Lb9/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    filled-new-array {p0}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {v0, p0}, LE9/l;->d(LE9/k;[Ljava/lang/String;)LE9/i;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object v0, LK8/d;->a:LK8/d;

    .line 25
    .line 26
    iget-object v2, p0, LY8/j;->a:LX8/k;

    .line 27
    .line 28
    invoke-virtual {v2}, LX8/k;->d()LL8/H;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v2}, LL8/H;->o()LI8/i;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v4, 0x4

    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-static/range {v0 .. v5}, LK8/d;->f(LK8/d;Lk9/c;LI8/i;Ljava/lang/Integer;ILjava/lang/Object;)LL8/e;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, LY8/j;->b:Lb9/a;

    .line 46
    .line 47
    invoke-interface {v0}, Lb9/a;->b()Lb9/g;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    iget-object v2, p0, LY8/j;->a:LX8/k;

    .line 54
    .line 55
    invoke-virtual {v2}, LX8/k;->a()LX8/d;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, LX8/d;->n()LX8/n;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v2, v0}, LX8/n;->a(Lb9/g;)LL8/e;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 v0, 0x0

    .line 69
    :goto_0
    if-nez v0, :cond_2

    .line 70
    .line 71
    invoke-direct {p0, v1}, LY8/j;->g(Lk9/c;)LL8/e;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    :cond_2
    invoke-interface {v0}, LL8/e;->s()LC9/d0;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 3

    .line 1
    iget-object v0, p0, LY8/j;->f:LB9/i;

    .line 2
    .line 3
    sget-object v1, LY8/j;->i:[Lkotlin/reflect/k;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LB9/m;->a(LB9/i;Ljava/lang/Object;Lkotlin/reflect/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Map;

    .line 13
    .line 14
    return-object p0
.end method

.method public d()Lk9/c;
    .locals 3

    .line 1
    iget-object v0, p0, LY8/j;->c:LB9/j;

    .line 2
    .line 3
    sget-object v1, LY8/j;->i:[Lkotlin/reflect/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LB9/m;->b(LB9/j;Ljava/lang/Object;Lkotlin/reflect/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lk9/c;

    .line 13
    .line 14
    return-object p0
.end method

.method public bridge synthetic getType()LC9/S;
    .locals 0

    .line 1
    invoke-virtual {p0}, LY8/j;->l()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public i()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LY8/j;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public bridge synthetic j()LL8/h0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LY8/j;->k()La9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public k()La9/a;
    .locals 0

    .line 1
    iget-object p0, p0, LY8/j;->e:La9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()LC9/d0;
    .locals 3

    .line 1
    iget-object v0, p0, LY8/j;->d:LB9/i;

    .line 2
    .line 3
    sget-object v1, LY8/j;->i:[Lkotlin/reflect/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LB9/m;->a(LB9/i;Ljava/lang/Object;Lkotlin/reflect/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LC9/d0;

    .line 13
    .line 14
    return-object p0
.end method

.method public final m()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LY8/j;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Ln9/n;->h:Ln9/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p0, v1, v2, v1}, Ln9/n;->O(Ln9/n;LM8/c;LM8/e;ILjava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
