.class public LZ5/b;
.super LZ5/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private b:Ljava/util/Map;

.field private c:I


# direct methods
.method public constructor <init>(Ljava/util/Map;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ5/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ5/b;->b:Ljava/util/Map;

    .line 5
    .line 6
    iput p2, p0, LZ5/b;->c:I

    .line 7
    .line 8
    return-void
.end method

.method private d(La6/a;)I
    .locals 1

    .line 1
    iget p0, p0, LZ5/b;->c:I

    .line 2
    .line 3
    invoke-virtual {p1}, La6/a;->b()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, La6/a;->b()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    sub-int/2addr p0, p1

    .line 20
    return p0
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 5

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
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, La6/a;

    .line 21
    .line 22
    iget-object v2, p0, LZ5/b;->b:Ljava/util/Map;

    .line 23
    .line 24
    invoke-virtual {v1}, La6/a;->a()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    new-instance v2, Lc6/b;

    .line 35
    .line 36
    iget-object v3, p0, LZ5/b;->b:Ljava/util/Map;

    .line 37
    .line 38
    invoke-virtual {v1}, La6/a;->a()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;

    .line 47
    .line 48
    invoke-direct {p0, v1}, LZ5/b;->d(La6/a;)I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    invoke-direct {v2, v1, v3, v4}, Lc6/b;-><init>(La6/a;Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;I)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {p0, v0}, LZ5/c;->b(Ljava/util/List;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method
