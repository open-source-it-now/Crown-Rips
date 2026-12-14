.class public interface abstract Lio/sentry/transport/p;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/io/Closeable;


# virtual methods
.method public abstract a(Z)V
.end method

.method public abstract b(J)V
.end method

.method public abstract d()Lio/sentry/transport/z;
.end method

.method public e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public abstract h0(Lio/sentry/q2;Lio/sentry/H;)V
.end method

.method public i1(Lio/sentry/q2;)V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/H;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/H;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, v0}, Lio/sentry/transport/p;->h0(Lio/sentry/q2;Lio/sentry/H;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
