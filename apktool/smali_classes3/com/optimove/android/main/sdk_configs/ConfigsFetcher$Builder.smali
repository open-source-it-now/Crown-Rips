.class public Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ContextStep;
.implements Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$SharedPrefsStep;
.implements Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigNameStep;
.implements Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$TenantTokenStep;
.implements Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$HttpClientStep;
.implements Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$FileProviderStep;
.implements Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Build;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private configName:Ljava/lang/String;

.field private context:Landroid/content/Context;

.field private fileUtils:Ld6/b;

.field private httpClient:Le6/a;

.field private localConfigKeysPreferences:Landroid/content/SharedPreferences;

.field private tenantToken:Ljava/lang/String;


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


# virtual methods
.method public a(Le6/a;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$TenantTokenStep;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->httpClient:Le6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Landroid/content/Context;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Build;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public build()Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;
    .locals 8

    .line 1
    new-instance v0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->tenantToken:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->configName:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->localConfigKeysPreferences:Landroid/content/SharedPreferences;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->httpClient:Le6/a;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->fileUtils:Ld6/b;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->context:Landroid/content/Context;

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Le6/a;Ld6/b;Landroid/content/Context;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$1;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public c(Landroid/content/SharedPreferences;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$FileProviderStep;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->localConfigKeysPreferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Ljava/lang/String;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigNameStep;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->tenantToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Ljava/lang/String;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$SharedPrefsStep;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->configName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Ld6/b;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ContextStep;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;->fileUtils:Ld6/b;

    .line 2
    .line 3
    return-object p0
.end method
