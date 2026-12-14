.class final LB4/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lz4/h;


# instance fields
.field private final a:LB4/o;

.field private final b:Ljava/lang/String;

.field private final c:Lz4/c;

.field private final d:Lz4/g;

.field private final e:LB4/s;


# direct methods
.method constructor <init>(LB4/o;Ljava/lang/String;Lz4/c;Lz4/g;LB4/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/r;->a:LB4/o;

    .line 5
    .line 6
    iput-object p2, p0, LB4/r;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LB4/r;->c:Lz4/c;

    .line 9
    .line 10
    iput-object p4, p0, LB4/r;->d:Lz4/g;

    .line 11
    .line 12
    iput-object p5, p0, LB4/r;->e:LB4/s;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic b(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public a(Lz4/d;)V
    .locals 1

    .line 1
    new-instance v0, LB4/q;

    .line 2
    .line 3
    invoke-direct {v0}, LB4/q;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LB4/r;->c(Lz4/d;Lz4/j;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public c(Lz4/d;Lz4/j;)V
    .locals 3

    .line 1
    iget-object v0, p0, LB4/r;->e:LB4/s;

    .line 2
    .line 3
    invoke-static {}, LB4/n;->a()LB4/n$a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, LB4/r;->a:LB4/o;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, LB4/n$a;->e(LB4/o;)LB4/n$a;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p1}, LB4/n$a;->c(Lz4/d;)LB4/n$a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v1, p0, LB4/r;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v1}, LB4/n$a;->f(Ljava/lang/String;)LB4/n$a;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v1, p0, LB4/r;->d:Lz4/g;

    .line 24
    .line 25
    invoke-virtual {p1, v1}, LB4/n$a;->d(Lz4/g;)LB4/n$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p0, p0, LB4/r;->c:Lz4/c;

    .line 30
    .line 31
    invoke-virtual {p1, p0}, LB4/n$a;->b(Lz4/c;)LB4/n$a;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, LB4/n$a;->a()LB4/n;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {v0, p0, p2}, LB4/s;->a(LB4/n;Lz4/j;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
