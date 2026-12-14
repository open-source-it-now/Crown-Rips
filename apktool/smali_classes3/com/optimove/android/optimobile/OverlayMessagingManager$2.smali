.class Lcom/optimove/android/optimobile/OverlayMessagingManager$2;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/OverlayMessagingManager;->maybeShowNext()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/OverlayMessagingManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismissed(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {p0, v0, v1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$400(Lcom/optimove/android/optimobile/OverlayMessagingManager;J)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onEvents(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/optimove/android/optimobile/OverlayMessagingMessage;",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {p0, v0, v1, p2}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$300(Lcom/optimove/android/optimobile/OverlayMessagingManager;JLjava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onMessageClosed(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$100(Lcom/optimove/android/optimobile/OverlayMessagingManager;)Ljava/util/Queue;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getType()Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onSlotCleared(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 20
    .line 21
    invoke-static {p0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$200(Lcom/optimove/android/optimobile/OverlayMessagingManager;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onViewError(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$500(Lcom/optimove/android/optimobile/OverlayMessagingManager;)Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/BaseMessageView;->dispose()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$502(Lcom/optimove/android/optimobile/OverlayMessagingManager;Lcom/optimove/android/optimobile/OverlayMessagingView;)Lcom/optimove/android/optimobile/OverlayMessagingView;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$100(Lcom/optimove/android/optimobile/OverlayMessagingManager;)Ljava/util/Queue;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getType()Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->onSlotCleared(Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingManager$2;->this$0:Lcom/optimove/android/optimobile/OverlayMessagingManager;

    .line 35
    .line 36
    invoke-static {p0}, Lcom/optimove/android/optimobile/OverlayMessagingManager;->access$200(Lcom/optimove/android/optimobile/OverlayMessagingManager;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
