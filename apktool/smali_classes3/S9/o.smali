.class final LS9/o;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/q;
.implements LS9/b;
.implements LT9/k;


# instance fields
.field private final synthetic a:LS9/q;

.field private final b:LP9/B0;


# direct methods
.method public constructor <init>(LS9/q;LP9/B0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS9/o;->a:LS9/q;

    .line 5
    .line 6
    iput-object p2, p0, LS9/o;->b:LP9/B0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LS9/c;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LS9/o;->a:LS9/q;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LS9/q;->a(LS9/c;Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public d(Lkotlin/coroutines/CoroutineContext;ILR9/a;)LS9/b;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LS9/s;->e(LS9/q;Lkotlin/coroutines/CoroutineContext;ILR9/a;)LS9/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
