.class public Lqb/b;
.super Lqb/a;


# instance fields
.field private c:I

.field private d:I

.field private e:Lsb/b;

.field private f:Lsb/i;

.field private i:Lsb/h;

.field private n:Lsb/a;

.field private o:[Lsb/i;


# direct methods
.method public constructor <init>(IILsb/b;Lsb/i;Lsb/a;Lsb/h;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0, p7}, Lqb/a;-><init>(ZLjava/lang/String;)V

    iput p1, p0, Lqb/b;->c:I

    iput p2, p0, Lqb/b;->d:I

    iput-object p3, p0, Lqb/b;->e:Lsb/b;

    iput-object p4, p0, Lqb/b;->f:Lsb/i;

    iput-object p5, p0, Lqb/b;->n:Lsb/a;

    iput-object p6, p0, Lqb/b;->i:Lsb/h;

    new-instance p1, Lsb/k;

    invoke-direct {p1, p3, p4}, Lsb/k;-><init>(Lsb/b;Lsb/i;)V

    invoke-virtual {p1}, Lsb/k;->c()[Lsb/i;

    move-result-object p1

    iput-object p1, p0, Lqb/b;->o:[Lsb/i;

    return-void
.end method

.method public constructor <init>(IILsb/b;Lsb/i;Lsb/h;Ljava/lang/String;)V
    .locals 8

    .line 2
    invoke-static {p3, p4}, Lsb/c;->a(Lsb/b;Lsb/i;)Lsb/a;

    move-result-object v5

    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v6, p5

    move-object v7, p6

    invoke-direct/range {v0 .. v7}, Lqb/b;-><init>(IILsb/b;Lsb/i;Lsb/a;Lsb/h;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public c()Lsb/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lqb/b;->e:Lsb/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Lsb/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lqb/b;->f:Lsb/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()I
    .locals 0

    .line 1
    iget p0, p0, Lqb/b;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public f()I
    .locals 0

    .line 1
    iget p0, p0, Lqb/b;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public g()Lsb/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lqb/b;->i:Lsb/h;

    .line 2
    .line 3
    return-object p0
.end method
