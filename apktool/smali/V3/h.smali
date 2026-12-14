.class public final LV3/h;
.super Lokhttp3/RequestBody;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lokhttp3/RequestBody;

.field private final b:LV3/g;

.field private c:J


# direct methods
.method public constructor <init>(Lokhttp3/RequestBody;LV3/g;)V
    .locals 1

    .line 1
    const-string v0, "requestBody"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "progressListener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lokhttp3/RequestBody;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LV3/h;->a:Lokhttp3/RequestBody;

    .line 15
    .line 16
    iput-object p2, p0, LV3/h;->b:LV3/g;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a(LV3/h;)LV3/g;
    .locals 0

    .line 1
    iget-object p0, p0, LV3/h;->b:LV3/g;

    .line 2
    .line 3
    return-object p0
.end method

.method private final c(Lokio/i;)Lokio/E;
    .locals 2

    .line 1
    invoke-static {}, Lokio/c;->a()Lokio/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Lokio/i;->C1()Ljava/io/OutputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v1, LV3/h$a;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, LV3/h$a;-><init>(LV3/h;Ljava/io/OutputStream;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lokio/b;->d(Ljava/io/OutputStream;)Lokio/E;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public final b()Lokhttp3/RequestBody;
    .locals 0

    .line 1
    iget-object p0, p0, LV3/h;->a:Lokhttp3/RequestBody;

    .line 2
    .line 3
    return-object p0
.end method

.method public contentLength()J
    .locals 4

    .line 1
    iget-wide v0, p0, LV3/h;->c:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LV3/h;->a:Lokhttp3/RequestBody;

    .line 10
    .line 11
    invoke-virtual {v0}, Lokhttp3/RequestBody;->contentLength()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, LV3/h;->c:J

    .line 16
    .line 17
    :cond_0
    iget-wide v0, p0, LV3/h;->c:J

    .line 18
    .line 19
    return-wide v0
.end method

.method public contentType()Lokhttp3/MediaType;
    .locals 0

    .line 1
    iget-object p0, p0, LV3/h;->a:Lokhttp3/RequestBody;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokhttp3/RequestBody;->contentType()Lokhttp3/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public writeTo(Lokio/i;)V
    .locals 1

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lokio/c;->a()Lokio/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, p1}, LV3/h;->c(Lokio/i;)Lokio/E;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Lokio/b;->a(Lokio/E;)Lokio/i;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, LV3/h;->contentLength()J

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LV3/h;->a:Lokhttp3/RequestBody;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lokhttp3/RequestBody;->writeTo(Lokio/i;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Lokio/i;->flush()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
