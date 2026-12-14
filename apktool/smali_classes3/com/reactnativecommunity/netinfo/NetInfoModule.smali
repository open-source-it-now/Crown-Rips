.class public Lcom/reactnativecommunity/netinfo/NetInfoModule;
.super Lcom/reactnativecommunity/netinfo/NativeRNCNetInfoSpec;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private implementation:Lcom/reactnativecommunity/netinfo/d;


# direct methods
.method constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/reactnativecommunity/netinfo/NativeRNCNetInfoSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/reactnativecommunity/netinfo/d;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lcom/reactnativecommunity/netinfo/d;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/reactnativecommunity/netinfo/NetInfoModule;->implementation:Lcom/reactnativecommunity/netinfo/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public addListener(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/NetInfoModule;->implementation:Lcom/reactnativecommunity/netinfo/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/netinfo/d;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public configure(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    return-void
.end method

.method public getCurrentState(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/NetInfoModule;->implementation:Lcom/reactnativecommunity/netinfo/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/netinfo/d;->c(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RNCNetInfo"

    .line 2
    .line 3
    return-object p0
.end method

.method public initialize()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/NetInfoModule;->implementation:Lcom/reactnativecommunity/netinfo/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/d;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCatalystInstanceDestroy()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/NetInfoModule;->implementation:Lcom/reactnativecommunity/netinfo/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/d;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeListeners(D)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/NetInfoModule;->implementation:Lcom/reactnativecommunity/netinfo/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/netinfo/d;->g(D)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
