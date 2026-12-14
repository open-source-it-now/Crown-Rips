.class final Lexpo/modules/filesystem/b;
.super Lokhttp3/RequestBody;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lokhttp3/RequestBody;

.field private final b:Lkotlin/jvm/functions/Function2;

.field private final c:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Lokhttp3/RequestBody;Lkotlin/jvm/functions/Function2;)V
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
    iput-object p1, p0, Lexpo/modules/filesystem/b;->a:Lokhttp3/RequestBody;

    .line 15
    .line 16
    iput-object p2, p0, Lexpo/modules/filesystem/b;->b:Lkotlin/jvm/functions/Function2;

    .line 17
    .line 18
    new-instance p1, Lexpo/modules/filesystem/a;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Lexpo/modules/filesystem/a;-><init>(Lexpo/modules/filesystem/b;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lexpo/modules/filesystem/b;->c:Lkotlin/Lazy;

    .line 28
    .line 29
    return-void
.end method

.method public static synthetic a(Lexpo/modules/filesystem/b;)J
    .locals 2

    .line 1
    invoke-static {p0}, Lexpo/modules/filesystem/b;->b(Lexpo/modules/filesystem/b;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private static final b(Lexpo/modules/filesystem/b;)J
    .locals 2

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/b;->a:Lokhttp3/RequestBody;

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

.method private final c()J
    .locals 2

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/b;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lexpo/modules/filesystem/b;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public contentType()Lokhttp3/MediaType;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/filesystem/b;->a:Lokhttp3/RequestBody;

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
    .locals 4

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lexpo/modules/filesystem/c;

    .line 7
    .line 8
    invoke-direct {p0}, Lexpo/modules/filesystem/b;->c()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iget-object v3, p0, Lexpo/modules/filesystem/b;->b:Lkotlin/jvm/functions/Function2;

    .line 13
    .line 14
    invoke-direct {v0, p1, v1, v2, v3}, Lexpo/modules/filesystem/c;-><init>(Lokio/E;JLkotlin/jvm/functions/Function2;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lokio/s;->c(Lokio/E;)Lokio/i;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p0, p0, Lexpo/modules/filesystem/b;->a:Lokhttp3/RequestBody;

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
