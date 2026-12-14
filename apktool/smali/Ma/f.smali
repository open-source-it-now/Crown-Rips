.class public LMa/f;
.super LMa/d;


# instance fields
.field final c:[B

.field final d:[B

.field final e:[B

.field final f:[B

.field final i:[B

.field final n:[B

.field private final o:I


# direct methods
.method public constructor <init>(LMa/e;[B)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, LMa/f;-><init>(LMa/e;[BLMa/g;)V

    return-void
.end method

.method public constructor <init>(LMa/e;[BLMa/g;)V
    .locals 6

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, p1}, LMa/d;-><init>(ZLMa/e;)V

    invoke-virtual {p1}, LMa/e;->a()LMa/b;

    move-result-object p1

    array-length v1, p2

    const/16 v2, 0x40

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/16 v5, 0x20

    if-ne v1, v2, :cond_0

    invoke-static {p2, v4, v5}, Lub/a;->m([BII)[B

    move-result-object v1

    array-length v2, p2

    invoke-static {p2, v5, v2}, Lub/a;->m([BII)[B

    move-result-object p2

    invoke-virtual {p1, v1, p2}, LMa/b;->a([B[B)[[B

    move-result-object p1

    aget-object p2, p1, v3

    iput-object p2, p0, LMa/f;->c:[B

    const/4 p2, 0x3

    aget-object p2, p1, p2

    iput-object p2, p0, LMa/f;->d:[B

    const/4 p2, 0x4

    aget-object p2, p1, p2

    iput-object p2, p0, LMa/f;->e:[B

    aget-object p2, p1, v4

    iput-object p2, p0, LMa/f;->f:[B

    aget-object p2, p1, v0

    iput-object p2, p0, LMa/f;->i:[B

    const/4 p2, 0x5

    aget-object p1, p1, p2

    iput-object p1, p0, LMa/f;->n:[B

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LMa/b;->f()I

    move-result v0

    invoke-static {p2, v4, v0}, Lub/a;->m([BII)[B

    move-result-object v0

    iput-object v0, p0, LMa/f;->c:[B

    invoke-virtual {p1}, LMa/b;->f()I

    move-result v0

    invoke-virtual {p1}, LMa/b;->e()I

    move-result v1

    add-int/2addr v1, v0

    sub-int/2addr v1, v5

    invoke-static {p2, v0, v1}, Lub/a;->m([BII)[B

    move-result-object v1

    iput-object v1, p0, LMa/f;->f:[B

    invoke-virtual {p1}, LMa/b;->e()I

    move-result p1

    sub-int/2addr p1, v5

    add-int/2addr v0, p1

    add-int/lit8 p1, v0, 0x20

    invoke-static {p2, v0, p1}, Lub/a;->m([BII)[B

    move-result-object v1

    iput-object v1, p0, LMa/f;->i:[B

    add-int/lit8 v1, v0, 0x40

    invoke-static {p2, p1, v1}, Lub/a;->m([BII)[B

    move-result-object p1

    iput-object p1, p0, LMa/f;->d:[B

    add-int/lit8 v0, v0, 0x60

    invoke-static {p2, v1, v0}, Lub/a;->m([BII)[B

    move-result-object p1

    iput-object p1, p0, LMa/f;->e:[B

    const/4 p1, 0x0

    iput-object p1, p0, LMa/f;->n:[B

    :goto_0
    if-eqz p3, :cond_2

    iget-object p1, p0, LMa/f;->f:[B

    iget-object p2, p3, LMa/g;->c:[B

    invoke-static {p1, p2}, Lub/a;->k([B[B)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LMa/f;->i:[B

    iget-object p2, p3, LMa/g;->d:[B

    invoke-static {p1, p2}, Lub/a;->k([B[B)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "passed in public key does not match private values"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    :goto_1
    iget-object p1, p0, LMa/f;->n:[B

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    move v3, v4

    :goto_2
    iput v3, p0, LMa/f;->o:I

    return-void
.end method


# virtual methods
.method public c()I
    .locals 0

    .line 1
    iget p0, p0, LMa/f;->o:I

    .line 2
    .line 3
    return p0
.end method

.method public d()[B
    .locals 1

    .line 1
    iget-object v0, p0, LMa/f;->f:[B

    .line 2
    .line 3
    iget-object p0, p0, LMa/f;->i:[B

    .line 4
    .line 5
    invoke-static {v0, p0}, LMa/g;->c([B[B)[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public e()LMa/g;
    .locals 3

    .line 1
    new-instance v0, LMa/g;

    .line 2
    .line 3
    invoke-virtual {p0}, LMa/d;->b()LMa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, LMa/f;->f:[B

    .line 8
    .line 9
    iget-object p0, p0, LMa/f;->i:[B

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, p0}, LMa/g;-><init>(LMa/e;[B[B)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public f()[B
    .locals 0

    .line 1
    iget-object p0, p0, LMa/f;->n:[B

    .line 2
    .line 3
    invoke-static {p0}, Lub/a;->f([B)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getEncoded()[B
    .locals 4

    .line 1
    iget-object v0, p0, LMa/f;->c:[B

    .line 2
    .line 3
    iget-object v1, p0, LMa/f;->f:[B

    .line 4
    .line 5
    iget-object v2, p0, LMa/f;->i:[B

    .line 6
    .line 7
    iget-object v3, p0, LMa/f;->d:[B

    .line 8
    .line 9
    iget-object p0, p0, LMa/f;->e:[B

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, p0}, [[B

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lub/a;->j([[B)[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
