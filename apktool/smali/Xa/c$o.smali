.class LXa/c$o;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "o"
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
    invoke-direct {p0}, LXa/c$o;-><init>()V

    return-void
.end method

.method private b(Lja/b;[B)LOa/d;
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
    invoke-static {p0}, LXa/e;->x(Lfa/t;)LOa/b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance p1, LOa/d;

    .line 14
    .line 15
    invoke-direct {p1, p0, p2}, LOa/d;-><init>(LOa/b;[B)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lja/b;->l()Lfa/b;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lfa/b;->A()[B

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, LXa/e;->B([B)Lfa/u;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lfa/u;->z()[B

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-direct {p0, p1, p2}, LXa/c$o;->b(Lja/b;[B)LOa/d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-direct {p0, p1, p2}, LXa/c$o;->b(Lja/b;[B)LOa/d;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
