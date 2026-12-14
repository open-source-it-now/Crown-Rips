.class final Lf8/f$i$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf8/f$i;->a(Lexpo/modules/webview/DomWebView;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lexpo/modules/webview/DomWebView;

.field final synthetic b:Z


# direct methods
.method constructor <init>(Lexpo/modules/webview/DomWebView;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf8/f$i$a;->a:Lexpo/modules/webview/DomWebView;

    .line 2
    .line 3
    iput-boolean p2, p0, Lf8/f$i$a;->b:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf8/f$i$a;->a:Lexpo/modules/webview/DomWebView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lexpo/modules/webview/DomWebView;->getWebView()Landroid/webkit/WebView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean p0, p0, Lf8/f$i$a;->b:Z

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
