.class public final synthetic Lcom/optimove/android/optimobile/E;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/optimove/android/optimobile/OverlayMessagingView;

.field public final synthetic b:Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;


# direct methods
.method public synthetic constructor <init>(Lcom/optimove/android/optimobile/OverlayMessagingView;Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/optimobile/E;->a:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/optimobile/E;->b:Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/E;->a:Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/E;->b:Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/optimove/android/optimobile/OverlayMessagingView;->e(Lcom/optimove/android/optimobile/OverlayMessagingView;Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
