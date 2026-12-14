.class public final LX6/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LX6/c;
.implements LW6/a;


# instance fields
.field private final a:LX6/k;

.field private final b:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final c:LW6/d;


# direct methods
.method public constructor <init>(Lj7/b;)V
    .locals 6

    .line 1
    const-string v0, "currentActivityProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, LX6/k;

    .line 10
    .line 11
    invoke-direct {v0, p1}, LX6/k;-><init>(Lj7/b;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LX6/a;->a:LX6/k;

    .line 15
    .line 16
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LX6/a;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    new-instance p1, LW6/d;

    .line 24
    .line 25
    invoke-direct {p1}, LW6/d;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LX6/a;->c:LW6/d;

    .line 29
    .line 30
    sget-object v0, LP9/v0;->a:LP9/v0;

    .line 31
    .line 32
    new-instance v3, LX6/a$a;

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-direct {v3, p0, p1}, LX6/a$a;-><init>(LX6/a;Lo8/c;)V

    .line 36
    .line 37
    .line 38
    const/4 v4, 0x3

    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v1, 0x0

    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-static/range {v0 .. v5}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static final synthetic d(LX6/a;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .line 1
    iget-object p0, p0, LX6/a;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LX6/a;)LX6/k;
    .locals 0

    .line 1
    iget-object p0, p0, LX6/a;->a:LX6/k;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(LW6/e;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LX6/a;->c:LW6/d;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LW6/d;->a(LW6/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b(LW6/e;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LX6/a;->c:LW6/d;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LW6/d;->b(LW6/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public c(LX6/d;LX6/e;Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v1, LP9/p;

    .line 2
    .line 3
    invoke-static {p3}, Lp8/b;->c(Lo8/c;)Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, v0, v2}, LP9/p;-><init>(Lo8/c;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, LP9/p;->E()V

    .line 12
    .line 13
    .line 14
    new-instance v0, LX6/a$b;

    .line 15
    .line 16
    move-object v3, p0

    .line 17
    move-object v2, p0

    .line 18
    move-object v4, p1

    .line 19
    move-object v5, p2

    .line 20
    invoke-direct/range {v0 .. v5}, LX6/a$b;-><init>(LP9/n;LW6/a;LX6/a;LX6/d;LX6/e;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v2, v0}, LW6/a;->a(LW6/e;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, LX6/a$c;

    .line 27
    .line 28
    invoke-direct {p0, v2, v0}, LX6/a$c;-><init>(LW6/a;LX6/a$b;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v1, p0}, LP9/n;->f(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, LP9/p;->y()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p0, p1, :cond_0

    .line 43
    .line 44
    invoke-static {p3}, Lkotlin/coroutines/jvm/internal/h;->c(Lo8/c;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-object p0
.end method

.method public final f(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    iget-object p0, p0, LX6/a;->a:LX6/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX6/k;->g(IILandroid/content/Intent;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Landroidx/appcompat/app/c;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LX6/a;->a:LX6/k;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LX6/k;->m(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final h(Landroidx/appcompat/app/c;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LX6/a;->c:LW6/d;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LW6/d;->f(Landroidx/appcompat/app/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
