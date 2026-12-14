.class public final LU9/w;
.super LP9/K;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LP9/Y;


# instance fields
.field private final synthetic c:LP9/Y;

.field private final d:LP9/K;

.field private final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(LP9/K;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LP9/K;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, LP9/Y;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, LP9/Y;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-static {}, LP9/V;->a()LP9/Y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_1
    iput-object v0, p0, LU9/w;->c:LP9/Y;

    .line 20
    .line 21
    iput-object p1, p0, LU9/w;->d:LP9/K;

    .line 22
    .line 23
    iput-object p2, p0, LU9/w;->e:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public C0(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU9/w;->d:LP9/K;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LP9/K;->C0(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public F(JLP9/n;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU9/w;->c:LP9/Y;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LP9/Y;->F(JLP9/n;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Y0(Lkotlin/coroutines/CoroutineContext;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LU9/w;->d:LP9/K;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LP9/K;->Y0(Lkotlin/coroutines/CoroutineContext;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public i(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)LP9/h0;
    .locals 0

    .line 1
    iget-object p0, p0, LU9/w;->c:LP9/Y;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, LP9/Y;->i(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)LP9/h0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU9/w;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
