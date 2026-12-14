.class public Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InAppButtonPress"
.end annotation


# instance fields
.field private final deepLinkData:Lorg/json/JSONObject;

.field private final messageData:Lorg/json/JSONObject;

.field private final messageId:I


# direct methods
.method constructor <init>(Lorg/json/JSONObject;ILorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->deepLinkData:Lorg/json/JSONObject;

    .line 5
    .line 6
    iput p2, p0, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->messageId:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->messageData:Lorg/json/JSONObject;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getDeepLinkData()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->deepLinkData:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMessageData()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->messageData:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMessageId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;->messageId:I

    .line 2
    .line 3
    return p0
.end method
