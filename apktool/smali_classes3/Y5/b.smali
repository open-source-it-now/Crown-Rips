.class public LY5/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY5/b$b;,
        LY5/b$f;,
        LY5/b$g;,
        LY5/b$h;,
        LY5/b$e;,
        LY5/b$d;,
        LY5/b$c;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ld6/a;

.field private final c:LX5/f;

.field private final d:LX5/c;

.field private final e:Landroid/content/Context;


# direct methods
.method private constructor <init>(LY5/b$b;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, LY5/b$b;->f(LY5/b$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LY5/b;->a:Ljava/lang/String;

    .line 4
    invoke-static {p1}, LY5/b$b;->g(LY5/b$b;)Ld6/a;

    move-result-object v0

    iput-object v0, p0, LY5/b;->b:Ld6/a;

    .line 5
    invoke-static {p1}, LY5/b$b;->h(LY5/b$b;)LX5/f;

    move-result-object v0

    iput-object v0, p0, LY5/b;->c:LX5/f;

    .line 6
    invoke-static {p1}, LY5/b$b;->i(LY5/b$b;)LX5/c;

    move-result-object v0

    iput-object v0, p0, LY5/b;->d:LX5/c;

    .line 7
    invoke-static {p1}, LY5/b$b;->j(LY5/b$b;)Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LY5/b;->e:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(LY5/b$b;LY5/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LY5/b;-><init>(LY5/b$b;)V

    return-void
.end method

.method public static synthetic a(LY5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LY5/b;->d()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LY5/b;->e()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static b()LY5/b$f;
    .locals 2

    .line 1
    new-instance v0, LY5/b$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LY5/b$b;-><init>(LY5/b$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method private d()V
    .locals 6

    .line 1
    iget-object v0, p0, LY5/b;->b:Ld6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld6/a;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x5f

    .line 8
    .line 9
    const/16 v2, 0x2d

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, LY5/b;->b:Ld6/a;

    .line 20
    .line 21
    iget-object v2, p0, LY5/b;->e:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ld6/a;->c(Landroid/content/Context;)Landroid/location/Location;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    iget-object v2, p0, LY5/b;->b:Ld6/a;

    .line 30
    .line 31
    iget-object v3, p0, LY5/b;->e:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {v2, v3, v1}, Ld6/a;->a(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1}, Landroid/location/Location;->getLongitude()D

    .line 38
    .line 39
    .line 40
    move-result-wide v3

    .line 41
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v1}, Landroid/location/Location;->getLatitude()D

    .line 46
    .line 47
    .line 48
    move-result-wide v4

    .line 49
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const/4 v2, 0x0

    .line 55
    move-object v1, v2

    .line 56
    move-object v3, v1

    .line 57
    :goto_0
    invoke-static {}, Lb6/c;->e()Lb6/c$k;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    const-string v5, "Android"

    .line 62
    .line 63
    invoke-interface {v4, v5}, Lb6/c$k;->a(Ljava/lang/String;)Lb6/c$l;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const-string v5, "7.14.0"

    .line 68
    .line 69
    invoke-interface {v4, v5}, Lb6/c$l;->e(Ljava/lang/String;)Lb6/c$c;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    iget-object v5, p0, LY5/b;->a:Ljava/lang/String;

    .line 74
    .line 75
    invoke-interface {v4, v5}, Lb6/c$c;->i(Ljava/lang/String;)Lb6/c$h;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-interface {v4, v2}, Lb6/c$h;->b(Ljava/lang/String;)Lb6/c$j;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-interface {v2, v3}, Lb6/c$j;->g(Ljava/lang/String;)Lb6/c$i;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v2, v1}, Lb6/c$i;->d(Ljava/lang/String;)Lb6/c$f;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iget-object v2, p0, LY5/b;->b:Ld6/a;

    .line 92
    .line 93
    iget-object v3, p0, LY5/b;->e:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {v2, v3}, Ld6/a;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-interface {v1, v2}, Lb6/c$f;->f(Ljava/lang/String;)Lb6/c$g;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-interface {v1, v0}, Lb6/c$g;->c(Ljava/lang/String;)Lb6/c$e;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v1, p0, LY5/b;->c:LX5/f;

    .line 108
    .line 109
    invoke-virtual {v1}, LX5/f;->c()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget-object v2, p0, LY5/b;->c:LX5/f;

    .line 114
    .line 115
    invoke-virtual {v2}, LX5/f;->a()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    const-string v3, "https://sdk-cdn.optimove.net/mobilesdkconfig/"

    .line 120
    .line 121
    filled-new-array {v3, v1, v2}, [Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const-string v2, "%s%s/%s.json"

    .line 126
    .line 127
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-interface {v0, v1}, Lb6/c$e;->h(Ljava/lang/String;)Lb6/c$d;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-interface {v0}, Lb6/c$d;->build()Lb6/c;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iget-object p0, p0, LY5/b;->d:LX5/c;

    .line 140
    .line 141
    invoke-virtual {p0}, LX5/c;->c()LZ5/c;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {p0, v0}, LZ5/c;->a(Ljava/util/List;)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method private e()V
    .locals 2

    .line 1
    iget-object v0, p0, LY5/b;->b:Ld6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld6/a;->e()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, LY5/b;->d:LX5/c;

    .line 12
    .line 13
    invoke-virtual {p0}, LX5/c;->c()LZ5/c;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v1, Lb6/g;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Lb6/g;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, LZ5/c;->a(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public c()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LY5/a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, LY5/a;-><init>(LY5/b;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
