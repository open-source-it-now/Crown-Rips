.class public final Lio/sentry/E1;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/Y;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/E1$b;,
        Lio/sentry/E1$d;,
        Lio/sentry/E1$c;,
        Lio/sentry/E1$a;
    }
.end annotation


# instance fields
.field private volatile a:Lio/sentry/protocol/x;

.field private b:Lio/sentry/f3;

.field private c:Lio/sentry/j0;

.field private d:Ljava/lang/ref/WeakReference;

.field private e:Ljava/lang/String;

.field private f:Lio/sentry/protocol/I;

.field private g:Ljava/lang/String;

.field private h:Lio/sentry/protocol/o;

.field private i:Ljava/util/List;

.field private volatile j:Ljava/util/Queue;

.field private k:Ljava/util/Map;

.field private l:Ljava/util/Map;

.field private m:Ljava/util/List;

.field private volatile n:Lio/sentry/w3;

.field private volatile o:Lio/sentry/L3;

.field private final p:Lio/sentry/util/a;

.field private final q:Lio/sentry/util/a;

.field private final r:Lio/sentry/util/a;

.field private s:Lio/sentry/protocol/c;

.field private t:Ljava/util/List;

.field private u:Lio/sentry/x1;

.field private v:Lio/sentry/protocol/x;

.field private w:Lio/sentry/c0;

.field private final x:Ljava/util/Map;

.field private final y:Lio/sentry/featureflags/b;


