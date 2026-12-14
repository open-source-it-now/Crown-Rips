.class public final Lio/sentry/q2;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lio/sentry/r2;

.field private final b:Ljava/lang/Iterable;


# direct methods
.method public constructor <init>(Lio/sentry/protocol/x;Lio/sentry/protocol/r;Lio/sentry/T2;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    const-string v0, "SentryEnvelopeItem is required."

    invoke-static {p3, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/sentry/r2;

    invoke-direct {v0, p1, p2}, Lio/sentry/r2;-><init>(Lio/sentry/protocol/x;Lio/sentry/protocol/r;)V

    iput-object v0, p0, Lio/sentry/q2;->a:Lio/sentry/r2;

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    iput-object p1, p0, Lio/sentry/q2;->b:Ljava/lang/Iterable;

    return-void
.end method

.method public constructor <init>(Lio/sentry/r2;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "SentryEnvelopeHeader is required."

    invoke-static {p1, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/r2;

    iput-object p1, p0, Lio/sentry/q2;->a:Lio/sentry/r2;

    .line 3
    const-string p1, "SentryEnvelope items are required."

    invoke-static {p2, p1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    iput-object p1, p0, Lio/sentry/q2;->b:Ljava/lang/Iterable;

    return-void
.end method

.method public static a(Lio/sentry/f0;Lio/sentry/L3;Lio/sentry/protocol/r;)Lio/sentry/q2;
    .locals 2

    .line 1
    const-string v0, "Serializer is required."

    .line 2
    .line 3
    invoke-static {p0, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "session is required."

    .line 7
    .line 8
    invoke-static {p1, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lio/sentry/q2;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p0, p1}, Lio/sentry/T2;->K(Lio/sentry/f0;Lio/sentry/L3;)Lio/sentry/T2;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, v1, p2, p0}, Lio/sentry/q2;-><init>(Lio/sentry/protocol/x;Lio/sentry/protocol/r;Lio/sentry/T2;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method


# virtual methods
.method public b()Lio/sentry/r2;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/q2;->a:Lio/sentry/r2;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/Iterable;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/q2;->b:Ljava/lang/Iterable;

    .line 2
    .line 3
    return-object p0
.end method
