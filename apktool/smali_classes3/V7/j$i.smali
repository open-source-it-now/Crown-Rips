.class final LV7/j$i;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV7/j;->j(LX7/q;ZLo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:LV7/j;

.field final synthetic c:Lkotlin/jvm/internal/E;

.field final synthetic d:LX7/q;

.field final synthetic e:LX7/q;


# direct methods
.method constructor <init>(LV7/j;Lkotlin/jvm/internal/E;LX7/q;LX7/q;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV7/j$i;->b:LV7/j;

    .line 2
    .line 3
    iput-object p2, p0, LV7/j$i;->c:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iput-object p3, p0, LV7/j$i;->d:LX7/q;

    .line 6
    .line 7
    iput-object p4, p0, LV7/j$i;->e:LX7/q;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 6

    .line 1
    new-instance v0, LV7/j$i;

    .line 2
    .line 3
    iget-object v1, p0, LV7/j$i;->b:LV7/j;

    .line 4
    .line 5
    iget-object v2, p0, LV7/j$i;->c:Lkotlin/jvm/internal/E;

    .line 6
    .line 7
    iget-object v3, p0, LV7/j$i;->d:LX7/q;

    .line 8
    .line 9
    iget-object v4, p0, LV7/j$i;->e:LX7/q;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LV7/j$i;-><init>(LV7/j;Lkotlin/jvm/internal/E;LX7/q;LX7/q;Lo8/c;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LV7/j$i;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LV7/j$i;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LV7/j$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LV7/j$i;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LV7/j$i;->a:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    move-object v9, p0

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move p1, v3

    .line 36
    iget-object v3, p0, LV7/j$i;->b:LV7/j;

    .line 37
    .line 38
    iget-object v1, p0, LV7/j$i;->c:Lkotlin/jvm/internal/E;

    .line 39
    .line 40
    iget-object v1, v1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 41
    .line 42
    move-object v4, v1

    .line 43
    check-cast v4, LQ7/a;

    .line 44
    .line 45
    invoke-static {v3}, LV7/j;->g(LV7/j;)Ljava/io/File;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    iget-object v1, p0, LV7/j$i;->b:LV7/j;

    .line 50
    .line 51
    invoke-static {v1}, LV7/j;->b(LV7/j;)Lexpo/modules/updates/d;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    iget-object v1, p0, LV7/j$i;->d:LX7/q;

    .line 56
    .line 57
    invoke-interface {v1}, LX7/q;->d()LQ7/d;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    iget-object v1, p0, LV7/j$i;->e:LX7/q;

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    invoke-interface {v1}, LX7/q;->d()LQ7/d;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    :goto_0
    move-object v8, v1

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const/4 v1, 0x0

    .line 72
    goto :goto_0

    .line 73
    :goto_1
    iput p1, p0, LV7/j$i;->a:I

    .line 74
    .line 75
    move-object v9, p0

    .line 76
    invoke-virtual/range {v3 .. v9}, LV7/j;->p(LQ7/a;Ljava/io/File;Lexpo/modules/updates/d;LQ7/d;LQ7/d;Lo8/c;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_4

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    :goto_2
    check-cast p1, LV7/h$a;

    .line 84
    .line 85
    iget-object p0, v9, LV7/j$i;->b:LV7/j;

    .line 86
    .line 87
    invoke-virtual {p1}, LV7/h$a;->a()LQ7/a;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {p1}, LV7/h$a;->b()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_5

    .line 96
    .line 97
    sget-object p1, LV7/j$b;->a:LV7/j$b;

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    sget-object p1, LV7/j$b;->b:LV7/j$b;

    .line 101
    .line 102
    :goto_3
    iput v2, v9, LV7/j$i;->a:I

    .line 103
    .line 104
    invoke-static {p0, v1, p1, v9}, LV7/j;->h(LV7/j;LQ7/a;LV7/j$b;Lo8/c;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-ne p0, v0, :cond_6

    .line 109
    .line 110
    :goto_4
    return-object v0

    .line 111
    :cond_6
    return-object p0
.end method
