.class public Lfa/n0;
.super Lfa/u;


# direct methods
.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lfa/u;-><init>([B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static A(Lfa/w;Z[BII)V
    .locals 6

    .line 1
    const/4 v2, 0x4

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move-object v3, p2

    .line 5
    move v4, p3

    .line 6
    move v5, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lfa/w;->p(ZI[BII)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method static C(ZI)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lfa/w;->g(ZI)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method k(Lfa/w;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    iget-object p0, p0, Lfa/u;->a:[B

    .line 3
    .line 4
    invoke-virtual {p1, p2, v0, p0}, Lfa/w;->o(ZI[B)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method l()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method q(Z)I
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/u;->a:[B

    .line 2
    .line 3
    array-length p0, p0

    .line 4
    invoke-static {p1, p0}, Lfa/w;->g(ZI)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method t()Lfa/y;
    .locals 0

    .line 1
    return-object p0
.end method

.method u()Lfa/y;
    .locals 0

    .line 1
    return-object p0
.end method
