.class final LY7/f$b$a;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY7/f$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:LY7/f;

.field final synthetic c:Lcom/facebook/react/x;


# direct methods
.method constructor <init>(LY7/f;Lcom/facebook/react/x;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/f$b$a;->b:LY7/f;

    .line 2
    .line 3
    iput-object p2, p0, LY7/f$b$a;->c:Lcom/facebook/react/x;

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
    new-instance p1, LY7/f$b$a;

    .line 2
    .line 3
    iget-object v0, p0, LY7/f$b$a;->b:LY7/f;

    .line 4
    .line 5
    iget-object p0, p0, LY7/f$b$a;->c:Lcom/facebook/react/x;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LY7/f$b$a;-><init>(LY7/f;Lcom/facebook/react/x;Lo8/c;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LY7/f$b$a;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LY7/f$b$a;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LY7/f$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LY7/f$b$a;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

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
    iget v0, p0, LY7/f$b$a;->a:I

    .line 5
    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LY7/f$b$a;->b:LY7/f;

    .line 12
    .line 13
    invoke-static {p1}, LY7/f;->f(LY7/f;)LZ7/d;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, LY7/f$b$a;->b:LY7/f;

    .line 21
    .line 22
    invoke-static {v1}, LY7/f;->j(LY7/f;)Ljava/lang/ref/WeakReference;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroid/app/Activity;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v1, v0

    .line 36
    :goto_0
    invoke-virtual {p1, v1}, LZ7/d;->i(Landroid/app/Activity;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object p1, p0, LY7/f$b$a;->c:Lcom/facebook/react/x;

    .line 40
    .line 41
    iget-object p0, p0, LY7/f$b$a;->b:LY7/f;

    .line 42
    .line 43
    invoke-static {p0}, LY7/f;->j(LY7/f;)Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    move-object v0, p0

    .line 54
    check-cast v0, Landroid/app/Activity;

    .line 55
    .line 56
    :cond_2
    const-string p0, "Restart from RelaunchProcedure"

    .line 57
    .line 58
    invoke-static {p1, v0, p0}, LY7/g;->b(Lcom/facebook/react/x;Landroid/app/Activity;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0
.end method
