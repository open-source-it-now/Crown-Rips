.class public final Ln2/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ln2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln2/c$a;
    }
.end annotation


# instance fields
.field private final a:LJ2/d;

.field private final b:Ll2/c;

.field private final c:Landroid/graphics/Bitmap$Config;

.field private final d:Ljava/util/concurrent/ExecutorService;

.field private final e:Ljava/lang/Class;

.field private final f:Landroid/util/SparseArray;


# direct methods
.method public constructor <init>(LJ2/d;Ll2/c;Landroid/graphics/Bitmap$Config;Ljava/util/concurrent/ExecutorService;)V
    .locals 1

    .line 1
    const-string v0, "platformBitmapFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bitmapFrameRenderer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bitmapConfig"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "executorService"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Ln2/c;->a:LJ2/d;

    .line 25
    .line 26
    iput-object p2, p0, Ln2/c;->b:Ll2/c;

    .line 27
    .line 28
    iput-object p3, p0, Ln2/c;->c:Landroid/graphics/Bitmap$Config;

    .line 29
    .line 30
    iput-object p4, p0, Ln2/c;->d:Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    const-class p1, Ln2/c;

    .line 33
    .line 34
    iput-object p1, p0, Ln2/c;->e:Ljava/lang/Class;

    .line 35
    .line 36
    new-instance p1, Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Ln2/c;->f:Landroid/util/SparseArray;

    .line 42
    .line 43
    return-void
.end method

.method public static final synthetic b(Ln2/c;)Landroid/graphics/Bitmap$Config;
    .locals 0

    .line 1
    iget-object p0, p0, Ln2/c;->c:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Ln2/c;)Ll2/c;
    .locals 0

    .line 1
    iget-object p0, p0, Ln2/c;->b:Ll2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Ln2/c;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Ln2/c;->f:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Ln2/c;)LJ2/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ln2/c;->a:LJ2/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Ln2/c;)Ljava/lang/Class;
    .locals 0

    .line 1
    iget-object p0, p0, Ln2/c;->e:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method private final g(Lk2/a;I)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    mul-int/lit8 p0, p0, 0x1f

    .line 6
    .line 7
    add-int/2addr p0, p2

    .line 8
    return p0
.end method


# virtual methods
.method public a(Ll2/b;Lk2/a;I)Z
    .locals 9

    .line 1
    const-string v0, "bitmapFrameCache"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "animationBackend"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2, p3}, Ln2/c;->g(Lk2/a;I)I

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    iget-object v7, p0, Ln2/c;->f:Landroid/util/SparseArray;

    .line 16
    .line 17
    monitor-enter v7

    .line 18
    :try_start_0
    iget-object v0, p0, Ln2/c;->f:Landroid/util/SparseArray;

    .line 19
    .line 20
    invoke-virtual {v0, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v8, 0x1

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object p0, p0, Ln2/c;->e:Ljava/lang/Class;

    .line 28
    .line 29
    const-string p1, "Already scheduled decode job for frame %d"

    .line 30
    .line 31
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-static {p0, p1, p2}, LJ1/a;->v(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    monitor-exit v7

    .line 39
    return v8

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    move-object p0, v0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    :try_start_1
    invoke-interface {p1, p3}, Ll2/b;->p(I)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-object p0, p0, Ln2/c;->e:Ljava/lang/Class;

    .line 50
    .line 51
    const-string p1, "Frame %d is cached already."

    .line 52
    .line 53
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-static {p0, p1, p2}, LJ1/a;->v(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    .line 59
    .line 60
    monitor-exit v7

    .line 61
    return v8

    .line 62
    :cond_1
    :try_start_2
    new-instance v1, Ln2/c$a;

    .line 63
    .line 64
    move-object v2, p0

    .line 65
    move-object v4, p1

    .line 66
    move-object v3, p2

    .line 67
    move v5, p3

    .line 68
    invoke-direct/range {v1 .. v6}, Ln2/c$a;-><init>(Ln2/c;Lk2/a;Ll2/b;II)V

    .line 69
    .line 70
    .line 71
    iget-object p0, v2, Ln2/c;->f:Landroid/util/SparseArray;

    .line 72
    .line 73
    invoke-virtual {p0, v6, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p0, v2, Ln2/c;->d:Ljava/util/concurrent/ExecutorService;

    .line 77
    .line 78
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 82
    .line 83
    monitor-exit v7

    .line 84
    return v8

    .line 85
    :goto_0
    monitor-exit v7

    .line 86
    throw p0
.end method
