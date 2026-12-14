.class public final LN6/a;
.super Lokhttp3/RequestBody;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lokhttp3/RequestBody;

.field private final b:LN6/b;


# direct methods
.method public constructor <init>(Lokhttp3/RequestBody;LN6/b;)V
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
    iput-object p1, p0, LN6/a;->a:Lokhttp3/RequestBody;

    .line 15
    .line 16
    iput-object p2, p0, LN6/a;->b:LN6/b;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    .line 1
    iget-object p0, p0, LN6/a;->a:Lokhttp3/RequestBody;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokhttp3/RequestBody;->contentLength()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public contentType()Lokhttp3/MediaType;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/a;->a:Lokhttp3/RequestBody;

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
    .locals 2

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LN6/c;

    .line 7
    .line 8
    iget-object v1, p0, LN6/a;->b:LN6/b;

    .line 9
    .line 10
    invoke-direct {v0, p1, p0, v1}, LN6/c;-><init>(Lokio/E;Lokhttp3/RequestBody;LN6/b;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lokio/s;->c(Lokio/E;)Lokio/i;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p0, p0, LN6/a;->a:Lokhttp3/RequestBody;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lokhttp3/RequestBody;->writeTo(Lokio/i;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Lokio/i;->flush()V

    .line 23
    .line 24
    .line 25
    return-void
.end method
