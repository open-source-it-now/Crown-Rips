.class public final LK8/k;
.super LI8/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK8/k$a;,
        LK8/k$b;,
        LK8/k$c;
    }
.end annotation


# static fields
.field static final synthetic k:[Lkotlin/reflect/k;


# instance fields
.field private final h:LK8/k$a;

.field private i:Lkotlin/jvm/functions/Function0;

.field private final j:LB9/i;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LK8/k;

    .line 4
    .line 5
    const-string v2, "customizer"

    .line 6
    .line 7
    const-string v3, "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"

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
    sput-object v1, LK8/k;->k:[Lkotlin/reflect/k;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(LB9/n;LK8/k$a;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kind"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, LI8/i;-><init>(LB9/n;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LK8/k;->h:LK8/k$a;

    .line 15
    .line 16
    new-instance v0, LK8/h;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, LK8/h;-><init>(LK8/k;LB9/n;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0}, LB9/n;->d(Lkotlin/jvm/functions/Function0;)LB9/i;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LK8/k;->j:LB9/i;

    .line 26
    .line 27
    sget-object p1, LK8/k$c;->a:[I

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    aget p1, p1, p2

    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    if-eq p1, p2, :cond_2

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    if-eq p1, v0, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    if-ne p1, v0, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0, p2}, LI8/i;->f(Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    new-instance p0, Ll8/k;

    .line 49
    .line 50
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_1
    const/4 p1, 0x0

    .line 55
    invoke-virtual {p0, p1}, LI8/i;->f(Z)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method static synthetic G0(LK8/k;LB9/n;)LK8/u;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LK8/k;->J0(LK8/k;LB9/n;)LK8/u;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic H0(LL8/H;Z)LK8/k$b;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LK8/k;->O0(LL8/H;Z)LK8/k$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic I0(LK8/k;)LK8/k$b;
    .locals 0

    .line 1
    invoke-static {p0}, LK8/k;->K0(LK8/k;)LK8/k$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final J0(LK8/k;LB9/n;)LK8/u;
    .locals 3

    .line 1
    new-instance v0, LK8/u;

    .line 2
    .line 3
    invoke-virtual {p0}, LI8/i;->s()LO8/F;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "getBuiltInsModule(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v2, LK8/j;

    .line 13
    .line 14
    invoke-direct {v2, p0}, LK8/j;-><init>(LK8/k;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1, p1, v2}, LK8/u;-><init>(LL8/H;LB9/n;Lkotlin/jvm/functions/Function0;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method private static final K0(LK8/k;)LK8/k$b;
    .locals 2

    .line 1
    iget-object v0, p0, LK8/k;->i:Lkotlin/jvm/functions/Function0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LK8/k$b;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, LK8/k;->i:Lkotlin/jvm/functions/Function0;

    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 16
    .line 17
    const-string v0, "JvmBuiltins instance has not been initialized properly"

    .line 18
    .line 19
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    throw p0
.end method

.method private static final O0(LL8/H;Z)LK8/k$b;
    .locals 1

    .line 1
    new-instance v0, LK8/k$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LK8/k$b;-><init>(LL8/H;Z)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method protected L0()Ljava/util/List;
    .locals 8

    .line 1
    invoke-super {p0}, LI8/i;->w()Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getClassDescriptorFactories(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, LK8/g;

    .line 11
    .line 12
    invoke-virtual {p0}, LI8/i;->V()LB9/n;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const-string v1, "getStorageManager(...)"

    .line 17
    .line 18
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LI8/i;->s()LO8/F;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    const-string p0, "getBuiltInsModule(...)"

    .line 26
    .line 27
    invoke-static {v4, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x4

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-direct/range {v2 .. v7}, LK8/g;-><init>(LB9/n;LL8/H;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->B0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public final M0()LK8/u;
    .locals 3

    .line 1
    iget-object v0, p0, LK8/k;->j:LB9/i;

    .line 2
    .line 3
    sget-object v1, LK8/k;->k:[Lkotlin/reflect/k;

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
    check-cast p0, LK8/u;

    .line 13
    .line 14
    return-object p0
.end method

.method protected N()LN8/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, LK8/k;->M0()LK8/u;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final N0(LL8/H;Z)V
    .locals 1

    .line 1
    const-string v0, "moduleDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LK8/i;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LK8/i;-><init>(LL8/H;Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, LK8/k;->P0(Lkotlin/jvm/functions/Function0;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final P0(Lkotlin/jvm/functions/Function0;)V
    .locals 1

    .line 1
    const-string v0, "computation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LK8/k;->i:Lkotlin/jvm/functions/Function0;

    .line 7
    .line 8
    return-void
.end method

.method protected g()LN8/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LK8/k;->M0()LK8/u;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic w()Ljava/lang/Iterable;
    .locals 0

    .line 1
    invoke-virtual {p0}, LK8/k;->L0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
