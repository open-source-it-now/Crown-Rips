.class public final Li6/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Landroid/content/SharedPreferences;

.field private final b:Le6/a;

.field private final c:Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

.field private final d:Lcom/google/gson/d;


# direct methods
.method public constructor <init>(Le6/a;Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li6/c;->b:Le6/a;

    .line 5
    .line 6
    const-string p1, "com.optimove.sdk.realtime_shared_pref"

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p3, p1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Li6/c;->a:Landroid/content/SharedPreferences;

    .line 14
    .line 15
    iput-object p2, p0, Li6/c;->c:Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 16
    .line 17
    new-instance p1, Lcom/google/gson/d;

    .line 18
    .line 19
    invoke-direct {p1}, Lcom/google/gson/d;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Li6/c;->d:Lcom/google/gson/d;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic a(Li6/c;Ljava/util/List;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Li6/c;->d(Ljava/lang/Exception;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Li6/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Li6/c;->a:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string p1, "failed_set_user_event_key"

    .line 8
    .line 9
    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "failed_set_email_event_key"

    .line 14
    .line 15
    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private c(Ljava/util/List;)V
    .locals 3

    .line 1
    iget-object v0, p0, Li6/c;->b:Le6/a;

    .line 2
    .line 3
    iget-object v1, p0, Li6/c;->c:Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->a()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lcom/google/gson/d;

    .line 10
    .line 11
    invoke-direct {v2}, Lcom/google/gson/d;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, p1}, Lcom/google/gson/d;->r(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, v1, v2}, Le6/a;->f(Ljava/lang/String;Ljava/lang/String;)Le6/a$d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Li6/a;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Li6/a;-><init>(Li6/c;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Le6/a$d;->d(Le6/a$e;)Le6/a$d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Li6/b;

    .line 32
    .line 33
    invoke-direct {v1, p0, p1}, Li6/b;-><init>(Li6/c;Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Le6/a$d;->b(Le6/a$b;)Le6/a$d;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string p1, "reportEvent"

    .line 41
    .line 42
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v0, "%s"

    .line 47
    .line 48
    invoke-virtual {p0, v0, p1}, Le6/a$d;->a(Ljava/lang/String;[Ljava/lang/Object;)Le6/a$d;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Le6/a$d;->c()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private d(Ljava/lang/Exception;Ljava/util/List;)V
    .locals 3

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
    const-string v0, "Events dispatching to RT failed - %s"

    .line 10
    .line 11
    invoke-static {v0, p1}, Lf6/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Lcom/optimove/android/optistream/OptistreamEvent;

    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/optimove/android/optistream/OptistreamEvent;->c()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "set_user_id_event"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Li6/c;->a:Landroid/content/SharedPreferences;

    .line 43
    .line 44
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Li6/c;->d:Lcom/google/gson/d;

    .line 49
    .line 50
    invoke-virtual {v1, p2}, Lcom/google/gson/d;->r(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-string v2, "failed_set_user_event_key"

    .line 55
    .line 56
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 61
    .line 62
    .line 63
    :cond_1
    invoke-virtual {p2}, Lcom/optimove/android/optistream/OptistreamEvent;->c()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v1, "set_email_event"

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_0

    .line 74
    .line 75
    iget-object v0, p0, Li6/c;->a:Landroid/content/SharedPreferences;

    .line 76
    .line 77
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v1, p0, Li6/c;->d:Lcom/google/gson/d;

    .line 82
    .line 83
    invoke-virtual {v1, p2}, Lcom/google/gson/d;->r(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    const-string v1, "failed_set_email_event_key"

    .line 88
    .line 89
    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    return-void
.end method


# virtual methods
.method public e(Ljava/util/List;)V
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_2

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Lcom/optimove/android/optistream/OptistreamEvent;

    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/optimove/android/optistream/OptistreamEvent;->c()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const-string v6, "set_user_id_event"

    .line 29
    .line 30
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    move v2, v6

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v4}, Lcom/optimove/android/optistream/OptistreamEvent;->c()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    const-string v5, "set_email_event"

    .line 44
    .line 45
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    move v3, v6

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const-class v1, Lcom/optimove/android/optistream/OptistreamEvent;

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    if-nez v2, :cond_3

    .line 57
    .line 58
    iget-object v2, p0, Li6/c;->a:Landroid/content/SharedPreferences;

    .line 59
    .line 60
    const-string v5, "failed_set_user_event_key"

    .line 61
    .line 62
    invoke-interface {v2, v5, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    iget-object v5, p0, Li6/c;->d:Lcom/google/gson/d;

    .line 69
    .line 70
    invoke-virtual {v5, v2, v1}, Lcom/google/gson/d;->i(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Lcom/optimove/android/optistream/OptistreamEvent;

    .line 75
    .line 76
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    :cond_3
    if-nez v3, :cond_4

    .line 80
    .line 81
    iget-object v2, p0, Li6/c;->a:Landroid/content/SharedPreferences;

    .line 82
    .line 83
    const-string v3, "failed_set_email_event_key"

    .line 84
    .line 85
    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-eqz v2, :cond_4

    .line 90
    .line 91
    iget-object v3, p0, Li6/c;->d:Lcom/google/gson/d;

    .line 92
    .line 93
    invoke-virtual {v3, v2, v1}, Lcom/google/gson/d;->i(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lcom/optimove/android/optistream/OptistreamEvent;

    .line 98
    .line 99
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_4
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 103
    .line 104
    .line 105
    invoke-direct {p0, v0}, Li6/c;->c(Ljava/util/List;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method
