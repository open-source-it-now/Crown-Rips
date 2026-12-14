.class public LO0/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field static final i:Ljava/lang/String;


# instance fields
.field final a:Landroidx/work/impl/utils/futures/c;

.field final b:Landroid/content/Context;

.field final c:LN0/p;

.field final d:Landroidx/work/ListenableWorker;

.field final e:Landroidx/work/i;

.field final f:LP0/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkForegroundRunnable"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/work/m;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LO0/n;->i:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LN0/p;Landroidx/work/ListenableWorker;Landroidx/work/i;LP0/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroidx/work/impl/utils/futures/c;->s()Landroidx/work/impl/utils/futures/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LO0/n;->a:Landroidx/work/impl/utils/futures/c;

    .line 9
    .line 10
    iput-object p1, p0, LO0/n;->b:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p2, p0, LO0/n;->c:LN0/p;

    .line 13
    .line 14
    iput-object p3, p0, LO0/n;->d:Landroidx/work/ListenableWorker;

    .line 15
    .line 16
    iput-object p4, p0, LO0/n;->e:Landroidx/work/i;

    .line 17
    .line 18
    iput-object p5, p0, LO0/n;->f:LP0/a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public a()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 0

    .line 1
    iget-object p0, p0, LO0/n;->a:Landroidx/work/impl/utils/futures/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, LO0/n;->c:LN0/p;

    .line 2
    .line 3
    iget-boolean v0, v0, LN0/p;->q:Z

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, LI/a;->c()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Landroidx/work/impl/utils/futures/c;->s()Landroidx/work/impl/utils/futures/c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LO0/n;->f:LP0/a;

    .line 19
    .line 20
    invoke-interface {v1}, LP0/a;->a()Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, LO0/n$a;

    .line 25
    .line 26
    invoke-direct {v2, p0, v0}, LO0/n$a;-><init>(LO0/n;Landroidx/work/impl/utils/futures/c;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, LO0/n$b;

    .line 33
    .line 34
    invoke-direct {v1, p0, v0}, LO0/n$b;-><init>(LO0/n;Landroidx/work/impl/utils/futures/c;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, LO0/n;->f:LP0/a;

    .line 38
    .line 39
    invoke-interface {p0}, LP0/a;->a()Ljava/util/concurrent/Executor;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v0, v1, p0}, Landroidx/work/impl/utils/futures/a;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    :goto_0
    iget-object p0, p0, LO0/n;->a:Landroidx/work/impl/utils/futures/c;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-virtual {p0, v0}, Landroidx/work/impl/utils/futures/c;->o(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method
