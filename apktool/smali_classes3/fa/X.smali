.class public Lfa/X;
.super Lfa/C;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/C;-><init>()V

    return-void
.end method

.method public constructor <init>(Lfa/f;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lfa/C;-><init>(Lfa/f;Z)V

    return-void
.end method

.method constructor <init>(Z[Lfa/e;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Lfa/C;-><init>(Z[Lfa/e;)V

    return-void
.end method


# virtual methods
.method k(Lfa/w;Z)V
    .locals 1

    .line 1
    const/16 v0, 0x31

    .line 2
    .line 3
    iget-object p0, p0, Lfa/C;->a:[Lfa/e;

    .line 4
    .line 5
    invoke-virtual {p1, p2, v0, p0}, Lfa/w;->r(ZI[Lfa/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method q(Z)I
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x3

    .line 6
    :goto_0
    iget-object v0, p0, Lfa/C;->a:[Lfa/e;

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_1
    if-ge v1, v0, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lfa/C;->a:[Lfa/e;

    .line 13
    .line 14
    aget-object v2, v2, v1

    .line 15
    .line 16
    invoke-interface {v2}, Lfa/e;->b()Lfa/y;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-virtual {v2, v3}, Lfa/y;->q(Z)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    add-int/2addr p1, v2

    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    return p1
.end method
