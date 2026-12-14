.class public Lcom/optimove/android/optimobile/InstallReferrerHelper;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;
    }
.end annotation


# static fields
.field private static final INSTALL_REFERRER_CLIENT_CLASS:Ljava/lang/String; = "com.android.installreferrer.api.InstallReferrerClient"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static extractDeepLinkFromReferrer(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_3

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const-string v1, "http://"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    const-string v1, "https://"

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-object v0

    .line 29
    :cond_2
    :goto_0
    return-object p0

    .line 30
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static getInstallReferrer(Landroid/content/Context;Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/optimove/android/optimobile/InstallReferrerHelper;->isInstallReferrerAvailable()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;->onInstallReferrerFailed()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_0
    invoke-static {p0}, Lcom/android/installreferrer/api/InstallReferrerClient;->newBuilder(Landroid/content/Context;)Lcom/android/installreferrer/api/InstallReferrerClient$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/android/installreferrer/api/InstallReferrerClient$Builder;->build()Lcom/android/installreferrer/api/InstallReferrerClient;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance v0, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1}, Lcom/optimove/android/optimobile/InstallReferrerHelper$1;-><init>(Lcom/android/installreferrer/api/InstallReferrerClient;Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/android/installreferrer/api/InstallReferrerClient;->startConnection(Lcom/android/installreferrer/api/InstallReferrerStateListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    move-exception p0

    .line 29
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1}, Lcom/optimove/android/optimobile/InstallReferrerHelper$InstallReferrerCallback;->onInstallReferrerFailed()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static isInstallReferrerAvailable()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
