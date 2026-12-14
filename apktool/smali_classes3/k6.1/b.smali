.class public Lk6/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk6/g;


# static fields
.field private static final b:Ljava/lang/String; = "k6.b"


# instance fields
.field private final a:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk6/b;->a:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getData()Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/react/bridge/WritableNativeMap;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lk6/b;->a:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->getMessageId()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const-string v2, "messageId"

    .line 13
    .line 14
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    const-string v1, "deepLinkData"

    .line 18
    .line 19
    iget-object v2, p0, Lk6/b;->a:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->getDeepLinkData()Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v2}, Lj6/a;->b(Lorg/json/JSONObject;)Lcom/facebook/react/bridge/WritableMap;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    sget-object v2, Lk6/b;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v3, "Couldn\'t parse deepLink data due to: %s"

    .line 45
    .line 46
    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    :goto_0
    iget-object v1, p0, Lk6/b;->a:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->getMessageData()Lorg/json/JSONObject;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v2, "messageData"

    .line 60
    .line 61
    if-nez v1, :cond_0

    .line 62
    .line 63
    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_0
    :try_start_1
    iget-object p0, p0, Lk6/b;->a:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->getMessageData()Lorg/json/JSONObject;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Lj6/a;->b(Lorg/json/JSONObject;)Lcom/facebook/react/bridge/WritableMap;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-interface {v0, v2, p0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catchall_1
    move-exception p0

    .line 82
    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    sget-object v1, Lk6/b;->b:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const-string v2, "Couldn\'t parse message data due to: %s"

    .line 96
    .line 97
    invoke-static {v2, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    :goto_1
    return-object v0
.end method

.method public getEventType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "in-app.deepLinkPressed"

    .line 2
    .line 3
    return-object p0
.end method
