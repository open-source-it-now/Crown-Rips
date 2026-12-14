.class public Lfa/u0;
.super Lfa/G;


# direct methods
.method constructor <init>(IIILfa/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lfa/G;-><init>(IIILfa/e;)V

    return-void
.end method

.method public constructor <init>(ZILfa/e;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lfa/G;-><init>(ZILfa/e;)V

    return-void
.end method


# virtual methods
.method J(Lfa/y;)Lfa/B;
    .locals 0

    .line 1
    new-instance p0, Lfa/r0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lfa/r0;-><init>(Lfa/e;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method k(Lfa/w;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lfa/G;->d:Lfa/e;

    .line 2
    .line 3
    invoke-interface {v0}, Lfa/e;->b()Lfa/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lfa/y;->t()Lfa/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lfa/G;->I()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz p2, :cond_2

    .line 17
    .line 18
    iget p2, p0, Lfa/G;->b:I

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lfa/y;->l()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    :cond_0
    or-int/lit8 p2, p2, 0x20

    .line 29
    .line 30
    :cond_1
    iget p0, p0, Lfa/G;->c:I

    .line 31
    .line 32
    invoke-virtual {p1, v2, p2, p0}, Lfa/w;->t(ZII)V

    .line 33
    .line 34
    .line 35
    :cond_2
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Lfa/y;->q(Z)I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-virtual {p1, p0}, Lfa/w;->k(I)V

    .line 42
    .line 43
    .line 44
    :cond_3
    invoke-virtual {p1}, Lfa/w;->d()Lfa/p0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v0, p0, v1}, Lfa/y;->k(Lfa/w;Z)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method l()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lfa/G;->I()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lfa/G;->d:Lfa/e;

    .line 8
    .line 9
    invoke-interface {p0}, Lfa/e;->b()Lfa/y;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lfa/y;->t()Lfa/y;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Lfa/y;->l()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method q(Z)I
    .locals 2

    .line 1
    iget-object v0, p0, Lfa/G;->d:Lfa/e;

    .line 2
    .line 3
    invoke-interface {v0}, Lfa/e;->b()Lfa/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lfa/y;->t()Lfa/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lfa/G;->I()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Lfa/y;->q(Z)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {v0}, Lfa/w;->f(I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/2addr v0, v1

    .line 26
    :cond_0
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget p0, p0, Lfa/G;->c:I

    .line 29
    .line 30
    invoke-static {p0}, Lfa/w;->h(I)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    :goto_0
    add-int/2addr v0, p0

    .line 37
    return v0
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
