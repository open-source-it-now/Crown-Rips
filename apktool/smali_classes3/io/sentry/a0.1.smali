.class public interface abstract Lio/sentry/a0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# virtual methods
.method public abstract a(Z)V
.end method

.method public abstract b(J)V
.end method

.method public abstract c(Lio/sentry/e;)V
.end method

.method public abstract clone()Lio/sentry/S;
.end method

.method public abstract d()Lio/sentry/transport/z;
.end method

.method public abstract e()Z
.end method

.method public abstract f(Lio/sentry/e;Lio/sentry/H;)V
.end method

.method public abstract g(Lio/sentry/q2;Lio/sentry/H;)Lio/sentry/protocol/x;
.end method

.method public abstract h(Ljava/lang/Throwable;Lio/sentry/h0;Ljava/lang/String;)V
.end method

.method public abstract i(Lio/sentry/f4;Lio/sentry/h4;)Lio/sentry/j0;
.end method

.method public abstract isEnabled()Z
.end method

.method public abstract j()Lio/sentry/w3;
.end method

.method public k(Lio/sentry/protocol/E;Lio/sentry/c4;Lio/sentry/H;)Lio/sentry/protocol/x;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, p1, p2, p3, v0}, Lio/sentry/a0;->u(Lio/sentry/protocol/E;Lio/sentry/c4;Lio/sentry/H;Lio/sentry/v1;)Lio/sentry/protocol/x;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public abstract l()Lio/sentry/j0;
.end method

.method public abstract m()V
.end method

.method public abstract n()V
.end method

.method public o(Lio/sentry/G1;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0, p1}, Lio/sentry/a0;->r(Lio/sentry/I1;Lio/sentry/G1;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public abstract p()Ljava/lang/Boolean;
.end method

.method public q()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract r(Lio/sentry/I1;Lio/sentry/G1;)V
.end method

.method public abstract s(Lio/sentry/x3;Lio/sentry/H;)Lio/sentry/protocol/x;
.end method

.method public abstract t()Lio/sentry/Y;
.end method

.method public abstract u(Lio/sentry/protocol/E;Lio/sentry/c4;Lio/sentry/H;Lio/sentry/v1;)Lio/sentry/protocol/x;
.end method

.method public abstract v(Lio/sentry/r1;)Lio/sentry/protocol/x;
.end method

.method public w(Lio/sentry/q2;)Lio/sentry/protocol/x;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/H;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/H;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, v0}, Lio/sentry/a0;->g(Lio/sentry/q2;Lio/sentry/H;)Lio/sentry/protocol/x;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public abstract x(Ljava/lang/String;)Lio/sentry/a0;
.end method

.method public abstract y(Lio/sentry/V2;Lio/sentry/H;)Lio/sentry/protocol/x;
.end method
