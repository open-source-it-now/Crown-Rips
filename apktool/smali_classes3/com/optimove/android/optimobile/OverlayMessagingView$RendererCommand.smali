.class Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/OverlayMessagingView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "RendererCommand"
.end annotation


# instance fields
.field final close:Z

.field final events:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;",
            ">;"
        }
    .end annotation
.end field

.field final sdkActions:Lorg/json/JSONArray;


# direct methods
.method private constructor <init>(ZLjava/util/List;Lorg/json/JSONArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;",
            ">;",
            "Lorg/json/JSONArray;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->close:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->events:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;->sdkActions:Lorg/json/JSONArray;

    .line 9
    .line 10
    return-void
.end method

.method static parse(Lorg/json/JSONObject;)Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const-string v1, "events"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lcom/optimove/android/optimobile/OverlayMessagingRendererEvent;->parseAll(Lorg/json/JSONArray;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;

    .line 16
    .line 17
    const-string v3, "close"

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-virtual {p0, v3, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-object v0, v1

    .line 32
    :goto_0
    const-string v1, "executeSdkActions"

    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {v2, v3, v0, p0}, Lcom/optimove/android/optimobile/OverlayMessagingView$RendererCommand;-><init>(ZLjava/util/List;Lorg/json/JSONArray;)V

    .line 39
    .line 40
    .line 41
    return-object v2
.end method
