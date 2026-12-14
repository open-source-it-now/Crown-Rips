.class Lcom/facebook/reactnative/androidsdk/c$a;
.super Lcom/facebook/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/reactnative/androidsdk/c;->K()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic f:Lcom/facebook/reactnative/androidsdk/c;


# direct methods
.method constructor <init>(Lcom/facebook/reactnative/androidsdk/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/reactnative/androidsdk/c$a;->f:Lcom/facebook/reactnative/androidsdk/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/facebook/m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected d(Lcom/facebook/a;Lcom/facebook/a;)V
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string p2, "type"

    .line 8
    .line 9
    const-string v0, "logoutFinished"

    .line 10
    .line 11
    invoke-interface {p1, p2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/facebook/reactnative/androidsdk/c$a;->f:Lcom/facebook/reactnative/androidsdk/c;

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lcom/facebook/react/bridge/ReactContext;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/facebook/reactnative/androidsdk/c$a;->f:Lcom/facebook/reactnative/androidsdk/c;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/facebook/reactnative/androidsdk/c;->I(Lcom/facebook/reactnative/androidsdk/c;)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/facebook/reactnative/androidsdk/d;

    .line 29
    .line 30
    invoke-static {p2}, Lcom/facebook/react/uimanager/b0;->e(Landroid/content/Context;)I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/c$a;->f:Lcom/facebook/reactnative/androidsdk/c;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-direct {v1, p2, p0, p1}, Lcom/facebook/reactnative/androidsdk/d;-><init>(IILcom/facebook/react/bridge/WritableMap;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->b(Lf4/e;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method
