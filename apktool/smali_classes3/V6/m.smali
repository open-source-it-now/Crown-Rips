.class public final LV6/m;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LV6/s;


# instance fields
.field private final a:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    .line 1
    const-string v0, "bridgePromise"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LV6/m;->a:Lcom/facebook/react/bridge/Promise;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public b()V
    .locals 0

    .line 1
    invoke-static {p0}, LV6/s$a;->b(LV6/s;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c(Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV6/s$a;->h(LV6/s;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d(I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV6/s$a;->e(LV6/s;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(D)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV6/s$a;->c(LV6/s;D)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f(F)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV6/s$a;->d(LV6/s;F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(Lexpo/modules/kotlin/exception/CodedException;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV6/s$a;->a(LV6/s;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h(Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV6/s$a;->g(LV6/s;Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LV6/m;->a:Lcom/facebook/react/bridge/Promise;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resolve(Ljava/lang/Object;)V
    .locals 6

    .line 2
    iget-object p0, p0, LV6/m;->a:Lcom/facebook/react/bridge/Promise;

    .line 3
    sget-object v0, Lq7/I;->a:Lq7/I;

    const/4 v4, 0x6

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v1, p1

    invoke-static/range {v0 .. v5}, Lq7/I;->b(Lq7/I;Ljava/lang/Object;Lq7/I$a;ZILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 4
    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public resolve(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LV6/s$a;->f(LV6/s;Ljava/lang/String;)V

    return-void
.end method
