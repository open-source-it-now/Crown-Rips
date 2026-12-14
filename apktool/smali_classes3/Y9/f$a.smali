.class final LY9/f$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LP9/n;
.implements LP9/g1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY9/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field public final a:LP9/p;

.field public final b:Ljava/lang/Object;

.field final synthetic c:LY9/f;


# direct methods
.method public constructor <init>(LY9/f;LP9/p;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY9/f$a;->c:LY9/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LY9/f$a;->a:LP9/p;

    .line 7
    .line 8
    iput-object p3, p0, LY9/f$a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(LY9/f;LY9/f$a;Ljava/lang/Throwable;Lkotlin/Unit;Lkotlin/coroutines/CoroutineContext;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LY9/f$a;->m(LY9/f;LY9/f$a;Ljava/lang/Throwable;Lkotlin/Unit;Lkotlin/coroutines/CoroutineContext;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(LY9/f;LY9/f$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LY9/f$a;->h(LY9/f;LY9/f$a;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(LY9/f;LY9/f$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    iget-object p1, p1, LY9/f$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY9/f;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final m(LY9/f;LY9/f$a;Ljava/lang/Throwable;Lkotlin/Unit;Lkotlin/coroutines/CoroutineContext;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {}, LY9/f;->x()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object p3, p1, LY9/f$a;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {p2, p0, p3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, LY9/f$a;->b:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LY9/f;->c(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method


# virtual methods
.method public b(LU9/B;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LP9/p;->b(LU9/B;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public cancel(Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP9/p;->cancel(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public bridge synthetic d(Ljava/lang/Object;Lx8/n;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LY9/f$a;->g(Lkotlin/Unit;Lx8/n;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic e(LP9/K;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lkotlin/Unit;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LY9/f$a;->j(LP9/K;Lkotlin/Unit;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP9/p;->f(Lkotlin/jvm/functions/Function1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g(Lkotlin/Unit;Lx8/n;)V
    .locals 2

    .line 1
    invoke-static {}, LY9/f;->x()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, LY9/f$a;->c:LY9/f;

    .line 6
    .line 7
    iget-object v1, p0, LY9/f$a;->b:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, LY9/f$a;->a:LP9/p;

    .line 13
    .line 14
    iget-object v0, p0, LY9/f$a;->c:LY9/f;

    .line 15
    .line 16
    new-instance v1, LY9/e;

    .line 17
    .line 18
    invoke-direct {v1, v0, p0}, LY9/e;-><init>(LY9/f;LY9/f$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1, v1}, LP9/p;->O(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public getContext()Lkotlin/coroutines/CoroutineContext;
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LP9/p;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public i(Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP9/p;->i(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public isActive()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LP9/p;->isActive()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isCancelled()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LP9/p;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isCompleted()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LP9/p;->isCompleted()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public j(LP9/K;Lkotlin/Unit;)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LP9/p;->e(LP9/K;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k(Lkotlin/Unit;Ljava/lang/Object;Lx8/n;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p3, p0, LY9/f$a;->c:LY9/f;

    .line 2
    .line 3
    iget-object v0, p0, LY9/f$a;->a:LP9/p;

    .line 4
    .line 5
    new-instance v1, LY9/d;

    .line 6
    .line 7
    invoke-direct {v1, p3, p0}, LY9/d;-><init>(LY9/f;LY9/f$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1, p2, v1}, LP9/p;->l(Ljava/lang/Object;Ljava/lang/Object;Lx8/n;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, LY9/f;->x()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-object p3, p0, LY9/f$a;->c:LY9/f;

    .line 21
    .line 22
    iget-object p0, p0, LY9/f$a;->b:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {p2, p3, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;Lx8/n;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LY9/f$a;->k(Lkotlin/Unit;Ljava/lang/Object;Lx8/n;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public r(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP9/p;->r(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f$a;->a:LP9/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP9/p;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
