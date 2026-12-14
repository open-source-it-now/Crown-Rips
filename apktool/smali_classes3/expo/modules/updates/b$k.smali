.class final Lexpo/modules/updates/b$k;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/updates/b;->k(Ljava/lang/String;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lexpo/modules/updates/b;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:LP9/n;


# direct methods
.method constructor <init>(Lexpo/modules/updates/b;Ljava/lang/String;Ljava/lang/String;LP9/n;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/updates/b$k;->b:Lexpo/modules/updates/b;

    .line 2
    .line 3
    iput-object p2, p0, Lexpo/modules/updates/b$k;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lexpo/modules/updates/b$k;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lexpo/modules/updates/b$k;->e:LP9/n;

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
    new-instance v0, Lexpo/modules/updates/b$k;

    .line 2
    .line 3
    iget-object v1, p0, Lexpo/modules/updates/b$k;->b:Lexpo/modules/updates/b;

    .line 4
    .line 5
    iget-object v2, p0, Lexpo/modules/updates/b$k;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lexpo/modules/updates/b$k;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lexpo/modules/updates/b$k;->e:LP9/n;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lexpo/modules/updates/b$k;-><init>(Lexpo/modules/updates/b;Ljava/lang/String;Ljava/lang/String;LP9/n;Lo8/c;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/updates/b$k;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lexpo/modules/updates/b$k;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lexpo/modules/updates/b$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/updates/b$k;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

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
    iget v0, p0, Lexpo/modules/updates/b$k;->a:I

    .line 5
    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    sget-object p1, LX7/k;->a:LX7/k;

    .line 12
    .line 13
    iget-object v0, p0, Lexpo/modules/updates/b$k;->b:Lexpo/modules/updates/b;

    .line 14
    .line 15
    invoke-static {v0}, Lexpo/modules/updates/b;->y(Lexpo/modules/updates/b;)LO7/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lexpo/modules/updates/b$k;->b:Lexpo/modules/updates/b;

    .line 24
    .line 25
    invoke-static {v1}, Lexpo/modules/updates/b;->G(Lexpo/modules/updates/b;)Lexpo/modules/updates/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lexpo/modules/updates/b$k;->c:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, p0, Lexpo/modules/updates/b$k;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1, v2, v3}, LX7/k;->i(Lexpo/modules/updates/db/UpdatesDatabase;Lexpo/modules/updates/d;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lexpo/modules/updates/b$k;->e:LP9/n;

    .line 37
    .line 38
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 39
    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    invoke-static {v0}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {p1, v0}, Lo8/c;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception p1

    .line 51
    iget-object p0, p0, Lexpo/modules/updates/b$k;->e:LP9/n;

    .line 52
    .line 53
    instance-of v0, p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 54
    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    check-cast p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    instance-of v0, p1, LC6/a;

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    new-instance v0, Lexpo/modules/kotlin/exception/CodedException;

    .line 65
    .line 66
    check-cast p1, LC6/a;

    .line 67
    .line 68
    invoke-virtual {p1}, LC6/a;->a()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-direct {v0, v1, v2, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    move-object p1, v0

    .line 84
    goto :goto_1

    .line 85
    :cond_1
    new-instance v0, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 86
    .line 87
    invoke-direct {v0, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :goto_1
    sget-object v0, Ll8/m;->b:Ll8/m$a;

    .line 92
    .line 93
    invoke-static {p1}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {p1}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-interface {p0, p1}, Lo8/c;->resumeWith(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0

    .line 107
    :catch_1
    move-exception p0

    .line 108
    throw p0

    .line 109
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 110
    .line 111
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 112
    .line 113
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p0
.end method
