.class final LV7/e;
.super Lokhttp3/ResponseBody;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lokhttp3/ResponseBody;

.field private final b:LV7/c;

.field private final c:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Lokhttp3/ResponseBody;LV7/c;)V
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
    iput-object p1, p0, LV7/e;->a:Lokhttp3/ResponseBody;

    .line 15
    .line 16
    iput-object p2, p0, LV7/e;->b:LV7/c;

    .line 17
    .line 18
    new-instance p1, LV7/d;

    .line 19
    .line 20
    invoke-direct {p1, p0}, LV7/d;-><init>(LV7/e;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LV7/e;->c:Lkotlin/Lazy;

    .line 28
    .line 29
    return-void
.end method

.method public static synthetic c(LV7/e;)Lokio/j;
    .locals 0

    .line 1
    invoke-static {p0}, LV7/e;->i(LV7/e;)Lokio/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(LV7/e;)LV7/c;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/e;->b:LV7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LV7/e;)Lokhttp3/ResponseBody;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/e;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final i(LV7/e;)Lokio/j;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/e;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->source()Lokio/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, LV7/e;->o(Lokio/F;)Lokio/F;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lokio/s;->d(Lokio/F;)Lokio/j;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final j()Lokio/j;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/e;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lokio/j;

    .line 8
    .line 9
    return-object p0
.end method

.method private final o(Lokio/F;)Lokio/F;
    .locals 1

    .line 1
    new-instance v0, LV7/e$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, LV7/e$a;-><init>(Lokio/F;LV7/e;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    .line 1
    iget-object p0, p0, LV7/e;->a:Lokhttp3/ResponseBody;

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
    iget-object p0, p0, LV7/e;->a:Lokhttp3/ResponseBody;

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

.method public source()Lokio/j;
    .locals 0

    .line 1
    invoke-direct {p0}, LV7/e;->j()Lokio/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
