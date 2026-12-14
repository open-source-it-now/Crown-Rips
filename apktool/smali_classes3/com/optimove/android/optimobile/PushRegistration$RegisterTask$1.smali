.class Lcom/optimove/android/optimobile/PushRegistration$RegisterTask$1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/PushRegistration$RegisterTask;->requestPermission()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/optimove/android/optimobile/PushRegistration$RegisterTask;


# direct methods
.method constructor <init>(Lcom/optimove/android/optimobile/PushRegistration$RegisterTask;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/PushRegistration$RegisterTask$1;->this$0:Lcom/optimove/android/optimobile/PushRegistration$RegisterTask;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public activityAvailable(Landroid/app/Activity;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/optimove/android/optimobile/RequestNotificationPermissionActivity;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const/high16 v1, 0x30000

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/optimove/android/optimobile/OptimobileInitProvider;->getAppStateWatcher()Lcom/optimove/android/optimobile/AppStateWatcher;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, Lcom/optimove/android/optimobile/AppStateWatcher;->unregisterListener(Lcom/optimove/android/optimobile/AppStateWatcher$AppStateChangedListener;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public activityUnavailable(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public appEnteredBackground()V
    .locals 0

    .line 1
    return-void
.end method

.method public appEnteredForeground()V
    .locals 0

    .line 1
    return-void
.end method
