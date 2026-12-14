.class public Lk6/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk6/g;


# static fields
.field private static final d:Ljava/lang/String; = "k6.a"


# instance fields
.field private final a:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

.field private final b:Ljava/lang/String;

.field private final c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/lang/String;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk6/a;->a:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 5
    .line 6
    iput-object p2, p0, Lk6/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lk6/a;->c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public getData()Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    .line 1
    const-string v0, "linkData"

    .line 2
    .line 3
    new-instance v1, Lcom/facebook/react/bridge/WritableNativeMap;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "url"

    .line 9
    .line 10
    iget-object v3, p0, Lk6/a;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lk6/a$a;->a:[I

    .line 16
    .line 17
    iget-object v3, p0, Lk6/a;->a:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    aget v2, v2, v3

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    if-eq v2, v3, :cond_3

    .line 27
    .line 28
    const/4 p0, 0x2

    .line 29
    if-eq v2, p0, :cond_2

    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    if-eq v2, p0, :cond_1

    .line 33
    .line 34
    const/4 p0, 0x4

    .line 35
    if-eq v2, p0, :cond_0

    .line 36
    .line 37
    const-string p0, "LOOKUP_FAILED"

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-string p0, "LINK_LIMIT_EXCEEDED"

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const-string p0, "LINK_EXPIRED"

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const-string p0, "LINK_NOT_FOUND"

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    new-instance v2, Lcom/facebook/react/bridge/WritableNativeMap;

    .line 50
    .line 51
    invoke-direct {v2}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 52
    .line 53
    .line 54
    iget-object v3, p0, Lk6/a;->c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;

    .line 55
    .line 56
    iget-object v3, v3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;->content:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;

    .line 57
    .line 58
    iget-object v3, v3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;->title:Ljava/lang/String;

    .line 59
    .line 60
    const-string v4, "title"

    .line 61
    .line 62
    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v3, p0, Lk6/a;->c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;

    .line 66
    .line 67
    iget-object v3, v3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;->content:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;

    .line 68
    .line 69
    iget-object v3, v3, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;->description:Ljava/lang/String;

    .line 70
    .line 71
    const-string v4, "description"

    .line 72
    .line 73
    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string v3, "content"

    .line 77
    .line 78
    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 79
    .line 80
    .line 81
    :try_start_0
    iget-object p0, p0, Lk6/a;->c:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;

    .line 82
    .line 83
    iget-object p0, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;->data:Lorg/json/JSONObject;

    .line 84
    .line 85
    invoke-static {p0}, Lj6/a;->b(Lorg/json/JSONObject;)Lcom/facebook/react/bridge/WritableMap;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-interface {v1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :catchall_0
    move-exception p0

    .line 94
    sget-object v2, Lk6/a;->d:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    const-string v3, "Couldn\'t parse the DDL data due to: %s"

    .line 105
    .line 106
    invoke-static {v3, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-static {v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    new-instance p0, Lcom/facebook/react/bridge/WritableNativeMap;

    .line 114
    .line 115
    invoke-direct {p0}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-interface {v1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 119
    .line 120
    .line 121
    :goto_0
    const-string p0, "LINK_MATCHED"

    .line 122
    .line 123
    :goto_1
    const-string v0, "resolution"

    .line 124
    .line 125
    invoke-interface {v1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return-object v1
.end method

.method public getEventType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "deep-linking.linkResolved"

    .line 2
    .line 3
    return-object p0
.end method
