.class public Lcom/facebook/reactnative/androidsdk/FBLoginButtonManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "Lcom/facebook/reactnative/androidsdk/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final REACT_CLASS:Ljava/lang/String; = "RCTFBLoginButton"


# instance fields
.field private final mActivityEventListener:Lcom/facebook/reactnative/androidsdk/a;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/facebook/reactnative/androidsdk/a;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/facebook/reactnative/androidsdk/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/facebook/reactnative/androidsdk/FBLoginButtonManager;->mActivityEventListener:Lcom/facebook/reactnative/androidsdk/a;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->addActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/X;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/reactnative/androidsdk/FBLoginButtonManager;->createViewInstance(Lcom/facebook/react/uimanager/X;)Lcom/facebook/reactnative/androidsdk/c;

    move-result-object p0

    return-object p0
.end method

.method public createViewInstance(Lcom/facebook/react/uimanager/X;)Lcom/facebook/reactnative/androidsdk/c;
    .locals 1

    .line 2
    new-instance v0, Lcom/facebook/reactnative/androidsdk/c;

    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/FBLoginButtonManager;->mActivityEventListener:Lcom/facebook/reactnative/androidsdk/a;

    invoke-virtual {p0}, Lcom/facebook/reactnative/androidsdk/a;->a()Lcom/facebook/r;

    move-result-object p0

    invoke-direct {v0, p1, p0}, Lcom/facebook/reactnative/androidsdk/c;-><init>(Lcom/facebook/react/uimanager/X;Lcom/facebook/r;)V

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RCTFBLoginButton"

    .line 2
    .line 3
    return-object p0
.end method

.method public setDefaultAudience(Lcom/facebook/reactnative/androidsdk/c;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "defaultAudience"
    .end annotation

    .line 1
    sget-object p0, Lo3/e;->d:Lo3/e;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {p2, p0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lo3/e;->valueOf(Ljava/lang/String;)Lo3/e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :cond_0
    invoke-virtual {p1, p0}, Lcom/facebook/login/widget/d;->setDefaultAudience(Lo3/e;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setLoginBehavior(Lcom/facebook/reactnative/androidsdk/c;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "loginBehaviorAndroid"
    .end annotation

    .line 1
    sget-object p0, Lo3/u;->n:Lo3/u;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {p2, p0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lo3/u;->valueOf(Ljava/lang/String;)Lo3/u;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :cond_0
    invoke-virtual {p1, p0}, Lcom/facebook/login/widget/d;->setLoginBehavior(Lo3/u;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setPermissions(Lcom/facebook/reactnative/androidsdk/c;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "permissions"
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/facebook/reactnative/androidsdk/f;->p(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1, p0}, Lcom/facebook/login/widget/d;->setPermissions(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
