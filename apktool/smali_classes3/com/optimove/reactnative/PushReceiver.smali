.class public Lcom/optimove/reactnative/PushReceiver;
.super Lcom/optimove/android/optimobile/PushBroadcastReceiver;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/optimove/reactnative/PushReceiver;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/reactnative/PushReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/optimove/reactnative/PushReceiver;->getPushOpenActivityIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/content/Intent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 v2, 0x0

    .line 21
    :try_start_0
    invoke-virtual {v1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-object v3, v2

    .line 31
    :goto_0
    if-nez v3, :cond_2

    .line 32
    .line 33
    :goto_1
    return-void

    .line 34
    :cond_2
    invoke-static {}, Lj6/d;->d()Lj6/d;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3}, Lj6/d;->e()Lcom/facebook/react/bridge/ReactContext;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    invoke-static {}, Lj6/d;->d()Lj6/d;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Lj6/d;->e()Lcom/facebook/react/bridge/ReactContext;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    :cond_3
    if-eqz v2, :cond_4

    .line 57
    .line 58
    invoke-virtual {v2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-static {p1, v2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->addDeepLinkExtras(Lcom/optimove/android/optimobile/PushMessage;Landroid/content/Intent;)V

    .line 63
    .line 64
    .line 65
    :cond_4
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/PushMessage;->getUrl()Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_5

    .line 70
    .line 71
    new-instance v0, Landroid/content/Intent;

    .line 72
    .line 73
    const-string v2, "android.intent.action.VIEW"

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/PushMessage;->getUrl()Landroid/net/Uri;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1, v0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->addDeepLinkExtras(Lcom/optimove/android/optimobile/PushMessage;Landroid/content/Intent;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p0}, Landroid/app/TaskStackBuilder;->create(Landroid/content/Context;)Landroid/app/TaskStackBuilder;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0, v1}, Landroid/app/TaskStackBuilder;->addParentStack(Landroid/content/ComponentName;)Landroid/app/TaskStackBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Landroid/app/TaskStackBuilder;->addNextIntent(Landroid/content/Intent;)Landroid/app/TaskStackBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/app/TaskStackBuilder;->startActivities()V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_5
    const/high16 v1, 0x20000000

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 102
    .line 103
    .line 104
    invoke-static {p1, v0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->addDeepLinkExtras(Lcom/optimove/android/optimobile/PushMessage;Landroid/content/Intent;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 108
    .line 109
    .line 110
    :goto_2
    invoke-static {}, Lj6/d;->d()Lj6/d;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    new-instance v0, Lk6/e;

    .line 115
    .line 116
    invoke-direct {v0, p1, p2}, Lk6/e;-><init>(Lcom/optimove/android/optimobile/PushMessage;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v0}, Lj6/d;->b(Lk6/g;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method


# virtual methods
.method protected getPushOpenActivityIntent(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)Landroid/content/Intent;
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return-object p0

    .line 17
    :cond_0
    const-string p1, "com.optimove.push.message"

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method protected onPushOpened(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, LU5/e;->h()LU5/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/PushMessage;->getId()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, LU5/e;->q(I)V
    :try_end_0
    .catch Lcom/optimove/android/optimobile/Optimobile$UninitializedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    :catch_0
    const/4 p0, 0x0

    .line 13
    invoke-static {p1, p2, p0}, Lcom/optimove/reactnative/PushReceiver;->b(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method protected onPushReceived(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->onPushReceived(Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lj6/d;->d()Lj6/d;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    new-instance p1, Lk6/f;

    .line 9
    .line 10
    invoke-direct {p1, p2}, Lk6/f;-><init>(Lcom/optimove/android/optimobile/PushMessage;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj6/d;->b(Lk6/g;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
