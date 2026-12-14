.class public Lio/sentry/react/RNSentryOnDrawReporterManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/react/RNSentryOnDrawReporterManager$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "Lio/sentry/react/RNSentryOnDrawReporterManager$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final REACT_CLASS:Ljava/lang/String; = "RNSentryOnDrawReporter"

.field public static final TTFD_PREFIX:Ljava/lang/String; = "ttfd-"

.field public static final TTID_PREFIX:Ljava/lang/String; = "ttid-"


# instance fields
.field private final mCallerContext:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/react/RNSentryOnDrawReporterManager;->mCallerContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/X;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/react/RNSentryOnDrawReporterManager;->createViewInstance(Lcom/facebook/react/uimanager/X;)Lio/sentry/react/RNSentryOnDrawReporterManager$a;

    move-result-object p0

    return-object p0
.end method

.method protected createViewInstance(Lcom/facebook/react/uimanager/X;)Lio/sentry/react/RNSentryOnDrawReporterManager$a;
    .locals 2

    .line 2
    new-instance p1, Lio/sentry/react/RNSentryOnDrawReporterManager$a;

    iget-object p0, p0, Lio/sentry/react/RNSentryOnDrawReporterManager;->mCallerContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v0, Lio/sentry/android/core/e0;

    new-instance v1, Lio/sentry/android/core/z;

    invoke-direct {v1}, Lio/sentry/android/core/z;-><init>()V

    invoke-direct {v0, v1}, Lio/sentry/android/core/e0;-><init>(Lio/sentry/ILogger;)V

    invoke-direct {p1, p0, v0}, Lio/sentry/react/RNSentryOnDrawReporterManager$a;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lio/sentry/android/core/e0;)V

    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RNSentryOnDrawReporter"

    .line 2
    .line 3
    return-object p0
.end method

.method public setFullDisplay(Lio/sentry/react/RNSentryOnDrawReporterManager$a;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        defaultBoolean = false
        name = "fullDisplay"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lio/sentry/react/RNSentryOnDrawReporterManager$a;->setFullDisplay(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setInitialDisplay(Lio/sentry/react/RNSentryOnDrawReporterManager$a;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        defaultBoolean = false
        name = "initialDisplay"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lio/sentry/react/RNSentryOnDrawReporterManager$a;->setInitialDisplay(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setParentSpanId(Lio/sentry/react/RNSentryOnDrawReporterManager$a;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "parentSpanId"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lio/sentry/react/RNSentryOnDrawReporterManager$a;->setParentSpanId(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
