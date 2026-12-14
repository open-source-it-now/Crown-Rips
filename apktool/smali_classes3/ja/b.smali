.class public Lja/b;
.super Lfa/r;


# instance fields
.field private a:Lja/a;

.field private b:Lfa/b;


# direct methods
.method public constructor <init>(Lfa/B;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lfa/r;-><init>()V

    invoke-virtual {p1}, Lfa/B;->size()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Lfa/B;->A()Ljava/util/Enumeration;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lja/a;->k(Ljava/lang/Object;)Lja/a;

    move-result-object v0

    iput-object v0, p0, Lja/b;->a:Lja/a;

    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object p1

    iput-object p1, p0, Lja/b;->b:Lfa/b;

    return-void

    :cond_0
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

.method public constructor <init>(Lja/a;Lfa/e;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lfa/r;-><init>()V

    new-instance v0, Lfa/e0;

    invoke-direct {v0, p2}, Lfa/e0;-><init>(Lfa/e;)V

    iput-object v0, p0, Lja/b;->b:Lfa/b;

    iput-object p1, p0, Lja/b;->a:Lja/a;

    return-void
.end method

.method public constructor <init>(Lja/a;[B)V
    .locals 1

    .line 3
    invoke-direct {p0}, Lfa/r;-><init>()V

    new-instance v0, Lfa/e0;

    invoke-direct {v0, p2}, Lfa/e0;-><init>([B)V

    iput-object v0, p0, Lja/b;->b:Lfa/b;

    iput-object p1, p0, Lja/b;->a:Lja/a;

    return-void
.end method

.method public static k(Ljava/lang/Object;)Lja/b;
    .locals 1

    .line 1
    instance-of v0, p0, Lja/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lja/b;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    if-eqz p0, :cond_1

    .line 9
    .line 10
    new-instance v0, Lja/b;

    .line 11
    .line 12
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Lja/b;-><init>(Lfa/B;)V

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
    new-instance v0, Lfa/r0;

    .line 2
    .line 3
    iget-object v1, p0, Lja/b;->a:Lja/a;

    .line 4
    .line 5
    iget-object p0, p0, Lja/b;->b:Lfa/b;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Lfa/r0;-><init>(Lfa/e;Lfa/e;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public i()Lja/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lja/b;->a:Lja/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()Lfa/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lja/b;->b:Lfa/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Lfa/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lja/b;->b:Lfa/b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/b;->A()[B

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
