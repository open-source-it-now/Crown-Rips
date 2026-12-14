.class public final LU5/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU5/e$a;
    }
.end annotation


# static fields
.field private static k:LU5/e;

.field private static l:LU5/f;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/content/SharedPreferences;

.field private c:LX5/f;

.field private final d:LX5/g;

.field private final e:Landroid/content/SharedPreferences;

.field private final f:LX5/c;

.field private final g:LY5/c;

.field private final h:Ld6/a;

.field private final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final j:LX5/d;


# direct methods
.method private constructor <init>(Landroid/content/Context;LU5/f;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU5/e;->a:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {p1}, LX5/g;->g(Landroid/content/Context;)LX5/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, LU5/e;->d:LX5/g;

    .line 11
    .line 12
    invoke-virtual {p2}, LU5/f;->L()Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    iput-object v1, p0, LU5/e;->b:Landroid/content/SharedPreferences;

    .line 20
    .line 21
    iput-object v1, p0, LU5/e;->e:Landroid/content/SharedPreferences;

    .line 22
    .line 23
    iput-object v1, p0, LU5/e;->f:LX5/c;

    .line 24
    .line 25
    iput-object v1, p0, LU5/e;->g:LY5/c;

    .line 26
    .line 27
    iput-object v1, p0, LU5/e;->h:Ld6/a;

    .line 28
    .line 29
    iput-object v1, p0, LU5/e;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    .line 31
    iput-object v1, p0, LU5/e;->j:LX5/d;

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    const-string p2, "com.optimove.sdk.core"

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    iput-object p2, p0, LU5/e;->b:Landroid/content/SharedPreferences;

    .line 42
    .line 43
    new-instance p2, Ld6/a;

    .line 44
    .line 45
    invoke-direct {p2, p1}, Ld6/a;-><init>(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    iput-object p2, p0, LU5/e;->h:Ld6/a;

    .line 49
    .line 50
    iput-object v1, p0, LU5/e;->c:LX5/f;

    .line 51
    .line 52
    const-string p2, "com.optimove.sdk.local_init"

    .line 53
    .line 54
    invoke-virtual {p1, p2, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    iput-object p2, p0, LU5/e;->e:Landroid/content/SharedPreferences;

    .line 59
    .line 60
    new-instance p2, LX5/d;

    .line 61
    .line 62
    invoke-direct {p2}, LX5/d;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object p2, p0, LU5/e;->j:LX5/d;

    .line 66
    .line 67
    new-instance v1, LX5/c;

    .line 68
    .line 69
    invoke-static {}, LX5/a;->a()LX5/a$i;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-interface {v3, v0}, LX5/a$i;->d(LX5/g;)LX5/a$e;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-static {}, Le6/a;->d()Le6/a;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-interface {v3, v4}, LX5/a$e;->a(Le6/a;)LX5/a$g;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    const/16 v4, 0x64

    .line 86
    .line 87
    invoke-interface {v3, v4}, LX5/a$g;->f(I)LX5/a$h;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    new-instance v4, Lcom/optimove/android/optistream/a;

    .line 92
    .line 93
    invoke-direct {v4, p1}, Lcom/optimove/android/optistream/a;-><init>(Landroid/content/Context;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v3, v4}, LX5/a$h;->c(Lcom/optimove/android/optistream/a;)LX5/a$f;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-interface {v3, p2}, LX5/a$f;->e(LX5/d;)LX5/a$d;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-interface {p2, p1}, LX5/a$d;->b(Landroid/content/Context;)LX5/a$b;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-interface {p2}, LX5/a$b;->build()LX5/a;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-direct {v1, p2}, LX5/c;-><init>(LX5/a;)V

    .line 113
    .line 114
    .line 115
    iput-object v1, p0, LU5/e;->f:LX5/c;

    .line 116
    .line 117
    new-instance p2, LY5/c;

    .line 118
    .line 119
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-direct {p2, v1, v0, p1}, LY5/c;-><init>(LX5/c;LX5/g;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iput-object p2, p0, LU5/e;->g:LY5/c;

    .line 127
    .line 128
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 129
    .line 130
    invoke-direct {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 131
    .line 132
    .line 133
    iput-object p1, p0, LU5/e;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 134
    .line 135
    return-void
.end method

.method private A(LX5/f;)V
    .locals 2

    .line 1
    iput-object p1, p0, LU5/e;->c:LX5/f;

    .line 2
    .line 3
    iget-object p0, p0, LU5/e;->b:Landroid/content/SharedPreferences;

    .line 4
    .line 5
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "tenantId"

    .line 10
    .line 11
    invoke-virtual {p1}, LX5/f;->b()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v0, "token"

    .line 20
    .line 21
    invoke-virtual {p1}, LX5/f;->c()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string v0, "configName"

    .line 30
    .line 31
    invoke-virtual {p1}, LX5/f;->a()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private B(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 3

    .line 1
    iget-object v0, p0, LU5/e;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0, p1}, LU5/e;->G(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p0, "Configuration file was already set, no need to set again"

    .line 16
    .line 17
    new-array p1, v2, [Ljava/lang/Object;

    .line 18
    .line 19
    invoke-static {p0, p1}, Lf6/d;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private G(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, LU5/e;->l(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->b()Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->b()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lf6/d;->g()Lf6/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lf6/a;->b()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sget-object v1, Lf6/a;->e:Lf6/a;

    .line 23
    .line 24
    invoke-virtual {v1}, Lf6/a;->b()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-le v0, v2, :cond_0

    .line 29
    .line 30
    invoke-static {v1}, Lf6/d;->j(Lf6/a;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, LU5/e;->c:LX5/f;

    .line 34
    .line 35
    invoke-virtual {v0}, LX5/f;->b()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "Updating the configurations for tenant ID %d"

    .line 48
    .line 49
    invoke-static {v1, v0}, Lf6/d;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LU5/e;->f:LX5/c;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, LX5/c;->d(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {p0}, LU5/e;->z()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public static synthetic a()V
    .locals 1

    .line 1
    sget-object v0, LU5/e;->k:LU5/e;

    .line 2
    .line 3
    invoke-direct {v0}, LU5/e;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(LU5/e;Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/e;->B(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "Failed to get configuration file due to - %s"

    .line 2
    .line 3
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {v0, p0}, Lf6/d;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic d(Landroid/app/Application;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "Optimove.initialize() is starting"

    .line 5
    .line 6
    invoke-static {v1, v0}, Lf6/d;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, LU5/e;->k:LU5/e;

    .line 10
    .line 11
    iget-object v1, v0, LU5/e;->j:LX5/d;

    .line 12
    .line 13
    iget-object v0, v0, LU5/e;->g:LY5/c;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, LX5/d;->b(LX5/d$b;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, LU5/e;->k:LU5/e;

    .line 19
    .line 20
    iget-object v1, v0, LU5/e;->j:LX5/d;

    .line 21
    .line 22
    iget-object v0, v0, LU5/e;->g:LY5/c;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, LX5/d;->a(LX5/d$a;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, LU5/e;->k:LU5/e;

    .line 28
    .line 29
    iget-object v0, v0, LU5/e;->j:LX5/d;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private e()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->i()Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$HttpClientStep;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Le6/a;->d()Le6/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$HttpClientStep;->a(Le6/a;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$TenantTokenStep;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LU5/e;->c:LX5/f;

    .line 14
    .line 15
    invoke-virtual {v1}, LX5/f;->c()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v0, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$TenantTokenStep;->d(Ljava/lang/String;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigNameStep;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, LU5/e;->c:LX5/f;

    .line 24
    .line 25
    invoke-virtual {v1}, LX5/f;->a()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigNameStep;->e(Ljava/lang/String;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$SharedPrefsStep;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, LU5/e;->e:Landroid/content/SharedPreferences;

    .line 34
    .line 35
    invoke-interface {v0, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$SharedPrefsStep;->c(Landroid/content/SharedPreferences;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$FileProviderStep;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Ld6/b;

    .line 40
    .line 41
    invoke-direct {v1}, Ld6/b;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$FileProviderStep;->f(Ld6/b;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ContextStep;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, LU5/e;->a:Landroid/content/Context;

    .line 49
    .line 50
    invoke-interface {v0, v1}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ContextStep;->b(Landroid/content/Context;)Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Build;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$Build;->build()Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, LU5/c;

    .line 59
    .line 60
    invoke-direct {v1, p0}, LU5/c;-><init>(LU5/e;)V

    .line 61
    .line 62
    .line 63
    new-instance p0, LU5/d;

    .line 64
    .line 65
    invoke-direct {p0}, LU5/d;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1, p0}, Lcom/optimove/android/main/sdk_configs/ConfigsFetcher;->l(Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsListener;Lcom/optimove/android/main/sdk_configs/ConfigsFetcher$ConfigsErrorListener;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private static f(Landroid/app/Application;LU5/f;)V
    .locals 1

    .line 1
    new-instance p0, LX5/f;

    .line 2
    .line 3
    invoke-virtual {p1}, LU5/f;->B()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, LU5/f;->s()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, v0, p1}, LX5/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LU5/e;->k:LU5/e;

    .line 15
    .line 16
    invoke-direct {p1}, LU5/e;->x()LX5/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, LX5/f;->b()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, LX5/f;->d(I)V

    .line 27
    .line 28
    .line 29
    sget-object p1, LU5/e;->k:LU5/e;

    .line 30
    .line 31
    invoke-direct {p1, p0}, LU5/e;->A(LX5/f;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object p1, LU5/e;->k:LU5/e;

    .line 36
    .line 37
    iput-object p0, p1, LU5/e;->c:LX5/f;

    .line 38
    .line 39
    :goto_0
    new-instance p0, LU5/b;

    .line 40
    .line 41
    invoke-direct {p0}, LU5/b;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, LU5/e;->y(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static g()LU5/f;
    .locals 1

    .line 1
    sget-object v0, LU5/e;->l:LU5/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static h()LU5/e;
    .locals 2

    .line 1
    sget-object v0, LU5/e;->k:LU5/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "Optimove.initialize() must be called"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public static k(Landroid/app/Application;LU5/f;)V
    .locals 2

    .line 1
    sput-object p1, LU5/e;->l:LU5/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, LU5/e;->m(Landroid/content/Context;LU5/f;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, LU5/f;->K()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object v0, LU5/e;->k:LU5/e;

    .line 17
    .line 18
    iget-object v0, v0, LU5/e;->d:LX5/g;

    .line 19
    .line 20
    invoke-virtual {v0}, LX5/g;->c()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, LU5/e;->k:LU5/e;

    .line 25
    .line 26
    iget-object v1, v1, LU5/e;->d:LX5/g;

    .line 27
    .line 28
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {p0, p1, v0, v1}, Lcom/optimove/android/optimobile/Optimobile;->initialize(Landroid/app/Application;LU5/f;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p1}, LU5/f;->L()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, LU5/f;->t()Lf6/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1}, LU5/f;->t()Lf6/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lf6/d;->k(Lf6/a;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    invoke-static {p0}, Lf6/d;->h(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, LU5/a;

    .line 58
    .line 59
    invoke-direct {v0, p0}, LU5/a;-><init>(Landroid/app/Application;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, LU5/e;->y(Ljava/lang/Runnable;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, LU5/f;->i0()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    invoke-static {p0, p1}, LU5/e;->f(Landroid/app/Application;LU5/f;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {p1}, LU5/f;->N()Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_4

    .line 79
    .line 80
    invoke-virtual {p1}, LU5/f;->L()Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-nez p0, :cond_3

    .line 85
    .line 86
    const-string p0, "OptimovePC"

    .line 87
    .line 88
    const-string v0, "Preference center requires optimove credentials"

    .line 89
    .line 90
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    invoke-static {}, Lh6/b;->a()V

    .line 95
    .line 96
    .line 97
    :cond_4
    :goto_0
    invoke-virtual {p1}, LU5/f;->J()Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-eqz p0, :cond_6

    .line 102
    .line 103
    invoke-virtual {p1}, LU5/f;->L()Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-nez p0, :cond_5

    .line 108
    .line 109
    const-string p0, "OptimoveEM"

    .line 110
    .line 111
    const-string p1, "Embedded messaging requires optimove credentials"

    .line 112
    .line 113
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_5
    invoke-static {}, LV5/o;->m()V

    .line 118
    .line 119
    .line 120
    :cond_6
    return-void
.end method

.method private l(Lcom/optimove/android/main/sdk_configs/configs/Configs;)V
    .locals 3

    .line 1
    invoke-static {}, Lf6/d;->f()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lf6/c;

    .line 20
    .line 21
    instance-of v2, v1, Lf6/e;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    check-cast v1, Lf6/e;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->b()Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->a()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {v1, v2}, Lf6/e;->e(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/configs/Configs;->e()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object v0, p0, LU5/e;->c:LX5/f;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, LX5/f;->d(I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LU5/e;->c:LX5/f;

    .line 49
    .line 50
    invoke-direct {p0, p1}, LU5/e;->A(LX5/f;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private static declared-synchronized m(Landroid/content/Context;LU5/f;)V
    .locals 2

    .line 1
    const-class v0, LU5/e;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LU5/e;->k:LU5/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    new-instance v1, LU5/e;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, LU5/e;-><init>(Landroid/content/Context;LU5/f;)V

    .line 13
    .line 14
    .line 15
    sput-object v1, LU5/e;->k:LU5/e;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    throw p0
.end method

.method private n(Ljava/lang/String;)Lb6/d;
    .locals 2

    .line 1
    invoke-static {p1}, Ld6/c;->g(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p0, Lb6/d;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lb6/d;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LU5/e;->d:LX5/g;

    .line 18
    .line 19
    invoke-virtual {v1}, LX5/g;->a()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, LU5/e;->d:LX5/g;

    .line 26
    .line 27
    invoke-virtual {v1}, LX5/g;->a()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    const-string p0, "The provided email %s, was already set"

    .line 38
    .line 39
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p0, p1}, Lf6/d;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const/4 p0, 0x0

    .line 47
    return-object p0

    .line 48
    :cond_1
    invoke-static {v0}, Ld6/c;->i(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    iget-object p0, p0, LU5/e;->d:LX5/g;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, LX5/g;->h(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    new-instance p0, Lb6/d;

    .line 60
    .line 61
    invoke-direct {p0, v0}, Lb6/d;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-object p0
.end method

.method private o(Ljava/lang/String;)Lb6/f;
    .locals 4

    .line 1
    iget-object v0, p0, LU5/e;->d:LX5/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LX5/g;->c()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, Ld6/c;->g(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance p1, Lb6/f;

    .line 15
    .line 16
    iget-object p0, p0, LU5/e;->d:LX5/g;

    .line 17
    .line 18
    invoke-virtual {p0}, LX5/g;->f()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {p1, v0, v2, p0}, Lb6/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/16 v3, 0xc8

    .line 31
    .line 32
    if-le v1, v3, :cond_1

    .line 33
    .line 34
    new-instance v1, Lb6/f;

    .line 35
    .line 36
    iget-object p0, p0, LU5/e;->d:LX5/g;

    .line 37
    .line 38
    invoke-virtual {p0}, LX5/g;->f()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-direct {v1, v0, p1, p0}, Lb6/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object v1

    .line 46
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v3, p0, LU5/e;->d:LX5/g;

    .line 51
    .line 52
    invoke-virtual {v3}, LX5/g;->e()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    iget-object v3, p0, LU5/e;->d:LX5/g;

    .line 59
    .line 60
    invoke-virtual {v3}, LX5/g;->e()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_2

    .line 69
    .line 70
    const-string p0, "The provided user ID %s, was already set"

    .line 71
    .line 72
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p0, p1}, Lf6/d;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-object v2

    .line 80
    :cond_2
    invoke-static {v1}, Ld6/c;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const/4 v2, 0x0

    .line 85
    const/16 v3, 0x10

    .line 86
    .line 87
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iget-object v2, p0, LU5/e;->d:LX5/g;

    .line 92
    .line 93
    invoke-virtual {v2, v1}, LX5/g;->i(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, LU5/e;->d:LX5/g;

    .line 97
    .line 98
    invoke-virtual {p0, p1}, LX5/g;->j(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    new-instance p0, Lb6/f;

    .line 102
    .line 103
    invoke-direct {p0, v0, v1, p1}, Lb6/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    return-object p0
.end method

.method private x()LX5/f;
    .locals 5

    .line 1
    iget-object v0, p0, LU5/e;->b:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v1, "tenantId"

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, LU5/e;->b:Landroid/content/SharedPreferences;

    .line 11
    .line 12
    const-string v3, "token"

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object p0, p0, LU5/e;->b:Landroid/content/SharedPreferences;

    .line 20
    .line 21
    const-string v3, "configName"

    .line 22
    .line 23
    invoke-interface {p0, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eq v0, v2, :cond_1

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v2, LX5/f;

    .line 35
    .line 36
    invoke-direct {v2, v0, v1, p0}, LX5/f;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-object v2

    .line 40
    :cond_1
    :goto_0
    return-object v4
.end method

.method private static y(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Ld6/c;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    const-string v1, "Optimove.initialize() was called from a worker thread, moving call to main thread"

    .line 11
    .line 12
    invoke-static {v1, v0}, Lf6/d;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, Ld6/c;->j(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private z()V
    .locals 2

    .line 1
    invoke-static {}, LY5/b;->b()LY5/b$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LU5/e;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, LY5/b$f;->a(Ljava/lang/String;)LY5/b$g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LU5/e;->h:Ld6/a;

    .line 16
    .line 17
    invoke-interface {v0, v1}, LY5/b$g;->b(Ld6/a;)LY5/b$h;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, LU5/e;->c:LX5/f;

    .line 22
    .line 23
    invoke-interface {v0, v1}, LY5/b$h;->c(LX5/f;)LY5/b$e;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, LU5/e;->f:LX5/c;

    .line 28
    .line 29
    invoke-interface {v0, v1}, LY5/b$e;->d(LX5/c;)LY5/b$d;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object p0, p0, LU5/e;->a:Landroid/content/Context;

    .line 34
    .line 35
    invoke-interface {v0, p0}, LY5/b$d;->e(Landroid/content/Context;)LY5/b$c;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {p0}, LY5/b$c;->build()LY5/b;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, LY5/b;->c()V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public C(Lcom/optimove/android/optimobile/PushActionHandlerInterface;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/optimove/android/optimobile/Optimobile;->setPushActionHandler(Lcom/optimove/android/optimobile/PushActionHandlerInterface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public D(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU5/e;->n(Ljava/lang/String;)Lb6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LU5/e;->f:LX5/c;

    .line 8
    .line 9
    invoke-virtual {p0}, LX5/c;->c()LZ5/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, LZ5/c;->a(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public E(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, LU5/e;->l:LU5/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LU5/f;->K()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LU5/e;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/optimove/android/optimobile/Optimobile;->associateUserWithInstall(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v0, LU5/e;->l:LU5/f;

    .line 15
    .line 16
    invoke-virtual {v0}, LU5/f;->L()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-direct {p0, p1}, LU5/e;->o(Ljava/lang/String;)Lb6/f;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-object p0, p0, LU5/e;->f:LX5/c;

    .line 29
    .line 30
    invoke-virtual {p0}, LX5/c;->c()LZ5/c;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0, p1}, LZ5/c;->a(Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public F()V
    .locals 2

    .line 1
    sget-object v0, LU5/e;->l:LU5/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LU5/f;->K()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LU5/e;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/optimove/android/optimobile/Optimobile;->clearUserAssociation(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v0, LU5/e;->l:LU5/f;

    .line 15
    .line 16
    invoke-virtual {v0}, LU5/f;->L()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, LU5/e;->d:LX5/g;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, LX5/g;->i(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LU5/e;->d:LX5/g;

    .line 29
    .line 30
    invoke-virtual {p0}, LX5/g;->c()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, LX5/g;->j(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public i()LX5/g;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/e;->d:LX5/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public j()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU5/e;->d:LX5/g;

    .line 2
    .line 3
    invoke-virtual {p0}, LX5/g;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public p()V
    .locals 0

    .line 1
    iget-object p0, p0, LU5/e;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/optimove/android/optimobile/Optimobile;->pushRequestDeviceToken(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LU5/e;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/optimove/android/optimobile/Optimobile;->pushTrackOpen(Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r()V
    .locals 0

    .line 1
    iget-object p0, p0, LU5/e;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/optimove/android/optimobile/Optimobile;->pushUnregister(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, LU5/e;->l:LU5/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LU5/f;->K()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LU5/e;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/optimove/android/optimobile/Optimobile;->associateUserWithInstall(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v0, LU5/e;->l:LU5/f;

    .line 15
    .line 16
    invoke-virtual {v0}, LU5/f;->L()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_3

    .line 21
    .line 22
    invoke-direct {p0, p1}, LU5/e;->o(Ljava/lang/String;)Lb6/f;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p2}, LU5/e;->n(Ljava/lang/String;)Lb6/d;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    iget-object p0, p0, LU5/e;->f:LX5/c;

    .line 52
    .line 53
    invoke-virtual {p0}, LX5/c;->c()LZ5/c;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0, v0}, LZ5/c;->a(Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
.end method

.method public t(La6/a;)V
    .locals 0

    .line 1
    iget-object p0, p0, LU5/e;->f:LX5/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LX5/c;->c()LZ5/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, LZ5/c;->a(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public u(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, La6/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, La6/b;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, LU5/e;->t(La6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public v(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1

    .line 1
    new-instance v0, La6/b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, La6/b;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LU5/e;->t(La6/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, LU5/e;->f:LX5/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LX5/c;->c()LZ5/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Lb6/e;

    .line 8
    .line 9
    invoke-direct {v0, p1, p2}, Lb6/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, LZ5/c;->a(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
