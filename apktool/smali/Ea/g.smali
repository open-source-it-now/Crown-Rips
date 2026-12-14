.class public LEa/g;
.super LEa/e;


# instance fields
.field private final c:[B


# direct methods
.method public constructor <init>(LEa/f;[B[B[B[B[B)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, p1}, LEa/e;-><init>(ZLEa/f;)V

    .line 3
    .line 4
    .line 5
    array-length p1, p2

    .line 6
    array-length v0, p3

    .line 7
    add-int/2addr p1, v0

    .line 8
    array-length v0, p4

    .line 9
    add-int/2addr p1, v0

    .line 10
    array-length v0, p5

    .line 11
    add-int/2addr p1, v0

    .line 12
    array-length v0, p6

    .line 13
    add-int/2addr p1, v0

    .line 14
    new-array p1, p1, [B

    .line 15
    .line 16
    iput-object p1, p0, LEa/g;->c:[B

    .line 17
    .line 18
    array-length p0, p2

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-static {p2, v0, p1, v0, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    array-length p0, p2

    .line 24
    array-length p2, p3

    .line 25
    invoke-static {p3, v0, p1, p0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    array-length p2, p3

    .line 29
    add-int/2addr p0, p2

    .line 30
    array-length p2, p4

    .line 31
    invoke-static {p4, v0, p1, p0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 32
    .line 33
    .line 34
    array-length p2, p4

    .line 35
    add-int/2addr p0, p2

    .line 36
    array-length p2, p5

    .line 37
    invoke-static {p5, v0, p1, p0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 38
    .line 39
    .line 40
    array-length p2, p5

    .line 41
    add-int/2addr p0, p2

    .line 42
    array-length p2, p6

    .line 43
    invoke-static {p6, v0, p1, p0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public c()[B
    .locals 2

    .line 1
    iget-object v0, p0, LEa/g;->c:[B

    .line 2
    .line 3
    invoke-virtual {p0}, LEa/e;->b()LEa/f;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, LEa/f;->c()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    mul-int/lit8 v1, v1, 0x2

    .line 12
    .line 13
    add-int/lit8 v1, v1, 0x28

    .line 14
    .line 15
    iget-object p0, p0, LEa/g;->c:[B

    .line 16
    .line 17
    array-length p0, p0

    .line 18
    add-int/lit8 p0, p0, -0x20

    .line 19
    .line 20
    invoke-static {v0, v1, p0}, Lub/a;->m([BII)[B

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public d()[B
    .locals 2

    .line 1
    iget-object p0, p0, LEa/g;->c:[B

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    const/16 v1, 0x28

    .line 6
    .line 7
    invoke-static {p0, v0, v1}, Lub/a;->m([BII)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public e()[B
    .locals 2

    .line 1
    iget-object p0, p0, LEa/g;->c:[B

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x20

    .line 5
    .line 6
    invoke-static {p0, v0, v1}, Lub/a;->m([BII)[B

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public f()[B
    .locals 2

    .line 1
    iget-object v0, p0, LEa/g;->c:[B

    .line 2
    .line 3
    invoke-virtual {p0}, LEa/e;->b()LEa/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LEa/f;->c()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    mul-int/lit8 p0, p0, 0x2

    .line 12
    .line 13
    const/16 v1, 0x28

    .line 14
    .line 15
    add-int/2addr p0, v1

    .line 16
    invoke-static {v0, v1, p0}, Lub/a;->m([BII)[B

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public g()[B
    .locals 2

    .line 1
    iget-object p0, p0, LEa/g;->c:[B

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    add-int/lit8 v0, v0, -0x20

    .line 5
    .line 6
    array-length v1, p0

    .line 7
    invoke-static {p0, v0, v1}, Lub/a;->m([BII)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getEncoded()[B
    .locals 0

    .line 1
    iget-object p0, p0, LEa/g;->c:[B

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

.method public h()[B
    .locals 2

    .line 1
    invoke-virtual {p0}, LEa/e;->b()LEa/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LEa/f;->a()LEa/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LEa/d;->d()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    new-array v1, v1, [B

    .line 14
    .line 15
    iget-object p0, p0, LEa/g;->c:[B

    .line 16
    .line 17
    invoke-virtual {v0, p0}, LEa/d;->c([B)[B

    .line 18
    .line 19
    .line 20
    return-object v1
.end method
