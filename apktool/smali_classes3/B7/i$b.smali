.class final LB7/i$b;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB7/i;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:LB7/i;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Lexpo/modules/securestore/SecureStoreOptions;


# direct methods
.method constructor <init>(LB7/i;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB7/i$b;->b:LB7/i;

    .line 2
    .line 3
    iput-object p2, p0, LB7/i$b;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LB7/i$b;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LB7/i$b;->e:Lexpo/modules/securestore/SecureStoreOptions;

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
    new-instance v0, LB7/i$b;

    .line 2
    .line 3
    iget-object v1, p0, LB7/i$b;->b:LB7/i;

    .line 4
    .line 5
    iget-object v2, p0, LB7/i$b;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LB7/i$b;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, LB7/i$b;->e:Lexpo/modules/securestore/SecureStoreOptions;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LB7/i$b;-><init>(LB7/i;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;Lo8/c;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LB7/i$b;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, LB7/i$b;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, LB7/i$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, LB7/i$b;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LB7/i$b;->a:I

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
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LB7/i$b;->b:LB7/i;

    .line 28
    .line 29
    move p1, v2

    .line 30
    iget-object v2, p0, LB7/i$b;->c:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v3, p0, LB7/i$b;->d:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v4, p0, LB7/i$b;->e:Lexpo/modules/securestore/SecureStoreOptions;

    .line 35
    .line 36
    iput p1, p0, LB7/i$b;->a:I

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    move-object v6, p0

    .line 40
    invoke-static/range {v1 .. v6}, LB7/i;->t(LB7/i;Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;ZLo8/c;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-ne p0, v0, :cond_2

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0
.end method
