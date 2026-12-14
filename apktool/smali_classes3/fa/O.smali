.class public abstract Lfa/O;
.super Lfa/y;


# static fields
.field static final b:Lfa/L;


# instance fields
.field final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lfa/O$a;

    .line 2
    .line 3
    const-class v1, Lfa/O;

    .line 4
    .line 5
    const/16 v2, 0x1a

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lfa/O$a;-><init>(Ljava/lang/Class;I)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lfa/O;->b:Lfa/L;

    .line 11
    .line 12
    return-void
.end method

.method constructor <init>([BZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/y;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, Lub/a;->f([B)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    iput-object p1, p0, Lfa/O;->a:[B

    .line 11
    .line 12
    return-void
.end method

.method static w([B)Lfa/O;
    .locals 2

    .line 1
    new-instance v0, Lfa/y0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lfa/y0;-><init>([BZ)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/O;->a:[B

    .line 2
    .line 3
    invoke-static {p0}, Lub/a;->q([B)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method final i(Lfa/y;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lfa/O;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lfa/O;

    .line 8
    .line 9
    iget-object p0, p0, Lfa/O;->a:[B

    .line 10
    .line 11
    iget-object p1, p1, Lfa/O;->a:[B

    .line 12
    .line 13
    invoke-static {p0, p1}, Lub/a;->c([B[B)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method final k(Lfa/w;Z)V
    .locals 1

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    iget-object p0, p0, Lfa/O;->a:[B

    .line 4
    .line 5
    invoke-virtual {p1, p2, v0, p0}, Lfa/w;->o(ZI[B)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method final l()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method final q(Z)I
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/O;->a:[B

    .line 2
    .line 3
    array-length p0, p0

    .line 4
    invoke-static {p1, p0}, Lfa/w;->g(ZI)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lfa/O;->x()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final x()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/O;->a:[B

    .line 2
    .line 3
    invoke-static {p0}, Lub/i;->b([B)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
