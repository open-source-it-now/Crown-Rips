.class final Lcom/optimove/android/optimobile/ImplementationUtil;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;,
        Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;
    }
.end annotation


# static fields
.field private static instance:Lcom/optimove/android/optimobile/ImplementationUtil;


# instance fields
.field private availableMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

.field private firebaseMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->UNKNOWN:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    iput-object v0, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->firebaseMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->UNKNOWN:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    iput-object v0, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->firebaseMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 5
    const-string v0, "com.google.android.gms.common.GoogleApiAvailabilityLight"

    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/ImplementationUtil;->canLoadClass(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    invoke-static {}, Lcom/google/android/gms/common/GoogleApiAvailabilityLight;->getInstance()Lcom/google/android/gms/common/GoogleApiAvailabilityLight;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/google/android/gms/common/GoogleApiAvailabilityLight;->isGooglePlayServicesAvailable(Landroid/content/Context;)I

    move-result v0

    if-nez v0, :cond_2

    .line 7
    sget-object p1, Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;->FCM:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

    iput-object p1, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->availableMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

    .line 8
    const-string p1, "com.google.firebase.iid.FirebaseInstanceId"

    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/ImplementationUtil;->canLoadClass(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 9
    sget-object p1, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->DEPRECATED_1:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    iput-object p1, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->firebaseMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    return-void

    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/optimove/android/optimobile/ImplementationUtil;->hasLatestFirebaseMessaging()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 11
    sget-object p1, Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;->LATEST:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    iput-object p1, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->firebaseMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    :cond_1
    return-void

    .line 12
    :cond_2
    const-string v0, "com.huawei.hms.api.HuaweiApiAvailability"

    invoke-direct {p0, v0}, Lcom/optimove/android/optimobile/ImplementationUtil;->canLoadClass(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 13
    invoke-static {}, Lcom/huawei/hms/api/HuaweiApiAvailability;->getInstance()Lcom/huawei/hms/api/HuaweiApiAvailability;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/huawei/hms/api/HuaweiApiAvailability;->isHuaweiMobileServicesAvailable(Landroid/content/Context;)I

    move-result p1

    if-nez p1, :cond_3

    .line 14
    sget-object p1, Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;->HMS:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

    iput-object p1, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->availableMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

    return-void

    .line 15
    :cond_3
    sget-object p1, Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;->NONE:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

    iput-object p1, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->availableMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

    return-void
.end method

.method private canLoadClass(Ljava/lang/String;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :catch_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method static getInstance(Landroid/content/Context;)Lcom/optimove/android/optimobile/ImplementationUtil;
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/ImplementationUtil;->instance:Lcom/optimove/android/optimobile/ImplementationUtil;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const-class v0, Lcom/optimove/android/optimobile/ImplementationUtil;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    new-instance v1, Lcom/optimove/android/optimobile/ImplementationUtil;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/optimove/android/optimobile/ImplementationUtil;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, Lcom/optimove/android/optimobile/ImplementationUtil;->instance:Lcom/optimove/android/optimobile/ImplementationUtil;

    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-object v1

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p0
.end method

.method private hasLatestFirebaseMessaging()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->getInstance()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "getToken"

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :catch_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method


# virtual methods
.method getAvailableFirebaseMessagingApi()Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->firebaseMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$FirebaseMessagingApi;

    .line 2
    .line 3
    return-object p0
.end method

.method getAvailableMessagingApi()Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/ImplementationUtil;->availableMessagingApi:Lcom/optimove/android/optimobile/ImplementationUtil$MessagingApi;

    .line 2
    .line 3
    return-object p0
.end method
