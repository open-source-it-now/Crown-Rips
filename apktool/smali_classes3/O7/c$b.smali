.class final LO7/c$b;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO7/c;-><init>(Lexpo/modules/updates/db/UpdatesDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:LO7/c;


# direct methods
.method constructor <init>(LO7/c;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO7/c$b;->d:LO7/c;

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
    new-instance p1, LO7/c$b;

    .line 2
    .line 3
    iget-object p0, p0, LO7/c$b;->d:LO7/c;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LO7/c$b;-><init>(LO7/c;Lo8/c;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO7/c$b;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LO7/c$b;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LO7/c$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LO7/c$b;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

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
    iget v1, p0, LO7/c$b;->c:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LO7/c$b;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, LO7/c;

    .line 16
    .line 17
    iget-object p0, p0, LO7/c$b;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LY9/a;

    .line 20
    .line 21
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LO7/c$b;->d:LO7/c;

    .line 37
    .line 38
    invoke-static {p1}, LO7/c;->b(LO7/c;)LY9/a;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object v1, p0, LO7/c$b;->d:LO7/c;

    .line 43
    .line 44
    iput-object p1, p0, LO7/c$b;->a:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object v1, p0, LO7/c$b;->b:Ljava/lang/Object;

    .line 47
    .line 48
    iput v2, p0, LO7/c$b;->c:I

    .line 49
    .line 50
    invoke-interface {p1, v3, p0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-ne p0, v0, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    move-object p0, p1

    .line 58
    move-object v0, v1

    .line 59
    :goto_0
    :try_start_0
    invoke-static {v0}, LO7/c;->a(LO7/c;)Lexpo/modules/updates/db/UpdatesDatabase;

    .line 60
    .line 61
    .line 62
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    invoke-interface {p0, v3}, LY9/a;->c(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-object p1

    .line 67
    :catchall_0
    move-exception p1

    .line 68
    invoke-interface {p0, v3}, LY9/a;->c(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    throw p1
.end method
