.class public final Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk4/l;


# annotations
.annotation runtime LN3/a;
    name = "LottieAnimationView"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "LS0/j;",
        ">;",
        "Lk4/l;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ)\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000e2\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\'\u0010&\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008(\u0010\u001cJ\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008)\u0010\u001cJ\u0017\u0010*\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008*\u0010\u001cJ!\u0010,\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010+\u001a\u0004\u0018\u00010\u000eH\u0017\u00a2\u0006\u0004\u0008,\u0010-J!\u0010/\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010.\u001a\u0004\u0018\u00010\u000eH\u0017\u00a2\u0006\u0004\u0008/\u0010-J!\u00101\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u00100\u001a\u0004\u0018\u00010\u000eH\u0017\u00a2\u0006\u0004\u00081\u0010-J!\u00102\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u00100\u001a\u0004\u0018\u00010\u000eH\u0017\u00a2\u0006\u0004\u00082\u0010-J\u001f\u00105\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u00104\u001a\u000203H\u0017\u00a2\u0006\u0004\u00085\u00106J!\u00108\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u00107\u001a\u0004\u0018\u00010\u000eH\u0017\u00a2\u0006\u0004\u00088\u0010-J!\u0010:\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u00109\u001a\u0004\u0018\u00010\u000eH\u0017\u00a2\u0006\u0004\u0008:\u0010-J\u001f\u0010=\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;H\u0017\u00a2\u0006\u0004\u0008=\u0010>J\u001f\u0010A\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010@\u001a\u00020?H\u0017\u00a2\u0006\u0004\u0008A\u0010BJ\u001f\u0010D\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010C\u001a\u000203H\u0017\u00a2\u0006\u0004\u0008D\u00106J\u001f\u0010F\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010E\u001a\u000203H\u0017\u00a2\u0006\u0004\u0008F\u00106J!\u0010H\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010G\u001a\u0004\u0018\u00010\u000eH\u0017\u00a2\u0006\u0004\u0008H\u0010-J\u001f\u0010J\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010I\u001a\u000203H\u0017\u00a2\u0006\u0004\u0008J\u00106J\u001f\u0010L\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010K\u001a\u000203H\u0017\u00a2\u0006\u0004\u0008L\u00106J\u001f\u0010N\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010M\u001a\u000203H\u0017\u00a2\u0006\u0004\u0008N\u00106J\u001f\u0010P\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010O\u001a\u000203H\u0017\u00a2\u0006\u0004\u0008P\u00106J!\u0010R\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010Q\u001a\u0004\u0018\u00010\u001fH\u0017\u00a2\u0006\u0004\u0008R\u0010SJ!\u0010U\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010T\u001a\u0004\u0018\u00010\u001fH\u0017\u00a2\u0006\u0004\u0008U\u0010SJ#\u0010W\u001a\u00020\u001a2\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0008\u0010V\u001a\u0004\u0018\u00010\u001fH\u0016\u00a2\u0006\u0004\u0008W\u0010SJ!\u0010Y\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010V\u001a\u0004\u0018\u00010XH\u0016\u00a2\u0006\u0004\u0008Y\u0010ZR \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070[8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u001a\u0010^\u001a\u0008\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_\u00a8\u0006`"
    }
    d2 = {
        "Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;",
        "Lcom/facebook/react/uimanager/SimpleViewManager;",
        "LS0/j;",
        "Lk4/l;",
        "<init>",
        "()V",
        "view",
        "Lcom/airbnb/android/react/lottie/h;",
        "getOrCreatePropertyManager",
        "(LS0/j;)Lcom/airbnb/android/react/lottie/h;",
        "Lcom/facebook/react/uimanager/f0;",
        "getDelegate",
        "()Lcom/facebook/react/uimanager/f0;",
        "",
        "",
        "",
        "getExportedViewConstants",
        "()Ljava/util/Map;",
        "getName",
        "()Ljava/lang/String;",
        "Lcom/facebook/react/uimanager/X;",
        "context",
        "createViewInstance",
        "(Lcom/facebook/react/uimanager/X;)LS0/j;",
        "",
        "getExportedCustomDirectEventTypeConstants",
        "",
        "onAfterUpdateTransaction",
        "(LS0/j;)V",
        "root",
        "commandId",
        "Lcom/facebook/react/bridge/ReadableArray;",
        "args",
        "receiveCommand",
        "(LS0/j;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V",
        "",
        "startFrame",
        "endFrame",
        "play",
        "(LS0/j;II)V",
        "reset",
        "pause",
        "resume",
        "name",
        "setSourceName",
        "(LS0/j;Ljava/lang/String;)V",
        "json",
        "setSourceJson",
        "urlString",
        "setSourceURL",
        "setSourceDotLottieURI",
        "",
        "cacheComposition",
        "setCacheComposition",
        "(LS0/j;Z)V",
        "resizeMode",
        "setResizeMode",
        "renderMode",
        "setRenderMode",
        "",
        "progress",
        "setProgress",
        "(LS0/j;F)V",
        "",
        "speed",
        "setSpeed",
        "(LS0/j;D)V",
        "loop",
        "setLoop",
        "autoPlay",
        "setAutoPlay",
        "imageAssetsFolder",
        "setImageAssetsFolder",
        "enableMergePaths",
        "setEnableMergePathsAndroidForKitKatAndAbove",
        "applyOpacityToLayers",
        "setApplyOpacityToLayersAndroid",
        "enableSafeMode",
        "setEnableSafeModeAndroid",
        "hardwareAccelerationAndroid",
        "setHardwareAccelerationAndroid",
        "colorFilters",
        "setColorFilters",
        "(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V",
        "textFilters",
        "setTextFiltersAndroid",
        "value",
        "setTextFiltersIOS",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "setDummy",
        "(LS0/j;Lcom/facebook/react/bridge/ReadableMap;)V",
        "Ljava/util/WeakHashMap;",
        "propManagersMap",
        "Ljava/util/WeakHashMap;",
        "delegate",
        "Lcom/facebook/react/uimanager/f0;",
        "lottie-react-native_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final delegate:Lcom/facebook/react/uimanager/f0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/react/uimanager/f0;"
        }
    .end annotation
