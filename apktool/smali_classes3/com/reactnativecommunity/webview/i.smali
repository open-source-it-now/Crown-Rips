.class public final synthetic Lcom/reactnativecommunity/webview/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/webkit/DownloadListener;


# instance fields
.field public final synthetic a:Lcom/reactnativecommunity/webview/d;

.field public final synthetic b:Lcom/reactnativecommunity/webview/j;


# direct methods
.method public synthetic constructor <init>(Lcom/reactnativecommunity/webview/d;Lcom/reactnativecommunity/webview/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/reactnativecommunity/webview/i;->a:Lcom/reactnativecommunity/webview/d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/reactnativecommunity/webview/i;->b:Lcom/reactnativecommunity/webview/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onDownloadStart(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/reactnativecommunity/webview/i;->a:Lcom/reactnativecommunity/webview/d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/reactnativecommunity/webview/i;->b:Lcom/reactnativecommunity/webview/j;

    .line 4
    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p4

    .line 9
    move-wide v6, p5

    .line 10
    invoke-static/range {v0 .. v7}, Lcom/reactnativecommunity/webview/j;->a(Lcom/reactnativecommunity/webview/d;Lcom/reactnativecommunity/webview/j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
