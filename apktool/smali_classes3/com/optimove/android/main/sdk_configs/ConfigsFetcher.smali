.class public Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Build;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ContextStep;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$FileProviderStep;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$SharedPrefsStep;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigNameStep;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$TenantTokenStep;,
        Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$HttpClientStep;
    }
.end annotation


# static fields
.field public static final GLOBAL_CONFIG_FILE_BASE_URL:Ljava/lang/String; = "https://sdk-cdn.optimove.net/configs/mobile/global/"

.field private static final GLOBAL_CONFIG_VERSION:Ljava/lang/String; = "v4"

.field public static final TENANT_CONFIG_FILE_BASE_URL:Ljava/lang/String; = "https://sdk-cdn.optimove.net/mobilesdkconfig/"


# instance fields
.field private final configName:Ljava/lang/String;

.field private final context:Landroid/content/Context;

.field private fetchedGlobalConfig:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;

.field private fetchedTenantConfigs:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;

.field private final fileUtils:Ld6/b;

.field private final httpClient:Le6/a;

.field private final localConfigKeysPreferences:Landroid/content/SharedPreferences;

.field private final tenantToken:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Le6/a;Ld6/b;Landroid/content/Context;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->configName:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->localConfigKeysPreferences:Landroid/content/SharedPreferences;

    .line 5
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->tenantToken:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->httpClient:Le6/a;

    .line 7
    iput-object p5, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fileUtils:Ld6/b;

    .line 8
    iput-object p6, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->context:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Le6/a;Ld6/b;Landroid/content/Context;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$1;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Le6/a;Ld6/b;Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1, p2}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->j(Ljava/lang/Throwable;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->p(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1, p2}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->j(Ljava/lang/Throwable;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1, p2}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->r(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v0, v0, [Ljava/lang/Object;

    .line 6
    .line 7
    const-string v1, "Saving fetched configurations file"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lf6/d;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/google/gson/d;

    .line 13
    .line 14
    invoke-direct {v0}, Lcom/google/gson/d;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->localConfigKeysPreferences:Landroid/content/SharedPreferences;

    .line 18
    .line 19
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->configName:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fileUtils:Ld6/b;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->context:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Lcom/google/gson/d;->r(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v1, v2, p1}, Ld6/b;->g(Landroid/content/Context;Ljava/lang/Object;)Ld6/b$e;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->configName:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Ld6/b$e;->c(Ljava/lang/String;)Ld6/b$e;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    sget-object p1, Ld6/b$d;->b:Ld6/b$d;

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Ld6/b$e;->a(Ld6/b$d;)Ld6/b$e;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ld6/b$e;->b()Z

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public static synthetic f(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->localConfigKeysPreferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    if-gt v1, v2, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->localConfigKeysPreferences:Landroid/content/SharedPreferences;

    .line 20
    .line 21
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/String;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->configName:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-interface {v1, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 51
    .line 52
    .line 53
    iget-object v3, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fileUtils:Ld6/b;

    .line 54
    .line 55
    iget-object v4, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->context:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {v3, v4}, Ld6/b;->d(Landroid/content/Context;)Ld6/b$b;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3, v2}, Ld6/b$b;->b(Ljava/lang/String;)Ld6/b$b;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    sget-object v4, Ld6/b$d;->b:Ld6/b$d;

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Ld6/b$b;->a(Ld6/b$d;)Ld6/b$b;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v3}, Ld6/b$b;->c()Z

    .line 72
    .line 73
    .line 74
    const-string v3, "Deleted local configurations named %s"

    .line 75
    .line 76
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-static {v3, v2}, Lf6/d;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public static synthetic g(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1, p2}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->s(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private h(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/optimove/android/main/sdk_configs/e;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/optimove/android/main/sdk_configs/e;-><init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static i()Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$HttpClientStep;
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private j(Ljava/lang/Throwable;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "Failed to get remote configuration file due to - %s"

    .line 10
    .line 11
    invoke-static {v0, p1}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, p2, p3}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->o(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private k()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/optimove/android/main/sdk_configs/g;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/optimove/android/main/sdk_configs/g;-><init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private m(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->httpClient:Le6/a;

    .line 2
    .line 3
    const-string v1, "https://sdk-cdn.optimove.net/configs/mobile/global/"

    .line 4
    .line 5
    const-class v2, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Le6/a;->e(Ljava/lang/String;Ljava/lang/Class;)Le6/a$d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->context:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Ld6/c;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "configs"

    .line 22
    .line 23
    const-string v3, "v4"

    .line 24
    .line 25
    filled-new-array {v3, v1, v2}, [Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "%s/%s/%s.json"

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Le6/a$d;->a(Ljava/lang/String;[Ljava/lang/Object;)Le6/a$d;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/optimove/android/main/sdk_configs/a;

    .line 36
    .line 37
    invoke-direct {v1, p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/a;-><init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Le6/a$d;->d(Le6/a$e;)Le6/a$d;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lcom/optimove/android/main/sdk_configs/b;

    .line 45
    .line 46
    invoke-direct {v1, p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/b;-><init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Le6/a$d;->b(Le6/a$b;)Le6/a$d;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Le6/a$d;->c()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private n(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->httpClient:Le6/a;

    .line 2
    .line 3
    const-string v1, "https://sdk-cdn.optimove.net/mobilesdkconfig/"

    .line 4
    .line 5
    const-class v2, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Le6/a;->e(Ljava/lang/String;Ljava/lang/Class;)Le6/a$d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->tenantToken:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->configName:Ljava/lang/String;

    .line 14
    .line 15
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "%s/%s.json"

    .line 20
    .line 21
    invoke-virtual {v0, v2, v1}, Le6/a$d;->a(Ljava/lang/String;[Ljava/lang/Object;)Le6/a$d;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/optimove/android/main/sdk_configs/c;

    .line 26
    .line 27
    invoke-direct {v1, p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/c;-><init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Le6/a$d;->d(Le6/a$e;)Le6/a$d;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/optimove/android/main/sdk_configs/d;

    .line 35
    .line 36
    invoke-direct {v1, p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/d;-><init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Le6/a$d;->b(Le6/a$b;)Le6/a$d;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Le6/a$d;->c()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method private o(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->localConfigKeysPreferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->configName:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->k()V

    .line 13
    .line 14
    .line 15
    const-string p0, "Requested configs name not found locally"

    .line 16
    .line 17
    invoke-interface {p2, p0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;->a(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/optimove/android/main/sdk_configs/f;

    .line 26
    .line 27
    invoke-direct {v1, p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/f;-><init>(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private p(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 4

    .line 1
    const-string v0, "Local configs corrupted"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fileUtils:Ld6/b;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->context:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Ld6/b;->f(Landroid/content/Context;)Ld6/b$c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->configName:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ld6/b$c;->c(Ljava/lang/String;)Ld6/b$c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Ld6/b$d;->b:Ld6/b$d;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ld6/b$c;->b(Ld6/b$d;)Ld6/b$c;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Ld6/b$c;->a()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    const-string p0, "Local configs reading error"

    .line 30
    .line 31
    invoke-interface {p2, p0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;->a(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    :try_start_0
    new-instance v2, Lcom/google/gson/d;

    .line 36
    .line 37
    invoke-direct {v2}, Lcom/google/gson/d;-><init>()V

    .line 38
    .line 39
    .line 40
    const-class v3, Lcom/optimove/android/main/sdk_configs/configs/Configs;

    .line 41
    .line 42
    invoke-virtual {v2, v1, v3}, Lcom/google/gson/d;->i(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/optimove/android/main/sdk_configs/configs/Configs;

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-direct {p0, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->t(Lcom/optimove/android/main/sdk_configs/configs/Configs;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    invoke-interface {p1, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;->a(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    invoke-interface {p2, v0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;->a(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catchall_0
    invoke-interface {p2, v0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;->a(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method private q(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fetchedGlobalConfig:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fetchedTenantConfigs:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    :try_start_0
    invoke-static {v0, v1}, Lcom/optimove/android/main/sdk_configs/FetchedLocalConfigsMapper;->d(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/Configs;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    invoke-direct {p0, v0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->t(Lcom/optimove/android/main/sdk_configs/configs/Configs;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    const-string p0, "Config file is corrupted"

    .line 21
    .line 22
    invoke-interface {p2, p0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;->a(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-direct {p0, v0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->h(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, v0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;->a(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    const-string p0, "Failed to build a config from global and tenant configs"

    .line 34
    .line 35
    invoke-interface {p2, p0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;->a(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_0
    return-void
.end method

.method private r(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 1

    .line 1
    :try_start_0
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fetchedGlobalConfig:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->q(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    :try_end_0
    .catch Lcom/google/gson/n; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "Failed to get remote configuration file due to - %s"

    .line 17
    .line 18
    invoke-static {v0, p1}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p2, p3}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->o(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private s(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 1

    .line 1
    :try_start_0
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->fetchedTenantConfigs:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->q(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    :try_end_0
    .catch Lcom/google/gson/n; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "Failed to get remote configuration file due to - %s"

    .line 17
    .line 18
    invoke-static {v0, p1}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p2, p3}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->o(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private t(Lcom/optimove/android/main/sdk_configs/configs/Configs;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->e()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->b()Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->a()Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->c()Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->d()Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return p0
.end method


# virtual methods
.method public l(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->m(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->n(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
