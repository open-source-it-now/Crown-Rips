.class LXa/c$b;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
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
    invoke-direct {p0}, LXa/c$b;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lja/b;->m()Lfa/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Lja/b;->i()Lja/a;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Lja/a;->i()Lfa/t;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {p2}, LXa/e;->b(Lfa/t;)LDa/c;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    new-instance v0, LDa/e;

    .line 26
    .line 27
    invoke-direct {v0, p2, p0}, LDa/e;-><init>(LDa/c;[B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :catch_0
    invoke-virtual {p1}, Lja/b;->l()Lfa/b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Lfa/b;->A()[B

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p1}, Lja/b;->i()Lja/a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lja/a;->i()Lfa/t;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1}, LXa/e;->b(Lfa/t;)LDa/c;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance p2, LDa/e;

    .line 52
    .line 53
    invoke-direct {p2, p1, p0}, LDa/e;-><init>(LDa/c;[B)V

    .line 54
    .line 55
    .line 56
    return-object p2
.end method
