.class final Lcom/google/common/util/concurrent/M$a;
.super Lcom/google/common/util/concurrent/C;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/util/concurrent/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final c:Lcom/google/common/util/concurrent/j;

.field final synthetic d:Lcom/google/common/util/concurrent/M;


# direct methods
.method constructor <init>(Lcom/google/common/util/concurrent/M;Lcom/google/common/util/concurrent/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/common/util/concurrent/M$a;->d:Lcom/google/common/util/concurrent/M;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/common/util/concurrent/C;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Ls5/n;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/google/common/util/concurrent/j;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/google/common/util/concurrent/M$a;->c:Lcom/google/common/util/concurrent/j;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/common/util/concurrent/M$a;->d:Lcom/google/common/util/concurrent/M;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/common/util/concurrent/b;->setException(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/common/util/concurrent/ListenableFuture;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/common/util/concurrent/M$a;->h(Lcom/google/common/util/concurrent/ListenableFuture;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method final d()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/common/util/concurrent/M$a;->d:Lcom/google/common/util/concurrent/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/common/util/concurrent/s$a;->isDone()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method bridge synthetic e()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/common/util/concurrent/M$a;->i()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method f()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/common/util/concurrent/M$a;->c:Lcom/google/common/util/concurrent/j;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method h(Lcom/google/common/util/concurrent/ListenableFuture;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/common/util/concurrent/M$a;->d:Lcom/google/common/util/concurrent/M;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/common/util/concurrent/b;->setFuture(Lcom/google/common/util/concurrent/ListenableFuture;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method i()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/common/util/concurrent/M$a;->c:Lcom/google/common/util/concurrent/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/common/util/concurrent/j;->call()Lcom/google/common/util/concurrent/ListenableFuture;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s"

    .line 8
    .line 9
    iget-object p0, p0, Lcom/google/common/util/concurrent/M$a;->c:Lcom/google/common/util/concurrent/j;

    .line 10
    .line 11
    invoke-static {v0, v1, p0}, Ls5/n;->l(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/google/common/util/concurrent/ListenableFuture;

    .line 16
    .line 17
    return-object p0
.end method
