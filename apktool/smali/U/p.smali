.class public final LU/p;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU/F;


# instance fields
.field private final a:Ljava/io/File;

.field private final b:LU/A;

.field private final c:LU/t;

.field private final d:Lkotlin/jvm/functions/Function0;

.field private final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final f:LY9/a;


# direct methods
.method public constructor <init>(Ljava/io/File;LU/A;LU/t;Lkotlin/jvm/functions/Function0;)V
    .locals 1

    .line 1
    const-string v0, "file"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "coordinator"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onClose"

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
    iput-object p1, p0, LU/p;->a:Ljava/io/File;

    .line 25
    .line 26
    iput-object p2, p0, LU/p;->b:LU/A;

    .line 27
    .line 28
    iput-object p3, p0, LU/p;->c:LU/t;

    .line 29
    .line 30
    iput-object p4, p0, LU/p;->d:Lkotlin/jvm/functions/Function0;

    .line 31
    .line 32
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LU/p;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    const/4 p3, 0x0

    .line 42
    invoke-static {p2, p1, p3}, LY9/g;->b(ZILjava/lang/Object;)LY9/a;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, LU/p;->f:LY9/a;

    .line 47
    .line 48
    return-void
.end method

.method private final f()V
    .locals 1

    .line 1
    iget-object p0, p0, LU/p;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v0, "StorageConnection has already been disposed."

    .line 13
    .line 14
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method private final g(Ljava/io/File;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Unable to create parent directories of "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public a(Lx8/n;Lo8/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, LU/p$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/p$a;

    .line 7
    .line 8
    iget v1, v0, LU/p$a;->f:I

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
    iput v1, v0, LU/p$a;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/p$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/p$a;-><init>(LU/p;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/p$a;->d:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/p$a;->f:I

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
    iget-boolean p0, v0, LU/p$a;->c:Z

    .line 40
    .line 41
    iget-object p1, v0, LU/p$a;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, LU/c;

    .line 44
    .line 45
    iget-object v0, v0, LU/p$a;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, LU/p;

    .line 48
    .line 49
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p2

    .line 54
    move-object v7, p2

    .line 55
    move p2, p0

    .line 56
    move-object p0, v0

    .line 57
    move-object v0, v7

    .line 58
    goto :goto_3

    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_2
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {p0}, LU/p;->f()V

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, LU/p;->f:LY9/a;

    .line 74
    .line 75
    invoke-static {p2, v4, v3, v4}, LY9/a$a;->a(LY9/a;Ljava/lang/Object;ILjava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    :try_start_1
    new-instance v2, LU/n;

    .line 80
    .line 81
    iget-object v5, p0, LU/p;->a:Ljava/io/File;

    .line 82
    .line 83
    iget-object v6, p0, LU/p;->b:LU/A;

    .line 84
    .line 85
    invoke-direct {v2, v5, v6}, LU/n;-><init>(Ljava/io/File;LU/A;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 86
    .line 87
    .line 88
    :try_start_2
    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/b;->a(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    iput-object p0, v0, LU/p$a;->a:Ljava/lang/Object;

    .line 93
    .line 94
    iput-object v2, v0, LU/p$a;->b:Ljava/lang/Object;

    .line 95
    .line 96
    iput-boolean p2, v0, LU/p$a;->c:Z

    .line 97
    .line 98
    iput v3, v0, LU/p$a;->f:I

    .line 99
    .line 100
    invoke-interface {p1, v2, v5, v0}, Lx8/n;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 104
    if-ne p1, v1, :cond_3

    .line 105
    .line 106
    return-object v1

    .line 107
    :cond_3
    move-object v0, p0

    .line 108
    move p0, p2

    .line 109
    move-object p2, p1

    .line 110
    move-object p1, v2

    .line 111
    :goto_1
    :try_start_3
    invoke-interface {p1}, LU/c;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 112
    .line 113
    .line 114
    move-object p1, v4

    .line 115
    goto :goto_2

    .line 116
    :catchall_1
    move-exception p1

    .line 117
    :goto_2
    if-nez p1, :cond_5

    .line 118
    .line 119
    if-eqz p0, :cond_4

    .line 120
    .line 121
    iget-object p0, v0, LU/p;->f:LY9/a;

    .line 122
    .line 123
    invoke-static {p0, v4, v3, v4}, LY9/a$a;->b(LY9/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    return-object p2

    .line 127
    :cond_5
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 128
    :catchall_2
    move-exception p1

    .line 129
    move p2, p0

    .line 130
    move-object p0, v0

    .line 131
    goto :goto_5

    .line 132
    :catchall_3
    move-exception p1

    .line 133
    move-object v0, p1

    .line 134
    move-object p1, v2

    .line 135
    :goto_3
    :try_start_5
    invoke-interface {p1}, LU/c;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :catchall_4
    move-exception p1

    .line 140
    :try_start_6
    invoke-static {v0, p1}, Ll8/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    :goto_4
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 144
    :catchall_5
    move-exception p1

    .line 145
    :goto_5
    if-eqz p2, :cond_6

    .line 146
    .line 147
    iget-object p0, p0, LU/p;->f:LY9/a;

    .line 148
    .line 149
    invoke-static {p0, v4, v3, v4}, LY9/a$a;->b(LY9/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_6
    throw p1
.end method

.method public b()LU/t;
    .locals 0

    .line 1
    iget-object p0, p0, LU/p;->c:LU/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, LU/p;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LU/p;->d:Lkotlin/jvm/functions/Function0;

    .line 8
    .line 9
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p2, LU/p$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LU/p$b;

    .line 7
    .line 8
    iget v1, v0, LU/p$b;->i:I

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
    iput v1, v0, LU/p$b;->i:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/p$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LU/p$b;-><init>(LU/p;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LU/p$b;->e:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/p$b;->i:I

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
    iget-object p0, v0, LU/p$b;->d:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, LU/c;

    .line 45
    .line 46
    iget-object p1, v0, LU/p$b;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, Ljava/io/File;

    .line 49
    .line 50
    iget-object v1, v0, LU/p$b;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, LY9/a;

    .line 53
    .line 54
    iget-object v0, v0, LU/p$b;->a:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, LU/p;

    .line 57
    .line 58
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_3

    .line 62
    .line 63
    :catchall_0
    move-exception p2

    .line 64
    goto/16 :goto_6

    .line 65
    .line 66
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    .line 70
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :cond_2
    iget-object p0, v0, LU/p$b;->c:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, LY9/a;

    .line 77
    .line 78
    iget-object p1, v0, LU/p$b;->b:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 81
    .line 82
    iget-object v2, v0, LU/p$b;->a:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, LU/p;

    .line 85
    .line 86
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object p2, p0

    .line 90
    move-object p0, v2

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0}, LU/p;->f()V

    .line 96
    .line 97
    .line 98
    iget-object p2, p0, LU/p;->a:Ljava/io/File;

    .line 99
    .line 100
    invoke-direct {p0, p2}, LU/p;->g(Ljava/io/File;)V

    .line 101
    .line 102
    .line 103
    iget-object p2, p0, LU/p;->f:LY9/a;

    .line 104
    .line 105
    iput-object p0, v0, LU/p$b;->a:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object p1, v0, LU/p$b;->b:Ljava/lang/Object;

    .line 108
    .line 109
    iput-object p2, v0, LU/p$b;->c:Ljava/lang/Object;

    .line 110
    .line 111
    iput v4, v0, LU/p$b;->i:I

    .line 112
    .line 113
    invoke-interface {p2, v5, v0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-ne v2, v1, :cond_4

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_4
    :goto_1
    :try_start_1
    new-instance v2, Ljava/io/File;

    .line 121
    .line 122
    new-instance v4, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    iget-object v6, p0, LU/p;->a:Ljava/io/File;

    .line 128
    .line 129
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v6, ".tmp"

    .line 137
    .line 138
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 146
    .line 147
    .line 148
    :try_start_2
    new-instance v4, LU/q;

    .line 149
    .line 150
    iget-object v6, p0, LU/p;->b:LU/A;

    .line 151
    .line 152
    invoke-direct {v4, v2, v6}, LU/q;-><init>(Ljava/io/File;LU/A;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 153
    .line 154
    .line 155
    :try_start_3
    iput-object p0, v0, LU/p$b;->a:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object p2, v0, LU/p$b;->b:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v2, v0, LU/p$b;->c:Ljava/lang/Object;

    .line 160
    .line 161
    iput-object v4, v0, LU/p$b;->d:Ljava/lang/Object;

    .line 162
    .line 163
    iput v3, v0, LU/p$b;->i:I

    .line 164
    .line 165
    invoke-interface {p1, v4, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 169
    if-ne p1, v1, :cond_5

    .line 170
    .line 171
    :goto_2
    return-object v1

    .line 172
    :cond_5
    move-object v0, p0

    .line 173
    move-object v1, p2

    .line 174
    move-object p1, v2

    .line 175
    move-object p0, v4

    .line 176
    :goto_3
    :try_start_4
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 177
    .line 178
    :try_start_5
    invoke-interface {p0}, LU/c;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 179
    .line 180
    .line 181
    move-object p0, v5

    .line 182
    goto :goto_4

    .line 183
    :catchall_1
    move-exception p0

    .line 184
    :goto_4
    if-nez p0, :cond_8

    .line 185
    .line 186
    :try_start_6
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-eqz p0, :cond_7

    .line 191
    .line 192
    iget-object p0, v0, LU/p;->a:Ljava/io/File;

    .line 193
    .line 194
    invoke-static {p1, p0}, LU/m;->a(Ljava/io/File;Ljava/io/File;)Z

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_6

    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_6
    new-instance p0, Ljava/io/IOException;

    .line 202
    .line 203
    new-instance p2, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 206
    .line 207
    .line 208
    const-string v2, "Unable to rename "

    .line 209
    .line 210
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    const-string v2, " to "

    .line 217
    .line 218
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget-object v0, v0, LU/p;->a:Ljava/io/File;

    .line 222
    .line 223
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    const-string v0, ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file."

    .line 227
    .line 228
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p2

    .line 235
    invoke-direct {p0, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw p0
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 239
    :catchall_2
    move-exception p0

    .line 240
    move-object p2, v1

    .line 241
    goto :goto_9

    .line 242
    :catch_0
    move-exception p0

    .line 243
    move-object v2, p1

    .line 244
    move-object p2, v1

    .line 245
    goto :goto_8

    .line 246
    :cond_7
    :goto_5
    :try_start_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 247
    .line 248
    invoke-interface {v1, v5}, LY9/a;->c(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0

    .line 254
    :cond_8
    :try_start_8
    throw p0
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 255
    :catchall_3
    move-exception p0

    .line 256
    move-object v1, p2

    .line 257
    move-object p1, v2

    .line 258
    move-object p2, p0

    .line 259
    move-object p0, v4

    .line 260
    :goto_6
    :try_start_9
    invoke-interface {p0}, LU/c;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 261
    .line 262
    .line 263
    goto :goto_7

    .line 264
    :catchall_4
    move-exception p0

    .line 265
    :try_start_a
    invoke-static {p2, p0}, Ll8/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 266
    .line 267
    .line 268
    :goto_7
    throw p2
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 269
    :catchall_5
    move-exception p0

    .line 270
    goto :goto_9

    .line 271
    :catch_1
    move-exception p0

    .line 272
    :goto_8
    :try_start_b
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 273
    .line 274
    .line 275
    move-result p1

    .line 276
    if-eqz p1, :cond_9

    .line 277
    .line 278
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 279
    .line 280
    .line 281
    :cond_9
    throw p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 282
    :goto_9
    invoke-interface {p2, v5}, LY9/a;->c(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    throw p0
.end method
