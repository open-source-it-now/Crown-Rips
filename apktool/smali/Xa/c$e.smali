.class LXa/c$e;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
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
    invoke-direct {p0}, LXa/c$e;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lja/b;->l()Lfa/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lfa/b;->A()[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, Lja/b;->i()Lja/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lja/a;->i()Lfa/t;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, LXa/e;->f(Lfa/t;)LGa/b;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance p2, LGa/d;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    array-length v1, p0

    .line 25
    invoke-static {p0, v0, v1}, Lub/a;->m([BII)[B

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {p2, p1, p0}, LGa/d;-><init>(LGa/b;[B)V

    .line 30
    .line 31
    .line 32
    return-object p2
.end method
