.class public LG0/i;
.super Landroidx/work/x;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final j:Ljava/lang/String;

.field private static k:LG0/i;

.field private static l:LG0/i;

.field private static final m:Ljava/lang/Object;


# instance fields
.field private a:Landroid/content/Context;

.field private b:Landroidx/work/b;

.field private c:Landroidx/work/impl/WorkDatabase;

.field private d:LP0/a;

.field private e:Ljava/util/List;

.field private f:LG0/d;

.field private g:LO0/h;

.field private h:Z

.field private i:Landroid/content/BroadcastReceiver$PendingResult;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkManagerImpl"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/work/m;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LG0/i;->j:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput-object v0, LG0/i;->k:LG0/i;

    .line 11
    .line 12
    sput-object v0, LG0/i;->l:LG0/i;

    .line 13
    .line 14
    new-instance v0, Ljava/lang/Object;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, LG0/i;->m:Ljava/lang/Object;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/b;LP0/a;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Landroidx/work/t;->a:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, LG0/i;-><init>(Landroid/content/Context;Landroidx/work/b;LP0/a;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/b;LP0/a;Landroidx/work/impl/WorkDatabase;)V
    .locals 10

    .line 7
    invoke-direct {p0}, Landroidx/work/x;-><init>()V

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 9
    new-instance v1, Landroidx/work/m$a;

    invoke-virtual {p2}, Landroidx/work/b;->j()I

    move-result v2

    invoke-direct {v1, v2}, Landroidx/work/m$a;-><init>(I)V

    invoke-static {v1}, Landroidx/work/m;->e(Landroidx/work/m;)V

    .line 10
    invoke-virtual {p0, v0, p2, p3}, LG0/i;->j(Landroid/content/Context;Landroidx/work/b;LP0/a;)Ljava/util/List;

    move-result-object v8

    .line 11
    new-instance v3, LG0/d;

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move-object v7, p4

    invoke-direct/range {v3 .. v8}, LG0/d;-><init>(Landroid/content/Context;Landroidx/work/b;LP0/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    move-object v9, v3

    move-object v3, p0

    .line 12
    invoke-direct/range {v3 .. v9}, LG0/i;->u(Landroid/content/Context;Landroidx/work/b;LP0/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;LG0/d;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/b;LP0/a;Z)V
    .locals 2

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 4
    invoke-interface {p3}, LP0/a;->getBackgroundExecutor()LO0/j;

    move-result-object v1

    .line 5
    invoke-static {v0, v1, p4}, Landroidx/work/impl/WorkDatabase;->D(Landroid/content/Context;Ljava/util/concurrent/Executor;Z)Landroidx/work/impl/WorkDatabase;

    move-result-object p4

    .line 6
    invoke-direct {p0, p1, p2, p3, p4}, LG0/i;-><init>(Landroid/content/Context;Landroidx/work/b;LP0/a;Landroidx/work/impl/WorkDatabase;)V

    return-void
.end method

.method public static h(Landroid/content/Context;Landroidx/work/b;)V
    .locals 4

    .line 1
    sget-object v0, LG0/i;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LG0/i;->k:LG0/i;

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    sget-object v2, LG0/i;->l:LG0/i;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string p1, "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    if-nez v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object v1, LG0/i;->l:LG0/i;

    .line 30
    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    new-instance v1, LG0/i;

    .line 34
    .line 35
    new-instance v2, LP0/b;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroidx/work/b;->l()Ljava/util/concurrent/Executor;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-direct {v2, v3}, LP0/b;-><init>(Ljava/util/concurrent/Executor;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v1, p0, p1, v2}, LG0/i;-><init>(Landroid/content/Context;Landroidx/work/b;LP0/a;)V

    .line 45
    .line 46
    .line 47
    sput-object v1, LG0/i;->l:LG0/i;

    .line 48
    .line 49
    :cond_2
    sget-object p0, LG0/i;->l:LG0/i;

    .line 50
    .line 51
    sput-object p0, LG0/i;->k:LG0/i;

    .line 52
    .line 53
    :cond_3
    monitor-exit v0

    .line 54
    return-void

    .line 55
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    throw p0
.end method

.method public static n()LG0/i;
    .locals 2

    .line 1
    sget-object v0, LG0/i;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LG0/i;->k:LG0/i;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-object v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, LG0/i;->l:LG0/i;

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-object v1

    .line 16
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public static o(Landroid/content/Context;)LG0/i;
    .locals 2

    .line 1
    sget-object v0, LG0/i;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, LG0/i;->n()LG0/i;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-object v1

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v1, "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."

    .line 20
    .line 21
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p0
.end method

.method private u(Landroid/content/Context;Landroidx/work/b;LP0/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;LG0/d;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LG0/i;->a:Landroid/content/Context;

    .line 6
    .line 7
    iput-object p2, p0, LG0/i;->b:Landroidx/work/b;

    .line 8
    .line 9
    iput-object p3, p0, LG0/i;->d:LP0/a;

    .line 10
    .line 11
    iput-object p4, p0, LG0/i;->c:Landroidx/work/impl/WorkDatabase;

    .line 12
    .line 13
    iput-object p5, p0, LG0/i;->e:Ljava/util/List;

    .line 14
    .line 15
    iput-object p6, p0, LG0/i;->f:LG0/d;

    .line 16
    .line 17
    new-instance p2, LO0/h;

    .line 18
    .line 19
    invoke-direct {p2, p4}, LO0/h;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, LG0/i;->g:LO0/h;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    iput-boolean p2, p0, LG0/i;->h:Z

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->isDeviceProtectedStorage()Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-nez p2, :cond_0

    .line 32
    .line 33
    iget-object p2, p0, LG0/i;->d:LP0/a;

    .line 34
    .line 35
    new-instance p3, Landroidx/work/impl/utils/ForceStopRunnable;

    .line 36
    .line 37
    invoke-direct {p3, p1, p0}, Landroidx/work/impl/utils/ForceStopRunnable;-><init>(Landroid/content/Context;LG0/i;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p2, p3}, LP0/a;->b(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "Cannot initialize WorkManager in direct boot mode"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0
.end method


# virtual methods
.method public A(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LG0/i;->d:LP0/a;

    .line 2
    .line 3
    new-instance v1, LO0/l;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, p1, v2}, LO0/l;-><init>(LG0/i;Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, LP0/a;->b(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public B(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LG0/i;->d:LP0/a;

    .line 2
    .line 3
    new-instance v1, LO0/l;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, LO0/l;-><init>(LG0/i;Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, LP0/a;->b(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public a(Ljava/lang/String;)Landroidx/work/p;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, p0, v0}, LO0/a;->c(Ljava/lang/String;LG0/i;Z)LO0/a;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iget-object p0, p0, LG0/i;->d:LP0/a;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LP0/a;->b(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LO0/a;->d()Landroidx/work/p;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public c(Ljava/util/List;)Landroidx/work/p;
    .locals 1

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LG0/g;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LG0/g;-><init>(LG0/i;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, LG0/g;->a()Landroidx/work/p;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string p1, "enqueue needs at least one WorkRequest."

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public d(Ljava/lang/String;Landroidx/work/f;Landroidx/work/r;)Landroidx/work/p;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LG0/i;->k(Ljava/lang/String;Landroidx/work/f;Landroidx/work/r;)LG0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LG0/g;->a()Landroidx/work/p;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public f(Ljava/lang/String;Landroidx/work/g;Ljava/util/List;)Landroidx/work/p;
    .locals 1

    .line 1
    new-instance v0, LG0/g;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LG0/g;-><init>(LG0/i;Ljava/lang/String;Landroidx/work/g;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LG0/g;->a()Landroidx/work/p;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public i(Ljava/util/UUID;)Landroidx/work/p;
    .locals 0

    .line 1
    invoke-static {p1, p0}, LO0/a;->b(Ljava/util/UUID;LG0/i;)LO0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, LG0/i;->d:LP0/a;

    .line 6
    .line 7
    invoke-interface {p0, p1}, LP0/a;->b(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, LO0/a;->d()Landroidx/work/p;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public j(Landroid/content/Context;Landroidx/work/b;LP0/a;)Ljava/util/List;
    .locals 2

    .line 1
    invoke-static {p1, p0}, LG0/f;->a(Landroid/content/Context;LG0/i;)LG0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LH0/b;

    .line 6
    .line 7
    invoke-direct {v1, p1, p2, p3, p0}, LH0/b;-><init>(Landroid/content/Context;Landroidx/work/b;LP0/a;LG0/i;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x2

    .line 11
    new-array p0, p0, [LG0/e;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    aput-object v0, p0, p1

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    aput-object v1, p0, p1

    .line 18
    .line 19
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public k(Ljava/lang/String;Landroidx/work/f;Landroidx/work/r;)LG0/g;
    .locals 1

    .line 1
    sget-object v0, Landroidx/work/f;->b:Landroidx/work/f;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    sget-object p2, Landroidx/work/g;->b:Landroidx/work/g;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p2, Landroidx/work/g;->a:Landroidx/work/g;

    .line 9
    .line 10
    :goto_0
    new-instance v0, LG0/g;

    .line 11
    .line 12
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-direct {v0, p0, p1, p2, p3}, LG0/g;-><init>(LG0/i;Ljava/lang/String;Landroidx/work/g;Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public l()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LG0/i;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Landroidx/work/b;
    .locals 0

    .line 1
    iget-object p0, p0, LG0/i;->b:Landroidx/work/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public p()LO0/h;
    .locals 0

    .line 1
    iget-object p0, p0, LG0/i;->g:LO0/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public q()LG0/d;
    .locals 0

    .line 1
    iget-object p0, p0, LG0/i;->f:LG0/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public r()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LG0/i;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public s()Landroidx/work/impl/WorkDatabase;
    .locals 0

    .line 1
    iget-object p0, p0, LG0/i;->c:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    return-object p0
.end method

.method public t()LP0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LG0/i;->d:LP0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public v()V
    .locals 2

    .line 1
    sget-object v0, LG0/i;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, LG0/i;->h:Z

    .line 6
    .line 7
    iget-object v1, p0, LG0/i;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, LG0/i;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0
.end method

.method public w()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LG0/i;->l()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI0/c;->b(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->M()LN0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, LN0/q;->s()I

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LG0/i;->m()Landroidx/work/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p0}, LG0/i;->r()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {v0, v1, p0}, LG0/f;->b(Landroidx/work/b;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public x(Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 2

    .line 1
    sget-object v0, LG0/i;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, LG0/i;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 5
    .line 6
    iget-boolean v1, p0, LG0/i;->h:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, LG0/i;->i:Landroid/content/BroadcastReceiver$PendingResult;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p0
.end method

.method public y(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LG0/i;->z(Ljava/lang/String;Landroidx/work/WorkerParameters$a;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public z(Ljava/lang/String;Landroidx/work/WorkerParameters$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG0/i;->d:LP0/a;

    .line 2
    .line 3
    new-instance v1, LO0/k;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, LO0/k;-><init>(LG0/i;Ljava/lang/String;Landroidx/work/WorkerParameters$a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, LP0/a;->b(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
