.class final Lq0/r$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq0/r;->c(Lq0/q;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/coroutines/CoroutineContext;

.field final synthetic b:LP9/n;

.field final synthetic c:Lq0/q;

.field final synthetic d:Lkotlin/jvm/functions/Function2;


# direct methods
.method constructor <init>(Lkotlin/coroutines/CoroutineContext;LP9/n;Lq0/q;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/r$a;->a:Lkotlin/coroutines/CoroutineContext;

    .line 2
    .line 3
    iput-object p2, p0, Lq0/r$a;->b:LP9/n;

    .line 4
    .line 5
    iput-object p3, p0, Lq0/r$a;->c:Lq0/q;

    .line 6
    .line 7
    iput-object p4, p0, Lq0/r$a;->d:Lkotlin/jvm/functions/Function2;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lq0/r$a;->a:Lkotlin/coroutines/CoroutineContext;

    .line 2
    .line 3
    sget-object v1, Lkotlin/coroutines/d;->m:Lkotlin/coroutines/d$b;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lkotlin/coroutines/CoroutineContext;->minusKey(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lq0/r$a$a;

    .line 10
    .line 11
    iget-object v2, p0, Lq0/r$a;->c:Lq0/q;

    .line 12
    .line 13
    iget-object v3, p0, Lq0/r$a;->b:LP9/n;

    .line 14
    .line 15
    iget-object v4, p0, Lq0/r$a;->d:Lkotlin/jvm/functions/Function2;

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-direct {v1, v2, v3, v4, v5}, Lq0/r$a$a;-><init>(Lq0/q;LP9/n;Lkotlin/jvm/functions/Function2;Lo8/c;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, LP9/i;->e(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    iget-object p0, p0, Lq0/r$a;->b:LP9/n;

    .line 27
    .line 28
    invoke-interface {p0, v0}, LP9/n;->cancel(Ljava/lang/Throwable;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method
