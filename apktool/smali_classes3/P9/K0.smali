.class final LP9/K0;
.super LP9/U0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final d:Lo8/c;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LP9/U0;-><init>(Lkotlin/coroutines/CoroutineContext;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p2, p0, p0}, Lp8/b;->a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lo8/c;)Lo8/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LP9/K0;->d:Lo8/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method protected r0()V
    .locals 1

    .line 1
    iget-object v0, p0, LP9/K0;->d:Lo8/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, LV9/a;->c(Lo8/c;Lo8/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
