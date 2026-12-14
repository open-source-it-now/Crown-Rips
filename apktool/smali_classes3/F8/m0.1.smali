.class public final LF8/m0;
.super LF8/E0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/reflect/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF8/m0$a;
    }
.end annotation


# instance fields
.field private final w:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LF8/d0;LL8/Z;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2}, LF8/E0;-><init>(LF8/d0;LL8/Z;)V

    .line 4
    sget-object p1, Ll8/j;->b:Ll8/j;

    new-instance p2, LF8/l0;

    invoke-direct {p2, p0}, LF8/l0;-><init>(LF8/m0;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LF8/m0;->w:Lkotlin/Lazy;

    return-void
.end method

.method public constructor <init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LF8/E0;-><init>(LF8/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    sget-object p1, Ll8/j;->b:Ll8/j;

    new-instance p2, LF8/l0;

    invoke-direct {p2, p0}, LF8/l0;-><init>(LF8/m0;)V

    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LF8/m0;->w:Lkotlin/Lazy;

    return-void
.end method

.method private static final p0(LF8/m0;)LF8/m0$a;
    .locals 1

    .line 1
    new-instance v0, LF8/m0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LF8/m0$a;-><init>(LF8/m0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method static synthetic q0(LF8/m0;)LF8/m0$a;
    .locals 0

    .line 1
    invoke-static {p0}, LF8/m0;->p0(LF8/m0;)LF8/m0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public bridge synthetic g()Lkotlin/reflect/h$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/m0;->r0()LF8/m0$a;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic g()Lkotlin/reflect/i$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, LF8/m0;->r0()LF8/m0$a;

    move-result-object p0

    return-object p0
.end method

.method public r0()LF8/m0$a;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/m0;->w:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF8/m0$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public s0(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/m0;->r0()LF8/m0$a;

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
    return-void
.end method
