.class public LBa/p;
.super Lfa/r;


# instance fields
.field private final a:[B

.field private final b:[B


# direct methods
.method private constructor <init>(Lfa/B;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/o;->y(Ljava/lang/Object;)Lfa/o;

    move-result-object v1

    invoke-virtual {v1, v0}, Lfa/o;->A(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v0}, Lub/a;->f([B)[B

    move-result-object v0

    iput-object v0, p0, LBa/p;->a:[B

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object p1

    invoke-static {p1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object p1

    invoke-virtual {p1}, Lfa/u;->z()[B

    move-result-object p1

    invoke-static {p1}, Lub/a;->f([B)[B

    move-result-object p1

    iput-object p1, p0, LBa/p;->b:[B

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "unknown version of sequence"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>([B[B)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lfa/r;-><init>()V

    invoke-static {p1}, Lub/a;->f([B)[B

    move-result-object p1

    iput-object p1, p0, LBa/p;->a:[B

    invoke-static {p2}, Lub/a;->f([B)[B

    move-result-object p1

    iput-object p1, p0, LBa/p;->b:[B

    return-void
.end method

.method public static i(Ljava/lang/Object;)LBa/p;
    .locals 1

    .line 1
    instance-of v0, p0, LBa/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LBa/p;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, LBa/p;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, LBa/p;-><init>(Lfa/B;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method


# virtual methods
.method public b()Lfa/y;
    .locals 4

    .line 1
    new-instance v0, Lfa/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lfa/f;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lfa/o;

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    invoke-direct {v1, v2, v3}, Lfa/o;-><init>(J)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lfa/n0;

    .line 17
    .line 18
    iget-object v2, p0, LBa/p;->a:[B

    .line 19
    .line 20
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lfa/n0;

    .line 27
    .line 28
    iget-object p0, p0, LBa/p;->b:[B

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lfa/n0;-><init>([B)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 34
    .line 35
    .line 36
    new-instance p0, Lfa/r0;

    .line 37
    .line 38
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 39
    .line 40
    .line 41
    return-object p0
.end method

.method public k()[B
    .locals 0

    .line 1
    iget-object p0, p0, LBa/p;->a:[B

    .line 2
    .line 3
    invoke-static {p0}, Lub/a;->f([B)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public l()[B
    .locals 0

    .line 1
    iget-object p0, p0, LBa/p;->b:[B

    .line 2
    .line 3
    invoke-static {p0}, Lub/a;->f([B)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
