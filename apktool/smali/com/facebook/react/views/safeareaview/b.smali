.class public final Lcom/facebook/react/views/safeareaview/b;
.super Landroid/view/ViewGroup;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lcom/facebook/react/uimanager/X;

.field private b:Lcom/facebook/react/uimanager/W;


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/X;)V
    .locals 1

    .line 1
    const-string v0, "reactContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/facebook/react/views/safeareaview/b;->a:Lcom/facebook/react/uimanager/X;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/facebook/react/views/safeareaview/b;Landroid/view/View;LN/x0;)LN/x0;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/facebook/react/views/safeareaview/b;->b(Lcom/facebook/react/views/safeareaview/b;Landroid/view/View;LN/x0;)LN/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Lcom/facebook/react/views/safeareaview/b;Landroid/view/View;LN/x0;)LN/x0;
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "windowInsets"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LN/x0$o;->h()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {}, LN/x0$o;->b()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    or-int/2addr p1, v0

    .line 20
    invoke-virtual {p2, p1}, LN/x0;->f(I)LC/e;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string p2, "getInsets(...)"

    .line 25
    .line 26
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1}, Lcom/facebook/react/views/safeareaview/b;->c(LC/e;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, LN/x0;->b:LN/x0;

    .line 33
    .line 34
    return-object p0
.end method

.method private final c(LC/e;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/safeareaview/b;->b:Lcom/facebook/react/uimanager/W;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/facebook/react/bridge/WritableNativeMap;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 11
    .line 12
    iget v2, p1, LC/e;->a:I

    .line 13
    .line 14
    int-to-float v2, v2

    .line 15
    invoke-virtual {v1, v2}, Lcom/facebook/react/uimanager/z;->e(F)F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    float-to-double v2, v2

    .line 20
    const-string v4, "left"

    .line 21
    .line 22
    invoke-virtual {p0, v4, v2, v3}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    .line 23
    .line 24
    .line 25
    iget v2, p1, LC/e;->b:I

    .line 26
    .line 27
    int-to-float v2, v2

    .line 28
    invoke-virtual {v1, v2}, Lcom/facebook/react/uimanager/z;->e(F)F

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    float-to-double v2, v2

    .line 33
    const-string v4, "top"

    .line 34
    .line 35
    invoke-virtual {p0, v4, v2, v3}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    .line 36
    .line 37
    .line 38
    iget v2, p1, LC/e;->d:I

    .line 39
    .line 40
    int-to-float v2, v2

    .line 41
    invoke-virtual {v1, v2}, Lcom/facebook/react/uimanager/z;->e(F)F

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    float-to-double v2, v2

    .line 46
    const-string v4, "bottom"

    .line 47
    .line 48
    invoke-virtual {p0, v4, v2, v3}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    .line 49
    .line 50
    .line 51
    iget p1, p1, LC/e;->c:I

    .line 52
    .line 53
    int-to-float p1, p1

    .line 54
    invoke-virtual {v1, p1}, Lcom/facebook/react/uimanager/z;->e(F)F

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    float-to-double v1, p1

    .line 59
    const-string p1, "right"

    .line 60
    .line 61
    invoke-virtual {p0, p1, v1, v2}, Lcom/facebook/react/bridge/WritableNativeMap;->putDouble(Ljava/lang/String;D)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v0, p0}, Lcom/facebook/react/uimanager/W;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_0
    sget-boolean v0, Lx3/a;->f:Z

    .line 69
    .line 70
    if-nez v0, :cond_1

    .line 71
    .line 72
    iget-object v0, p0, Lcom/facebook/react/views/safeareaview/b;->a:Lcom/facebook/react/uimanager/X;

    .line 73
    .line 74
    new-instance v1, Lcom/facebook/react/views/safeareaview/b$a;

    .line 75
    .line 76
    invoke-direct {v1, p0, p1, v0}, Lcom/facebook/react/views/safeareaview/b$a;-><init>(Lcom/facebook/react/views/safeareaview/b;LC/e;Lcom/facebook/react/uimanager/X;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnNativeModulesQueueThread(Ljava/lang/Runnable;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    return-void
.end method


# virtual methods
.method public final getReactContext()Lcom/facebook/react/uimanager/X;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/views/safeareaview/b;->a:Lcom/facebook/react/uimanager/X;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStateWrapper$ReactAndroid_release()Lcom/facebook/react/uimanager/W;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/views/safeareaview/b;->b:Lcom/facebook/react/uimanager/W;

    .line 2
    .line 3
    return-object p0
.end method

.method protected onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/facebook/react/views/safeareaview/a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/facebook/react/views/safeareaview/a;-><init>(Lcom/facebook/react/views/safeareaview/b;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, v0}, LN/W;->u0(Landroid/view/View;LN/F;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setStateWrapper$ReactAndroid_release(Lcom/facebook/react/uimanager/W;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/views/safeareaview/b;->b:Lcom/facebook/react/uimanager/W;

    .line 2
    .line 3
    return-void
.end method
