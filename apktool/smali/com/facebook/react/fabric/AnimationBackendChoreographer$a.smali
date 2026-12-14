.class public final Lcom/facebook/react/fabric/AnimationBackendChoreographer$a;
.super Lcom/facebook/react/uimanager/n;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/fabric/AnimationBackendChoreographer;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/facebook/react/fabric/AnimationBackendChoreographer;


# direct methods
.method constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/fabric/AnimationBackendChoreographer;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/facebook/react/fabric/AnimationBackendChoreographer$a;->b:Lcom/facebook/react/fabric/AnimationBackendChoreographer;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/n;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected a(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/fabric/AnimationBackendChoreographer$a;->b:Lcom/facebook/react/fabric/AnimationBackendChoreographer;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/facebook/react/fabric/AnimationBackendChoreographer;->access$executeFrameCallback(Lcom/facebook/react/fabric/AnimationBackendChoreographer;J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
