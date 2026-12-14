.class public Ls2/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LQ2/a;


# instance fields
.field private final a:LG2/b;

.field private final b:Ljava/util/concurrent/ScheduledExecutorService;

.field private final c:Ljava/util/concurrent/ExecutorService;

.field private final d:LP1/b;

.field private final e:LJ2/d;

.field private final f:LK2/n;

.field private final g:LI1/n;

.field private final h:LI1/n;

.field private final i:LI1/n;

.field private final j:LI1/n;

.field private final k:LI1/n;

.field private final l:LI1/n;

.field private final m:LI1/n;

.field private final n:LI1/n;


# direct methods
.method public constructor <init>(LG2/b;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/ExecutorService;LP1/b;LJ2/d;LK2/n;LI1/n;LI1/n;LI1/n;LI1/n;LI1/n;LI1/n;LI1/n;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LI1/o;->b:LI1/n;

    .line 5
    .line 6
    iput-object v0, p0, Ls2/d;->n:LI1/n;

    .line 7
    .line 8
    iput-object p1, p0, Ls2/d;->a:LG2/b;

    .line 9
    .line 10
    iput-object p2, p0, Ls2/d;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 11
    .line 12
    iput-object p3, p0, Ls2/d;->c:Ljava/util/concurrent/ExecutorService;

    .line 13
    .line 14
    iput-object p4, p0, Ls2/d;->d:LP1/b;

    .line 15
    .line 16
    iput-object p5, p0, Ls2/d;->e:LJ2/d;

    .line 17
    .line 18
    iput-object p6, p0, Ls2/d;->f:LK2/n;

    .line 19
    .line 20
    iput-object p7, p0, Ls2/d;->g:LI1/n;

    .line 21
    .line 22
    iput-object p8, p0, Ls2/d;->h:LI1/n;

    .line 23
    .line 24
    iput-object p9, p0, Ls2/d;->i:LI1/n;

    .line 25
    .line 26
    iput-object p10, p0, Ls2/d;->j:LI1/n;

    .line 27
    .line 28
    iput-object p12, p0, Ls2/d;->l:LI1/n;

    .line 29
    .line 30
    iput-object p11, p0, Ls2/d;->k:LI1/n;

    .line 31
    .line 32
    iput-object p13, p0, Ls2/d;->m:LI1/n;

    .line 33
    .line 34
    return-void
.end method

.method private c(LE2/e;)LE2/a;
    .locals 4

    .line 1
    invoke-virtual {p1}, LE2/e;->d()LE2/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-interface {v0}, LE2/c;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-interface {v0}, LE2/c;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v1, v3, v3, v2, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Ls2/d;->a:LG2/b;

    .line 20
    .line 21
    invoke-interface {p0, p1, v1}, LG2/b;->a(LE2/e;Landroid/graphics/Rect;)LE2/a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private d(LE2/e;)LG2/c;
    .locals 3

    .line 1
    new-instance v0, LG2/c;

    .line 2
    .line 3
    new-instance v1, Lm2/a;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v2, p0, Ls2/d;->i:LI1/n;

    .line 10
    .line 11
    invoke-interface {v2}, LI1/n;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-direct {v1, p1, v2}, Lm2/a;-><init>(IZ)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Ls2/d;->f:LK2/n;

    .line 25
    .line 26
    invoke-direct {v0, v1, p0}, LG2/c;-><init>(LB1/d;LK2/n;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method private e(LE2/e;Landroid/graphics/Bitmap$Config;Lx2/c;)Lk2/a;
    .locals 9

    .line 1
    invoke-direct {p0, p1}, Ls2/d;->c(LE2/e;)LE2/a;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    new-instance v2, Lq2/a;

    .line 6
    .line 7
    invoke-direct {v2, p3}, Lq2/a;-><init>(LE2/a;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1}, Ls2/d;->f(LE2/e;)Ll2/b;

    .line 11
    .line 12
    .line 13
    move-result-object v6

    .line 14
    new-instance v3, Lq2/b;

    .line 15
    .line 16
    iget-object v0, p0, Ls2/d;->j:LI1/n;

    .line 17
    .line 18
    invoke-interface {v0}, LI1/n;->get()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Boolean;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-direct {v3, v6, p3, v0}, Lq2/b;-><init>(Ll2/b;LE2/a;Z)V

    .line 29
    .line 30
    .line 31
    iget-object p3, p0, Ls2/d;->h:LI1/n;

    .line 32
    .line 33
    invoke-interface {p3}, LI1/n;->get()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    check-cast p3, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-lez p3, :cond_0

    .line 44
    .line 45
    new-instance v0, Ln2/d;

    .line 46
    .line 47
    invoke-direct {v0, p3}, Ln2/d;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, v3, p2}, Ls2/d;->g(Ll2/c;Landroid/graphics/Bitmap$Config;)Ln2/b;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    move-object v7, p2

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v0, 0x0

    .line 57
    move-object v7, v0

    .line 58
    :goto_0
    iget-object p2, p0, Ls2/d;->j:LI1/n;

    .line 59
    .line 60
    invoke-interface {p2}, LI1/n;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_1

    .line 71
    .line 72
    new-instance v0, Ln2/f;

    .line 73
    .line 74
    invoke-virtual {p1}, LE2/e;->e()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    new-instance v4, Lp2/k;

    .line 79
    .line 80
    iget-object p1, p0, Ls2/d;->e:LJ2/d;

    .line 81
    .line 82
    iget-object p2, p0, Ls2/d;->l:LI1/n;

    .line 83
    .line 84
    invoke-interface {p2}, LI1/n;->get()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    iget-object p3, p0, Ls2/d;->m:LI1/n;

    .line 95
    .line 96
    invoke-interface {p3}, LI1/n;->get()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    check-cast p3, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p3

    .line 106
    invoke-direct {v4, p1, p2, p3}, Lp2/k;-><init>(LJ2/d;II)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Ls2/d;->k:LI1/n;

    .line 110
    .line 111
    invoke-interface {p1}, LI1/n;->get()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Ljava/lang/Boolean;

    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    invoke-direct/range {v0 .. v5}, Ln2/f;-><init>(Ljava/lang/String;Lk2/d;Ll2/c;Lp2/k;Z)V

    .line 122
    .line 123
    .line 124
    :cond_1
    new-instance p1, Ll2/a;

    .line 125
    .line 126
    iget-object v1, p0, Ls2/d;->e:LJ2/d;

    .line 127
    .line 128
    iget-object p2, p0, Ls2/d;->j:LI1/n;

    .line 129
    .line 130
    invoke-interface {p2}, LI1/n;->get()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    check-cast p2, Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    const/4 v8, 0x0

    .line 141
    move-object v4, v3

    .line 142
    move-object v3, v2

    .line 143
    move-object v2, v6

    .line 144
    move-object v6, v0

    .line 145
    move-object v0, p1

    .line 146
    invoke-direct/range {v0 .. v8}, Ll2/a;-><init>(LJ2/d;Ll2/b;Lk2/d;Ll2/c;ZLn2/a;Ln2/b;Lx2/d;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Ls2/d;->d:LP1/b;

    .line 150
    .line 151
    iget-object p0, p0, Ls2/d;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 152
    .line 153
    invoke-static {v0, p1, p0}, Lk2/c;->r(Lk2/a;LP1/b;Ljava/util/concurrent/ScheduledExecutorService;)Lk2/b;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0
.end method

.method private f(LE2/e;)Ll2/b;
    .locals 2

    .line 1
    iget-object v0, p0, Ls2/d;->g:LI1/n;

    .line 2
    .line 3
    invoke-interface {v0}, LI1/n;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_2

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x3

    .line 20
    if-eq v0, p0, :cond_0

    .line 21
    .line 22
    new-instance p0, Lm2/d;

    .line 23
    .line 24
    invoke-direct {p0}, Lm2/d;-><init>()V

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    new-instance p0, Lm2/c;

    .line 29
    .line 30
    invoke-direct {p0}, Lm2/c;-><init>()V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    new-instance v0, Lm2/b;

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ls2/d;->d(LE2/e;)LG2/c;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-direct {v0, p0, p1}, Lm2/b;-><init>(LG2/c;Z)V

    .line 42
    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    new-instance v0, Lm2/b;

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ls2/d;->d(LE2/e;)LG2/c;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-direct {v0, p0, v1}, Lm2/b;-><init>(LG2/c;Z)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method private g(Ll2/c;Landroid/graphics/Bitmap$Config;)Ln2/b;
    .locals 2

    .line 1
    new-instance v0, Ln2/c;

    .line 2
    .line 3
    iget-object v1, p0, Ls2/d;->e:LJ2/d;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 9
    .line 10
    :goto_0
    iget-object p0, p0, Ls2/d;->c:Ljava/util/concurrent/ExecutorService;

    .line 11
    .line 12
    invoke-direct {v0, v1, p1, p2, p0}, Ln2/c;-><init>(LJ2/d;Ll2/c;Landroid/graphics/Bitmap$Config;Ljava/util/concurrent/ExecutorService;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public a(LR2/e;)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Ls2/d;->b(LR2/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    check-cast p1, LR2/c;

    .line 10
    .line 11
    invoke-virtual {p1}, LR2/c;->f1()LE2/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, LR2/c;->g1()LE2/e;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, LE2/e;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {v0}, LE2/c;->z()Landroid/graphics/Bitmap$Config;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move-object v0, v1

    .line 33
    :goto_0
    invoke-direct {p0, p1, v0, v1}, Ls2/d;->e(LE2/e;Landroid/graphics/Bitmap$Config;Lx2/c;)Lk2/a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object p0, p0, Ls2/d;->n:LI1/n;

    .line 38
    .line 39
    invoke-interface {p0}, LI1/n;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    new-instance p0, Lr2/f;

    .line 52
    .line 53
    invoke-direct {p0, p1}, Lr2/f;-><init>(Lk2/a;)V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_2
    new-instance p0, Lr2/b;

    .line 58
    .line 59
    invoke-direct {p0, p1}, Lr2/b;-><init>(Lk2/a;)V

    .line 60
    .line 61
    .line 62
    return-object p0
.end method

.method public b(LR2/e;)Z
    .locals 0

    .line 1
    instance-of p0, p1, LR2/c;

    .line 2
    .line 3
    return p0
.end method
