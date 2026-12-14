.class public Lna/g;
.super Lna/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lla/d;->p:Lla/d;

    invoke-direct {p0, v0}, Lna/g;-><init>(Lla/d;)V

    return-void
.end method

.method public constructor <init>(Lla/d;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lna/c;-><init>(Lla/d;)V

    invoke-virtual {p0}, Lna/g;->r()Lla/c;

    move-result-object p1

    invoke-static {p1}, Lla/g;->a(Lla/c;)V

    invoke-virtual {p0}, Lna/g;->q()V

    return-void
.end method


# virtual methods
.method public a([BI)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lna/c;->m()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lna/c;->f:J

    .line 5
    .line 6
    invoke-static {v0, v1, p1, p2}, Lub/g;->h(J[BI)V

    .line 7
    .line 8
    .line 9
    iget-wide v0, p0, Lna/c;->g:J

    .line 10
    .line 11
    add-int/lit8 v2, p2, 0x8

    .line 12
    .line 13
    invoke-static {v0, v1, p1, v2}, Lub/g;->h(J[BI)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p0, Lna/c;->h:J

    .line 17
    .line 18
    add-int/lit8 v2, p2, 0x10

    .line 19
    .line 20
    invoke-static {v0, v1, p1, v2}, Lub/g;->h(J[BI)V

    .line 21
    .line 22
    .line 23
    iget-wide v0, p0, Lna/c;->i:J

    .line 24
    .line 25
    add-int/lit8 v2, p2, 0x18

    .line 26
    .line 27
    invoke-static {v0, v1, p1, v2}, Lub/g;->h(J[BI)V

    .line 28
    .line 29
    .line 30
    iget-wide v0, p0, Lna/c;->j:J

    .line 31
    .line 32
    add-int/lit8 v2, p2, 0x20

    .line 33
    .line 34
    invoke-static {v0, v1, p1, v2}, Lub/g;->h(J[BI)V

    .line 35
    .line 36
    .line 37
    iget-wide v0, p0, Lna/c;->k:J

    .line 38
    .line 39
    add-int/lit8 v2, p2, 0x28

    .line 40
    .line 41
    invoke-static {v0, v1, p1, v2}, Lub/g;->h(J[BI)V

    .line 42
    .line 43
    .line 44
    iget-wide v0, p0, Lna/c;->l:J

    .line 45
    .line 46
    add-int/lit8 v2, p2, 0x30

    .line 47
    .line 48
    invoke-static {v0, v1, p1, v2}, Lub/g;->h(J[BI)V

    .line 49
    .line 50
    .line 51
    iget-wide v0, p0, Lna/c;->m:J

    .line 52
    .line 53
    add-int/lit8 p2, p2, 0x38

    .line 54
    .line 55
    invoke-static {v0, v1, p1, p2}, Lub/g;->h(J[BI)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lna/g;->q()V

    .line 59
    .line 60
    .line 61
    const/16 p0, 0x40

    .line 62
    .line 63
    return p0
.end method

.method public d()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SHA-512"

    .line 2
    .line 3
    return-object p0
.end method

.method public e()I
    .locals 0

    .line 1
    const/16 p0, 0x40

    .line 2
    .line 3
    return p0
.end method

.method public q()V
    .locals 2

    .line 1
    invoke-super {p0}, Lna/c;->q()V

    .line 2
    .line 3
    .line 4
    const-wide v0, 0x6a09e667f3bcc908L    # 6.344059688352415E202

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v0, p0, Lna/c;->f:J

    .line 10
    .line 11
    const-wide v0, -0x4498517a7b3558c5L    # -1.5671250923562117E-22

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    iput-wide v0, p0, Lna/c;->g:J

    .line 17
    .line 18
    const-wide v0, 0x3c6ef372fe94f82bL    # 1.342284505169847E-17

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    iput-wide v0, p0, Lna/c;->h:J

    .line 24
    .line 25
    const-wide v0, -0x5ab00ac5a0e2c90fL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    iput-wide v0, p0, Lna/c;->i:J

    .line 31
    .line 32
    const-wide v0, 0x510e527fade682d1L    # 2.876275032471325E82

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    iput-wide v0, p0, Lna/c;->j:J

    .line 38
    .line 39
    const-wide v0, -0x64fa9773d4c193e1L

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    iput-wide v0, p0, Lna/c;->k:J

    .line 45
    .line 46
    const-wide v0, 0x1f83d9abfb41bd6bL    # 7.229011495228878E-157

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    iput-wide v0, p0, Lna/c;->l:J

    .line 52
    .line 53
    const-wide v0, 0x5be0cd19137e2179L    # 3.816167663240759E134

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    iput-wide v0, p0, Lna/c;->m:J

    .line 59
    .line 60
    return-void
.end method

.method protected r()Lla/c;
    .locals 2

    .line 1
    const/16 v0, 0x100

    .line 2
    .line 3
    iget-object v1, p0, Lna/c;->a:Lla/d;

    .line 4
    .line 5
    invoke-static {p0, v0, v1}, Lna/i;->a(Lla/j;ILla/d;)Lla/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
