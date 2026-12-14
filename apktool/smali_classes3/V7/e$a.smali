.class public final LV7/e$a;
.super Lokio/n;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV7/e;->o(Lokio/F;)Lokio/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private a:J

.field final synthetic b:LV7/e;


# direct methods
.method constructor <init>(Lokio/F;LV7/e;)V
    .locals 0

    .line 1
    iput-object p2, p0, LV7/e$a;->b:LV7/e;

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
    .locals 4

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
    iget-wide v0, p0, LV7/e$a;->a:J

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
    move-wide v2, p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-wide/16 v2, 0x0

    .line 21
    .line 22
    :goto_0
    add-long/2addr v0, v2

    .line 23
    iput-wide v0, p0, LV7/e$a;->a:J

    .line 24
    .line 25
    iget-object p3, p0, LV7/e$a;->b:LV7/e;

    .line 26
    .line 27
    invoke-static {p3}, LV7/e;->g(LV7/e;)LV7/c;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    iget-wide v0, p0, LV7/e$a;->a:J

    .line 32
    .line 33
    iget-object p0, p0, LV7/e$a;->b:LV7/e;

    .line 34
    .line 35
    invoke-static {p0}, LV7/e;->h(LV7/e;)Lokhttp3/ResponseBody;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->contentLength()J

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    invoke-interface {p3, v0, v1, v2, v3}, LV7/c;->c(JJ)V

    .line 44
    .line 45
    .line 46
    return-wide p1
.end method
