.class public LY1/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LQ2/a;


# instance fields
.field private final a:Landroid/content/res/Resources;

.field private final b:LQ2/a;

.field private final c:LQ2/a;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;LQ2/a;LQ2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY1/a;->a:Landroid/content/res/Resources;

    .line 5
    .line 6
    iput-object p2, p0, LY1/a;->b:LQ2/a;

    .line 7
    .line 8
    iput-object p3, p0, LY1/a;->c:LQ2/a;

    .line 9
    .line 10
    return-void
.end method

.method private static c(LR2/f;)Z
    .locals 2

    .line 1
    invoke-interface {p0}, LR2/f;->F1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, LR2/f;->F1()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private static d(LR2/f;)Z
    .locals 1

    .line 1
    invoke-interface {p0}, LR2/f;->c0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, LR2/f;->c0()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 v0, -0x1

    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method


# virtual methods
.method public a(LR2/e;)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, LY2/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "DefaultDrawableFactory#createDrawable"

    .line 8
    .line 9
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    instance-of v0, p1, LR2/f;

    .line 13
    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    check-cast p1, LR2/f;

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 19
    .line 20
    iget-object p0, p0, LY1/a;->a:Landroid/content/res/Resources;

    .line 21
    .line 22
    invoke-interface {p1}, LR2/d;->Z0()Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, p0, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, LY1/a;->d(LR2/f;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-nez p0, :cond_2

    .line 34
    .line 35
    invoke-static {p1}, LY1/a;->c(LR2/f;)Z

    .line 36
    .line 37
    .line 38
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    invoke-static {}, LY2/b;->d()Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    invoke-static {}, LY2/b;->b()V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-object v0

    .line 51
    :cond_2
    :try_start_1
    new-instance p0, Lf2/h;

    .line 52
    .line 53
    invoke-interface {p1}, LR2/f;->c0()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-interface {p1}, LR2/f;->F1()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-direct {p0, v0, v1, p1}, Lf2/h;-><init>(Landroid/graphics/drawable/Drawable;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    .line 63
    .line 64
    invoke-static {}, LY2/b;->d()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    invoke-static {}, LY2/b;->b()V

    .line 71
    .line 72
    .line 73
    :cond_3
    return-object p0

    .line 74
    :cond_4
    :try_start_2
    iget-object v0, p0, LY1/a;->b:LQ2/a;

    .line 75
    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    invoke-interface {v0, p1}, LQ2/a;->b(LR2/e;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_6

    .line 83
    .line 84
    iget-object p0, p0, LY1/a;->b:LQ2/a;

    .line 85
    .line 86
    invoke-interface {p0, p1}, LQ2/a;->a(LR2/e;)Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    .line 89
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    invoke-static {}, LY2/b;->d()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_5

    .line 95
    .line 96
    invoke-static {}, LY2/b;->b()V

    .line 97
    .line 98
    .line 99
    :cond_5
    return-object p0

    .line 100
    :cond_6
    :try_start_3
    iget-object v0, p0, LY1/a;->c:LQ2/a;

    .line 101
    .line 102
    if-eqz v0, :cond_8

    .line 103
    .line 104
    invoke-interface {v0, p1}, LQ2/a;->b(LR2/e;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_8

    .line 109
    .line 110
    iget-object p0, p0, LY1/a;->c:LQ2/a;

    .line 111
    .line 112
    invoke-interface {p0, p1}, LQ2/a;->a(LR2/e;)Landroid/graphics/drawable/Drawable;

    .line 113
    .line 114
    .line 115
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 116
    invoke-static {}, LY2/b;->d()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_7

    .line 121
    .line 122
    invoke-static {}, LY2/b;->b()V

    .line 123
    .line 124
    .line 125
    :cond_7
    return-object p0

    .line 126
    :cond_8
    invoke-static {}, LY2/b;->d()Z

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    const/4 p1, 0x0

    .line 131
    if-eqz p0, :cond_9

    .line 132
    .line 133
    invoke-static {}, LY2/b;->b()V

    .line 134
    .line 135
    .line 136
    :cond_9
    return-object p1

    .line 137
    :catchall_0
    move-exception p0

    .line 138
    invoke-static {}, LY2/b;->d()Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_a

    .line 143
    .line 144
    invoke-static {}, LY2/b;->b()V

    .line 145
    .line 146
    .line 147
    :cond_a
    throw p0
.end method

.method public b(LR2/e;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
