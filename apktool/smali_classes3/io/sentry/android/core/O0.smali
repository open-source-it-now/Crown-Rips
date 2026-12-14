.class public final synthetic Lio/sentry/android/core/O0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/SendCachedEnvelopeIntegration;

.field public final synthetic b:Lio/sentry/android/core/SentryAndroidOptions;

.field public final synthetic c:Lio/sentry/a0;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/SendCachedEnvelopeIntegration;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/O0;->a:Lio/sentry/android/core/SendCachedEnvelopeIntegration;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/O0;->b:Lio/sentry/android/core/SentryAndroidOptions;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/android/core/O0;->c:Lio/sentry/a0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/O0;->a:Lio/sentry/android/core/SendCachedEnvelopeIntegration;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/O0;->b:Lio/sentry/android/core/SentryAndroidOptions;

    .line 4
    .line 5
    iget-object p0, p0, Lio/sentry/android/core/O0;->c:Lio/sentry/a0;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Lio/sentry/android/core/SendCachedEnvelopeIntegration;->c(Lio/sentry/android/core/SendCachedEnvelopeIntegration;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/a0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
