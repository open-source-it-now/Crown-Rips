.class public final synthetic Lj6/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;


# instance fields
.field public final synthetic a:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj6/l;->a:Lcom/facebook/react/bridge/Promise;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run(Lcom/optimove/android/optimobile/InAppInboxSummary;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lj6/l;->a:Lcom/facebook/react/bridge/Promise;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/optimove/reactnative/OptimoveReactNativeModule;->b(Lcom/facebook/react/bridge/Promise;Lcom/optimove/android/optimobile/InAppInboxSummary;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
