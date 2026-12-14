.class Lc0/c$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Lc0/c;


# direct methods
.method private constructor <init>(Lc0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc0/c$b;->a:Lc0/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lc0/c;Lc0/c$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lc0/c$b;-><init>(Lc0/c;)V

    return-void
.end method


# virtual methods
.method a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lc0/c$b;->a:Lc0/c;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iput-wide v1, v0, Lc0/c;->f:J

    .line 8
    .line 9
    iget-object v0, p0, Lc0/c$b;->a:Lc0/c;

    .line 10
    .line 11
    iget-wide v1, v0, Lc0/c;->f:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lc0/c;->f(J)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lc0/c$b;->a:Lc0/c;

    .line 17
    .line 18
    iget-object v0, v0, Lc0/c;->b:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lc0/c$b;->a:Lc0/c;

    .line 27
    .line 28
    invoke-static {v0}, Lc0/c;->c(Lc0/c;)Lc0/j;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object p0, p0, Lc0/c$b;->a:Lc0/c;

    .line 33
    .line 34
    invoke-static {p0}, Lc0/c;->b(Lc0/c;)Ljava/lang/Runnable;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {v0, p0}, Lc0/j;->a(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method
