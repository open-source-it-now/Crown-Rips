.class Lfa/b0;
.super Ljava/io/InputStream;


# instance fields
.field private final a:Lfa/D;

.field private final b:Z

.field private c:Z

.field private d:I

.field private e:Lfa/c;

.field private f:Ljava/io/InputStream;


# direct methods
.method constructor <init>(Lfa/D;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lfa/b0;->c:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lfa/b0;->d:I

    .line 9
    .line 10
    iput-object p1, p0, Lfa/b0;->a:Lfa/D;

    .line 11
    .line 12
    iput-boolean p2, p0, Lfa/b0;->b:Z

    .line 13
    .line 14
    return-void
.end method

.method private c()Lfa/c;
    .locals 3

    .line 1
    iget-object v0, p0, Lfa/b0;->a:Lfa/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Lfa/D;->g()Lfa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-boolean v0, p0, Lfa/b0;->b:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget v0, p0, Lfa/b0;->d:I

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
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
    const-string v2, "expected octet-aligned bitstring, but found padBits: "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget p0, p0, Lfa/b0;->d:I

    .line 31
    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 44
    return-object p0

    .line 45
    :cond_2
    instance-of v1, v0, Lfa/c;

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    iget p0, p0, Lfa/b0;->d:I

    .line 50
    .line 51
    if-nez p0, :cond_3

    .line 52
    .line 53
    check-cast v0, Lfa/c;

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_3
    new-instance p0, Ljava/io/IOException;

    .line 57
    .line 58
    const-string v0, "only the last nested bitstring can have padding"

    .line 59
    .line 60
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_4
    new-instance p0, Ljava/io/IOException;

    .line 65
    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string v2, "unknown object encountered: "

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0
.end method


# virtual methods
.method g()I
    .locals 0

    .line 1
    iget p0, p0, Lfa/b0;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public read()I
    .locals 3

    .line 1
    iget-object v0, p0, Lfa/b0;->f:Ljava/io/InputStream;

    const/4 v1, -0x1

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lfa/b0;->c:Z

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0}, Lfa/b0;->c()Lfa/c;

    move-result-object v0

    iput-object v0, p0, Lfa/b0;->e:Lfa/c;

    if-nez v0, :cond_1

    return v1

    :cond_1
    const/4 v2, 0x0

    iput-boolean v2, p0, Lfa/b0;->c:Z

    :cond_2
    invoke-interface {v0}, Lfa/c;->d()Ljava/io/InputStream;

    move-result-object v0

    iput-object v0, p0, Lfa/b0;->f:Ljava/io/InputStream;

    :cond_3
    iget-object v0, p0, Lfa/b0;->f:Ljava/io/InputStream;

    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    move-result v0

    if-ltz v0, :cond_4

    return v0

    :cond_4
    iget-object v0, p0, Lfa/b0;->e:Lfa/c;

    invoke-interface {v0}, Lfa/c;->e()I

    move-result v0

    iput v0, p0, Lfa/b0;->d:I

    invoke-direct {p0}, Lfa/b0;->c()Lfa/c;

    move-result-object v0

    iput-object v0, p0, Lfa/b0;->e:Lfa/c;

    if-nez v0, :cond_2

    const/4 v0, 0x0

    iput-object v0, p0, Lfa/b0;->f:Ljava/io/InputStream;

    return v1
.end method

.method public read([BII)I
    .locals 5

    .line 2
    iget-object v0, p0, Lfa/b0;->f:Ljava/io/InputStream;

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lfa/b0;->c:Z

    if-nez v0, :cond_0

    return v2

    :cond_0
    invoke-direct {p0}, Lfa/b0;->c()Lfa/c;

    move-result-object v0

    iput-object v0, p0, Lfa/b0;->e:Lfa/c;

    if-nez v0, :cond_1

    return v2

    :cond_1
    iput-boolean v1, p0, Lfa/b0;->c:Z

    :cond_2
    invoke-interface {v0}, Lfa/c;->d()Ljava/io/InputStream;

    move-result-object v0

    iput-object v0, p0, Lfa/b0;->f:Ljava/io/InputStream;

    :cond_3
    iget-object v0, p0, Lfa/b0;->f:Ljava/io/InputStream;

    add-int v3, p2, v1

    sub-int v4, p3, v1

    invoke-virtual {v0, p1, v3, v4}, Ljava/io/InputStream;->read([BII)I

    move-result v0

    if-ltz v0, :cond_4

    add-int/2addr v1, v0

    if-ne v1, p3, :cond_3

    return v1

    :cond_4
    iget-object v0, p0, Lfa/b0;->e:Lfa/c;

    invoke-interface {v0}, Lfa/c;->e()I

    move-result v0

    iput v0, p0, Lfa/b0;->d:I

    invoke-direct {p0}, Lfa/b0;->c()Lfa/c;

    move-result-object v0

    iput-object v0, p0, Lfa/b0;->e:Lfa/c;

    if-nez v0, :cond_2

    const/4 p1, 0x0

    iput-object p1, p0, Lfa/b0;->f:Ljava/io/InputStream;

    const/4 p0, 0x1

    if-ge v1, p0, :cond_5

    return v2

    :cond_5
    return v1
.end method
