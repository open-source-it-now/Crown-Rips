.class public Lc6/b;
.super La6/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field protected c:La6/a;

.field protected d:Ljava/util/Map;

.field private e:I


# direct methods
.method public constructor <init>(La6/a;I)V
    .locals 3

    .line 1
    invoke-virtual {p1}, La6/a;->d()J

    move-result-wide v0

    invoke-virtual {p1}, La6/a;->c()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v0, v1, v2}, La6/a;-><init>(JLjava/lang/String;)V

    .line 2
    iput-object p1, p0, Lc6/b;->c:La6/a;

    .line 3
    iput p2, p0, Lc6/b;->e:I

    .line 4
    invoke-direct {p0}, Lc6/b;->g()V

    return-void
.end method

.method public constructor <init>(La6/a;Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;I)V
    .locals 3

    .line 5
    invoke-virtual {p1}, La6/a;->d()J

    move-result-wide v0

    invoke-virtual {p1}, La6/a;->c()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v0, v1, v2}, La6/a;-><init>(JLjava/lang/String;)V

    .line 6
    iput-object p1, p0, Lc6/b;->c:La6/a;

    .line 7
    iput p3, p0, Lc6/b;->e:I

    .line 8
    invoke-direct {p0}, Lc6/b;->g()V

    .line 9
    invoke-virtual {p0, p2}, Lc6/b;->f(Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;)V

    return-void
.end method

.method private e(Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;)Ljava/util/Map;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;->a()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v1, "event_native_mobile"

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iget v2, p0, Lc6/b;->e:I

    .line 20
    .line 21
    if-lez v2, :cond_0

    .line 22
    .line 23
    add-int/lit8 v2, v2, -0x1

    .line 24
    .line 25
    iput v2, p0, Lc6/b;->e:I

    .line 26
    .line 27
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_0
    const-string v1, "event_platform"

    .line 33
    .line 34
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    iget v2, p0, Lc6/b;->e:I

    .line 41
    .line 42
    if-lez v2, :cond_1

    .line 43
    .line 44
    add-int/lit8 v2, v2, -0x1

    .line 45
    .line 46
    iput v2, p0, Lc6/b;->e:I

    .line 47
    .line 48
    const-string v2, "Android"

    .line 49
    .line 50
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    :cond_1
    const-string v1, "event_device_type"

    .line 54
    .line 55
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    iget v2, p0, Lc6/b;->e:I

    .line 62
    .line 63
    if-lez v2, :cond_2

    .line 64
    .line 65
    add-int/lit8 v2, v2, -0x1

    .line 66
    .line 67
    iput v2, p0, Lc6/b;->e:I

    .line 68
    .line 69
    const-string v2, "Mobile"

    .line 70
    .line 71
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_2
    const-string v1, "event_os"

    .line 75
    .line 76
    invoke-interface {p1, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    iget p0, p0, Lc6/b;->e:I

    .line 83
    .line 84
    if-lez p0, :cond_3

    .line 85
    .line 86
    sget-object p0, Lg6/f;->b:Ljava/lang/String;

    .line 87
    .line 88
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    :cond_3
    return-object v0
.end method

.method private g()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lc6/b;->d:Ljava/util/Map;

    .line 7
    .line 8
    iget-object v0, p0, Lc6/b;->c:La6/a;

    .line 9
    .line 10
    invoke-virtual {v0}, La6/a;->b()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    instance-of v4, v3, Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    iget-object v4, p0, Lc6/b;->d:Ljava/util/Map;

    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object v4, p0, Lc6/b;->d:Ljava/util/Map;

    .line 60
    .line 61
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    :goto_1
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lc6/b;->c:La6/a;

    .line 2
    .line 3
    invoke-virtual {p0}, La6/a;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lc6/b;->d:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc6/b;->d:Ljava/util/Map;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lc6/b;->e(Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
