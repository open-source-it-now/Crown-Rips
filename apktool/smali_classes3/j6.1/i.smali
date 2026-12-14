.class public abstract Lj6/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public static synthetic a()V
    .locals 2

    .line 1
    invoke-static {}, Lj6/d;->d()Lj6/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lk6/c;

    .line 6
    .line 7
    invoke-direct {v1}, Lk6/c;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lj6/d;->b(Lk6/g;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic b(Landroid/content/Context;Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;)V
    .locals 1

    .line 1
    invoke-static {}, Lj6/d;->d()Lj6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lk6/b;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lk6/b;-><init>(Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface$InAppButtonPress;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lj6/d;->b(Lk6/g;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic c(Landroid/content/Context;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/lang/String;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V
    .locals 1

    .line 1
    invoke-static {}, Lj6/d;->d()Lj6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lk6/a;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2, p3}, Lk6/a;-><init>(Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLinkResolution;Ljava/lang/String;Lcom/optimove/android/optimobile/DeferredDeepLinkHelper$DeepLink;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lj6/d;->b(Lk6/g;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static d(Lj6/b;Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, LU5/f$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lj6/b;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lj6/b;->e()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, LU5/f$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lj6/b;->c()LU5/f$d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lj6/b;->c()LU5/f$d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, LU5/f$b;->d(LU5/f$d;)LU5/f$b;

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Lj6/b;->b()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lj6/b;->b()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, LU5/f$b;->c(Ljava/lang/String;)LU5/f$b;

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0}, Lj6/b;->a()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    new-instance v1, Lj6/e;

    .line 47
    .line 48
    invoke-direct {v1}, Lj6/e;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, LU5/f$b;->b(Lcom/optimove/android/optimobile/DeferredDeepLinkHandlerInterface;)LU5/f$b;

    .line 52
    .line 53
    .line 54
    :cond_2
    invoke-virtual {p0}, Lj6/b;->d()Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0}, Lj6/b;->d()Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-virtual {v0, p0}, LU5/f$b;->f(I)LU5/f$b;

    .line 69
    .line 70
    .line 71
    :cond_3
    invoke-static {v0}, Lj6/i;->e(LU5/f$b;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lj6/d;->f()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast p0, Landroid/app/Application;

    .line 82
    .line 83
    invoke-virtual {v0}, LU5/f$b;->a()LU5/f;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p0, p1}, LU5/e;->k(Landroid/app/Application;LU5/f;)V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lj6/i;->f()V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method private static e(LU5/f$b;)V
    .locals 5

    .line 1
    const-string v0, "version"

    .line 2
    .line 3
    const-string v1, "id"

    .line 4
    .line 5
    new-instance v2, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lorg/json/JSONObject;

    .line 11
    .line 12
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 13
    .line 14
    .line 15
    const/16 v4, 0x9

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {v2, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    const-string v4, "3.2.0"

    .line 21
    .line 22
    invoke-virtual {v2, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x7

    .line 26
    invoke-virtual {v3, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 27
    .line 28
    .line 29
    const-string v1, "Unknown"

    .line 30
    .line 31
    invoke-virtual {v3, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v2}, LU5/f$b;->h(Lorg/json/JSONObject;)LU5/f$b;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v3}, LU5/f$b;->g(Lorg/json/JSONObject;)LU5/f$b;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    move-exception p0

    .line 42
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private static f()V
    .locals 2

    .line 1
    invoke-static {}, LU5/e;->h()LU5/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lj6/f;

    .line 6
    .line 7
    invoke-direct {v1}, Lj6/f;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, LU5/e;->C(Lcom/optimove/android/optimobile/PushActionHandlerInterface;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lj6/g;

    .line 18
    .line 19
    invoke-direct {v1}, Lj6/g;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/optimove/android/optimobile/OptimoveInApp;->setOnInboxUpdated(Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxUpdatedHandler;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/optimove/android/optimobile/OptimoveInApp;->getInstance()Lcom/optimove/android/optimobile/OptimoveInApp;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lj6/h;

    .line 30
    .line 31
    invoke-direct {v1}, Lj6/h;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/optimove/android/optimobile/OptimoveInApp;->setDeepLinkHandler(Lcom/optimove/android/optimobile/InAppDeepLinkHandlerInterface;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
