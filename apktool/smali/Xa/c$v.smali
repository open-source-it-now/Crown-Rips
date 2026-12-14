.class LXa/c$v;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "v"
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
    invoke-direct {p0}, LXa/c$v;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 0

    .line 1
    new-instance p0, LVa/c;

    .line 2
    .line 3
    invoke-virtual {p1}, Lja/b;->l()Lfa/b;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Lfa/b;->x()[B

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Lja/b;->i()Lja/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lja/a;->l()Lfa/e;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, LBa/h;->i(Ljava/lang/Object;)LBa/h;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, LXa/e;->S(LBa/h;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {p0, p2, p1}, LVa/c;-><init>([BLjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method
