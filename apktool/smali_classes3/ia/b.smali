.class public Lia/b;
.super Lfa/r;


# instance fields
.field private a:Lfa/o;

.field private b:Lja/a;

.field private c:Lfa/u;

.field private d:Lfa/C;

.field private e:Lfa/b;


# direct methods
.method private constructor <init>(Lfa/B;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    invoke-virtual {p1}, Lfa/B;->A()Ljava/util/Enumeration;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lfa/o;->y(Ljava/lang/Object;)Lfa/o;

    move-result-object v0

    iput-object v0, p0, Lia/b;->a:Lfa/o;

    invoke-static {v0}, Lia/b;->q(Lfa/o;)I

    move-result v0

    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lja/a;->k(Ljava/lang/Object;)Lja/a;

    move-result-object v1

    iput-object v1, p0, Lia/b;->b:Lja/a;

    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    iput-object v1, p0, Lia/b;->c:Lfa/u;

    const/4 v1, -0x1

    :goto_0
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lfa/G;

    invoke-virtual {v2}, Lfa/G;->G()I

    move-result v3

    if-le v3, v1, :cond_3

    const/4 v1, 0x0

    if-eqz v3, :cond_2

    const/4 v4, 0x1

    if-ne v3, v4, :cond_1

    if-lt v0, v4, :cond_0

    invoke-static {v2, v1}, Lfa/b;->y(Lfa/G;Z)Lfa/b;

    move-result-object v1

    iput-object v1, p0, Lia/b;->e:Lfa/b;

    goto :goto_1

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "\'publicKey\' requires version v2(1) or later"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "unknown optional field in private key info"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {v2, v1}, Lfa/C;->x(Lfa/G;Z)Lfa/C;

    move-result-object v1

    iput-object v1, p0, Lia/b;->d:Lfa/C;

    :goto_1
    move v1, v3

    goto :goto_0

    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "invalid optional field in private key info"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    return-void
.end method

.method public constructor <init>(Lja/a;Lfa/e;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;[B)V

    return-void
.end method

.method public constructor <init>(Lja/a;Lfa/e;Lfa/C;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;[B)V

    return-void
.end method

.method public constructor <init>(Lja/a;Lfa/e;Lfa/C;[B)V
    .locals 1

    .line 4
    invoke-interface {p2}, Lfa/e;->b()Lfa/y;

    move-result-object p2

    const-string v0, "DER"

    invoke-virtual {p2, v0}, Lfa/r;->g(Ljava/lang/String;)[B

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p4}, Lia/b;-><init>(Lja/a;[BLfa/C;[B)V

    return-void
.end method

.method public constructor <init>(Lja/a;[BLfa/C;)V
    .locals 1

    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, p2, p3, v0}, Lia/b;-><init>(Lja/a;[BLfa/C;[B)V

    return-void
.end method

.method public constructor <init>(Lja/a;[BLfa/C;[B)V
    .locals 2

    .line 6
    invoke-direct {p0}, Lfa/r;-><init>()V

    new-instance v0, Lfa/o;

    if-eqz p4, :cond_0

    sget-object v1, Lub/b;->b:Ljava/math/BigInteger;

    goto :goto_0

    :cond_0
    sget-object v1, Lub/b;->a:Ljava/math/BigInteger;

    :goto_0
    invoke-direct {v0, v1}, Lfa/o;-><init>(Ljava/math/BigInteger;)V

    iput-object v0, p0, Lia/b;->a:Lfa/o;

    iput-object p1, p0, Lia/b;->b:Lja/a;

    new-instance p1, Lfa/n0;

    invoke-direct {p1, p2}, Lfa/n0;-><init>([B)V

    iput-object p1, p0, Lia/b;->c:Lfa/u;

    iput-object p3, p0, Lia/b;->d:Lfa/C;

    if-nez p4, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    new-instance p1, Lfa/e0;

    invoke-direct {p1, p4}, Lfa/e0;-><init>([B)V

    :goto_1
    iput-object p1, p0, Lia/b;->e:Lfa/b;

    return-void
.end method

.method public static k(Ljava/lang/Object;)Lia/b;
    .locals 1

    .line 1
    instance-of v0, p0, Lia/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lia/b;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, Lia/b;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Lia/b;-><init>(Lfa/B;)V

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

.method private static q(Lfa/o;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lfa/o;->D()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-gt p0, v0, :cond_0

    .line 9
    .line 10
    return p0

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "invalid version for private key info"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method


# virtual methods
.method public b()Lfa/y;
    .locals 4

    .line 1
    new-instance v0, Lfa/f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Lfa/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lia/b;->a:Lfa/o;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lia/b;->b:Lja/a;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lia/b;->c:Lfa/u;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lia/b;->d:Lfa/C;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    new-instance v3, Lfa/u0;

    .line 28
    .line 29
    invoke-direct {v3, v2, v2, v1}, Lfa/u0;-><init>(ZILfa/e;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v3}, Lfa/f;->a(Lfa/e;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p0, p0, Lia/b;->e:Lfa/b;

    .line 36
    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    new-instance v1, Lfa/u0;

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-direct {v1, v2, v3, p0}, Lfa/u0;-><init>(ZILfa/e;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    new-instance p0, Lfa/r0;

    .line 49
    .line 50
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 51
    .line 52
    .line 53
    return-object p0
.end method

.method public i()Lfa/C;
    .locals 0

    .line 1
    iget-object p0, p0, Lia/b;->d:Lfa/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()Lfa/u;
    .locals 1

    .line 1
    new-instance v0, Lfa/n0;

    .line 2
    .line 3
    iget-object p0, p0, Lia/b;->c:Lfa/u;

    .line 4
    .line 5
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, Lfa/n0;-><init>([B)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public m()Lja/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lia/b;->b:Lja/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public n()Lfa/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lia/b;->e:Lfa/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public r()Lfa/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lia/b;->c:Lfa/u;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lfa/y;->s([B)Lfa/y;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
