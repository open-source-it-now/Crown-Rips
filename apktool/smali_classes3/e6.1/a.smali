.class public Le6/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le6/a$c;,
        Le6/a$a;,
        Le6/a$b;,
        Le6/a$e;,
        Le6/a$d;
    }
.end annotation


# static fields
.field private static final b:Ljava/lang/Object;

.field private static c:Le6/a;


# instance fields
.field private final a:Lokhttp3/OkHttpClient;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Le6/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>(Lokhttp3/OkHttpClient;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le6/a;->a:Lokhttp3/OkHttpClient;

    .line 5
    .line 6
    return-void
.end method

.method static synthetic a(Le6/a;)Lokhttp3/OkHttpClient;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/a;->a:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    return-object p0
.end method

.method private b(Lokhttp3/Request$Builder;Ljava/lang/String;I)Lokhttp3/Request;
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "Accept"

    .line 6
    .line 7
    const-string p2, "application/json"

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "Content-Type"

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p1, "X-Tenant-Id"

    .line 20
    .line 21
    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p0, p1, p2}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private c(Lokhttp3/Request;)Lokhttp3/Response;
    .locals 0

    .line 1
    iget-object p0, p0, Le6/a;->a:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static d()Le6/a;
    .locals 3

    .line 1
    sget-object v0, Le6/a;->c:Le6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    sget-object v0, Le6/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    sget-object v1, Le6/a;->c:Le6/a;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    new-instance v1, Le6/a;

    .line 14
    .line 15
    new-instance v2, Lokhttp3/OkHttpClient;

    .line 16
    .line 17
    invoke-direct {v2}, Lokhttp3/OkHttpClient;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-direct {v1, v2}, Le6/a;-><init>(Lokhttp3/OkHttpClient;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Le6/a;->c:Le6/a;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    sget-object v0, Le6/a;->c:Le6/a;

    .line 30
    .line 31
    return-object v0

    .line 32
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw v1
.end method


# virtual methods
.method public e(Ljava/lang/String;Ljava/lang/Class;)Le6/a$d;
    .locals 1

    .line 1
    new-instance v0, Le6/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Le6/a$a;-><init>(Le6/a;Ljava/lang/String;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;)Le6/a$d;
    .locals 1

    .line 1
    new-instance v0, Le6/a$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Le6/a$c;-><init>(Le6/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public g(Ljava/lang/String;Lorg/json/JSONArray;I)Lokhttp3/Response;
    .locals 1

    .line 1
    invoke-virtual {p2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string v0, "application/json; charset=utf-8"

    .line 6
    .line 7
    invoke-static {v0}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p2, v0}, Lokhttp3/RequestBody;->create(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    new-instance v0, Lokhttp3/Request$Builder;

    .line 16
    .line 17
    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p2}, Lokhttp3/Request$Builder;->post(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-direct {p0, p2, p1, p3}, Le6/a;->b(Lokhttp3/Request$Builder;Ljava/lang/String;I)Lokhttp3/Request;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Le6/a;->c(Lokhttp3/Request;)Lokhttp3/Response;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
