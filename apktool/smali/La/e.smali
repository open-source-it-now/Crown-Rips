.class public LLa/e;
.super LLa/b;


# instance fields
.field final c:[B

.field final d:[B


# direct methods
.method public constructor <init>(LLa/c;[B)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1}, LLa/b;-><init>(ZLLa/c;)V

    const/16 p1, 0x20

    invoke-static {p2, v0, p1}, Lub/a;->m([BII)[B

    move-result-object v0

    iput-object v0, p0, LLa/e;->c:[B

    array-length v0, p2

    invoke-static {p2, p1, v0}, Lub/a;->m([BII)[B

    move-result-object p1

    iput-object p1, p0, LLa/e;->d:[B

    array-length p0, p1

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "encoding too short"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>(LLa/c;[B[B)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1}, LLa/b;-><init>(ZLLa/c;)V

    if-eqz p2, :cond_1

    if-eqz p3, :cond_0

    invoke-static {p2}, Lub/a;->f([B)[B

    move-result-object p1

    iput-object p1, p0, LLa/e;->c:[B

    invoke-static {p3}, Lub/a;->f([B)[B

    move-result-object p1

    iput-object p1, p0, LLa/e;->d:[B

    return-void

    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "t1 cannot be null"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "rho cannot be null"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static c([B[B)[B
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lub/a;->h([B[B)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public d()[B
    .locals 0

    .line 1
    iget-object p0, p0, LLa/e;->d:[B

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
    .locals 1

    .line 1
    iget-object v0, p0, LLa/e;->c:[B

    .line 2
    .line 3
    iget-object p0, p0, LLa/e;->d:[B

    .line 4
    .line 5
    invoke-static {v0, p0}, LLa/e;->c([B[B)[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
