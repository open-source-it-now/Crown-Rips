.class final Lq0/r$b;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq0/r;->d(Lq0/q;Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Lq0/q;

.field final synthetic d:Lkotlin/jvm/functions/Function1;


# direct methods
.method constructor <init>(Lq0/q;Lkotlin/jvm/functions/Function1;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/r$b;->c:Lq0/q;

    .line 2
    .line 3
    iput-object p2, p0, Lq0/r$b;->d:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 2

    .line 1
    new-instance v0, Lq0/r$b;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/r$b;->c:Lq0/q;

    .line 4
    .line 5
    iget-object p0, p0, Lq0/r$b;->d:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lq0/r$b;-><init>(Lq0/q;Lkotlin/jvm/functions/Function1;Lo8/c;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lq0/r$b;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lq0/r$b;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lq0/r$b;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lq0/r$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lq0/r$b;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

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
    iget v1, p0, Lq0/r$b;->a:I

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
    iget-object v0, p0, Lq0/r$b;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lq0/y;

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lq0/r$b;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LP9/O;

    .line 36
    .line 37
    invoke-interface {p1}, LP9/O;->j()Lkotlin/coroutines/CoroutineContext;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    sget-object v1, Lq0/y;->c:Lq0/y$a;

    .line 42
    .line 43
    invoke-interface {p1, v1}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    check-cast p1, Lq0/y;

    .line 51
    .line 52
    invoke-virtual {p1}, Lq0/y;->a()V

    .line 53
    .line 54
    .line 55
    :try_start_1
    iget-object v1, p0, Lq0/r$b;->c:Lq0/q;

    .line 56
    .line 57
    invoke-virtual {v1}, Lq0/q;->e()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 58
    .line 59
    .line 60
    :try_start_2
    iget-object v1, p0, Lq0/r$b;->d:Lkotlin/jvm/functions/Function1;

    .line 61
    .line 62
    iput-object p1, p0, Lq0/r$b;->b:Ljava/lang/Object;

    .line 63
    .line 64
    iput v2, p0, Lq0/r$b;->a:I

    .line 65
    .line 66
    invoke-interface {v1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 70
    if-ne v1, v0, :cond_2

    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_2
    move-object v0, p1

    .line 74
    move-object p1, v1

    .line 75
    :goto_0
    :try_start_3
    iget-object v1, p0, Lq0/r$b;->c:Lq0/q;

    .line 76
    .line 77
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 78
    .line 79
    .line 80
    :try_start_4
    iget-object p0, p0, Lq0/r$b;->c:Lq0/q;

    .line 81
    .line 82
    invoke-virtual {p0}, Lq0/q;->i()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Lq0/y;->c()V

    .line 86
    .line 87
    .line 88
    return-object p1

    .line 89
    :catchall_1
    move-exception p0

    .line 90
    move-object p1, v0

    .line 91
    goto :goto_2

    .line 92
    :catchall_2
    move-exception v0

    .line 93
    move-object v3, v0

    .line 94
    move-object v0, p1

    .line 95
    move-object p1, v3

    .line 96
    :goto_1
    :try_start_5
    iget-object p0, p0, Lq0/r$b;->c:Lq0/q;

    .line 97
    .line 98
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 99
    .line 100
    .line 101
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 102
    :catchall_3
    move-exception p0

    .line 103
    :goto_2
    invoke-virtual {p1}, Lq0/y;->c()V

    .line 104
    .line 105
    .line 106
    throw p0
.end method
