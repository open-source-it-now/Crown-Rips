.class public abstract LO0/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final a:LG0/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LG0/c;

    .line 5
    .line 6
    invoke-direct {v0}, LG0/c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LO0/a;->a:LG0/c;

    .line 10
    .line 11
    return-void
.end method

.method public static b(Ljava/util/UUID;LG0/i;)LO0/a;
    .locals 1

    .line 1
    new-instance v0, LO0/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, LO0/a$a;-><init>(LG0/i;Ljava/util/UUID;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static c(Ljava/lang/String;LG0/i;Z)LO0/a;
    .locals 1

    .line 1
    new-instance v0, LO0/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0, p2}, LO0/a$b;-><init>(LG0/i;Ljava/lang/String;Z)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private e(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->M()LN0/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->E()LN0/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {p0, p2}, LN0/q;->l(Ljava/lang/String;)Landroidx/work/w;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v2, Landroidx/work/w;->c:Landroidx/work/w;

    .line 34
    .line 35
    if-eq v1, v2, :cond_0

    .line 36
    .line 37
    sget-object v2, Landroidx/work/w;->d:Landroidx/work/w;

    .line 38
    .line 39
    if-eq v1, v2, :cond_0

    .line 40
    .line 41
    sget-object v1, Landroidx/work/w;->f:Landroidx/work/w;

    .line 42
    .line 43
    filled-new-array {p2}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-interface {p0, v1, v2}, LN0/q;->b(Landroidx/work/w;[Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    :cond_0
    invoke-interface {p1, p2}, LN0/b;->a(Ljava/lang/String;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {v0, p2}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-void
.end method


# virtual methods
.method a(LG0/i;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p2}, LO0/a;->e(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LG0/i;->q()LG0/d;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p2}, LG0/d;->l(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LG0/i;->r()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, LG0/e;

    .line 34
    .line 35
    invoke-interface {p1, p2}, LG0/e;->e(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method public d()Landroidx/work/p;
    .locals 0

    .line 1
    iget-object p0, p0, LO0/a;->a:LG0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method f(LG0/i;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LG0/i;->m()Landroidx/work/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, LG0/i;->r()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p0, v0, p1}, LG0/f;->b(Landroidx/work/b;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method abstract g()V
.end method

.method public run()V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LO0/a;->g()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LO0/a;->a:LG0/c;

    .line 5
    .line 6
    sget-object v1, Landroidx/work/p;->a:Landroidx/work/p$b$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LG0/c;->a(Landroidx/work/p$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    iget-object p0, p0, LO0/a;->a:LG0/c;

    .line 14
    .line 15
    new-instance v1, Landroidx/work/p$b$a;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Landroidx/work/p$b$a;-><init>(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v1}, LG0/c;->a(Landroidx/work/p$b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
