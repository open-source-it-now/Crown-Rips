.class public final Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0082 \u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0018\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 \u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH\u0082 \u00a2\u0006\u0004\u0008\u000e\u0010\u0003J(\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0082 \u00a2\u0006\u0004\u0008\u0012\u0010\u0013J(\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0082 \u00a2\u0006\u0004\u0008\u0016\u0010\u0013J(\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u0001H\u0086 \u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;",
        "",
        "<init>",
        "()V",
        "",
        "tag",
        "",
        "x",
        "y",
        "",
        "setContentOriginImpl",
        "(IDD)V",
        "clearContentOriginImpl",
        "(I)V",
        "clearAllContentOriginsImpl",
        "stateWrapper",
        "styleWidth",
        "styleHeight",
        "updateStyleSizeImmediateImpl",
        "(Ljava/lang/Object;DD)V",
        "width",
        "height",
        "updateViewSizeImmediateImpl",
        "",
        "",
        "getStateProps",
        "(Ljava/lang/Object;)Ljava/util/Map;",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final native clearAllContentOriginsImpl()V
.end method

.method private final native clearContentOriginImpl(I)V
.end method

.method private final native setContentOriginImpl(IDD)V
.end method

.method private final native updateStyleSizeImmediateImpl(Ljava/lang/Object;DD)V
.end method

.method private final native updateViewSizeImmediateImpl(Ljava/lang/Object;DD)V
.end method


# virtual methods
.method public final native getStateProps(Ljava/lang/Object;)Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method
