.class public final LP7/b;
.super LP7/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP7/b$j;
    }
.end annotation


# static fields
.field public static final l:LP7/b$j;


# instance fields
.field private final a:Lq0/q;

.field private final b:Lq0/i;

.field private final c:LO7/b;

.field private final d:Lq0/i;

.field private final e:Lq0/h;

.field private final f:Lq0/x;

.field private final g:Lq0/x;

.field private final h:Lq0/x;

.field private final i:Lq0/x;

.field private final j:Lq0/x;

.field private final k:Lq0/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LP7/b$j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LP7/b$j;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LP7/b;->l:LP7/b$j;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lq0/q;)V
    .locals 1

    .line 1
    const-string v0, "__db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LP7/a;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, LO7/b;

    .line 10
    .line 11
    invoke-direct {v0}, LO7/b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LP7/b;->c:LO7/b;

    .line 15
    .line 16
    iput-object p1, p0, LP7/b;->a:Lq0/q;

    .line 17
    .line 18
    new-instance v0, LP7/b$a;

    .line 19
    .line 20
    invoke-direct {v0, p1, p0}, LP7/b$a;-><init>(Lq0/q;LP7/b;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LP7/b;->b:Lq0/i;

    .line 24
    .line 25
    new-instance v0, LP7/b$b;

    .line 26
    .line 27
    invoke-direct {v0, p1, p0}, LP7/b$b;-><init>(Lq0/q;LP7/b;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LP7/b;->d:Lq0/i;

    .line 31
    .line 32
    new-instance v0, LP7/b$c;

    .line 33
    .line 34
    invoke-direct {v0, p1, p0}, LP7/b$c;-><init>(Lq0/q;LP7/b;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, LP7/b;->e:Lq0/h;

    .line 38
    .line 39
    new-instance v0, LP7/b$d;

    .line 40
    .line 41
    invoke-direct {v0, p1}, LP7/b$d;-><init>(Lq0/q;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, LP7/b;->f:Lq0/x;

    .line 45
    .line 46
    new-instance v0, LP7/b$e;

    .line 47
    .line 48
    invoke-direct {v0, p1}, LP7/b$e;-><init>(Lq0/q;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, LP7/b;->g:Lq0/x;

    .line 52
    .line 53
    new-instance v0, LP7/b$f;

    .line 54
    .line 55
    invoke-direct {v0, p1}, LP7/b$f;-><init>(Lq0/q;)V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, LP7/b;->h:Lq0/x;

    .line 59
    .line 60
    new-instance v0, LP7/b$g;

    .line 61
    .line 62
    invoke-direct {v0, p1}, LP7/b$g;-><init>(Lq0/q;)V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, LP7/b;->i:Lq0/x;

    .line 66
    .line 67
    new-instance v0, LP7/b$h;

    .line 68
    .line 69
    invoke-direct {v0, p1}, LP7/b$h;-><init>(Lq0/q;)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, LP7/b;->j:Lq0/x;

    .line 73
    .line 74
    new-instance v0, LP7/b$i;

    .line 75
    .line 76
    invoke-direct {v0, p1}, LP7/b$i;-><init>(Lq0/q;)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, LP7/b;->k:Lq0/x;

    .line 80
    .line 81
    return-void
.end method

.method public static final synthetic r(LP7/b;)LO7/b;
    .locals 0

    .line 1
    iget-object p0, p0, LP7/b;->c:LO7/b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(LQ7/d;LQ7/a;Z)Z
    .locals 1

    .line 1
    const-string v0, "update"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "asset"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-super {p0, p1, p2, p3}, LP7/a;->a(LQ7/d;LQ7/a;Z)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object p2, p0, LP7/b;->a:Lq0/q;

    .line 21
    .line 22
    invoke-virtual {p2}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 26
    .line 27
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 28
    .line 29
    .line 30
    return p1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 33
    .line 34
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 35
    .line 36
    .line 37
    throw p1
.end method

.method protected b()V
    .locals 3

    .line 1
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->k:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 13
    .line 14
    invoke-virtual {v1}, Lq0/q;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_1
    invoke-interface {v0}, Lu0/k;->R()I

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 21
    .line 22
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_2
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 26
    .line 27
    invoke-virtual {v1}, Lq0/q;->i()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LP7/b;->k:Lq0/x;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    goto :goto_0

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    iget-object v2, p0, LP7/b;->a:Lq0/q;

    .line 40
    .line 41
    invoke-virtual {v2}, Lq0/q;->i()V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :goto_0
    iget-object p0, p0, LP7/b;->k:Lq0/x;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method public c()Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-super {p0}, LP7/a;->c()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 11
    .line 12
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 16
    .line 17
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 23
    .line 24
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method protected d(LQ7/a;)J
    .locals 2

    .line 1
    const-string v0, "asset"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, LP7/b;->b:Lq0/i;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lq0/i;->k(Ljava/lang/Object;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iget-object p1, p0, LP7/b;->a:Lq0/q;

    .line 23
    .line 24
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 28
    .line 29
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 30
    .line 31
    .line 32
    return-wide v0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 35
    .line 36
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method public e(Ljava/util/List;LQ7/d;)V
    .locals 1

    .line 1
    const-string v0, "assets"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "update"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-super {p0, p1, p2}, LP7/a;->e(Ljava/util/List;LQ7/d;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LP7/b;->a:Lq0/q;

    .line 20
    .line 21
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 25
    .line 26
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 32
    .line 33
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method protected f(LQ7/c;)V
    .locals 1

    .line 1
    const-string v0, "updateAsset"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, LP7/b;->d:Lq0/i;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lq0/i;->j(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LP7/b;->a:Lq0/q;

    .line 22
    .line 23
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 27
    .line 28
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 34
    .line 35
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 36
    .line 37
    .line 38
    throw p1
.end method

.method protected h(Ljava/lang/String;)Ljava/util/List;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lq0/u;->o:Lq0/u$a;

    .line 6
    .line 7
    const-string v3, "SELECT * FROM assets WHERE `key` = ? LIMIT 1;"

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-virtual {v2, v3, v4}, Lq0/u$a;->a(Ljava/lang/String;I)Lq0/u;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2, v4}, Lq0/u;->c1(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v2, v4, v1}, Lq0/u;->M(ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    iget-object v1, v0, LP7/b;->a:Lq0/q;

    .line 24
    .line 25
    invoke-virtual {v1}, Lq0/q;->d()V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, LP7/b;->a:Lq0/q;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    invoke-static {v1, v2, v3, v5}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    :try_start_0
    const-string v6, "key"

    .line 37
    .line 38
    invoke-static {v1, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const-string v7, "type"

    .line 43
    .line 44
    invoke-static {v1, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    const-string v8, "id"

    .line 49
    .line 50
    invoke-static {v1, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    const-string v9, "url"

    .line 55
    .line 56
    invoke-static {v1, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    const-string v10, "headers"

    .line 61
    .line 62
    invoke-static {v1, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    const-string v11, "extra_request_headers"

    .line 67
    .line 68
    invoke-static {v1, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    const-string v12, "metadata"

    .line 73
    .line 74
    invoke-static {v1, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    const-string v13, "download_time"

    .line 79
    .line 80
    invoke-static {v1, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    move-result v13

    .line 84
    const-string v14, "relative_path"

    .line 85
    .line 86
    invoke-static {v1, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    const-string v15, "hash"

    .line 91
    .line 92
    invoke-static {v1, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v15

    .line 96
    const-string v3, "hash_type"

    .line 97
    .line 98
    invoke-static {v1, v3}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    const-string v4, "expected_hash"

    .line 103
    .line 104
    invoke-static {v1, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    const-string v5, "marked_for_deletion"

    .line 109
    .line 110
    invoke-static {v1, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 114
    move-object/from16 v17, v2

    .line 115
    .line 116
    :try_start_1
    new-instance v2, Ljava/util/ArrayList;

    .line 117
    .line 118
    move/from16 v18, v5

    .line 119
    .line 120
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 125
    .line 126
    .line 127
    :goto_1
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-eqz v5, :cond_c

    .line 132
    .line 133
    invoke-interface {v1, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_1

    .line 138
    .line 139
    const/4 v5, 0x0

    .line 140
    goto :goto_2

    .line 141
    :cond_1
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    :goto_2
    invoke-interface {v1, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 146
    .line 147
    .line 148
    move-result v19

    .line 149
    if-eqz v19, :cond_2

    .line 150
    .line 151
    move/from16 v20, v6

    .line 152
    .line 153
    const/4 v6, 0x0

    .line 154
    :goto_3
    move/from16 v19, v7

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_2
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v19

    .line 161
    move/from16 v20, v6

    .line 162
    .line 163
    move-object/from16 v6, v19

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :goto_4
    new-instance v7, LQ7/a;

    .line 167
    .line 168
    invoke-direct {v7, v5, v6}, LQ7/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 172
    .line 173
    .line 174
    move-result-wide v5

    .line 175
    invoke-virtual {v7, v5, v6}, LQ7/a;->B(J)V

    .line 176
    .line 177
    .line 178
    invoke-interface {v1, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_3

    .line 183
    .line 184
    const/4 v5, 0x0

    .line 185
    goto :goto_5

    .line 186
    :cond_3
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    :goto_5
    iget-object v6, v0, LP7/b;->c:LO7/b;

    .line 191
    .line 192
    invoke-virtual {v6, v5}, LO7/b;->l(Ljava/lang/String;)Landroid/net/Uri;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-virtual {v7, v5}, LQ7/a;->K(Landroid/net/Uri;)V

    .line 197
    .line 198
    .line 199
    invoke-interface {v1, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-eqz v5, :cond_4

    .line 204
    .line 205
    const/4 v5, 0x0

    .line 206
    goto :goto_6

    .line 207
    :cond_4
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    :goto_6
    iget-object v6, v0, LP7/b;->c:LO7/b;

    .line 212
    .line 213
    invoke-virtual {v6, v5}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    invoke-virtual {v7, v5}, LQ7/a;->A(Lorg/json/JSONObject;)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v1, v11}, Landroid/database/Cursor;->isNull(I)Z

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    if-eqz v5, :cond_5

    .line 225
    .line 226
    const/4 v5, 0x0

    .line 227
    goto :goto_7

    .line 228
    :cond_5
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    :goto_7
    iget-object v6, v0, LP7/b;->c:LO7/b;

    .line 233
    .line 234
    invoke-virtual {v6, v5}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    invoke-virtual {v7, v5}, LQ7/a;->x(Lorg/json/JSONObject;)V

    .line 239
    .line 240
    .line 241
    invoke-interface {v1, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 242
    .line 243
    .line 244
    move-result v5

    .line 245
    if-eqz v5, :cond_6

    .line 246
    .line 247
    const/4 v5, 0x0

    .line 248
    goto :goto_8

    .line 249
    :cond_6
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    :goto_8
    iget-object v6, v0, LP7/b;->c:LO7/b;

    .line 254
    .line 255
    invoke-virtual {v6, v5}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    invoke-virtual {v7, v5}, LQ7/a;->E(Lorg/json/JSONObject;)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v1, v13}, Landroid/database/Cursor;->isNull(I)Z

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    if-eqz v5, :cond_7

    .line 267
    .line 268
    const/4 v5, 0x0

    .line 269
    goto :goto_9

    .line 270
    :cond_7
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 271
    .line 272
    .line 273
    move-result-wide v5

    .line 274
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    :goto_9
    iget-object v6, v0, LP7/b;->c:LO7/b;

    .line 279
    .line 280
    invoke-virtual {v6, v5}, LO7/b;->g(Ljava/lang/Long;)Ljava/util/Date;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    invoke-virtual {v7, v5}, LQ7/a;->u(Ljava/util/Date;)V

    .line 285
    .line 286
    .line 287
    invoke-interface {v1, v14}, Landroid/database/Cursor;->isNull(I)Z

    .line 288
    .line 289
    .line 290
    move-result v5

    .line 291
    if-eqz v5, :cond_8

    .line 292
    .line 293
    const/4 v5, 0x0

    .line 294
    invoke-virtual {v7, v5}, LQ7/a;->F(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    goto :goto_a

    .line 298
    :catchall_0
    move-exception v0

    .line 299
    goto :goto_f

    .line 300
    :cond_8
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    invoke-virtual {v7, v5}, LQ7/a;->F(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    :goto_a
    invoke-interface {v1, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    if-eqz v5, :cond_9

    .line 312
    .line 313
    const/4 v5, 0x0

    .line 314
    invoke-virtual {v7, v5}, LQ7/a;->y([B)V

    .line 315
    .line 316
    .line 317
    goto :goto_b

    .line 318
    :cond_9
    invoke-interface {v1, v15}, Landroid/database/Cursor;->getBlob(I)[B

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    invoke-virtual {v7, v5}, LQ7/a;->y([B)V

    .line 323
    .line 324
    .line 325
    :goto_b
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    iget-object v6, v0, LP7/b;->c:LO7/b;

    .line 330
    .line 331
    invoke-virtual {v6, v5}, LO7/b;->d(I)LR7/a;

    .line 332
    .line 333
    .line 334
    move-result-object v5

    .line 335
    invoke-virtual {v7, v5}, LQ7/a;->z(LR7/a;)V

    .line 336
    .line 337
    .line 338
    invoke-interface {v1, v4}, Landroid/database/Cursor;->isNull(I)Z

    .line 339
    .line 340
    .line 341
    move-result v5

    .line 342
    if-eqz v5, :cond_a

    .line 343
    .line 344
    const/4 v5, 0x0

    .line 345
    invoke-virtual {v7, v5}, LQ7/a;->w(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    :goto_c
    move/from16 v6, v18

    .line 349
    .line 350
    goto :goto_d

    .line 351
    :cond_a
    const/4 v5, 0x0

    .line 352
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v6

    .line 356
    invoke-virtual {v7, v6}, LQ7/a;->w(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    goto :goto_c

    .line 360
    :goto_d
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 361
    .line 362
    .line 363
    move-result v16

    .line 364
    if-eqz v16, :cond_b

    .line 365
    .line 366
    const/4 v5, 0x1

    .line 367
    goto :goto_e

    .line 368
    :cond_b
    const/4 v5, 0x0

    .line 369
    :goto_e
    invoke-virtual {v7, v5}, LQ7/a;->D(Z)V

    .line 370
    .line 371
    .line 372
    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 373
    .line 374
    .line 375
    move/from16 v18, v6

    .line 376
    .line 377
    move/from16 v7, v19

    .line 378
    .line 379
    move/from16 v6, v20

    .line 380
    .line 381
    goto/16 :goto_1

    .line 382
    .line 383
    :cond_c
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 384
    .line 385
    .line 386
    invoke-virtual/range {v17 .. v17}, Lq0/u;->release()V

    .line 387
    .line 388
    .line 389
    return-object v2

    .line 390
    :catchall_1
    move-exception v0

    .line 391
    move-object/from16 v17, v2

    .line 392
    .line 393
    :goto_f
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 394
    .line 395
    .line 396
    invoke-virtual/range {v17 .. v17}, Lq0/u;->release()V

    .line 397
    .line 398
    .line 399
    throw v0
.end method

.method public i(Ljava/util/UUID;)Ljava/util/List;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "id"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v3, Lq0/u;->o:Lq0/u$a;

    .line 11
    .line 12
    const-string v4, "SELECT assets.* FROM assets INNER JOIN updates_assets ON updates_assets.asset_id = assets.id INNER JOIN updates ON updates_assets.update_id = updates.id WHERE updates.id = ?;"

    .line 13
    .line 14
    const/4 v5, 0x1

    .line 15
    invoke-virtual {v3, v4, v5}, Lq0/u$a;->a(Ljava/lang/String;I)Lq0/u;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    iget-object v4, v0, LP7/b;->c:LO7/b;

    .line 20
    .line 21
    invoke-virtual {v4, v1}, LO7/b;->n(Ljava/util/UUID;)[B

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v3, v5, v1}, Lq0/u;->w0(I[B)V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, LP7/b;->a:Lq0/q;

    .line 29
    .line 30
    invoke-virtual {v1}, Lq0/q;->d()V

    .line 31
    .line 32
    .line 33
    iget-object v1, v0, LP7/b;->a:Lq0/q;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    invoke-static {v1, v3, v4, v6}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :try_start_0
    const-string v7, "key"

    .line 42
    .line 43
    invoke-static {v1, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    const-string v8, "type"

    .line 48
    .line 49
    invoke-static {v1, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    invoke-static {v1, v2}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const-string v9, "url"

    .line 58
    .line 59
    invoke-static {v1, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    const-string v10, "headers"

    .line 64
    .line 65
    invoke-static {v1, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v10

    .line 69
    const-string v11, "extra_request_headers"

    .line 70
    .line 71
    invoke-static {v1, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v11

    .line 75
    const-string v12, "metadata"

    .line 76
    .line 77
    invoke-static {v1, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result v12

    .line 81
    const-string v13, "download_time"

    .line 82
    .line 83
    invoke-static {v1, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v13

    .line 87
    const-string v14, "relative_path"

    .line 88
    .line 89
    invoke-static {v1, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result v14

    .line 93
    const-string v15, "hash"

    .line 94
    .line 95
    invoke-static {v1, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    move-result v15

    .line 99
    const-string v4, "hash_type"

    .line 100
    .line 101
    invoke-static {v1, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    const-string v5, "expected_hash"

    .line 106
    .line 107
    invoke-static {v1, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    const-string v6, "marked_for_deletion"

    .line 112
    .line 113
    invoke-static {v1, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 117
    move-object/from16 v17, v3

    .line 118
    .line 119
    :try_start_1
    new-instance v3, Ljava/util/ArrayList;

    .line 120
    .line 121
    move/from16 v18, v6

    .line 122
    .line 123
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 128
    .line 129
    .line 130
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-eqz v6, :cond_b

    .line 135
    .line 136
    invoke-interface {v1, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_0

    .line 141
    .line 142
    const/4 v6, 0x0

    .line 143
    goto :goto_1

    .line 144
    :cond_0
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    :goto_1
    invoke-interface {v1, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 149
    .line 150
    .line 151
    move-result v19

    .line 152
    if-eqz v19, :cond_1

    .line 153
    .line 154
    move/from16 v20, v7

    .line 155
    .line 156
    const/4 v7, 0x0

    .line 157
    :goto_2
    move/from16 v19, v8

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_1
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v19

    .line 164
    move/from16 v20, v7

    .line 165
    .line 166
    move-object/from16 v7, v19

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :goto_3
    new-instance v8, LQ7/a;

    .line 170
    .line 171
    invoke-direct {v8, v6, v7}, LQ7/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 175
    .line 176
    .line 177
    move-result-wide v6

    .line 178
    invoke-virtual {v8, v6, v7}, LQ7/a;->B(J)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v1, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-eqz v6, :cond_2

    .line 186
    .line 187
    const/4 v6, 0x0

    .line 188
    goto :goto_4

    .line 189
    :cond_2
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    :goto_4
    iget-object v7, v0, LP7/b;->c:LO7/b;

    .line 194
    .line 195
    invoke-virtual {v7, v6}, LO7/b;->l(Ljava/lang/String;)Landroid/net/Uri;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    invoke-virtual {v8, v6}, LQ7/a;->K(Landroid/net/Uri;)V

    .line 200
    .line 201
    .line 202
    invoke-interface {v1, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    if-eqz v6, :cond_3

    .line 207
    .line 208
    const/4 v6, 0x0

    .line 209
    goto :goto_5

    .line 210
    :cond_3
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    :goto_5
    iget-object v7, v0, LP7/b;->c:LO7/b;

    .line 215
    .line 216
    invoke-virtual {v7, v6}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    invoke-virtual {v8, v6}, LQ7/a;->A(Lorg/json/JSONObject;)V

    .line 221
    .line 222
    .line 223
    invoke-interface {v1, v11}, Landroid/database/Cursor;->isNull(I)Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-eqz v6, :cond_4

    .line 228
    .line 229
    const/4 v6, 0x0

    .line 230
    goto :goto_6

    .line 231
    :cond_4
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v6

    .line 235
    :goto_6
    iget-object v7, v0, LP7/b;->c:LO7/b;

    .line 236
    .line 237
    invoke-virtual {v7, v6}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    invoke-virtual {v8, v6}, LQ7/a;->x(Lorg/json/JSONObject;)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v1, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-eqz v6, :cond_5

    .line 249
    .line 250
    const/4 v6, 0x0

    .line 251
    goto :goto_7

    .line 252
    :cond_5
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    :goto_7
    iget-object v7, v0, LP7/b;->c:LO7/b;

    .line 257
    .line 258
    invoke-virtual {v7, v6}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    invoke-virtual {v8, v6}, LQ7/a;->E(Lorg/json/JSONObject;)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v1, v13}, Landroid/database/Cursor;->isNull(I)Z

    .line 266
    .line 267
    .line 268
    move-result v6

    .line 269
    if-eqz v6, :cond_6

    .line 270
    .line 271
    const/4 v6, 0x0

    .line 272
    goto :goto_8

    .line 273
    :cond_6
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 274
    .line 275
    .line 276
    move-result-wide v6

    .line 277
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    :goto_8
    iget-object v7, v0, LP7/b;->c:LO7/b;

    .line 282
    .line 283
    invoke-virtual {v7, v6}, LO7/b;->g(Ljava/lang/Long;)Ljava/util/Date;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    invoke-virtual {v8, v6}, LQ7/a;->u(Ljava/util/Date;)V

    .line 288
    .line 289
    .line 290
    invoke-interface {v1, v14}, Landroid/database/Cursor;->isNull(I)Z

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    if-eqz v6, :cond_7

    .line 295
    .line 296
    const/4 v6, 0x0

    .line 297
    invoke-virtual {v8, v6}, LQ7/a;->F(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    goto :goto_9

    .line 301
    :catchall_0
    move-exception v0

    .line 302
    goto :goto_e

    .line 303
    :cond_7
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v6

    .line 307
    invoke-virtual {v8, v6}, LQ7/a;->F(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    :goto_9
    invoke-interface {v1, v15}, Landroid/database/Cursor;->isNull(I)Z

    .line 311
    .line 312
    .line 313
    move-result v6

    .line 314
    if-eqz v6, :cond_8

    .line 315
    .line 316
    const/4 v6, 0x0

    .line 317
    invoke-virtual {v8, v6}, LQ7/a;->y([B)V

    .line 318
    .line 319
    .line 320
    goto :goto_a

    .line 321
    :cond_8
    invoke-interface {v1, v15}, Landroid/database/Cursor;->getBlob(I)[B

    .line 322
    .line 323
    .line 324
    move-result-object v6

    .line 325
    invoke-virtual {v8, v6}, LQ7/a;->y([B)V

    .line 326
    .line 327
    .line 328
    :goto_a
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 329
    .line 330
    .line 331
    move-result v6

    .line 332
    iget-object v7, v0, LP7/b;->c:LO7/b;

    .line 333
    .line 334
    invoke-virtual {v7, v6}, LO7/b;->d(I)LR7/a;

    .line 335
    .line 336
    .line 337
    move-result-object v6

    .line 338
    invoke-virtual {v8, v6}, LQ7/a;->z(LR7/a;)V

    .line 339
    .line 340
    .line 341
    invoke-interface {v1, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 342
    .line 343
    .line 344
    move-result v6

    .line 345
    if-eqz v6, :cond_9

    .line 346
    .line 347
    const/4 v6, 0x0

    .line 348
    invoke-virtual {v8, v6}, LQ7/a;->w(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    :goto_b
    move/from16 v7, v18

    .line 352
    .line 353
    goto :goto_c

    .line 354
    :cond_9
    const/4 v6, 0x0

    .line 355
    invoke-interface {v1, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v7

    .line 359
    invoke-virtual {v8, v7}, LQ7/a;->w(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    goto :goto_b

    .line 363
    :goto_c
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 364
    .line 365
    .line 366
    move-result v16

    .line 367
    if-eqz v16, :cond_a

    .line 368
    .line 369
    const/4 v6, 0x1

    .line 370
    goto :goto_d

    .line 371
    :cond_a
    const/4 v6, 0x0

    .line 372
    :goto_d
    invoke-virtual {v8, v6}, LQ7/a;->D(Z)V

    .line 373
    .line 374
    .line 375
    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 376
    .line 377
    .line 378
    move/from16 v18, v7

    .line 379
    .line 380
    move/from16 v8, v19

    .line 381
    .line 382
    move/from16 v7, v20

    .line 383
    .line 384
    goto/16 :goto_0

    .line 385
    .line 386
    :cond_b
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 387
    .line 388
    .line 389
    invoke-virtual/range {v17 .. v17}, Lq0/u;->release()V

    .line 390
    .line 391
    .line 392
    return-object v3

    .line 393
    :catchall_1
    move-exception v0

    .line 394
    move-object/from16 v17, v3

    .line 395
    .line 396
    :goto_e
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 397
    .line 398
    .line 399
    invoke-virtual/range {v17 .. v17}, Lq0/u;->release()V

    .line 400
    .line 401
    .line 402
    throw v0
.end method

.method protected j()Ljava/util/List;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lq0/u;->o:Lq0/u$a;

    .line 4
    .line 5
    const-string v2, "SELECT * FROM assets WHERE marked_for_deletion = 1;"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-virtual {v1, v2, v3}, Lq0/u$a;->a(Ljava/lang/String;I)Lq0/u;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, v0, LP7/b;->a:Lq0/q;

    .line 13
    .line 14
    invoke-virtual {v2}, Lq0/q;->d()V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, LP7/b;->a:Lq0/q;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-static {v2, v1, v3, v4}, Ls0/b;->b(Lq0/q;Lu0/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    :try_start_0
    const-string v5, "key"

    .line 25
    .line 26
    invoke-static {v2, v5}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    const-string v6, "type"

    .line 31
    .line 32
    invoke-static {v2, v6}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    const-string v7, "id"

    .line 37
    .line 38
    invoke-static {v2, v7}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    const-string v8, "url"

    .line 43
    .line 44
    invoke-static {v2, v8}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    const-string v9, "headers"

    .line 49
    .line 50
    invoke-static {v2, v9}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v9

    .line 54
    const-string v10, "extra_request_headers"

    .line 55
    .line 56
    invoke-static {v2, v10}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    const-string v11, "metadata"

    .line 61
    .line 62
    invoke-static {v2, v11}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    const-string v12, "download_time"

    .line 67
    .line 68
    invoke-static {v2, v12}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v12

    .line 72
    const-string v13, "relative_path"

    .line 73
    .line 74
    invoke-static {v2, v13}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v13

    .line 78
    const-string v14, "hash"

    .line 79
    .line 80
    invoke-static {v2, v14}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 81
    .line 82
    .line 83
    move-result v14

    .line 84
    const-string v15, "hash_type"

    .line 85
    .line 86
    invoke-static {v2, v15}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v15

    .line 90
    const-string v3, "expected_hash"

    .line 91
    .line 92
    invoke-static {v2, v3}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    const-string v4, "marked_for_deletion"

    .line 97
    .line 98
    invoke-static {v2, v4}, Ls0/a;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 102
    move-object/from16 v17, v1

    .line 103
    .line 104
    :try_start_1
    new-instance v1, Ljava/util/ArrayList;

    .line 105
    .line 106
    move/from16 v18, v4

    .line 107
    .line 108
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    .line 114
    .line 115
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_b

    .line 120
    .line 121
    invoke-interface {v2, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_0

    .line 126
    .line 127
    const/4 v4, 0x0

    .line 128
    goto :goto_1

    .line 129
    :cond_0
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    :goto_1
    invoke-interface {v2, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 134
    .line 135
    .line 136
    move-result v19

    .line 137
    if-eqz v19, :cond_1

    .line 138
    .line 139
    move/from16 v20, v5

    .line 140
    .line 141
    const/4 v5, 0x0

    .line 142
    :goto_2
    move/from16 v19, v6

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_1
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v19

    .line 149
    move/from16 v20, v5

    .line 150
    .line 151
    move-object/from16 v5, v19

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :goto_3
    new-instance v6, LQ7/a;

    .line 155
    .line 156
    invoke-direct {v6, v4, v5}, LQ7/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 160
    .line 161
    .line 162
    move-result-wide v4

    .line 163
    invoke-virtual {v6, v4, v5}, LQ7/a;->B(J)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v2, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-eqz v4, :cond_2

    .line 171
    .line 172
    const/4 v4, 0x0

    .line 173
    goto :goto_4

    .line 174
    :cond_2
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    :goto_4
    iget-object v5, v0, LP7/b;->c:LO7/b;

    .line 179
    .line 180
    invoke-virtual {v5, v4}, LO7/b;->l(Ljava/lang/String;)Landroid/net/Uri;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    invoke-virtual {v6, v4}, LQ7/a;->K(Landroid/net/Uri;)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v2, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 188
    .line 189
    .line 190
    move-result v4

    .line 191
    if-eqz v4, :cond_3

    .line 192
    .line 193
    const/4 v4, 0x0

    .line 194
    goto :goto_5

    .line 195
    :cond_3
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    :goto_5
    iget-object v5, v0, LP7/b;->c:LO7/b;

    .line 200
    .line 201
    invoke-virtual {v5, v4}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-virtual {v6, v4}, LQ7/a;->A(Lorg/json/JSONObject;)V

    .line 206
    .line 207
    .line 208
    invoke-interface {v2, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-eqz v4, :cond_4

    .line 213
    .line 214
    const/4 v4, 0x0

    .line 215
    goto :goto_6

    .line 216
    :cond_4
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    :goto_6
    iget-object v5, v0, LP7/b;->c:LO7/b;

    .line 221
    .line 222
    invoke-virtual {v5, v4}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    invoke-virtual {v6, v4}, LQ7/a;->x(Lorg/json/JSONObject;)V

    .line 227
    .line 228
    .line 229
    invoke-interface {v2, v11}, Landroid/database/Cursor;->isNull(I)Z

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-eqz v4, :cond_5

    .line 234
    .line 235
    const/4 v4, 0x0

    .line 236
    goto :goto_7

    .line 237
    :cond_5
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    :goto_7
    iget-object v5, v0, LP7/b;->c:LO7/b;

    .line 242
    .line 243
    invoke-virtual {v5, v4}, LO7/b;->j(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    invoke-virtual {v6, v4}, LQ7/a;->E(Lorg/json/JSONObject;)V

    .line 248
    .line 249
    .line 250
    invoke-interface {v2, v12}, Landroid/database/Cursor;->isNull(I)Z

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    if-eqz v4, :cond_6

    .line 255
    .line 256
    const/4 v4, 0x0

    .line 257
    goto :goto_8

    .line 258
    :cond_6
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 259
    .line 260
    .line 261
    move-result-wide v4

    .line 262
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    :goto_8
    iget-object v5, v0, LP7/b;->c:LO7/b;

    .line 267
    .line 268
    invoke-virtual {v5, v4}, LO7/b;->g(Ljava/lang/Long;)Ljava/util/Date;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    invoke-virtual {v6, v4}, LQ7/a;->u(Ljava/util/Date;)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v2, v13}, Landroid/database/Cursor;->isNull(I)Z

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    if-eqz v4, :cond_7

    .line 280
    .line 281
    const/4 v4, 0x0

    .line 282
    invoke-virtual {v6, v4}, LQ7/a;->F(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    goto :goto_9

    .line 286
    :catchall_0
    move-exception v0

    .line 287
    goto :goto_e

    .line 288
    :cond_7
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    invoke-virtual {v6, v4}, LQ7/a;->F(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    :goto_9
    invoke-interface {v2, v14}, Landroid/database/Cursor;->isNull(I)Z

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    if-eqz v4, :cond_8

    .line 300
    .line 301
    const/4 v4, 0x0

    .line 302
    invoke-virtual {v6, v4}, LQ7/a;->y([B)V

    .line 303
    .line 304
    .line 305
    goto :goto_a

    .line 306
    :cond_8
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getBlob(I)[B

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    invoke-virtual {v6, v4}, LQ7/a;->y([B)V

    .line 311
    .line 312
    .line 313
    :goto_a
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    iget-object v5, v0, LP7/b;->c:LO7/b;

    .line 318
    .line 319
    invoke-virtual {v5, v4}, LO7/b;->d(I)LR7/a;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    invoke-virtual {v6, v4}, LQ7/a;->z(LR7/a;)V

    .line 324
    .line 325
    .line 326
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 327
    .line 328
    .line 329
    move-result v4

    .line 330
    if-eqz v4, :cond_9

    .line 331
    .line 332
    const/4 v4, 0x0

    .line 333
    invoke-virtual {v6, v4}, LQ7/a;->w(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    :goto_b
    move/from16 v5, v18

    .line 337
    .line 338
    goto :goto_c

    .line 339
    :cond_9
    const/4 v4, 0x0

    .line 340
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    invoke-virtual {v6, v5}, LQ7/a;->w(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    goto :goto_b

    .line 348
    :goto_c
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 349
    .line 350
    .line 351
    move-result v16

    .line 352
    if-eqz v16, :cond_a

    .line 353
    .line 354
    const/16 v16, 0x1

    .line 355
    .line 356
    move/from16 v4, v16

    .line 357
    .line 358
    goto :goto_d

    .line 359
    :cond_a
    const/4 v4, 0x0

    .line 360
    :goto_d
    invoke-virtual {v6, v4}, LQ7/a;->D(Z)V

    .line 361
    .line 362
    .line 363
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 364
    .line 365
    .line 366
    move/from16 v18, v5

    .line 367
    .line 368
    move/from16 v6, v19

    .line 369
    .line 370
    move/from16 v5, v20

    .line 371
    .line 372
    goto/16 :goto_0

    .line 373
    .line 374
    :cond_b
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 375
    .line 376
    .line 377
    invoke-virtual/range {v17 .. v17}, Lq0/u;->release()V

    .line 378
    .line 379
    .line 380
    return-object v1

    .line 381
    :catchall_1
    move-exception v0

    .line 382
    move-object/from16 v17, v1

    .line 383
    .line 384
    :goto_e
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 385
    .line 386
    .line 387
    invoke-virtual/range {v17 .. v17}, Lq0/u;->release()V

    .line 388
    .line 389
    .line 390
    throw v0
.end method

.method protected k()V
    .locals 3

    .line 1
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->g:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 13
    .line 14
    invoke-virtual {v1}, Lq0/q;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_1
    invoke-interface {v0}, Lu0/k;->R()I

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 21
    .line 22
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_2
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 26
    .line 27
    invoke-virtual {v1}, Lq0/q;->i()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LP7/b;->g:Lq0/x;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    goto :goto_0

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    iget-object v2, p0, LP7/b;->a:Lq0/q;

    .line 40
    .line 41
    invoke-virtual {v2}, Lq0/q;->i()V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :goto_0
    iget-object p0, p0, LP7/b;->g:Lq0/x;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method protected m(JLjava/util/UUID;)V
    .locals 2

    .line 1
    const-string v0, "updateId"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP7/b;->f:Lq0/x;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-interface {v0, v1, p1, p2}, Lu0/i;->q0(IJ)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LP7/b;->c:LO7/b;

    .line 22
    .line 23
    invoke-virtual {p1, p3}, LO7/b;->n(Ljava/util/UUID;)[B

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 p2, 0x2

    .line 28
    invoke-interface {v0, p2, p1}, Lu0/i;->w0(I[B)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object p1, p0, LP7/b;->a:Lq0/q;

    .line 32
    .line 33
    invoke-virtual {p1}, Lq0/q;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    :try_start_1
    invoke-interface {v0}, Lu0/k;->R()I

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LP7/b;->a:Lq0/q;

    .line 40
    .line 41
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    .line 43
    .line 44
    :try_start_2
    iget-object p1, p0, LP7/b;->a:Lq0/q;

    .line 45
    .line 46
    invoke-virtual {p1}, Lq0/q;->i()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, LP7/b;->f:Lq0/x;

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    iget-object p2, p0, LP7/b;->a:Lq0/q;

    .line 59
    .line 60
    invoke-virtual {p2}, Lq0/q;->i()V

    .line 61
    .line 62
    .line 63
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 64
    :goto_0
    iget-object p0, p0, LP7/b;->f:Lq0/x;

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 67
    .line 68
    .line 69
    throw p1
.end method

.method protected n()V
    .locals 3

    .line 1
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->j:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 13
    .line 14
    invoke-virtual {v1}, Lq0/q;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_1
    invoke-interface {v0}, Lu0/k;->R()I

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 21
    .line 22
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_2
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 26
    .line 27
    invoke-virtual {v1}, Lq0/q;->i()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LP7/b;->j:Lq0/x;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    goto :goto_0

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    iget-object v2, p0, LP7/b;->a:Lq0/q;

    .line 40
    .line 41
    invoke-virtual {v2}, Lq0/q;->i()V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :goto_0
    iget-object p0, p0, LP7/b;->j:Lq0/x;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method protected o()V
    .locals 3

    .line 1
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->h:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 13
    .line 14
    invoke-virtual {v1}, Lq0/q;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_1
    invoke-interface {v0}, Lu0/k;->R()I

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 21
    .line 22
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_2
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 26
    .line 27
    invoke-virtual {v1}, Lq0/q;->i()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LP7/b;->h:Lq0/x;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    goto :goto_0

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    iget-object v2, p0, LP7/b;->a:Lq0/q;

    .line 40
    .line 41
    invoke-virtual {v2}, Lq0/q;->i()V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :goto_0
    iget-object p0, p0, LP7/b;->h:Lq0/x;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method protected p()V
    .locals 3

    .line 1
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->i:Lq0/x;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/x;->b()Lu0/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 13
    .line 14
    invoke-virtual {v1}, Lq0/q;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :try_start_1
    invoke-interface {v0}, Lu0/k;->R()I

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 21
    .line 22
    invoke-virtual {v1}, Lq0/q;->B()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_2
    iget-object v1, p0, LP7/b;->a:Lq0/q;

    .line 26
    .line 27
    invoke-virtual {v1}, Lq0/q;->i()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LP7/b;->i:Lq0/x;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    goto :goto_0

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    :try_start_3
    iget-object v2, p0, LP7/b;->a:Lq0/q;

    .line 40
    .line 41
    invoke-virtual {v2}, Lq0/q;->i()V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 45
    :goto_0
    iget-object p0, p0, LP7/b;->i:Lq0/x;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lq0/x;->h(Lu0/k;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method public q(LQ7/a;)V
    .locals 1

    .line 1
    const-string v0, "assetEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq0/q;->d()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP7/b;->a:Lq0/q;

    .line 12
    .line 13
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v0, p0, LP7/b;->e:Lq0/h;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lq0/h;->j(Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LP7/b;->a:Lq0/q;

    .line 22
    .line 23
    invoke-virtual {p1}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 27
    .line 28
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    iget-object p0, p0, LP7/b;->a:Lq0/q;

    .line 34
    .line 35
    invoke-virtual {p0}, Lq0/q;->i()V

    .line 36
    .line 37
    .line 38
    throw p1
.end method
