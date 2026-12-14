.class public final LV3/i$a;
.super Lokio/n;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV3/i;->j(Lokio/F;)Lokio/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LV3/i;


# direct methods
.method constructor <init>(Lokio/F;LV3/i;)V
    .locals 0

    .line 1
    iput-object p2, p0, LV3/i$a;->a:LV3/i;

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
    .locals 8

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
    iget-object p0, p0, LV3/i$a;->a:LV3/i;

    .line 11
    .line 12
    const-wide/16 v0, -0x1

    .line 13
    .line 14
    cmp-long p3, p1, v0

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    invoke-static {p0}, LV3/i;->h(LV3/i;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    add-long/2addr v0, p1

    .line 23
    invoke-static {p0, v0, v1}, LV3/i;->i(LV3/i;J)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-static {p0}, LV3/i;->c(LV3/i;)LV3/g;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {p0}, LV3/i;->h(LV3/i;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    invoke-static {p0}, LV3/i;->g(LV3/i;)Lokhttp3/ResponseBody;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 39
    .line 40
    .line 41
    move-result-wide v5

    .line 42
    if-nez p3, :cond_1

    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    :goto_0
    move v7, p0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 p0, 0x0

    .line 48
    goto :goto_0

    .line 49
    :goto_1
    invoke-interface/range {v2 .. v7}, LV3/g;->a(JJZ)V

    .line 50
    .line 51
    .line 52
    return-wide p1
.end method
