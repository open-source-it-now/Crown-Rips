.class final LN6/k$d;
.super Lokhttp3/ResponseBody;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation


# instance fields
.field private final a:Lokhttp3/ResponseBody;

.field private final b:LN6/k$c;

.field private c:Lokio/j;


# direct methods
.method public constructor <init>(Lokhttp3/ResponseBody;LN6/k$c;)V
    .locals 1

    .line 1
    const-string v0, "progressListener"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lokhttp3/ResponseBody;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LN6/k$d;->a:Lokhttp3/ResponseBody;

    .line 10
    .line 11
    iput-object p2, p0, LN6/k$d;->b:LN6/k$c;

    .line 12
    .line 13
    return-void
.end method

.method public static final synthetic c(LN6/k$d;)LN6/k$c;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/k$d;->b:LN6/k$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LN6/k$d;)Lokhttp3/ResponseBody;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/k$d;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    return-object p0
.end method

.method private final h(Lokio/F;)Lokio/F;
    .locals 1

    .line 1
    new-instance v0, LN6/k$d$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, LN6/k$d$a;-><init>(Lokio/F;LN6/k$d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    .line 1
    iget-object p0, p0, LN6/k$d;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-wide/16 v0, -0x1

    .line 11
    .line 12
    return-wide v0
.end method

.method public contentType()Lokhttp3/MediaType;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/k$d;->a:Lokhttp3/ResponseBody;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public source()Lokio/j;
    .locals 1

    .line 1
    iget-object v0, p0, LN6/k$d;->c:Lokio/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LN6/k$d;->a:Lokhttp3/ResponseBody;

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->source()Lokio/j;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-direct {p0, v0}, LN6/k$d;->h(Lokio/F;)Lokio/F;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lokio/s;->d(Lokio/F;)Lokio/j;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    return-object v0
.end method
