.class public abstract Lk6/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk6/g;


# instance fields
.field private final a:Lcom/optimove/android/optimobile/PushMessage;


# direct methods
.method protected constructor <init>(Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk6/d;->a:Lcom/optimove/android/optimobile/PushMessage;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected abstract b()Ljava/lang/String;
.end method

.method public getData()Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/bridge/WritableNativeMap;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lk6/d;->a:Lcom/optimove/android/optimobile/PushMessage;

    .line 9
    .line 10
    invoke-virtual {v2}, Lcom/optimove/android/optimobile/PushMessage;->getUrl()Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v3, p0, Lk6/d;->a:Lcom/optimove/android/optimobile/PushMessage;

    .line 15
    .line 16
    invoke-virtual {v3}, Lcom/optimove/android/optimobile/PushMessage;->getId()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const-string v4, "id"

    .line 21
    .line 22
    invoke-interface {v1, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    iget-object v3, p0, Lk6/d;->a:Lcom/optimove/android/optimobile/PushMessage;

    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/optimove/android/optimobile/PushMessage;->getTitle()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const-string v4, "title"

    .line 32
    .line 33
    invoke-interface {v1, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lk6/d;->a:Lcom/optimove/android/optimobile/PushMessage;

    .line 37
    .line 38
    invoke-virtual {v3}, Lcom/optimove/android/optimobile/PushMessage;->getMessage()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const-string v4, "message"

    .line 43
    .line 44
    invoke-interface {v1, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :try_start_0
    iget-object v3, p0, Lk6/d;->a:Lcom/optimove/android/optimobile/PushMessage;

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/optimove/android/optimobile/PushMessage;->getData()Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v3}, Lj6/a;->b(Lorg/json/JSONObject;)Lcom/facebook/react/bridge/WritableMap;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-interface {v1, v0, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception v3

    .line 62
    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lk6/d;->b()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const-string v3, "Couldn\'t parse push data due to: %s"

    .line 78
    .line 79
    invoke-static {v3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    :goto_0
    if-eqz v2, :cond_0

    .line 87
    .line 88
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    goto :goto_1

    .line 93
    :cond_0
    const/4 p0, 0x0

    .line 94
    :goto_1
    const-string v0, "url"

    .line 95
    .line 96
    invoke-interface {v1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-object v1
.end method
