.class Lcom/facebook/reactnative/androidsdk/FBProfileModule$b;
.super Lcom/facebook/d0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/reactnative/androidsdk/FBProfileModule;->getCurrentProfile(Lcom/facebook/react/bridge/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Ljava/util/Timer;

.field final synthetic e:Lcom/facebook/react/bridge/Callback;

.field final synthetic f:Lcom/facebook/reactnative/androidsdk/FBProfileModule;


# direct methods
.method constructor <init>(Lcom/facebook/reactnative/androidsdk/FBProfileModule;Ljava/util/Timer;Lcom/facebook/react/bridge/Callback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/reactnative/androidsdk/FBProfileModule$b;->f:Lcom/facebook/reactnative/androidsdk/FBProfileModule;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/reactnative/androidsdk/FBProfileModule$b;->d:Ljava/util/Timer;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/facebook/reactnative/androidsdk/FBProfileModule$b;->e:Lcom/facebook/react/bridge/Callback;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/facebook/d0;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method protected b(Lcom/facebook/a0;Lcom/facebook/a0;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/facebook/reactnative/androidsdk/FBProfileModule$b;->d:Ljava/util/Timer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/Timer;->cancel()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/facebook/reactnative/androidsdk/FBProfileModule$b;->f:Lcom/facebook/reactnative/androidsdk/FBProfileModule;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/facebook/reactnative/androidsdk/FBProfileModule;->a(Lcom/facebook/reactnative/androidsdk/FBProfileModule;)Lcom/facebook/d0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/facebook/d0;->d()V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/FBProfileModule$b;->e:Lcom/facebook/react/bridge/Callback;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/facebook/reactnative/androidsdk/f;->m(Lcom/facebook/a0;)Lcom/facebook/react/bridge/WritableMap;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p0, p1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
