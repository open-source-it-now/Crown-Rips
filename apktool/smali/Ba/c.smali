.class public LBa/c;
.super Lfa/r;


# instance fields
.field private a:I

.field private b:[B

.field private c:[B

.field private d:[B

.field private e:LBa/d;


# direct methods
.method public constructor <init>(I[B[B[BLBa/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    iput p1, p0, LBa/c;->a:I

    iput-object p2, p0, LBa/c;->b:[B

    iput-object p3, p0, LBa/c;->c:[B

    iput-object p4, p0, LBa/c;->d:[B

    iput-object p5, p0, LBa/c;->e:LBa/d;

    return-void
.end method

.method private constructor <init>(Lfa/B;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Lfa/r;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/o;->y(Ljava/lang/Object;)Lfa/o;

    move-result-object v0

    invoke-virtual {v0}, Lfa/o;->D()I

    move-result v0

    iput v0, p0, LBa/c;->a:I

    if-nez v0, :cond_1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v0}, Lub/a;->f([B)[B

    move-result-object v0

    iput-object v0, p0, LBa/c;->b:[B

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v0}, Lub/a;->f([B)[B

    move-result-object v0

    iput-object v0, p0, LBa/c;->c:[B

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v0}, Lub/a;->f([B)[B

    move-result-object v0

    iput-object v0, p0, LBa/c;->d:[B

    invoke-virtual {p1}, Lfa/B;->size()I

    move-result v0

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object p1

    invoke-static {p1}, LBa/d;->k(Ljava/lang/Object;)LBa/d;

    move-result-object p1

    iput-object p1, p0, LBa/c;->e:LBa/d;

    :cond_0
    return-void

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "unrecognized version"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static l(Ljava/lang/Object;)LBa/c;
    .locals 1

    .line 1
    instance-of v0, p0, LBa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LBa/c;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, LBa/c;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, LBa/c;-><init>(Lfa/B;)V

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
    iget v2, p0, LBa/c;->a:I

    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    invoke-direct {v1, v2, v3}, Lfa/o;-><init>(J)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lfa/n0;

    .line 18
    .line 19
    iget-object v2, p0, LBa/c;->b:[B

    .line 20
    .line 21
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lfa/n0;

    .line 28
    .line 29
    iget-object v2, p0, LBa/c;->c:[B

    .line 30
    .line 31
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 35
    .line 36
    .line 37
    new-instance v1, Lfa/n0;

    .line 38
    .line 39
    iget-object v2, p0, LBa/c;->d:[B

    .line 40
    .line 41
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, LBa/c;->e:LBa/d;

    .line 48
    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    new-instance v1, LBa/d;

    .line 52
    .line 53
    invoke-virtual {p0}, LBa/d;->i()[B

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-direct {v1, p0}, LBa/d;-><init>([B)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    new-instance p0, Lfa/r0;

    .line 64
    .line 65
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method

.method public i()[B
    .locals 0

    .line 1
    iget-object p0, p0, LBa/c;->d:[B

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

.method public k()[B
    .locals 0

    .line 1
    iget-object p0, p0, LBa/c;->c:[B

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

.method public m()LBa/d;
    .locals 0

    .line 1
    iget-object p0, p0, LBa/c;->e:LBa/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public n()[B
    .locals 0

    .line 1
    iget-object p0, p0, LBa/c;->b:[B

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
