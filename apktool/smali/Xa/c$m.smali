.class LXa/c$m;
.super LXa/c$y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "m"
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
    invoke-direct {p0}, LXa/c$m;-><init>()V

    return-void
.end method


# virtual methods
.method a(Lja/b;Ljava/lang/Object;)Lqa/a;
    .locals 0

    .line 1
    new-instance p0, LNa/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lja/b;->l()Lfa/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lfa/b;->x()[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, LNa/b;-><init>([B)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
