.class public interface abstract Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/bridge/JavaScriptModule;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/reactnativecommunity/webview/RNCWebViewMessagingModule;",
        "Lcom/facebook/react/bridge/JavaScriptModule;",
        "onShouldStartLoadWithRequest",
        "",
        "event",
        "Lcom/facebook/react/bridge/WritableMap;",
        "onMessage",
        "react-native-webview_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract onMessage(Lcom/facebook/react/bridge/WritableMap;)V
.end method

.method public abstract onShouldStartLoadWithRequest(Lcom/facebook/react/bridge/WritableMap;)V
.end method
