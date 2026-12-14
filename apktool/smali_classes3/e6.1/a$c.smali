.class public Le6/a$c;
.super Le6/a$d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field protected e:Ljava/lang/String;

.field final synthetic f:Le6/a;


# direct methods
.method protected constructor <init>(Le6/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le6/a$c;->f:Le6/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Le6/a$d;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Le6/a$c;->e:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public c()V
    .locals 3

    .line 1
    iget-object v0, p0, Le6/a$d;->b:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Le6/a$d;->a:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Le6/a$d;->b:Ljava/lang/String;

    .line 8
    .line 9
    :cond_0
    const-string v0, "application/json; charset=utf-8"

    .line 10
    .line 11
    invoke-static {v0}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Le6/a$c;->e:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lokhttp3/Request$Builder;

    .line 22
    .line 23
    invoke-direct {v1}, Lokhttp3/Request$Builder;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Le6/a$d;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1, v0}, Lokhttp3/Request$Builder;->post(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Le6/a$c;->f:Le6/a;

    .line 41
    .line 42
    invoke-static {v1}, Le6/a;->a(Le6/a;)Lokhttp3/OkHttpClient;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Le6/a$c$a;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Le6/a$c$a;-><init>(Le6/a$c;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v1}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method
