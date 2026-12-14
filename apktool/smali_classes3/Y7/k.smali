.class public final LY7/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY7/k$b;
    }
.end annotation


# instance fields
.field private final a:LW7/a;

.field private final b:LY7/j$b;

.field private final c:LP9/O;

.field private final d:LR9/g;

.field private final e:LY9/a;

.field private final f:LP9/B0;


# direct methods
.method public constructor <init>(LW7/a;LY7/j$b;LP9/O;)V
    .locals 7

    .line 1
    const-string v0, "updatesLogger"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "stateMachineProcedureContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "scope"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LY7/k;->a:LW7/a;

    .line 20
    .line 21
    iput-object p2, p0, LY7/k;->b:LY7/j$b;

    .line 22
    .line 23
    iput-object p3, p0, LY7/k;->c:LP9/O;

    .line 24
    .line 25
    const/4 p1, 0x6

    .line 26
    const p2, 0x7fffffff

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {p2, v0, v0, p1, v0}, LR9/j;->b(ILR9/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LR9/g;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LY7/k;->d:LR9/g;

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    const/4 p2, 0x1

    .line 38
    invoke-static {p1, p2, v0}, LY9/g;->b(ZILjava/lang/Object;)LY9/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, LY7/k;->e:LY9/a;

    .line 43
    .line 44
    new-instance v4, LY7/k$a;

    .line 45
    .line 46
    invoke-direct {v4, p0, v0}, LY7/k$a;-><init>(LY7/k;Lo8/c;)V

    .line 47
    .line 48
    .line 49
    const/4 v5, 0x3

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    move-object v1, p3

    .line 54
    invoke-static/range {v1 .. v6}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, LY7/k;->f:LP9/B0;

    .line 59
    .line 60
    return-void
.end method

.method public static final synthetic a(LY7/k;LY7/k$b;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LY7/k;->e(LY7/k$b;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LY7/k;)LY9/a;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/k;->e:LY9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LY7/k;)LR9/g;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/k;->d:LR9/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LY7/k;)LY7/j$b;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/k;->b:LY7/j$b;

    .line 2
    .line 3
    return-object p0
.end method

.method private final e(LY7/k$b;Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, LY7/k$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LY7/k$c;

    .line 7
    .line 8
    iget v1, v0, LY7/k$c;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LY7/k$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LY7/k$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LY7/k$c;-><init>(LY7/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LY7/k$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LY7/k$c;->d:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v0, LY7/k$c;->a:Ljava/lang/Object;

    .line 54
    .line 55
    move-object p1, p0

    .line 56
    check-cast p1, LY7/k$b;

    .line 57
    .line 58
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p2, p0, LY7/k;->a:LW7/a;

    .line 66
    .line 67
    invoke-virtual {p1}, LY7/k$b;->b()LY7/j;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v2}, LY7/j;->a()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {p2, v2}, LW7/a;->a(Ljava/lang/String;)LF6/e;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1}, LY7/k$b;->b()LY7/j;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    new-instance v5, LY7/k$d;

    .line 84
    .line 85
    invoke-direct {v5, p2, p1, p0}, LY7/k$d;-><init>(LF6/e;LY7/k$b;LY7/k;)V

    .line 86
    .line 87
    .line 88
    iput-object p1, v0, LY7/k$c;->a:Ljava/lang/Object;

    .line 89
    .line 90
    iput v4, v0, LY7/k$c;->d:I

    .line 91
    .line 92
    invoke-virtual {v2, v5, v0}, LY7/j;->b(LY7/j$a;Lo8/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-ne p0, v1, :cond_4

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    :goto_1
    invoke-virtual {p1}, LY7/k$b;->a()LP9/x;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const/4 p1, 0x0

    .line 104
    iput-object p1, v0, LY7/k$c;->a:Ljava/lang/Object;

    .line 105
    .line 106
    iput v3, v0, LY7/k$c;->d:I

    .line 107
    .line 108
    invoke-interface {p0, v0}, LP9/W;->await(Lo8/c;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-ne p0, v1, :cond_5

    .line 113
    .line 114
    :goto_2
    return-object v1

    .line 115
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0
.end method


# virtual methods
.method public final f(LY7/j;)V
    .locals 7

    .line 1
    const-string v0, "stateMachineProcedure"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LY7/k;->c:LP9/O;

    .line 7
    .line 8
    new-instance v4, LY7/k$e;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-direct {v4, p0, p1, v0}, LY7/k$e;-><init>(LY7/k;LY7/j;Lo8/c;)V

    .line 12
    .line 13
    .line 14
    const/4 v5, 0x3

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static/range {v1 .. v6}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 19
    .line 20
    .line 21
    return-void
.end method
