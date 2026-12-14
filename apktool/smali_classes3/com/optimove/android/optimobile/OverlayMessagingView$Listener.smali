.class interface abstract Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/OverlayMessagingView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x608
    name = "Listener"
.end annotation


# virtual methods
.method public abstract onDismissed(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
.end method

.method public abstract onEvents(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/optimove/android/optimobile/OverlayMessagingMessage;",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onMessageClosed(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
.end method

.method public abstract onViewError(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
.end method
