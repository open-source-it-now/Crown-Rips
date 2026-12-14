.class Lcom/optimove/android/gamifywidgetsdk/i$a;
.super Landroid/webkit/WebViewClient;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/gamifywidgetsdk/i;->j()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/optimove/android/gamifywidgetsdk/i;


# direct methods
.method constructor <init>(Lcom/optimove/android/gamifywidgetsdk/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/gamifywidgetsdk/i$a;->a:Lcom/optimove/android/gamifywidgetsdk/i;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/gamifywidgetsdk/i$a;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i$a;->a:Lcom/optimove/android/gamifywidgetsdk/i;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->h(Lcom/optimove/android/gamifywidgetsdk/i;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/gamifywidgetsdk/i;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->g(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/optimove/android/gamifywidgetsdk/i$a;->a:Lcom/optimove/android/gamifywidgetsdk/i;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/optimove/android/gamifywidgetsdk/i;->f(Lcom/optimove/android/gamifywidgetsdk/i;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance p2, Lcom/optimove/android/gamifywidgetsdk/g;

    .line 8
    .line 9
    invoke-direct {p2, p0}, Lcom/optimove/android/gamifywidgetsdk/g;-><init>(Lcom/optimove/android/gamifywidgetsdk/i$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 0

    .line 1
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/optimove/android/gamifywidgetsdk/i$a;->a:Lcom/optimove/android/gamifywidgetsdk/i;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/optimove/android/gamifywidgetsdk/i;->f(Lcom/optimove/android/gamifywidgetsdk/i;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i$a;->a:Lcom/optimove/android/gamifywidgetsdk/i;

    .line 14
    .line 15
    new-instance p2, Lcom/optimove/android/gamifywidgetsdk/h;

    .line 16
    .line 17
    invoke-direct {p2, p0}, Lcom/optimove/android/gamifywidgetsdk/h;-><init>(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
