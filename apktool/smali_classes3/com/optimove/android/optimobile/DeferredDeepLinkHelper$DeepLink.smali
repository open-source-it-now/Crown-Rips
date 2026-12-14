.class public Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DeepLink"
.end annotation


# instance fields
.field public content:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;

.field public data:Lorg/json/JSONObject;

.field final synthetic this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

.field public url:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Ljava/net/URL;Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;->this$0:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iput-object p2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;->url:Ljava/lang/String;

    .line 11
    .line 12
    const-string p2, "linkData"

    .line 13
    .line 14
    invoke-virtual {p3, p2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iput-object p2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;->data:Lorg/json/JSONObject;

    .line 19
    .line 20
    const-string p2, "content"

    .line 21
    .line 22
    invoke-virtual {p3, p2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const-string p3, "title"

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p2, p3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object p3, v1

    .line 41
    :goto_0
    const-string v0, "description"

    .line 42
    .line 43
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    :cond_1
    new-instance p2, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;

    .line 54
    .line 55
    invoke-direct {p2, p1, p3, v1}, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;-><init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iput-object p2, p0, Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;->content:Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkContent;

    .line 59
    .line 60
    return-void
.end method
