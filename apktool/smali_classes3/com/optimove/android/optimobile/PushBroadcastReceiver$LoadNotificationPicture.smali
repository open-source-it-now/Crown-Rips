.class Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;
.super Landroid/os/AsyncTask;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/PushBroadcastReceiver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "LoadNotificationPicture"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field private final CONNECTION_TIMEOUT:I

.field private final READ_TIMEOUT:I

.field private final builder:Landroid/app/Notification$Builder;

.field private final context:Landroid/content/Context;

.field private final pendingResult:Landroid/content/BroadcastReceiver$PendingResult;

.field private final pushMessage:Lcom/optimove/android/optimobile/PushMessage;

.field final synthetic this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;Landroid/app/Notification$Builder;Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 p1, 0x5dc0

    .line 7
    .line 8
    iput p1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->READ_TIMEOUT:I

    .line 9
    .line 10
    const/16 p1, 0x1770

    .line 11
    .line 12
    iput p1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->CONNECTION_TIMEOUT:I

    .line 13
    .line 14
    iput-object p4, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->builder:Landroid/app/Notification$Builder;

    .line 15
    .line 16
    iput-object p5, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->pushMessage:Lcom/optimove/android/optimobile/PushMessage;

    .line 17
    .line 18
    iput-object p2, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->context:Landroid/content/Context;

    .line 19
    .line 20
    iput-object p3, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->pendingResult:Landroid/content/BroadcastReceiver$PendingResult;

    .line 21
    .line 22
    return-void
.end method

.method private getPictureUrl()Ljava/net/URL;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->pushMessage:Lcom/optimove/android/optimobile/PushMessage;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/optimove/android/optimobile/PushMessage;->getPictureUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object p0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->context:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {p0}, Lcom/optimove/android/optimobile/Optimobile;->getMediaBaseUrl(Landroid/content/Context;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 24
    .line 25
    invoke-static {p0, v0, v1}, Lcom/optimove/android/optimobile/MediaHelper;->getCompletePictureUrl(Ljava/lang/String;Ljava/lang/String;I)Ljava/net/URL;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    const-string v0, "Optimobile: pictureUrl cannot be null at this point"

    .line 33
    .line 34
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
.end method


# virtual methods
.method protected varargs doInBackground([Ljava/lang/Void;)Landroid/graphics/Bitmap;
    .locals 1

    const/4 p1, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->getPictureUrl()Ljava/net/URL;

    move-result-object p0

    if-nez p0, :cond_0

    return-object p1

    .line 3
    :cond_0
    invoke-virtual {p0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p0

    check-cast p0, Ljava/net/HttpURLConnection;

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Ljava/net/URLConnection;->setDoInput(Z)V

    const/16 v0, 0x1770

    .line 5
    invoke-virtual {p0, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    const/16 v0, 0x5dc0

    .line 6
    invoke-virtual {p0, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 7
    invoke-virtual {p0}, Ljava/net/URLConnection;->connect()V

    .line 8
    invoke-virtual {p0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p0

    .line 9
    invoke-static {p0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object p0
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    goto :goto_1

    :catch_2
    move-exception p0

    goto :goto_2

    .line 10
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_3

    .line 11
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_3

    .line 12
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_3
    return-object p1
.end method

.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->doInBackground([Ljava/lang/Void;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method protected onPostExecute(Landroid/graphics/Bitmap;)V
    .locals 3

    .line 2
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->builder:Landroid/app/Notification$Builder;

    invoke-virtual {p1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object p1

    .line 4
    iget-object v0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;

    iget-object v1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->context:Landroid/content/Context;

    iget-object v2, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->pushMessage:Lcom/optimove/android/optimobile/PushMessage;

    invoke-static {v0, v1, v2, p1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->access$000(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification;)V

    .line 5
    iget-object p1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;

    iget-object p0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->pendingResult:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->access$100(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/BroadcastReceiver$PendingResult;)V

    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->builder:Landroid/app/Notification$Builder;

    .line 7
    invoke-virtual {v0, p1}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    move-result-object v0

    new-instance v1, Landroid/app/Notification$BigPictureStyle;

    invoke-direct {v1}, Landroid/app/Notification$BigPictureStyle;-><init>()V

    .line 8
    invoke-virtual {v1, p1}, Landroid/app/Notification$BigPictureStyle;->bigPicture(Landroid/graphics/Bitmap;)Landroid/app/Notification$BigPictureStyle;

    move-result-object p1

    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v1}, Landroid/app/Notification$BigPictureStyle;->bigLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$BigPictureStyle;

    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;

    iget-object v1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->context:Landroid/content/Context;

    iget-object v2, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->pushMessage:Lcom/optimove/android/optimobile/PushMessage;

    invoke-static {v0, v1, v2, p1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->access$000(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/Context;Lcom/optimove/android/optimobile/PushMessage;Landroid/app/Notification;)V

    .line 13
    iget-object p1, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->this$0:Lcom/optimove/android/optimobile/PushBroadcastReceiver;

    iget-object p0, p0, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->pendingResult:Landroid/content/BroadcastReceiver$PendingResult;

    invoke-static {p1, p0}, Lcom/optimove/android/optimobile/PushBroadcastReceiver;->access$100(Lcom/optimove/android/optimobile/PushBroadcastReceiver;Landroid/content/BroadcastReceiver$PendingResult;)V

    return-void
.end method

.method protected bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, Lcom/optimove/android/optimobile/PushBroadcastReceiver$LoadNotificationPicture;->onPostExecute(Landroid/graphics/Bitmap;)V

    return-void
.end method
