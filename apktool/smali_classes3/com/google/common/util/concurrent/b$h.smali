.class final Lcom/google/common/util/concurrent/b$h;
.super Lcom/google/common/util/concurrent/b$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/util/concurrent/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "h"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/google/common/util/concurrent/b$b;-><init>(Lcom/google/common/util/concurrent/b$a;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/common/util/concurrent/b$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/google/common/util/concurrent/b$h;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$e;Lcom/google/common/util/concurrent/b$e;)Z
    .locals 0

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/b;->access$700(Lcom/google/common/util/concurrent/b;)Lcom/google/common/util/concurrent/b$e;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-ne p0, p2, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p3}, Lcom/google/common/util/concurrent/b;->access$702(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$e;)Lcom/google/common/util/concurrent/b$e;

    .line 9
    .line 10
    .line 11
    monitor-exit p1

    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit p1

    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p0
.end method

.method b(Lcom/google/common/util/concurrent/b;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/b;->access$300(Lcom/google/common/util/concurrent/b;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-ne p0, p2, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p3}, Lcom/google/common/util/concurrent/b;->access$302(Lcom/google/common/util/concurrent/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    monitor-exit p1

    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit p1

    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p0
.end method

.method c(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$l;Lcom/google/common/util/concurrent/b$l;)Z
    .locals 0

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/b;->access$800(Lcom/google/common/util/concurrent/b;)Lcom/google/common/util/concurrent/b$l;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-ne p0, p2, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p3}, Lcom/google/common/util/concurrent/b;->access$802(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$l;)Lcom/google/common/util/concurrent/b$l;

    .line 9
    .line 10
    .line 11
    monitor-exit p1

    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    monitor-exit p1

    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p0
.end method

.method d(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$e;)Lcom/google/common/util/concurrent/b$e;
    .locals 0

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/b;->access$700(Lcom/google/common/util/concurrent/b;)Lcom/google/common/util/concurrent/b$e;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-eq p0, p2, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/google/common/util/concurrent/b;->access$702(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$e;)Lcom/google/common/util/concurrent/b$e;

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    monitor-exit p1

    .line 15
    return-object p0

    .line 16
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method e(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$l;)Lcom/google/common/util/concurrent/b$l;
    .locals 0

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/b;->access$800(Lcom/google/common/util/concurrent/b;)Lcom/google/common/util/concurrent/b$l;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    if-eq p0, p2, :cond_0

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/google/common/util/concurrent/b;->access$802(Lcom/google/common/util/concurrent/b;Lcom/google/common/util/concurrent/b$l;)Lcom/google/common/util/concurrent/b$l;

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    monitor-exit p1

    .line 15
    return-object p0

    .line 16
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method

.method f(Lcom/google/common/util/concurrent/b$l;Lcom/google/common/util/concurrent/b$l;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lcom/google/common/util/concurrent/b$l;->b:Lcom/google/common/util/concurrent/b$l;

    .line 2
    .line 3
    return-void
.end method

.method g(Lcom/google/common/util/concurrent/b$l;Ljava/lang/Thread;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lcom/google/common/util/concurrent/b$l;->a:Ljava/lang/Thread;

    .line 2
    .line 3
    return-void
.end method
