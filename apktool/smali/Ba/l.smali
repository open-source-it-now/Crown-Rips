.class public LBa/l;
.super Lfa/r;


# instance fields
.field private final a:Lfa/o;

.field private final b:I

.field private final c:I

.field private final d:Lja/a;


# direct methods
.method public constructor <init>(IILja/a;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    new-instance v0, Lfa/o;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lfa/o;-><init>(J)V

    iput-object v0, p0, LBa/l;->a:Lfa/o;

    iput p1, p0, LBa/l;->b:I

    iput p2, p0, LBa/l;->c:I

    iput-object p3, p0, LBa/l;->d:Lja/a;

    return-void
.end method

.method private constructor <init>(Lfa/B;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lfa/r;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/o;->y(Ljava/lang/Object;)Lfa/o;

    move-result-object v0

    iput-object v0, p0, LBa/l;->a:Lfa/o;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/o;->y(Ljava/lang/Object;)Lfa/o;

    move-result-object v0

    invoke-virtual {v0}, Lfa/o;->D()I

    move-result v0

    iput v0, p0, LBa/l;->b:I

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/o;->y(Ljava/lang/Object;)Lfa/o;

    move-result-object v0

    invoke-virtual {v0}, Lfa/o;->D()I

    move-result v0

    iput v0, p0, LBa/l;->c:I

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object p1

    invoke-static {p1}, Lja/a;->k(Ljava/lang/Object;)Lja/a;

    move-result-object p1

    iput-object p1, p0, LBa/l;->d:Lja/a;

    return-void
.end method

.method public static k(Ljava/lang/Object;)LBa/l;
    .locals 1

    .line 1
    instance-of v0, p0, LBa/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LBa/l;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, LBa/l;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, LBa/l;-><init>(Lfa/B;)V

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
    iget-object v1, p0, LBa/l;->a:Lfa/o;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lfa/o;

    .line 12
    .line 13
    iget v2, p0, LBa/l;->b:I

    .line 14
    .line 15
    int-to-long v2, v2

    .line 16
    invoke-direct {v1, v2, v3}, Lfa/o;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lfa/o;

    .line 23
    .line 24
    iget v2, p0, LBa/l;->c:I

    .line 25
    .line 26
    int-to-long v2, v2

    .line 27
    invoke-direct {v1, v2, v3}, Lfa/o;-><init>(J)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, LBa/l;->d:Lja/a;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Lfa/f;->a(Lfa/e;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, Lfa/r0;

    .line 39
    .line 40
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 41
    .line 42
    .line 43
    return-object p0
.end method

.method public i()I
    .locals 0

    .line 1
    iget p0, p0, LBa/l;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public l()I
    .locals 0

    .line 1
    iget p0, p0, LBa/l;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public m()Lja/a;
    .locals 0

    .line 1
    iget-object p0, p0, LBa/l;->d:Lja/a;

    .line 2
    .line 3
    return-object p0
.end method
