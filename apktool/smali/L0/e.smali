.class public LL0/e;
.super LL0/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL0/e$a;,
        LL0/e$b;
    }
.end annotation


# static fields
.field static final j:Ljava/lang/String;


# instance fields
.field private final g:Landroid/net/ConnectivityManager;

.field private h:LL0/e$b;

.field private i:LL0/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "NetworkStateTracker"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/work/m;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LL0/e;->j:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LP0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LL0/d;-><init>(Landroid/content/Context;LP0/a;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LL0/d;->b:Landroid/content/Context;

    .line 5
    .line 6
    const-string p2, "connectivity"

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 13
    .line 14
    iput-object p1, p0, LL0/e;->g:Landroid/net/ConnectivityManager;

    .line 15
    .line 16
    invoke-static {}, LL0/e;->j()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance p1, LL0/e$b;

    .line 23
    .line 24
    invoke-direct {p1, p0}, LL0/e$b;-><init>(LL0/e;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LL0/e;->h:LL0/e$b;

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance p1, LL0/e$a;

    .line 31
    .line 32
    invoke-direct {p1, p0}, LL0/e$a;-><init>(LL0/e;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LL0/e;->i:LL0/e$a;

    .line 36
    .line 37
    return-void
.end method

.method private static j()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method


# virtual methods
.method public bridge synthetic b()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LL0/e;->h()LJ0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public e()V
    .locals 5

    .line 1
    invoke-static {}, LL0/e;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v2, LL0/e;->j:Ljava/lang/String;

    .line 13
    .line 14
    const-string v3, "Registering network callback"

    .line 15
    .line 16
    new-array v4, v1, [Ljava/lang/Throwable;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v3, v4}, Landroidx/work/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LL0/e;->g:Landroid/net/ConnectivityManager;

    .line 22
    .line 23
    iget-object p0, p0, LL0/e;->h:LL0/e$b;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    move-exception p0

    .line 30
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v2, LL0/e;->j:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    new-array v3, v3, [Ljava/lang/Throwable;

    .line 38
    .line 39
    aput-object p0, v3, v1

    .line 40
    .line 41
    const-string p0, "Received exception while registering network callback"

    .line 42
    .line 43
    invoke-virtual {v0, v2, p0, v3}, Landroidx/work/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v2, LL0/e;->j:Ljava/lang/String;

    .line 52
    .line 53
    const-string v3, "Registering broadcast receiver"

    .line 54
    .line 55
    new-array v1, v1, [Ljava/lang/Throwable;

    .line 56
    .line 57
    invoke-virtual {v0, v2, v3, v1}, Landroidx/work/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, LL0/d;->b:Landroid/content/Context;

    .line 61
    .line 62
    iget-object p0, p0, LL0/e;->i:LL0/e$a;

    .line 63
    .line 64
    new-instance v1, Landroid/content/IntentFilter;

    .line 65
    .line 66
    const-string v2, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 67
    .line 68
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public f()V
    .locals 5

    .line 1
    invoke-static {}, LL0/e;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v2, LL0/e;->j:Ljava/lang/String;

    .line 13
    .line 14
    const-string v3, "Unregistering network callback"

    .line 15
    .line 16
    new-array v4, v1, [Ljava/lang/Throwable;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v3, v4}, Landroidx/work/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LL0/e;->g:Landroid/net/ConnectivityManager;

    .line 22
    .line 23
    iget-object p0, p0, LL0/e;->h:LL0/e$b;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    move-exception p0

    .line 30
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v2, LL0/e;->j:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    new-array v3, v3, [Ljava/lang/Throwable;

    .line 38
    .line 39
    aput-object p0, v3, v1

    .line 40
    .line 41
    const-string p0, "Received exception while unregistering network callback"

    .line 42
    .line 43
    invoke-virtual {v0, v2, p0, v3}, Landroidx/work/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v2, LL0/e;->j:Ljava/lang/String;

    .line 52
    .line 53
    const-string v3, "Unregistering broadcast receiver"

    .line 54
    .line 55
    new-array v1, v1, [Ljava/lang/Throwable;

    .line 56
    .line 57
    invoke-virtual {v0, v2, v3, v1}, Landroidx/work/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, LL0/d;->b:Landroid/content/Context;

    .line 61
    .line 62
    iget-object p0, p0, LL0/e;->i:LL0/e$a;

    .line 63
    .line 64
    invoke-virtual {v0, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method g()LJ0/b;
    .locals 5

    .line 1
    iget-object v0, p0, LL0/e;->g:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    move v3, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v3, v1

    .line 20
    :goto_0
    invoke-virtual {p0}, LL0/e;->i()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    iget-object p0, p0, LL0/e;->g:Landroid/net/ConnectivityManager;

    .line 25
    .line 26
    invoke-static {p0}, LH/a;->a(Landroid/net/ConnectivityManager;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isRoaming()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    move v1, v2

    .line 39
    :cond_1
    new-instance v0, LJ0/b;

    .line 40
    .line 41
    invoke-direct {v0, v3, v4, p0, v1}, LJ0/b;-><init>(ZZZZ)V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public h()LJ0/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LL0/e;->g()LJ0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method i()Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-object v2, p0, LL0/e;->g:Landroid/net/ConnectivityManager;

    .line 4
    .line 5
    invoke-virtual {v2}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object p0, p0, LL0/e;->g:Landroid/net/ConnectivityManager;

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/16 v2, 0x10

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 20
    .line 21
    .line 22
    move-result p0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    return v0

    .line 26
    :catch_0
    move-exception p0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return v1

    .line 29
    :goto_0
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, LL0/e;->j:Ljava/lang/String;

    .line 34
    .line 35
    new-array v0, v0, [Ljava/lang/Throwable;

    .line 36
    .line 37
    aput-object p0, v0, v1

    .line 38
    .line 39
    const-string p0, "Unable to validate active network"

    .line 40
    .line 41
    invoke-virtual {v2, v3, p0, v0}, Landroidx/work/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    return v1
.end method
