.class Lcom/optimove/android/optimobile/OverlayMessagingView;
.super Lcom/optimove/android/optimobile/BaseMessageView;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;,
        Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;
    }
.end annotation


# static fields
.field private static final SDK_ACTION_OPEN_DEEP_LINK:Ljava/lang/String; = "OPEN_DEEP_LINK"


# instance fields
.field private currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

.field private final listener:Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Landroid/app/Activity;Ljava/lang/String;Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p2, v0}, Lcom/optimove/android/optimobile/BaseMessageView;-><init>(Landroid/app/Activity;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->listener:Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;

    .line 8
    .line 9
    invoke-virtual {p0, p2, p3}, Lcom/optimove/android/optimobile/BaseMessageView;->showWebView(Landroid/app/Activity;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic e(Lcom/optimove/android/optimobile/OverlayMessagingView;Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->events:Ljava/util/List;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->listener:Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 11
    .line 12
    invoke-interface {v1, v2, v0}, Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;->onEvents(Lcom/optimove/android/optimobile/OverlayMessagingMessage;Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-boolean v0, p1, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->close:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    sget-object v0, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->CLIENT:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/BaseMessageView;->closeCurrentMessage(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, p1, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->sdkActions:Lorg/json/JSONArray;

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_2
    const/4 v0, 0x0

    .line 30
    :goto_0
    iget-object v1, p1, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->sdkActions:Lorg/json/JSONArray;

    .line 31
    .line 32
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-ge v0, v1, :cond_6

    .line 37
    .line 38
    iget-object v1, p1, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->sdkActions:Lorg/json/JSONArray;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    const-string v2, "type"

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const-string v3, "data"

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const-string v3, "OPEN_DEEP_LINK"

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_4

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    if-eqz v1, :cond_5

    .line 72
    .line 73
    iget-object v2, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 74
    .line 75
    const-string v3, "url"

    .line 76
    .line 77
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-direct {p0, v2, v1}, Lcom/optimove/android/optimobile/OverlayMessagingView;->openUrl(Landroid/app/Activity;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_6
    :goto_2
    return-void
.end method

.method private openUrl(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance p0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v0, "android.intent.action.VIEW"

    .line 4
    .line 5
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-direct {p0, v0, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p0, p2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method protected getCurrentMessageContent()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getContent()Lorg/json/JSONObject;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method protected onCommand(Lorg/json/JSONObject;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->parse(Lorg/json/JSONObject;)Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, Lcom/optimove/android/optimobile/E;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lcom/optimove/android/optimobile/E;-><init>(Lcom/optimove/android/optimobile/OverlayMessagingView;Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method protected onExecuteActions(Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    return-void
.end method

.method protected onMessageCloseRequested(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/OverlayMessagingView$1;->$SwitchMap$com$optimove$android$optimobile$BaseMessageView$MessageCloseSource:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->listener:Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 16
    .line 17
    invoke-interface {p1, p0}, Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;->onDismissed(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method protected onMessageClosedByClient()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->listener:Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;->onMessageClosed(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method protected onMessageOpened()V
    .locals 0

    .line 1
    return-void
.end method

.method protected onViewError()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->listener:Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/optimove/android/optimobile/OverlayMessagingView$Listener;->onViewError(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method showMessage(Lcom/optimove/android/optimobile/OverlayMessagingMessage;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->getId()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    cmp-long v0, v0, v2

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iput-object p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingView;->currentMessage:Lcom/optimove/android/optimobile/OverlayMessagingMessage;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->sendCurrentMessageToClient()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
