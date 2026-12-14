.class Lcom/optimove/android/optimobile/InAppMessage;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private badgeConfig:Lorg/json/JSONObject;

.field private final content:Lorg/json/JSONObject;

.field private data:Lorg/json/JSONObject;

.field private dismissedAt:Ljava/util/Date;

.field private expiresAt:Ljava/util/Date;

.field private final inAppId:I

.field private final inbox:Lorg/json/JSONObject;

.field private inboxDeletedAt:Ljava/util/Date;

.field private presentedWhen:Ljava/lang/String;

.field private readAt:Ljava/util/Date;

.field private sentAt:Ljava/util/Date;

.field private updatedAt:Ljava/util/Date;


# direct methods
.method constructor <init>(ILjava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Date;)V
    .locals 1

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->dismissedAt:Ljava/util/Date;

    .line 25
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->expiresAt:Ljava/util/Date;

    .line 26
    iput p1, p0, Lcom/optimove/android/optimobile/InAppMessage;->inAppId:I

    .line 27
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppMessage;->presentedWhen:Ljava/lang/String;

    .line 28
    iput-object p3, p0, Lcom/optimove/android/optimobile/InAppMessage;->content:Lorg/json/JSONObject;

    .line 29
    iput-object p4, p0, Lcom/optimove/android/optimobile/InAppMessage;->data:Lorg/json/JSONObject;

    .line 30
    iput-object p5, p0, Lcom/optimove/android/optimobile/InAppMessage;->inbox:Lorg/json/JSONObject;

    .line 31
    iput-object p6, p0, Lcom/optimove/android/optimobile/InAppMessage;->readAt:Ljava/util/Date;

    return-void
.end method

.method constructor <init>(ILorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Date;)V
    .locals 1

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->dismissedAt:Ljava/util/Date;

    .line 34
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->expiresAt:Ljava/util/Date;

    .line 35
    iput p1, p0, Lcom/optimove/android/optimobile/InAppMessage;->inAppId:I

    .line 36
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppMessage;->content:Lorg/json/JSONObject;

    .line 37
    iput-object p3, p0, Lcom/optimove/android/optimobile/InAppMessage;->data:Lorg/json/JSONObject;

    .line 38
    iput-object p4, p0, Lcom/optimove/android/optimobile/InAppMessage;->inbox:Lorg/json/JSONObject;

    .line 39
    iput-object p5, p0, Lcom/optimove/android/optimobile/InAppMessage;->readAt:Ljava/util/Date;

    return-void
.end method

.method constructor <init>(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->dismissedAt:Ljava/util/Date;

    .line 3
    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->expiresAt:Ljava/util/Date;

    .line 4
    const-string v0, "id"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->inAppId:I

    .line 5
    const-string v0, "presentedWhen"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->presentedWhen:Ljava/lang/String;

    .line 6
    const-string v0, "data"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->data:Lorg/json/JSONObject;

    .line 7
    const-string v0, "badge"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->badgeConfig:Lorg/json/JSONObject;

    .line 8
    const-string v0, "content"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->content:Lorg/json/JSONObject;

    .line 9
    const-string v0, "inbox"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optimobile/InAppMessage;->inbox:Lorg/json/JSONObject;

    .line 10
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v1, "yyyy-MM-dd\'T\'HH:mm:ssZ"

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 11
    const-string v1, "UTC"

    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 12
    const-string v1, "updatedAt"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v1

    iput-object v1, p0, Lcom/optimove/android/optimobile/InAppMessage;->updatedAt:Ljava/util/Date;

    .line 13
    const-string v1, "openedAt"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_0

    .line 14
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v1

    iput-object v1, p0, Lcom/optimove/android/optimobile/InAppMessage;->dismissedAt:Ljava/util/Date;

    .line 15
    :cond_0
    const-string v1, "expiresAt"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_1

    .line 16
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v1

    iput-object v1, p0, Lcom/optimove/android/optimobile/InAppMessage;->expiresAt:Ljava/util/Date;

    .line 17
    :cond_1
    const-string v1, "inboxDeletedAt"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    .line 18
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v1

    iput-object v1, p0, Lcom/optimove/android/optimobile/InAppMessage;->inboxDeletedAt:Ljava/util/Date;

    .line 19
    :cond_2
    const-string v1, "readAt"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    .line 20
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v1

    iput-object v1, p0, Lcom/optimove/android/optimobile/InAppMessage;->readAt:Ljava/util/Date;

    .line 21
    :cond_3
    const-string v1, "sentAt"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_4

    .line 22
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessage;->sentAt:Ljava/util/Date;

    :cond_4
    return-void
.end method


# virtual methods
.method getBadgeConfig()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->badgeConfig:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method getContent()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->content:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method getData()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->data:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method getDismissedAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->dismissedAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method getExpiresAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->expiresAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method getInAppId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->inAppId:I

    .line 2
    .line 3
    return p0
.end method

.method getInbox()Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->inbox:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method getInboxDeletedAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->inboxDeletedAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method getPresentedWhen()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->presentedWhen:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method getReadAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->readAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method getSentAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->sentAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method getUpdatedAt()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessage;->updatedAt:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method setDismissedAt(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessage;->dismissedAt:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method
