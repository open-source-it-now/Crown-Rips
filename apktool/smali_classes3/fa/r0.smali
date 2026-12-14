.class public Lfa/r0;
.super Lfa/B;


# instance fields
.field private c:I


# direct methods
.method public constructor <init>(Lfa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lfa/B;-><init>(Lfa/e;)V

    const/4 p1, -0x1

    iput p1, p0, Lfa/r0;->c:I

    return-void
.end method

.method public constructor <init>(Lfa/e;Lfa/e;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lfa/B;-><init>(Lfa/e;Lfa/e;)V

    const/4 p1, -0x1

    iput p1, p0, Lfa/r0;->c:I

    return-void
.end method

.method public constructor <init>(Lfa/f;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lfa/B;-><init>(Lfa/f;)V

    const/4 p1, -0x1

    iput p1, p0, Lfa/r0;->c:I

    return-void
.end method

.method constructor <init>([Lfa/e;Z)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lfa/B;-><init>([Lfa/e;Z)V

    const/4 p1, -0x1

    iput p1, p0, Lfa/r0;->c:I

    return-void
.end method

.method private I()I
    .locals 5

    .line 1
    iget v0, p0, Lfa/r0;->c:I

    .line 2
    .line 3
    if-gez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lfa/B;->a:[Lfa/e;

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    .line 12
    iget-object v3, p0, Lfa/B;->a:[Lfa/e;

    .line 13
    .line 14
    aget-object v3, v3, v1

    .line 15
    .line 16
    invoke-interface {v3}, Lfa/e;->b()Lfa/y;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Lfa/y;->t()Lfa/y;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v4, 0x1

    .line 25
    invoke-virtual {v3, v4}, Lfa/y;->q(Z)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    add-int/2addr v2, v3

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput v2, p0, Lfa/r0;->c:I

    .line 34
    .line 35
    :cond_1
    iget p0, p0, Lfa/r0;->c:I

    .line 36
    .line 37
    return p0
.end method


# virtual methods
.method C()Lfa/b;
    .locals 2

    .line 1
    new-instance v0, Lfa/e0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/B;->w()[Lfa/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lfa/P;->D([Lfa/b;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p0, v1}, Lfa/e0;-><init>([BZ)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method D()Lfa/i;
    .locals 1

    .line 1
    new-instance v0, Lfa/f0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lfa/f0;-><init>(Lfa/r0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method E()Lfa/u;
    .locals 1

    .line 1
    new-instance v0, Lfa/n0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/B;->x()[Lfa/u;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lfa/T;->A([Lfa/u;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0}, Lfa/n0;-><init>([B)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method G()Lfa/C;
    .locals 2

    .line 1
    new-instance v0, Lfa/G0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0}, Lfa/B;->H()[Lfa/e;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-direct {v0, v1, p0}, Lfa/G0;-><init>(Z[Lfa/e;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method k(Lfa/w;Z)V
    .locals 7

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Lfa/w;->s(ZI)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lfa/w;->d()Lfa/p0;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object v0, p0, Lfa/B;->a:[Lfa/e;

    .line 11
    .line 12
    array-length v0, v0

    .line 13
    iget v1, p0, Lfa/r0;->c:I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-gez v1, :cond_2

    .line 18
    .line 19
    const/16 v1, 0x10

    .line 20
    .line 21
    if-le v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    new-array v1, v0, [Lfa/y;

    .line 25
    .line 26
    move v4, v2

    .line 27
    move v5, v4

    .line 28
    :goto_0
    if-ge v4, v0, :cond_1

    .line 29
    .line 30
    iget-object v6, p0, Lfa/B;->a:[Lfa/e;

    .line 31
    .line 32
    aget-object v6, v6, v4

    .line 33
    .line 34
    invoke-interface {v6}, Lfa/e;->b()Lfa/y;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    invoke-virtual {v6}, Lfa/y;->t()Lfa/y;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    aput-object v6, v1, v4

    .line 43
    .line 44
    invoke-virtual {v6, v3}, Lfa/y;->q(Z)I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    add-int/2addr v5, v6

    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iput v5, p0, Lfa/r0;->c:I

    .line 53
    .line 54
    invoke-virtual {p1, v5}, Lfa/w;->k(I)V

    .line 55
    .line 56
    .line 57
    :goto_1
    if-ge v2, v0, :cond_3

    .line 58
    .line 59
    aget-object p0, v1, v2

    .line 60
    .line 61
    invoke-virtual {p0, p2, v3}, Lfa/y;->k(Lfa/w;Z)V

    .line 62
    .line 63
    .line 64
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    :goto_2
    invoke-direct {p0}, Lfa/r0;->I()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    invoke-virtual {p1, v1}, Lfa/w;->k(I)V

    .line 72
    .line 73
    .line 74
    :goto_3
    if-ge v2, v0, :cond_3

    .line 75
    .line 76
    iget-object p1, p0, Lfa/B;->a:[Lfa/e;

    .line 77
    .line 78
    aget-object p1, p1, v2

    .line 79
    .line 80
    invoke-interface {p1}, Lfa/e;->b()Lfa/y;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Lfa/y;->t()Lfa/y;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1, p2, v3}, Lfa/y;->k(Lfa/w;Z)V

    .line 89
    .line 90
    .line 91
    add-int/lit8 v2, v2, 0x1

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    return-void
.end method

.method q(Z)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/r0;->I()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p1, p0}, Lfa/w;->g(ZI)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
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
