.class public final Landroidx/room/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Landroidx/room/c;

.field private final c:Ljava/util/concurrent/Executor;

.field private final d:Landroid/content/Context;

.field private e:I

.field public f:Landroidx/room/c$c;

.field private g:Landroidx/room/b;

.field private final h:Landroidx/room/a;

.field private final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final j:Landroid/content/ServiceConnection;

.field private final k:Ljava/lang/Runnable;

.field private final l:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroidx/room/c;Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "serviceIntent"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "invalidationTracker"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "executor"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Landroidx/room/d;->a:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p4, p0, Landroidx/room/d;->b:Landroidx/room/c;

    .line 32
    .line 33
    iput-object p5, p0, Landroidx/room/d;->c:Ljava/util/concurrent/Executor;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Landroidx/room/d;->d:Landroid/content/Context;

    .line 40
    .line 41
    new-instance p2, Landroidx/room/d$b;

    .line 42
    .line 43
    invoke-direct {p2, p0}, Landroidx/room/d$b;-><init>(Landroidx/room/d;)V

    .line 44
    .line 45
    .line 46
    iput-object p2, p0, Landroidx/room/d;->h:Landroidx/room/a;

    .line 47
    .line 48
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 49
    .line 50
    const/4 p5, 0x0

    .line 51
    invoke-direct {p2, p5}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 52
    .line 53
    .line 54
    iput-object p2, p0, Landroidx/room/d;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 55
    .line 56
    new-instance p2, Landroidx/room/d$c;

    .line 57
    .line 58
    invoke-direct {p2, p0}, Landroidx/room/d$c;-><init>(Landroidx/room/d;)V

    .line 59
    .line 60
    .line 61
    iput-object p2, p0, Landroidx/room/d;->j:Landroid/content/ServiceConnection;

    .line 62
    .line 63
    new-instance v0, Lq0/m;

    .line 64
    .line 65
    invoke-direct {v0, p0}, Lq0/m;-><init>(Landroidx/room/d;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Landroidx/room/d;->k:Ljava/lang/Runnable;

    .line 69
    .line 70
    new-instance v0, Lq0/n;

    .line 71
    .line 72
    invoke-direct {v0, p0}, Lq0/n;-><init>(Landroidx/room/d;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Landroidx/room/d;->l:Ljava/lang/Runnable;

    .line 76
    .line 77
    invoke-virtual {p4}, Landroidx/room/c;->i()Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object p4

    .line 81
    invoke-interface {p4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 82
    .line 83
    .line 84
    move-result-object p4

    .line 85
    new-array p5, p5, [Ljava/lang/String;

    .line 86
    .line 87
    invoke-interface {p4, p5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p4

    .line 91
    check-cast p4, [Ljava/lang/String;

    .line 92
    .line 93
    new-instance p5, Landroidx/room/d$a;

    .line 94
    .line 95
    invoke-direct {p5, p0, p4}, Landroidx/room/d$a;-><init>(Landroidx/room/d;[Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p5}, Landroidx/room/d;->l(Landroidx/room/c$c;)V

    .line 99
    .line 100
    .line 101
    const/4 p0, 0x1

    .line 102
    invoke-virtual {p1, p3, p2, p0}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public static synthetic a(Landroidx/room/d;)V
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/room/d;->k(Landroidx/room/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/room/d;)V
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/room/d;->n(Landroidx/room/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final k(Landroidx/room/d;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/room/d;->b:Landroidx/room/c;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/room/d;->f()Landroidx/room/c$c;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Landroidx/room/c;->n(Landroidx/room/c$c;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static final n(Landroidx/room/d;)V
    .locals 3

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Landroidx/room/d;->g:Landroidx/room/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/room/d;->h:Landroidx/room/a;

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/room/d;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, Landroidx/room/b;->e(Landroidx/room/a;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Landroidx/room/d;->e:I

    .line 19
    .line 20
    iget-object v0, p0, Landroidx/room/d;->b:Landroidx/room/c;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/room/d;->f()Landroidx/room/c$c;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0, p0}, Landroidx/room/c;->c(Landroidx/room/c$c;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :catch_0
    move-exception p0

    .line 31
    const-string v0, "ROOM"

    .line 32
    .line 33
    const-string v1, "Cannot register multi-instance invalidation callback"

    .line 34
    .line 35
    invoke-static {v0, v1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 36
    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/room/d;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public final d()Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/d;->c:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Landroidx/room/c;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/d;->b:Landroidx/room/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Landroidx/room/c$c;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/d;->f:Landroidx/room/c$c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "observer"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0
.end method

.method public final g()Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/d;->l:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Landroidx/room/b;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/d;->g:Landroidx/room/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/d;->k:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/room/d;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l(Landroidx/room/c$c;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/room/d;->f:Landroidx/room/c$c;

    .line 7
    .line 8
    return-void
.end method

.method public final m(Landroidx/room/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/room/d;->g:Landroidx/room/b;

    .line 2
    .line 3
    return-void
.end method