# direct methods
.method private constructor <init>(Lio/sentry/E1;)V
    .locals 6

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lio/sentry/E1;->d:Ljava/lang/ref/WeakReference;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->i:Ljava/util/List;

    .line 24
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 25
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 26
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->m:Ljava/util/List;

    .line 27
    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Lio/sentry/util/a;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->p:Lio/sentry/util/a;

    .line 28
    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Lio/sentry/util/a;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->q:Lio/sentry/util/a;

    .line 29
    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Lio/sentry/util/a;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->r:Lio/sentry/util/a;

    .line 30
    new-instance v0, Lio/sentry/protocol/c;

    invoke-direct {v0}, Lio/sentry/protocol/c;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    .line 31
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->t:Ljava/util/List;

    .line 32
    sget-object v0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    iput-object v0, p0, Lio/sentry/E1;->v:Lio/sentry/protocol/x;

    .line 33
    invoke-static {}, Lio/sentry/X0;->m()Lio/sentry/X0;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/E1;->w:Lio/sentry/c0;

    .line 34
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 35
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/E1;->x:Ljava/util/Map;

    .line 36
    iget-object v0, p1, Lio/sentry/E1;->c:Lio/sentry/j0;

    iput-object v0, p0, Lio/sentry/E1;->c:Lio/sentry/j0;

    .line 37
    iget-object v0, p1, Lio/sentry/E1;->e:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/E1;->e:Ljava/lang/String;

    .line 38
    iget-object v0, p1, Lio/sentry/E1;->d:Ljava/lang/ref/WeakReference;

    iput-object v0, p0, Lio/sentry/E1;->d:Ljava/lang/ref/WeakReference;

    .line 39
    iget-object v0, p1, Lio/sentry/E1;->o:Lio/sentry/L3;

    iput-object v0, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 40
    iget-object v0, p1, Lio/sentry/E1;->n:Lio/sentry/w3;

    iput-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 41
    iget-object v0, p1, Lio/sentry/E1;->b:Lio/sentry/f3;

    iput-object v0, p0, Lio/sentry/E1;->b:Lio/sentry/f3;

    .line 42
    iget-object v0, p1, Lio/sentry/E1;->w:Lio/sentry/c0;

    iput-object v0, p0, Lio/sentry/E1;->w:Lio/sentry/c0;

    .line 43
    invoke-virtual {p1}, Lio/sentry/E1;->W()Lio/sentry/protocol/x;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/E1;->a:Lio/sentry/protocol/x;

    .line 44
    iget-object v0, p1, Lio/sentry/E1;->f:Lio/sentry/protocol/I;

    if-eqz v0, :cond_0

    .line 45
    new-instance v2, Lio/sentry/protocol/I;

    invoke-direct {v2, v0}, Lio/sentry/protocol/I;-><init>(Lio/sentry/protocol/I;)V

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    iput-object v2, p0, Lio/sentry/E1;->f:Lio/sentry/protocol/I;

    .line 46
    iget-object v0, p1, Lio/sentry/E1;->g:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/E1;->g:Ljava/lang/String;

    .line 47
    iget-object v0, p1, Lio/sentry/E1;->v:Lio/sentry/protocol/x;

    iput-object v0, p0, Lio/sentry/E1;->v:Lio/sentry/protocol/x;

    .line 48
    iget-object v0, p1, Lio/sentry/E1;->h:Lio/sentry/protocol/o;

    if-eqz v0, :cond_1

    .line 49
    new-instance v1, Lio/sentry/protocol/o;

    invoke-direct {v1, v0}, Lio/sentry/protocol/o;-><init>(Lio/sentry/protocol/o;)V

    :cond_1
    iput-object v1, p0, Lio/sentry/E1;->h:Lio/sentry/protocol/o;

    .line 50
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p1, Lio/sentry/E1;->i:Ljava/util/List;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/E1;->i:Ljava/util/List;

    .line 51
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p1, Lio/sentry/E1;->m:Ljava/util/List;

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/E1;->m:Ljava/util/List;

    .line 52
    iget-object v0, p1, Lio/sentry/E1;->j:Ljava/util/Queue;

    const/4 v1, 0x0

    new-array v2, v1, [Lio/sentry/e;

    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/sentry/e;

    .line 53
    iget-object v2, p1, Lio/sentry/E1;->n:Lio/sentry/w3;

    invoke-virtual {v2}, Lio/sentry/w3;->getMaxBreadcrumbs()I

    move-result v2

    invoke-static {v2}, Lio/sentry/E1;->e(I)Ljava/util/Queue;

    move-result-object v2

    .line 54
    array-length v3, v0

    :goto_1
    if-ge v1, v3, :cond_2

    aget-object v4, v0, v1

    .line 55
    new-instance v5, Lio/sentry/e;

    invoke-direct {v5, v4}, Lio/sentry/e;-><init>(Lio/sentry/e;)V

    .line 56
    invoke-interface {v2, v5}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    .line 57
    :cond_2
    iput-object v2, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 58
    iget-object v0, p1, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 59
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 60
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    if-eqz v2, :cond_3

    .line 61
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 62
    :cond_4
    iput-object v1, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 63
    iget-object v0, p1, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 64
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 65
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    if-eqz v2, :cond_5

    .line 66
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 67
    :cond_6
    iput-object v1, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 68
    new-instance v0, Lio/sentry/protocol/c;

    iget-object v1, p1, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    invoke-direct {v0, v1}, Lio/sentry/protocol/c;-><init>(Lio/sentry/protocol/c;)V

    iput-object v0, p0, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    .line 69
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p1, Lio/sentry/E1;->t:Ljava/util/List;

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lio/sentry/E1;->t:Ljava/util/List;

    .line 70
    iget-object v0, p1, Lio/sentry/E1;->y:Lio/sentry/featureflags/b;

    invoke-interface {v0}, Lio/sentry/featureflags/b;->clone()Lio/sentry/featureflags/b;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/E1;->y:Lio/sentry/featureflags/b;

    .line 71
    new-instance v0, Lio/sentry/x1;

    iget-object p1, p1, Lio/sentry/E1;->u:Lio/sentry/x1;

    invoke-direct {v0, p1}, Lio/sentry/x1;-><init>(Lio/sentry/x1;)V

    iput-object v0, p0, Lio/sentry/E1;->u:Lio/sentry/x1;

    return-void
.end method

.method public constructor <init>(Lio/sentry/w3;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lio/sentry/E1;->d:Ljava/lang/ref/WeakReference;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->i:Ljava/util/List;

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 5
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 6
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->m:Ljava/util/List;

    .line 7
    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Lio/sentry/util/a;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->p:Lio/sentry/util/a;

    .line 8
    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Lio/sentry/util/a;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->q:Lio/sentry/util/a;

    .line 9
    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Lio/sentry/util/a;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->r:Lio/sentry/util/a;

    .line 10
    new-instance v0, Lio/sentry/protocol/c;

    invoke-direct {v0}, Lio/sentry/protocol/c;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    .line 11
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/E1;->t:Ljava/util/List;

    .line 12
    sget-object v0, Lio/sentry/protocol/x;->b:Lio/sentry/protocol/x;

    iput-object v0, p0, Lio/sentry/E1;->v:Lio/sentry/protocol/x;

    .line 13
    invoke-static {}, Lio/sentry/X0;->m()Lio/sentry/X0;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/E1;->w:Lio/sentry/c0;

    .line 14
    new-instance v1, Ljava/util/WeakHashMap;

    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    .line 15
    invoke-static {v1}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/E1;->x:Ljava/util/Map;

    .line 16
    const-string v1, "SentryOptions is required."

    invoke-static {p1, v1}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/w3;

    iput-object v1, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 17
    iget-object v1, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    invoke-virtual {v1}, Lio/sentry/w3;->getMaxBreadcrumbs()I

    move-result v1

    invoke-static {v1}, Lio/sentry/E1;->e(I)Ljava/util/Queue;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 18
    invoke-static {p1}, Lio/sentry/featureflags/a;->a(Lio/sentry/w3;)Lio/sentry/featureflags/b;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/E1;->y:Lio/sentry/featureflags/b;

    .line 19
    new-instance p1, Lio/sentry/x1;

    invoke-direct {p1}, Lio/sentry/x1;-><init>()V

    iput-object p1, p0, Lio/sentry/E1;->u:Lio/sentry/x1;

    .line 20
    iput-object v0, p0, Lio/sentry/E1;->a:Lio/sentry/protocol/x;

    return-void
.end method

.method private V(Lio/sentry/w3$a;Lio/sentry/e;Lio/sentry/H;)Lio/sentry/e;
    .locals 1

    .line 1
    :try_start_0
    invoke-interface {p1, p2, p3}, Lio/sentry/w3$a;->a(Lio/sentry/e;Lio/sentry/H;)Lio/sentry/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return-object p0

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    iget-object p0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 8
    .line 9
    invoke-virtual {p0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p3, Lio/sentry/f3;->ERROR:Lio/sentry/f3;

    .line 14
    .line 15
    const-string v0, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb."

    .line 16
    .line 17
    invoke-interface {p0, p3, v0, p1}, Lio/sentry/ILogger;->b(Lio/sentry/f3;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    const-string p0, "sentry:message"

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p2, p0, p1}, Lio/sentry/e;->x(Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-object p2
.end method

.method static e(I)Ljava/util/Queue;
    .locals 1

    .line 1
    if-lez p0, :cond_0

    .line 2
    .line 3
    new-instance v0, Lio/sentry/f;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lio/sentry/f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lio/sentry/a4;->d(Ljava/util/Queue;)Lio/sentry/a4;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance p0, Lio/sentry/u;

    .line 14
    .line 15
    invoke-direct {p0}, Lio/sentry/u;-><init>()V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lio/sentry/E1;->g:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/sentry/E1;->H()Lio/sentry/protocol/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lio/sentry/protocol/c;->d()Lio/sentry/protocol/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lio/sentry/protocol/a;

    .line 14
    .line 15
    invoke-direct {v1}, Lio/sentry/protocol/a;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lio/sentry/protocol/c;->o(Lio/sentry/protocol/a;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    if-nez p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {v1, p1}, Lio/sentry/protocol/a;->x(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lio/sentry/protocol/a;->x(Ljava/util/List;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-object p0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 41
    .line 42
    invoke-virtual {p0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lio/sentry/Z;

    .line 61
    .line 62
    invoke-interface {p1, v0}, Lio/sentry/Z;->l(Lio/sentry/protocol/c;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    return-void
.end method

.method public B()Lio/sentry/c0;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->w:Lio/sentry/c0;

    .line 2
    .line 3
    return-object p0
.end method

.method public C()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/util/c;->b(Ljava/util/Map;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public D()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 7
    .line 8
    invoke-virtual {v0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lio/sentry/Z;

    .line 27
    .line 28
    iget-object v2, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 29
    .line 30
    invoke-interface {v1, v2}, Lio/sentry/Z;->g(Ljava/util/Collection;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public E()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->m:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public F()Ljava/util/List;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/E1;->t:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public G(Lio/sentry/V2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/w3;->isTracingEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lio/sentry/j2;->O()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lio/sentry/E1;->x:Ljava/util/Map;

    .line 16
    .line 17
    invoke-virtual {p1}, Lio/sentry/j2;->O()Ljava/lang/Throwable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lio/sentry/util/h;->a(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lio/sentry/util/x;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lio/sentry/util/x;->a()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    invoke-virtual {p1}, Lio/sentry/j2;->C()Lio/sentry/protocol/c;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Lio/sentry/protocol/c;->j()Lio/sentry/Q3;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lio/sentry/h0;

    .line 56
    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    invoke-virtual {p1}, Lio/sentry/j2;->C()Lio/sentry/protocol/c;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v0}, Lio/sentry/h0;->p()Lio/sentry/Q3;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v1, v0}, Lio/sentry/protocol/c;->z(Lio/sentry/Q3;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    invoke-virtual {p0}, Lio/sentry/util/x;->b()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    check-cast p0, Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {p1}, Lio/sentry/V2;->w0()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-nez v0, :cond_1

    .line 81
    .line 82
    if-eqz p0, :cond_1

    .line 83
    .line 84
    invoke-virtual {p1, p0}, Lio/sentry/V2;->H0(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    return-void
.end method

.method public H()Lio/sentry/protocol/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public I(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Lio/sentry/protocol/c;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 10
    .line 11
    invoke-virtual {p1}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Lio/sentry/Z;

    .line 30
    .line 31
    iget-object v0, p0, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    .line 32
    .line 33
    invoke-interface {p2, v0}, Lio/sentry/Z;->l(Lio/sentry/protocol/c;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :goto_1
    return-void
.end method

.method public J()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 3
    .line 4
    return-void
.end method

.method public K(Lio/sentry/E1$a;)Lio/sentry/x1;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->r:Lio/sentry/util/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lio/sentry/E1;->u:Lio/sentry/x1;

    .line 8
    .line 9
    invoke-interface {p1, v1}, Lio/sentry/E1$a;->a(Lio/sentry/x1;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Lio/sentry/x1;

    .line 13
    .line 14
    iget-object p0, p0, Lio/sentry/E1;->u:Lio/sentry/x1;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lio/sentry/x1;-><init>(Lio/sentry/x1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-object p1

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_1
    move-exception p1

    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    throw p0
.end method

.method public L()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public M(Lio/sentry/E1$c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->q:Lio/sentry/util/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object p0, p0, Lio/sentry/E1;->c:Lio/sentry/j0;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lio/sentry/E1$c;->a(Lio/sentry/j0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_1
    move-exception p1

    .line 26
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    throw p0
.end method

.method public N(Lio/sentry/protocol/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/E1;->a:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-void
.end method

.method public O(Lio/sentry/j0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->q:Lio/sentry/util/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iput-object p1, p0, Lio/sentry/E1;->c:Lio/sentry/j0;

    .line 8
    .line 9
    iget-object v1, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 10
    .line 11
    invoke-virtual {v1}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lio/sentry/Z;

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-interface {p1}, Lio/sentry/j0;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {v2, v3}, Lio/sentry/Z;->m(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1}, Lio/sentry/h0;->p()Lio/sentry/Q3;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v2, v3, p0}, Lio/sentry/Z;->j(Lio/sentry/Q3;Lio/sentry/Y;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    const/4 v3, 0x0

    .line 51
    invoke-interface {v2, v3}, Lio/sentry/Z;->m(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2, v3, p0}, Lio/sentry/Z;->j(Lio/sentry/Q3;Lio/sentry/Y;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void

    .line 64
    :goto_1
    if-eqz v0, :cond_3

    .line 65
    .line 66
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catchall_1
    move-exception p1

    .line 71
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_2
    throw p0
.end method

.method public P()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public Q()Lio/sentry/protocol/I;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->f:Lio/sentry/protocol/I;

    .line 2
    .line 3
    return-object p0
.end method

.method public R()Lio/sentry/protocol/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->h:Lio/sentry/protocol/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public S()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->m:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/util/f;->a(Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public T()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->c:Lio/sentry/j0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lio/sentry/j0;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lio/sentry/E1;->e:Ljava/lang/String;

    .line 11
    .line 12
    return-object p0
.end method

.method public U(Lio/sentry/x1;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lio/sentry/E1;->u:Lio/sentry/x1;

    .line 2
    .line 3
    invoke-virtual {p1}, Lio/sentry/x1;->g()Lio/sentry/Q3;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 8
    .line 9
    invoke-virtual {v0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lio/sentry/Z;

    .line 28
    .line 29
    invoke-interface {v1, p1, p0}, Lio/sentry/Z;->j(Lio/sentry/Q3;Lio/sentry/Y;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public W()Lio/sentry/protocol/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->a:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public X(Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 10
    .line 11
    invoke-virtual {v0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lio/sentry/Z;

    .line 30
    .line 31
    invoke-interface {v1, p1}, Lio/sentry/Z;->b(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lio/sentry/Z;->h(Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    :goto_1
    return-void
.end method

.method public Y(Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 10
    .line 11
    invoke-virtual {v0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lio/sentry/Z;

    .line 30
    .line 31
    invoke-interface {v1, p1}, Lio/sentry/Z;->f(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Lio/sentry/Z;->e(Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    :goto_1
    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lio/sentry/E1;->X(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_1
    iget-object v0, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 16
    .line 17
    invoke-virtual {v0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lio/sentry/Z;

    .line 36
    .line 37
    invoke-interface {v1, p1, p2}, Lio/sentry/Z;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 41
    .line 42
    invoke-interface {v1, v2}, Lio/sentry/Z;->h(Ljava/util/Map;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    :goto_1
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->t:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Lio/sentry/e;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/sentry/E1;->f(Lio/sentry/e;Lio/sentry/H;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public clear()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lio/sentry/E1;->b:Lio/sentry/f3;

    .line 3
    .line 4
    iput-object v0, p0, Lio/sentry/E1;->f:Lio/sentry/protocol/I;

    .line 5
    .line 6
    iput-object v0, p0, Lio/sentry/E1;->h:Lio/sentry/protocol/o;

    .line 7
    .line 8
    iput-object v0, p0, Lio/sentry/E1;->g:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p0, Lio/sentry/E1;->i:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lio/sentry/E1;->D()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lio/sentry/E1;->m:Ljava/util/List;

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lio/sentry/E1;->p()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lio/sentry/E1;->b()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public clone()Lio/sentry/Y;
    .locals 1

    .line 2
    new-instance v0, Lio/sentry/E1;

    invoke-direct {v0, p0}, Lio/sentry/E1;-><init>(Lio/sentry/E1;)V

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/E1;->clone()Lio/sentry/Y;

    move-result-object p0

    return-object p0
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lio/sentry/E1;->Y(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_1
    iget-object v0, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 16
    .line 17
    invoke-virtual {v0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lio/sentry/Z;

    .line 36
    .line 37
    invoke-interface {v1, p1, p2}, Lio/sentry/Z;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lio/sentry/E1;->k:Ljava/util/Map;

    .line 41
    .line 42
    invoke-interface {v1, v2}, Lio/sentry/Z;->e(Ljava/util/Map;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    :goto_1
    return-void
.end method

.method public f(Lio/sentry/e;Lio/sentry/H;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    iget-object v0, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 4
    .line 5
    instance-of v0, v0, Lio/sentry/u;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    if-nez p2, :cond_1

    .line 11
    .line 12
    new-instance p2, Lio/sentry/H;

    .line 13
    .line 14
    invoke-direct {p2}, Lio/sentry/H;-><init>()V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 18
    .line 19
    invoke-virtual {v0}, Lio/sentry/w3;->getBeforeBreadcrumb()Lio/sentry/w3$a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-direct {p0, v0, p1, p2}, Lio/sentry/E1;->V(Lio/sentry/w3$a;Lio/sentry/e;Lio/sentry/H;)Lio/sentry/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :cond_2
    if-eqz p1, :cond_3

    .line 30
    .line 31
    iget-object p2, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 32
    .line 33
    invoke-interface {p2, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 37
    .line 38
    invoke-virtual {p2}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lio/sentry/Z;

    .line 57
    .line 58
    invoke-interface {v0, p1}, Lio/sentry/Z;->c(Lio/sentry/e;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 62
    .line 63
    invoke-interface {v0, v1}, Lio/sentry/Z;->g(Ljava/util/Collection;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    iget-object p0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 68
    .line 69
    invoke-virtual {p0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sget-object p1, Lio/sentry/f3;->INFO:Lio/sentry/f3;

    .line 74
    .line 75
    const/4 p2, 0x0

    .line 76
    new-array p2, p2, [Ljava/lang/Object;

    .line 77
    .line 78
    const-string v0, "Breadcrumb was dropped by beforeBreadcrumb"

    .line 79
    .line 80
    invoke-interface {p0, p1, v0, p2}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_4
    :goto_1
    return-void
.end method

.method public g()Lio/sentry/protocol/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->y:Lio/sentry/featureflags/b;

    .line 2
    .line 3
    invoke-interface {p0}, Lio/sentry/featureflags/b;->g()Lio/sentry/protocol/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getExtras()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->l:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/Throwable;Lio/sentry/h0;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "throwable is required"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "span is required"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "transactionName is required"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lio/sentry/util/w;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Lio/sentry/util/h;->a(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lio/sentry/E1;->x:Ljava/util/Map;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object p0, p0, Lio/sentry/E1;->x:Ljava/util/Map;

    .line 29
    .line 30
    new-instance v0, Lio/sentry/util/x;

    .line 31
    .line 32
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    invoke-direct {v1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v0, v1, p3}, Lio/sentry/util/x;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public i(Lio/sentry/protocol/x;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lio/sentry/E1;->v:Lio/sentry/protocol/x;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 4
    .line 5
    invoke-virtual {p0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lio/sentry/Z;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lio/sentry/Z;->i(Lio/sentry/protocol/x;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public j()Lio/sentry/w3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 2
    .line 3
    return-object p0
.end method

.method public k(Lio/sentry/protocol/I;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lio/sentry/E1;->f:Lio/sentry/protocol/I;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 4
    .line 5
    invoke-virtual {p0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lio/sentry/Z;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lio/sentry/Z;->k(Lio/sentry/protocol/I;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public l()Lio/sentry/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->c:Lio/sentry/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Lio/sentry/L3;
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->p:Lio/sentry/util/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 13
    .line 14
    invoke-virtual {v1}, Lio/sentry/L3;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 18
    .line 19
    invoke-virtual {v1}, Lio/sentry/w3;->getContinuousProfiler()Lio/sentry/N;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lio/sentry/N;->e()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 27
    .line 28
    invoke-virtual {v1}, Lio/sentry/L3;->b()Lio/sentry/L3;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v2, p0, Lio/sentry/E1;->o:Lio/sentry/L3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    move-object v2, v1

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-object v2

    .line 44
    :goto_1
    if-eqz v0, :cond_2

    .line 45
    .line 46
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catchall_1
    move-exception v0

    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_2
    throw p0
.end method

.method public n()Lio/sentry/E1$d;
    .locals 8

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->p:Lio/sentry/util/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 12
    .line 13
    invoke-virtual {v1}, Lio/sentry/L3;->c()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 17
    .line 18
    invoke-virtual {v1}, Lio/sentry/w3;->getContinuousProfiler()Lio/sentry/N;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1}, Lio/sentry/N;->e()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    :goto_0
    iget-object v1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 29
    .line 30
    iget-object v2, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 31
    .line 32
    invoke-virtual {v2}, Lio/sentry/w3;->getRelease()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v3, 0x0

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    new-instance v2, Lio/sentry/L3;

    .line 40
    .line 41
    iget-object v4, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 42
    .line 43
    invoke-virtual {v4}, Lio/sentry/w3;->getDistinctId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    iget-object v5, p0, Lio/sentry/E1;->f:Lio/sentry/protocol/I;

    .line 48
    .line 49
    iget-object v6, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 50
    .line 51
    invoke-virtual {v6}, Lio/sentry/w3;->getEnvironment()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    iget-object v7, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 56
    .line 57
    invoke-virtual {v7}, Lio/sentry/w3;->getRelease()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-direct {v2, v4, v5, v6, v7}, Lio/sentry/L3;-><init>(Ljava/lang/String;Lio/sentry/protocol/I;Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iput-object v2, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 65
    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    invoke-virtual {v1}, Lio/sentry/L3;->b()Lio/sentry/L3;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    :cond_1
    new-instance v1, Lio/sentry/E1$d;

    .line 73
    .line 74
    iget-object p0, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 75
    .line 76
    invoke-virtual {p0}, Lio/sentry/L3;->b()Lio/sentry/L3;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-direct {v1, p0, v3}, Lio/sentry/E1$d;-><init>(Lio/sentry/L3;Lio/sentry/L3;)V

    .line 81
    .line 82
    .line 83
    move-object v3, v1

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    iget-object p0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 86
    .line 87
    invoke-virtual {p0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    sget-object v1, Lio/sentry/f3;->WARNING:Lio/sentry/f3;

    .line 92
    .line 93
    const-string v2, "Release is not set on SentryOptions. Session could not be started"

    .line 94
    .line 95
    const/4 v4, 0x0

    .line 96
    new-array v4, v4, [Ljava/lang/Object;

    .line 97
    .line 98
    invoke-interface {p0, v1, v2, v4}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    .line 100
    .line 101
    :goto_1
    if-eqz v0, :cond_3

    .line 102
    .line 103
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 104
    .line 105
    .line 106
    :cond_3
    return-object v3

    .line 107
    :goto_2
    if-eqz v0, :cond_4

    .line 108
    .line 109
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :catchall_1
    move-exception v0

    .line 114
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    :goto_3
    throw p0
.end method

.method public o(Lio/sentry/w3;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 2
    .line 3
    iget-object v0, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 4
    .line 5
    invoke-virtual {p1}, Lio/sentry/w3;->getMaxBreadcrumbs()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Lio/sentry/E1;->e(I)Ljava/util/Queue;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lio/sentry/e;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lio/sentry/E1;->c(Lio/sentry/e;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public p()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->q:Lio/sentry/util/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :try_start_0
    iput-object v1, p0, Lio/sentry/E1;->c:Lio/sentry/j0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iput-object v1, p0, Lio/sentry/E1;->e:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p0, Lio/sentry/E1;->n:Lio/sentry/w3;

    .line 18
    .line 19
    invoke-virtual {v0}, Lio/sentry/w3;->getScopeObservers()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lio/sentry/Z;

    .line 38
    .line 39
    invoke-interface {v2, v1}, Lio/sentry/Z;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v2, v1, p0}, Lio/sentry/Z;->j(Lio/sentry/Q3;Lio/sentry/Y;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catchall_1
    move-exception v0

    .line 55
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_1
    throw p0
.end method

.method public q()Lio/sentry/featureflags/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->y:Lio/sentry/featureflags/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public r(Lio/sentry/c0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/E1;->w:Lio/sentry/c0;

    .line 2
    .line 3
    return-void
.end method

.method public s()Lio/sentry/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->d:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lio/sentry/h0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object p0, p0, Lio/sentry/E1;->c:Lio/sentry/j0;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-interface {p0}, Lio/sentry/j0;->k()Lio/sentry/h0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    return-object p0
.end method

.method public t(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p0, p0, Lio/sentry/E1;->s:Lio/sentry/protocol/c;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lio/sentry/protocol/c;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public u()Lio/sentry/L3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 2
    .line 3
    return-object p0
.end method

.method public v()Ljava/util/Queue;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->j:Ljava/util/Queue;

    .line 2
    .line 3
    return-object p0
.end method

.method public w()Lio/sentry/f3;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->b:Lio/sentry/f3;

    .line 2
    .line 3
    return-object p0
.end method

.method public x()Lio/sentry/protocol/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->v:Lio/sentry/protocol/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public y()Lio/sentry/x1;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/E1;->u:Lio/sentry/x1;

    .line 2
    .line 3
    return-object p0
.end method

.method public z(Lio/sentry/E1$b;)Lio/sentry/L3;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/E1;->p:Lio/sentry/util/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/sentry/util/a;->a()Lio/sentry/e0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 8
    .line 9
    invoke-interface {p1, v1}, Lio/sentry/E1$b;->a(Lio/sentry/L3;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lio/sentry/E1;->o:Lio/sentry/L3;

    .line 17
    .line 18
    invoke-virtual {p0}, Lio/sentry/L3;->b()Lio/sentry/L3;

    .line 19
    .line 20
    .line 21
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    :goto_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Lio/sentry/e0;->close()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-object p0

    .line 32
    :goto_1
    if-eqz v0, :cond_2

    .line 33
    .line 34
    :try_start_1
    invoke-interface {v0}, Lio/sentry/e0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_2
    throw p0
.end method
