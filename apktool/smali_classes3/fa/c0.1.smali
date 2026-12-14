.class Lfa/c0;
.super Ljava/io/InputStream;


# instance fields
.field private final a:Lfa/D;

.field private b:Z

.field private c:Ljava/io/InputStream;


# direct methods
.method constructor <init>(Lfa/D;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lfa/c0;->b:Z

    .line 6
    .line 7
    iput-object p1, p0, Lfa/c0;->a:Lfa/D;

    .line 8
    .line 9
    return-void
.end method

.method private c()Lfa/v;
    .locals 3

    .line 1
    iget-object p0, p0, Lfa/c0;->a:Lfa/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/D;->g()Lfa/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    instance-of v0, p0, Lfa/v;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p0, Lfa/v;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "unknown object encountered: "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0
.end method


# virtual methods
.method public read()I
    .locals 3

    .line 1
    iget-object v0, p0, Lfa/c0;->c:Ljava/io/InputStream;

    const/4 v1, -0x1

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lfa/c0;->b:Z

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0}, Lfa/c0;->c()Lfa/v;

    move-result-object v0

    if-nez v0, :cond_1

    return v1

    :cond_1
    const/4 v2, 0x0

    iput-boolean v2, p0, Lfa/c0;->b:Z

    :cond_2
    invoke-interface {v0}, Lfa/v;->a()Ljava/io/InputStream;

    move-result-object v0

    iput-object v0, p0, Lfa/c0;->c:Ljava/io/InputStream;

    :cond_3
    iget-object v0, p0, Lfa/c0;->c:Ljava/io/InputStream;

    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    move-result v0

    if-ltz v0, :cond_4

    return v0

    :cond_4
    invoke-direct {p0}, Lfa/c0;->c()Lfa/v;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    iput-object v0, p0, Lfa/c0;->c:Ljava/io/InputStream;

    return v1
.end method

.method public read([BII)I
    .locals 5

    .line 2
    iget-object v0, p0, Lfa/c0;->c:Ljava/io/InputStream;

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lfa/c0;->b:Z

    if-nez v0, :cond_0

    return v2

    :cond_0
    invoke-direct {p0}, Lfa/c0;->c()Lfa/v;

    move-result-object v0

    if-nez v0, :cond_1

    return v2

    :cond_1
    iput-boolean v1, p0, Lfa/c0;->b:Z

    :cond_2
    invoke-interface {v0}, Lfa/v;->a()Ljava/io/InputStream;

    move-result-object v0

    iput-object v0, p0, Lfa/c0;->c:Ljava/io/InputStream;

    :cond_3
    iget-object v0, p0, Lfa/c0;->c:Ljava/io/InputStream;

    add-int v3, p2, v1

    sub-int v4, p3, v1

    invoke-virtual {v0, p1, v3, v4}, Ljava/io/InputStream;->read([BII)I

    move-result v0

    if-ltz v0, :cond_4

    add-int/2addr v1, v0

    if-ne v1, p3, :cond_3

    return v1

    :cond_4
    invoke-direct {p0}, Lfa/c0;->c()Lfa/v;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 p1, 0x0

    iput-object p1, p0, Lfa/c0;->c:Ljava/io/InputStream;

    const/4 p0, 0x1

    if-ge v1, p0, :cond_5

    return v2

    :cond_5
    return v1
.end method
