.class public LBa/f;
.super Lfa/r;


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Lsb/a;

.field private final d:Lja/a;


# direct methods
.method public constructor <init>(IILsb/a;Lja/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    iput p1, p0, LBa/f;->a:I

    iput p2, p0, LBa/f;->b:I

    new-instance p1, Lsb/a;

    invoke-virtual {p3}, Lsb/a;->c()[B

    move-result-object p2

    invoke-direct {p1, p2}, Lsb/a;-><init>([B)V

    iput-object p1, p0, LBa/f;->c:Lsb/a;

    iput-object p4, p0, LBa/f;->d:Lja/a;

    return-void
.end method

.method private constructor <init>(Lfa/B;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Lfa/r;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    check-cast v0, Lfa/o;

    invoke-virtual {v0}, Lfa/o;->D()I

    move-result v0

    iput v0, p0, LBa/f;->a:I

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    check-cast v0, Lfa/o;

    invoke-virtual {v0}, Lfa/o;->D()I

    move-result v0

    iput v0, p0, LBa/f;->b:I

    new-instance v0, Lsb/a;

    const/4 v1, 0x2

    invoke-virtual {p1, v1}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    check-cast v1, Lfa/u;

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v1

    invoke-direct {v0, v1}, Lsb/a;-><init>([B)V

    iput-object v0, p0, LBa/f;->c:Lsb/a;

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object p1

    invoke-static {p1}, Lja/a;->k(Ljava/lang/Object;)Lja/a;

    move-result-object p1

    iput-object p1, p0, LBa/f;->d:Lja/a;

    return-void
.end method

.method public static l(Ljava/lang/Object;)LBa/f;
    .locals 1

    .line 1
    instance-of v0, p0, LBa/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LBa/f;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, LBa/f;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, LBa/f;-><init>(Lfa/B;)V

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
    iget v2, p0, LBa/f;->a:I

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
    iget v2, p0, LBa/f;->b:I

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
    iget-object v2, p0, LBa/f;->c:Lsb/a;

    .line 31
    .line 32
    invoke-virtual {v2}, Lsb/a;->c()[B

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, LBa/f;->d:Lja/a;

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Lfa/f;->a(Lfa/e;)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Lfa/r0;

    .line 48
    .line 49
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 50
    .line 51
    .line 52
    return-object p0
.end method

.method public i()Lja/a;
    .locals 0

    .line 1
    iget-object p0, p0, LBa/f;->d:Lja/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public k()Lsb/a;
    .locals 0

    .line 1
    iget-object p0, p0, LBa/f;->c:Lsb/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()I
    .locals 0

    .line 1
    iget p0, p0, LBa/f;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public n()I
    .locals 0

    .line 1
    iget p0, p0, LBa/f;->b:I

    .line 2
    .line 3
    return p0
.end method
