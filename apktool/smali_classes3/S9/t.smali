.class public final LS9/t;
.super LT9/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field public a:J

.field public b:Lo8/c;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LT9/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, LS9/t;->a:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, LS9/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS9/t;->c(LS9/r;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public bridge synthetic b(Ljava/lang/Object;)[Lo8/c;
    .locals 0

    .line 1
    check-cast p1, LS9/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS9/t;->d(LS9/r;)[Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public c(LS9/r;)Z
    .locals 4

    .line 1
    iget-wide v0, p0, LS9/t;->a:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p1}, LS9/r;->W()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, LS9/t;->a:J

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public d(LS9/r;)[Lo8/c;
    .locals 4

    .line 1
    iget-wide v0, p0, LS9/t;->a:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    iput-wide v2, p0, LS9/t;->a:J

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    iput-object v2, p0, LS9/t;->b:Lo8/c;

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, LS9/r;->V(J)[Lo8/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
