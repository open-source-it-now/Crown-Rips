.class final Lcom/optimove/android/optimobile/AnalyticsContract;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/AnalyticsContract$StatsCallHomeRunnable;,
        Lcom/optimove/android/optimobile/AnalyticsContract$FlushEventsRunnable;,
        Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;,
        Lcom/optimove/android/optimobile/AnalyticsContract$AnalyticsEvent;
    }
.end annotation


# static fields
.field static final EVENT_TYPE_ASSOCIATE_USER:Ljava/lang/String; = "k.stats.userAssociated"

.field static final EVENT_TYPE_BACKGROUND:Ljava/lang/String; = "k.bg"

.field private static final EVENT_TYPE_CALL_HOME:Ljava/lang/String; = "k.stats.installTracked"

.field static final EVENT_TYPE_CLEAR_USER_ASSOCIATION:Ljava/lang/String; = "k.stats.userAssociationCleared"

.field static final EVENT_TYPE_DEEP_LINK_MATCHED:Ljava/lang/String; = "k.deepLink.matched"

.field static final EVENT_TYPE_ENTERED_BEACON_PROXIMITY:Ljava/lang/String; = "k.engage.beaconEnteredProximity"

.field static final EVENT_TYPE_LOCATION_UPDATED:Ljava/lang/String; = "k.engage.locationUpdated"

.field static final EVENT_TYPE_MESSAGE_DELIVERED:Ljava/lang/String; = "k.message.delivered"

.field static final EVENT_TYPE_MESSAGE_DISMISSED:Ljava/lang/String; = "k.message.dismissed"

.field static final EVENT_TYPE_MESSAGE_OPENED:Ljava/lang/String; = "k.message.opened"

.field static final EVENT_TYPE_MESSAGE_READ:Ljava/lang/String; = "k.message.read"

.field static final EVENT_TYPE_OM_DISMISSED:Ljava/lang/String; = "optimove.om.dismissed"

.field static final EVENT_TYPE_OM_INTERCEPTED:Ljava/lang/String; = "optimove.om.intercepted"

.field static final EVENT_TYPE_PUSH_DEVICE_REGISTERED:Ljava/lang/String; = "k.push.deviceRegistered"

.field static final EVENT_TYPE_PUSH_DEVICE_UNSUBSCRIBED:Ljava/lang/String; = "k.push.deviceUnsubscribed"

.field static final EVENT_TYPE_PUSH_NOTIFICATION_ENABLEMENT_CHANGED:Ljava/lang/String; = "k.push.notificationEnablementChanged"

.field static final MESSAGE_DELETED_FROM_INBOX:Ljava/lang/String; = "k.message.inbox.deleted"

.field static final MESSAGE_TYPE_IN_APP:I = 0x2

.field static final MESSAGE_TYPE_PUSH:I = 0x1


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic access$000(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/optimove/android/optimobile/AnalyticsContract;->scheduleEventSync(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static scheduleEventSync(Landroid/content/Context;)V
    .locals 4

    .line 1
    new-instance v0, Landroidx/work/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/work/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroidx/work/n;->b:Landroidx/work/n;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/work/c$a;->b(Landroidx/work/n;)Landroidx/work/c$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/work/c$a;->a()Landroidx/work/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Landroidx/work/o$a;

    .line 17
    .line 18
    const-class v2, Lcom/optimove/android/optimobile/AnalyticsUploadWorker;

    .line 19
    .line 20
    invoke-direct {v1, v2}, Landroidx/work/o$a;-><init>(Ljava/lang/Class;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroidx/work/y$a;->e(Landroidx/work/c;)Landroidx/work/y$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroidx/work/o$a;

    .line 28
    .line 29
    const-wide/16 v1, 0x1

    .line 30
    .line 31
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2, v3}, Landroidx/work/y$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/y$a;

    .line 34
    .line 35
    .line 36
    invoke-static {p0}, Landroidx/work/x;->g(Landroid/content/Context;)Landroidx/work/x;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    sget-object v1, Lcom/optimove/android/optimobile/AnalyticsUploadWorker;->TAG:Ljava/lang/String;

    .line 41
    .line 42
    sget-object v2, Landroidx/work/g;->a:Landroidx/work/g;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/work/y$a;->b()Landroidx/work/y;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroidx/work/o;

    .line 49
    .line 50
    invoke-virtual {p0, v1, v2, v0}, Landroidx/work/x;->e(Ljava/lang/String;Landroidx/work/g;Landroidx/work/o;)Landroidx/work/p;

    .line 51
    .line 52
    .line 53
    return-void
.end method
