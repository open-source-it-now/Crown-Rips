.class public LWa/f;
.super LWa/d;


# instance fields
.field final c:LWa/b;

.field final d:LWa/a;


# direct methods
.method public constructor <init>(LWa/e;[B)V
    .locals 5

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0, p1}, LWa/d;-><init>(ZLWa/e;)V

    invoke-virtual {p1}, LWa/e;->b()I

    move-result p1

    array-length v0, p2

    mul-int/lit8 v1, p1, 0x4

    if-ne v0, v1, :cond_0

    new-instance v0, LWa/b;

    const/4 v2, 0x0

    invoke-static {p2, v2, p1}, Lub/a;->m([BII)[B

    move-result-object v2

    mul-int/lit8 v3, p1, 0x2

    invoke-static {p2, p1, v3}, Lub/a;->m([BII)[B

    move-result-object v4

    invoke-direct {v0, v2, v4}, LWa/b;-><init>([B[B)V

    iput-object v0, p0, LWa/f;->c:LWa/b;

    new-instance v0, LWa/a;

    mul-int/lit8 p1, p1, 0x3

    invoke-static {p2, v3, p1}, Lub/a;->m([BII)[B

    move-result-object v2

    invoke-static {p2, p1, v1}, Lub/a;->m([BII)[B

    move-result-object p1

    invoke-direct {v0, v2, p1}, LWa/a;-><init>([B[B)V

    iput-object v0, p0, LWa/f;->d:LWa/a;

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "private key encoding does not match parameters"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>(LWa/e;[B[B[B[B)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, p1}, LWa/d;-><init>(ZLWa/e;)V

    new-instance p1, LWa/b;

    invoke-direct {p1, p2, p3}, LWa/b;-><init>([B[B)V

    iput-object p1, p0, LWa/f;->c:LWa/b;

    new-instance p1, LWa/a;

    invoke-direct {p1, p4, p5}, LWa/a;-><init>([B[B)V

    iput-object p1, p0, LWa/f;->d:LWa/a;

    return-void
.end method


# virtual methods
.method public c()[B
    .locals 1

    .line 1
    iget-object p0, p0, LWa/f;->d:LWa/a;

    .line 2
    .line 3
    iget-object v0, p0, LWa/a;->a:[B

    .line 4
    .line 5
    iget-object p0, p0, LWa/a;->b:[B

    .line 6
    .line 7
    invoke-static {v0, p0}, Lub/a;->h([B[B)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getEncoded()[B
    .locals 3

    .line 1
    iget-object v0, p0, LWa/f;->c:LWa/b;

    .line 2
    .line 3
    iget-object v1, v0, LWa/b;->a:[B

    .line 4
    .line 5
    iget-object v0, v0, LWa/b;->b:[B

    .line 6
    .line 7
    iget-object p0, p0, LWa/f;->d:LWa/a;

    .line 8
    .line 9
    iget-object v2, p0, LWa/a;->a:[B

    .line 10
    .line 11
    iget-object p0, p0, LWa/a;->b:[B

    .line 12
    .line 13
    filled-new-array {v1, v0, v2, p0}, [[B

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lub/a;->j([[B)[B

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
