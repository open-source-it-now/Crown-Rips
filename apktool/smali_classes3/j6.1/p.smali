.class public Lj6/p;
.super Lcom/facebook/react/S;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/S;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c()LO3/a;
    .locals 1

    .line 1
    new-instance v0, Lj6/p$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lj6/p$a;-><init>(Lj6/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getModule(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;
    .locals 0

    .line 1
    const-string p0, "OptimoveReactNative"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    new-instance p0, Lcom/optimove/reactnative/OptimoveReactNativeModule;

    .line 10
    .line 11
    invoke-direct {p0, p2}, Lcom/optimove/reactnative/OptimoveReactNativeModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method
