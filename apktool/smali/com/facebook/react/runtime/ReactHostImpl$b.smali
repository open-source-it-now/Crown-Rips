.class final Lcom/facebook/react/runtime/ReactHostImpl$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/runtime/ReactHostImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:Lcom/facebook/react/runtime/ReactInstance;

.field private final b:Lcom/facebook/react/bridge/ReactContext;

.field private final c:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/runtime/ReactInstance;Lcom/facebook/react/bridge/ReactContext;Z)V
    .locals 1

    .line 1
    const-string v0, "instance"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl$b;->a:Lcom/facebook/react/runtime/ReactInstance;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/facebook/react/runtime/ReactHostImpl$b;->b:Lcom/facebook/react/bridge/ReactContext;

    .line 17
    .line 18
    iput-boolean p3, p0, Lcom/facebook/react/runtime/ReactHostImpl$b;->c:Z

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/react/bridge/ReactContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/runtime/ReactHostImpl$b;->b:Lcom/facebook/react/bridge/ReactContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lcom/facebook/react/runtime/ReactInstance;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/runtime/ReactHostImpl$b;->a:Lcom/facebook/react/runtime/ReactInstance;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/react/runtime/ReactHostImpl$b;->c:Z

    .line 2
    .line 3
    return p0
.end method
