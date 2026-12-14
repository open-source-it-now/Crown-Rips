.class public Lcom/reactnativecommunity/netinfo/i;
.super Lcom/reactnativecommunity/netinfo/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/reactnativecommunity/netinfo/i$a;
    }
.end annotation


# instance fields
.field private final j:Lcom/reactnativecommunity/netinfo/i$a;

.field private k:Landroid/net/Network;

.field private l:Landroid/net/NetworkCapabilities;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/reactnativecommunity/netinfo/c;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/reactnativecommunity/netinfo/i;->k:Landroid/net/Network;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/reactnativecommunity/netinfo/i;->l:Landroid/net/NetworkCapabilities;

    .line 8
    .line 9
    new-instance v0, Lcom/reactnativecommunity/netinfo/i$a;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, Lcom/reactnativecommunity/netinfo/i$a;-><init>(Lcom/reactnativecommunity/netinfo/i;Lcom/reactnativecommunity/netinfo/j;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/reactnativecommunity/netinfo/i;->j:Lcom/reactnativecommunity/netinfo/i$a;

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic l(Lcom/reactnativecommunity/netinfo/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/reactnativecommunity/netinfo/i;->r()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static bridge synthetic m(Lcom/reactnativecommunity/netinfo/i;)Landroid/net/Network;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/i;->k:Landroid/net/Network;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic n(Lcom/reactnativecommunity/netinfo/i;Landroid/net/NetworkCapabilities;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/reactnativecommunity/netinfo/i;->l:Landroid/net/NetworkCapabilities;

    .line 2
    .line 3
    return-void
.end method

.method static bridge synthetic o(Lcom/reactnativecommunity/netinfo/i;Landroid/net/Network;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/reactnativecommunity/netinfo/i;->k:Landroid/net/Network;

    .line 2
    .line 3
    return-void
.end method

.method static bridge synthetic p(Lcom/reactnativecommunity/netinfo/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/reactnativecommunity/netinfo/i;->q(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private q(I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/reactnativecommunity/netinfo/h;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/reactnativecommunity/netinfo/h;-><init>(Lcom/reactnativecommunity/netinfo/i;)V

    .line 13
    .line 14
    .line 15
    int-to-long p0, p1

    .line 16
    invoke-virtual {v0, v1, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic r()V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/c;->c()Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/reactnativecommunity/netinfo/i;->k:Landroid/net/Network;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/reactnativecommunity/netinfo/i;->l:Landroid/net/NetworkCapabilities;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/i;->s()V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    :catch_0
    return-void
.end method


# virtual methods
.method public g()V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/c;->c()Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/reactnativecommunity/netinfo/i;->k:Landroid/net/Network;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, v0}, Lcom/reactnativecommunity/netinfo/i;->q(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/c;->c()Landroid/net/ConnectivityManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/i;->j:Lcom/reactnativecommunity/netinfo/i$a;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    :catch_0
    return-void
.end method

.method public j()V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/c;->c()Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/i;->j:Lcom/reactnativecommunity/netinfo/i$a;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    :catch_0
    return-void
.end method

.method s()V
    .locals 10

    .line 1
    sget-object v0, Ll6/b;->f:Ll6/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/reactnativecommunity/netinfo/i;->k:Landroid/net/Network;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/reactnativecommunity/netinfo/i;->l:Landroid/net/NetworkCapabilities;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v2, :cond_9

    .line 10
    .line 11
    const/4 v5, 0x2

    .line 12
    invoke-virtual {v2, v5}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    const/4 v6, 0x4

    .line 17
    const/4 v7, 0x1

    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sget-object v0, Ll6/b;->b:Ll6/b;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v2, v4}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    sget-object v0, Ll6/b;->c:Ll6/b;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v5, 0x3

    .line 33
    invoke-virtual {v2, v5}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_2

    .line 38
    .line 39
    sget-object v0, Ll6/b;->d:Ll6/b;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {v2, v7}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_3

    .line 47
    .line 48
    sget-object v0, Ll6/b;->i:Ll6/b;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-virtual {v2, v6}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_4

    .line 56
    .line 57
    sget-object v0, Ll6/b;->o:Ll6/b;

    .line 58
    .line 59
    :cond_4
    :goto_0
    if-eqz v1, :cond_5

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/c;->c()Landroid/net/ConnectivityManager;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-virtual {v5, v1}, Landroid/net/ConnectivityManager;->getNetworkInfo(Landroid/net/Network;)Landroid/net/NetworkInfo;

    .line 66
    .line 67
    .line 68
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    goto :goto_1

    .line 70
    :catch_0
    :cond_5
    move-object v5, v3

    .line 71
    :goto_1
    const/16 v8, 0x15

    .line 72
    .line 73
    invoke-virtual {v2, v8}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    const/16 v9, 0xc

    .line 78
    .line 79
    invoke-virtual {v2, v9}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_6

    .line 84
    .line 85
    const/16 v9, 0x10

    .line 86
    .line 87
    invoke-virtual {v2, v9}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    if-eqz v9, :cond_6

    .line 92
    .line 93
    if-eqz v8, :cond_6

    .line 94
    .line 95
    move v8, v7

    .line 96
    goto :goto_2

    .line 97
    :cond_6
    move v8, v4

    .line 98
    :goto_2
    invoke-virtual {v2, v6}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-eqz v6, :cond_7

    .line 103
    .line 104
    if-eqz v8, :cond_8

    .line 105
    .line 106
    invoke-virtual {v2}, Landroid/net/NetworkCapabilities;->getLinkDownstreamBandwidthKbps()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_8

    .line 111
    .line 112
    move v4, v7

    .line 113
    goto :goto_3

    .line 114
    :cond_7
    move v4, v8

    .line 115
    :cond_8
    :goto_3
    if-eqz v1, :cond_a

    .line 116
    .line 117
    sget-object v1, Ll6/b;->c:Ll6/b;

    .line 118
    .line 119
    if-ne v0, v1, :cond_a

    .line 120
    .line 121
    if-eqz v4, :cond_a

    .line 122
    .line 123
    invoke-static {v5}, Ll6/a;->b(Landroid/net/NetworkInfo;)Ll6/a;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    goto :goto_4

    .line 128
    :cond_9
    sget-object v0, Ll6/b;->e:Ll6/b;

    .line 129
    .line 130
    :cond_a
    :goto_4
    invoke-virtual {p0, v0, v3, v4}, Lcom/reactnativecommunity/netinfo/c;->k(Ll6/b;Ll6/a;Z)V

    .line 131
    .line 132
    .line 133
    return-void
.end method
