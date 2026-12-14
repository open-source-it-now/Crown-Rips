.class Lcom/reactnativecommunity/webview/c$a;
.super Landroid/webkit/WebViewClient;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativecommunity/webview/c;->onCreateWindow(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/webkit/WebView;

.field final synthetic b:Lcom/reactnativecommunity/webview/c;


# direct methods
.method constructor <init>(Lcom/reactnativecommunity/webview/c;Landroid/webkit/WebView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/reactnativecommunity/webview/c$a;->b:Lcom/reactnativecommunity/webview/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/reactnativecommunity/webview/c$a;->a:Landroid/webkit/WebView;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "targetUrl"

    .line 6
    .line 7
    invoke-interface {p1, v0, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, Lcom/reactnativecommunity/webview/c$a;->a:Landroid/webkit/WebView;

    .line 11
    .line 12
    move-object v0, p2

    .line 13
    check-cast v0, Lcom/reactnativecommunity/webview/d;

    .line 14
    .line 15
    new-instance v1, Lm6/i;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/reactnativecommunity/webview/c$a;->a:Landroid/webkit/WebView;

    .line 18
    .line 19
    invoke-static {p0}, Lcom/reactnativecommunity/webview/o;->a(Landroid/webkit/WebView;)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-direct {v1, p0, p1}, Lm6/i;-><init>(ILcom/facebook/react/bridge/WritableMap;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p2, v1}, Lcom/reactnativecommunity/webview/d;->g(Landroid/webkit/WebView;Lf4/e;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0
.end method
