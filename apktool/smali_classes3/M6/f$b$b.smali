.class final LM6/f$b$b;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/f$b;->j(LY9/h;LP9/O;Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lkotlin/jvm/functions/Function2;

.field final synthetic c:LO6/g;

.field final synthetic d:LO6/g;

.field final synthetic e:LY9/h;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;LY9/h;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/f$b$b;->b:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LM6/f$b$b;->c:LO6/g;

    .line 4
    .line 5
    iput-object p3, p0, LM6/f$b$b;->d:LO6/g;

    .line 6
    .line 7
    iput-object p4, p0, LM6/f$b$b;->e:LY9/h;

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
    new-instance v0, LM6/f$b$b;

    .line 2
    .line 3
    iget-object v1, p0, LM6/f$b$b;->b:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iget-object v2, p0, LM6/f$b$b;->c:LO6/g;

    .line 6
    .line 7
    iget-object v3, p0, LM6/f$b$b;->d:LO6/g;

    .line 8
    .line 9
    iget-object v4, p0, LM6/f$b$b;->e:LY9/h;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LM6/f$b$b;-><init>(Lkotlin/jvm/functions/Function2;LO6/g;LO6/g;LY9/h;Lo8/c;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/f$b$b;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LM6/f$b$b;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LM6/f$b$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LM6/f$b$b;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, LM6/f$b$b;->a:I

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
    iget-object p1, p0, LM6/f$b$b;->b:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iget-object v0, p0, LM6/f$b$b;->c:LO6/g;

    .line 14
    .line 15
    iget-object v1, p0, LM6/f$b$b;->d:LO6/g;

    .line 16
    .line 17
    invoke-interface {p1, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LM6/f$b$b;->e:LY9/h;

    .line 21
    .line 22
    invoke-interface {p0}, LY9/h;->release()V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    iget-object p0, p0, LM6/f$b$b;->e:LY9/h;

    .line 30
    .line 31
    invoke-interface {p0}, LY9/h;->release()V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    .line 39
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0
.end method
