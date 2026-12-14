.class public final LV3/i;
.super Lokhttp3/ResponseBody;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lokhttp3/ResponseBody;

.field private final b:LV3/g;

.field private c:Lokio/j;

.field private d:J


# direct methods
.method public constructor <init>(Lokhttp3/ResponseBody;LV3/g;)V
    .locals 1

    .line 1
    const-string v0, "responseBody"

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
    invoke-direct {p0}, Lokhttp3/ResponseBody;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LV3/i;->a:Lokhttp3/ResponseBody;

    .line 15
    .line 16
    iput-object p2, p0, LV3/i;->b:LV3/g;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(LV3/i;)LV3/g;
    .locals 0

    .line 1
    iget-object p0, p0, LV3/i;->b:LV3/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LV3/i;)Lokhttp3/ResponseBody;
    .locals 0

    .line 1
    iget-object p0, p0, LV3/i;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LV3/i;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/i;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic i(LV3/i;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LV3/i;->d:J

    .line 2
    .line 3
    return-void
.end method

.method private final j(Lokio/F;)Lokio/F;
    .locals 1

    .line 1
    new-instance v0, LV3/i$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, LV3/i$a;-><init>(Lokio/F;LV3/i;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    .line 1
    iget-object p0, p0, LV3/i;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->contentLength()J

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
    iget-object p0, p0, LV3/i;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final o()J
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/i;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public source()Lokio/j;
    .locals 2

    .line 1
    iget-object v0, p0, LV3/i;->c:Lokio/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lokio/c;->a()Lokio/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LV3/i;->a:Lokhttp3/ResponseBody;

    .line 10
    .line 11
    invoke-virtual {v1}, Lokhttp3/ResponseBody;->source()Lokio/j;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {p0, v1}, LV3/i;->j(Lokio/F;)Lokio/F;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lokio/b;->b(Lokio/F;)Lokio/j;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LV3/i;->c:Lokio/j;

    .line 24
    .line 25
    :cond_0
    iget-object p0, p0, LV3/i;->c:Lokio/j;

    .line 26
    .line 27
    if-nez p0, :cond_1

    .line 28
    .line 29
    const-string p0, "bufferedSource"

    .line 30
    .line 31
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    :cond_1
    return-object p0
.end method
