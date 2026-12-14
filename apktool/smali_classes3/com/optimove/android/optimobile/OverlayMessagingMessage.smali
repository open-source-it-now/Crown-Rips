.class public Lcom/optimove/android/optimobile/OverlayMessagingMessage;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;
    }
.end annotation


# instance fields
.field private final content:Lorg/json/JSONObject;

.field private final data:Lorg/json/JSONObject;

.field private final id:J

.field private final type:Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;


# direct methods
.method constructor <init>(JLorg/json/JSONObject;Lorg/json/JSONObject;Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->id:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->content:Lorg/json/JSONObject;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->data:Lorg/json/JSONObject;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->type:Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getContent()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->content:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public getData()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->data:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getType()Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/OverlayMessagingMessage;->type:Lcom/optimove/android/optimobile/OverlayMessagingMessage$MessageType;

    .line 2
    .line 3
    return-object p0
.end method
