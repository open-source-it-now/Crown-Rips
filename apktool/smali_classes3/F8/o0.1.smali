.class public final LF8/o0;
.super LF8/H0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/reflect/n;
.implements Lkotlin/reflect/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF8/o0$a;
    }
.end annotation


# instance fields
.field private final w:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(LF8/d0;LL8/Z;)V
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "descriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, LF8/H0;-><init>(LF8/d0;LL8/Z;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Ll8/j;->b:Ll8/j;

    .line 15
    .line 16
    new-instance p2, LF8/n0;

    .line 17
    .line 18
    invoke-direct {p2, p0}, LF8/n0;-><init>(LF8/o0;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p2}, Ll8/g;->b(Ll8/j;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LF8/o0;->w:Lkotlin/Lazy;

    .line 26
    .line 27
    return-void
.end method

.method private static final p0(LF8/o0;)LF8/o0$a;
    .locals 1

    .line 1
    new-instance v0, LF8/o0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LF8/o0$a;-><init>(LF8/o0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method static synthetic q0(LF8/o0;)LF8/o0$a;
    .locals 0

    .line 1
    invoke-static {p0}, LF8/o0;->p0(LF8/o0;)LF8/o0$a;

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
    invoke-virtual {p0}, LF8/o0;->r0()LF8/o0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public r0()LF8/o0$a;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/o0;->w:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF8/o0$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public s0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/o0;->r0()LF8/o0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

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
