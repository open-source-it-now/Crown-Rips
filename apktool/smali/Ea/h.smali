.class public LEa/h;
.super LEa/e;


# instance fields
.field private final c:[B


# direct methods
.method public constructor <init>(LEa/f;[B)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1}, LEa/e;-><init>(ZLEa/f;)V

    .line 3
    .line 4
    .line 5
    invoke-static {p2}, Lub/a;->f([B)[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LEa/h;->c:[B

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public c()[B
    .locals 0

    .line 1
    iget-object p0, p0, LEa/h;->c:[B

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
    .locals 0

    .line 1
    invoke-virtual {p0}, LEa/h;->c()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
