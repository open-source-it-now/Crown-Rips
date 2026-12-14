.class public final synthetic LY3/Z;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/devsupport/inspector/TracingStateListener;


# instance fields
.field public final synthetic a:LC3/o;


# direct methods
.method public synthetic constructor <init>(LC3/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY3/Z;->a:LC3/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onStateChanged(Lcom/facebook/react/devsupport/inspector/TracingState;Z)V
    .locals 0

    .line 1
    iget-object p0, p0, LY3/Z;->a:LC3/o;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/facebook/react/runtime/ReactHostInspectorTarget;->c(LC3/o;Lcom/facebook/react/devsupport/inspector/TracingState;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
