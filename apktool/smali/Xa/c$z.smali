.class LXa/c$z;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "z"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, LXa/c$y;-><init>(LXa/c$a;)V

    return-void
.end method

.method synthetic constructor <init>(LXa/c$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LXa/c$z;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lja/b;->i()Lja/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lja/a;->l()Lfa/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, LBa/k;->k(Ljava/lang/Object;)LBa/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LBa/k;->l()Lja/a;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, Lja/a;->i()Lfa/t;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1}, Lja/b;->m()Lfa/y;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, LBa/p;->i(Ljava/lang/Object;)LBa/p;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, LYa/z$b;

    .line 32
    .line 33
    new-instance v1, LYa/x;

    .line 34
    .line 35
    invoke-virtual {p0}, LBa/k;->i()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-static {p2}, LXa/e;->j(Lfa/t;)Lla/j;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-direct {v1, p0, p2}, LYa/x;-><init>(ILla/j;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v0, v1}, LYa/z$b;-><init>(LYa/x;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, LBa/p;->k()[B

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {v0, p0}, LYa/z$b;->g([B)LYa/z$b;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p1}, LBa/p;->l()[B

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0, p1}, LYa/z$b;->h([B)LYa/z$b;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    :goto_0
    invoke-virtual {p0}, LYa/z$b;->e()LYa/z;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_0
    invoke-virtual {p1}, Lja/b;->m()Lfa/y;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    new-instance p1, LYa/z$b;

    .line 83
    .line 84
    const/4 p2, 0x0

    .line 85
    invoke-static {p0, p2}, Lub/g;->a([BI)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    invoke-static {p2}, LYa/x;->k(I)LYa/x;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-direct {p1, p2}, LYa/z$b;-><init>(LYa/x;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p0}, LYa/z$b;->f([B)LYa/z$b;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    goto :goto_0
.end method
