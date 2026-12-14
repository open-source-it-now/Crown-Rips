.class public Lio/sentry/Q3;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/B0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/Q3$a;
    }
.end annotation


# instance fields
.field private final a:Lio/sentry/protocol/x;

.field private final b:Lio/sentry/V3;

.field private c:Lio/sentry/V3;

.field private transient d:Lio/sentry/e4;

.field protected e:Ljava/lang/String;

.field protected f:Ljava/lang/String;

.field protected i:Lio/sentry/X3;

.field protected n:Ljava/util/Map;

.field protected o:Ljava/lang/String;

.field protected p:Ljava/util/Map;

.field private q:Ljava/util/Map;

.field private r:Lio/sentry/o0;

.field protected s:Lio/sentry/d;

.field protected t:Lio/sentry/featureflags/b;

.field private u:Lio/sentry/protocol/x;


# direct methods
.method public constructor <init>(Lio/sentry/Q3;)V
    .locals 1

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/Q3;->n:Ljava/util/Map;

    .line 25
    const-string v0, "manual"

    iput-object v0, p0, Lio/sentry/Q3;->o:Ljava/lang/String;

    .line 26
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    .line 27
    sget-object v0, Lio/sentry/o0;->SENTRY:Lio/sentry/o0;

    iput-object v0, p0, Lio/sentry/Q3;->r:Lio/sentry/o0;

    .line 28
    invoke-static {}, Lio/sentry/featureflags/d;->a()Lio/sentry/featureflags/b;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/Q3;->t:Lio/sentry/featureflags/b;

    .line 29
    sget-object v0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    iput-object v0, p0, Lio/sentry/Q3;->u:Lio/sentry/protocol/x;

    .line 30
    iget-object v0, p1, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    iput-object v0, p0, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 31
    iget-object v0, p1, Lio/sentry/Q3;->b:Lio/sentry/V3;

    iput-object v0, p0, Lio/sentry/Q3;->b:Lio/sentry/V3;

    .line 32
    iget-object v0, p1, Lio/sentry/Q3;->c:Lio/sentry/V3;

    iput-object v0, p0, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 33
    iget-object v0, p1, Lio/sentry/Q3;->d:Lio/sentry/e4;

    invoke-virtual {p0, v0}, Lio/sentry/Q3;->u(Lio/sentry/e4;)V

    .line 34
    iget-object v0, p1, Lio/sentry/Q3;->e:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/Q3;->e:Ljava/lang/String;

    .line 35
    iget-object v0, p1, Lio/sentry/Q3;->f:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 36
    iget-object v0, p1, Lio/sentry/Q3;->i:Lio/sentry/X3;

    iput-object v0, p0, Lio/sentry/Q3;->i:Lio/sentry/X3;

    .line 37
    iget-object v0, p1, Lio/sentry/Q3;->n:Ljava/util/Map;

    invoke-static {v0}, Lio/sentry/util/c;->b(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 38
    iput-object v0, p0, Lio/sentry/Q3;->n:Ljava/util/Map;

    .line 39
    :cond_0
    iget-object v0, p1, Lio/sentry/Q3;->q:Ljava/util/Map;

    .line 40
    invoke-static {v0}, Lio/sentry/util/c;->b(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 41
    iput-object v0, p0, Lio/sentry/Q3;->q:Ljava/util/Map;

    .line 42
    :cond_1
    iget-object v0, p1, Lio/sentry/Q3;->s:Lio/sentry/d;

    iput-object v0, p0, Lio/sentry/Q3;->s:Lio/sentry/d;

    .line 43
    iget-object p1, p1, Lio/sentry/Q3;->p:Ljava/util/Map;

    invoke-static {p1}, Lio/sentry/util/c;->b(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 44
    iput-object p1, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    :cond_2
    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/x;Lio/sentry/V3;Lio/sentry/V3;Ljava/lang/String;Ljava/lang/String;Lio/sentry/e4;Lio/sentry/X3;Ljava/lang/String;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/Q3;->n:Ljava/util/Map;

    .line 5
    const-string v0, "manual"

    iput-object v0, p0, Lio/sentry/Q3;->o:Ljava/lang/String;

    .line 6
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    .line 7
    sget-object v0, Lio/sentry/o0;->SENTRY:Lio/sentry/o0;

    iput-object v0, p0, Lio/sentry/Q3;->r:Lio/sentry/o0;

    .line 8
    invoke-static {}, Lio/sentry/featureflags/d;->a()Lio/sentry/featureflags/b;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/Q3;->t:Lio/sentry/featureflags/b;

    .line 9
    sget-object v0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    iput-object v0, p0, Lio/sentry/Q3;->u:Lio/sentry/protocol/x;

    .line 10
    const-string v0, "traceId is required"

    invoke-static {p1, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/protocol/x;

    iput-object p1, p0, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 11
    const-string p1, "spanId is required"

    invoke-static {p2, p1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/V3;

    iput-object p1, p0, Lio/sentry/Q3;->b:Lio/sentry/V3;

    .line 12
    const-string p1, "operation is required"

    invoke-static {p4, p1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lio/sentry/Q3;->e:Ljava/lang/String;

    .line 13
    iput-object p3, p0, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 14
    iput-object p5, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 15
    iput-object p7, p0, Lio/sentry/Q3;->i:Lio/sentry/X3;

    .line 16
    iput-object p8, p0, Lio/sentry/Q3;->o:Ljava/lang/String;

    .line 17
    invoke-virtual {p0, p6}, Lio/sentry/Q3;->u(Lio/sentry/e4;)V

    .line 18
    invoke-static {}, Lio/sentry/Q1;->z()Lio/sentry/Q1;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/Q1;->j()Lio/sentry/w3;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/w3;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object p1

    .line 19
    iget-object p2, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    .line 20
    invoke-interface {p1}, Lio/sentry/util/thread/a;->b()J

    move-result-wide p3

    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p3

    .line 21
    const-string p4, "thread.id"

    invoke-interface {p2, p4, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    iget-object p0, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    const-string p2, "thread.name"

    invoke-interface {p1}, Lio/sentry/util/thread/a;->a()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/x;Lio/sentry/V3;Ljava/lang/String;Lio/sentry/V3;Lio/sentry/e4;)V
    .locals 9

    const/4 v7, 0x0

    .line 2
    const-string v8, "manual"

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v3, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v8}, Lio/sentry/Q3;-><init>(Lio/sentry/protocol/x;Lio/sentry/V3;Lio/sentry/V3;Ljava/lang/String;Ljava/lang/String;Lio/sentry/e4;Lio/sentry/X3;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 6

    .line 1
    new-instance v1, Lio/sentry/protocol/x;

    invoke-direct {v1}, Lio/sentry/protocol/x;-><init>()V

    new-instance v2, Lio/sentry/V3;

    invoke-direct {v2}, Lio/sentry/V3;-><init>()V

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, Lio/sentry/Q3;-><init>(Lio/sentry/protocol/x;Lio/sentry/V3;Ljava/lang/String;Lio/sentry/V3;Lio/sentry/e4;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Lio/sentry/V3;Lio/sentry/V3;)Lio/sentry/Q3;
    .locals 9

    .line 1
    new-instance v0, Lio/sentry/Q3;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    new-instance p3, Lio/sentry/V3;

    .line 8
    .line 9
    invoke-direct {p3}, Lio/sentry/V3;-><init>()V

    .line 10
    .line 11
    .line 12
    :cond_0
    move-object v2, p3

    .line 13
    iget-object v6, p0, Lio/sentry/Q3;->d:Lio/sentry/e4;

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const-string v8, "manual"

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    move-object v4, p1

    .line 20
    move-object v3, p2

    .line 21
    invoke-direct/range {v0 .. v8}, Lio/sentry/Q3;-><init>(Lio/sentry/protocol/x;Lio/sentry/V3;Lio/sentry/V3;Ljava/lang/String;Ljava/lang/String;Lio/sentry/e4;Lio/sentry/X3;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public b()Lio/sentry/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->s:Lio/sentry/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Lio/sentry/featureflags/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->t:Lio/sentry/featureflags/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()Lio/sentry/o0;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->r:Lio/sentry/o0;

    .line 2
    .line 3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lio/sentry/Q3;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lio/sentry/Q3;

    .line 12
    .line 13
    iget-object v1, p0, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 14
    .line 15
    iget-object v3, p1, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 16
    .line 17
    invoke-virtual {v1, v3}, Lio/sentry/protocol/x;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object v1, p0, Lio/sentry/Q3;->b:Lio/sentry/V3;

    .line 24
    .line 25
    iget-object v3, p1, Lio/sentry/Q3;->b:Lio/sentry/V3;

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Lio/sentry/V3;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 34
    .line 35
    iget-object v3, p1, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 36
    .line 37
    invoke-static {v1, v3}, Lio/sentry/util/w;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    iget-object v1, p0, Lio/sentry/Q3;->e:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, p1, Lio/sentry/Q3;->e:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    iget-object v1, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, p1, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v1, v3}, Lio/sentry/util/w;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Lio/sentry/Q3;->n()Lio/sentry/X3;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p1}, Lio/sentry/Q3;->n()Lio/sentry/X3;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p0, p1, :cond_2

    .line 72
    .line 73
    return v0

    .line 74
    :cond_2
    return v2
.end method

.method public f()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public h()Lio/sentry/V3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 6

    .line 1
    iget-object v0, p0, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/Q3;->b:Lio/sentry/V3;

    .line 4
    .line 5
    iget-object v2, p0, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 6
    .line 7
    iget-object v3, p0, Lio/sentry/Q3;->e:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0}, Lio/sentry/Q3;->n()Lio/sentry/X3;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lio/sentry/util/w;->b([Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public i()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->d:Lio/sentry/e4;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lio/sentry/e4;->b()Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public j()Lio/sentry/protocol/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->u:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public k()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->d:Lio/sentry/e4;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lio/sentry/e4;->e()Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public l()Lio/sentry/e4;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->d:Lio/sentry/e4;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Lio/sentry/V3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->b:Lio/sentry/V3;

    .line 2
    .line 3
    return-object p0
.end method

.method public n()Lio/sentry/X3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->i:Lio/sentry/X3;

    .line 2
    .line 3
    return-object p0
.end method

.method public o()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->n:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public p()Lio/sentry/protocol/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public q(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    iget-object p0, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    iget-object p0, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public r(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public s(Lio/sentry/o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/Q3;->r:Lio/sentry/o0;

    .line 2
    .line 3
    return-void
.end method

.method public serialize(Lio/sentry/k1;Lio/sentry/ILogger;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lio/sentry/k1;->u()Lio/sentry/k1;

    .line 2
    .line 3
    .line 4
    const-string v0, "trace_id"

    .line 5
    .line 6
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lio/sentry/Q3;->a:Lio/sentry/protocol/x;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Lio/sentry/protocol/x;->serialize(Lio/sentry/k1;Lio/sentry/ILogger;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "span_id"

    .line 15
    .line 16
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lio/sentry/Q3;->b:Lio/sentry/V3;

    .line 20
    .line 21
    invoke-virtual {v0, p1, p2}, Lio/sentry/V3;->serialize(Lio/sentry/k1;Lio/sentry/ILogger;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const-string v0, "parent_span_id"

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lio/sentry/Q3;->c:Lio/sentry/V3;

    .line 34
    .line 35
    invoke-virtual {v0, p1, p2}, Lio/sentry/V3;->serialize(Lio/sentry/k1;Lio/sentry/ILogger;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    const-string v0, "op"

    .line 39
    .line 40
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lio/sentry/Q3;->e:Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {v0, v1}, Lio/sentry/k1;->c(Ljava/lang/String;)Lio/sentry/k1;

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    const-string v0, "description"

    .line 54
    .line 55
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p0, Lio/sentry/Q3;->f:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Lio/sentry/k1;->c(Ljava/lang/String;)Lio/sentry/k1;

    .line 62
    .line 63
    .line 64
    :cond_1
    invoke-virtual {p0}, Lio/sentry/Q3;->n()Lio/sentry/X3;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    const-string v0, "status"

    .line 71
    .line 72
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0}, Lio/sentry/Q3;->n()Lio/sentry/X3;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v0, p2, v1}, Lio/sentry/k1;->i(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/k1;

    .line 81
    .line 82
    .line 83
    :cond_2
    iget-object v0, p0, Lio/sentry/Q3;->o:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    const-string v0, "origin"

    .line 88
    .line 89
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lio/sentry/Q3;->o:Ljava/lang/String;

    .line 94
    .line 95
    invoke-interface {v0, p2, v1}, Lio/sentry/k1;->i(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/k1;

    .line 96
    .line 97
    .line 98
    :cond_3
    iget-object v0, p0, Lio/sentry/Q3;->n:Ljava/util/Map;

    .line 99
    .line 100
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_4

    .line 105
    .line 106
    const-string v0, "tags"

    .line 107
    .line 108
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-object v1, p0, Lio/sentry/Q3;->n:Ljava/util/Map;

    .line 113
    .line 114
    invoke-interface {v0, p2, v1}, Lio/sentry/k1;->i(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/k1;

    .line 115
    .line 116
    .line 117
    :cond_4
    iget-object v0, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    .line 118
    .line 119
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_5

    .line 124
    .line 125
    const-string v0, "data"

    .line 126
    .line 127
    invoke-interface {p1, v0}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v1, p0, Lio/sentry/Q3;->p:Ljava/util/Map;

    .line 132
    .line 133
    invoke-interface {v0, p2, v1}, Lio/sentry/k1;->i(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/k1;

    .line 134
    .line 135
    .line 136
    :cond_5
    iget-object v0, p0, Lio/sentry/Q3;->q:Ljava/util/Map;

    .line 137
    .line 138
    if-eqz v0, :cond_6

    .line 139
    .line 140
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_6

    .line 153
    .line 154
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Ljava/lang/String;

    .line 159
    .line 160
    iget-object v2, p0, Lio/sentry/Q3;->q:Ljava/util/Map;

    .line 161
    .line 162
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-interface {p1, v1}, Lio/sentry/k1;->l(Ljava/lang/String;)Lio/sentry/k1;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-interface {v1, p2, v2}, Lio/sentry/k1;->i(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/k1;

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_6
    invoke-interface {p1}, Lio/sentry/k1;->q()Lio/sentry/k1;

    .line 175
    .line 176
    .line 177
    return-void
.end method

.method public t(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/Q3;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public u(Lio/sentry/e4;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/Q3;->d:Lio/sentry/e4;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/Q3;->s:Lio/sentry/d;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lio/sentry/d;->G(Lio/sentry/e4;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public v(Lio/sentry/X3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/Q3;->i:Lio/sentry/X3;

    .line 2
    .line 3
    return-void
.end method

.method public w(Ljava/util/Map;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/Q3;->q:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method
