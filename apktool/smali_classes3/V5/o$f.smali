.class LV5/o$f;
.super LV5/o$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV5/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "f"
.end annotation


# instance fields
.field private final c:LV5/o$a;

.field private final d:Ljava/lang/String;

.field private final e:[LV5/b;

.field final synthetic f:LV5/o;


# direct methods
.method constructor <init>(LV5/o;LV5/g;Ljava/lang/String;LV5/o$a;[LV5/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV5/o$f;->f:LV5/o;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LV5/o$b;-><init>(LV5/o;LV5/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, LV5/o$f;->d:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LV5/o$f;->c:LV5/o$a;

    .line 9
    .line 10
    iput-object p5, p0, LV5/o$f;->e:[LV5/b;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic e(LV5/o$f;LV5/o$g;LV5/f;)V
    .locals 0

    .line 1
    iget-object p0, p0, LV5/o$f;->c:LV5/o$a;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LV5/o$a;->a(LV5/o$g;LV5/f;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private f(LV5/o$g;LV5/f;)V
    .locals 2

    .line 1
    sget-object v0, LV5/o;->d:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LV5/q;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, LV5/q;-><init>(LV5/o$f;LV5/o$g;LV5/f;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    new-instance v0, LV5/o$d;

    .line 2
    .line 3
    iget-object v1, p0, LV5/o$f;->f:LV5/o;

    .line 4
    .line 5
    sget-object v2, LV5/o$g;->d:LV5/o$g;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, LV5/o$d;-><init>(LV5/o;LV5/o$g;LV5/f;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v1, p0, LV5/o$f;->d:Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, "UTF-8"

    .line 14
    .line 15
    invoke-static {v1, v2}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "%s&customerId=%s"

    .line 20
    .line 21
    const-string v3, "embedded-messages/get"

    .line 22
    .line 23
    invoke-super {p0, v3}, LV5/o$b;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    filled-new-array {v3, v1}, [Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lorg/json/JSONArray;

    .line 36
    .line 37
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, LV5/o$f;->e:[LV5/b;

    .line 41
    .line 42
    array-length v4, v3

    .line 43
    const/4 v5, 0x0

    .line 44
    :goto_0
    if-ge v5, v4, :cond_0

    .line 45
    .line 46
    aget-object v6, v3, v5

    .line 47
    .line 48
    invoke-virtual {v6}, LV5/b;->a()Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v2, v6}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 53
    .line 54
    .line 55
    add-int/lit8 v5, v5, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catch_0
    move-exception v1

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    const/4 v3, 0x1

    .line 61
    invoke-super {p0, v1, v2, v3}, LV5/o$b;->d(Ljava/lang/String;Lorg/json/JSONArray;Z)LV5/o$d;

    .line 62
    .line 63
    .line 64
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    goto :goto_2

    .line 66
    :goto_1
    invoke-static {}, LV5/o;->g()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 78
    .line 79
    .line 80
    :goto_2
    invoke-virtual {v0}, LV5/o$d;->b()LV5/o$g;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v0}, LV5/o$d;->a()LV5/f;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-direct {p0, v1, v0}, LV5/o$f;->f(LV5/o$g;LV5/f;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method
