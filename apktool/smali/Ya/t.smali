.class public final LYa/t;
.super LYa/q;

# interfaces
.implements Lub/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYa/t$b;
    }
.end annotation


# instance fields
.field private final c:LYa/r;

.field private final d:I

.field private final e:[B

.field private final f:[B


# direct methods
.method private constructor <init>(LYa/t$b;)V
    .locals 4

    .line 1
    invoke-static {p1}, LYa/t$b;->a(LYa/t$b;)LYa/r;

    move-result-object v0

    invoke-virtual {v0}, LYa/r;->e()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, LYa/q;-><init>(ZLjava/lang/String;)V

    invoke-static {p1}, LYa/t$b;->a(LYa/t$b;)LYa/r;

    move-result-object v0

    iput-object v0, p0, LYa/t;->c:LYa/r;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, LYa/r;->f()I

    move-result v2

    invoke-static {p1}, LYa/t$b;->b(LYa/t$b;)[B

    move-result-object v3

    if-eqz v3, :cond_2

    array-length p1, v3

    add-int v0, v2, v2

    if-ne p1, v0, :cond_0

    iput v1, p0, LYa/t;->d:I

    invoke-static {v3, v1, v2}, LYa/A;->g([BII)[B

    move-result-object p1

    iput-object p1, p0, LYa/t;->e:[B

    invoke-static {v3, v2, v2}, LYa/A;->g([BII)[B

    move-result-object p1

    iput-object p1, p0, LYa/t;->f:[B

    return-void

    :cond_0
    array-length p1, v3

    add-int/lit8 v0, v2, 0x4

    add-int/2addr v0, v2

    if-ne p1, v0, :cond_1

    invoke-static {v3, v1}, Lub/g;->a([BI)I

    move-result p1

    iput p1, p0, LYa/t;->d:I

    const/4 p1, 0x4

    invoke-static {v3, p1, v2}, LYa/A;->g([BII)[B

    move-result-object v0

    iput-object v0, p0, LYa/t;->e:[B

    add-int/2addr p1, v2

    invoke-static {v3, p1, v2}, LYa/A;->g([BII)[B

    move-result-object p1

    iput-object p1, p0, LYa/t;->f:[B

    return-void

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "public key has wrong size"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-virtual {v0}, LYa/r;->d()LYa/w;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v0}, LYa/r;->d()LYa/w;

    move-result-object v0

    invoke-interface {v0}, LYa/w;->a()I

    move-result v0

    iput v0, p0, LYa/t;->d:I

    goto :goto_0

    :cond_3
    iput v1, p0, LYa/t;->d:I

    :goto_0
    invoke-static {p1}, LYa/t$b;->c(LYa/t$b;)[B

    move-result-object v0

    if-eqz v0, :cond_5

    array-length v1, v0

    if-ne v1, v2, :cond_4

    iput-object v0, p0, LYa/t;->e:[B

    goto :goto_1

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "length of root must be equal to length of digest"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    new-array v0, v2, [B

    iput-object v0, p0, LYa/t;->e:[B

    :goto_1
    invoke-static {p1}, LYa/t$b;->d(LYa/t$b;)[B

    move-result-object p1

    if-eqz p1, :cond_7

    array-length v0, p1

    if-ne v0, v2, :cond_6

    iput-object p1, p0, LYa/t;->f:[B

    return-void

    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "length of publicSeed must be equal to length of digest"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    new-array p1, v2, [B

    iput-object p1, p0, LYa/t;->f:[B

    return-void

    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "params == null"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method synthetic constructor <init>(LYa/t$b;LYa/t$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LYa/t;-><init>(LYa/t$b;)V

    return-void
.end method


# virtual methods
.method public c()LYa/r;
    .locals 0

    .line 1
    iget-object p0, p0, LYa/t;->c:LYa/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()[B
    .locals 0

    .line 1
    iget-object p0, p0, LYa/t;->f:[B

    .line 2
    .line 3
    invoke-static {p0}, LYa/A;->c([B)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public e()[B
    .locals 0

    .line 1
    iget-object p0, p0, LYa/t;->e:[B

    .line 2
    .line 3
    invoke-static {p0}, LYa/A;->c([B)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public f()[B
    .locals 4

    .line 1
    iget-object v0, p0, LYa/t;->c:LYa/r;

    .line 2
    .line 3
    invoke-virtual {v0}, LYa/r;->f()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LYa/t;->d:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    add-int/lit8 v3, v0, 0x4

    .line 13
    .line 14
    add-int/2addr v3, v0

    .line 15
    new-array v3, v3, [B

    .line 16
    .line 17
    invoke-static {v1, v3, v2}, Lub/g;->c(I[BI)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    add-int v1, v0, v0

    .line 23
    .line 24
    new-array v3, v1, [B

    .line 25
    .line 26
    :goto_0
    iget-object v1, p0, LYa/t;->e:[B

    .line 27
    .line 28
    invoke-static {v3, v1, v2}, LYa/A;->e([B[BI)V

    .line 29
    .line 30
    .line 31
    add-int/2addr v2, v0

    .line 32
    iget-object p0, p0, LYa/t;->f:[B

    .line 33
    .line 34
    invoke-static {v3, p0, v2}, LYa/A;->e([B[BI)V

    .line 35
    .line 36
    .line 37
    return-object v3
.end method

.method public getEncoded()[B
    .locals 0

    .line 1
    invoke-virtual {p0}, LYa/t;->f()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
