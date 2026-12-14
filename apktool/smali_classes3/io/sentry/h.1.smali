.class public final Lio/sentry/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/Y;


# instance fields
.field private final a:Lio/sentry/Y;

.field private final b:Lio/sentry/Y;

.field private final c:Lio/sentry/Y;


# direct methods
.method public constructor <init>(Lio/sentry/Y;Lio/sentry/Y;Lio/sentry/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 9
    .line 10
    return-void
.end method

.method private b()Lio/sentry/Y;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lio/sentry/h;->e(Lio/sentry/I1;)Lio/sentry/Y;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->A(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public B()Lio/sentry/c0;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->B()Lio/sentry/c0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lio/sentry/X0;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 13
    .line 14
    invoke-interface {v0}, Lio/sentry/Y;->B()Lio/sentry/c0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v1, v0, Lio/sentry/X0;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 24
    .line 25
    invoke-interface {p0}, Lio/sentry/Y;->B()Lio/sentry/c0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public C()Ljava/util/Map;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 7
    .line 8
    invoke-interface {v1}, Lio/sentry/Y;->C()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 16
    .line 17
    invoke-interface {v1}, Lio/sentry/Y;->C()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 25
    .line 26
    invoke-interface {p0}, Lio/sentry/Y;->C()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {v0, p0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public D()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/Y;->D()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public E()Ljava/util/List;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 7
    .line 8
    invoke-interface {v1}, Lio/sentry/Y;->E()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 16
    .line 17
    invoke-interface {v1}, Lio/sentry/Y;->E()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 25
    .line 26
    invoke-interface {p0}, Lio/sentry/Y;->E()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public F()Ljava/util/List;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 7
    .line 8
    invoke-interface {v1}, Lio/sentry/Y;->F()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 16
    .line 17
    invoke-interface {v1}, Lio/sentry/Y;->F()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 25
    .line 26
    invoke-interface {p0}, Lio/sentry/Y;->F()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public G(Lio/sentry/V2;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lio/sentry/Y;->G(Lio/sentry/V2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public H()Lio/sentry/protocol/c;
    .locals 4

    .line 1
    new-instance v0, Lio/sentry/g;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 4
    .line 5
    invoke-interface {v1}, Lio/sentry/Y;->H()Lio/sentry/protocol/c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 10
    .line 11
    invoke-interface {v2}, Lio/sentry/Y;->H()Lio/sentry/protocol/c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 16
    .line 17
    invoke-interface {v3}, Lio/sentry/Y;->H()Lio/sentry/protocol/c;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {p0}, Lio/sentry/h;->j()Lio/sentry/w3;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lio/sentry/w3;->getDefaultScopeType()Lio/sentry/I1;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v0, v1, v2, v3, p0}, Lio/sentry/g;-><init>(Lio/sentry/protocol/c;Lio/sentry/protocol/c;Lio/sentry/protocol/c;Lio/sentry/I1;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public I(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lio/sentry/Y;->I(Ljava/lang/String;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/Y;->J()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public K(Lio/sentry/E1$a;)Lio/sentry/x1;
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->K(Lio/sentry/E1$a;)Lio/sentry/x1;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public L()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->L()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->L()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->L()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public M(Lio/sentry/E1$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->M(Lio/sentry/E1$c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public N(Lio/sentry/protocol/x;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lio/sentry/Y;->N(Lio/sentry/protocol/x;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lio/sentry/Y;->N(Lio/sentry/protocol/x;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Lio/sentry/Y;->N(Lio/sentry/protocol/x;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public O(Lio/sentry/j0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->O(Lio/sentry/j0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public P()Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->P()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 15
    .line 16
    invoke-interface {v0}, Lio/sentry/Y;->P()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 28
    .line 29
    invoke-interface {p0}, Lio/sentry/Y;->P()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public Q()Lio/sentry/protocol/I;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->Q()Lio/sentry/protocol/I;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->Q()Lio/sentry/protocol/I;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->Q()Lio/sentry/protocol/I;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public R()Lio/sentry/protocol/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->R()Lio/sentry/protocol/o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->R()Lio/sentry/protocol/o;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->R()Lio/sentry/protocol/o;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public S()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/h;->E()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lio/sentry/util/f;->a(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public T()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->T()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->T()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->T()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public U(Lio/sentry/x1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->U(Lio/sentry/x1;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lio/sentry/Y;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c(Lio/sentry/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->c(Lio/sentry/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public clear()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/Y;->clear()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public clone()Lio/sentry/Y;
    .locals 3

    .line 2
    new-instance v0, Lio/sentry/h;

    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    iget-object v2, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    invoke-interface {v2}, Lio/sentry/Y;->clone()Lio/sentry/Y;

    move-result-object v2

    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    invoke-interface {p0}, Lio/sentry/Y;->clone()Lio/sentry/Y;

    move-result-object p0

    invoke-direct {v0, v1, v2, p0}, Lio/sentry/h;-><init>(Lio/sentry/Y;Lio/sentry/Y;Lio/sentry/Y;)V

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/h;->clone()Lio/sentry/Y;

    move-result-object p0

    return-object p0
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lio/sentry/Y;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method e(Lio/sentry/I1;)Lio/sentry/Y;
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    if-eqz p1, :cond_4

    .line 5
    .line 6
    sget-object v3, Lio/sentry/h$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v3, p1

    .line 13
    .line 14
    if-eq p1, v2, :cond_3

    .line 15
    .line 16
    if-eq p1, v1, :cond_2

    .line 17
    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v3, 0x4

    .line 21
    if-eq p1, v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object p0

    .line 25
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_2
    iget-object p0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_3
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_4
    :goto_0
    sget-object p1, Lio/sentry/h$a;->a:[I

    .line 35
    .line 36
    invoke-virtual {p0}, Lio/sentry/h;->j()Lio/sentry/w3;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3}, Lio/sentry/w3;->getDefaultScopeType()Lio/sentry/I1;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    aget p1, p1, v3

    .line 49
    .line 50
    if-eq p1, v2, :cond_7

    .line 51
    .line 52
    if-eq p1, v1, :cond_6

    .line 53
    .line 54
    if-eq p1, v0, :cond_5

    .line 55
    .line 56
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_5
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_6
    iget-object p0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_7
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 66
    .line 67
    return-object p0
.end method

.method public f(Lio/sentry/e;Lio/sentry/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lio/sentry/Y;->f(Lio/sentry/e;Lio/sentry/H;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g()Lio/sentry/protocol/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/h;->q()Lio/sentry/featureflags/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/featureflags/b;->g()Lio/sentry/protocol/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getExtras()Ljava/util/Map;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 7
    .line 8
    invoke-interface {v1}, Lio/sentry/Y;->getExtras()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 16
    .line 17
    invoke-interface {v1}, Lio/sentry/Y;->getExtras()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 25
    .line 26
    invoke-interface {p0}, Lio/sentry/Y;->getExtras()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {v0, p0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public h(Ljava/lang/Throwable;Lio/sentry/h0;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, Lio/sentry/Y;->h(Ljava/lang/Throwable;Lio/sentry/h0;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i(Lio/sentry/protocol/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->i(Lio/sentry/protocol/x;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public j()Lio/sentry/w3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {p0}, Lio/sentry/Y;->j()Lio/sentry/w3;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public k(Lio/sentry/protocol/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->k(Lio/sentry/protocol/I;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l()Lio/sentry/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->l()Lio/sentry/j0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->l()Lio/sentry/j0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->l()Lio/sentry/j0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public m()Lio/sentry/L3;
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/Y;->m()Lio/sentry/L3;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public n()Lio/sentry/E1$d;
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/Y;->n()Lio/sentry/E1$d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public o(Lio/sentry/w3;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lio/sentry/Y;->o(Lio/sentry/w3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/Y;->p()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public q()Lio/sentry/featureflags/b;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lio/sentry/h;->j()Lio/sentry/w3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 6
    .line 7
    invoke-interface {v1}, Lio/sentry/Y;->q()Lio/sentry/featureflags/b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 12
    .line 13
    invoke-interface {v2}, Lio/sentry/Y;->q()Lio/sentry/featureflags/b;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 18
    .line 19
    invoke-interface {p0}, Lio/sentry/Y;->q()Lio/sentry/featureflags/b;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {v0, v1, v2, p0}, Lio/sentry/featureflags/a;->c(Lio/sentry/w3;Lio/sentry/featureflags/b;Lio/sentry/featureflags/b;Lio/sentry/featureflags/b;)Lio/sentry/featureflags/b;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public r(Lio/sentry/c0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->r(Lio/sentry/c0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public s()Lio/sentry/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->s()Lio/sentry/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->s()Lio/sentry/h0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->s()Lio/sentry/h0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public t(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->t(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public u()Lio/sentry/L3;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->u()Lio/sentry/L3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->u()Lio/sentry/L3;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->u()Lio/sentry/L3;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public v()Ljava/util/Queue;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 7
    .line 8
    invoke-interface {v1}, Lio/sentry/Y;->v()Ljava/util/Queue;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 16
    .line 17
    invoke-interface {v1}, Lio/sentry/Y;->v()Ljava/util/Queue;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 25
    .line 26
    invoke-interface {v1}, Lio/sentry/Y;->v()Ljava/util/Queue;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 37
    .line 38
    invoke-interface {p0}, Lio/sentry/Y;->j()Lio/sentry/w3;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lio/sentry/w3;->getMaxBreadcrumbs()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-static {p0}, Lio/sentry/E1;->e(I)Ljava/util/Queue;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0, v0}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    .line 51
    .line 52
    .line 53
    return-object p0
.end method

.method public w()Lio/sentry/f3;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->w()Lio/sentry/f3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/Y;->w()Lio/sentry/f3;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 20
    .line 21
    invoke-interface {p0}, Lio/sentry/Y;->w()Lio/sentry/f3;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public x()Lio/sentry/protocol/x;
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/h;->c:Lio/sentry/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/Y;->x()Lio/sentry/protocol/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lio/sentry/protocol/x;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lio/sentry/h;->b:Lio/sentry/Y;

    .line 17
    .line 18
    invoke-interface {v0}, Lio/sentry/Y;->x()Lio/sentry/protocol/x;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v1, v0}, Lio/sentry/protocol/x;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    iget-object p0, p0, Lio/sentry/h;->a:Lio/sentry/Y;

    .line 30
    .line 31
    invoke-interface {p0}, Lio/sentry/Y;->x()Lio/sentry/protocol/x;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public y()Lio/sentry/x1;
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lio/sentry/Y;->y()Lio/sentry/x1;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public z(Lio/sentry/E1$b;)Lio/sentry/L3;
    .locals 0

    .line 1
    invoke-direct {p0}, Lio/sentry/h;->b()Lio/sentry/Y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Lio/sentry/Y;->z(Lio/sentry/E1$b;)Lio/sentry/L3;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
