.class public final synthetic Lio/sentry/util/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/util/p$a;


# instance fields
.field public final synthetic a:Lio/sentry/util/s;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lio/sentry/ILogger;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/util/s;Ljava/lang/String;Lio/sentry/ILogger;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/util/r;->a:Lio/sentry/util/s;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/util/r;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/util/r;->c:Lio/sentry/ILogger;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/util/r;->a:Lio/sentry/util/s;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/util/r;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lio/sentry/util/r;->c:Lio/sentry/ILogger;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lio/sentry/util/s;->b(Lio/sentry/util/s;Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
