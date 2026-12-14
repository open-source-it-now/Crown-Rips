.class public final synthetic Lio/sentry/M3;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/sentry/ShutdownHookIntegration;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/ShutdownHookIntegration;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/M3;->a:Lio/sentry/ShutdownHookIntegration;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/M3;->a:Lio/sentry/ShutdownHookIntegration;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/ShutdownHookIntegration;->g(Lio/sentry/ShutdownHookIntegration;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
