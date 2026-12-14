.class public final Lio/sentry/z0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/k1;


# instance fields
.field private final a:Lio/sentry/vendor/gson/stream/c;

.field private final b:Lio/sentry/y0;


# direct methods
.method public constructor <init>(Ljava/io/Writer;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/sentry/vendor/gson/stream/c;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lio/sentry/vendor/gson/stream/c;-><init>(Ljava/io/Writer;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 10
    .line 11
    new-instance p1, Lio/sentry/y0;

    .line 12
    .line 13
    invoke-direct {p1, p2}, Lio/sentry/y0;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lio/sentry/z0;->b:Lio/sentry/y0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Boolean;)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->v1(Ljava/lang/Boolean;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public B(Ljava/lang/Number;)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->H1(Ljava/lang/Number;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public C(Ljava/lang/String;)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->I1(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public D(Z)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->J1(Z)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic a(J)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/z0;->x(J)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic b(D)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/z0;->v(D)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/z0;->C(Ljava/lang/String;)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public d()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/sentry/vendor/gson/stream/c;->v()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic e(Z)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/z0;->D(Z)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public f(Ljava/lang/String;)Lio/sentry/k1;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->A(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public g(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/sentry/vendor/gson/stream/c;->g1(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic h(Ljava/lang/Number;)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/z0;->B(Ljava/lang/Number;)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic i(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/z0;->y(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic j(Ljava/lang/Boolean;)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/z0;->A(Ljava/lang/Boolean;)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic k()Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/z0;->t()Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic l(Ljava/lang/String;)Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/z0;->s(Ljava/lang/String;)Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public m(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/sentry/vendor/gson/stream/c;->m(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n()Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->h()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public o()Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->i()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public p()Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->o()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic q()Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/z0;->r()Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public r()Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->p()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public s(Ljava/lang/String;)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lio/sentry/vendor/gson/stream/c;->B(Ljava/lang/String;)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public t()Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/vendor/gson/stream/c;->U()Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic u()Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/z0;->o()Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public v(D)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lio/sentry/vendor/gson/stream/c;->m1(D)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic w()Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/z0;->p()Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public x(J)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->a:Lio/sentry/vendor/gson/stream/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lio/sentry/vendor/gson/stream/c;->q1(J)Lio/sentry/vendor/gson/stream/c;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public y(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/z0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z0;->b:Lio/sentry/y0;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lio/sentry/y0;->a(Lio/sentry/k1;Lio/sentry/ILogger;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic z()Lio/sentry/k1;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/z0;->n()Lio/sentry/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
