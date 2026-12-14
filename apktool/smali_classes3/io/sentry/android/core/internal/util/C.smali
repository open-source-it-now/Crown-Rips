.class public final synthetic Lio/sentry/android/core/internal/util/C;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/internal/util/E;

.field public final synthetic b:Lio/sentry/ILogger;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/internal/util/E;Lio/sentry/ILogger;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/internal/util/C;->a:Lio/sentry/android/core/internal/util/E;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/internal/util/C;->b:Lio/sentry/ILogger;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/internal/util/C;->a:Lio/sentry/android/core/internal/util/E;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/android/core/internal/util/C;->b:Lio/sentry/ILogger;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lio/sentry/android/core/internal/util/E;->a(Lio/sentry/android/core/internal/util/E;Lio/sentry/ILogger;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
