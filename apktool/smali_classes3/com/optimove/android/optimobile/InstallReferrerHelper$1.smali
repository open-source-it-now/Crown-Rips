.class Lcom/optimove/android/optimobile/InstallReferrerHelper$1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/android/installreferrer/api/InstallReferrerStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/optimove/android/optimobile/InstallReferrerHelper;->getInstallReferrer(Landroid/content/Context;Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$callback:Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;

.field final synthetic val$client:Lcom/android/installreferrer/api/InstallReferrerClient;


# direct methods
.method constructor <init>(Lcom/android/installreferrer/api/InstallReferrerClient;Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$client:Lcom/android/installreferrer/api/InstallReferrerClient;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$callback:Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onInstallReferrerServiceDisconnected()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$client:Lcom/android/installreferrer/api/InstallReferrerClient;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$callback:Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;

    .line 7
    .line 8
    invoke-interface {p0}, Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;->onInstallReferrerFailed()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onInstallReferrerSetupFinished(I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$client:Lcom/android/installreferrer/api/InstallReferrerClient;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/android/installreferrer/api/InstallReferrerClient;->getInstallReferrer()Lcom/android/installreferrer/api/ReferrerDetails;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/android/installreferrer/api/ReferrerDetails;->getInstallReferrer()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$callback:Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;->onInstallReferrerReceived(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :catch_0
    move-exception p1

    .line 22
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$callback:Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;->onInstallReferrerFailed()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$callback:Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;

    .line 32
    .line 33
    invoke-interface {p1}, Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;->onInstallReferrerFailed()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object p0, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$client:Lcom/android/installreferrer/api/InstallReferrerClient;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :goto_1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;->val$client:Lcom/android/installreferrer/api/InstallReferrerClient;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V

    .line 45
    .line 46
    .line 47
    throw p1
.end method
