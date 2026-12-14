.class public Lja/a;
.super Lfa/r;


# instance fields
.field private a:Lfa/t;

.field private b:Lfa/e;


# direct methods
.method private constructor <init>(Lfa/B;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Lfa/r;-><init>()V

    invoke-virtual {p1}, Lfa/B;->size()I

    move-result v0

    const/4 v1, 0x1

    if-lt v0, v1, :cond_1

    invoke-virtual {p1}, Lfa/B;->size()I

    move-result v0

    const/4 v2, 0x2

    if-gt v0, v2, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/t;->C(Ljava/lang/Object;)Lfa/t;

    move-result-object v0

    iput-object v0, p0, Lja/a;->a:Lfa/t;

    invoke-virtual {p1}, Lfa/B;->size()I

    move-result v0

    if-ne v0, v2, :cond_0

    invoke-virtual {p1, v1}, Lfa/B;->z(I)Lfa/e;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lja/a;->b:Lfa/e;

    return-void

    :cond_0
    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Bad sequence size: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lfa/B;->size()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>(Lfa/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    iput-object p1, p0, Lja/a;->a:Lfa/t;

    return-void
.end method

.method public constructor <init>(Lfa/t;Lfa/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lfa/r;-><init>()V

    iput-object p1, p0, Lja/a;->a:Lfa/t;

    iput-object p2, p0, Lja/a;->b:Lfa/e;

    return-void
.end method

.method public static k(Ljava/lang/Object;)Lja/a;
    .locals 1

    .line 1
    instance-of v0, p0, Lja/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lja/a;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, Lja/a;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Lja/a;-><init>(Lfa/B;)V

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
    .locals 2

    .line 1
    new-instance v0, Lfa/f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lfa/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lja/a;->a:Lfa/t;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lja/a;->b:Lfa/e;

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lfa/f;->a(Lfa/e;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    new-instance p0, Lfa/r0;

    .line 20
    .line 21
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public i()Lfa/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lja/a;->a:Lfa/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()Lfa/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lja/a;->b:Lfa/e;

    .line 2
    .line 3
    return-object p0
.end method
