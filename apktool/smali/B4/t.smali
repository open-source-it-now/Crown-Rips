.class public LB4/t;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LB4/s;


# static fields
.field private static volatile e:LB4/u;


# instance fields
.field private final a:LL4/a;

.field private final b:LL4/a;

.field private final c:LH4/e;

.field private final d:LI4/r;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method constructor <init>(LL4/a;LL4/a;LH4/e;LI4/r;LI4/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/t;->a:LL4/a;

    .line 5
    .line 6
    iput-object p2, p0, LB4/t;->b:LL4/a;

    .line 7
    .line 8
    iput-object p3, p0, LB4/t;->c:LH4/e;

    .line 9
    .line 10
    iput-object p4, p0, LB4/t;->d:LI4/r;

    .line 11
    .line 12
    invoke-virtual {p5}, LI4/v;->c()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private b(LB4/n;)LB4/i;
    .locals 3

    .line 1
    invoke-static {}, LB4/i;->a()LB4/i$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LB4/t;->a:LL4/a;

    .line 6
    .line 7
    invoke-interface {v1}, LL4/a;->a()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-virtual {v0, v1, v2}, LB4/i$a;->i(J)LB4/i$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object p0, p0, LB4/t;->b:LL4/a;

    .line 16
    .line 17
    invoke-interface {p0}, LL4/a;->a()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-virtual {v0, v1, v2}, LB4/i$a;->k(J)LB4/i$a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1}, LB4/n;->g()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, LB4/i$a;->j(Ljava/lang/String;)LB4/i$a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance v0, LB4/h;

    .line 34
    .line 35
    invoke-virtual {p1}, LB4/n;->b()Lz4/c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p1}, LB4/n;->d()[B

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-direct {v0, v1, v2}, LB4/h;-><init>(Lz4/c;[B)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, LB4/i$a;->h(LB4/h;)LB4/i$a;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p1}, LB4/n;->c()Lz4/d;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Lz4/d;->a()Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0, p1}, LB4/i$a;->g(Ljava/lang/Integer;)LB4/i$a;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, LB4/i$a;->d()LB4/i;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public static c()LB4/t;
    .locals 2

    .line 1
    sget-object v0, LB4/t;->e:LB4/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LB4/u;->g()LB4/t;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "Not initialized!"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method private static d(LB4/f;)Ljava/util/Set;
    .locals 1

    .line 1
    instance-of v0, p0, LB4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LB4/g;

    .line 6
    .line 7
    invoke-interface {p0}, LB4/g;->a()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string p0, "proto"

    .line 17
    .line 18
    invoke-static {p0}, Lz4/c;->b(Ljava/lang/String;)Lz4/c;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static f(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, LB4/t;->e:LB4/u;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LB4/t;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LB4/t;->e:LB4/u;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-static {}, LB4/e;->h()LB4/u$a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1, p0}, LB4/u$a;->a(Landroid/content/Context;)LB4/u$a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, LB4/u$a;->build()LB4/u;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sput-object p0, LB4/t;->e:LB4/u;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p0

    .line 33
    :cond_1
    return-void
.end method


# virtual methods
.method public a(LB4/n;Lz4/j;)V
    .locals 3

    .line 1
    iget-object v0, p0, LB4/t;->c:LH4/e;

    .line 2
    .line 3
    invoke-virtual {p1}, LB4/n;->f()LB4/o;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, LB4/n;->c()Lz4/d;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lz4/d;->c()Lz4/e;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, LB4/o;->f(Lz4/e;)LB4/o;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {p0, p1}, LB4/t;->b(LB4/n;)LB4/i;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {v0, v1, p0, p2}, LH4/e;->a(LB4/o;LB4/i;Lz4/j;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public e()LI4/r;
    .locals 0

    .line 1
    iget-object p0, p0, LB4/t;->d:LI4/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(LB4/f;)Lz4/i;
    .locals 4

    .line 1
    new-instance v0, LB4/p;

    .line 2
    .line 3
    invoke-static {p1}, LB4/t;->d(LB4/f;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {}, LB4/o;->a()LB4/o$a;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {p1}, LB4/f;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v2, v3}, LB4/o$a;->b(Ljava/lang/String;)LB4/o$a;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {p1}, LB4/f;->getExtras()[B

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v2, p1}, LB4/o$a;->c([B)LB4/o$a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, LB4/o$a;->a()LB4/o;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, v1, p1, p0}, LB4/p;-><init>(Ljava/util/Set;LB4/o;LB4/s;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method
