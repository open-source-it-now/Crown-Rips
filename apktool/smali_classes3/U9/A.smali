.class public LU9/A;
.super LP9/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/coroutines/jvm/internal/e;


# instance fields
.field public final d:Lo8/c;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/CoroutineContext;Lo8/c;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0, v0}, LP9/a;-><init>(Lkotlin/coroutines/CoroutineContext;ZZ)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LU9/A;->d:Lo8/c;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method protected I0(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU9/A;->d:Lo8/c;

    .line 2
    .line 3
    invoke-static {p1, p0}, LP9/E;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public M0()V
    .locals 0

    .line 1
    return-void
.end method

.method protected final d0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final getCallerFrame()Lkotlin/coroutines/jvm/internal/e;
    .locals 1

    .line 1
    iget-object p0, p0, LU9/A;->d:Lo8/c;

    .line 2
    .line 3
    instance-of v0, p0, Lkotlin/coroutines/jvm/internal/e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lkotlin/coroutines/jvm/internal/e;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method protected x(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LU9/A;->d:Lo8/c;

    .line 2
    .line 3
    invoke-static {v0}, Lp8/b;->c(Lo8/c;)Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, LU9/A;->d:Lo8/c;

    .line 8
    .line 9
    invoke-static {p1, p0}, LP9/E;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {v0, p0}, LU9/j;->b(Lo8/c;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
