.class final LU/k$p;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU/k;->y(ZLo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Lkotlin/jvm/internal/E;

.field final synthetic d:LU/k;

.field final synthetic e:Lkotlin/jvm/internal/C;


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/E;LU/k;Lkotlin/jvm/internal/C;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU/k$p;->c:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iput-object p2, p0, LU/k$p;->d:LU/k;

    .line 4
    .line 5
    iput-object p3, p0, LU/k$p;->e:Lkotlin/jvm/internal/C;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU/k$p;->create(Lo8/c;)Lo8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LU/k$p;

    .line 6
    .line 7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LU/k$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final create(Lo8/c;)Lo8/c;
    .locals 3

    .line 1
    new-instance v0, LU/k$p;

    .line 2
    .line 3
    iget-object v1, p0, LU/k$p;->c:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iget-object v2, p0, LU/k$p;->d:LU/k;

    .line 6
    .line 7
    iget-object p0, p0, LU/k$p;->e:Lkotlin/jvm/internal/C;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0, p1}, LU/k$p;-><init>(Lkotlin/jvm/internal/E;LU/k;Lkotlin/jvm/internal/C;Lo8/c;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo8/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU/k$p;->a(Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LU/k$p;->b:I

    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v4, :cond_2

    .line 13
    .line 14
    if-eq v1, v3, :cond_1

    .line 15
    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, LU/k$p;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lkotlin/jvm/internal/C;

    .line 21
    .line 22
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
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
    iget-object v1, p0, LU/k$p;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lkotlin/jvm/internal/C;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LU/d; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    iget-object v1, p0, LU/k$p;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Lkotlin/jvm/internal/E;

    .line 45
    .line 46
    :try_start_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch LU/d; {:try_start_1 .. :try_end_1} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :try_start_2
    iget-object v1, p0, LU/k$p;->c:Lkotlin/jvm/internal/E;

    .line 54
    .line 55
    iget-object p1, p0, LU/k$p;->d:LU/k;

    .line 56
    .line 57
    iput-object v1, p0, LU/k$p;->a:Ljava/lang/Object;

    .line 58
    .line 59
    iput v4, p0, LU/k$p;->b:I

    .line 60
    .line 61
    invoke-static {p1, p0}, LU/k;->m(LU/k;Lo8/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v0, :cond_4

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    :goto_0
    iput-object p1, v1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 69
    .line 70
    iget-object v1, p0, LU/k$p;->e:Lkotlin/jvm/internal/C;

    .line 71
    .line 72
    iget-object p1, p0, LU/k$p;->d:LU/k;

    .line 73
    .line 74
    invoke-static {p1}, LU/k;->c(LU/k;)LU/t;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object v1, p0, LU/k$p;->a:Ljava/lang/Object;

    .line 79
    .line 80
    iput v3, p0, LU/k$p;->b:I

    .line 81
    .line 82
    invoke-interface {p1, p0}, LU/t;->c(Lo8/c;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v0, :cond_5

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_5
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iput p1, v1, Lkotlin/jvm/internal/C;->a:I
    :try_end_2
    .catch LU/d; {:try_start_2 .. :try_end_2} :catch_0

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :catch_0
    iget-object p1, p0, LU/k$p;->e:Lkotlin/jvm/internal/C;

    .line 99
    .line 100
    iget-object v1, p0, LU/k$p;->d:LU/k;

    .line 101
    .line 102
    iget-object v3, p0, LU/k$p;->c:Lkotlin/jvm/internal/E;

    .line 103
    .line 104
    iget-object v3, v3, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 105
    .line 106
    iput-object p1, p0, LU/k$p;->a:Ljava/lang/Object;

    .line 107
    .line 108
    iput v2, p0, LU/k$p;->b:I

    .line 109
    .line 110
    invoke-virtual {v1, v3, v4, p0}, LU/k;->B(Ljava/lang/Object;ZLo8/c;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-ne p0, v0, :cond_6

    .line 115
    .line 116
    :goto_2
    return-object v0

    .line 117
    :cond_6
    move-object v5, p1

    .line 118
    move-object p1, p0

    .line 119
    move-object p0, v5

    .line 120
    :goto_3
    check-cast p1, Ljava/lang/Number;

    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    iput p1, p0, Lkotlin/jvm/internal/C;->a:I

    .line 127
    .line 128
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0
.end method
