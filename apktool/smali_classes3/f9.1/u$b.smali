.class public final Lf9/u$b;
.super Lm9/i$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lm9/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf9/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private b:I

.field private c:Ljava/util/List;

.field private d:I


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lm9/i$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lf9/u$b;->d:I

    .line 10
    .line 11
    invoke-direct {p0}, Lf9/u$b;->s()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method static synthetic m()Lf9/u$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/u$b;->q()Lf9/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static q()Lf9/u$b;
    .locals 1

    .line 1
    new-instance v0, Lf9/u$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lf9/u$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private r()V
    .locals 3

    .line 1
    iget v0, p0, Lf9/u$b;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v2, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lf9/u$b;->b:I

    .line 17
    .line 18
    or-int/2addr v0, v1

    .line 19
    iput v0, p0, Lf9/u$b;->b:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private s()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic build()Lm9/p;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf9/u$b;->n()Lf9/u;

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
    invoke-virtual {p0}, Lf9/u$b;->p()Lf9/u$b;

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
    invoke-virtual {p0, p1, p2}, Lf9/u$b;->u(Lm9/e;Lm9/g;)Lf9/u$b;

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
    check-cast p1, Lf9/u;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf9/u$b;->t(Lf9/u;)Lf9/u$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public n()Lf9/u;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lf9/u$b;->o()Lf9/u;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lf9/u;->d()Z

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

.method public o()Lf9/u;
    .locals 4

    .line 1
    new-instance v0, Lf9/u;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lf9/u;-><init>(Lm9/i$b;Lf9/a;)V

    .line 5
    .line 6
    .line 7
    iget v1, p0, Lf9/u$b;->b:I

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
    iget-object v2, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 15
    .line 16
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 21
    .line 22
    iget v2, p0, Lf9/u$b;->b:I

    .line 23
    .line 24
    and-int/lit8 v2, v2, -0x2

    .line 25
    .line 26
    iput v2, p0, Lf9/u$b;->b:I

    .line 27
    .line 28
    :cond_0
    iget-object v2, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 29
    .line 30
    invoke-static {v0, v2}, Lf9/u;->t(Lf9/u;Ljava/util/List;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    and-int/2addr v1, v2

    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x0

    .line 39
    :goto_0
    iget p0, p0, Lf9/u$b;->d:I

    .line 40
    .line 41
    invoke-static {v0, p0}, Lf9/u;->u(Lf9/u;I)I

    .line 42
    .line 43
    .line 44
    invoke-static {v0, v3}, Lf9/u;->v(Lf9/u;I)I

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public p()Lf9/u$b;
    .locals 1

    .line 1
    invoke-static {}, Lf9/u$b;->q()Lf9/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lf9/u$b;->o()Lf9/u;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, Lf9/u$b;->t(Lf9/u;)Lf9/u$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public t(Lf9/u;)Lf9/u$b;
    .locals 2

    .line 1
    invoke-static {}, Lf9/u;->x()Lf9/u;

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
    invoke-static {p1}, Lf9/u;->s(Lf9/u;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {p1}, Lf9/u;->s(Lf9/u;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 31
    .line 32
    iget v0, p0, Lf9/u$b;->b:I

    .line 33
    .line 34
    and-int/lit8 v0, v0, -0x2

    .line 35
    .line 36
    iput v0, p0, Lf9/u$b;->b:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-direct {p0}, Lf9/u$b;->r()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lf9/u$b;->c:Ljava/util/List;

    .line 43
    .line 44
    invoke-static {p1}, Lf9/u;->s(Lf9/u;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lf9/u;->C()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-virtual {p1}, Lf9/u;->y()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p0, v0}, Lf9/u$b;->v(I)Lf9/u$b;

    .line 62
    .line 63
    .line 64
    :cond_3
    invoke-virtual {p0}, Lm9/i$b;->j()Lm9/d;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {p1}, Lf9/u;->w(Lf9/u;)Lm9/d;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v0, p1}, Lm9/d;->b(Lm9/d;)Lm9/d;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p0, p1}, Lm9/i$b;->l(Lm9/d;)Lm9/i$b;

    .line 77
    .line 78
    .line 79
    return-object p0
.end method

.method public u(Lm9/e;Lm9/g;)Lf9/u$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lf9/u;->o:Lm9/r;

    .line 3
    .line 4
    invoke-interface {v1, p1, p2}, Lm9/r;->c(Lm9/e;Lm9/g;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lf9/u;
    :try_end_0
    .catch Lm9/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lf9/u$b;->t(Lf9/u;)Lf9/u$b;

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
    check-cast p2, Lf9/u;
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
    invoke-virtual {p0, v0}, Lf9/u$b;->t(Lf9/u;)Lf9/u$b;

    .line 31
    .line 32
    .line 33
    :cond_1
    throw p1
.end method

.method public v(I)Lf9/u$b;
    .locals 1

    .line 1
    iget v0, p0, Lf9/u$b;->b:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lf9/u$b;->b:I

    .line 6
    .line 7
    iput p1, p0, Lf9/u$b;->d:I

    .line 8
    .line 9
    return-object p0
.end method
