.class public LF8/H0;
.super LF8/K0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/reflect/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF8/H0$a;
    }
.end annotation


# instance fields
.field private final u:Lkotlin/Lazy;

.field private final v:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LF8/d0;LL8/Z;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0, p1, p2}, LF8/K0;-><init>(LF8/d0;LL8/Z;)V

    .line 6
    sget-object p1, Ll8/j;->b:Ll8/j;

    new-instance p2, LF8/F0;

    invoke-direct {p2, p0}, LF8/F0;-><init>(LF8/H0;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LF8/H0;->u:Lkotlin/Lazy;

    .line 7
    new-instance p2, LF8/G0;

    invoke-direct {p2, p0}, LF8/G0;-><init>(LF8/H0;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LF8/H0;->v:Lkotlin/Lazy;

    return-void
.end method

.method public constructor <init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lkotlin/jvm/internal/d;->NO_RECEIVER:Ljava/lang/Object;

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, LF8/K0;-><init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 3
    sget-object p1, Ll8/j;->b:Ll8/j;

    new-instance p2, LF8/F0;

    invoke-direct {p2, p0}, LF8/F0;-><init>(LF8/H0;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LF8/H0;->u:Lkotlin/Lazy;

    .line 4
    new-instance p2, LF8/G0;

    invoke-direct {p2, p0}, LF8/G0;-><init>(LF8/H0;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LF8/H0;->v:Lkotlin/Lazy;

    return-void
.end method

.method private static final k0(LF8/H0;)LF8/H0$a;
    .locals 1

    .line 1
    new-instance v0, LF8/H0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LF8/H0$a;-><init>(LF8/H0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method static synthetic l0(LF8/H0;)LF8/H0$a;
    .locals 0

    .line 1
    invoke-static {p0}, LF8/H0;->k0(LF8/H0;)LF8/H0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic m0(LF8/H0;)Ljava/lang/reflect/Member;
    .locals 0

    .line 1
    invoke-static {p0}, LF8/H0;->n0(LF8/H0;)Ljava/lang/reflect/Member;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n0(LF8/H0;)Ljava/lang/reflect/Member;
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/K0;->d0()Ljava/lang/reflect/Member;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public bridge synthetic getGetter()Lkotlin/reflect/k$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/H0;->o0()LF8/H0$a;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getGetter()Lkotlin/reflect/n$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, LF8/H0;->o0()LF8/H0$a;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic h0()LF8/K0$c;
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/H0;->o0()LF8/H0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LF8/H0;->s(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public o0()LF8/H0$a;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/H0;->u:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF8/H0$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public s(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/H0;->o0()LF8/H0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LF8/A;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
