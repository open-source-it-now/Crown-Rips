.class Lcom/facebook/react/uimanager/q0$b;
.super Lcom/facebook/react/uimanager/q0$m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/uimanager/q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# direct methods
.method public constructor <init>(Lc4/a;Ljava/lang/reflect/Method;)V
    .locals 2

    .line 1
    const-string v0, "Array"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, v0, p2, v1}, Lcom/facebook/react/uimanager/q0$m;-><init>(Lc4/a;Ljava/lang/String;Ljava/lang/reflect/Method;Lcom/facebook/react/uimanager/r0;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method protected c(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/bridge/ReadableArray;

    .line 2
    .line 3
    return-object p1
.end method
