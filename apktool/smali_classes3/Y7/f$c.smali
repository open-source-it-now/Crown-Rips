.class final LY7/f$c;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY7/f;->l()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:LY7/f;


# direct methods
.method constructor <init>(LY7/f;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/f$c;->b:LY7/f;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 0

    .line 1
    new-instance p1, LY7/f$c;

    .line 2
    .line 3
    iget-object p0, p0, LY7/f$c;->b:LY7/f;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LY7/f$c;-><init>(LY7/f;Lo8/c;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LY7/f$c;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LY7/f$c;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LY7/f$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LY7/f$c;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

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
    iget v0, p0, LY7/f$c;->a:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object p1, p0, LY7/f$c;->b:LY7/f;

    .line 12
    .line 13
    invoke-static {p1}, LY7/f;->h(LY7/f;)Lexpo/modules/updates/d;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, LY7/f$c;->b:LY7/f;

    .line 18
    .line 19
    invoke-static {v0}, LY7/f;->c(LY7/f;)LO7/c;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LO7/c;->c()Lexpo/modules/updates/db/UpdatesDatabase;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, LY7/f$c;->b:LY7/f;

    .line 28
    .line 29
    invoke-static {v1}, LY7/f;->i(LY7/f;)Ljava/io/File;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, LY7/f$c;->b:LY7/f;

    .line 34
    .line 35
    invoke-static {v2}, LY7/f;->d(LY7/f;)Lkotlin/jvm/functions/Function0;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, LU7/b;

    .line 44
    .line 45
    invoke-interface {v2}, LU7/b;->d()LQ7/d;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v3, p0, LY7/f$c;->b:LY7/f;

    .line 50
    .line 51
    invoke-static {v3}, LY7/f;->g(LY7/f;)La8/h;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {p1, v0, v1, v2, v3}, LO7/d;->a(Lexpo/modules/updates/d;Lexpo/modules/updates/db/UpdatesDatabase;Ljava/io/File;LQ7/d;La8/h;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catch_0
    move-exception p1

    .line 60
    iget-object p0, p0, LY7/f$c;->b:LY7/f;

    .line 61
    .line 62
    invoke-static {p0}, LY7/f;->e(LY7/f;)LW7/g;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const-string v0, "Could not run Reaper."

    .line 67
    .line 68
    sget-object v1, LW7/b;->r:LW7/b;

    .line 69
    .line 70
    invoke-virtual {p0, v0, p1, v1}, LW7/g;->f(Ljava/lang/String;Ljava/lang/Exception;LW7/b;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :catch_1
    move-exception p0

    .line 77
    throw p0

    .line 78
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p0
.end method
