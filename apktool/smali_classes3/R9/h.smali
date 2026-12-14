.class public abstract LR9/h;
.super LP9/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LR9/g;


# instance fields
.field private final d:LR9/g;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/CoroutineContext;LR9/g;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3, p4}, LP9/a;-><init>(Lkotlin/coroutines/CoroutineContext;ZZ)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LR9/h;->d:LR9/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public E(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, p1, v0, v1, v0}, LP9/H0;->B0(LP9/H0;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/concurrent/CancellationException;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LR9/h;->d:LR9/g;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LR9/u;->cancel(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LP9/H0;->C(Ljava/lang/Throwable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method protected final M0()LR9/g;
    .locals 0

    .line 1
    iget-object p0, p0, LR9/h;->d:LR9/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LR9/h;->d:LR9/g;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LR9/v;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LR9/h;->d:LR9/g;

    .line 2
    .line 3
    invoke-interface {p0}, LR9/u;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public c(Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LR9/h;->d:LR9/g;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LR9/v;->c(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final cancel(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LP9/H0;->isCancelled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    new-instance p1, LP9/C0;

    .line 11
    .line 12
    invoke-static {p0}, LP9/H0;->n(LP9/H0;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p1, v0, v1, p0}, LP9/C0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;LP9/B0;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0, p1}, LR9/h;->E(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public iterator()LR9/i;
    .locals 0

    .line 1
    iget-object p0, p0, LR9/h;->d:LR9/g;

    .line 2
    .line 3
    invoke-interface {p0}, LR9/u;->iterator()LR9/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public k(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LR9/h;->d:LR9/g;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LR9/u;->k(Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public m(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LR9/h;->d:LR9/g;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LR9/v;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
