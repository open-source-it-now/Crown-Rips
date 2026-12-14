.class final LE7/g$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field private volatile a:Z

.field private volatile b:Z

.field final synthetic c:LE7/g;


# direct methods
.method public constructor <init>(LE7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/g$c;->c:LE7/g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LE7/g$c;)V
    .locals 0

    .line 1
    invoke-static {p0}, LE7/g$c;->d(LE7/g$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final d(LE7/g$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LE7/g$c;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final e()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, LE7/g$c;->c:LE7/g;

    .line 6
    .line 7
    invoke-static {p0}, LE7/g;->o(LE7/g;)LE7/g$c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, LE7/g$c;->b:Z

    .line 4
    .line 5
    iget-boolean v0, p0, LE7/g$c;->a:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LE7/g$c;->a:Z

    .line 11
    .line 12
    invoke-direct {p0}, LE7/g$c;->e()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit p0

    .line 23
    throw v0
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LE7/g$c;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LE7/g$c;->c:LE7/g;

    .line 7
    .line 8
    invoke-static {v0}, LE7/g;->s(LE7/g;)LE6/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const-string v0, "uiManager"

    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    :cond_1
    new-instance v1, LE7/h;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LE7/h;-><init>(LE7/g$c;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, LE6/b;->d(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public doFrame(J)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean p1, p0, LE7/g$c;->b:Z

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, LE7/g$c;->a:Z

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-direct {p0}, LE7/g$c;->e()V

    .line 13
    .line 14
    .line 15
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    iget-object v0, p0, LE7/g$c;->c:LE7/g;

    .line 23
    .line 24
    invoke-static {v0}, LE7/g;->q(LE7/g;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    sub-long v0, p1, v0

    .line 29
    .line 30
    long-to-float v0, v0

    .line 31
    iget-object v1, p0, LE7/g$c;->c:LE7/g;

    .line 32
    .line 33
    invoke-static {v1}, LE7/g;->t(LE7/g;)F

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    cmpl-float v0, v0, v1

    .line 38
    .line 39
    if-lez v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, LE7/g$c;->c:LE7/g;

    .line 42
    .line 43
    invoke-static {v0}, LE7/g;->s(LE7/g;)LE6/b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    const-string v0, "uiManager"

    .line 50
    .line 51
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->t(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    :cond_1
    iget-object v1, p0, LE7/g$c;->c:LE7/g;

    .line 56
    .line 57
    invoke-static {v1}, LE7/g;->p(LE7/g;)LE7/g$b;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v0, v1}, LE6/b;->e(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, LE7/g$c;->c:LE7/g;

    .line 65
    .line 66
    invoke-static {p0, p1, p2}, LE7/g;->v(LE7/g;J)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void

    .line 70
    :goto_1
    monitor-exit p0

    .line 71
    throw p1
.end method

.method public final f()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, LE7/g$c;->b:Z

    .line 4
    .line 5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method
