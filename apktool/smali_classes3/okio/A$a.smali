.class public final Lokio/A$a;
.super Ljava/io/InputStream;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokio/A;->C()Ljava/io/InputStream;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lokio/A;


# direct methods
.method constructor <init>(Lokio/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokio/A$a;->a:Lokio/A;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public available()I
    .locals 4

    .line 1
    iget-object p0, p0, Lokio/A$a;->a:Lokio/A;

    .line 2
    .line 3
    iget-boolean v0, p0, Lokio/A;->c:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lokio/A;->b:Lokio/h;

    .line 8
    .line 9
    invoke-virtual {p0}, Lokio/h;->size()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const p0, 0x7fffffff

    .line 14
    .line 15
    .line 16
    int-to-long v2, p0

    .line 17
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    long-to-int p0, v0

    .line 22
    return p0

    .line 23
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 24
    .line 25
    const-string v0, "closed"

    .line 26
    .line 27
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0
.end method

.method public close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/A$a;->a:Lokio/A;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/A;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public read()I
    .locals 4

    .line 1
    iget-object v0, p0, Lokio/A$a;->a:Lokio/A;

    iget-boolean v1, v0, Lokio/A;->c:Z

    if-nez v1, :cond_1

    .line 2
    iget-object v0, v0, Lokio/A;->b:Lokio/h;

    .line 3
    invoke-virtual {v0}, Lokio/h;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p0, Lokio/A$a;->a:Lokio/A;

    iget-object v1, v0, Lokio/A;->a:Lokio/F;

    .line 5
    iget-object v0, v0, Lokio/A;->b:Lokio/h;

    const-wide/16 v2, 0x2000

    .line 6
    invoke-interface {v1, v0, v2, v3}, Lokio/F;->read(Lokio/h;J)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    .line 7
    :cond_0
    iget-object p0, p0, Lokio/A$a;->a:Lokio/A;

    .line 8
    iget-object p0, p0, Lokio/A;->b:Lokio/h;

    .line 9
    invoke-virtual {p0}, Lokio/h;->readByte()B

    move-result p0

    and-int/lit16 p0, p0, 0xff

    return p0

    .line 10
    :cond_1
    new-instance p0, Ljava/io/IOException;

    const-string v0, "closed"

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public read([BII)I
    .locals 7

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lokio/A$a;->a:Lokio/A;

    iget-boolean v0, v0, Lokio/A;->c:Z

    if-nez v0, :cond_1

    .line 12
    array-length v0, p1

    int-to-long v1, v0

    int-to-long v3, p2

    int-to-long v5, p3

    invoke-static/range {v1 .. v6}, Lokio/e;->b(JJJ)V

    .line 13
    iget-object v0, p0, Lokio/A$a;->a:Lokio/A;

    .line 14
    iget-object v0, v0, Lokio/A;->b:Lokio/h;

    .line 15
    invoke-virtual {v0}, Lokio/h;->size()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    .line 16
    iget-object v0, p0, Lokio/A$a;->a:Lokio/A;

    iget-object v1, v0, Lokio/A;->a:Lokio/F;

    .line 17
    iget-object v0, v0, Lokio/A;->b:Lokio/h;

    const-wide/16 v2, 0x2000

    .line 18
    invoke-interface {v1, v0, v2, v3}, Lokio/F;->read(Lokio/h;J)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 p0, -0x1

    return p0

    .line 19
    :cond_0
    iget-object p0, p0, Lokio/A$a;->a:Lokio/A;

    .line 20
    iget-object p0, p0, Lokio/A;->b:Lokio/h;

    .line 21
    invoke-virtual {p0, p1, p2, p3}, Lokio/h;->read([BII)I

    move-result p0

    return p0

    .line 22
    :cond_1
    new-instance p0, Ljava/io/IOException;

    const-string p1, "closed"

    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lokio/A$a;->a:Lokio/A;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, ".inputStream()"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public transferTo(Ljava/io/OutputStream;)J
    .locals 11

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lokio/A$a;->a:Lokio/A;

    .line 7
    .line 8
    iget-boolean v0, v0, Lokio/A;->c:Z

    .line 9
    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    move-wide v2, v0

    .line 15
    :goto_0
    iget-object v4, p0, Lokio/A$a;->a:Lokio/A;

    .line 16
    .line 17
    iget-object v4, v4, Lokio/A;->b:Lokio/h;

    .line 18
    .line 19
    invoke-virtual {v4}, Lokio/h;->size()J

    .line 20
    .line 21
    .line 22
    move-result-wide v4

    .line 23
    cmp-long v4, v4, v0

    .line 24
    .line 25
    if-nez v4, :cond_1

    .line 26
    .line 27
    iget-object v4, p0, Lokio/A$a;->a:Lokio/A;

    .line 28
    .line 29
    iget-object v5, v4, Lokio/A;->a:Lokio/F;

    .line 30
    .line 31
    iget-object v4, v4, Lokio/A;->b:Lokio/h;

    .line 32
    .line 33
    const-wide/16 v6, 0x2000

    .line 34
    .line 35
    invoke-interface {v5, v4, v6, v7}, Lokio/F;->read(Lokio/h;J)J

    .line 36
    .line 37
    .line 38
    move-result-wide v4

    .line 39
    const-wide/16 v6, -0x1

    .line 40
    .line 41
    cmp-long v4, v4, v6

    .line 42
    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    return-wide v2

    .line 47
    :cond_1
    :goto_1
    iget-object v4, p0, Lokio/A$a;->a:Lokio/A;

    .line 48
    .line 49
    iget-object v4, v4, Lokio/A;->b:Lokio/h;

    .line 50
    .line 51
    invoke-virtual {v4}, Lokio/h;->size()J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    add-long/2addr v2, v4

    .line 56
    iget-object v4, p0, Lokio/A$a;->a:Lokio/A;

    .line 57
    .line 58
    iget-object v5, v4, Lokio/A;->b:Lokio/h;

    .line 59
    .line 60
    const/4 v9, 0x2

    .line 61
    const/4 v10, 0x0

    .line 62
    const-wide/16 v7, 0x0

    .line 63
    .line 64
    move-object v6, p1

    .line 65
    invoke-static/range {v5 .. v10}, Lokio/h;->a2(Lokio/h;Ljava/io/OutputStream;JILjava/lang/Object;)Lokio/h;

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 70
    .line 71
    const-string p1, "closed"

    .line 72
    .line 73
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0
.end method
