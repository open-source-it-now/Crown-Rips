.class public final Lio/sentry/U0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/a0;


# static fields
.field private static final b:Lio/sentry/U0;


# instance fields
.field private final a:Lio/sentry/util/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/U0;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/U0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/U0;->b:Lio/sentry/U0;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/sentry/util/p;

    .line 5
    .line 6
    new-instance v1, Lio/sentry/T0;

    .line 7
    .line 8
    invoke-direct {v1}, Lio/sentry/T0;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, Lio/sentry/util/p;-><init>(Lio/sentry/util/p$a;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lio/sentry/U0;->a:Lio/sentry/util/p;

    .line 15
    .line 16
    return-void
.end method

.method public static A()Lio/sentry/U0;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/U0;->b:Lio/sentry/U0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic z()Lio/sentry/w3;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/w3;->empty()Lio/sentry/w3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public c(Lio/sentry/e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public clone()Lio/sentry/S;
    .locals 0

    .line 2
    invoke-static {}, Lio/sentry/M0;->z()Lio/sentry/M0;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/U0;->clone()Lio/sentry/S;

    move-result-object p0

    return-object p0
.end method

.method public d()Lio/sentry/transport/z;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public f(Lio/sentry/e;Lio/sentry/H;)V
    .locals 0

    .line 1
    return-void
.end method

.method public g(Lio/sentry/q2;Lio/sentry/H;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    sget-object p0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/Throwable;Lio/sentry/h0;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public i(Lio/sentry/f4;Lio/sentry/h4;)Lio/sentry/j0;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/f1;->u()Lio/sentry/f1;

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
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public j()Lio/sentry/w3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/U0;->a:Lio/sentry/util/p;

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/sentry/util/p;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lio/sentry/w3;

    .line 8
    .line 9
    return-object p0
.end method

.method public l()Lio/sentry/j0;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public m()V
    .locals 0

    .line 1
    return-void
.end method

.method public n()V
    .locals 0

    .line 1
    return-void
.end method

.method public p()Ljava/lang/Boolean;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public q()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public r(Lio/sentry/I1;Lio/sentry/G1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public s(Lio/sentry/x3;Lio/sentry/H;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    sget-object p0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public t()Lio/sentry/Y;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/S0;->e()Lio/sentry/S0;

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
    sget-object p0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public v(Lio/sentry/r1;)Lio/sentry/protocol/x;
    .locals 0

    .line 1
    sget-object p0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public x(Ljava/lang/String;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/U0;->A()Lio/sentry/U0;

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
    sget-object p0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method
