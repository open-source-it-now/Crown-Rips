.class final Lq0/r$a$a;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq0/r$a;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lq0/q;

.field final synthetic d:LP9/n;

.field final synthetic e:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(Lq0/q;LP9/n;Lkotlin/jvm/functions/Function2;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/r$a$a;->c:Lq0/q;

    .line 2
    .line 3
    iput-object p2, p0, Lq0/r$a$a;->d:LP9/n;

    .line 4
    .line 5
    iput-object p3, p0, Lq0/r$a$a;->e:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 3

    .line 1
    new-instance v0, Lq0/r$a$a;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/r$a$a;->c:Lq0/q;

    .line 4
    .line 5
    iget-object v2, p0, Lq0/r$a$a;->d:LP9/n;

    .line 6
    .line 7
    iget-object p0, p0, Lq0/r$a$a;->e:Lkotlin/jvm/functions/Function2;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0, p2}, Lq0/r$a$a;-><init>(Lq0/q;LP9/n;Lkotlin/jvm/functions/Function2;Lo8/c;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lq0/r$a$a;->b:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lq0/r$a$a;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lq0/r$a$a;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lq0/r$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lq0/r$a$a;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lq0/r$a$a;->a:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lq0/r$a$a;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lo8/c;

    .line 15
    .line 16
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lq0/r$a$a;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LP9/O;

    .line 34
    .line 35
    invoke-interface {p1}, LP9/O;->j()Lkotlin/coroutines/CoroutineContext;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    sget-object v1, Lkotlin/coroutines/d;->m:Lkotlin/coroutines/d$b;

    .line 40
    .line 41
    invoke-interface {p1, v1}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    check-cast p1, Lkotlin/coroutines/d;

    .line 49
    .line 50
    iget-object v1, p0, Lq0/r$a$a;->c:Lq0/q;

    .line 51
    .line 52
    invoke-static {v1, p1}, Lq0/r;->a(Lq0/q;Lkotlin/coroutines/d;)Lkotlin/coroutines/CoroutineContext;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v1, p0, Lq0/r$a$a;->d:LP9/n;

    .line 57
    .line 58
    sget-object v3, Ll8/m;->b:Ll8/m$a;

    .line 59
    .line 60
    iget-object v3, p0, Lq0/r$a$a;->e:Lkotlin/jvm/functions/Function2;

    .line 61
    .line 62
    iput-object v1, p0, Lq0/r$a$a;->b:Ljava/lang/Object;

    .line 63
    .line 64
    iput v2, p0, Lq0/r$a$a;->a:I

    .line 65
    .line 66
    invoke-static {p1, v3, p0}, LP9/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_2

    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_2
    move-object p0, v1

    .line 74
    :goto_0
    invoke-static {p1}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-interface {p0, p1}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
