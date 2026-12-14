.class public LU2/w;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU2/w$a;
    }
.end annotation


# instance fields
.field private final a:LU2/z;

.field private final b:LU2/A;

.field private final c:LU2/z;

.field private final d:LL1/d;

.field private final e:LU2/z;

.field private final f:LU2/A;

.field private final g:LU2/z;

.field private final h:LU2/A;

.field private final i:Ljava/lang/String;

.field private final j:I

.field private final k:I

.field private final l:Z

.field private final m:Z


# direct methods
.method private constructor <init>(LU2/w$a;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, LY2/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    const-string v0, "PoolConfig()"

    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 5
    :cond_0
    invoke-static {p1}, LU2/w$a;->c(LU2/w$a;)LU2/z;

    move-result-object v0

    if-nez v0, :cond_1

    .line 6
    invoke-static {}, LU2/i;->a()LU2/z;

    move-result-object v0

    goto :goto_0

    .line 7
    :cond_1
    invoke-static {p1}, LU2/w$a;->c(LU2/w$a;)LU2/z;

    move-result-object v0

    :goto_0
    iput-object v0, p0, LU2/w;->a:LU2/z;

    .line 8
    invoke-static {p1}, LU2/w$a;->d(LU2/w$a;)LU2/A;

    move-result-object v0

    if-nez v0, :cond_2

    .line 9
    invoke-static {}, LU2/u;->h()LU2/u;

    move-result-object v0

    goto :goto_1

    .line 10
    :cond_2
    invoke-static {p1}, LU2/w$a;->d(LU2/w$a;)LU2/A;

    move-result-object v0

    :goto_1
    iput-object v0, p0, LU2/w;->b:LU2/A;

    .line 11
    invoke-static {p1}, LU2/w$a;->f(LU2/w$a;)LU2/z;

    move-result-object v0

    if-nez v0, :cond_3

    .line 12
    invoke-static {}, LU2/k;->b()LU2/z;

    move-result-object v0

    goto :goto_2

    .line 13
    :cond_3
    invoke-static {p1}, LU2/w$a;->f(LU2/w$a;)LU2/z;

    move-result-object v0

    :goto_2
    iput-object v0, p0, LU2/w;->c:LU2/z;

    .line 14
    invoke-static {p1}, LU2/w$a;->i(LU2/w$a;)LL1/d;

    move-result-object v0

    if-nez v0, :cond_4

    .line 15
    invoke-static {}, LL1/e;->b()LL1/e;

    move-result-object v0

    goto :goto_3

    .line 16
    :cond_4
    invoke-static {p1}, LU2/w$a;->i(LU2/w$a;)LL1/d;

    move-result-object v0

    :goto_3
    iput-object v0, p0, LU2/w;->d:LL1/d;

    .line 17
    invoke-static {p1}, LU2/w$a;->g(LU2/w$a;)LU2/z;

    move-result-object v0

    if-nez v0, :cond_5

    .line 18
    invoke-static {}, LU2/l;->a()LU2/z;

    move-result-object v0

    goto :goto_4

    .line 19
    :cond_5
    invoke-static {p1}, LU2/w$a;->g(LU2/w$a;)LU2/z;

    move-result-object v0

    :goto_4
    iput-object v0, p0, LU2/w;->e:LU2/z;

    .line 20
    invoke-static {p1}, LU2/w$a;->h(LU2/w$a;)LU2/A;

    move-result-object v0

    if-nez v0, :cond_6

    .line 21
    invoke-static {}, LU2/u;->h()LU2/u;

    move-result-object v0

    goto :goto_5

    .line 22
    :cond_6
    invoke-static {p1}, LU2/w$a;->h(LU2/w$a;)LU2/A;

    move-result-object v0

    :goto_5
    iput-object v0, p0, LU2/w;->f:LU2/A;

    .line 23
    invoke-static {p1}, LU2/w$a;->k(LU2/w$a;)LU2/z;

    move-result-object v0

    if-nez v0, :cond_7

    .line 24
    invoke-static {}, LU2/j;->a()LU2/z;

    move-result-object v0

    goto :goto_6

    .line 25
    :cond_7
    invoke-static {p1}, LU2/w$a;->k(LU2/w$a;)LU2/z;

    move-result-object v0

    :goto_6
    iput-object v0, p0, LU2/w;->g:LU2/z;

    .line 26
    invoke-static {p1}, LU2/w$a;->l(LU2/w$a;)LU2/A;

    move-result-object v0

    if-nez v0, :cond_8

    .line 27
    invoke-static {}, LU2/u;->h()LU2/u;

    move-result-object v0

    goto :goto_7

    .line 28
    :cond_8
    invoke-static {p1}, LU2/w$a;->l(LU2/w$a;)LU2/A;

    move-result-object v0

    :goto_7
    iput-object v0, p0, LU2/w;->h:LU2/A;

    .line 29
    invoke-static {p1}, LU2/w$a;->e(LU2/w$a;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_9

    const-string v0, "legacy"

    goto :goto_8

    :cond_9
    invoke-static {p1}, LU2/w$a;->e(LU2/w$a;)Ljava/lang/String;

    move-result-object v0

    :goto_8
    iput-object v0, p0, LU2/w;->i:Ljava/lang/String;

    .line 30
    invoke-static {p1}, LU2/w$a;->b(LU2/w$a;)I

    move-result v0

    iput v0, p0, LU2/w;->j:I

    .line 31
    invoke-static {p1}, LU2/w$a;->a(LU2/w$a;)I

    move-result v0

    if-lez v0, :cond_a

    .line 32
    invoke-static {p1}, LU2/w$a;->a(LU2/w$a;)I

    move-result v0

    goto :goto_9

    :cond_a
    const/high16 v0, 0x400000

    .line 33
    :goto_9
    iput v0, p0, LU2/w;->k:I

    .line 34
    invoke-static {p1}, LU2/w$a;->j(LU2/w$a;)Z

    move-result v0

    iput-boolean v0, p0, LU2/w;->l:Z

    .line 35
    invoke-static {}, LY2/b;->d()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 36
    invoke-static {}, LY2/b;->b()V

    .line 37
    :cond_b
    iget-boolean p1, p1, LU2/w$a;->m:Z

    iput-boolean p1, p0, LU2/w;->m:Z

    return-void
.end method

.method synthetic constructor <init>(LU2/w$a;LU2/x;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU2/w;-><init>(LU2/w$a;)V

    return-void
.end method

.method public static n()LU2/w$a;
    .locals 2

    .line 1
    new-instance v0, LU2/w$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU2/w$a;-><init>(LU2/x;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    iget p0, p0, LU2/w;->k:I

    .line 2
    .line 3
    return p0
.end method

.method public b()I
    .locals 0

    .line 1
    iget p0, p0, LU2/w;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public c()LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->a:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LU2/A;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->b:LU2/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->c:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public g()LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->e:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public h()LU2/A;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->f:LU2/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public i()LL1/d;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->d:LL1/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public j()LU2/z;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->g:LU2/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public k()LU2/A;
    .locals 0

    .line 1
    iget-object p0, p0, LU2/w;->h:LU2/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU2/w;->m:Z

    .line 2
    .line 3
    return p0
.end method

.method public m()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU2/w;->l:Z

    .line 2
    .line 3
    return p0
.end method
