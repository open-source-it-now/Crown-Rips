.class public Lcom/optimove/android/optimobile/InAppInboxItem;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final DEFAULT_IMAGE_WIDTH:I

.field private availableFrom:Ljava/util/Date;

.field private availableTo:Ljava/util/Date;

.field private data:Lorg/json/JSONObject;

.field private dismissedAt:Ljava/util/Date;

.field private id:I

.field private imagePath:Ljava/lang/String;

.field private mediaBaseUrl:Ljava/lang/String;

.field private readAt:Ljava/util/Date;

.field private sentAt:Ljava/util/Date;

.field private subtitle:Ljava/lang/String;

.field private title:Ljava/lang/String;


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x12c

    .line 5
    .line 6
    iput v0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->DEFAULT_IMAGE_WIDTH:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getAvailableFrom()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->availableFrom:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAvailableTo()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->availableTo:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getData()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->data:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDismissedAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->dismissedAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->id:I

    .line 2
    .line 3
    return p0
.end method

.method public getImageUrl()Ljava/net/URL;
    .locals 1

    const/16 v0, 0x12c

    .line 1
    invoke-virtual {p0, v0}, Lcom/optimove/android/optimobile/InAppInboxItem;->getImageUrl(I)Ljava/net/URL;

    move-result-object p0

    return-object p0
.end method

.method public getImageUrl(I)Ljava/net/URL;
    .locals 2

    const/4 v0, 0x0

    if-lez p1, :cond_1

    .line 2
    iget-object v1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->imagePath:Ljava/lang/String;

    if-nez v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    :try_start_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->mediaBaseUrl:Ljava/lang/String;

    invoke-static {p0, v1, p1}, Lcom/optimove/android/optimobile/MediaHelper;->getCompletePictureUrl(Ljava/lang/String;Ljava/lang/String;I)Ljava/net/URL;

    move-result-object p0
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    :cond_1
    :goto_0
    return-object v0
.end method

.method public getSentAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->sentAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isRead()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->readAt:Ljava/util/Date;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method setAvailableFrom(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->availableFrom:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method setAvailableTo(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->availableTo:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method setData(Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->data:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-void
.end method

.method setDismissedAt(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->dismissedAt:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->id:I

    .line 2
    .line 3
    return-void
.end method

.method setImagePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->imagePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method setMediaBaseUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->mediaBaseUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method setReadAt(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->readAt:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method setSentAt(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->sentAt:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method setSubtitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppInboxItem;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
