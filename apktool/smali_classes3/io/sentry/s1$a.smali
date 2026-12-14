.class public final Lio/sentry/s1$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/r0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/s1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lio/sentry/j1;Lio/sentry/ILogger;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/s1$a;->b(Lio/sentry/j1;Lio/sentry/ILogger;)Lio/sentry/s1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public b(Lio/sentry/j1;Lio/sentry/ILogger;)Lio/sentry/s1;
    .locals 3

    .line 1
    invoke-interface {p1}, Lio/sentry/j1;->u()V

    .line 2
    .line 3
    .line 4
    new-instance p0, Lio/sentry/s1;

    .line 5
    .line 6
    invoke-direct {p0}, Lio/sentry/s1;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Lio/sentry/j1;->peek()Lio/sentry/vendor/gson/stream/b;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    .line 15
    .line 16
    if-ne v1, v2, :cond_3

    .line 17
    .line 18
    invoke-interface {p1}, Lio/sentry/j1;->z0()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const-string v2, "profiler_id"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-interface {p1, p2, v0, v1}, Lio/sentry/j1;->p0(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance v1, Lio/sentry/protocol/x$a;

    .line 45
    .line 46
    invoke-direct {v1}, Lio/sentry/protocol/x$a;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, p2, v1}, Lio/sentry/j1;->d1(Lio/sentry/ILogger;Lio/sentry/r0;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lio/sentry/protocol/x;

    .line 54
    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    invoke-static {p0, v1}, Lio/sentry/s1;->a(Lio/sentry/s1;Lio/sentry/protocol/x;)Lio/sentry/protocol/x;

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-virtual {p0, v0}, Lio/sentry/s1;->b(Ljava/util/Map;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1}, Lio/sentry/j1;->q()V

    .line 65
    .line 66
    .line 67
    return-object p0
.end method
