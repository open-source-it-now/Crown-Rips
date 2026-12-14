.class public abstract Landroidx/work/y$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field a:Z

.field b:Ljava/util/UUID;

.field c:LN0/p;

.field d:Ljava/util/Set;

.field e:Ljava/lang/Class;


# direct methods
.method constructor <init>(Ljava/lang/Class;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/work/y$a;->a:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Landroidx/work/y$a;->d:Ljava/util/Set;

    .line 13
    .line 14
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/work/y$a;->b:Ljava/util/UUID;

    .line 19
    .line 20
    iput-object p1, p0, Landroidx/work/y$a;->e:Ljava/lang/Class;

    .line 21
    .line 22
    new-instance v0, LN0/p;

    .line 23
    .line 24
    iget-object v1, p0, Landroidx/work/y$a;->b:Ljava/util/UUID;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-direct {v0, v1, v2}, LN0/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, Landroidx/work/y$a;->a(Ljava/lang/String;)Landroidx/work/y$a;

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Landroidx/work/y$a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/work/y$a;->d:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/work/y$a;->d()Landroidx/work/y$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final b()Landroidx/work/y;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/work/y$a;->c()Landroidx/work/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 6
    .line 7
    iget-object v1, v1, LN0/p;->j:Landroidx/work/c;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/work/c;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/work/c;->f()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1}, Landroidx/work/c;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Landroidx/work/c;->h()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v1, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 37
    :goto_1
    iget-object v2, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 38
    .line 39
    iget-boolean v2, v2, LN0/p;->q:Z

    .line 40
    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    const-string v0, "Expedited jobs only support network and storage constraints"

    .line 49
    .line 50
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_3
    :goto_2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Landroidx/work/y$a;->b:Ljava/util/UUID;

    .line 59
    .line 60
    new-instance v1, LN0/p;

    .line 61
    .line 62
    iget-object v2, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 63
    .line 64
    invoke-direct {v1, v2}, LN0/p;-><init>(LN0/p;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 68
    .line 69
    iget-object p0, p0, Landroidx/work/y$a;->b:Ljava/util/UUID;

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    iput-object p0, v1, LN0/p;->a:Ljava/lang/String;

    .line 76
    .line 77
    return-object v0
.end method

.method abstract c()Landroidx/work/y;
.end method

.method abstract d()Landroidx/work/y$a;
.end method

.method public final e(Landroidx/work/c;)Landroidx/work/y$a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 2
    .line 3
    iput-object p1, v0, LN0/p;->j:Landroidx/work/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/work/y$a;->d()Landroidx/work/y$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/y$a;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 2
    .line 3
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    iput-wide p1, v0, LN0/p;->g:J

    .line 8
    .line 9
    const-wide p1, 0x7fffffffffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    sub-long/2addr p1, v0

    .line 19
    iget-object p3, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 20
    .line 21
    iget-wide v0, p3, LN0/p;->g:J

    .line 22
    .line 23
    cmp-long p1, p1, v0

    .line 24
    .line 25
    if-lez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/work/y$a;->d()Landroidx/work/y$a;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    const-string p1, "The given initial delay is too large and will cause an overflow!"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0
.end method

.method public final g(Landroidx/work/e;)Landroidx/work/y$a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 2
    .line 3
    iput-object p1, v0, LN0/p;->e:Landroidx/work/e;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/work/y$a;->d()Landroidx/work/y$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
