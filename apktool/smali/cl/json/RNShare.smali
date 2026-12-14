.class public Lcl/json/RNShare;
.super Lcl/json/NativeRNShareSpec;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final delegate:Lcl/json/a;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcl/json/NativeRNShareSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcl/json/a;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lcl/json/a;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcl/json/RNShare;->delegate:Lcl/json/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RNShare"

    .line 2
    .line 3
    return-object p0
.end method

.method public getTypedExportedConstants()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcl/json/RNShare;->delegate:Lcl/json/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcl/json/a;->a()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public isBase64File(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcl/json/RNShare;->delegate:Lcl/json/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcl/json/a;->b(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public isPackageInstalled(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcl/json/RNShare;->delegate:Lcl/json/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcl/json/a;->c(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public open(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcl/json/RNShare;->delegate:Lcl/json/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcl/json/a;->e(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public shareSingle(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcl/json/RNShare;->delegate:Lcl/json/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcl/json/a;->f(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
