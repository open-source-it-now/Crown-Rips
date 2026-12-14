.class public final LT9/h;
.super LT9/g;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>(LS9/b;Lkotlin/coroutines/CoroutineContext;ILR9/a;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, LT9/g;-><init>(LS9/b;Lkotlin/coroutines/CoroutineContext;ILR9/a;)V

    return-void
.end method

.method public synthetic constructor <init>(LS9/b;Lkotlin/coroutines/CoroutineContext;ILR9/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 1
    sget-object p2, Lkotlin/coroutines/e;->a:Lkotlin/coroutines/e;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, -0x3

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 2
    sget-object p4, LR9/a;->a:LR9/a;

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, LT9/h;-><init>(LS9/b;Lkotlin/coroutines/CoroutineContext;ILR9/a;)V

    return-void
.end method


# virtual methods
.method protected h(Lkotlin/coroutines/CoroutineContext;ILR9/a;)LT9/e;
    .locals 1

    .line 1
    new-instance v0, LT9/h;

    .line 2
    .line 3
    iget-object p0, p0, LT9/g;->d:LS9/b;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, p2, p3}, LT9/h;-><init>(LS9/b;Lkotlin/coroutines/CoroutineContext;ILR9/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method protected o(LS9/c;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LT9/g;->d:LS9/b;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LS9/b;->a(LS9/c;Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
