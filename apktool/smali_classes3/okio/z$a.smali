.class public final Lokio/z$a;
.super Ljava/io/OutputStream;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokio/z;->C1()Ljava/io/OutputStream;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lokio/z;


# direct methods
.method constructor <init>(Lokio/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokio/z$a;->a:Lokio/z;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/z$a;->a:Lokio/z;

    .line 2
    .line 3
    invoke-virtual {p0}, Lokio/z;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public flush()V
    .locals 1

    .line 1
    iget-object p0, p0, Lokio/z$a;->a:Lokio/z;

    .line 2
    .line 3
    iget-boolean v0, p0, Lokio/z;->c:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lokio/z;->flush()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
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
    iget-object p0, p0, Lokio/z$a;->a:Lokio/z;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, ".outputStream()"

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

.method public write(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lokio/z$a;->a:Lokio/z;

    iget-boolean v1, v0, Lokio/z;->c:Z

    if-nez v1, :cond_0

    .line 2
    iget-object v0, v0, Lokio/z;->b:Lokio/h;

    int-to-byte p1, p1

    .line 3
    invoke-virtual {v0, p1}, Lokio/h;->R1(I)Lokio/h;

    .line 4
    iget-object p0, p0, Lokio/z$a;->a:Lokio/z;

    invoke-virtual {p0}, Lokio/z;->l0()Lokio/i;

    return-void

    .line 5
    :cond_0
    new-instance p0, Ljava/io/IOException;

    const-string p1, "closed"

    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public write([BII)V
    .locals 2

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokio/z$a;->a:Lokio/z;

    iget-boolean v1, v0, Lokio/z;->c:Z

    if-nez v1, :cond_0

    .line 7
    iget-object v0, v0, Lokio/z;->b:Lokio/h;

    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lokio/h;->Q1([BII)Lokio/h;

    .line 9
    iget-object p0, p0, Lokio/z$a;->a:Lokio/z;

    invoke-virtual {p0}, Lokio/z;->l0()Lokio/i;

    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/io/IOException;

    const-string p1, "closed"

    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
