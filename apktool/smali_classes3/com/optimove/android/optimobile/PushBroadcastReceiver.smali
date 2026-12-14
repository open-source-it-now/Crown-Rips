.class public Lcom/optimove/android/optimobile/PushBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;
    }
.end annotation


# static fields
.field public static ACTION_BUTTON_CLICKED:Ljava/lang/String; = "com.optimove.push.BUTTON_CLICKED"

.field public static ACTION_PUSH_DISMISSED:Ljava/lang/String; = "com.optimove.push.DISMISSED"

.field public static ACTION_PUSH_OPENED:Ljava/lang/String; = "com.optimove.push.OPENED"

.field public static ACTION_PUSH_RECEIVED:Ljava/lang/String; = "com.optimove.push.RECEIVED"

.field static final DEFAULT_CHANNEL_ID:Ljava/lang/String; = "optimobile_ch_general"

.field static final EXTRAS_KEY_BUTTON_ID:Ljava/lang/String; = "com.optimove.push.message.button.id"

.field static final EXTRAS_KEY_TICKLE_ID:Ljava/lang/String; = "com.optimove.inapp.tickle.id"

.field static final IMPORTANT_CHANNEL_ID:Ljava/lang/String; = "optimobile_ch_important"

.field protected static final OPTIMOBILE_NOTIFICATION_TAG:Ljava/lang/String; = "optimobile"

