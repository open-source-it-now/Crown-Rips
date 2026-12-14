.class public abstract Lcom/facebook/imagepipeline/producers/L;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/a0;


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field private final b:LL1/i;


# direct methods
.method protected constructor <init>(Ljava/util/concurrent/Executor;LL1/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/L;->a:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/L;->b:LL1/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V
    .locals 9

    .line 1
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->x0()Lcom/facebook/imagepipeline/producers/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->h()LX2/b;

    .line 6
    .line 7
    .line 8
    move-result-object v6

    .line 9
    const-string v0, "local"

    .line 10
    .line 11
    const-string v1, "fetch"

    .line 12
    .line 13
    invoke-interface {p2, v0, v1}, Lcom/facebook/imagepipeline/producers/b0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/facebook/imagepipeline/producers/L$a;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/L;->f()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    move-object v7, v3

    .line 23
    move-object v8, p2

    .line 24
    move-object v1, p0

    .line 25
    move-object v2, p1

    .line 26
    move-object v4, p2

    .line 27
    invoke-direct/range {v0 .. v8}, Lcom/facebook/imagepipeline/producers/L$a;-><init>(Lcom/facebook/imagepipeline/producers/L;Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;LX2/b;Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/b0;)V

    .line 28
    .line 29
    .line 30
    new-instance p0, Lcom/facebook/imagepipeline/producers/L$b;

    .line 31
    .line 32
    invoke-direct {p0, v1, v0}, Lcom/facebook/imagepipeline/producers/L$b;-><init>(Lcom/facebook/imagepipeline/producers/L;Lcom/facebook/imagepipeline/producers/j0;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v4, p0}, Lcom/facebook/imagepipeline/producers/b0;->i(Lcom/facebook/imagepipeline/producers/c0;)V

    .line 36
    .line 37
    .line 38
    iget-object p0, v1, Lcom/facebook/imagepipeline/producers/L;->a:Ljava/util/concurrent/Executor;

    .line 39
    .line 40
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method protected c(Ljava/io/InputStream;I)LR2/k;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-gtz p2, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/L;->b:LL1/i;

    .line 5
    .line 6
    invoke-interface {p0, p1}, LL1/i;->c(Ljava/io/InputStream;)LL1/h;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, LM1/a;->C0(Ljava/io/Closeable;)LM1/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    move-object v0, p0

    .line 15
    goto :goto_1

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/L;->b:LL1/i;

    .line 19
    .line 20
    invoke-interface {p0, p1, p2}, LL1/i;->d(Ljava/io/InputStream;I)LL1/h;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, LM1/a;->C0(Ljava/io/Closeable;)LM1/a;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    new-instance p0, LR2/k;

    .line 30
    .line 31
    invoke-direct {p0, v0}, LR2/k;-><init>(LM1/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, LI1/b;->b(Ljava/io/InputStream;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, LM1/a;->v(LM1/a;)V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :goto_2
    invoke-static {p1}, LI1/b;->b(Ljava/io/InputStream;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, LM1/a;->v(LM1/a;)V

    .line 45
    .line 46
    .line 47
    throw p0
.end method

.method protected abstract d(LX2/b;)LR2/k;
.end method

.method protected e(Ljava/io/InputStream;I)LR2/k;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/L;->c(Ljava/io/InputStream;I)LR2/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected abstract f()Ljava/lang/String;
.end method
