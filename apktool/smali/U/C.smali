.class public final LU/C;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU/t;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:LY9/a;

.field private final c:LU/b;

.field private final d:LS9/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "filePath"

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
    iput-object p1, p0, LU/C;->a:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p1, v0, v1}, LY9/g;->b(ZILjava/lang/Object;)LY9/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LU/C;->b:LY9/a;

    .line 19
    .line 20
    new-instance v0, LU/b;

    .line 21
    .line 22
    invoke-direct {v0, p1}, LU/b;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LU/C;->c:LU/b;

    .line 26
    .line 27
    new-instance p1, LU/C$c;

    .line 28
    .line 29
    invoke-direct {p1, v1}, LU/C$c;-><init>(Lo8/c;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, LS9/d;->j(Lkotlin/jvm/functions/Function2;)LS9/b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, LU/C;->d:LS9/b;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public a(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, LU/C$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/C$b;

    .line 7
    .line 8
    iget v1, v0, LU/C$b;->e:I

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
    iput v1, v0, LU/C$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/C$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/C$b;-><init>(LU/C;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/C$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/C$b;->e:I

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
    iget-boolean p0, v0, LU/C$b;->b:Z

    .line 40
    .line 41
    iget-object p1, v0, LU/C$b;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, LY9/a;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception p2

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, LU/C;->b:LY9/a;

    .line 63
    .line 64
    invoke-interface {p0, v4}, LY9/a;->b(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    :try_start_1
    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    iput-object p0, v0, LU/C$b;->a:Ljava/lang/Object;

    .line 73
    .line 74
    iput-boolean p2, v0, LU/C$b;->b:Z

    .line 75
    .line 76
    iput v3, v0, LU/C$b;->e:I

    .line 77
    .line 78
    invoke-interface {p1, v2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 82
    if-ne p1, v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    move-object v5, p1

    .line 86
    move-object p1, p0

    .line 87
    move p0, p2

    .line 88
    move-object p2, v5

    .line 89
    :goto_1
    if-eqz p0, :cond_4

    .line 90
    .line 91
    invoke-interface {p1, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    return-object p2

    .line 95
    :catchall_1
    move-exception p1

    .line 96
    move-object v5, p1

    .line 97
    move-object p1, p0

    .line 98
    move p0, p2

    .line 99
    move-object p2, v5

    .line 100
    :goto_2
    if-eqz p0, :cond_5

    .line 101
    .line 102
    invoke-interface {p1, v4}, LY9/a;->c(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    throw p2
.end method

.method public b(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU/C;->c:LU/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/b;->d()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Lkotlin/coroutines/jvm/internal/b;->c(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public c(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU/C;->c:LU/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LU/b;->b()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Lkotlin/coroutines/jvm/internal/b;->c(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public d(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, LU/C$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/C$a;

    .line 7
    .line 8
    iget v1, v0, LU/C$a;->e:I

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
    iput v1, v0, LU/C$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/C$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/C$a;-><init>(LU/C;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/C$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/C$a;->e:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, LU/C$a;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, LY9/a;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_4

    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p0, v0, LU/C$a;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, LY9/a;

    .line 63
    .line 64
    iget-object p1, v0, LU/C$a;->a:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 67
    .line 68
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, LU/C;->b:LY9/a;

    .line 76
    .line 77
    iput-object p1, v0, LU/C$a;->a:Ljava/lang/Object;

    .line 78
    .line 79
    iput-object p0, v0, LU/C$a;->b:Ljava/lang/Object;

    .line 80
    .line 81
    iput v4, v0, LU/C$a;->e:I

    .line 82
    .line 83
    invoke-interface {p0, v5, v0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    if-ne p2, v1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    :goto_1
    :try_start_1
    iput-object p0, v0, LU/C$a;->a:Ljava/lang/Object;

    .line 91
    .line 92
    iput-object v5, v0, LU/C$a;->b:Ljava/lang/Object;

    .line 93
    .line 94
    iput v3, v0, LU/C$a;->e:I

    .line 95
    .line 96
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    if-ne p2, v1, :cond_5

    .line 101
    .line 102
    :goto_2
    return-object v1

    .line 103
    :cond_5
    :goto_3
    invoke-interface {p0, v5}, LY9/a;->c(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-object p2

    .line 107
    :goto_4
    invoke-interface {p0, v5}, LY9/a;->c(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw p1
.end method

.method public e()LS9/b;
    .locals 0

    .line 1
    iget-object p0, p0, LU/C;->d:LS9/b;

    .line 2
    .line 3
    return-object p0
.end method
