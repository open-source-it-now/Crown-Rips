.class public final LK8/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LN8/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK8/g$a;
    }
.end annotation


# static fields
.field public static final d:LK8/g$a;

.field static final synthetic e:[Lkotlin/reflect/k;

.field private static final f:Lk9/c;

.field private static final g:Lk9/f;

.field private static final h:Lk9/b;


# instance fields
.field private final a:LL8/H;

.field private final b:Lkotlin/jvm/functions/Function1;

.field private final c:LB9/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LK8/g;

    .line 4
    .line 5
    const-string v2, "cloneable"

    .line 6
    .line 7
    const-string v3, "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"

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
    sput-object v1, LK8/g;->e:[Lkotlin/reflect/k;

    .line 23
    .line 24
    new-instance v0, LK8/g$a;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, v1}, LK8/g$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LK8/g;->d:LK8/g$a;

    .line 31
    .line 32
    sget-object v0, LI8/o;->A:Lk9/c;

    .line 33
    .line 34
    sput-object v0, LK8/g;->f:Lk9/c;

    .line 35
    .line 36
    sget-object v0, LI8/o$a;->d:Lk9/d;

    .line 37
    .line 38
    invoke-virtual {v0}, Lk9/d;->j()Lk9/f;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sput-object v1, LK8/g;->g:Lk9/f;

    .line 43
    .line 44
    sget-object v1, Lk9/b;->d:Lk9/b$a;

    .line 45
    .line 46
    invoke-virtual {v0}, Lk9/d;->m()Lk9/c;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v1, v0}, Lk9/b$a;->c(Lk9/c;)Lk9/b;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, LK8/g;->h:Lk9/b;

    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(LB9/n;LL8/H;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleDescriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "computeContainingDeclaration"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LK8/g;->a:LL8/H;

    .line 3
    iput-object p3, p0, LK8/g;->b:Lkotlin/jvm/functions/Function1;

    .line 4
    new-instance p2, LK8/e;

    invoke-direct {p2, p0, p1}, LK8/e;-><init>(LK8/g;LB9/n;)V

    invoke-interface {p1, p2}, LB9/n;->d(Lkotlin/jvm/functions/Function0;)LB9/i;

    move-result-object p1

    iput-object p1, p0, LK8/g;->c:LB9/i;

    return-void
.end method

.method public synthetic constructor <init>(LB9/n;LL8/H;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    sget-object p3, LK8/f;->a:LK8/f;

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LK8/g;-><init>(LB9/n;LL8/H;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private static final d(LL8/H;)LI8/c;
    .locals 3

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LK8/g;->f:Lk9/c;

    .line 7
    .line 8
    invoke-interface {p0, v0}, LL8/H;->Z(Lk9/c;)LL8/V;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, LL8/V;->I()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    instance-of v2, v1, LI8/c;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, LI8/c;

    .line 48
    .line 49
    return-object p0
.end method

.method public static final synthetic e()Lk9/b;
    .locals 1

    .line 1
    sget-object v0, LK8/g;->h:Lk9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic f(LK8/g;LB9/n;)LO8/k;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LK8/g;->h(LK8/g;LB9/n;)LO8/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic g(LL8/H;)LI8/c;
    .locals 0

    .line 1
    invoke-static {p0}, LK8/g;->d(LL8/H;)LI8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(LK8/g;LB9/n;)LO8/k;
    .locals 9

    .line 1
    new-instance v0, LO8/k;

    .line 2
    .line 3
    iget-object v1, p0, LK8/g;->b:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iget-object v2, p0, LK8/g;->a:LL8/H;

    .line 6
    .line 7
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LL8/m;

    .line 12
    .line 13
    sget-object v2, LK8/g;->g:Lk9/f;

    .line 14
    .line 15
    sget-object v3, LL8/E;->e:LL8/E;

    .line 16
    .line 17
    sget-object v4, LL8/f;->c:LL8/f;

    .line 18
    .line 19
    iget-object p0, p0, LK8/g;->a:LL8/H;

    .line 20
    .line 21
    invoke-interface {p0}, LL8/H;->o()LI8/i;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, LI8/i;->i()LC9/d0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    sget-object v6, LL8/h0;->a:LL8/h0;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    move-object v8, p1

    .line 37
    invoke-direct/range {v0 .. v8}, LO8/k;-><init>(LL8/m;Lk9/f;LL8/E;LL8/f;Ljava/util/Collection;LL8/h0;ZLB9/n;)V

    .line 38
    .line 39
    .line 40
    new-instance p0, LK8/a;

    .line 41
    .line 42
    invoke-direct {p0, v8, v0}, LK8/a;-><init>(LB9/n;LL8/e;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lkotlin/collections/V;->e()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, p0, p1, v1}, LO8/k;->I0(Lv9/k;Ljava/util/Set;LL8/d;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method private final i()LO8/k;
    .locals 3

    .line 1
    iget-object v0, p0, LK8/g;->c:LB9/i;

    .line 2
    .line 3
    sget-object v1, LK8/g;->e:[Lkotlin/reflect/k;

    .line 4
    .line 5
    const/4 v2, 0x0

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
    check-cast p0, LO8/k;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public a(Lk9/c;Lk9/f;)Z
    .locals 0

    .line 1
    const-string p0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "name"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, LK8/g;->g:Lk9/f;

    .line 12
    .line 13
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    sget-object p0, LK8/g;->f:Lk9/c;

    .line 20
    .line 21
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public b(Lk9/b;)LL8/e;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LK8/g;->h:Lk9/b;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, LK8/g;->i()LO8/k;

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

.method public c(Lk9/c;)Ljava/util/Collection;
    .locals 1

    .line 1
    const-string v0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LK8/g;->f:Lk9/c;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, LK8/g;->i()LO8/k;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lkotlin/collections/V;->d(Ljava/lang/Object;)Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-static {}, Lkotlin/collections/V;->e()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method
