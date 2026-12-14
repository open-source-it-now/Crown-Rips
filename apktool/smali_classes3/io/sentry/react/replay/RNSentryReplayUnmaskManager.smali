.class public Lio/sentry/react/replay/RNSentryReplayUnmaskManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/uimanager/p0;


# annotations
.annotation runtime LN3/a;
    name = "RNSentryReplayUnmask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "Lio/sentry/react/replay/c;",
        ">;",
        "Lcom/facebook/react/uimanager/p0;"
    }
.end annotation


# instance fields
.field private final delegate:Lk4/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk4/u;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lk4/u;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lk4/u;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lio/sentry/react/replay/RNSentryReplayUnmaskManager;->delegate:Lk4/u;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/X;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/react/replay/RNSentryReplayUnmaskManager;->createViewInstance(Lcom/facebook/react/uimanager/X;)Lio/sentry/react/replay/c;

    move-result-object p0

    return-object p0
.end method

.method public createViewInstance(Lcom/facebook/react/uimanager/X;)Lio/sentry/react/replay/c;
    .locals 0

    .line 2
    new-instance p0, Lio/sentry/react/replay/c;

    invoke-direct {p0, p1}, Lio/sentry/react/replay/c;-><init>(Landroid/content/Context;)V

    return-object p0
.end method

.method public getDelegate()Lcom/facebook/react/uimanager/f0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/react/uimanager/f0;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lio/sentry/react/replay/RNSentryReplayUnmaskManager;->delegate:Lk4/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RNSentryReplayUnmask"

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/o;->removeAllViews(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
