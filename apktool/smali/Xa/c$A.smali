.class LXa/c$A;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "A"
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
    invoke-direct {p0}, LXa/c$A;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 3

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
    invoke-static {p0}, LBa/l;->k(Ljava/lang/Object;)LBa/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LBa/l;->m()Lja/a;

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
    new-instance v0, LYa/t$b;

    .line 32
    .line 33
    new-instance v1, LYa/r;

    .line 34
    .line 35
    invoke-virtual {p0}, LBa/l;->i()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {p0}, LBa/l;->l()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-static {p2}, LXa/e;->j(Lfa/t;)Lla/j;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-direct {v1, v2, p0, p2}, LYa/r;-><init>(IILla/j;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v1}, LYa/t$b;-><init>(LYa/r;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, LBa/p;->k()[B

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {v0, p0}, LYa/t$b;->g([B)LYa/t$b;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p1}, LBa/p;->l()[B

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0, p1}, LYa/t$b;->h([B)LYa/t$b;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    :goto_0
    invoke-virtual {p0}, LYa/t$b;->e()LYa/t;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_0
    invoke-virtual {p1}, Lja/b;->m()Lfa/y;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    new-instance p1, LYa/t$b;

    .line 87
    .line 88
    const/4 p2, 0x0

    .line 89
    invoke-static {p0, p2}, Lub/g;->a([BI)I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    invoke-static {p2}, LYa/r;->i(I)LYa/r;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-direct {p1, p2}, LYa/t$b;-><init>(LYa/r;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, p0}, LYa/t$b;->f([B)LYa/t$b;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    goto :goto_0
.end method
