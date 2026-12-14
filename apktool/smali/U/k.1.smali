.class public final LU/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU/k$a;,
        LU/k$b;
    }
.end annotation


# static fields
.field public static final m:LU/k$a;


# instance fields
.field private final a:LU/E;

.field private final b:LU/e;

.field private final c:LP9/O;

.field private final d:LS9/b;

.field private final e:LY9/a;

.field private f:I

.field private g:LP9/B0;

.field private final h:LU/l;

.field private final i:LU/k$b;

.field private final j:Lkotlin/Lazy;

.field private final k:Lkotlin/Lazy;

.field private final l:LU/B;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU/k$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LU/k;->m:LU/k$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LU/E;Ljava/util/List;LU/e;LP9/O;)V
    .locals 2

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "initTasksList"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "corruptionHandler"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "scope"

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
    iput-object p1, p0, LU/k;->a:LU/E;

    .line 25
    .line 26
    iput-object p3, p0, LU/k;->b:LU/e;

    .line 27
    .line 28
    iput-object p4, p0, LU/k;->c:LP9/O;

    .line 29
    .line 30
    new-instance p1, LU/k$d;

    .line 31
    .line 32
    const/4 p3, 0x0

    .line 33
    invoke-direct {p1, p0, p3}, LU/k$d;-><init>(LU/k;Lo8/c;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, LS9/d;->j(Lkotlin/jvm/functions/Function2;)LS9/b;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, LU/k;->d:LS9/b;

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    const/4 v0, 0x1

    .line 44
    invoke-static {p1, v0, p3}, LY9/g;->b(ZILjava/lang/Object;)LY9/a;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, LU/k;->e:LY9/a;

    .line 49
    .line 50
    new-instance p1, LU/l;

    .line 51
    .line 52
    invoke-direct {p1}, LU/l;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, LU/k;->h:LU/l;

    .line 56
    .line 57
    new-instance p1, LU/k$b;

    .line 58
    .line 59
    invoke-direct {p1, p0, p2}, LU/k$b;-><init>(LU/k;Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, LU/k;->i:LU/k$b;

    .line 63
    .line 64
    new-instance p1, LU/k$r;

    .line 65
    .line 66
    invoke-direct {p1, p0}, LU/k$r;-><init>(LU/k;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, LU/k;->j:Lkotlin/Lazy;

    .line 74
    .line 75
    new-instance p1, LU/k$c;

    .line 76
    .line 77
    invoke-direct {p1, p0}, LU/k$c;-><init>(LU/k;)V

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    iput-object p1, p0, LU/k;->k:Lkotlin/Lazy;

    .line 85
    .line 86
    new-instance p1, LU/B;

    .line 87
    .line 88
    new-instance p2, LU/k$u;

    .line 89
    .line 90
    invoke-direct {p2, p0}, LU/k$u;-><init>(LU/k;)V

    .line 91
    .line 92
    .line 93
    sget-object v0, LU/k$v;->a:LU/k$v;

    .line 94
    .line 95
    new-instance v1, LU/k$w;

    .line 96
    .line 97
    invoke-direct {v1, p0, p3}, LU/k$w;-><init>(LU/k;Lo8/c;)V

    .line 98
    .line 99
    .line 100
    invoke-direct {p1, p4, p2, v0, v1}, LU/B;-><init>(LP9/O;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, LU/k;->l:LU/B;

    .line 104
    .line 105
    return-void
.end method

.method private final A(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lo8/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LU/k$s;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p2, p1, v2}, LU/k$s;-><init>(LU/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1, p3}, LU/t;->d(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static final synthetic b(LU/k;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU/k;->p(Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(LU/k;)LU/t;
    .locals 0

    .line 1
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(LU/k;)LU/l;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->h:LU/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LU/k;)LU/k$b;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->i:LU/k$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LU/k;)LU/E;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->a:LU/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LU/k;)Lkotlin/Lazy;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->j:Lkotlin/Lazy;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LU/k;)LU/B;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->l:LU/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(LU/k;LU/w$a;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LU/k;->t(LU/w$a;Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic j(LU/k;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU/k;->u(Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic k(LU/k;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU/k;->v(Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l(LU/k;ZLo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LU/k;->w(ZLo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m(LU/k;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LU/k;->x(Lo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(LU/k;ZLo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LU/k;->y(ZLo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(LU/k;ZLo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LU/k;->z(ZLo8/c;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final p(Lo8/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LU/k$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LU/k$e;

    .line 7
    .line 8
    iget v1, v0, LU/k$e;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$e;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LU/k$e;-><init>(LU/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LU/k$e;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$e;->e:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LU/k$e;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, LY9/a;

    .line 42
    .line 43
    iget-object v0, v0, LU/k$e;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, LU/k;

    .line 46
    .line 47
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    move-object p1, p0

    .line 51
    move-object p0, v0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, LU/k;->e:LY9/a;

    .line 65
    .line 66
    iput-object p0, v0, LU/k$e;->a:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object p1, v0, LU/k$e;->b:Ljava/lang/Object;

    .line 69
    .line 70
    iput v3, v0, LU/k$e;->e:I

    .line 71
    .line 72
    invoke-interface {p1, v4, v0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-ne v0, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    :try_start_0
    iget v0, p0, LU/k;->f:I

    .line 80
    .line 81
    add-int/lit8 v0, v0, -0x1

    .line 82
    .line 83
    iput v0, p0, LU/k;->f:I

    .line 84
    .line 85
    if-nez v0, :cond_5

    .line 86
    .line 87
    iget-object v0, p0, LU/k;->g:LP9/B0;

    .line 88
    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    invoke-static {v0, v4, v3, v4}, LP9/B0$a;->b(LP9/B0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :catchall_0
    move-exception p0

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    :goto_2
    iput-object v4, p0, LU/k;->g:LP9/B0;

    .line 98
    .line 99
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    invoke-interface {p1, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0

    .line 107
    :goto_3
    invoke-interface {p1, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw p0
.end method

.method private final q(ZLkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p2, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance p1, LU/k$f;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {p1, p2, v0}, LU/k$f;-><init>(Lkotlin/jvm/functions/Function1;Lo8/c;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, p1, p3}, LU/t;->d(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private final r()LU/t;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->k:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU/t;

    .line 8
    .line 9
    return-object p0
.end method

.method private final t(LU/w$a;Lo8/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LU/k$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/k$g;

    .line 7
    .line 8
    iget v1, v0, LU/k$g;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$g;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/k$g;-><init>(LU/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/k$g;->d:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$g;->f:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v5, :cond_1

    .line 39
    .line 40
    if-eq v2, v4, :cond_3

    .line 41
    .line 42
    if-ne v2, v3, :cond_2

    .line 43
    .line 44
    :cond_1
    iget-object p0, v0, LU/k$g;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, LP9/x;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_3
    iget-object p0, v0, LU/k$g;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, LP9/x;

    .line 67
    .line 68
    iget-object p1, v0, LU/k$g;->b:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, LU/k;

    .line 71
    .line 72
    iget-object v2, v0, LU/k$g;->a:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, LU/w$a;

    .line 75
    .line 76
    :try_start_1
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    .line 78
    .line 79
    move-object p2, p0

    .line 80
    move-object p0, p1

    .line 81
    move-object p1, v2

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, LU/w$a;->a()LP9/x;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    :try_start_2
    sget-object v2, Ll8/m;->b:Ll8/m$a;

    .line 91
    .line 92
    iget-object v2, p0, LU/k;->h:LU/l;

    .line 93
    .line 94
    invoke-virtual {v2}, LU/l;->a()LU/D;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    instance-of v6, v2, LU/f;

    .line 99
    .line 100
    if-eqz v6, :cond_6

    .line 101
    .line 102
    invoke-virtual {p1}, LU/w$a;->d()Lkotlin/jvm/functions/Function2;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {p1}, LU/w$a;->b()Lkotlin/coroutines/CoroutineContext;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iput-object p2, v0, LU/k$g;->a:Ljava/lang/Object;

    .line 111
    .line 112
    iput v5, v0, LU/k$g;->f:I

    .line 113
    .line 114
    invoke-direct {p0, v2, p1, v0}, LU/k;->A(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lo8/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-ne p0, v1, :cond_5

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_5
    move-object v7, p2

    .line 122
    move-object p2, p0

    .line 123
    move-object p0, v7

    .line 124
    goto :goto_4

    .line 125
    :catchall_1
    move-exception p1

    .line 126
    move-object p0, p2

    .line 127
    goto :goto_5

    .line 128
    :cond_6
    instance-of v6, v2, LU/x;

    .line 129
    .line 130
    if-eqz v6, :cond_7

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_7
    instance-of v5, v2, LU/H;

    .line 134
    .line 135
    :goto_1
    if-eqz v5, :cond_a

    .line 136
    .line 137
    invoke-virtual {p1}, LU/w$a;->c()LU/D;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    if-ne v2, v5, :cond_9

    .line 142
    .line 143
    iput-object p1, v0, LU/k$g;->a:Ljava/lang/Object;

    .line 144
    .line 145
    iput-object p0, v0, LU/k$g;->b:Ljava/lang/Object;

    .line 146
    .line 147
    iput-object p2, v0, LU/k$g;->c:Ljava/lang/Object;

    .line 148
    .line 149
    iput v4, v0, LU/k$g;->f:I

    .line 150
    .line 151
    invoke-direct {p0, v0}, LU/k;->v(Lo8/c;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    if-ne v2, v1, :cond_8

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_8
    :goto_2
    invoke-virtual {p1}, LU/w$a;->d()Lkotlin/jvm/functions/Function2;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {p1}, LU/w$a;->b()Lkotlin/coroutines/CoroutineContext;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iput-object p2, v0, LU/k$g;->a:Ljava/lang/Object;

    .line 167
    .line 168
    const/4 v4, 0x0

    .line 169
    iput-object v4, v0, LU/k$g;->b:Ljava/lang/Object;

    .line 170
    .line 171
    iput-object v4, v0, LU/k$g;->c:Ljava/lang/Object;

    .line 172
    .line 173
    iput v3, v0, LU/k$g;->f:I

    .line 174
    .line 175
    invoke-direct {p0, v2, p1, v0}, LU/k;->A(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lo8/c;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 179
    if-ne p0, v1, :cond_5

    .line 180
    .line 181
    :goto_3
    return-object v1

    .line 182
    :goto_4
    :try_start_3
    invoke-static {p2}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 186
    goto :goto_6

    .line 187
    :cond_9
    :try_start_4
    const-string p0, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>"

    .line 188
    .line 189
    invoke-static {v2, p0}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    check-cast v2, LU/x;

    .line 193
    .line 194
    invoke-virtual {v2}, LU/x;->b()Ljava/lang/Throwable;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    throw p0

    .line 199
    :cond_a
    instance-of p0, v2, LU/r;

    .line 200
    .line 201
    if-eqz p0, :cond_b

    .line 202
    .line 203
    check-cast v2, LU/r;

    .line 204
    .line 205
    invoke-virtual {v2}, LU/r;->b()Ljava/lang/Throwable;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    throw p0

    .line 210
    :cond_b
    new-instance p0, Ll8/k;

    .line 211
    .line 212
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 213
    .line 214
    .line 215
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 216
    :goto_5
    sget-object p2, Ll8/m;->b:Ll8/m$a;

    .line 217
    .line 218
    invoke-static {p1}, Ll8/n;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-static {p1}, Ll8/m;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    :goto_6
    invoke-static {p0, p1}, LP9/z;->c(LP9/x;Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    return-object p0
.end method

.method private final u(Lo8/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p1, LU/k$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LU/k$h;

    .line 7
    .line 8
    iget v1, v0, LU/k$h;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$h;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LU/k$h;-><init>(LU/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LU/k$h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$h;->e:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LU/k$h;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, LY9/a;

    .line 42
    .line 43
    iget-object v0, v0, LU/k$h;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, LU/k;

    .line 46
    .line 47
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    move-object p1, p0

    .line 51
    move-object p0, v0

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, LU/k;->e:LY9/a;

    .line 65
    .line 66
    iput-object p0, v0, LU/k$h;->a:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object p1, v0, LU/k$h;->b:Ljava/lang/Object;

    .line 69
    .line 70
    iput v3, v0, LU/k$h;->e:I

    .line 71
    .line 72
    invoke-interface {p1, v4, v0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-ne v0, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    :goto_1
    :try_start_0
    iget v0, p0, LU/k;->f:I

    .line 80
    .line 81
    add-int/2addr v0, v3

    .line 82
    iput v0, p0, LU/k;->f:I

    .line 83
    .line 84
    if-ne v0, v3, :cond_4

    .line 85
    .line 86
    iget-object v5, p0, LU/k;->c:LP9/O;

    .line 87
    .line 88
    new-instance v8, LU/k$i;

    .line 89
    .line 90
    invoke-direct {v8, p0, v4}, LU/k$i;-><init>(LU/k;Lo8/c;)V

    .line 91
    .line 92
    .line 93
    const/4 v9, 0x3

    .line 94
    const/4 v10, 0x0

    .line 95
    const/4 v6, 0x0

    .line 96
    const/4 v7, 0x0

    .line 97
    invoke-static/range {v5 .. v10}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p0, LU/k;->g:LP9/B0;

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    move-object p0, v0

    .line 106
    goto :goto_3

    .line 107
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    .line 109
    invoke-interface {p1, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0

    .line 115
    :goto_3
    invoke-interface {p1, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    throw p0
.end method

.method private final v(Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, LU/k$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LU/k$j;

    .line 7
    .line 8
    iget v1, v0, LU/k$j;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$j;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LU/k$j;-><init>(LU/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LU/k$j;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$j;->e:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget p0, v0, LU/k$j;->b:I

    .line 42
    .line 43
    iget-object v0, v0, LU/k$j;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, LU/k;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_4

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    iget-object p0, v0, LU/k$j;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, LU/k;

    .line 64
    .line 65
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p0, v0, LU/k$j;->a:Ljava/lang/Object;

    .line 77
    .line 78
    iput v4, v0, LU/k$j;->e:I

    .line 79
    .line 80
    invoke-interface {p1, v0}, LU/t;->c(Lo8/c;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-ne p1, v1, :cond_4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    :try_start_1
    iget-object v2, p0, LU/k;->i:LU/k$b;

    .line 94
    .line 95
    iput-object p0, v0, LU/k$j;->a:Ljava/lang/Object;

    .line 96
    .line 97
    iput p1, v0, LU/k$j;->b:I

    .line 98
    .line 99
    iput v3, v0, LU/k$j;->e:I

    .line 100
    .line 101
    invoke-virtual {v2, v0}, LU/z;->c(Lo8/c;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 105
    if-ne p0, v1, :cond_5

    .line 106
    .line 107
    :goto_2
    return-object v1

    .line 108
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :catchall_1
    move-exception v0

    .line 112
    move-object v5, v0

    .line 113
    move-object v0, p0

    .line 114
    move p0, p1

    .line 115
    move-object p1, v5

    .line 116
    :goto_4
    iget-object v0, v0, LU/k;->h:LU/l;

    .line 117
    .line 118
    new-instance v1, LU/x;

    .line 119
    .line 120
    invoke-direct {v1, p1, p0}, LU/x;-><init>(Ljava/lang/Throwable;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v1}, LU/l;->c(LU/D;)LU/D;

    .line 124
    .line 125
    .line 126
    throw p1
.end method

.method private final w(ZLo8/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LU/k$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/k$k;

    .line 7
    .line 8
    iget v1, v0, LU/k$k;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$k;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/k$k;-><init>(LU/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/k$k;->d:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$k;->f:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    if-eq v2, v5, :cond_3

    .line 39
    .line 40
    if-eq v2, v4, :cond_2

    .line 41
    .line 42
    if-ne v2, v3, :cond_1

    .line 43
    .line 44
    iget-object p0, v0, LU/k$k;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, LU/k;

    .line 47
    .line 48
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    iget-object p0, v0, LU/k$k;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, LU/k;

    .line 64
    .line 65
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_3
    iget-boolean p1, v0, LU/k$k;->c:Z

    .line 70
    .line 71
    iget-object p0, v0, LU/k$k;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, LU/D;

    .line 74
    .line 75
    iget-object v2, v0, LU/k$k;->a:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, LU/k;

    .line 78
    .line 79
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p2, p0, LU/k;->h:LU/l;

    .line 87
    .line 88
    invoke-virtual {p2}, LU/l;->a()LU/D;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    instance-of v2, p2, LU/H;

    .line 93
    .line 94
    if-nez v2, :cond_c

    .line 95
    .line 96
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    iput-object p0, v0, LU/k$k;->a:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object p2, v0, LU/k$k;->b:Ljava/lang/Object;

    .line 103
    .line 104
    iput-boolean p1, v0, LU/k$k;->c:Z

    .line 105
    .line 106
    iput v5, v0, LU/k$k;->f:I

    .line 107
    .line 108
    invoke-interface {v2, v0}, LU/t;->c(Lo8/c;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    if-ne v2, v1, :cond_5

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_5
    move-object v7, v2

    .line 116
    move-object v2, p0

    .line 117
    move-object p0, p2

    .line 118
    move-object p2, v7

    .line 119
    :goto_1
    check-cast p2, Ljava/lang/Number;

    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    instance-of v5, p0, LU/f;

    .line 126
    .line 127
    if-eqz v5, :cond_6

    .line 128
    .line 129
    invoke-virtual {p0}, LU/D;->a()I

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    goto :goto_2

    .line 134
    :cond_6
    const/4 v6, -0x1

    .line 135
    :goto_2
    if-eqz v5, :cond_7

    .line 136
    .line 137
    if-ne p2, v6, :cond_7

    .line 138
    .line 139
    return-object p0

    .line 140
    :cond_7
    const/4 p0, 0x0

    .line 141
    if-eqz p1, :cond_9

    .line 142
    .line 143
    invoke-direct {v2}, LU/k;->r()LU/t;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    new-instance p2, LU/k$l;

    .line 148
    .line 149
    invoke-direct {p2, v2, p0}, LU/k$l;-><init>(LU/k;Lo8/c;)V

    .line 150
    .line 151
    .line 152
    iput-object v2, v0, LU/k$k;->a:Ljava/lang/Object;

    .line 153
    .line 154
    iput-object p0, v0, LU/k$k;->b:Ljava/lang/Object;

    .line 155
    .line 156
    iput v4, v0, LU/k$k;->f:I

    .line 157
    .line 158
    invoke-interface {p1, p2, v0}, LU/t;->d(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    if-ne p2, v1, :cond_8

    .line 163
    .line 164
    goto :goto_4

    .line 165
    :cond_8
    move-object p0, v2

    .line 166
    :goto_3
    check-cast p2, Lkotlin/Pair;

    .line 167
    .line 168
    goto :goto_6

    .line 169
    :cond_9
    invoke-direct {v2}, LU/k;->r()LU/t;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    new-instance p2, LU/k$m;

    .line 174
    .line 175
    invoke-direct {p2, v2, v6, p0}, LU/k$m;-><init>(LU/k;ILo8/c;)V

    .line 176
    .line 177
    .line 178
    iput-object v2, v0, LU/k$k;->a:Ljava/lang/Object;

    .line 179
    .line 180
    iput-object p0, v0, LU/k$k;->b:Ljava/lang/Object;

    .line 181
    .line 182
    iput v3, v0, LU/k$k;->f:I

    .line 183
    .line 184
    invoke-interface {p1, p2, v0}, LU/t;->a(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    if-ne p2, v1, :cond_a

    .line 189
    .line 190
    :goto_4
    return-object v1

    .line 191
    :cond_a
    move-object p0, v2

    .line 192
    :goto_5
    check-cast p2, Lkotlin/Pair;

    .line 193
    .line 194
    :goto_6
    invoke-virtual {p2}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    check-cast p1, LU/D;

    .line 199
    .line 200
    invoke-virtual {p2}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    check-cast p2, Ljava/lang/Boolean;

    .line 205
    .line 206
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    if-eqz p2, :cond_b

    .line 211
    .line 212
    iget-object p0, p0, LU/k;->h:LU/l;

    .line 213
    .line 214
    invoke-virtual {p0, p1}, LU/l;->c(LU/D;)LU/D;

    .line 215
    .line 216
    .line 217
    :cond_b
    return-object p1

    .line 218
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 219
    .line 220
    const-string p1, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    .line 221
    .line 222
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw p0
.end method

.method private final x(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LU/k;->s()LU/F;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, LU/G;->a(LU/F;Lo8/c;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final y(ZLo8/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LU/k$n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/k$n;

    .line 7
    .line 8
    iget v1, v0, LU/k$n;->o:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$n;->o:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/k$n;-><init>(LU/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/k$n;->i:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$n;->o:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    packed-switch v2, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :pswitch_0
    iget-object p0, v0, LU/k$n;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p0, Lkotlin/jvm/internal/C;

    .line 49
    .line 50
    iget-object p1, v0, LU/k$n;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lkotlin/jvm/internal/E;

    .line 53
    .line 54
    iget-object v0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, LU/d;

    .line 57
    .line 58
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_9

    .line 62
    .line 63
    :catchall_0
    move-exception p0

    .line 64
    goto/16 :goto_a

    .line 65
    .line 66
    :pswitch_1
    iget-boolean p0, v0, LU/k$n;->e:Z

    .line 67
    .line 68
    iget-object p1, v0, LU/k$n;->d:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Lkotlin/jvm/internal/E;

    .line 71
    .line 72
    iget-object v2, v0, LU/k$n;->c:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, Lkotlin/jvm/internal/E;

    .line 75
    .line 76
    iget-object v5, v0, LU/k$n;->b:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v5, LU/d;

    .line 79
    .line 80
    iget-object v6, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v6, LU/k;

    .line 83
    .line 84
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_7

    .line 88
    .line 89
    :pswitch_2
    iget-boolean p1, v0, LU/k$n;->e:Z

    .line 90
    .line 91
    iget-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p0, LU/k;

    .line 94
    .line 95
    :try_start_1
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch LU/d; {:try_start_1 .. :try_end_1} :catch_0

    .line 96
    .line 97
    .line 98
    goto/16 :goto_5

    .line 99
    .line 100
    :catch_0
    move-exception p2

    .line 101
    goto/16 :goto_6

    .line 102
    .line 103
    :pswitch_3
    iget-boolean p1, v0, LU/k$n;->e:Z

    .line 104
    .line 105
    iget-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p0, LU/k;

    .line 108
    .line 109
    :try_start_2
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch LU/d; {:try_start_2 .. :try_end_2} :catch_0

    .line 110
    .line 111
    .line 112
    goto/16 :goto_4

    .line 113
    .line 114
    :pswitch_4
    iget p0, v0, LU/k$n;->f:I

    .line 115
    .line 116
    iget-boolean p1, v0, LU/k$n;->e:Z

    .line 117
    .line 118
    iget-object v2, v0, LU/k$n;->b:Ljava/lang/Object;

    .line 119
    .line 120
    iget-object v5, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v5, LU/k;

    .line 123
    .line 124
    :try_start_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch LU/d; {:try_start_3 .. :try_end_3} :catch_1

    .line 125
    .line 126
    .line 127
    goto :goto_3

    .line 128
    :catch_1
    move-exception p2

    .line 129
    move-object p0, v5

    .line 130
    goto/16 :goto_6

    .line 131
    .line 132
    :pswitch_5
    iget-boolean p1, v0, LU/k$n;->e:Z

    .line 133
    .line 134
    iget-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast p0, LU/k;

    .line 137
    .line 138
    :try_start_4
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_4
    .catch LU/d; {:try_start_4 .. :try_end_4} :catch_0

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :pswitch_6
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    if-eqz p1, :cond_4

    .line 146
    .line 147
    :try_start_5
    iput-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 148
    .line 149
    iput-boolean p1, v0, LU/k$n;->e:Z

    .line 150
    .line 151
    const/4 p2, 0x1

    .line 152
    iput p2, v0, LU/k$n;->o:I

    .line 153
    .line 154
    invoke-direct {p0, v0}, LU/k;->x(Lo8/c;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-ne p2, v1, :cond_1

    .line 159
    .line 160
    goto/16 :goto_8

    .line 161
    .line 162
    :cond_1
    :goto_1
    if-eqz p2, :cond_2

    .line 163
    .line 164
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    goto :goto_2

    .line 169
    :cond_2
    move v2, v3

    .line 170
    :goto_2
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    iput-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 175
    .line 176
    iput-object p2, v0, LU/k$n;->b:Ljava/lang/Object;

    .line 177
    .line 178
    iput-boolean p1, v0, LU/k$n;->e:Z

    .line 179
    .line 180
    iput v2, v0, LU/k$n;->f:I

    .line 181
    .line 182
    const/4 v6, 0x2

    .line 183
    iput v6, v0, LU/k$n;->o:I

    .line 184
    .line 185
    invoke-interface {v5, v0}, LU/t;->c(Lo8/c;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5
    :try_end_5
    .catch LU/d; {:try_start_5 .. :try_end_5} :catch_0

    .line 189
    if-ne v5, v1, :cond_3

    .line 190
    .line 191
    goto/16 :goto_8

    .line 192
    .line 193
    :cond_3
    move-object v7, v5

    .line 194
    move-object v5, p0

    .line 195
    move p0, v2

    .line 196
    move-object v2, p2

    .line 197
    move-object p2, v7

    .line 198
    :goto_3
    :try_start_6
    check-cast p2, Ljava/lang/Number;

    .line 199
    .line 200
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    new-instance v6, LU/f;

    .line 205
    .line 206
    invoke-direct {v6, v2, p0, p2}, LU/f;-><init>(Ljava/lang/Object;II)V
    :try_end_6
    .catch LU/d; {:try_start_6 .. :try_end_6} :catch_1

    .line 207
    .line 208
    .line 209
    return-object v6

    .line 210
    :cond_4
    :try_start_7
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    iput-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 215
    .line 216
    iput-boolean p1, v0, LU/k$n;->e:Z

    .line 217
    .line 218
    const/4 v2, 0x3

    .line 219
    iput v2, v0, LU/k$n;->o:I

    .line 220
    .line 221
    invoke-interface {p2, v0}, LU/t;->c(Lo8/c;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p2

    .line 225
    if-ne p2, v1, :cond_5

    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_5
    :goto_4
    check-cast p2, Ljava/lang/Number;

    .line 229
    .line 230
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 231
    .line 232
    .line 233
    move-result p2

    .line 234
    invoke-direct {p0}, LU/k;->r()LU/t;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    new-instance v5, LU/k$o;

    .line 239
    .line 240
    invoke-direct {v5, p0, p2, v4}, LU/k$o;-><init>(LU/k;ILo8/c;)V

    .line 241
    .line 242
    .line 243
    iput-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 244
    .line 245
    iput-boolean p1, v0, LU/k$n;->e:Z

    .line 246
    .line 247
    const/4 p2, 0x4

    .line 248
    iput p2, v0, LU/k$n;->o:I

    .line 249
    .line 250
    invoke-interface {v2, v5, v0}, LU/t;->a(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p2

    .line 254
    if-ne p2, v1, :cond_6

    .line 255
    .line 256
    goto :goto_8

    .line 257
    :cond_6
    :goto_5
    check-cast p2, LU/f;
    :try_end_7
    .catch LU/d; {:try_start_7 .. :try_end_7} :catch_0

    .line 258
    .line 259
    return-object p2

    .line 260
    :goto_6
    new-instance v2, Lkotlin/jvm/internal/E;

    .line 261
    .line 262
    invoke-direct {v2}, Lkotlin/jvm/internal/E;-><init>()V

    .line 263
    .line 264
    .line 265
    iget-object v5, p0, LU/k;->b:LU/e;

    .line 266
    .line 267
    iput-object p0, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 268
    .line 269
    iput-object p2, v0, LU/k$n;->b:Ljava/lang/Object;

    .line 270
    .line 271
    iput-object v2, v0, LU/k$n;->c:Ljava/lang/Object;

    .line 272
    .line 273
    iput-object v2, v0, LU/k$n;->d:Ljava/lang/Object;

    .line 274
    .line 275
    iput-boolean p1, v0, LU/k$n;->e:Z

    .line 276
    .line 277
    const/4 v6, 0x5

    .line 278
    iput v6, v0, LU/k$n;->o:I

    .line 279
    .line 280
    invoke-interface {v5, p2, v0}, LU/e;->a(LU/d;Lo8/c;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    if-ne v5, v1, :cond_7

    .line 285
    .line 286
    goto :goto_8

    .line 287
    :cond_7
    move-object v6, v5

    .line 288
    move-object v5, p2

    .line 289
    move-object p2, v6

    .line 290
    move-object v6, p0

    .line 291
    move p0, p1

    .line 292
    move-object p1, v2

    .line 293
    :goto_7
    iput-object p2, p1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 294
    .line 295
    new-instance p1, Lkotlin/jvm/internal/C;

    .line 296
    .line 297
    invoke-direct {p1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 298
    .line 299
    .line 300
    :try_start_8
    new-instance p2, LU/k$p;

    .line 301
    .line 302
    invoke-direct {p2, v2, v6, p1, v4}, LU/k$p;-><init>(Lkotlin/jvm/internal/E;LU/k;Lkotlin/jvm/internal/C;Lo8/c;)V

    .line 303
    .line 304
    .line 305
    iput-object v5, v0, LU/k$n;->a:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v2, v0, LU/k$n;->b:Ljava/lang/Object;

    .line 308
    .line 309
    iput-object p1, v0, LU/k$n;->c:Ljava/lang/Object;

    .line 310
    .line 311
    iput-object v4, v0, LU/k$n;->d:Ljava/lang/Object;

    .line 312
    .line 313
    const/4 v4, 0x6

    .line 314
    iput v4, v0, LU/k$n;->o:I

    .line 315
    .line 316
    invoke-direct {v6, p0, p2, v0}, LU/k;->q(ZLkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 320
    if-ne p0, v1, :cond_8

    .line 321
    .line 322
    :goto_8
    return-object v1

    .line 323
    :cond_8
    move-object p0, p1

    .line 324
    move-object p1, v2

    .line 325
    :goto_9
    new-instance p2, LU/f;

    .line 326
    .line 327
    iget-object p1, p1, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 328
    .line 329
    if-eqz p1, :cond_9

    .line 330
    .line 331
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    :cond_9
    iget p0, p0, Lkotlin/jvm/internal/C;->a:I

    .line 336
    .line 337
    invoke-direct {p2, p1, v3, p0}, LU/f;-><init>(Ljava/lang/Object;II)V

    .line 338
    .line 339
    .line 340
    return-object p2

    .line 341
    :catchall_1
    move-exception p0

    .line 342
    move-object v0, v5

    .line 343
    :goto_a
    invoke-static {v0, p0}, Ll8/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 344
    .line 345
    .line 346
    throw v0

    .line 347
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final z(ZLo8/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LU/k;->c:LP9/O;

    .line 2
    .line 3
    invoke-interface {v0}, LP9/O;->j()Lkotlin/coroutines/CoroutineContext;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LU/k$q;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p0, p1, v2}, LU/k$q;-><init>(LU/k;ZLo8/c;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1, p2}, LP9/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final B(Ljava/lang/Object;ZLo8/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p3, LU/k$x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LU/k$x;

    .line 7
    .line 8
    iget v1, v0, LU/k$x;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$x;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$x;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LU/k$x;-><init>(LU/k;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LU/k$x;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$x;->d:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, LU/k$x;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lkotlin/jvm/internal/C;

    .line 41
    .line 42
    invoke-static {p3}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p3}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance v5, Lkotlin/jvm/internal/C;

    .line 58
    .line 59
    invoke-direct {v5}, Lkotlin/jvm/internal/C;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, LU/k;->s()LU/F;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    new-instance v4, LU/k$y;

    .line 67
    .line 68
    const/4 v9, 0x0

    .line 69
    move-object v6, p0

    .line 70
    move-object v7, p1

    .line 71
    move v8, p2

    .line 72
    invoke-direct/range {v4 .. v9}, LU/k$y;-><init>(Lkotlin/jvm/internal/C;LU/k;Ljava/lang/Object;ZLo8/c;)V

    .line 73
    .line 74
    .line 75
    iput-object v5, v0, LU/k$x;->a:Ljava/lang/Object;

    .line 76
    .line 77
    iput v3, v0, LU/k$x;->d:I

    .line 78
    .line 79
    invoke-interface {p3, v4, v0}, LU/F;->e(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-ne p0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object p0, v5

    .line 87
    :goto_1
    iget p0, p0, Lkotlin/jvm/internal/C;->a:I

    .line 88
    .line 89
    invoke-static {p0}, Lkotlin/coroutines/jvm/internal/b;->c(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0
.end method

.method public a(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-interface {p2}, Lo8/c;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LU/J$a$a;->a:LU/J$a$a;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LU/J;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, p0}, LU/J;->a(LU/i;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    new-instance v1, LU/J;

    .line 19
    .line 20
    invoke-direct {v1, v0, p0}, LU/J;-><init>(LU/J;LU/k;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, LU/k$t;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v0, p0, p1, v2}, LU/k$t;-><init>(LU/k;Lkotlin/jvm/functions/Function2;Lo8/c;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v1, v0, p2}, LP9/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public getData()LS9/b;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->d:LS9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final s()LU/F;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->j:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU/F;

    .line 8
    .line 9
    return-object p0
.end method
