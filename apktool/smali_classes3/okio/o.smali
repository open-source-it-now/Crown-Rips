.class public Lokio/o;
.super Lokio/G;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Lokio/G;


# direct methods
.method public constructor <init>(Lokio/G;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lokio/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lokio/o;->a:Lokio/G;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lokio/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public awaitSignal(Ljava/util/concurrent/locks/Condition;)V
    .locals 1

    .line 1
    const-string v0, "condition"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lokio/G;->awaitSignal(Ljava/util/concurrent/locks/Condition;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b(Lokio/G;)Lokio/o;
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lokio/o;->a:Lokio/G;

    .line 7
    .line 8
    return-object p0
.end method

.method public clearDeadline()Lokio/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/G;->clearDeadline()Lokio/G;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public clearTimeout()Lokio/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/G;->clearTimeout()Lokio/G;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public deadlineNanoTime()J
    .locals 2

    .line 1
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    invoke-virtual {p0}, Lokio/G;->deadlineNanoTime()J

    move-result-wide v0

    return-wide v0
.end method

.method public deadlineNanoTime(J)Lokio/G;
    .locals 0

    .line 2
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    invoke-virtual {p0, p1, p2}, Lokio/G;->deadlineNanoTime(J)Lokio/G;

    move-result-object p0

    return-object p0
.end method

.method public hasDeadline()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/G;->hasDeadline()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public throwIfReached()V
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/G;->throwIfReached()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public timeout(JLjava/util/concurrent/TimeUnit;)Lokio/G;
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3}, Lokio/G;->timeout(JLjava/util/concurrent/TimeUnit;)Lokio/G;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public timeoutNanos()J
    .locals 2

    .line 1
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/G;->timeoutNanos()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public waitUntilNotified(Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "monitor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lokio/o;->a:Lokio/G;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lokio/G;->waitUntilNotified(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
