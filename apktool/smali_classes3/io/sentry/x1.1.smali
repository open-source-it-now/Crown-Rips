.class public final Lio/sentry/x1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Lio/sentry/protocol/x;

.field private b:Lio/sentry/V3;

.field private c:Lio/sentry/V3;

.field private d:Ljava/lang/Boolean;

.field private final e:Lio/sentry/d;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    new-instance v1, Lio/sentry/protocol/x;

    invoke-direct {v1}, Lio/sentry/protocol/x;-><init>()V

    new-instance v2, Lio/sentry/V3;

    invoke-direct {v2}, Lio/sentry/V3;-><init>()V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lio/sentry/x1;-><init>(Lio/sentry/protocol/x;Lio/sentry/V3;Lio/sentry/V3;Lio/sentry/d;Ljava/lang/Boolean;)V

    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/x;Lio/sentry/V3;Lio/sentry/V3;Lio/sentry/d;Ljava/lang/Boolean;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lio/sentry/x1;->a:Lio/sentry/protocol/x;

    .line 10
    iput-object p2, p0, Lio/sentry/x1;->b:Lio/sentry/V3;

    .line 11
    iput-object p3, p0, Lio/sentry/x1;->c:Lio/sentry/V3;

    const/4 p1, 0x0

    .line 12
    invoke-static {p4, p5, p1, p1}, Lio/sentry/util/H;->e(Lio/sentry/d;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)Lio/sentry/d;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/x1;->e:Lio/sentry/d;

    .line 13
    iput-object p5, p0, Lio/sentry/x1;->d:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Lio/sentry/x1;)V
    .locals 6

    .line 2
    invoke-virtual {p1}, Lio/sentry/x1;->e()Lio/sentry/protocol/x;

    move-result-object v1

    .line 3
    invoke-virtual {p1}, Lio/sentry/x1;->d()Lio/sentry/V3;

    move-result-object v2

    .line 4
    invoke-virtual {p1}, Lio/sentry/x1;->b()Lio/sentry/V3;

    move-result-object v3

    .line 5
    invoke-virtual {p1}, Lio/sentry/x1;->a()Lio/sentry/d;

    move-result-object v4

    .line 6
    invoke-virtual {p1}, Lio/sentry/x1;->f()Ljava/lang/Boolean;

    move-result-object v5

    move-object v0, p0

    .line 7
    invoke-direct/range {v0 .. v5}, Lio/sentry/x1;-><init>(Lio/sentry/protocol/x;Lio/sentry/V3;Lio/sentry/V3;Lio/sentry/d;Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public a()Lio/sentry/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/x1;->e:Lio/sentry/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Lio/sentry/V3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/x1;->c:Lio/sentry/V3;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/Double;
    .locals 2

    .line 1
    iget-object p0, p0, Lio/sentry/x1;->e:Lio/sentry/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/sentry/d;->i()Ljava/lang/Double;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    :goto_0
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public d()Lio/sentry/V3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/x1;->b:Lio/sentry/V3;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()Lio/sentry/protocol/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/x1;->a:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/x1;->d:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public g()Lio/sentry/Q3;
    .locals 6

    .line 1
    new-instance v0, Lio/sentry/Q3;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/x1;->a:Lio/sentry/protocol/x;

    .line 4
    .line 5
    iget-object v2, p0, Lio/sentry/x1;->b:Lio/sentry/V3;

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const-string v3, "default"

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, Lio/sentry/Q3;-><init>(Lio/sentry/protocol/x;Lio/sentry/V3;Ljava/lang/String;Lio/sentry/V3;Lio/sentry/e4;)V

    .line 12
    .line 13
    .line 14
    const-string p0, "auto"

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lio/sentry/Q3;->t(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public h()Lio/sentry/c4;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/x1;->e:Lio/sentry/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/sentry/d;->J()Lio/sentry/c4;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
