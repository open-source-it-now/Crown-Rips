.class public LZ5/a;
.super LZ5/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final b:Lcom/optimove/android/optistream/b;

.field private final c:Li6/c;

.field private final d:Ljava/util/Map;

.field private final e:Z

.field private final f:Z

.field private final g:LX5/e;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lcom/optimove/android/optistream/b;Li6/c;LX5/e;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ5/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ5/a;->d:Ljava/util/Map;

    .line 5
    .line 6
    iput-object p2, p0, LZ5/a;->b:Lcom/optimove/android/optistream/b;

    .line 7
    .line 8
    iput-object p3, p0, LZ5/a;->c:Li6/c;

    .line 9
    .line 10
    iput-object p4, p0, LZ5/a;->g:LX5/e;

    .line 11
    .line 12
    iput-boolean p5, p0, LZ5/a;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, LZ5/a;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, La6/a;

    .line 26
    .line 27
    iget-object v3, p0, LZ5/a;->d:Ljava/util/Map;

    .line 28
    .line 29
    invoke-virtual {v2}, La6/a;->a()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;

    .line 38
    .line 39
    iget-object v4, p0, LZ5/a;->g:LX5/e;

    .line 40
    .line 41
    iget-boolean v5, p0, LZ5/a;->f:Z

    .line 42
    .line 43
    invoke-virtual {v4, v2, v5}, LX5/e;->a(La6/a;Z)Lcom/optimove/android/optistream/OptistreamEvent;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    iget-boolean v4, p0, LZ5/a;->e:Z

    .line 53
    .line 54
    if-eqz v4, :cond_0

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;->b()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_0

    .line 61
    .line 62
    iget-boolean v3, p0, LZ5/a;->f:Z

    .line 63
    .line 64
    if-nez v3, :cond_0

    .line 65
    .line 66
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_2

    .line 75
    .line 76
    iget-object p1, p0, LZ5/a;->c:Li6/c;

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Li6/c;->e(Ljava/util/List;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_3

    .line 86
    .line 87
    iget-object p0, p0, LZ5/a;->b:Lcom/optimove/android/optistream/b;

    .line 88
    .line 89
    invoke-virtual {p0, v1}, Lcom/optimove/android/optistream/b;->i(Ljava/util/List;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    return-void
.end method
