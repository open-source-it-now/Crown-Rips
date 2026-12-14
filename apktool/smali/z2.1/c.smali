.class public Lz2/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz2/c$c;
    }
.end annotation


# instance fields
.field private a:Landroid/content/Context;

.field private b:Lorg/json/JSONObject;

.field private c:Lz2/c$c;

.field private d:Ljava/util/concurrent/ConcurrentHashMap;

.field private e:LA2/a;


# direct methods
.method constructor <init>(Landroid/content/Context;Lorg/json/JSONObject;Lz2/c$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz2/c;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lz2/c;->b:Lorg/json/JSONObject;

    .line 7
    .line 8
    iput-object p3, p0, Lz2/c;->c:Lz2/c$c;

    .line 9
    .line 10
    invoke-static {p1}, Lz2/b;->g(Landroid/content/Context;)Lz2/b;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Lz2/b;->h()Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iput-object p2, p0, Lz2/c;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 19
    .line 20
    invoke-static {p1}, LA2/a;->b(Landroid/content/Context;)LA2/a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lz2/c;->e:LA2/a;

    .line 25
    .line 26
    return-void
.end method

.method static synthetic a(Lz2/c;)Lz2/c$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lz2/c;->c:Lz2/c$c;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(Lz2/c;)Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lz2/c;->b:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic c(Lz2/c;)LA2/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lz2/c;->e:LA2/a;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic d(Lz2/c;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lz2/c;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic e(Lz2/c;)Ljava/util/concurrent/ConcurrentHashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lz2/c;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method private f()Ljava/util/concurrent/CompletableFuture;
    .locals 1

    .line 1
    new-instance v0, Lz2/c$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lz2/c$b;-><init>(Lz2/c;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/concurrent/CompletableFuture;->supplyAsync(Ljava/util/function/Supplier;)Ljava/util/concurrent/CompletableFuture;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private g()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lz2/c;->f()Ljava/util/concurrent/CompletableFuture;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lz2/c$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lz2/c$a;-><init>(Lz2/c;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/concurrent/CompletableFuture;->thenAccept(Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static h(Landroid/content/Context;Lorg/json/JSONObject;Lz2/c$c;LA2/b;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    :try_start_0
    new-instance p1, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p3}, LA2/b;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-virtual {p1, v0, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p3}, LA2/b;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p1, v0, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    new-instance p3, Lz2/c;

    .line 28
    .line 29
    invoke-direct {p3, p0, p1, p2}, Lz2/c;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lz2/c$c;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {p3}, Lz2/c;->g()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catch_0
    if-eqz p2, :cond_1

    .line 37
    .line 38
    new-instance p0, Lcom/facebook/C;

    .line 39
    .line 40
    const-string p1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED"

    .line 41
    .line 42
    const-string p3, "Unable to correctly create the request or obtain response"

    .line 43
    .line 44
    const/4 v0, -0x1

    .line 45
    invoke-direct {p0, v0, p1, p3}, Lcom/facebook/C;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    invoke-static {p0, p1}, Lz2/b;->d(Lcom/facebook/C;Ljava/lang/String;)Lcom/facebook/W;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-interface {p2, p0}, Lz2/c$c;->a(Lcom/facebook/W;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method
