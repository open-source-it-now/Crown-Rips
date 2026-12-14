.class public final synthetic Lio/sentry/android/core/internal/util/D;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/view/Window$OnFrameMetricsAvailableListener;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/internal/util/E;

.field public final synthetic b:Lio/sentry/android/core/e0;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/internal/util/E;Lio/sentry/android/core/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/internal/util/D;->a:Lio/sentry/android/core/internal/util/E;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/internal/util/D;->b:Lio/sentry/android/core/e0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFrameMetricsAvailable(Landroid/view/Window;Landroid/view/FrameMetrics;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/internal/util/D;->a:Lio/sentry/android/core/internal/util/E;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/android/core/internal/util/D;->b:Lio/sentry/android/core/e0;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2, p3}, Lio/sentry/android/core/internal/util/E;->e(Lio/sentry/android/core/internal/util/E;Lio/sentry/android/core/e0;Landroid/view/Window;Landroid/view/FrameMetrics;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
