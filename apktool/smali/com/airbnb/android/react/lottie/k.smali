.class public final Lcom/airbnb/android/react/lottie/k;
.super Lf4/e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/android/react/lottie/k$a;
    }
.end annotation


# static fields
.field public static final j:Lcom/airbnb/android/react/lottie/k$a;


# instance fields
.field private final i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/airbnb/android/react/lottie/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/airbnb/android/react/lottie/k$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/airbnb/android/react/lottie/k;->j:Lcom/airbnb/android/react/lottie/k$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(IIZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf4/e;-><init>(II)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lcom/airbnb/android/react/lottie/k;->i:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public f()S
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method protected i()Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "isCancelled"

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/airbnb/android/react/lottie/k;->i:Z

    .line 8
    .line 9
    invoke-interface {v0, v1, p0}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "topAnimationFinish"

    .line 2
    .line 3
    return-object p0
.end method
