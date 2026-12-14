.class public abstract Lcom/facebook/reactnative/androidsdk/FBSDKCallbackManagerBaseJavaModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final mActivityEventListener:Lcom/facebook/reactnative/androidsdk/a;


# direct methods
.method protected constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/reactnative/androidsdk/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/facebook/reactnative/androidsdk/FBSDKCallbackManagerBaseJavaModule;->mActivityEventListener:Lcom/facebook/reactnative/androidsdk/a;

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/bridge/ReactContext;->addActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method protected getCallbackManager()Lcom/facebook/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/FBSDKCallbackManagerBaseJavaModule;->mActivityEventListener:Lcom/facebook/reactnative/androidsdk/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/reactnative/androidsdk/a;->a()Lcom/facebook/r;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
