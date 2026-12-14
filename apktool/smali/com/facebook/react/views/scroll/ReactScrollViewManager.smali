.class public Lcom/facebook/react/views/scroll/ReactScrollViewManager;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/views/scroll/m$b;


# annotations
.annotation runtime LN3/a;
    name = "RCTScrollView"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/views/scroll/ReactScrollViewManager$a;,
        Lcom/facebook/react/views/scroll/ReactScrollViewManager$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "Lcom/facebook/react/views/scroll/k;",
        ">;",
        "Lcom/facebook/react/views/scroll/m$b;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u000f\u0008\u0017\u0018\u0000 s2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0003:\u0001tB\u0015\u0008\u0007\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u0017J\u001f\u0010 \u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008 \u0010\u0017J\u001f\u0010\"\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0007\u00a2\u0006\u0004\u0008\"\u0010\u001cJ!\u0010%\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u0010$\u001a\u0004\u0018\u00010#H\u0007\u00a2\u0006\u0004\u0008%\u0010&J!\u0010(\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u0010\'\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010+\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008+\u0010\u0017J\u001f\u0010-\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008-\u0010\u0017J\u001f\u0010/\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008/\u0010\u0017J\u001f\u00101\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u00081\u0010\u0017J!\u00103\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u00102\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u00083\u0010)J\u001f\u00105\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u00085\u0010\u0017J\u001f\u00108\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00107\u001a\u000206H\u0007\u00a2\u0006\u0004\u00088\u00109J!\u0010:\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0017\u00a2\u0006\u0004\u0008:\u0010)J!\u0010;\u001a\u00020\u00152\u0008\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008;\u0010\u0017J\u001d\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000206\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008=\u0010>J)\u0010B\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u0002062\u0008\u0010A\u001a\u0004\u0018\u00010#H\u0017\u00a2\u0006\u0004\u0008B\u0010CJ)\u0010B\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\r2\u0008\u0010A\u001a\u0004\u0018\u00010#H\u0016\u00a2\u0006\u0004\u0008B\u0010DJ\u0017\u0010E\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u001f\u0010I\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010H\u001a\u00020GH\u0016\u00a2\u0006\u0004\u0008I\u0010JJ)\u0010M\u001a\u00020\u00152\u0008\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\u0006\u0010L\u001a\u00020\u0019H\u0007\u00a2\u0006\u0004\u0008M\u0010NJ#\u0010P\u001a\u00020\u00152\u0008\u0010\n\u001a\u0004\u0018\u00010\u00022\u0008\u0010O\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008P\u0010)J)\u0010R\u001a\u00020\u00152\u0008\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\u0006\u0010Q\u001a\u00020\u0019H\u0007\u00a2\u0006\u0004\u0008R\u0010NJ+\u0010S\u001a\u00020\u00152\u0008\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\u0008\u00107\u001a\u0004\u0018\u000106H\u0007\u00a2\u0006\u0004\u0008S\u0010TJ!\u0010V\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u0010U\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008V\u0010)J\u001f\u0010X\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010H\u001a\u00020WH\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u001f\u0010Z\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008Z\u0010\u0017J\u001f\u0010\\\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020[H\u0007\u00a2\u0006\u0004\u0008\\\u0010]J!\u0010_\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u0010\u0014\u001a\u0004\u0018\u00010^H\u0007\u00a2\u0006\u0004\u0008_\u0010`J!\u0010a\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u0010\u0014\u001a\u0004\u0018\u00010^H\u0007\u00a2\u0006\u0004\u0008a\u0010`J)\u0010g\u001a\u0004\u0018\u00010f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010c\u001a\u00020b2\u0006\u0010e\u001a\u00020dH\u0016\u00a2\u0006\u0004\u0008g\u0010hJ\u001d\u0010i\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020f\u0018\u00010<H\u0016\u00a2\u0006\u0004\u0008i\u0010>J!\u0010k\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0008\u0010j\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008k\u0010)J\u001f\u0010m\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010l\u001a\u000206H\u0007\u00a2\u0006\u0004\u0008m\u00109J!\u0010o\u001a\u00020\u00152\u0008\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010n\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008o\u0010\u0017J\u001f\u0010q\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010p\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008q\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010r\u00a8\u0006u"
    }
    d2 = {
        "Lcom/facebook/react/views/scroll/ReactScrollViewManager;",
        "Lcom/facebook/react/uimanager/ViewGroupManager;",
        "Lcom/facebook/react/views/scroll/k;",
        "Lcom/facebook/react/views/scroll/m$b;",
        "Lcom/facebook/react/views/scroll/a;",
        "fpsListener",
        "<init>",
        "(Lcom/facebook/react/views/scroll/a;)V",
        "Lcom/facebook/react/uimanager/X;",
        "reactContext",
        "view",
        "prepareToRecycleView",
        "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/scroll/k;)Lcom/facebook/react/views/scroll/k;",
        "",
        "getName",
        "()Ljava/lang/String;",
        "context",
        "createViewInstance",
        "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/scroll/k;",
        "",
        "value",
        "",
        "setScrollEnabled",
        "(Lcom/facebook/react/views/scroll/k;Z)V",
        "setShowsVerticalScrollIndicator",
        "",
        "decelerationRate",
        "setDecelerationRate",
        "(Lcom/facebook/react/views/scroll/k;F)V",
        "disableIntervalMomentum",
        "setDisableIntervalMomentum",
        "scrollsChildToFocus",
        "setScrollsChildToFocus",
        "snapToInterval",
        "setSnapToInterval",
        "Lcom/facebook/react/bridge/ReadableArray;",
        "snapToOffsets",
        "setSnapToOffsets",
        "(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/bridge/ReadableArray;)V",
        "alignment",
        "setSnapToAlignment",
        "(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;)V",
        "snapToStart",
        "setSnapToStart",
        "snapToEnd",
        "setSnapToEnd",
        "removeClippedSubviews",
        "setRemoveClippedSubviews",
        "sendMomentumEvents",
        "setSendMomentumEvents",
        "scrollPerfTag",
        "setScrollPerfTag",
        "pagingEnabled",
        "setPagingEnabled",
        "",
        "color",
        "setBottomFillColor",
        "(Lcom/facebook/react/views/scroll/k;I)V",
        "setOverScrollMode",
        "setNestedScrollEnabled",
        "",
        "getCommandsMap",
        "()Ljava/util/Map;",
        "scrollView",
        "commandId",
        "args",
        "receiveCommand",
        "(Lcom/facebook/react/views/scroll/k;ILcom/facebook/react/bridge/ReadableArray;)V",
        "(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V",
        "flashScrollIndicators",
        "(Lcom/facebook/react/views/scroll/k;)V",
        "Lcom/facebook/react/views/scroll/m$c;",
        "data",
        "scrollTo",
        "(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/views/scroll/m$c;)V",
        "index",
        "borderRadius",
        "setBorderRadius",
        "(Lcom/facebook/react/views/scroll/k;IF)V",
        "borderStyle",
        "setBorderStyle",
        "width",
        "setBorderWidth",
        "setBorderColor",
        "(Lcom/facebook/react/views/scroll/k;ILjava/lang/Integer;)V",
        "overflow",
        "setOverflow",
        "Lcom/facebook/react/views/scroll/m$d;",
        "scrollToEnd",
        "(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/views/scroll/m$d;)V",
        "setPersistentScrollbar",
        "Lcom/facebook/react/bridge/Dynamic;",
        "setFadingEdgeLength",
        "(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/bridge/Dynamic;)V",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "setContentOffset",
        "(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/bridge/ReadableMap;)V",
        "setMaintainVisibleContentPosition",
        "Lcom/facebook/react/uimanager/N;",
        "props",
        "Lcom/facebook/react/uimanager/W;",
        "stateWrapper",
        "",
        "updateState",
        "(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;",
        "getExportedCustomDirectEventTypeConstants",
        "pointerEventsStr",
        "setPointerEvents",
        "scrollEventThrottle",
        "setScrollEventThrottle",
        "horizontal",
        "setHorizontal",
        "applyFix",
        "setIsInvertedVirtualizedList",
        "Lcom/facebook/react/views/scroll/a;",
        "Companion",
        "a",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/facebook/react/views/scroll/ReactScrollViewManager$a;

.field public static final REACT_CLASS:Ljava/lang/String; = "RCTScrollView"


# instance fields
.field private final fpsListener:Lcom/facebook/react/views/scroll/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/views/scroll/ReactScrollViewManager$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/react/views/scroll/ReactScrollViewManager$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->Companion:Lcom/facebook/react/views/scroll/ReactScrollViewManager$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;-><init>(Lcom/facebook/react/views/scroll/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/views/scroll/a;)V
    .locals 1

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 3
    invoke-direct {p0, p1, v0, p1}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 4
    invoke-static {}, LK3/b;->x()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/ViewManager;->setupViewRecycling()V

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>(Lcom/facebook/react/views/scroll/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;-><init>(Lcom/facebook/react/views/scroll/a;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/X;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->createViewInstance(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/scroll/k;

    move-result-object p0

    return-object p0
.end method

.method public createViewInstance(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/scroll/k;
    .locals 1

    const-string p0, "context"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p0, Lcom/facebook/react/views/scroll/k;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/facebook/react/views/scroll/k;-><init>(Landroid/content/Context;Lcom/facebook/react/views/scroll/a;)V

    return-object p0
.end method

.method public flashScrollIndicators(Lcom/facebook/react/views/scroll/k;)V
    .locals 0

    const-string p0, "scrollView"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/facebook/react/views/scroll/k;->v()V

    return-void
.end method

.method public bridge synthetic flashScrollIndicators(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/views/scroll/k;

    invoke-virtual {p0, p1}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->flashScrollIndicators(Lcom/facebook/react/views/scroll/k;)V

    return-void
.end method

.method public getCommandsMap()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/facebook/react/views/scroll/m;->a:Lcom/facebook/react/views/scroll/m$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/views/scroll/m$a;->a()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getExportedCustomDirectEventTypeConstants()Ljava/util/Map;
    .locals 1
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
    invoke-super {p0}, Lcom/facebook/react/uimanager/BaseViewManager;->getExportedCustomDirectEventTypeConstants()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    new-instance p0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->Companion:Lcom/facebook/react/views/scroll/ReactScrollViewManager$a;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/facebook/react/views/scroll/ReactScrollViewManager$a;->a()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p0, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "RCTScrollView"

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic prepareToRecycleView(Lcom/facebook/react/uimanager/X;Landroid/view/View;)Landroid/view/View;
    .locals 0

    .line 1
    check-cast p2, Lcom/facebook/react/views/scroll/k;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->prepareToRecycleView(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/scroll/k;)Lcom/facebook/react/views/scroll/k;

    move-result-object p0

    return-object p0
.end method

.method protected prepareToRecycleView(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/scroll/k;)Lcom/facebook/react/views/scroll/k;
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "view"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/BaseViewManager;->prepareToRecycleView(Lcom/facebook/react/uimanager/X;Landroid/view/View;)Landroid/view/View;

    move-result-object p0

    check-cast p0, Lcom/facebook/react/views/scroll/k;

    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/views/scroll/k;->H()V

    :cond_0
    return-object p0
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/views/scroll/k;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->receiveCommand(Lcom/facebook/react/views/scroll/k;ILcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic receiveCommand(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 0

    .line 2
    check-cast p1, Lcom/facebook/react/views/scroll/k;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->receiveCommand(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(Lcom/facebook/react/views/scroll/k;ILcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "scrollView"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/facebook/react/views/scroll/m;->a:Lcom/facebook/react/views/scroll/m$a;

    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/m$a;->b(Lcom/facebook/react/views/scroll/m$b;Ljava/lang/Object;ILcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public receiveCommand(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1

    const-string v0, "scrollView"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "commandId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/facebook/react/views/scroll/m;->a:Lcom/facebook/react/views/scroll/m$a;

    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/m$a;->c(Lcom/facebook/react/views/scroll/m$b;Ljava/lang/Object;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    return-void
.end method

.method public bridge synthetic removeAllViews(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/o;->removeAllViews(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public scrollTo(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/views/scroll/m$c;)V
    .locals 0

    const-string p0, "scrollView"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "data"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/facebook/react/views/scroll/k;->q()V

    .line 3
    iget-boolean p0, p2, Lcom/facebook/react/views/scroll/m$c;->c:Z

    if-eqz p0, :cond_0

    .line 4
    iget p0, p2, Lcom/facebook/react/views/scroll/m$c;->a:I

    iget p2, p2, Lcom/facebook/react/views/scroll/m$c;->b:I

    invoke-virtual {p1, p0, p2}, Lcom/facebook/react/views/scroll/k;->d(II)V

    return-void

    .line 5
    :cond_0
    iget p0, p2, Lcom/facebook/react/views/scroll/m$c;->a:I

    iget p2, p2, Lcom/facebook/react/views/scroll/m$c;->b:I

    invoke-virtual {p1, p0, p2}, Lcom/facebook/react/views/scroll/k;->scrollTo(II)V

    return-void
.end method

.method public bridge synthetic scrollTo(Ljava/lang/Object;Lcom/facebook/react/views/scroll/m$c;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/views/scroll/k;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->scrollTo(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/views/scroll/m$c;)V

    return-void
.end method

.method public scrollToEnd(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/views/scroll/m$d;)V
    .locals 1

    const-string p0, "scrollView"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "data"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p0

    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    move-result v0

    add-int/2addr p0, v0

    .line 4
    invoke-virtual {p1}, Lcom/facebook/react/views/scroll/k;->q()V

    .line 5
    iget-boolean p2, p2, Lcom/facebook/react/views/scroll/m$d;->a:Z

    if-eqz p2, :cond_0

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    move-result p2

    invoke-virtual {p1, p2, p0}, Lcom/facebook/react/views/scroll/k;->d(II)V

    return-void

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    move-result p2

    invoke-virtual {p1, p2, p0}, Lcom/facebook/react/views/scroll/k;->scrollTo(II)V

    return-void

    .line 8
    :cond_1
    new-instance p0, Lcom/facebook/react/bridge/RetryableMountingLayerException;

    .line 9
    const-string p1, "scrollToEnd called on ScrollView without child"

    .line 10
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/RetryableMountingLayerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic scrollToEnd(Ljava/lang/Object;Lcom/facebook/react/views/scroll/m$d;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/views/scroll/k;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->scrollToEnd(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/views/scroll/m$d;)V

    return-void
.end method

.method public final setBorderColor(Lcom/facebook/react/views/scroll/k;ILjava/lang/Integer;)V
    .locals 0
    .annotation runtime Lc4/b;
        customType = "Color"
        names = {
            "borderColor",
            "borderLeftColor",
            "borderRightColor",
            "borderTopColor",
            "borderBottomColor"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p0, Lh4/t;->b:Lh4/t;

    .line 4
    .line 5
    invoke-static {p1, p0, p3}, Lcom/facebook/react/uimanager/a;->t(Landroid/view/View;Lh4/t;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final setBorderRadius(Lcom/facebook/react/views/scroll/k;IF)V
    .locals 1
    .annotation runtime Lc4/b;
        defaultFloat = NaNf
        names = {
            "borderRadius",
            "borderTopLeftRadius",
            "borderTopRightRadius",
            "borderBottomRightRadius",
            "borderBottomLeftRadius"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p0, Lcom/facebook/react/uimanager/v;

    .line 12
    .line 13
    sget-object v0, Lcom/facebook/react/uimanager/w;->a:Lcom/facebook/react/uimanager/w;

    .line 14
    .line 15
    invoke-direct {p0, p3, v0}, Lcom/facebook/react/uimanager/v;-><init>(FLcom/facebook/react/uimanager/w;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-static {}, Lh4/i;->b()Lkotlin/enums/EnumEntries;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, Lh4/i;

    .line 27
    .line 28
    invoke-static {p1, p2, p0}, Lcom/facebook/react/uimanager/a;->u(Landroid/view/View;Lh4/i;Lcom/facebook/react/uimanager/v;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final setBorderStyle(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "borderStyle"
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object p0, Lh4/k;->a:Lh4/k$a;

    .line 8
    .line 9
    invoke-virtual {p0, p2}, Lh4/k$a;->a(Ljava/lang/String;)Lh4/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :goto_0
    invoke-static {p1, p0}, Lcom/facebook/react/uimanager/a;->v(Landroid/view/View;Lh4/k;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public final setBorderWidth(Lcom/facebook/react/views/scroll/k;IF)V
    .locals 0
    .annotation runtime Lc4/b;
        defaultFloat = NaNf
        names = {
            "borderWidth",
            "borderLeftWidth",
            "borderRightWidth",
            "borderTopWidth",
            "borderBottomWidth"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lh4/t;->b()Lkotlin/enums/EnumEntries;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lh4/t;

    .line 12
    .line 13
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {p1, p0, p2}, Lcom/facebook/react/uimanager/a;->w(Landroid/view/View;Lh4/t;Ljava/lang/Float;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final setBottomFillColor(Lcom/facebook/react/views/scroll/k;I)V
    .locals 0
    .annotation runtime Lc4/a;
        customType = "Color"
        defaultInt = 0x0
        name = "endFillColor"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setEndFillColor(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setContentOffset(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0
    .annotation runtime Lc4/a;
        customType = "Point"
        name = "contentOffset"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setContentOffset(Lcom/facebook/react/bridge/ReadableMap;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setDecelerationRate(Lcom/facebook/react/views/scroll/k;F)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "decelerationRate"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setDecelerationRate(F)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setDisableIntervalMomentum(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "disableIntervalMomentum"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setDisableIntervalMomentum(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setFadingEdgeLength(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4
    .annotation runtime Lc4/a;
        name = "fadingEdgeLength"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "value"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Lcom/facebook/react/views/scroll/ReactScrollViewManager$b;->a:[I

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    aget p0, v0, p0

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-eq p0, v1, :cond_3

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    if-eq p0, v2, :cond_0

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asMap()Lcom/facebook/react/bridge/ReadableMap;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_4

    .line 36
    .line 37
    const-string p2, "start"

    .line 38
    .line 39
    invoke-interface {p0, p2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-interface {p0, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-lez v2, :cond_1

    .line 50
    .line 51
    invoke-interface {p0, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move p2, v0

    .line 57
    :goto_0
    const-string v2, "end"

    .line 58
    .line 59
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-lez v3, :cond_2

    .line 70
    .line 71
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    move p0, v0

    .line 77
    :goto_1
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setFadingEdgeLengthStart(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setFadingEdgeLengthEnd(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_3
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asInt()I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setFadingEdgeLengthStart(I)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p2}, Lcom/facebook/react/bridge/Dynamic;->asInt()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setFadingEdgeLengthEnd(I)V

    .line 96
    .line 97
    .line 98
    :cond_4
    :goto_2
    invoke-virtual {p1}, Lcom/facebook/react/views/scroll/k;->getFadingEdgeLengthStart()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    if-gtz p0, :cond_6

    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/facebook/react/views/scroll/k;->getFadingEdgeLengthEnd()I

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    if-lez p0, :cond_5

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_5
    invoke-virtual {p1, v0}, Landroid/view/View;->setVerticalFadingEdgeEnabled(Z)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, Landroid/view/View;->setFadingEdgeLength(I)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_6
    :goto_3
    invoke-virtual {p1, v1}, Landroid/view/View;->setVerticalFadingEdgeEnabled(Z)V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/react/uimanager/z;

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/facebook/react/views/scroll/k;->getFadingEdgeLengthStart()I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    invoke-virtual {p1}, Lcom/facebook/react/views/scroll/k;->getFadingEdgeLengthEnd()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    invoke-virtual {p0, p2}, Lcom/facebook/react/uimanager/z;->c(I)F

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    invoke-virtual {p1, p0}, Landroid/view/View;->setFadingEdgeLength(I)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public final setHorizontal(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "horizontal"
    .end annotation

    .line 1
    return-void
.end method

.method public final setIsInvertedVirtualizedList(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "isInvertedVirtualizedList"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    invoke-virtual {p1, p0}, Landroid/view/View;->setVerticalScrollbarPosition(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    invoke-virtual {p1, p0}, Landroid/view/View;->setVerticalScrollbarPosition(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final setMaintainVisibleContentPosition(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "maintainVisibleContentPosition"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    sget-object p0, Lcom/facebook/react/views/scroll/f$a;->c:Lcom/facebook/react/views/scroll/f$a$a;

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lcom/facebook/react/views/scroll/f$a$a;->a(Lcom/facebook/react/bridge/ReadableMap;)Lcom/facebook/react/views/scroll/f$a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setMaintainVisibleContentPosition(Lcom/facebook/react/views/scroll/f$a;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setMaintainVisibleContentPosition(Lcom/facebook/react/views/scroll/f$a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setNestedScrollEnabled(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "nestedScrollEnabled"
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1, p2}, LN/W;->t0(Landroid/view/View;Z)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public setOverScrollMode(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "overScrollMode"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lcom/facebook/react/views/scroll/n;->q(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p1, p0}, Landroid/view/View;->setOverScrollMode(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setOverflow(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "overflow"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setOverflow(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setPagingEnabled(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "pagingEnabled"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setPagingEnabled(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setPersistentScrollbar(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "persistentScrollbar"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    xor-int/lit8 p0, p2, 0x1

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Landroid/view/View;->setScrollbarFadingEnabled(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setPointerEvents(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "pointerEvents"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/facebook/react/uimanager/A;->a:Lcom/facebook/react/uimanager/A$a;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lcom/facebook/react/uimanager/A$a;->c(Ljava/lang/String;)Lcom/facebook/react/uimanager/A;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setPointerEvents(Lcom/facebook/react/uimanager/A;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setRemoveClippedSubviews(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "removeClippedSubviews"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setRemoveClippedSubviews(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setScrollEnabled(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        defaultBoolean = true
        name = "scrollEnabled"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setScrollEnabled(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final setScrollEventThrottle(Lcom/facebook/react/views/scroll/k;I)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "scrollEventThrottle"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setScrollEventThrottle(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setScrollPerfTag(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "scrollPerfTag"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setScrollPerfTag(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setScrollsChildToFocus(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        defaultBoolean = true
        name = "scrollsChildToFocus"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setScrollsChildToFocus(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setSendMomentumEvents(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "sendMomentumEvents"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setSendMomentumEvents(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setShowsVerticalScrollIndicator(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        defaultBoolean = true
        name = "showsVerticalScrollIndicator"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setSnapToAlignment(Lcom/facebook/react/views/scroll/k;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "snapToAlignment"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lcom/facebook/react/views/scroll/n;->r(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setSnapToAlignment(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setSnapToEnd(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "snapToEnd"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setSnapToEnd(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setSnapToInterval(Lcom/facebook/react/views/scroll/k;F)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "snapToInterval"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/facebook/react/uimanager/z;->d()F

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    mul-float/2addr p2, p0

    .line 11
    float-to-int p0, p2

    .line 12
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setSnapInterval(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setSnapToOffsets(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 7
    .annotation runtime Lc4/a;
        name = "snapToOffsets"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_2

    .line 7
    .line 8
    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {}, Lcom/facebook/react/uimanager/z;->d()F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    if-ge v2, v1, :cond_1

    .line 30
    .line 31
    invoke-interface {p2, v2}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    float-to-double v5, p0

    .line 36
    mul-double/2addr v3, v5

    .line 37
    double-to-int v3, v3

    .line 38
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-virtual {p1, v0}, Lcom/facebook/react/views/scroll/k;->setSnapOffsets(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 53
    invoke-virtual {p1, p0}, Lcom/facebook/react/views/scroll/k;->setSnapOffsets(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final setSnapToStart(Lcom/facebook/react/views/scroll/k;Z)V
    .locals 0
    .annotation runtime Lc4/a;
        name = "snapToStart"
    .end annotation

    .line 1
    const-string p0, "view"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/facebook/react/views/scroll/k;->setSnapToStart(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic updateState(Landroid/view/View;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/views/scroll/k;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/react/views/scroll/ReactScrollViewManager;->updateState(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public updateState(Lcom/facebook/react/views/scroll/k;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;
    .locals 0

    const-string p0, "view"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "props"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "stateWrapper"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1, p3}, Lcom/facebook/react/views/scroll/k;->setStateWrapper(Lcom/facebook/react/uimanager/W;)V

    .line 3
    invoke-static {}, LK3/b;->v()Z

    move-result p0

    if-nez p0, :cond_0

    .line 4
    invoke-static {}, LK3/b;->M()Z

    move-result p0

    if-eqz p0, :cond_1

    .line 5
    :cond_0
    invoke-static {p1, p3}, Lcom/facebook/react/views/scroll/n;->o(Landroid/view/ViewGroup;Lcom/facebook/react/uimanager/W;)V

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method
