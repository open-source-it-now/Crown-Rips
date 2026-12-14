.class public La2/b;
.super Lv2/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/io/Closeable;
.implements Lf2/F;


# instance fields
.field private final c:LP1/b;

.field private final d:Lv2/j;

.field private final e:Lv2/i;

.field private f:Lv2/i;

.field private final i:Z


# direct methods
.method public constructor <init>(LP1/b;Lv2/j;Lv2/i;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, La2/b;-><init>(LP1/b;Lv2/j;Lv2/i;Z)V

    return-void
.end method

.method public constructor <init>(LP1/b;Lv2/j;Lv2/i;Z)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lv2/a;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, La2/b;->f:Lv2/i;

    .line 4
    iput-object p1, p0, La2/b;->c:LP1/b;

    .line 5
    iput-object p2, p0, La2/b;->d:Lv2/j;

    .line 6
    iput-object p3, p0, La2/b;->e:Lv2/i;

    .line 7
    iput-boolean p4, p0, La2/b;->i:Z

    return-void
.end method

.method private B(Lv2/j;J)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lv2/j;->R(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1, p2, p3}, Lv2/j;->L(J)V

    .line 6
    .line 7
    .line 8
    sget-object p2, Lv2/n;->f:Lv2/n;

    .line 9
    .line 10
    invoke-direct {p0, p1, p2}, La2/b;->C0(Lv2/j;Lv2/n;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private C0(Lv2/j;Lv2/n;)V
    .locals 1

    .line 1
    iget-object v0, p0, La2/b;->e:Lv2/i;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lv2/i;->a(Lv2/j;Lv2/n;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, La2/b;->f:Lv2/i;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0, p1, p2}, Lv2/i;->a(Lv2/j;Lv2/n;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private x0(Lv2/j;Lv2/e;)V
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, Lv2/j;->H(Lv2/e;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, La2/b;->e:Lv2/i;

    .line 5
    .line 6
    invoke-interface {v0, p1, p2}, Lv2/i;->b(Lv2/j;Lv2/e;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, La2/b;->f:Lv2/i;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0, p1, p2}, Lv2/i;->b(Lv2/j;Lv2/e;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;LR2/m;)V
    .locals 3

    .line 1
    iget-object v0, p0, La2/b;->c:LP1/b;

    .line 2
    .line 3
    invoke-interface {v0}, LP1/b;->now()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, La2/b;->d:Lv2/j;

    .line 8
    .line 9
    invoke-virtual {v2, v0, v1}, Lv2/j;->C(J)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, p1}, Lv2/j;->B(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p2}, Lv2/j;->G(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Lv2/e;->f:Lv2/e;

    .line 19
    .line 20
    invoke-direct {p0, v2, p1}, La2/b;->x0(Lv2/j;Lv2/e;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public F(Lv2/j;J)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1, v0}, Lv2/j;->R(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1, p2, p3}, Lv2/j;->Q(J)V

    .line 6
    .line 7
    .line 8
    sget-object p2, Lv2/n;->e:Lv2/n;

    .line 9
    .line 10
    invoke-direct {p0, p1, p2}, La2/b;->C0(Lv2/j;Lv2/n;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public U()V
    .locals 0

    .line 1
    iget-object p0, p0, La2/b;->d:Lv2/j;

    .line 2
    .line 3
    invoke-virtual {p0}, Lv2/j;->w()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, LR2/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, La2/b;->A(Ljava/lang/String;LR2/m;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, La2/b;->U()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, La2/b;->d:Lv2/j;

    .line 4
    .line 5
    iget-object v0, p0, La2/b;->c:LP1/b;

    .line 6
    .line 7
    invoke-interface {v0}, LP1/b;->now()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0, p1, v0, v1}, La2/b;->F(Lv2/j;J)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p1, p0, La2/b;->d:Lv2/j;

    .line 16
    .line 17
    iget-object v0, p0, La2/b;->c:LP1/b;

    .line 18
    .line 19
    invoke-interface {v0}, LP1/b;->now()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    invoke-direct {p0, p1, v0, v1}, La2/b;->B(Lv2/j;J)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public h(Ljava/lang/String;Ljava/lang/Object;Lv2/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, La2/b;->c:LP1/b;

    .line 2
    .line 3
    invoke-interface {v0}, LP1/b;->now()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, La2/b;->d:Lv2/j;

    .line 8
    .line 9
    invoke-virtual {v2}, Lv2/j;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v0, v1}, Lv2/j;->D(J)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p1}, Lv2/j;->B(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, p2}, Lv2/j;->y(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, p3}, Lv2/j;->F(Lv2/b$a;)V

    .line 22
    .line 23
    .line 24
    sget-object p1, Lv2/e;->e:Lv2/e;

    .line 25
    .line 26
    invoke-direct {p0, v2, p1}, La2/b;->x0(Lv2/j;Lv2/e;)V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, La2/b;->i:Z

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v2, v0, v1}, La2/b;->F(Lv2/j;J)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public bridge synthetic j(Ljava/lang/String;Ljava/lang/Object;Lv2/b$a;)V
    .locals 0

    .line 1
    check-cast p2, LR2/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, La2/b;->v(Ljava/lang/String;LR2/m;Lv2/b$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(Ljava/lang/String;Lv2/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, La2/b;->c:LP1/b;

    .line 2
    .line 3
    invoke-interface {v0}, LP1/b;->now()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, La2/b;->d:Lv2/j;

    .line 8
    .line 9
    invoke-virtual {v2, p2}, Lv2/j;->F(Lv2/b$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, p1}, Lv2/j;->B(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lv2/e;->p:Lv2/e;

    .line 16
    .line 17
    invoke-direct {p0, v2, p1}, La2/b;->x0(Lv2/j;Lv2/e;)V

    .line 18
    .line 19
    .line 20
    iget-boolean p1, p0, La2/b;->i:Z

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-direct {p0, v2, v0, v1}, La2/b;->B(Lv2/j;J)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public onDraw()V
    .locals 0

    .line 1
    return-void
.end method

.method public p(Ljava/lang/String;Ljava/lang/Throwable;Lv2/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, La2/b;->c:LP1/b;

    .line 2
    .line 3
    invoke-interface {v0}, LP1/b;->now()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, La2/b;->d:Lv2/j;

    .line 8
    .line 9
    invoke-virtual {v2, p3}, Lv2/j;->F(Lv2/b$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v0, v1}, Lv2/j;->z(J)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p1}, Lv2/j;->B(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, p2}, Lv2/j;->E(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lv2/e;->n:Lv2/e;

    .line 22
    .line 23
    invoke-direct {p0, v2, p1}, La2/b;->x0(Lv2/j;Lv2/e;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v2, v0, v1}, La2/b;->B(Lv2/j;J)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public v(Ljava/lang/String;LR2/m;Lv2/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, La2/b;->c:LP1/b;

    .line 2
    .line 3
    invoke-interface {v0}, LP1/b;->now()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object v2, p0, La2/b;->d:Lv2/j;

    .line 8
    .line 9
    invoke-virtual {v2, p3}, Lv2/j;->F(Lv2/b$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v0, v1}, Lv2/j;->A(J)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v0, v1}, Lv2/j;->J(J)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, p1}, Lv2/j;->B(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, p2}, Lv2/j;->G(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    sget-object p1, Lv2/e;->i:Lv2/e;

    .line 25
    .line 26
    invoke-direct {p0, v2, p1}, La2/b;->x0(Lv2/j;Lv2/e;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
