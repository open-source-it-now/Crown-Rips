.class abstract Lcom/optimove/android/optimobile/BaseMessageView;
.super Landroid/webkit/WebViewClient;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/BaseMessageView$State;,
        Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;
    }
.end annotation


# static fields
.field private static final HOST_MESSAGE_TYPE_CLOSE_MESSAGE:Ljava/lang/String; = "CLOSE_MESSAGE"

.field private static final HOST_MESSAGE_TYPE_PRESENT_MESSAGE:Ljava/lang/String; = "PRESENT_MESSAGE"

.field private static final HOST_MESSAGE_TYPE_SET_NOTCH_INSETS:Ljava/lang/String; = "SET_NOTCH_INSETS"

.field private static final JS_NAME:Ljava/lang/String; = "Android"

.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.BaseMessageView"


# instance fields
.field protected final currentActivity:Landroid/app/Activity;

.field private dialog:Landroid/app/Dialog;

.field private final manageStatusBarColor:Z

.field private pageFinished:Z

.field private prevFlagDrawsSystemBarBackgrounds:Z

.field private prevFlagTranslucentStatus:Z

.field private prevStatusBarColor:I

.field private spinner:Landroid/widget/ProgressBar;

.field private state:Lcom/optimove/android/optimobile/BaseMessageView$State;