.end field

.field private final propManagersMap:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "LS0/j;",
            "Lcom/airbnb/android/react/lottie/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/WeakHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->propManagersMap:Ljava/util/WeakHashMap;

    .line 10
    .line 11
    new-instance v0, Lk4/k;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lk4/k;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->delegate:Lcom/facebook/react/uimanager/f0;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(LS0/j;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->createViewInstance$lambda$0(LS0/j;Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LS0/j;LS0/k;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->createViewInstance$lambda$1(LS0/j;LS0/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final createViewInstance$lambda$0(LS0/j;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lcom/airbnb/android/react/lottie/g;->p(LS0/j;Ljava/lang/Throwable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final createViewInstance$lambda$1(LS0/j;LS0/k;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/airbnb/android/react/lottie/g;->q(LS0/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->propManagersMap:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/airbnb/android/react/lottie/h;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/airbnb/android/react/lottie/h;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lcom/airbnb/android/react/lottie/h;-><init>(LS0/j;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->propManagersMap:Ljava/util/WeakHashMap;

    .line 17
    .line 18
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object v0
.end method


# virtual methods
.method public createViewInstance(Lcom/facebook/react/uimanager/X;)LS0/j;
    .locals 0

    const-string p0, "context"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lcom/airbnb/android/react/lottie/g;->e(Lcom/facebook/react/uimanager/X;)LS0/j;

    move-result-object p0

    .line 3
    new-instance p1, Lcom/airbnb/android/react/lottie/a;

    invoke-direct {p1, p0}, Lcom/airbnb/android/react/lottie/a;-><init>(LS0/j;)V

    invoke-virtual {p0, p1}, LS0/j;->setFailureListener(LS0/P;)V

    .line 4
    new-instance p1, Lcom/airbnb/android/react/lottie/b;

    invoke-direct {p1, p0}, Lcom/airbnb/android/react/lottie/b;-><init>(LS0/j;)V

    invoke-virtual {p0, p1}, LS0/j;->j(LS0/S;)Z

    .line 5
    new-instance p1, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager$a;

    invoke-direct {p1, p0}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager$a;-><init>(LS0/j;)V

    invoke-virtual {p0, p1}, LS0/j;->i(Landroid/animation/Animator$AnimatorListener;)V

    return-object p0
.end method

.method public bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/X;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->createViewInstance(Lcom/facebook/react/uimanager/X;)LS0/j;

    move-result-object p0

    return-object p0
.end method

.method protected getDelegate()Lcom/facebook/react/uimanager/f0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/react/uimanager/f0;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->delegate:Lcom/facebook/react/uimanager/f0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/airbnb/android/react/lottie/g;->f()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getExportedViewConstants()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/airbnb/android/react/lottie/g;->g()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "LottieAnimationView"

    .line 2
    .line 3
    return-object p0
.end method

.method protected onAfterUpdateTransaction(LS0/j;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/BaseViewManager;->onAfterUpdateTransaction(Landroid/view/View;)V

    .line 3
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-virtual {p0}, Lcom/airbnb/android/react/lottie/h;->a()V

    return-void
.end method

.method public bridge synthetic onAfterUpdateTransaction(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->onAfterUpdateTransaction(LS0/j;)V

    return-void
.end method

.method public pause(LS0/j;)V
    .locals 0

    const-string p0, "view"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lcom/airbnb/android/react/lottie/g;->h(LS0/j;)V

    return-void
.end method

.method public bridge synthetic pause(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->pause(LS0/j;)V

    return-void
.end method

.method public play(LS0/j;II)V
    .locals 0

    const-string p0, "view"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1, p2, p3}, Lcom/airbnb/android/react/lottie/g;->j(LS0/j;II)V

    return-void
.end method

.method public bridge synthetic play(Landroid/view/View;II)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->play(LS0/j;II)V

    return-void
.end method

.method public receiveCommand(LS0/j;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "root"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "commandId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->delegate:Lcom/facebook/react/uimanager/f0;

    invoke-interface {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/f0;->c(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->receiveCommand(LS0/j;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public reset(LS0/j;)V
    .locals 0

    const-string p0, "view"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lcom/airbnb/android/react/lottie/g;->l(LS0/j;)V

    return-void
.end method

.method public bridge synthetic reset(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->reset(LS0/j;)V

    return-void
.end method

.method public resume(LS0/j;)V
    .locals 0

    const-string p0, "view"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lcom/airbnb/android/react/lottie/g;->n(LS0/j;)V

    return-void
.end method

.method public bridge synthetic resume(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->resume(LS0/j;)V

    return-void
.end method

.method public setApplyOpacityToLayersAndroid(LS0/j;Z)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "applyOpacityToLayersAndroid"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->s(ZLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setApplyOpacityToLayersAndroid(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setApplyOpacityToLayersAndroid(LS0/j;Z)V

    return-void
.end method

.method public setAutoPlay(LS0/j;Z)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "autoPlay"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->t(ZLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setAutoPlay(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setAutoPlay(LS0/j;Z)V

    return-void
.end method

.method public setCacheComposition(LS0/j;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "cacheComposition"
    .end annotation

    const-string p0, "view"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1, p2}, Lcom/airbnb/android/react/lottie/g;->u(LS0/j;Z)V

    return-void
.end method

.method public bridge synthetic setCacheComposition(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setCacheComposition(LS0/j;Z)V

    return-void
.end method

.method public setColorFilters(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "colorFilters"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->v(Lcom/facebook/react/bridge/ReadableArray;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setColorFilters(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setColorFilters(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setDummy(LS0/j;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 1
    const-string p0, "view"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic setDummy(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 2
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setDummy(LS0/j;Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setEnableMergePathsAndroidForKitKatAndAbove(LS0/j;Z)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "enableMergePathsAndroidForKitKatAndAbove"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->w(ZLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setEnableMergePathsAndroidForKitKatAndAbove(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setEnableMergePathsAndroidForKitKatAndAbove(LS0/j;Z)V

    return-void
.end method

.method public setEnableSafeModeAndroid(LS0/j;Z)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "enableSafeModeAndroid"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->x(ZLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setEnableSafeModeAndroid(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setEnableSafeModeAndroid(LS0/j;Z)V

    return-void
.end method

.method public setHardwareAccelerationAndroid(LS0/j;Z)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "hardwareAccelerationAndroid"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->y(ZLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setHardwareAccelerationAndroid(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setHardwareAccelerationAndroid(LS0/j;Z)V

    return-void
.end method

.method public setImageAssetsFolder(LS0/j;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "imageAssetsFolder"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->z(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setImageAssetsFolder(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setImageAssetsFolder(LS0/j;Ljava/lang/String;)V

    return-void
.end method

.method public setLoop(LS0/j;Z)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "loop"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->A(ZLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setLoop(Landroid/view/View;Z)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setLoop(LS0/j;Z)V

    return-void
.end method

.method public setProgress(LS0/j;F)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "progress"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->B(FLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setProgress(Landroid/view/View;F)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setProgress(LS0/j;F)V

    return-void
.end method

.method public setRenderMode(LS0/j;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "renderMode"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->C(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setRenderMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setRenderMode(LS0/j;Ljava/lang/String;)V

    return-void
.end method

.method public setResizeMode(LS0/j;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "resizeMode"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->D(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setResizeMode(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setResizeMode(LS0/j;Ljava/lang/String;)V

    return-void
.end method

.method public setSourceDotLottieURI(LS0/j;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "sourceDotLottieURI"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->E(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setSourceDotLottieURI(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setSourceDotLottieURI(LS0/j;Ljava/lang/String;)V

    return-void
.end method

.method public setSourceJson(LS0/j;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "sourceJson"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->F(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setSourceJson(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setSourceJson(LS0/j;Ljava/lang/String;)V

    return-void
.end method

.method public setSourceName(LS0/j;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "sourceName"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->G(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setSourceName(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setSourceName(LS0/j;Ljava/lang/String;)V

    return-void
.end method

.method public setSourceURL(LS0/j;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "sourceURL"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->H(Ljava/lang/String;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setSourceURL(Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setSourceURL(LS0/j;Ljava/lang/String;)V

    return-void
.end method

.method public setSpeed(LS0/j;D)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "speed"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p3, p0}, Lcom/airbnb/android/react/lottie/g;->I(DLcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setSpeed(Landroid/view/View;D)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setSpeed(LS0/j;D)V

    return-void
.end method

.method public setTextFiltersAndroid(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime Lc4/a;
        name = "textFiltersAndroid"
    .end annotation

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->getOrCreatePropertyManager(LS0/j;)Lcom/airbnb/android/react/lottie/h;

    move-result-object p0

    invoke-static {p2, p0}, Lcom/airbnb/android/react/lottie/g;->J(Lcom/facebook/react/bridge/ReadableArray;Lcom/airbnb/android/react/lottie/h;)V

    return-void
.end method

.method public bridge synthetic setTextFiltersAndroid(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setTextFiltersAndroid(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public setTextFiltersIOS(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    return-void
.end method

.method public bridge synthetic setTextFiltersIOS(Landroid/view/View;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, LS0/j;

    invoke-virtual {p0, p1, p2}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->setTextFiltersIOS(LS0/j;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method
