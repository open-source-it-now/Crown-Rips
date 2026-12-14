.class public final LN6/k$d$a;
.super Lokio/n;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN6/k$d;->h(Lokio/F;)Lokio/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private a:J

.field final synthetic b:LN6/k$d;


# direct methods
.method constructor <init>(Lokio/F;LN6/k$d;)V
    .locals 0

    .line 1
    iput-object p2, p0, LN6/k$d$a;->b:LN6/k$d;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lokio/n;-><init>(Lokio/F;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public read(Lokio/h;J)J
    .locals 10

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lokio/n;->read(Lokio/h;J)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iget-wide v0, p0, LN6/k$d$a;->a:J

    .line 11
    .line 12
    const-wide/16 v2, -0x1

    .line 13
    .line 14
    cmp-long p3, p1, v2

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    move-wide v4, p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    :goto_0
    add-long/2addr v0, v4

    .line 23
    iput-wide v0, p0, LN6/k$d$a;->a:J

    .line 24
    .line 25
    iget-object v0, p0, LN6/k$d$a;->b:LN6/k$d;

    .line 26
    .line 27
    invoke-static {v0}, LN6/k$d;->c(LN6/k$d;)LN6/k$c;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    iget-wide v5, p0, LN6/k$d$a;->a:J

    .line 32
    .line 33
    iget-object p0, p0, LN6/k$d$a;->b:LN6/k$d;

    .line 34
    .line 35
    invoke-static {p0}, LN6/k$d;->g(LN6/k$d;)Lokhttp3/ResponseBody;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    :cond_1
    move-wide v7, v2

    .line 46
    if-nez p3, :cond_2

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    :goto_1
    move v9, p0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/4 p0, 0x0

    .line 52
    goto :goto_1

    .line 53
    :goto_2
    invoke-interface/range {v4 .. v9}, LN6/k$c;->a(JJZ)V

    .line 54
    .line 55
    .line 56
    return-wide p1
.end method
