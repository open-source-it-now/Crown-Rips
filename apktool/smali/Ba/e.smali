.class public LBa/e;
.super Lfa/r;


# instance fields
.field private a:I

.field private b:I

.field private c:[B

.field private d:[B

.field private e:[B

.field private f:Lja/a;


# direct methods
.method public constructor <init>(IILsb/b;Lsb/i;Lsb/h;Lja/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    iput p1, p0, LBa/e;->a:I

    iput p2, p0, LBa/e;->b:I

    invoke-virtual {p3}, Lsb/b;->e()[B

    move-result-object p1

    iput-object p1, p0, LBa/e;->c:[B

    invoke-virtual {p4}, Lsb/i;->h()[B

    move-result-object p1

    iput-object p1, p0, LBa/e;->d:[B

    invoke-virtual {p5}, Lsb/h;->a()[B

    move-result-object p1

    iput-object p1, p0, LBa/e;->e:[B

    iput-object p6, p0, LBa/e;->f:Lja/a;

    return-void
.end method

.method private constructor <init>(Lfa/B;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lfa/r;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    check-cast v0, Lfa/o;

    invoke-virtual {v0}, Lfa/o;->D()I

    move-result v0

    iput v0, p0, LBa/e;->a:I

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    check-cast v0, Lfa/o;

    invoke-virtual {v0}, Lfa/o;->D()I

    move-result v0

    iput v0, p0, LBa/e;->b:I

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    check-cast v0, Lfa/u;

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    iput-object v0, p0, LBa/e;->c:[B

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    check-cast v0, Lfa/u;

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    iput-object v0, p0, LBa/e;->d:[B

    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    check-cast v0, Lfa/u;

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    iput-object v0, p0, LBa/e;->e:[B

    const/4 v0, 0x5

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object p1

    invoke-static {p1}, Lja/a;->k(Ljava/lang/Object;)Lja/a;

    move-result-object p1

    iput-object p1, p0, LBa/e;->f:Lja/a;

    return-void
.end method

.method public static m(Ljava/lang/Object;)LBa/e;
    .locals 1

    .line 1
    instance-of v0, p0, LBa/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LBa/e;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, LBa/e;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, LBa/e;-><init>(Lfa/B;)V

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
    iget v2, p0, LBa/e;->a:I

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
    new-instance v1, Lfa/o;

    .line 18
    .line 19
    iget v2, p0, LBa/e;->b:I

    .line 20
    .line 21
    int-to-long v2, v2

    .line 22
    invoke-direct {v1, v2, v3}, Lfa/o;-><init>(J)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Lfa/n0;

    .line 29
    .line 30
    iget-object v2, p0, LBa/e;->c:[B

    .line 31
    .line 32
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lfa/n0;

    .line 39
    .line 40
    iget-object v2, p0, LBa/e;->d:[B

    .line 41
    .line 42
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lfa/n0;

    .line 49
    .line 50
    iget-object v2, p0, LBa/e;->e:[B

    .line 51
    .line 52
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, LBa/e;->f:Lja/a;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Lfa/f;->a(Lfa/e;)V

    .line 61
    .line 62
    .line 63
    new-instance p0, Lfa/r0;

    .line 64
    .line 65
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method

.method public i()Lja/a;
    .locals 0

    .line 1
    iget-object p0, p0, LBa/e;->f:Lja/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public k()Lsb/b;
    .locals 1

    .line 1
    new-instance v0, Lsb/b;

    .line 2
    .line 3
    iget-object p0, p0, LBa/e;->c:[B

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lsb/b;-><init>([B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public l()Lsb/i;
    .locals 2

    .line 1
    new-instance v0, Lsb/i;

    .line 2
    .line 3
    invoke-virtual {p0}, LBa/e;->k()Lsb/b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object p0, p0, LBa/e;->d:[B

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Lsb/i;-><init>(Lsb/b;[B)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public n()I
    .locals 0

    .line 1
    iget p0, p0, LBa/e;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public q()I
    .locals 0

    .line 1
    iget p0, p0, LBa/e;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public r()Lsb/h;
    .locals 1

    .line 1
    new-instance v0, Lsb/h;

    .line 2
    .line 3
    iget-object p0, p0, LBa/e;->e:[B

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lsb/h;-><init>([B)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
