.class public Lcom/facebook/reactnative/androidsdk/FBShareButtonManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "Lcom/facebook/share/widget/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final REACT_CLASS:Ljava/lang/String; = "RCTFBShareButton"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method protected bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/X;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/reactnative/androidsdk/FBShareButtonManager;->createViewInstance(Lcom/facebook/react/uimanager/X;)Lcom/facebook/share/widget/c;

    move-result-object p0

    return-object p0
.end method

.method protected createViewInstance(Lcom/facebook/react/uimanager/X;)Lcom/facebook/share/widget/c;
    .locals 0

    .line 2
    new-instance p0, Lcom/facebook/share/widget/c;

    invoke-direct {p0, p1}, Lcom/facebook/share/widget/c;-><init>(Landroid/content/Context;)V

    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RCTFBShareButton"

    .line 2
    .line 3
    return-object p0
.end method

.method public setShareContent(Lcom/facebook/share/widget/c;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "shareContent"
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/facebook/reactnative/androidsdk/f;->e(Lcom/facebook/react/bridge/ReadableMap;)Ls4/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lcom/facebook/share/widget/d;->setShareContent(Ls4/e;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
