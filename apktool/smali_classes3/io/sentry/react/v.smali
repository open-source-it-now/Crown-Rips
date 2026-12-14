.class public final synthetic Lio/sentry/react/v;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic a:Lio/sentry/p2;

.field public final synthetic b:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/p2;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/react/v;->a:Lio/sentry/p2;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/react/v;->b:Lcom/facebook/react/bridge/Promise;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/react/v;->a:Lio/sentry/p2;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/react/v;->b:Lcom/facebook/react/bridge/Promise;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lio/sentry/react/w;->b(Lio/sentry/p2;Lcom/facebook/react/bridge/Promise;J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
