.class public final Lf9/r$b$b;
.super Lm9/i$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf9/r$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private b:I

.field private c:Lf9/r$b$c;

.field private d:Lf9/r;

.field private e:I


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lm9/i$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lf9/r$b$c;->d:Lf9/r$b$c;

    .line 5
    .line 6
    iput-object v0, p0, Lf9/r$b$b;->c:Lf9/r$b$c;

    .line 7
    .line 8
    invoke-static {}, Lf9/r;->Y()Lf9/r;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lf9/r$b$b;->d:Lf9/r;

    .line 13
    .line 14
    invoke-direct {p0}, Lf9/r$b$b;->r()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method static synthetic m()Lf9/r$b$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/r$b$b;->q()Lf9/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static q()Lf9/r$b$b;
    .locals 1

    .line 1
    new-instance v0, Lf9/r$b$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lf9/r$b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private r()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic build()Lm9/p;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/r$b$b;->n()Lf9/r$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/r$b$b;->p()Lf9/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic i(Lm9/e;Lm9/g;)Lm9/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lf9/r$b$b;->t(Lm9/e;Lm9/g;)Lf9/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic k(Lm9/i;)Lm9/i$b;
    .locals 0

    .line 1
    check-cast p1, Lf9/r$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf9/r$b$b;->s(Lf9/r$b;)Lf9/r$b$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public n()Lf9/r$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lf9/r$b$b;->o()Lf9/r$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lf9/r$b;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {p0}, Lm9/a$a;->h(Lm9/p;)Lm9/v;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    throw p0
.end method

.method public o()Lf9/r$b;
    .locals 5

    .line 1
    new-instance v0, Lf9/r$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lf9/r$b;-><init>(Lm9/i$b;Lf9/a;)V

    .line 5
    .line 6
    .line 7
    iget v1, p0, Lf9/r$b$b;->b:I

    .line 8
    .line 9
    and-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lf9/r$b$b;->c:Lf9/r$b$c;

    .line 17
    .line 18
    invoke-static {v0, v2}, Lf9/r$b;->s(Lf9/r$b;Lf9/r$b$c;)Lf9/r$b$c;

    .line 19
    .line 20
    .line 21
    and-int/lit8 v2, v1, 0x2

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    if-ne v2, v4, :cond_1

    .line 25
    .line 26
    or-int/lit8 v3, v3, 0x2

    .line 27
    .line 28
    :cond_1
    iget-object v2, p0, Lf9/r$b$b;->d:Lf9/r;

    .line 29
    .line 30
    invoke-static {v0, v2}, Lf9/r$b;->t(Lf9/r$b;Lf9/r;)Lf9/r;

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    and-int/2addr v1, v2

    .line 35
    if-ne v1, v2, :cond_2

    .line 36
    .line 37
    or-int/lit8 v3, v3, 0x4

    .line 38
    .line 39
    :cond_2
    iget p0, p0, Lf9/r$b$b;->e:I

    .line 40
    .line 41
    invoke-static {v0, p0}, Lf9/r$b;->u(Lf9/r$b;I)I

    .line 42
    .line 43
    .line 44
    invoke-static {v0, v3}, Lf9/r$b;->v(Lf9/r$b;I)I

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public p()Lf9/r$b$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/r$b$b;->q()Lf9/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lf9/r$b$b;->o()Lf9/r$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Lf9/r$b$b;->s(Lf9/r$b;)Lf9/r$b$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public s(Lf9/r$b;)Lf9/r$b$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/r$b;->x()Lf9/r$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lf9/r$b;->B()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lf9/r$b;->y()Lf9/r$b$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lf9/r$b$b;->v(Lf9/r$b$c;)Lf9/r$b$b;

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p1}, Lf9/r$b;->C()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Lf9/r$b;->z()Lf9/r;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, Lf9/r$b$b;->u(Lf9/r;)Lf9/r$b$b;

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {p1}, Lf9/r$b;->D()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1}, Lf9/r$b;->A()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, v0}, Lf9/r$b$b;->w(I)Lf9/r$b$b;

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-virtual {p0}, Lm9/i$b;->j()Lm9/d;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1}, Lf9/r$b;->w(Lf9/r$b;)Lm9/d;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v0, p1}, Lm9/d;->b(Lm9/d;)Lm9/d;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1}, Lm9/i$b;->l(Lm9/d;)Lm9/i$b;

    .line 60
    .line 61
    .line 62
    return-object p0
.end method

.method public t(Lm9/e;Lm9/g;)Lf9/r$b$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lf9/r$b;->p:Lm9/r;

    .line 3
    .line 4
    invoke-interface {v1, p1, p2}, Lm9/r;->c(Lm9/e;Lm9/g;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lf9/r$b;
    :try_end_0
    .catch Lm9/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lf9/r$b$b;->s(Lf9/r$b;)Lf9/r$b$b;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    invoke-virtual {p1}, Lm9/k;->a()Lm9/p;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lf9/r$b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    move-object v0, p2

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lf9/r$b$b;->s(Lf9/r$b;)Lf9/r$b$b;

    .line 31
    .line 32
    .line 33
    :cond_1
    throw p1
.end method

.method public u(Lf9/r;)Lf9/r$b$b;
    .locals 3

    .line 1
    iget v0, p0, Lf9/r$b$b;->b:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lf9/r$b$b;->d:Lf9/r;

    .line 8
    .line 9
    invoke-static {}, Lf9/r;->Y()Lf9/r;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lf9/r$b$b;->d:Lf9/r;

    .line 16
    .line 17
    invoke-static {v0}, Lf9/r;->z0(Lf9/r;)Lf9/r$c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lf9/r$c;->z(Lf9/r;)Lf9/r$c;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lf9/r$c;->s()Lf9/r;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lf9/r$b$b;->d:Lf9/r;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput-object p1, p0, Lf9/r$b$b;->d:Lf9/r;

    .line 33
    .line 34
    :goto_0
    iget p1, p0, Lf9/r$b$b;->b:I

    .line 35
    .line 36
    or-int/2addr p1, v1

    .line 37
    iput p1, p0, Lf9/r$b$b;->b:I

    .line 38
    .line 39
    return-object p0
.end method

.method public v(Lf9/r$b$c;)Lf9/r$b$b;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lf9/r$b$b;->b:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lf9/r$b$b;->b:I

    .line 9
    .line 10
    iput-object p1, p0, Lf9/r$b$b;->c:Lf9/r$b$c;

    .line 11
    .line 12
    return-object p0
.end method

.method public w(I)Lf9/r$b$b;
    .locals 1

    .line 1
    iget v0, p0, Lf9/r$b$b;->b:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, Lf9/r$b$b;->b:I

    .line 6
    .line 7
    iput p1, p0, Lf9/r$b$b;->e:I

    .line 8
    .line 9
    return-object p0
.end method
