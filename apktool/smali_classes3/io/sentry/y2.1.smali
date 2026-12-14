.class public final synthetic Lio/sentry/y2;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/io/File;

.field public final synthetic b:J

.field public final synthetic c:Lio/sentry/v1;

.field public final synthetic d:Lio/sentry/f0;


# direct methods
.method public synthetic constructor <init>(Ljava/io/File;JLio/sentry/v1;Lio/sentry/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/y2;->a:Ljava/io/File;

    .line 5
    .line 6
    iput-wide p2, p0, Lio/sentry/y2;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lio/sentry/y2;->c:Lio/sentry/v1;

    .line 9
    .line 10
    iput-object p5, p0, Lio/sentry/y2;->d:Lio/sentry/f0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lio/sentry/y2;->a:Ljava/io/File;

    .line 2
    .line 3
    iget-wide v1, p0, Lio/sentry/y2;->b:J

    .line 4
    .line 5
    iget-object v3, p0, Lio/sentry/y2;->c:Lio/sentry/v1;

    .line 6
    .line 7
    iget-object p0, p0, Lio/sentry/y2;->d:Lio/sentry/f0;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p0}, Lio/sentry/T2;->p(Ljava/io/File;JLio/sentry/v1;Lio/sentry/f0;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
