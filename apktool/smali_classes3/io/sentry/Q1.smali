.class public final Lio/sentry/Q1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/a0;


# static fields
.field private static final a:Lio/sentry/Q1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/Q1;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/Q1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/Q1;->a:Lio/sentry/Q1;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static z()Lio/sentry/Q1;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/Q1;->a:Lio/sentry/Q1;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(J)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/g2;->p(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c(Lio/sentry/e;)V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/H;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/H;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lio/sentry/Q1;->f(Lio/sentry/e;Lio/sentry/H;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public clone()Lio/sentry/S;
    .locals 0

    .line 2
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    move-result-object p0

    invoke-interface {p0}, Lio/sentry/a0;->clone()Lio/sentry/S;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/Q1;->clone()Lio/sentry/S;

    move-result-object p0

    return-object p0
.end method

.method public d()Lio/sentry/transport/z;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/a0;->d()Lio/sentry/transport/z;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public e()Z
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->G()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public f(Lio/sentry/e;Lio/sentry/H;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/g2;->h(Lio/sentry/e;Lio/sentry/H;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(Lio/sentry/q2;Lio/sentry/H;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lio/sentry/a0;->g(Lio/sentry/q2;Lio/sentry/H;)Lio/sentry/protocol/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public h(Ljava/lang/Throwable;Lio/sentry/h0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2, p3}, Lio/sentry/a0;->h(Ljava/lang/Throwable;Lio/sentry/h0;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public i(Lio/sentry/f4;Lio/sentry/h4;)Lio/sentry/j0;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/g2;->M(Lio/sentry/f4;Lio/sentry/h4;)Lio/sentry/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public isEnabled()Z
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->F()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public j()Lio/sentry/w3;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/a0;->j()Lio/sentry/w3;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public l()Lio/sentry/j0;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/a0;->l()Lio/sentry/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public m()V
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->n()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public n()V
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->L()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public p()Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->E()Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public r(Lio/sentry/I1;Lio/sentry/G1;)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/g2;->m(Lio/sentry/I1;Lio/sentry/G1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public s(Lio/sentry/x3;Lio/sentry/H;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lio/sentry/a0;->s(Lio/sentry/x3;Lio/sentry/H;)Lio/sentry/protocol/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public t()Lio/sentry/Y;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->t()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public u(Lio/sentry/protocol/E;Lio/sentry/c4;Lio/sentry/H;Lio/sentry/v1;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2, p3, p4}, Lio/sentry/a0;->u(Lio/sentry/protocol/E;Lio/sentry/c4;Lio/sentry/H;Lio/sentry/v1;)Lio/sentry/protocol/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public v(Lio/sentry/r1;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/g2;->r()Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/a0;->v(Lio/sentry/r1;)Lio/sentry/protocol/x;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public x(Ljava/lang/String;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-static {p1}, Lio/sentry/g2;->q(Ljava/lang/String;)Lio/sentry/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public y(Lio/sentry/V2;Lio/sentry/H;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lio/sentry/g2;->j(Lio/sentry/V2;Lio/sentry/H;)Lio/sentry/protocol/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
