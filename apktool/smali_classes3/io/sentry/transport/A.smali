.class public final Lio/sentry/transport/A;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/transport/A$a;
    }
.end annotation


# instance fields
.field private final a:Lio/sentry/transport/A$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lio/sentry/transport/A;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-ltz p1, :cond_0

    .line 2
    new-instance v0, Lio/sentry/transport/A$a;

    invoke-direct {v0, p1}, Lio/sentry/transport/A$a;-><init>(I)V

    iput-object v0, p0, Lio/sentry/transport/A;->a:Lio/sentry/transport/A$a;

    return-void

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "negative initial count \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "\' is not allowed"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/transport/A;->a:Lio/sentry/transport/A$a;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/transport/A$a;->b(Lio/sentry/transport/A$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b()I
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/transport/A;->a:Lio/sentry/transport/A$a;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/transport/A$a;->a(Lio/sentry/transport/A$a;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c()V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/transport/A;->a:Lio/sentry/transport/A$a;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/transport/A$a;->c(Lio/sentry/transport/A$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(JLjava/util/concurrent/TimeUnit;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lio/sentry/transport/A;->a:Lio/sentry/transport/A$a;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    invoke-virtual {p0, v0, p1, p2}, Ljava/util/concurrent/locks/AbstractQueuedSynchronizer;->tryAcquireSharedNanos(IJ)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method
