.class Lcom/optimove/android/optimobile/InAppContract;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/InAppContract$InAppMessageTable;,
        Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;,
        Lcom/optimove/android/optimobile/InAppContract$MarkInAppInboxMessageAsReadCallable;,
        Lcom/optimove/android/optimobile/InAppContract$DeleteInAppInboxMessageCallable;,
        Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;,
        Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxCallable;,
        Lcom/optimove/android/optimobile/InAppContract$SaveInAppMessagesCallable;,
        Lcom/optimove/android/optimobile/InAppContract$TrackMessageDismissedRunnable;,
        Lcom/optimove/android/optimobile/InAppContract$ClearDbRunnable;
    }
.end annotation


# static fields
.field private static final ASC_SORT_ORDER:Ljava/lang/String; = "sentAt ASC, updatedAt ASC, inAppId ASC"

.field private static final DESC_SORT_ORDER:Ljava/lang/String; = "sentAt DESC, updatedAt DESC, inAppId DESC"

.field private static final STORED_IN_APP_LIMIT:Ljava/lang/Integer;

.field private static final dbDateFormat:Ljava/text/SimpleDateFormat;

.field private static final incomingDateFormat:Ljava/text/SimpleDateFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 4
    .line 5
    const-string v2, "yyyy-MM-dd HH:mm:ss"

    .line 6
    .line 7
    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/optimove/android/optimobile/InAppContract;->dbDateFormat:Ljava/text/SimpleDateFormat;

    .line 11
    .line 12
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 13
    .line 14
    const-string v3, "yyyy-MM-dd\'T\'HH:mm:ssZ"

    .line 15
    .line 16
    invoke-direct {v2, v3, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Lcom/optimove/android/optimobile/InAppContract;->incomingDateFormat:Ljava/text/SimpleDateFormat;

    .line 20
    .line 21
    const/16 v1, 0x32

    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sput-object v1, Lcom/optimove/android/optimobile/InAppContract;->STORED_IN_APP_LIMIT:Ljava/lang/Integer;

    .line 28
    .line 29
    const-string v1, "UTC"

    .line 30
    .line 31
    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$000()Ljava/text/SimpleDateFormat;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/InAppContract;->dbDateFormat:Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic access$100()Ljava/lang/Integer;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/InAppContract;->STORED_IN_APP_LIMIT:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic access$200()Ljava/text/SimpleDateFormat;
    .locals 1

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/InAppContract;->incomingDateFormat:Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    return-object v0
.end method

.method static getNullableDate(Landroid/database/Cursor;Ljava/lang/String;)Ljava/util/Date;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    sget-object p1, Lcom/optimove/android/optimobile/InAppContract;->dbDateFormat:Ljava/text/SimpleDateFormat;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method static getNullableJsonObject(Landroid/database/Cursor;Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance p1, Lorg/json/JSONObject;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method
