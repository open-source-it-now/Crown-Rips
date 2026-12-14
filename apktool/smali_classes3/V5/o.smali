.class public LV5/o;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV5/o$a;,
        LV5/o$f;,
        LV5/o$c;,
        LV5/o$e;,
        LV5/o$g;,
        LV5/o$b;,
        LV5/o$d;
    }
.end annotation


# static fields
.field private static a:Ljava/lang/String; = "Optimove EM"

.field private static b:LV5/o;

.field static c:Ljava/util/concurrent/ExecutorService;

.field static final d:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LV5/o;->d:Landroid/os/Handler;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(LV5/o$c;)V
    .locals 1

    .line 1
    sget-object v0, LV5/o$g;->b:LV5/o$g;

    .line 2
    .line 3
    invoke-interface {p0, v0}, LV5/o$c;->a(LV5/o$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(LV5/o$c;)V
    .locals 1

    .line 1
    sget-object v0, LV5/o$g;->b:LV5/o$g;

    .line 2
    .line 3
    invoke-interface {p0, v0}, LV5/o$c;->a(LV5/o$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic c(LV5/o$c;)V
    .locals 1

    .line 1
    sget-object v0, LV5/o$g;->b:LV5/o$g;

    .line 2
    .line 3
    invoke-interface {p0, v0}, LV5/o$c;->a(LV5/o$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic d(LV5/o$a;)V
    .locals 2

    .line 1
    sget-object v0, LV5/o$g;->b:LV5/o$g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p0, v0, v1}, LV5/o$a;->a(LV5/o$g;LV5/f;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic e(LV5/o$c;)V
    .locals 1

    .line 1
    sget-object v0, LV5/o$g;->c:LV5/o$g;

    .line 2
    .line 3
    invoke-interface {p0, v0}, LV5/o$c;->a(LV5/o$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic f(LV5/o$a;)V
    .locals 2

    .line 1
    sget-object v0, LV5/o$g;->c:LV5/o$g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p0, v0, v1}, LV5/o$a;->a(LV5/o$g;LV5/f;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method static synthetic g()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LV5/o;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic h(Lokhttp3/Response;)V
    .locals 0

    .line 1
    invoke-static {p0}, LV5/o;->n(Lokhttp3/Response;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static j()LV5/o;
    .locals 2

    .line 1
    sget-object v0, LV5/o;->b:LV5/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "OptimoveEmbeddedMessagesModule is not initialized"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method private l(LV5/o$c;)LV5/g;
    .locals 1

    .line 1
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LU5/f;->w()LV5/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "Embedded messaging config is not set"

    .line 14
    .line 15
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    sget-object p0, LV5/o;->d:Landroid/os/Handler;

    .line 19
    .line 20
    new-instance v0, LV5/n;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LV5/n;-><init>(LV5/o$c;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    :cond_0
    return-object p0
.end method

.method public static m()V
    .locals 1

    .line 1
    new-instance v0, LV5/o;

    .line 2
    .line 3
    invoke-direct {v0}, LV5/o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LV5/o;->b:LV5/o;

    .line 7
    .line 8
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, LV5/o;->c:Ljava/util/concurrent/ExecutorService;

    .line 13
    .line 14
    return-void
.end method

.method private static n(Lokhttp3/Response;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lokhttp3/Response;->code()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "Request failed with code "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ". "

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, ""

    .line 28
    .line 29
    :try_start_0
    invoke-virtual {p0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    :catch_0
    :cond_0
    const/16 p0, 0x190

    .line 40
    .line 41
    if-eq v0, p0, :cond_1

    .line 42
    .line 43
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 65
    .line 66
    new-instance v0, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v1, "Check embedded messaging configuration : "

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    :goto_0
    return-void
.end method


# virtual methods
.method public i(LV5/c;LV5/o$c;)V
    .locals 10

    .line 1
    invoke-direct {p0, p2}, LV5/o;->l(LV5/o$c;)LV5/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, LU5/e;->h()LU5/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, LU5/e;->i()LX5/g;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, LX5/g;->f()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    :goto_0
    move-object v8, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    if-nez v8, :cond_2

    .line 34
    .line 35
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 36
    .line 37
    const-string p1, "Customer/Visitor ID is not set"

    .line 38
    .line 39
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    sget-object p0, LV5/o;->d:Landroid/os/Handler;

    .line 43
    .line 44
    new-instance p1, LV5/i;

    .line 45
    .line 46
    invoke-direct {p1, p2}, LV5/i;-><init>(LV5/o$c;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    new-instance v7, LV5/e;

    .line 54
    .line 55
    invoke-virtual {p1}, LV5/c;->i()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p1}, LV5/c;->b()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {v7, v2, p1}, LV5/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, LV5/d;

    .line 67
    .line 68
    new-instance v4, Ljava/util/Date;

    .line 69
    .line 70
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    sget-object v6, LV5/h;->e:LV5/h;

    .line 82
    .line 83
    invoke-virtual {v1}, LX5/g;->f()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    invoke-direct/range {v3 .. v9}, LV5/d;-><init>(Ljava/util/Date;Ljava/lang/String;LV5/h;LV5/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance p1, LV5/o$e;

    .line 91
    .line 92
    invoke-direct {p1, p0, v0, v3, p2}, LV5/o$e;-><init>(LV5/o;LV5/g;LV5/d;LV5/o$c;)V

    .line 93
    .line 94
    .line 95
    sget-object p0, LV5/o;->c:Ljava/util/concurrent/ExecutorService;

    .line 96
    .line 97
    invoke-interface {p0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public k([LV5/b;LV5/o$a;)V
    .locals 7

    .line 1
    invoke-static {}, LU5/e;->g()LU5/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LU5/f;->w()LV5/g;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 12
    .line 13
    const-string p1, "Embedded messaging config is not set"

    .line 14
    .line 15
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    sget-object p0, LV5/o;->d:Landroid/os/Handler;

    .line 19
    .line 20
    new-instance p1, LV5/l;

    .line 21
    .line 22
    invoke-direct {p1, p2}, LV5/l;-><init>(LV5/o$a;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-static {}, LU5/e;->h()LU5/e;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, LU5/e;->i()LX5/g;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, LX5/g;->e()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, LX5/g;->f()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :goto_0
    move-object v4, v0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v0}, LX5/g;->e()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_0

    .line 54
    :goto_1
    if-nez v4, :cond_2

    .line 55
    .line 56
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 57
    .line 58
    const-string p1, "Customer/Visitor ID is not set"

    .line 59
    .line 60
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    sget-object p0, LV5/o;->d:Landroid/os/Handler;

    .line 64
    .line 65
    new-instance p1, LV5/m;

    .line 66
    .line 67
    invoke-direct {p1, p2}, LV5/m;-><init>(LV5/o$a;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_2
    new-instance v1, LV5/o$f;

    .line 75
    .line 76
    move-object v2, p0

    .line 77
    move-object v6, p1

    .line 78
    move-object v5, p2

    .line 79
    invoke-direct/range {v1 .. v6}, LV5/o$f;-><init>(LV5/o;LV5/g;Ljava/lang/String;LV5/o$a;[LV5/b;)V

    .line 80
    .line 81
    .line 82
    sget-object p0, LV5/o;->c:Ljava/util/concurrent/ExecutorService;

    .line 83
    .line 84
    invoke-interface {p0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public o(LV5/c;LV5/o$c;)V
    .locals 10

    .line 1
    invoke-direct {p0, p2}, LV5/o;->l(LV5/o$c;)LV5/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, LU5/e;->h()LU5/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, LU5/e;->i()LX5/g;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, LX5/g;->f()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    :goto_0
    move-object v8, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    if-nez v8, :cond_2

    .line 34
    .line 35
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 36
    .line 37
    const-string p1, "Customer/Visitor ID is not set"

    .line 38
    .line 39
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    sget-object p0, LV5/o;->d:Landroid/os/Handler;

    .line 43
    .line 44
    new-instance p1, LV5/j;

    .line 45
    .line 46
    invoke-direct {p1, p2}, LV5/j;-><init>(LV5/o$c;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    new-instance v7, LV5/e;

    .line 54
    .line 55
    invoke-virtual {p1}, LV5/c;->i()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p1}, LV5/c;->b()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {v7, v2, p1}, LV5/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, LV5/d;

    .line 67
    .line 68
    new-instance v4, Ljava/util/Date;

    .line 69
    .line 70
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    sget-object v6, LV5/h;->b:LV5/h;

    .line 82
    .line 83
    invoke-virtual {v1}, LX5/g;->f()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    invoke-direct/range {v3 .. v9}, LV5/d;-><init>(Ljava/util/Date;Ljava/lang/String;LV5/h;LV5/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance p1, LV5/o$e;

    .line 91
    .line 92
    invoke-direct {p1, p0, v0, v3, p2}, LV5/o$e;-><init>(LV5/o;LV5/g;LV5/d;LV5/o$c;)V

    .line 93
    .line 94
    .line 95
    sget-object p0, LV5/o;->c:Ljava/util/concurrent/ExecutorService;

    .line 96
    .line 97
    invoke-interface {p0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public p(LV5/c;ZLV5/o$c;)V
    .locals 10

    .line 1
    invoke-direct {p0, p3}, LV5/o;->l(LV5/o$c;)LV5/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, LU5/e;->h()LU5/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, LU5/e;->i()LX5/g;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, LX5/g;->f()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    :goto_0
    move-object v8, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_0

    .line 33
    :goto_1
    if-nez v8, :cond_2

    .line 34
    .line 35
    sget-object p0, LV5/o;->a:Ljava/lang/String;

    .line 36
    .line 37
    const-string p1, "Customer/Visitor ID is not set"

    .line 38
    .line 39
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    sget-object p0, LV5/o;->d:Landroid/os/Handler;

    .line 43
    .line 44
    new-instance p1, LV5/k;

    .line 45
    .line 46
    invoke-direct {p1, p3}, LV5/k;-><init>(LV5/o$c;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    new-instance v7, LV5/e;

    .line 54
    .line 55
    invoke-virtual {p1}, LV5/c;->i()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {p1}, LV5/c;->b()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {v7, v2, p1}, LV5/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, LV5/d;

    .line 67
    .line 68
    new-instance v4, Ljava/util/Date;

    .line 69
    .line 70
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    if-eqz p2, :cond_3

    .line 82
    .line 83
    sget-object p1, LV5/h;->c:LV5/h;

    .line 84
    .line 85
    :goto_2
    move-object v6, p1

    .line 86
    goto :goto_3

    .line 87
    :cond_3
    sget-object p1, LV5/h;->d:LV5/h;

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :goto_3
    invoke-virtual {v1}, LX5/g;->f()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    invoke-direct/range {v3 .. v9}, LV5/d;-><init>(Ljava/util/Date;Ljava/lang/String;LV5/h;LV5/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance p1, LV5/o$e;

    .line 98
    .line 99
    invoke-direct {p1, p0, v0, v3, p3}, LV5/o$e;-><init>(LV5/o;LV5/g;LV5/d;LV5/o$c;)V

    .line 100
    .line 101
    .line 102
    sget-object p0, LV5/o;->c:Ljava/util/concurrent/ExecutorService;

    .line 103
    .line 104
    invoke-interface {p0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 105
    .line 106
    .line 107
    return-void
.end method
