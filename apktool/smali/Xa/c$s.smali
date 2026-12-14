.class LXa/c$s;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "s"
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
    invoke-direct {p0}, LXa/c$s;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lja/b;->m()Lfa/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-virtual {p0, p2}, Lfa/B;->z(I)Lfa/e;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p1}, Lja/b;->i()Lja/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lja/a;->i()Lfa/t;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, LXa/e;->K(Lfa/t;)LSa/d;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p2, LSa/f;

    .line 35
    .line 36
    invoke-direct {p2, p1, p0}, LSa/f;-><init>(LSa/d;[B)V

    .line 37
    .line 38
    .line 39
    return-object p2
.end method
