.class Lcom/optimove/android/optimobile/InAppMessageView;
.super Lcom/optimove/android/optimobile/BaseMessageView;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;
    }
.end annotation


# static fields
.field private static final BUTTON_ACTION_CLOSE_MESSAGE:Ljava/lang/String; = "closeMessage"

.field private static final BUTTON_ACTION_DEEP_LINK:Ljava/lang/String; = "deepLink"

.field private static final BUTTON_ACTION_OPEN_URL:Ljava/lang/String; = "openUrl"

.field private static final BUTTON_ACTION_PUSH_REGISTER:Ljava/lang/String; = "promptPushPermission"

.field private static final BUTTON_ACTION_REQUEST_APP_STORE_RATING:Ljava/lang/String; = "requestAppStoreRating"

.field private static final BUTTON_ACTION_TRACK_CONVERSION_EVENT:Ljava/lang/String; = "trackConversionEvent"

.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.InAppMessageView"


# instance fields
.field private currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

.field private final presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

.field private final region:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method constructor <init>(Lcom/optimove/android/optimobile/InAppMessagePresenter;Lcom/optimove/android/optimobile/InAppMessage;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p3, v0}, Lcom/optimove/android/optimobile/BaseMessageView;-><init>(Landroid/app/Activity;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessageView;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/optimove/android/optimobile/InAppMessageView;->region:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, p3, p4}, Lcom/optimove/android/optimobile/BaseMessageView;->showWebView(Landroid/app/Activity;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic e(Lcom/optimove/android/optimobile/InAppMessageView;Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/optimove/android/optimobile/InAppMessageView;->executeActions(Landroid/app/Activity;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private executeActions(Landroid/app/Activity;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->getType()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const-string v3, "closeMessage"

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_1

    .line 31
    .line 32
    const-string v3, "trackConversionEvent"

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->getEventType()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->getConversionEventData()Lorg/json/JSONObject;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {p1, v2, v1}, Lcom/optimove/android/optimobile/Optimobile;->trackEventImmediately(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    sget-object v1, Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;->CLIENT:Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;

    .line 54
    .line 55
    invoke-virtual {p0, v1}, Lcom/optimove/android/optimobile/BaseMessageView;->closeCurrentMessage(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->getType()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    const/4 v3, -0x1

    .line 87
    sparse-switch v2, :sswitch_data_0

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :sswitch_0
    const-string v2, "deepLink"

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_3

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_3
    const/4 v3, 0x3

    .line 101
    goto :goto_2

    .line 102
    :sswitch_1
    const-string v2, "promptPushPermission"

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_4

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_4
    const/4 v3, 0x2

    .line 112
    goto :goto_2

    .line 113
    :sswitch_2
    const-string v2, "openUrl"

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_5

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    const/4 v3, 0x1

    .line 123
    goto :goto_2

    .line 124
    :sswitch_3
    const-string v2, "requestAppStoreRating"

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-nez v1, :cond_6

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_6
    const/4 v3, 0x0

    .line 134
    :goto_2
    packed-switch v3, :pswitch_data_0

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :pswitch_0
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    iget-object p2, p2, Lcom/optimove/android/optimobile/OptimoveInApp;->inAppDeepLinkHandler:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;

    .line 143
    .line 144
    if-eqz p2, :cond_7

    .line 145
    .line 146
    iget-object p2, p0, Lcom/optimove/android/optimobile/InAppMessageView;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 147
    .line 148
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->cancelCurrentPresentationQueue()V

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    iget-object p2, p2, Lcom/optimove/android/optimobile/OptimoveInApp;->inAppDeepLinkHandler:Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;

    .line 156
    .line 157
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance v1, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->getDeepLink()Lorg/json/JSONObject;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    iget-object v2, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 168
    .line 169
    invoke-virtual {v2}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppMessage;->getData()Lorg/json/JSONObject;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-direct {v1, v0, v2, p0}, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;-><init>(Lorg/json/JSONObject;ILorg/json/JSONObject;)V

    .line 180
    .line 181
    .line 182
    invoke-interface {p2, p1, v1}, Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;->handle(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :pswitch_1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->cancelCurrentPresentationQueue()V

    .line 189
    .line 190
    .line 191
    invoke-static {p1}, Lcom/optimove/android/optimobile/Optimobile;->pushRequestDeviceToken(Landroid/content/Context;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :pswitch_2
    iget-object p2, p0, Lcom/optimove/android/optimobile/InAppMessageView;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 196
    .line 197
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->cancelCurrentPresentationQueue()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->getUrl()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/optimobile/InAppMessageView;->openUrl(Landroid/app/Activity;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :pswitch_3
    iget-object p2, p0, Lcom/optimove/android/optimobile/InAppMessageView;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 209
    .line 210
    invoke-virtual {p2}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->cancelCurrentPresentationQueue()V

    .line 211
    .line 212
    .line 213
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageView;->openPlayStore(Landroid/app/Activity;)V

    .line 214
    .line 215
    .line 216
    :cond_7
    return-void

    .line 217
    :sswitch_data_0
    .sparse-switch
        -0x7f257e94 -> :sswitch_3
        -0x4b4af53b -> :sswitch_2
        -0x37a260f3 -> :sswitch_1
        0x2572cb06 -> :sswitch_0
    .end sparse-switch

    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private openPlayStore(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "market://details?id="

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "android.intent.action.VIEW"

    .line 29
    .line 30
    invoke-direct {v0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "https://play.google.com/store/apps/details?"

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method private openUrl(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance p0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v0, "android.intent.action.VIEW"

    .line 4
    .line 5
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-direct {p0, v0, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p0, p2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private parseButtonActionData(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "actions"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_4

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move v1, v0

    .line 18
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v1, v2, :cond_7

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v3, "type"

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "data"

    .line 35
    .line 36
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v5, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    invoke-direct {v5, v6}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;-><init>(Lcom/optimove/android/optimobile/InAppMessageView$1;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v5, v3}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->setType(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    const-string v7, "deepLink"

    .line 57
    .line 58
    const/4 v8, -0x1

    .line 59
    sparse-switch v6, :sswitch_data_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :sswitch_0
    const-string v6, "trackConversionEvent"

    .line 64
    .line 65
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-nez v3, :cond_1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    const/4 v8, 0x2

    .line 73
    goto :goto_1

    .line 74
    :sswitch_1
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_2

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    const/4 v8, 0x1

    .line 82
    goto :goto_1

    .line 83
    :sswitch_2
    const-string v6, "openUrl"

    .line 84
    .line 85
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_3

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    move v8, v0

    .line 93
    :goto_1
    packed-switch v8, :pswitch_data_0

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :pswitch_0
    if-nez v2, :cond_4

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    const-string v3, "eventType"

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v5, v3}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->setEventType(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v5, v2}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->setConversionEventData(Lorg/json/JSONObject;)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :pswitch_1
    if-nez v2, :cond_5

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_5
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v5, v2}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->setDeepLink(Lorg/json/JSONObject;)V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :pswitch_2
    if-nez v2, :cond_6

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_6
    const-string v3, "url"

    .line 132
    .line 133
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v5, v2}, Lcom/optimove/android/optimobile/InAppMessageView$ExecutableAction;->setUrl(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :goto_2
    invoke-interface {p0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_7
    :goto_4
    return-object p0

    .line 147
    :sswitch_data_0
    .sparse-switch
        -0x4b4af53b -> :sswitch_2
        0x2572cb06 -> :sswitch_1
        0x687ea259 -> :sswitch_0
    .end sparse-switch

    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method protected getCurrentMessageContent()Lorg/json/JSONObject;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getContent()Lorg/json/JSONObject;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->region:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    :try_start_0
    const-string v1, "region"

    .line 12
    .line 13
    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :catch_0
    sget-object p0, Lcom/optimove/android/optimobile/InAppMessageView;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    const-string v1, "Could not pass region to In-App renderer"

    .line 20
    .line 21
    invoke-static {p0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object v0
.end method

.method protected onCommand(Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    return-void
.end method

.method protected onExecuteActions(Lorg/json/JSONObject;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lcom/optimove/android/optimobile/InAppMessageView;->parseButtonActionData(Lorg/json/JSONObject;)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, Lcom/optimove/android/optimobile/s;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Lcom/optimove/android/optimobile/s;-><init>(Lcom/optimove/android/optimobile/InAppMessageView;Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method protected onMessageCloseRequested(Lcom/optimove/android/optimobile/BaseMessageView$MessageCloseSource;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 4
    .line 5
    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/InAppMessageService;->handleMessageClosed(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method protected onMessageClosedByClient()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->messageClosed()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected onMessageOpened()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/BaseMessageView;->currentActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/optimove/android/optimobile/InAppMessageService;->handleMessageOpened(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppMessage;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method protected onViewError()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->presenter:Lcom/optimove/android/optimobile/InAppMessagePresenter;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppMessagePresenter;->onViewError()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method showMessage(Lcom/optimove/android/optimobile/InAppMessage;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1}, Lcom/optimove/android/optimobile/InAppMessage;->getInAppId()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppMessageView;->currentMessage:Lcom/optimove/android/optimobile/InAppMessage;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/BaseMessageView;->sendCurrentMessageToClient()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
