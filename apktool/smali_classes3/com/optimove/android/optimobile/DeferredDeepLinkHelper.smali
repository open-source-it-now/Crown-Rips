.class public Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;,
        Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;,
        Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;,
        Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;
    }
.end annotation


# static fields
.field private static continuationHandled:Ljava/util/concurrent/atomic/AtomicBoolean;

.field static nonContinuationLinkCheckedForSession:Ljava/util/concurrent/atomic/AtomicBoolean;


# instance fields
.field private cachedLink:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;

.field private installReferrerChecked:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->nonContinuationLinkCheckedForSession:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    return-void
.end method

.method constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->installReferrerChecked:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    new-instance p0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    invoke-direct {p0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    sput-object p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->continuationHandled:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V
    .locals 0

    .line 1
    invoke-virtual {p3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;->handle(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/lang/String;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method static synthetic access$200(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->checkForDeferredLinkOnClipboard(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$302(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;)Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->cachedLink:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;

    .line 2
    .line 3
    return-object p1
.end method

.method static synthetic access$400(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;Ljava/net/URL;ZLokhttp3/Response;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->handledSuccessResponse(Landroid/content/Context;Ljava/net/URL;ZLokhttp3/Response;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$500(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;Ljava/net/URL;Lokhttp3/Response;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->handleFailedResponse(Landroid/content/Context;Ljava/net/URL;Lokhttp3/Response;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$600(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->checkForDeferredLinkOnClipboardWithRetry(Landroid/content/Context;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private checkForDeferredLinkOnClipboard(Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->checkForDeferredLinkOnClipboardWithRetry(Landroid/content/Context;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private checkForDeferredLinkOnClipboardWithRetry(Landroid/content/Context;Z)V
    .locals 3

    .line 1
    const-string v0, "optimobile_prefs"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v2, "optimobile_ddl_checked"

    .line 9
    .line 10
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->getClipText(Landroid/content/Context;Z)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-interface {p2, v2, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 32
    .line 33
    .line 34
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 35
    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, p1, v1, v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->maybeProcessUrl(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method private checkInstallReferrer(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$1;-><init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/optimove/android/optimobile/InstallReferrerHelper;->getInstallReferrer(Landroid/content/Context;Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private clearClipboard(Landroid/content/Context;)V
    .locals 0

    .line 1
    const-string p0, "clipboard"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/ClipboardManager;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/content/ClipboardManager;->clearPrimaryClip()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private getClipText(Landroid/content/Context;Z)Ljava/lang/String;
    .locals 5

    .line 1
    const-string v0, "clipboard"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/ClipboardManager;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v3, 0x1f

    .line 16
    .line 17
    if-lt v2, v3, :cond_4

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    invoke-static {v2}, Lcom/optimove/android/optimobile/g;->a(Landroid/content/ClipDescription;)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/4 v4, 0x3

    .line 30
    if-eq v3, v4, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-string p0, "url"

    .line 34
    .line 35
    invoke-static {v2, p0}, Lcom/optimove/android/optimobile/h;->a(Landroid/content/ClipDescription;Ljava/lang/String;)F

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    const/high16 p1, 0x3f800000    # 1.0f

    .line 40
    .line 41
    cmpl-float p0, p0, p1

    .line 42
    .line 43
    if-eqz p0, :cond_4

    .line 44
    .line 45
    return-object v1

    .line 46
    :cond_2
    :goto_0
    if-nez p2, :cond_3

    .line 47
    .line 48
    sget-object p2, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 49
    .line 50
    new-instance v0, Lcom/optimove/android/optimobile/j;

    .line 51
    .line 52
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/j;-><init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    const-wide/16 p0, 0x190

    .line 56
    .line 57
    invoke-virtual {p2, v0, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 58
    .line 59
    .line 60
    :cond_3
    return-object v1

    .line 61
    :cond_4
    invoke-virtual {v0}, Landroid/content/ClipboardManager;->getPrimaryClip()Landroid/content/ClipData;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-nez p0, :cond_5

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_5
    invoke-virtual {p0}, Landroid/content/ClipData;->getItemCount()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    const/4 p2, 0x1

    .line 73
    if-eq p1, p2, :cond_6

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_6
    const/4 p1, 0x0

    .line 77
    invoke-virtual {p0, p1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_7

    .line 90
    .line 91
    return-object v1

    .line 92
    :cond_7
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method private getURL(Ljava/lang/String;)Ljava/net/URL;
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    :try_start_0
    new-instance p0, Ljava/net/URL;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-object p0

    .line 15
    :catch_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method private handleDeepLink(Landroid/content/Context;Ljava/net/URL;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->makeNetworkRequest(Landroid/content/Context;Ljava/net/URL;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private handleFailedResponse(Landroid/content/Context;Ljava/net/URL;Lokhttp3/Response;)V
    .locals 2

    .line 1
    invoke-virtual {p3}, Lokhttp3/Response;->code()I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const/16 v0, 0x194

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eq p3, v0, :cond_2

    .line 9
    .line 10
    const/16 v0, 0x19a

    .line 11
    .line 12
    if-eq p3, v0, :cond_1

    .line 13
    .line 14
    const/16 v0, 0x1ad

    .line 15
    .line 16
    if-eq p3, v0, :cond_0

    .line 17
    .line 18
    sget-object p3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LOOKUP_FAILED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 19
    .line 20
    invoke-direct {p0, p1, p3, p2, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget-object p3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_LIMIT_EXCEEDED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 25
    .line 26
    invoke-direct {p0, p1, p3, p2, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    sget-object p3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_EXPIRED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 31
    .line 32
    invoke-direct {p0, p1, p3, p2, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    sget-object p3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_NOT_FOUND:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 37
    .line 38
    invoke-direct {p0, p1, p3, p2, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private handledSuccessResponse(Landroid/content/Context;Ljava/net/URL;ZLokhttp3/Response;)V
    .locals 3

    .line 1
    invoke-virtual {p4}, Lokhttp3/Response;->code()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xc8

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    sget-object p3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LOOKUP_FAILED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 11
    .line 12
    invoke-direct {p0, p1, p3, p2, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 17
    .line 18
    invoke-virtual {p4}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 19
    .line 20
    .line 21
    move-result-object p4

    .line 22
    invoke-virtual {p4}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p4

    .line 26
    invoke-direct {v0, p4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance p4, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;

    .line 30
    .line 31
    invoke-direct {p4, p0, p2, v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;-><init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Ljava/net/URL;Lorg/json/JSONObject;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LINK_MATCHED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 35
    .line 36
    invoke-direct {p0, p1, v0, p2, p4}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0, p1, p2, p3}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->trackLinkMatched(Landroid/content/Context;Ljava/net/URL;Z)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catch_0
    sget-object p3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;->LOOKUP_FAILED:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 44
    .line 45
    invoke-direct {p0, p1, p3, p2, v2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private invokeDeepLinkHandler(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V
    .locals 6

    .line 1
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LU5/f;->v()Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 13
    .line 14
    new-instance v0, Lcom/optimove/android/optimobile/i;

    .line 15
    .line 16
    move-object v2, p1

    .line 17
    move-object v3, p2

    .line 18
    move-object v4, p3

    .line 19
    move-object v5, p4

    .line 20
    invoke-direct/range {v0 .. v5}, Lcom/optimove/android/optimobile/i;-><init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/net/URL;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private makeNetworkRequest(Landroid/content/Context;Ljava/net/URL;Z)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimobileHttpClient;->getInstance()Lcom/optimove/android/optimobile/OptimobileHttpClient;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    sget-object v6, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 6
    .line 7
    new-instance v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;

    .line 8
    .line 9
    move-object v1, p0

    .line 10
    move-object v5, p1

    .line 11
    move-object v2, p2

    .line 12
    move v3, p3

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$2;-><init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Ljava/net/URL;ZLcom/optimove/android/optimobile/OptimobileHttpClient;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v6, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private trackLinkMatched(Landroid/content/Context;Ljava/net/URL;Z)V
    .locals 1

    .line 1
    new-instance p0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v0, "url"

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p0, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    const-string p2, "wasDeferred"

    .line 16
    .line 17
    invoke-virtual {p0, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    const-string p2, "k.deepLink.matched"

    .line 21
    .line 22
    invoke-static {p1, p2, p0}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catch_0
    move-exception p0

    .line 27
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private urlShouldBeHandled(Ljava/net/URL;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, LU5/f;->u()Ljava/net/URL;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "lnk.click"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 37
    return p0
.end method


# virtual methods
.method checkForNonContinuationLinkMatch(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->continuationHandled:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/optimove/android/optimobile/InstallReferrerHelper;->isInstallReferrerAvailable()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->installReferrerChecked:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->checkInstallReferrer(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->checkForDeferredLinkOnClipboard(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method maybeProcessCachedLink(Landroid/content/Context;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->cachedLink:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;->access$000(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;)Ljava/net/URL;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->cachedLink:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;->access$100(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$CachedLink;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-direct {p0, p1, v0, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->handleDeepLink(Landroid/content/Context;Ljava/net/URL;Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method maybeProcessUrl(Landroid/content/Context;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-direct {p0, p2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->getURL(Ljava/lang/String;)Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-direct {p0, p2}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->urlShouldBeHandled(Ljava/net/URL;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :goto_0
    return-void

    .line 15
    :cond_1
    if-nez p3, :cond_2

    .line 16
    .line 17
    sget-object v0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->continuationHandled:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->clearClipboard(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    :goto_1
    invoke-direct {p0, p1, p2, p3}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;->handleDeepLink(Landroid/content/Context;Ljava/net/URL;Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
