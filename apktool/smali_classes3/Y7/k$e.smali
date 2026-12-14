.class final LY7/k$e;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY7/k;->f(LY7/j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field final synthetic e:LY7/k;

.field final synthetic f:LY7/j;


# direct methods
.method constructor <init>(LY7/k;LY7/j;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/k$e;->e:LY7/k;

    .line 2
    .line 3
    iput-object p2, p0, LY7/k$e;->f:LY7/j;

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
    .locals 1

    .line 1
    new-instance p1, LY7/k$e;

    .line 2
    .line 3
    iget-object v0, p0, LY7/k$e;->e:LY7/k;

    .line 4
    .line 5
    iget-object p0, p0, LY7/k$e;->f:LY7/j;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LY7/k$e;-><init>(LY7/k;LY7/j;Lo8/c;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LY7/k$e;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LY7/k$e;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LY7/k$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LY7/k$e;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LY7/k$e;->d:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, LY7/k$e;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, LY9/a;

    .line 19
    .line 20
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_2

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_3

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    iget-object v1, p0, LY7/k$e;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, LY7/j;

    .line 37
    .line 38
    iget-object v5, p0, LY7/k$e;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v5, LY7/k;

    .line 41
    .line 42
    iget-object v6, p0, LY7/k$e;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v6, LY9/a;

    .line 45
    .line 46
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object p1, v6

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LY7/k$e;->e:LY7/k;

    .line 55
    .line 56
    invoke-static {p1}, LY7/k;->b(LY7/k;)LY9/a;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object v5, p0, LY7/k$e;->e:LY7/k;

    .line 61
    .line 62
    iget-object v1, p0, LY7/k$e;->f:LY7/j;

    .line 63
    .line 64
    iput-object p1, p0, LY7/k$e;->a:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object v5, p0, LY7/k$e;->b:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object v1, p0, LY7/k$e;->c:Ljava/lang/Object;

    .line 69
    .line 70
    iput v3, p0, LY7/k$e;->d:I

    .line 71
    .line 72
    invoke-interface {p1, v4, p0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    if-ne v6, v0, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    :goto_0
    :try_start_1
    invoke-static {v4, v3, v4}, LP9/z;->b(LP9/B0;ILjava/lang/Object;)LP9/x;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-static {v5}, LY7/k;->c(LY7/k;)LR9/g;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    new-instance v6, LY7/k$b;

    .line 88
    .line 89
    invoke-direct {v6, v1, v3}, LY7/k$b;-><init>(LY7/j;LP9/x;)V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, LY7/k$e;->a:Ljava/lang/Object;

    .line 93
    .line 94
    iput-object v4, p0, LY7/k$e;->b:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v4, p0, LY7/k$e;->c:Ljava/lang/Object;

    .line 97
    .line 98
    iput v2, p0, LY7/k$e;->d:I

    .line 99
    .line 100
    invoke-interface {v5, v6, p0}, LR9/v;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 104
    if-ne p0, v0, :cond_4

    .line 105
    .line 106
    :goto_1
    return-object v0

    .line 107
    :cond_4
    move-object p0, p1

    .line 108
    :goto_2
    :try_start_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 109
    .line 110
    invoke-interface {p0, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :catchall_1
    move-exception p0

    .line 117
    move-object v7, p1

    .line 118
    move-object p1, p0

    .line 119
    move-object p0, v7

    .line 120
    :goto_3
    invoke-interface {p0, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    throw p1
.end method
