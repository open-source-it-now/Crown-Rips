.class public final synthetic Lio/sentry/C3;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/S3;


# instance fields
.field public final synthetic a:Lio/sentry/I3;

.field public final synthetic b:Lio/sentry/S3;

.field public final synthetic c:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/I3;Lio/sentry/S3;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/C3;->a:Lio/sentry/I3;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/C3;->b:Lio/sentry/S3;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/C3;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/P3;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/C3;->a:Lio/sentry/I3;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/C3;->b:Lio/sentry/S3;

    .line 4
    .line 5
    iget-object p0, p0, Lio/sentry/C3;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    invoke-static {v0, v1, p0, p1}, Lio/sentry/I3;->z(Lio/sentry/I3;Lio/sentry/S3;Ljava/util/concurrent/atomic/AtomicReference;Lio/sentry/P3;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
