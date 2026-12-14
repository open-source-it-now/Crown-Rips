.class Lcom/optimove/android/gamifywidgetsdk/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Landroid/app/Activity;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:Ljava/lang/Runnable;

.field private final f:Landroid/app/Dialog;

.field private g:Landroid/webkit/WebView;

.field private h:Landroid/widget/ProgressBar;

.field private i:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/gamifywidgetsdk/i;->a:Landroid/app/Activity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/gamifywidgetsdk/i;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/gamifywidgetsdk/i;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/optimove/android/gamifywidgetsdk/i;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/optimove/android/gamifywidgetsdk/i;->e:Ljava/lang/Runnable;

    .line 13
    .line 14
    new-instance p2, Landroid/app/Dialog;

    .line 15
    .line 16
    const p3, 0x1030011

    .line 17
    .line 18
    .line 19
    invoke-direct {p2, p1, p3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Lcom/optimove/android/gamifywidgetsdk/i;->f:Landroid/app/Dialog;

    .line 23
    .line 24
    const-string p3, "layout_inflater"

    .line 25
    .line 26
    invoke-virtual {p1, p3}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroid/view/LayoutInflater;

    .line 31
    .line 32
    sget p3, LU5/j;->a:I

    .line 33
    .line 34
    const/4 p4, 0x0

    .line 35
    invoke-virtual {p1, p3, p4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p3, Landroid/widget/RelativeLayout$LayoutParams;

    .line 40
    .line 41
    const/4 p4, -0x1

    .line 42
    invoke-direct {p3, p4, p4}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p1, p3}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 46
    .line 47
    .line 48
    sget p1, LU5/i;->c:I

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Landroid/webkit/WebView;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 57
    .line 58
    sget p1, LU5/i;->b:I

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Landroid/widget/ProgressBar;

    .line 65
    .line 66
    iput-object p1, p0, Lcom/optimove/android/gamifywidgetsdk/i;->h:Landroid/widget/ProgressBar;

    .line 67
    .line 68
    sget p1, LU5/i;->a:I

    .line 69
    .line 70
    invoke-virtual {p2, p1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Landroid/widget/TextView;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/optimove/android/gamifywidgetsdk/i;->i:Landroid/widget/TextView;

    .line 77
    .line 78
    invoke-direct {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->j()V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/gamifywidgetsdk/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->a:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/gamifywidgetsdk/e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/optimove/android/gamifywidgetsdk/e;-><init>(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/gamifywidgetsdk/i;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->k()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->e:Ljava/lang/Runnable;

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/gamifywidgetsdk/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->n()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/optimove/android/gamifywidgetsdk/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->l()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/optimove/android/gamifywidgetsdk/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->a:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/gamifywidgetsdk/f;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/optimove/android/gamifywidgetsdk/f;-><init>(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method static synthetic f(Lcom/optimove/android/gamifywidgetsdk/i;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->a:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic g(Lcom/optimove/android/gamifywidgetsdk/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->p()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic h(Lcom/optimove/android/gamifywidgetsdk/i;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->h:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method private i()Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "type"

    .line 7
    .line 8
    const-string v2, "INIT"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/optimove/android/gamifywidgetsdk/i;->c:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v2, "userId"

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->d:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    const-string v1, "token"

    .line 27
    .line 28
    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    return-object p0

    .line 36
    :catch_0
    const-string p0, "{\"type\":\"INIT\"}"

    .line 37
    .line 38
    return-object p0
.end method

.method private j()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setLoadWithOverviewMode(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setUseWideViewPort(Z)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 21
    .line 22
    new-instance v1, Lcom/optimove/android/gamifywidgetsdk/a;

    .line 23
    .line 24
    new-instance v2, Lcom/optimove/android/gamifywidgetsdk/b;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/optimove/android/gamifywidgetsdk/b;-><init>(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Lcom/optimove/android/gamifywidgetsdk/c;

    .line 30
    .line 31
    invoke-direct {v3, p0}, Lcom/optimove/android/gamifywidgetsdk/c;-><init>(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v1, v2, v3}, Lcom/optimove/android/gamifywidgetsdk/a;-><init>(Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    const-string v2, "AndroidBridge"

    .line 38
    .line 39
    invoke-virtual {v0, v1, v2}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 43
    .line 44
    new-instance v1, Lcom/optimove/android/gamifywidgetsdk/i$a;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lcom/optimove/android/gamifywidgetsdk/i$a;-><init>(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private k()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private l()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->f:Landroid/app/Dialog;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->f:Landroid/app/Dialog;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private m(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string p0, "token"

    .line 2
    .line 3
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const-string p1, "[REDACTED]"

    .line 15
    .line 16
    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object p0

    .line 24
    :catch_0
    const-string p0, "[unparseable]"

    .line 25
    .line 26
    return-object p0
.end method

.method private n()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/gamifywidgetsdk/i;->i()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "sending INIT: "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/optimove/android/gamifywidgetsdk/i;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "Optimove Gamify"

    .line 27
    .line 28
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "window.postMessage("

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, ", \'*\');"

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {p0, v0, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private p()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->h:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->i:Landroid/widget/TextView;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->f:Landroid/app/Dialog;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/gamifywidgetsdk/d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/optimove/android/gamifywidgetsdk/d;-><init>(Lcom/optimove/android/gamifywidgetsdk/i;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->g:Landroid/webkit/WebView;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/optimove/android/gamifywidgetsdk/i;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/optimove/android/gamifywidgetsdk/i;->f:Landroid/app/Dialog;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
