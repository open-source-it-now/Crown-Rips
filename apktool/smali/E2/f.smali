.class public LE2/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LE2/c;

.field private b:LM1/a;

.field private c:Ljava/util/List;

.field private d:I

.field private e:Ljava/lang/String;


# direct methods
.method constructor <init>(LE2/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE2/f;->a:LE2/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LE2/e;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, LE2/e;

    .line 3
    .line 4
    invoke-direct {v1, p0}, LE2/e;-><init>(LE2/f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, LE2/f;->b:LM1/a;

    .line 8
    .line 9
    invoke-static {v2}, LM1/a;->v(LM1/a;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LE2/f;->b:LM1/a;

    .line 13
    .line 14
    iget-object v2, p0, LE2/f;->c:Ljava/util/List;

    .line 15
    .line 16
    invoke-static {v2}, LM1/a;->A(Ljava/lang/Iterable;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LE2/f;->c:Ljava/util/List;

    .line 20
    .line 21
    return-object v1

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    iget-object v2, p0, LE2/f;->b:LM1/a;

    .line 24
    .line 25
    invoke-static {v2}, LM1/a;->v(LM1/a;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LE2/f;->b:LM1/a;

    .line 29
    .line 30
    iget-object v2, p0, LE2/f;->c:Ljava/util/List;

    .line 31
    .line 32
    invoke-static {v2}, LM1/a;->A(Ljava/lang/Iterable;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, LE2/f;->c:Ljava/util/List;

    .line 36
    .line 37
    throw v1
.end method

.method public b()La3/a;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public c()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LE2/f;->c:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, LM1/a;->p(Ljava/util/Collection;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public d()I
    .locals 0

    .line 1
    iget p0, p0, LE2/f;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public e()LE2/c;
    .locals 0

    .line 1
    iget-object p0, p0, LE2/f;->a:LE2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()LM1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LE2/f;->b:LM1/a;

    .line 2
    .line 3
    invoke-static {p0}, LM1/a;->o(LM1/a;)LM1/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LE2/f;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(La3/a;)LE2/f;
    .locals 0

    .line 1
    return-object p0
.end method

.method public i(Ljava/util/List;)LE2/f;
    .locals 0

    .line 1
    invoke-static {p1}, LM1/a;->p(Ljava/util/Collection;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LE2/f;->c:Ljava/util/List;

    .line 6
    .line 7
    return-object p0
.end method

.method public j(I)LE2/f;
    .locals 0

    .line 1
    iput p1, p0, LE2/f;->d:I

    .line 2
    .line 3
    return-object p0
.end method

.method public k(LM1/a;)LE2/f;
    .locals 0

    .line 1
    invoke-static {p1}, LM1/a;->o(LM1/a;)LM1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LE2/f;->b:LM1/a;

    .line 6
    .line 7
    return-object p0
.end method

.method public l(Ljava/lang/String;)LE2/f;
    .locals 0

    .line 1
    iput-object p1, p0, LE2/f;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
