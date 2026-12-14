.class public final LY7/h;
.super LY7/j;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY7/h$a;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lexpo/modules/updates/d;

.field private final c:LO7/c;

.field private final d:Ljava/io/File;

.field private final e:LV7/h;

.field private final f:La8/h;

.field private final g:LW7/g;

.field private final h:LY7/h$a;

.field private final i:LP9/O;

.field private final j:Ljava/lang/String;

.field private k:LY7/j$a;

.field private l:LU7/b;

.field private m:Ljava/lang/Exception;

.field private final n:LS7/c;

.field private o:LS7/d$a;

.field private final p:LV7/p;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lexpo/modules/updates/d;LO7/c;Ljava/io/File;LV7/h;La8/h;LW7/g;LY7/h$a;LP9/O;)V
    .locals 10

    .line 1
    move-object/from16 v6, p6

    .line 2
    .line 3
    move-object/from16 v7, p7

    .line 4
    .line 5
    move-object/from16 v0, p8

    .line 6
    .line 7
    move-object/from16 v9, p9

    .line 8
    .line 9
    const-string v1, "context"

    .line 10
    .line 11
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "updatesConfiguration"

    .line 15
    .line 16
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "databaseHolder"

    .line 20
    .line 21
    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "updatesDirectory"

    .line 25
    .line 26
    invoke-static {p4, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v1, "fileDownloader"

    .line 30
    .line 31
    invoke-static {p5, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v1, "selectionPolicy"

    .line 35
    .line 36
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v1, "logger"

    .line 40
    .line 41
    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v1, "callback"

    .line 45
    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v1, "procedureScope"

    .line 50
    .line 51
    invoke-static {v9, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {p0}, LY7/j;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, LY7/h;->a:Landroid/content/Context;

    .line 58
    .line 59
    iput-object p2, p0, LY7/h;->b:Lexpo/modules/updates/d;

    .line 60
    .line 61
    iput-object p3, p0, LY7/h;->c:LO7/c;

    .line 62
    .line 63
    iput-object p4, p0, LY7/h;->d:Ljava/io/File;

    .line 64
    .line 65
    iput-object p5, p0, LY7/h;->e:LV7/h;

    .line 66
    .line 67
    iput-object v6, p0, LY7/h;->f:La8/h;

    .line 68
    .line 69
    iput-object v7, p0, LY7/h;->g:LW7/g;

    .line 70
    .line 71
    iput-object v0, p0, LY7/h;->h:LY7/h$a;

    .line 72
    .line 73
    iput-object v9, p0, LY7/h;->i:LP9/O;

    .line 74
    .line 75
    const-string v0, "timer-startup"

    .line 76
    .line 77
    iput-object v0, p0, LY7/h;->j:Ljava/lang/String;

    .line 78
    .line 79
    new-instance v0, LS7/c;

    .line 80
    .line 81
    invoke-direct {v0, v7}, LS7/c;-><init>(LW7/g;)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, LY7/h;->n:LS7/c;

    .line 85
    .line 86
    sget-object v0, LS7/d$a;->a:LS7/d$a;

    .line 87
    .line 88
    iput-object v0, p0, LY7/h;->o:LS7/d$a;

    .line 89
    .line 90
    new-instance v0, LV7/p;

    .line 91
    .line 92
    new-instance v8, LY7/h$c;

    .line 93
    .line 94
    invoke-direct {v8, p0}, LY7/h$c;-><init>(LY7/h;)V

    .line 95
    .line 96
    .line 97
    move-object v1, p1

    .line 98
    move-object v2, p2

    .line 99
    move-object v3, p3

    .line 100
    move-object v4, p4

    .line 101
    move-object v5, p5

    .line 102
    invoke-direct/range {v0 .. v9}, LV7/p;-><init>(Landroid/content/Context;Lexpo/modules/updates/d;LO7/c;Ljava/io/File;LV7/h;La8/h;LW7/g;LV7/p$b;LP9/O;)V

    .line 103
    .line 104
    .line 105
    iput-object v0, p0, LY7/h;->p:LV7/p;

    .line 106
    .line 107
    return-void
.end method

.method private final A()V
    .locals 2

    .line 1
    iget-object v0, p0, LY7/h;->n:LS7/c;

    .line 2
    .line 3
    new-instance v1, LY7/h$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LY7/h$b;-><init>(LY7/h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS7/c;->h(LS7/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final declared-synchronized C()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LY7/h;->l:LU7/b;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LY7/h;->h:LY7/h$a;

    .line 7
    .line 8
    invoke-interface {v0}, LY7/h$a;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 16
    .line 17
    const-string v1, "UpdatesController.notifyController was called with a null launcher, which is an error. This method should only be called when an update is ready to launch."

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    throw v0

    .line 23
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method

.method private final G(LS7/d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/h;->o:LS7/d$a;

    .line 2
    .line 3
    iget-object p0, p0, LY7/h;->n:LS7/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LS7/c;->i(LS7/d$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static final synthetic c(LY7/h;)LY7/h$a;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->h:LY7/h$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LY7/h;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LY7/h;)LO7/c;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->c:LO7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LY7/h;)LS7/c;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->n:LS7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LY7/h;)LV7/h;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->e:LV7/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LY7/h;)LV7/p;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->p:LV7/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(LY7/h;)LW7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->g:LW7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(LY7/h;)LY7/j$a;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->k:LY7/j$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(LY7/h;)LP9/O;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->i:LP9/O;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic l(LY7/h;)LS7/d$a;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->o:LS7/d$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic m(LY7/h;)La8/h;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->f:La8/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic n(LY7/h;)Lexpo/modules/updates/d;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->b:Lexpo/modules/updates/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic o(LY7/h;)Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->d:Ljava/io/File;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic p(LY7/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LY7/h;->C()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic q(LY7/h;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/h;->m:Ljava/lang/Exception;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic r(LY7/h;LU7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/h;->l:LU7/b;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic s(LY7/h;LS7/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LY7/h;->G(LS7/d$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic t(LY7/h;LS7/d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/h;->o:LS7/d$a;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->l:LU7/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LU7/b;->f()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final D(LB3/f;)V
    .locals 1

    .line 1
    const-string v0, "devSupportManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LY7/h;->m:Ljava/lang/Exception;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p0, p0, LY7/h;->n:LS7/c;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LS7/c;->n(LB3/f;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final E(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "exception"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY7/h;->n:LS7/c;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LS7/c;->j(Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final F(LU7/b;)V
    .locals 1

    .line 1
    const-string v0, "launcher"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LY7/h;->l:LU7/b;

    .line 7
    .line 8
    return-void
.end method

.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(LY7/j$a;Lo8/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LY7/h;->k:LY7/j$a;

    .line 2
    .line 3
    new-instance v0, Lb8/e$n;

    .line 4
    .line 5
    invoke-direct {v0}, Lb8/e$n;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, LY7/j$b;->b(Lb8/e;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LY7/h;->A()V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LY7/h;->p:LV7/p;

    .line 15
    .line 16
    invoke-virtual {p0, p2}, LV7/p;->s(Lo8/c;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-ne p0, p1, :cond_0

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method

.method public final u()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->l:LU7/b;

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

.method public final v()Ljava/lang/Exception;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->m:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object p0
.end method

.method public final w()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->l:LU7/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LU7/b;->b()Ljava/lang/String;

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

.method public final x()LQ7/d;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->l:LU7/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LU7/b;->d()LQ7/d;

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

.method public final y()LU7/b;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->l:LU7/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LY7/h;->l:LU7/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LU7/b;->e()Ljava/util/Map;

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