.field public static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.PushBroadcastReceiver"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->getInstance()Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/OptimoveOverlayMessaging;->onPushTriggerReceived()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method static synthetic access$000(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->showNotification(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$100(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->finishPendingResultSafely(Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method protected static addDeepLinkExtras(Lcom/optimove/android/optimobile/PushMessage;Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/PushMessage;->getTickleId()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    const/4 v0, -0x1

    .line 17
    if-ne p0, v0, :cond_1

    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    const-string v0, "com.optimove.inapp.tickle.id"

    .line 21
    .line 22
    invoke-virtual {p1, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private attachButtons(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification$Builder;Lorg/json/JSONArray;)V
    .locals 5

    .line 1
    const/4 p0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p4}, Lorg/json/JSONArray;->length()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-ge p0, v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p4, p0}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "text"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "id"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v2, Landroid/content/Intent;

    .line 25
    .line 26
    const-class v3, Lcom/optimove/android/optimobile/PushOpenInvisibleActivity;

    .line 27
    .line 28
    invoke-direct {v2, p1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    const-string v3, "com.optimove.push.message"

    .line 32
    .line 33
    invoke-virtual {v2, v3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    const-string v3, "com.optimove.push.message.button.id"

    .line 37
    .line 38
    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v2, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    const/high16 v0, 0x18000000

    .line 49
    .line 50
    invoke-virtual {v2, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getTimeSent()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    long-to-int v0, v3

    .line 58
    add-int/lit8 v3, p0, 0x1

    .line 59
    .line 60
    add-int/2addr v0, v3

    .line 61
    const/high16 v3, 0x44000000    # 512.0f

    .line 62
    .line 63
    invoke-static {p1, v0, v2, v3}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v2, Landroid/app/Notification$Action$Builder;

    .line 68
    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-direct {v2, v3, v1, v0}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p3, v0}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catch_0
    move-exception v0

    .line 82
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {v0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    add-int/lit8 p0, p0, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    return-void
.end method

.method private channelSetup(Landroid/app/NotificationManager;)V
    .locals 7

    .line 1
    const-string p0, "optimobile_ch_general"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "optimobile_ch_important"

    .line 8
    .line 9
    invoke-virtual {p1, v1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x4

    .line 14
    const/4 v4, 0x0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Landroid/app/NotificationChannel;

    .line 18
    .line 19
    const-string v5, "General"

    .line 20
    .line 21
    const/4 v6, 0x3

    .line 22
    invoke-direct {v0, p0, v5, v6}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v4, v4}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 26
    .line 27
    .line 28
    new-array p0, v3, [J

    .line 29
    .line 30
    fill-array-data p0, :array_0

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/app/NotificationChannel;->setVibrationPattern([J)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    if-nez v2, :cond_1

    .line 40
    .line 41
    new-instance p0, Landroid/app/NotificationChannel;

    .line 42
    .line 43
    const-string v0, "Important"

    .line 44
    .line 45
    invoke-direct {p0, v1, v0, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v4, v4}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 49
    .line 50
    .line 51
    new-array v0, v3, [J

    .line 52
    .line 53
    fill-array-data v0, :array_1

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroid/app/NotificationChannel;->setVibrationPattern([J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p0}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void

    .line 63
    :array_0
    .array-data 8
        0x0
        0xfa
        0xfa
        0xfa
    .end array-data

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    :array_1
    .array-data 8
        0x0
        0xfa
        0xfa
        0xfa
    .end array-data
.end method

.method private finishPendingResultSafely(Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 6
    .line 7
    const-string p1, "PushBroadcastReceiver Broadcast already finished"

    .line 8
    .line 9
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private getLaunchIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/content/Intent;
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->getPushOpenActivityIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    const-string p2, "Intent to handle push notification open does not specify a component, ignoring. Override PushBroadcastReceiver#getPushOpenActivityIntent to change this behaviour."

    .line 18
    .line 19
    invoke-static {p0, p2}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    :try_start_0
    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-class v2, Landroid/app/Activity;

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    goto :goto_0

    .line 38
    :catch_0
    sget-object v1, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 39
    .line 40
    new-instance v2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v3, "Activity intent to handle a content push open was provided, but it is not for an Activity, check: "

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v1, v0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    move-object v0, p1

    .line 65
    :goto_0
    if-nez v0, :cond_2

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_2
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getUrl()Landroid/net/Uri;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    new-instance p0, Landroid/content/Intent;

    .line 75
    .line 76
    const-string p1, "android.intent.action.VIEW"

    .line 77
    .line 78
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getUrl()Landroid/net/Uri;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-direct {p0, p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    invoke-static {p2, p0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->addDeepLinkExtras(Lcom/optimove/android/optimobile/PushMessage;Landroid/content/Intent;)V

    .line 86
    .line 87
    .line 88
    return-object p0
.end method

.method private getNotificationId(Lcom/optimove/android/optimobile/PushMessage;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/PushMessage;->getTickleId()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/PushMessage;->getTimeSent()J

    .line 9
    .line 10
    .line 11
    move-result-wide p0

    .line 12
    long-to-int p0, p0

    .line 13
    :cond_0
    return p0
.end method

.method private getPendingDismissedIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/app/PendingIntent;
    .locals 2

    .line 1
    new-instance p0, Landroid/content/Intent;

    .line 2
    .line 3
    sget-object v0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->ACTION_PUSH_DISMISSED:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "com.optimove.push.message"

    .line 9
    .line 10
    invoke-virtual {p0, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getTimeSent()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    long-to-int p2, v0

    .line 25
    add-int/lit8 p2, p2, -0x1

    .line 26
    .line 27
    const/high16 v0, 0x4c000000    # 3.3554432E7f

    .line 28
    .line 29
    invoke-static {p1, p2, p0, v0}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private getPendingOpenIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/app/PendingIntent;
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->getLaunchIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/content/Intent;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 16
    .line 17
    const-class v2, Lcom/optimove/android/optimobile/PushOpenInvisibleActivity;

    .line 18
    .line 19
    invoke-direct {v1, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    const-string v2, "com.optimove.push.message"

    .line 23
    .line 24
    invoke-virtual {v1, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getUrl()Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    :cond_1
    const/high16 v2, 0x18000000

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-static {p1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->isMIUI(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/high16 v3, 0xc000000

    .line 52
    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    const/high16 v0, 0x10000000

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    const-string v0, "MIUI_LAUNCH_INTENT"

    .line 61
    .line 62
    invoke-virtual {v1, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getTimeSent()J

    .line 66
    .line 67
    .line 68
    move-result-wide v4

    .line 69
    long-to-int p0, v4

    .line 70
    invoke-static {p1, p0, v1, v3}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_3
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    new-array p0, p0, [Landroid/content/Intent;

    .line 83
    .line 84
    invoke-interface {v0, p0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getTimeSent()J

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    long-to-int p2, v0

    .line 92
    invoke-static {p1, p2, p0, v3}, Landroid/app/PendingIntent;->getActivities(Landroid/content/Context;I[Landroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method

.method private handleButtonClick(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1, v0}, Lcom/optimove/android/optimobile/Optimobile;->pushTrackOpen(Landroid/content/Context;I)V
    :try_end_0
    .catch Lcom/optimove/android/optimobile/Optimobile$UninitializedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    sget-object v0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "Failed to track the push opening won button click -- Optimobile is not initialised."

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->pushActionHandler:Lcom/optimove/android/optimobile/PushActionHandlerInterface;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0, p1, p2, p3}, Lcom/optimove/android/optimobile/PushActionHandlerInterface;->handle(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const-string p3, "notification"

    .line 24
    .line 25
    invoke-virtual {p1, p3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Landroid/app/NotificationManager;

    .line 30
    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    const-string p3, "optimobile"

    .line 35
    .line 36
    invoke-direct {p0, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->getNotificationId(Lcom/optimove/android/optimobile/PushMessage;)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-virtual {p1, p3, p0}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private static isIntentResolved(Landroid/content/Context;Landroid/content/Intent;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/high16 v0, 0x10000

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private static isMIUI(Landroid/content/Context;)Z
    .locals 5

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "miui.intent.action.OP_AUTO_START"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "android.intent.category.DEFAULT"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->isIntentResolved(Landroid/content/Context;Landroid/content/Intent;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    new-instance v0, Landroid/content/Intent;

    .line 21
    .line 22
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v2, Landroid/content/ComponentName;

    .line 26
    .line 27
    const-string v3, "com.miui.permcenter.autostart.AutoStartManagementActivity"

    .line 28
    .line 29
    const-string v4, "com.miui.securitycenter"

    .line 30
    .line 31
    invoke-direct {v2, v4, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->isIntentResolved(Landroid/content/Context;Landroid/content/Intent;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    new-instance v0, Landroid/content/Intent;

    .line 45
    .line 46
    const-string v2, "miui.intent.action.POWER_HIDE_MODE_APP_LIST"

    .line 47
    .line 48
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->isIntentResolved(Landroid/content/Context;Landroid/content/Intent;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-nez v0, :cond_1

    .line 60
    .line 61
    new-instance v0, Landroid/content/Intent;

    .line 62
    .line 63
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 64
    .line 65
    .line 66
    new-instance v1, Landroid/content/ComponentName;

    .line 67
    .line 68
    const-string v2, "com.miui.powercenter.PowerSettings"

    .line 69
    .line 70
    invoke-direct {v1, v4, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->isIntentResolved(Landroid/content/Context;Landroid/content/Intent;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_0

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    const/4 p0, 0x0

    .line 85
    return p0

    .line 86
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 87
    return p0
.end method

.method private maybeAddSound(Landroid/content/Context;Landroid/app/Notification$Builder;Landroid/app/NotificationManager;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 3

    .line 1
    invoke-virtual {p4}, Lcom/optimove/android/optimobile/PushMessage;->getSound()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p2, 0x2

    .line 6
    invoke-static {p2}, Landroid/media/RingtoneManager;->getDefaultUri(I)Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object p4

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "raw"

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, p0, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    new-instance p4, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v0, "android.resource://"

    .line 34
    .line 35
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, "/raw/"

    .line 46
    .line 47
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 58
    .line 59
    .line 60
    move-result-object p4

    .line 61
    :cond_0
    if-nez p3, :cond_1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const-string p0, "optimobile_ch_general"

    .line 65
    .line 66
    invoke-virtual {p3, p0}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    invoke-virtual {p0}, Landroid/app/NotificationChannel;->getImportance()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-gt v0, p2, :cond_3

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-virtual {p3}, Landroid/app/NotificationManager;->getCurrentInterruptionFilter()I

    .line 85
    .line 86
    .line 87
    move-result p3

    .line 88
    const/4 v0, 0x1

    .line 89
    if-eqz p3, :cond_6

    .line 90
    .line 91
    const/4 v1, 0x0

    .line 92
    if-eq p3, v0, :cond_4

    .line 93
    .line 94
    if-eq p3, p2, :cond_5

    .line 95
    .line 96
    const/4 p0, 0x3

    .line 97
    if-eq p3, p0, :cond_6

    .line 98
    .line 99
    const/4 p0, 0x4

    .line 100
    if-eq p3, p0, :cond_6

    .line 101
    .line 102
    :cond_4
    move v0, v1

    .line 103
    goto :goto_0

    .line 104
    :cond_5
    invoke-virtual {p0}, Landroid/app/NotificationChannel;->canBypassDnd()Z

    .line 105
    .line 106
    .line 107
    move-result p0

    .line 108
    xor-int/2addr v0, p0

    .line 109
    :cond_6
    :goto_0
    if-eqz v0, :cond_7

    .line 110
    .line 111
    :goto_1
    return-void

    .line 112
    :cond_7
    :try_start_0
    invoke-static {p1, p4}, Landroid/media/RingtoneManager;->getRingtone(Landroid/content/Context;Landroid/net/Uri;)Landroid/media/Ringtone;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0}, Landroid/media/Ringtone;->play()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :catch_0
    move-exception p0

    .line 121
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method private processPushMessage(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->getNotificationBuilder(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/app/Notification$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    if-nez v4, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getPictureUrl()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;

    .line 19
    .line 20
    move-object v1, p0

    .line 21
    move-object v2, p1

    .line 22
    move-object v5, p2

    .line 23
    invoke-direct/range {v0 .. v5}, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;-><init>(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Landroid/app/Notification$Builder;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    new-array p0, p0, [Ljava/lang/Void;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    move-object v1, p0

    .line 34
    move-object v2, p1

    .line 35
    move-object v5, p2

    .line 36
    invoke-virtual {v4}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-direct {v1, v2, v5, p0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->showNotification(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private showNotification(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification;)V
    .locals 1

    .line 1
    const-string v0, "notification"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/app/NotificationManager;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const-string v0, "optimobile"

    .line 13
    .line 14
    invoke-direct {p0, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->getNotificationId(Lcom/optimove/android/optimobile/PushMessage;)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-virtual {p1, v0, p0, p3}, Landroid/app/NotificationManager;->notify(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method protected getNotificationBuilder(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/app/Notification$Builder;
    .locals 7

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->getPendingOpenIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/app/PendingIntent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->getPendingDismissedIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/app/PendingIntent;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "notification"

    .line 10
    .line 11
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Landroid/app/NotificationManager;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    return-object v3

    .line 21
    :cond_0
    invoke-direct {p0, v2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->channelSetup(Landroid/app/NotificationManager;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getChannel()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v2, v4}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    new-instance v4, Landroid/app/Notification$Builder;

    .line 35
    .line 36
    const-string v5, "optimobile_ch_general"

    .line 37
    .line 38
    invoke-direct {v4, p1, v5}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance v4, Landroid/app/Notification$Builder;

    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getChannel()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-direct {v4, p1, v5}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    invoke-virtual {v5}, LU5/f;->A()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    sget v6, LU5/f;->w:I

    .line 63
    .line 64
    :goto_1
    if-eqz v5, :cond_3

    .line 65
    .line 66
    invoke-virtual {v5}, LU5/f;->z()Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    :cond_3
    invoke-virtual {v4, v6}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getTitle()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getMessage()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    const/4 v6, 0x1

    .line 91
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-virtual {v5, v0}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 100
    .line 101
    .line 102
    if-eqz v3, :cond_4

    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    invoke-virtual {v4, v0}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    .line 109
    .line 110
    .line 111
    :cond_4
    invoke-direct {p0, p1, v4, v2, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->maybeAddSound(Landroid/content/Context;Landroid/app/Notification$Builder;Landroid/app/NotificationManager;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4, v6}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 115
    .line 116
    .line 117
    new-instance v0, Landroid/app/Notification$BigTextStyle;

    .line 118
    .line 119
    invoke-direct {v0}, Landroid/app/Notification$BigTextStyle;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getMessage()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v0, v1}, Landroid/app/Notification$BigTextStyle;->bigText(Ljava/lang/CharSequence;)Landroid/app/Notification$BigTextStyle;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {v4, v0}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getButtons()Lorg/json/JSONArray;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-eqz v0, :cond_5

    .line 138
    .line 139
    invoke-direct {p0, p1, p2, v4, v0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->attachButtons(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification$Builder;Lorg/json/JSONArray;)V

    .line 140
    .line 141
    .line 142
    :cond_5
    return-object v4
.end method

.method protected getPushOpenActivityIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/content/Intent;
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const-string p0, "com.optimove.push.message"

    .line 18
    .line 19
    invoke-virtual {p1, p0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    const p0, 0x10008000

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :catch_0
    return-object p0
.end method

.method protected maybeTriggerInAppSync(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/OptimoveInApp;->isInAppEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getTickleId()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    const/4 v0, -0x1

    .line 17
    if-ne p2, v0, :cond_1

    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    sget-object p2, Lcom/optimove/android/optimobile/Optimobile;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 21
    .line 22
    new-instance v0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$1;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver$1;-><init>(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method protected maybeTriggerOverlayMessagingSync(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 0

    .line 1
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LU5/f;->M()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->isOverlayMessagingTrigger()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    :goto_0
    return-void

    .line 19
    :cond_1
    sget-object p0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 20
    .line 21
    new-instance p1, Lcom/optimove/android/optimobile/F;

    .line 22
    .line 23
    invoke-direct {p1}, Lcom/optimove/android/optimobile/F;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method protected onBackgroundPush(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 0

    .line 1
    return-void
.end method

.method protected onPushDismissed(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 1

    .line 1
    sget-object p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "Push dismissed"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getId()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/Optimobile;->pushTrackDismissed(Landroid/content/Context;I)V
    :try_end_0
    .catch Lcom/optimove/android/optimobile/Optimobile$UninitializedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 17
    .line 18
    const-string p1, "Failed to track the push dismissal -- Optimobile is not initialised."

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method protected onPushOpened(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 1

    .line 1
    sget-object p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "Push opened"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getId()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/Optimobile;->pushTrackOpen(Landroid/content/Context;I)V
    :try_end_0
    .catch Lcom/optimove/android/optimobile/Optimobile$UninitializedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 17
    .line 18
    const-string p1, "Failed to track the push opening -- Optimobile is not initialised."

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method protected onPushReceived(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Push received"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->pushTrackDelivered(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->maybeTriggerOverlayMessagingSync(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->maybeTriggerInAppSync(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->runBackgroundHandler()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->onBackgroundPush(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->hasTitleAndMessage()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-static {p1}, Landroidx/core/app/n;->d(Landroid/content/Context;)Landroidx/core/app/n;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/core/app/n;->a()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->processPushMessage(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.optimove.push.message"

    .line 6
    .line 7
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lcom/optimove/android/optimobile/PushMessage;

    .line 12
    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v2, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->ACTION_PUSH_RECEIVED:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, p1, v1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->onPushReceived(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    sget-object v2, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->ACTION_PUSH_OPENED:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0, p1, v1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->onPushOpened(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    sget-object v2, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->ACTION_PUSH_DISMISSED:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0, p1, v1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->onPushDismissed(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    sget-object v2, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->ACTION_BUTTON_CLICKED:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    const-string v0, "com.optimove.push.message.button.id"

    .line 63
    .line 64
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-direct {p0, p1, v1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->handleButtonClick(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_4
    :goto_0
    return-void
.end method

.method protected pushTrackDelivered(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance p0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 10
    .line 11
    .line 12
    const-string v0, "id"

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getId()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    invoke-virtual {p0, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 19
    .line 20
    .line 21
    const-string p2, "k.message.delivered"

    .line 22
    .line 23
    invoke-static {p1, p2, p0}, Lcom/optimove/android/optimobile/Optimobile;->trackEvent(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception p0

    .line 28
    sget-object p1, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->TAG:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
