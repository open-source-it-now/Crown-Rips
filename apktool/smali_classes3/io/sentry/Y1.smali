.class public final Lio/sentry/Y1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/W1;


# instance fields
.field private final a:Lio/sentry/U1;


# direct methods
.method public constructor <init>(Lio/sentry/U1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "SendFireAndForgetDirPath is required"

    .line 5
    .line 6
    invoke-static {p1, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lio/sentry/U1;

    .line 11
    .line 12
    iput-object p1, p0, Lio/sentry/Y1;->a:Lio/sentry/U1;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public c(Lio/sentry/a0;Lio/sentry/w3;)Lio/sentry/T1;
    .locals 10

    .line 1
    const-string v0, "Scopes are required"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "SentryOptions is required"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lio/sentry/Y1;->a:Lio/sentry/U1;

    .line 12
    .line 13
    invoke-interface {v0}, Lio/sentry/U1;->a()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p2}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {p0, v0, v1}, Lio/sentry/W1;->d(Ljava/lang/String;Lio/sentry/ILogger;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v2, Lio/sentry/o1;

    .line 31
    .line 32
    invoke-virtual {p2}, Lio/sentry/w3;->getEnvelopeReader()Lio/sentry/P;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {p2}, Lio/sentry/w3;->getSerializer()Lio/sentry/f0;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {p2}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {p2}, Lio/sentry/w3;->getFlushTimeoutMillis()J

    .line 45
    .line 46
    .line 47
    move-result-wide v7

    .line 48
    invoke-virtual {p2}, Lio/sentry/w3;->getMaxQueueSize()I

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    move-object v3, p1

    .line 53
    invoke-direct/range {v2 .. v9}, Lio/sentry/o1;-><init>(Lio/sentry/a0;Lio/sentry/P;Lio/sentry/f0;Lio/sentry/ILogger;JI)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p0, v2, v0, p1}, Lio/sentry/W1;->a(Lio/sentry/t;Ljava/lang/String;Lio/sentry/ILogger;)Lio/sentry/T1;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :cond_1
    :goto_0
    invoke-virtual {p2}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    sget-object p1, Lio/sentry/f3;->ERROR:Lio/sentry/f3;

    .line 70
    .line 71
    const/4 p2, 0x0

    .line 72
    new-array p2, p2, [Ljava/lang/Object;

    .line 73
    .line 74
    const-string v0, "No outbox dir path is defined in options."

    .line 75
    .line 76
    invoke-interface {p0, p1, v0, p2}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const/4 p0, 0x0

    .line 80
    return-object p0
.end method
