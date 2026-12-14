.class LXa/c$d;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "d"
.end annotation


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LXa/c$y;-><init>(LXa/c$a;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method static b(LFa/c;Lfa/b;)LFa/e;
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lfa/b;->A()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lfa/y;->s([B)Lfa/y;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lfa/B;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LFa/e;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v2}, Lfa/B;->z(I)Lfa/e;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v2}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lfa/u;->z()[B

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-virtual {v0, v3}, Lfa/B;->z(I)Lfa/e;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lfa/u;->z()[B

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-direct {v1, p0, v2, v0}, LFa/e;-><init>(LFa/c;[B[B)V

    .line 46
    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_0
    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lfa/u;->z()[B

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v1, LFa/e;

    .line 58
    .line 59
    invoke-direct {v1, p0, v0}, LFa/e;-><init>(LFa/c;[B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    return-object v1

    .line 63
    :catch_0
    new-instance v0, LFa/e;

    .line 64
    .line 65
    invoke-virtual {p1}, Lfa/b;->A()[B

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {v0, p0, p1}, LFa/e;-><init>(LFa/c;[B)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lja/b;->i()Lja/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lja/a;->i()Lfa/t;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, LXa/e;->d(Lfa/t;)LFa/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Lja/b;->l()Lfa/b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p0, p1}, LXa/c$d;->b(LFa/c;Lfa/b;)LFa/e;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
