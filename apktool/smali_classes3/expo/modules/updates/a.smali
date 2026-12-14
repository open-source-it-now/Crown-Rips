.class public final Lexpo/modules/updates/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lexpo/modules/updates/c;
.implements Ld8/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/updates/a$a;,
        Lexpo/modules/updates/a$b;
    }
.end annotation


# static fields
.field public static final p:Lexpo/modules/updates/a$a;

.field private static final q:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Ljava/lang/Exception;

.field private c:Ljava/lang/ref/WeakReference;

.field private final d:LP9/O;

.field private final e:LW7/g;

.field private final f:LT7/a;

.field private final g:Lb8/g;

.field private h:Z

.field private i:Ljava/lang/Long;

.field private j:Ljava/lang/Long;

.field private k:LU7/b;

.field private final l:LP9/x;

.field private final m:LY9/a;

.field private n:Ljava/lang/ref/WeakReference;

.field private final o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lexpo/modules/updates/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lexpo/modules/updates/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lexpo/modules/updates/a;->p:Lexpo/modules/updates/a$a;

    .line 8
    .line 9
    const-class v0, Lexpo/modules/updates/a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lexpo/modules/updates/a;->q:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/Exception;)V
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lexpo/modules/updates/a;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Lexpo/modules/updates/a;->b:Ljava/lang/Exception;

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-static {p2, v0, p2}, LP9/W0;->b(LP9/B0;ILjava/lang/Object;)LP9/A;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {}, LP9/f0;->b()LP9/K;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v1, v2}, Lkotlin/coroutines/CoroutineContext;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, LP9/P;->a(Lkotlin/coroutines/CoroutineContext;)LP9/O;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lexpo/modules/updates/a;->d:LP9/O;

    .line 32
    .line 33
    new-instance v2, LW7/g;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v3, "getFilesDir(...)"

    .line 40
    .line 41
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v2, p1}, LW7/g;-><init>(Ljava/io/File;)V

    .line 45
    .line 46
    .line 47
    iput-object v2, p0, Lexpo/modules/updates/a;->e:LW7/g;

    .line 48
    .line 49
    new-instance p1, LT7/c;

    .line 50
    .line 51
    invoke-direct {p1, v2}, LT7/c;-><init>(LW7/g;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lexpo/modules/updates/a;->f:LT7/a;

    .line 55
    .line 56
    new-instance p1, Lb8/g;

    .line 57
    .line 58
    invoke-virtual {p0}, Lexpo/modules/updates/a;->e()LT7/a;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    sget-object v4, Lb8/h;->b:Lb8/h;

    .line 63
    .line 64
    sget-object v5, Lb8/h;->e:Lb8/h;

    .line 65
    .line 66
    filled-new-array {v4, v5}, [Lb8/h;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-static {v4}, Lkotlin/collections/V;->j([Ljava/lang/Object;)Ljava/util/Set;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-direct {p1, v2, v3, v4, v1}, Lb8/g;-><init>(LW7/g;LT7/a;Ljava/util/Set;LP9/O;)V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, Lexpo/modules/updates/a;->g:Lb8/g;

    .line 78
    .line 79
    invoke-static {p2, v0, p2}, LP9/z;->b(LP9/B0;ILjava/lang/Object;)LP9/x;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Lexpo/modules/updates/a;->l:LP9/x;

    .line 84
    .line 85
    const/4 p1, 0x0

    .line 86
    invoke-static {p1, v0, p2}, LY9/g;->b(ZILjava/lang/Object;)LY9/a;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    iput-object p1, p0, Lexpo/modules/updates/a;->m:LY9/a;

    .line 91
    .line 92
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 93
    .line 94
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iput-object p1, p0, Lexpo/modules/updates/a;->n:Ljava/lang/ref/WeakReference;

    .line 98
    .line 99
    return-void
.end method

.method private final A()Lkotlin/time/a;
    .locals 4

    .line 1
    iget-object v0, p0, Lexpo/modules/updates/a;->i:Ljava/lang/Long;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    iget-object p0, p0, Lexpo/modules/updates/a;->j:Ljava/lang/Long;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    sub-long/2addr v0, v2

    .line 19
    sget-object p0, LO9/b;->d:LO9/b;

    .line 20
    .line 21
    invoke-static {v0, v1, p0}, Lkotlin/time/b;->k(JLO9/b;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    invoke-static {v0, v1}, Lkotlin/time/a;->b(J)Lkotlin/time/a;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    return-object v1
.end method

.method private final declared-synchronized B()V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lexpo/modules/updates/a;->d:LP9/O;

    .line 3
    .line 4
    new-instance v3, Lexpo/modules/updates/a$d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v3, p0, v1}, Lexpo/modules/updates/a$d;-><init>(Lexpo/modules/updates/a;Lo8/c;)V

    .line 8
    .line 9
    .line 10
    const/4 v4, 0x3

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw v0
.end method

.method public static final synthetic t(Lexpo/modules/updates/a;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic u(Lexpo/modules/updates/a;)LP9/O;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->d:LP9/O;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic v(Lexpo/modules/updates/a;)LU7/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->k:LU7/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic w(Lexpo/modules/updates/a;)LP9/x;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->l:LP9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic x(Lexpo/modules/updates/a;)LY9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->m:LY9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic y(Lexpo/modules/updates/a;)Lb8/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->g:Lb8/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic z(Lexpo/modules/updates/a;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->c:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->n:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Lexpo/modules/updates/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lexpo/modules/updates/a$c;-><init>(Lexpo/modules/updates/a;Lo8/c;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {v1, v0, v2, v1}, LP9/i;->f(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lexpo/modules/updates/a;->k:LU7/b;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, LU7/b;->b()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    return-object v1
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->k:LU7/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LU7/b;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public d(LB3/f;)V
    .locals 0

    .line 1
    const-string p0, "devSupportManager"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()LT7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->f:LT7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lexpo/modules/updates/a;->o:Z

    .line 2
    .line 3
    return p0
.end method

.method public g(Ljava/util/Map;)V
    .locals 0

    .line 1
    new-instance p0, Lexpo/modules/updates/a$b;

    .line 2
    .line 3
    const-string p1, "Updates.setUpdateRequestHeadersOverride() is not supported when expo-updates is not enabled."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lexpo/modules/updates/a$b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public h()V
    .locals 0

    .line 1
    iget-object p0, p0, Lexpo/modules/updates/a;->g:Lb8/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Lb8/g;->h()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lexpo/modules/updates/a$b;

    .line 2
    .line 3
    const-string p1, "Updates.fetchUpdateAsync() is not supported when expo-updates is not enabled."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lexpo/modules/updates/a$b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public j(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    const-string p0, "exception"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lexpo/modules/updates/a$b;

    .line 2
    .line 3
    const-string p1, "Updates.setExtraParamAsync() is not supported when expo-updates is not enabled."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lexpo/modules/updates/a$b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public l()Lexpo/modules/updates/c$c;
    .locals 14

    .line 1
    new-instance v0, Lexpo/modules/updates/c$c;

    .line 2
    .line 3
    iget-object v1, p0, Lexpo/modules/updates/a;->k:LU7/b;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v1}, LU7/b;->d()LQ7/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    move-object v3, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v1, v2

    .line 15
    move-object v3, v1

    .line 16
    :goto_0
    invoke-direct {p0}, Lexpo/modules/updates/a;->A()Lkotlin/time/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v4, p0, Lexpo/modules/updates/a;->b:Ljava/lang/Exception;

    .line 21
    .line 22
    iget-object v5, p0, Lexpo/modules/updates/a;->k:LU7/b;

    .line 23
    .line 24
    if-eqz v5, :cond_1

    .line 25
    .line 26
    invoke-interface {v5}, LU7/b;->f()Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    :goto_1
    move v6, v5

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    const/4 v5, 0x0

    .line 33
    goto :goto_1

    .line 34
    :goto_2
    sget-object v8, Lexpo/modules/updates/d$a;->a:Lexpo/modules/updates/d$a;

    .line 35
    .line 36
    invoke-static {}, Lkotlin/collections/L;->i()Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    iget-object v5, p0, Lexpo/modules/updates/a;->k:LU7/b;

    .line 41
    .line 42
    if-eqz v5, :cond_2

    .line 43
    .line 44
    invoke-interface {v5}, LU7/b;->e()Ljava/util/Map;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    :cond_2
    move-object v10, v3

    .line 49
    iget-object p0, p0, Lexpo/modules/updates/a;->g:Lb8/g;

    .line 50
    .line 51
    invoke-virtual {p0}, Lb8/g;->d()Lb8/b;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    const/4 v13, 0x0

    .line 56
    const/4 v3, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v7, 0x0

    .line 59
    const/4 v11, 0x0

    .line 60
    invoke-direct/range {v0 .. v13}, Lexpo/modules/updates/c$c;-><init>(LQ7/d;Lkotlin/time/a;LQ7/d;Ljava/lang/Exception;ZZLjava/lang/String;Lexpo/modules/updates/d$a;Ljava/util/Map;Ljava/util/Map;ZLb8/b;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    .line 62
    .line 63
    return-object v0
.end method

.method public m()LZ7/d;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public n(Ljava/lang/ref/WeakReference;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lexpo/modules/updates/a;->n:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    return-void
.end method

.method public o(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    const-string v0, "reactContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lexpo/modules/updates/a;->c:Ljava/lang/ref/WeakReference;

    .line 16
    .line 17
    return-void
.end method

.method public p(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lexpo/modules/updates/a$b;

    .line 2
    .line 3
    const-string p1, "Updates.checkForUpdateAsync() is not supported when expo-updates is not enabled."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lexpo/modules/updates/a$b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public q(Lexpo/modules/updates/e;)V
    .locals 0

    .line 1
    new-instance p0, Lexpo/modules/updates/a$b;

    .line 2
    .line 3
    const-string p1, "Updates.setUpdateURLAndRequestHeadersOverride() is not supported when expo-updates is not enabled."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lexpo/modules/updates/a$b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public r(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lexpo/modules/updates/a$b;

    .line 2
    .line 3
    const-string p1, "Updates.getExtraParamsAsync() is not supported when expo-updates is not enabled."

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lexpo/modules/updates/a$b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public s(Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, LP9/p;

    .line 2
    .line 3
    invoke-static {p1}, Lp8/b;->c(Lo8/c;)Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, LP9/p;-><init>(Lo8/c;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LP9/p;->E()V

    .line 12
    .line 13
    .line 14
    new-instance v1, LY7/e;

    .line 15
    .line 16
    invoke-static {p0}, Lexpo/modules/updates/a;->t(Lexpo/modules/updates/a;)Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {p0}, Lexpo/modules/updates/a;->z(Lexpo/modules/updates/a;)Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    new-instance v4, Lexpo/modules/updates/a$e;

    .line 25
    .line 26
    invoke-direct {v4, v0}, Lexpo/modules/updates/a$e;-><init>(LP9/n;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lexpo/modules/updates/a;->u(Lexpo/modules/updates/a;)LP9/O;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-direct {v1, v2, v3, v4, v5}, LY7/e;-><init>(Landroid/content/Context;Ljava/lang/ref/WeakReference;LU7/b$a;LP9/O;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p0}, Lexpo/modules/updates/a;->y(Lexpo/modules/updates/a;)Lb8/g;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0, v1}, Lb8/g;->f(LY7/j;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, LP9/p;->y()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-ne p0, v0, :cond_0

    .line 52
    .line 53
    invoke-static {p1}, Lkotlin/coroutines/jvm/internal/h;->c(Lo8/c;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-ne p0, p1, :cond_1

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0
.end method

.method public declared-synchronized start()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lexpo/modules/updates/a;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, Lexpo/modules/updates/a;->h:Z

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lexpo/modules/updates/a;->i:Ljava/lang/Long;

    .line 20
    .line 21
    new-instance v0, LU7/c;

    .line 22
    .line 23
    iget-object v1, p0, Lexpo/modules/updates/a;->a:Landroid/content/Context;

    .line 24
    .line 25
    iget-object v2, p0, Lexpo/modules/updates/a;->e:LW7/g;

    .line 26
    .line 27
    iget-object v3, p0, Lexpo/modules/updates/a;->b:Ljava/lang/Exception;

    .line 28
    .line 29
    iget-object v4, p0, Lexpo/modules/updates/a;->d:LP9/O;

    .line 30
    .line 31
    invoke-direct {v0, v1, v2, v3, v4}, LU7/c;-><init>(Landroid/content/Context;LW7/g;Ljava/lang/Exception;LP9/O;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lexpo/modules/updates/a;->k:LU7/b;

    .line 35
    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lexpo/modules/updates/a;->j:Ljava/lang/Long;

    .line 45
    .line 46
    invoke-direct {p0}, Lexpo/modules/updates/a;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    throw v0
.end method