.field private wv:Landroid/webkit/WebView;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/optimove/android/optimobile/BaseMessageView$State;->INITIAL:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->pageFinished:Z

    .line 10
    .line 11
    iput-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 12
    .line 13
    iput-boolean p2, p0, Lcom/optimove/android/optimobile/BaseMessageView;->manageStatusBarColor:Z

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/BaseMessageView;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x4

    .line 5
    if-ne p2, p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->HARDWARE:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/BaseMessageView;->closeCurrentMessage(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public static synthetic b(Lcom/optimove/android/optimobile/BaseMessageView;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/BaseMessageView$State;->DISPOSED:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/16 v0, 0x8

    .line 9
    .line 10
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/BaseMessageView;->setSpinnerVisibility(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->onMessageOpened()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/optimobile/BaseMessageView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->onMessageClosedByClient()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private closeDialog(Landroid/app/Activity;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->manageStatusBarColor:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/BaseMessageView;->unsetStatusBarColorForDialog(Landroid/app/Activity;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/webkit/WebView;->destroy()V

    .line 26
    .line 27
    .line 28
    :cond_1
    iput-object v1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 29
    .line 30
    iput-object v1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 31
    .line 32
    iput-object v1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->spinner:Landroid/widget/ProgressBar;

    .line 33
    .line 34
    return-void
.end method

.method public static synthetic d(Lcom/optimove/android/optimobile/BaseMessageView;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/BaseMessageView$State;->DISPOSED:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-object v0, Lcom/optimove/android/optimobile/BaseMessageView$State;->READY:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/BaseMessageView;->maybeSetNotchInsets(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->sendCurrentMessageToClient()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private determineNotchPositions(Landroid/view/Window;Ljava/util/List;)Landroid/util/Pair;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/Window;",
            "Ljava/util/List<",
            "Landroid/graphics/Rect;",
            ">;)",
            "Landroid/util/Pair<",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/Window;->getWindowManager()Landroid/view/WindowManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance p1, Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    invoke-direct {p1}, Landroid/util/DisplayMetrics;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const/4 p2, 0x0

    .line 22
    move v0, p2

    .line 23
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/graphics/Rect;

    .line 34
    .line 35
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    iget v2, v1, Landroid/graphics/Rect;->left:I

    .line 41
    .line 42
    iget v4, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 43
    .line 44
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 45
    .line 46
    sub-int v5, v4, v1

    .line 47
    .line 48
    if-le v2, v5, :cond_1

    .line 49
    .line 50
    :goto_1
    move v0, v3

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    sub-int/2addr v4, v1

    .line 53
    if-ge v2, v4, :cond_0

    .line 54
    .line 55
    :goto_2
    move p2, v3

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 58
    .line 59
    iget v4, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 60
    .line 61
    if-lt v2, v4, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 65
    .line 66
    if-nez v1, :cond_0

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    new-instance p0, Landroid/util/Pair;

    .line 70
    .line 71
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-direct {p0, p1, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    return-object p0
.end method

.method private maybeSetNotchInsets(Landroid/content/Context;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {v1}, Landroid/view/WindowInsets;->getDisplayCutout()Landroid/view/DisplayCutout;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-virtual {v1}, Landroid/view/DisplayCutout;->getBoundingRects()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    invoke-direct {p0, v0, v2}, Lcom/optimove/android/optimobile/BaseMessageView;->determineNotchPositions(Landroid/view/Window;Ljava/util/List;)Landroid/util/Pair;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 55
    .line 56
    new-instance v2, Lorg/json/JSONObject;

    .line 57
    .line 58
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 59
    .line 60
    .line 61
    :try_start_0
    const-string v3, "hasNotchOnTheLeft"

    .line 62
    .line 63
    iget-object v4, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 66
    .line 67
    .line 68
    const-string v3, "hasNotchOnTheRight"

    .line 69
    .line 70
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 73
    .line 74
    .line 75
    const-string v0, "insetTop"

    .line 76
    .line 77
    invoke-virtual {v1}, Landroid/view/DisplayCutout;->getSafeInsetTop()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    int-to-float v3, v3

    .line 82
    div-float/2addr v3, p1

    .line 83
    float-to-double v3, v3

    .line 84
    invoke-virtual {v2, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 85
    .line 86
    .line 87
    const-string v0, "insetRight"

    .line 88
    .line 89
    invoke-virtual {v1}, Landroid/view/DisplayCutout;->getSafeInsetRight()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    int-to-float v3, v3

    .line 94
    div-float/2addr v3, p1

    .line 95
    float-to-double v3, v3

    .line 96
    invoke-virtual {v2, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 97
    .line 98
    .line 99
    const-string v0, "insetBottom"

    .line 100
    .line 101
    invoke-virtual {v1}, Landroid/view/DisplayCutout;->getSafeInsetBottom()I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    int-to-float v3, v3

    .line 106
    div-float/2addr v3, p1

    .line 107
    float-to-double v3, v3

    .line 108
    invoke-virtual {v2, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 109
    .line 110
    .line 111
    const-string v0, "insetLeft"

    .line 112
    .line 113
    invoke-virtual {v1}, Landroid/view/DisplayCutout;->getSafeInsetLeft()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    int-to-float v1, v1

    .line 118
    div-float/2addr v1, p1

    .line 119
    float-to-double v3, v1

    .line 120
    invoke-virtual {v2, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 121
    .line 122
    .line 123
    const-string p1, "SET_NOTCH_INSETS"

    .line 124
    .line 125
    invoke-virtual {p0, p1, v2}, Lcom/optimove/android/optimobile/BaseMessageView;->sendToClient(Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :catch_0
    move-exception p0

    .line 130
    sget-object p1, Lcom/optimove/android/optimobile/BaseMessageView;->TAG:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_4
    :goto_0
    return-void
.end method

.method private setSpinnerVisibility(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->spinner:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private setStatusBarColorForDialog(Landroid/app/Activity;)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/view/Window;->getStatusBarColor()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iput v1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->prevStatusBarColor:I

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget v1, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 19
    .line 20
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v3, 0x1e

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x1

    .line 26
    if-ge v2, v3, :cond_2

    .line 27
    .line 28
    const/high16 v2, 0x4000000

    .line 29
    .line 30
    and-int v3, v1, v2

    .line 31
    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    move v3, v5

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move v3, v4

    .line 37
    :goto_0
    iput-boolean v3, p0, Lcom/optimove/android/optimobile/BaseMessageView;->prevFlagTranslucentStatus:Z

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/view/Window;->clearFlags(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    const/high16 v2, -0x80000000

    .line 43
    .line 44
    and-int/2addr v1, v2

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    move v4, v5

    .line 48
    :cond_3
    iput-boolean v4, p0, Lcom/optimove/android/optimobile/BaseMessageView;->prevFlagDrawsSystemBarBackgrounds:Z

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    sget p1, LU5/g;->a:I

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {p0, p1, v1}, Landroid/content/res/Resources;->getColor(ILandroid/content/res/Resources$Theme;)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    invoke-virtual {v0, p0}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method private unsetStatusBarColorForDialog(Landroid/app/Activity;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->prevStatusBarColor:I

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->prevFlagTranslucentStatus:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/high16 v0, 0x4000000

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-boolean p0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->prevFlagDrawsSystemBarBackgrounds:Z

    .line 23
    .line 24
    if-nez p0, :cond_2

    .line 25
    .line 26
    const/high16 p0, -0x80000000

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Landroid/view/Window;->clearFlags(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method protected closeCurrentMessage(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V
    .locals 2

    .line 1
    const-string v0, "CLOSE_MESSAGE"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/optimove/android/optimobile/BaseMessageView;->sendToClient(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/BaseMessageView;->onMessageCloseRequested(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/BaseMessageView$State;->DISPOSED:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/BaseMessageView;->closeDialog(Landroid/app/Activity;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 14
    .line 15
    return-void
.end method

.method protected abstract getCurrentMessageContent()Lorg/json/JSONObject;
.end method

.method handleViewError()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->dispose()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->onViewError()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method protected abstract onCommand(Lorg/json/JSONObject;)V
.end method

.method protected abstract onExecuteActions(Lorg/json/JSONObject;)V
.end method

.method protected abstract onMessageCloseRequested(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V
.end method

.method protected abstract onMessageClosedByClient()V
.end method

.method protected abstract onMessageOpened()V
.end method

.method public onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    .line 3
    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->manageStatusBarColor:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/BaseMessageView;->setStatusBarColorForDialog(Landroid/app/Activity;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->pageFinished:Z

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->sendCurrentMessageToClient()V

    .line 18
    .line 19
    .line 20
    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object p1, Lcom/optimove/android/optimobile/BaseMessageView;->TAG:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Error code: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ". "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p1

    add-int/lit8 p1, p1, -0x4

    invoke-virtual {p4, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    .line 3
    const-string p4, ".mp4|.m4a|.m4p|.m4b|.m4r|.m4v"

    invoke-virtual {p1, p4}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result p1

    const/4 p4, -0x1

    if-ne p2, p4, :cond_0

    .line 4
    const-string p2, "net::ERR_FAILED"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    if-eqz p1, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->handleViewError()V

    return-void
.end method

.method public onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 1

    .line 6
    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getErrorCode()I

    move-result v0

    invoke-virtual {p3}, Landroid/webkit/WebResourceError;->getDescription()Ljava/lang/CharSequence;

    move-result-object p3

    invoke-interface {p3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, v0, p3, p2}, Lcom/optimove/android/optimobile/BaseMessageView;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public onReceivedHttpError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedHttpError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p2}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :try_start_0
    sget-object v0, Lcom/optimove/android/optimobile/UrlBuilder$Service;->IAR:Lcom/optimove/android/optimobile/UrlBuilder$Service;

    .line 13
    .line 14
    const-string v1, ""

    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->urlForService(Lcom/optimove/android/optimobile/UrlBuilder$Service;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p3}, Landroid/webkit/WebResourceResponse;->getStatusCode()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    const/16 p3, 0x194

    .line 32
    .line 33
    if-ne p3, p2, :cond_1

    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->clearCache(Z)V

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->handleViewError()V
    :try_end_0
    .catch Lcom/optimove/android/optimobile/Optimobile$PartialInitialisationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/BaseMessageView;->TAG:Ljava/lang/String;

    .line 44
    .line 45
    const-string p1, "Cannot handle HTTP error: credentials not yet available"

    .line 46
    .line 47
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/webkit/SslErrorHandler;->cancel()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->handleViewError()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onRenderProcessGone(Landroid/webkit/WebView;Landroid/webkit/RenderProcessGoneDetail;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->handleViewError()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method protected abstract onViewError()V
.end method

.method public postClientMessage(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "type"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "data"

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v2, -0x1

    .line 26
    sparse-switch v0, :sswitch_data_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :sswitch_0
    const-string v0, "COMMAND"

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v2, 0x5

    .line 40
    goto :goto_0

    .line 41
    :sswitch_1
    const-string v0, "PRESENTATION_ERROR"

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v2, 0x4

    .line 51
    goto :goto_0

    .line 52
    :sswitch_2
    const-string v0, "MESSAGE_OPENED"

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_2

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const/4 v2, 0x3

    .line 62
    goto :goto_0

    .line 63
    :sswitch_3
    const-string v0, "MESSAGE_CLOSED"

    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/4 v2, 0x2

    .line 73
    goto :goto_0

    .line 74
    :sswitch_4
    const-string v0, "EXECUTE_ACTIONS"

    .line 75
    .line 76
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_4

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    const/4 v2, 0x1

    .line 84
    goto :goto_0

    .line 85
    :sswitch_5
    const-string v0, "READY"

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_5

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    const/4 v2, 0x0

    .line 95
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 96
    .line 97
    .line 98
    sget-object p0, Lcom/optimove/android/optimobile/BaseMessageView;->TAG:Ljava/lang/String;

    .line 99
    .line 100
    new-instance p1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v0, "Unknown message type: "

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_0
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/BaseMessageView;->onCommand(Lorg/json/JSONObject;)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :pswitch_1
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 126
    .line 127
    new-instance v0, Lcom/optimove/android/optimobile/f;

    .line 128
    .line 129
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/f;-><init>(Lcom/optimove/android/optimobile/BaseMessageView;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :pswitch_2
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 137
    .line 138
    new-instance v0, Lcom/optimove/android/optimobile/d;

    .line 139
    .line 140
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/d;-><init>(Lcom/optimove/android/optimobile/BaseMessageView;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :pswitch_3
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 148
    .line 149
    new-instance v0, Lcom/optimove/android/optimobile/e;

    .line 150
    .line 151
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/e;-><init>(Lcom/optimove/android/optimobile/BaseMessageView;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :pswitch_4
    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/BaseMessageView;->onExecuteActions(Lorg/json/JSONObject;)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :pswitch_5
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 163
    .line 164
    new-instance v0, Lcom/optimove/android/optimobile/c;

    .line 165
    .line 166
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/c;-><init>(Lcom/optimove/android/optimobile/BaseMessageView;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/BaseMessageView;->TAG:Ljava/lang/String;

    .line 174
    .line 175
    new-instance v0, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    const-string v1, "Incorrect message format: "

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    nop

    .line 197
    :sswitch_data_0
    .sparse-switch
        0x4a3e183 -> :sswitch_5
        0x29c5d9f3 -> :sswitch_4
        0x3b2f64c4 -> :sswitch_3
        0x4fdd4bc1 -> :sswitch_2
        0x55d1e883 -> :sswitch_1
        0x63716b2b -> :sswitch_0
    .end sparse-switch

    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected sendCurrentMessageToClient()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 2
    .line 3
    sget-object v1, Lcom/optimove/android/optimobile/BaseMessageView$State;->READY:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->pageFinished:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->getCurrentMessageContent()Lorg/json/JSONObject;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "PRESENT_MESSAGE"

    .line 16
    .line 17
    invoke-virtual {p0, v1, v0}, Lcom/optimove/android/optimobile/BaseMessageView;->sendToClient(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method protected sendToClient(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    const-string v1, "data"

    .line 12
    .line 13
    invoke-virtual {v0, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 14
    .line 15
    .line 16
    const-string p2, "type"

    .line 17
    .line 18
    invoke-virtual {v0, p2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    new-instance p1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string p2, "window.postHostMessage("

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p2, ")"

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 48
    .line 49
    const/4 p2, 0x0

    .line 50
    invoke-virtual {p0, p1, p2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/BaseMessageView;->TAG:Ljava/lang/String;

    .line 55
    .line 56
    const-string p1, "Could not create client message"

    .line 57
    .line 58
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method protected showWebView(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 6

    .line 1
    :try_start_0
    new-instance v0, Landroid/widget/RelativeLayout$LayoutParams;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    .line 5
    .line 6
    .line 7
    new-instance v2, Landroid/app/Dialog;

    .line 8
    .line 9
    const v3, 0x1030011

    .line 10
    .line 11
    .line 12
    invoke-direct {v2, p1, v3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 13
    .line 14
    .line 15
    iput-object v2, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x1

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget-object v4, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 25
    .line 26
    invoke-virtual {v4}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    iput v3, v4, Landroid/view/WindowManager$LayoutParams;->layoutInDisplayCutoutMode:I

    .line 35
    .line 36
    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/16 v4, 0x500

    .line 41
    .line 42
    invoke-virtual {v2, v4}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 43
    .line 44
    .line 45
    :cond_0
    const-string v2, "layout_inflater"

    .line 46
    .line 47
    invoke-virtual {p1, v2}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Landroid/view/LayoutInflater;

    .line 52
    .line 53
    iget-object v2, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 54
    .line 55
    sget v4, LU5/j;->b:I

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-virtual {p1, v4, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v2, p1, v0}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 66
    .line 67
    new-instance v0, Lcom/optimove/android/optimobile/b;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Lcom/optimove/android/optimobile/b;-><init>(Lcom/optimove/android/optimobile/BaseMessageView;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 76
    .line 77
    sget v0, LU5/i;->e:I

    .line 78
    .line 79
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Landroid/webkit/WebView;

    .line 84
    .line 85
    iput-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 86
    .line 87
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 88
    .line 89
    sget v0, LU5/i;->d:I

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Landroid/widget/ProgressBar;

    .line 96
    .line 97
    iput-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->spinner:Landroid/widget/ProgressBar;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 100
    .line 101
    if-eqz v0, :cond_2

    .line 102
    .line 103
    if-nez p1, :cond_1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1, v1}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 114
    .line 115
    const/4 v0, 0x0

    .line 116
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1, v3}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setAllowContentAccess(Z)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setMediaPlaybackRequiresUserGesture(Z)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 138
    .line 139
    const-string v1, "Android"

    .line 140
    .line 141
    invoke-virtual {p1, p0, v1}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 145
    .line 146
    invoke-virtual {p1, p0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->dialog:Landroid/app/Dialog;

    .line 150
    .line 151
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 152
    .line 153
    .line 154
    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/BaseMessageView;->setSpinnerVisibility(I)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->wv:Landroid/webkit/WebView;

    .line 158
    .line 159
    invoke-virtual {p1, p2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    sget-object p1, Lcom/optimove/android/optimobile/BaseMessageView$State;->LOADING:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 163
    .line 164
    iput-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->state:Lcom/optimove/android/optimobile/BaseMessageView$State;

    .line 165
    .line 166
    return-void

    .line 167
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->dispose()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :catch_0
    move-exception p0

    .line 172
    sget-object p1, Lcom/optimove/android/optimobile/BaseMessageView;->TAG:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    return-void
.end method
