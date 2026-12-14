.class public Lfa/Q;
.super Ljava/lang/Object;

# interfaces
.implements Lfa/c;


# instance fields
.field private a:Lfa/D;

.field private b:Lfa/b0;


# direct methods
.method constructor <init>(Lfa/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfa/Q;->a:Lfa/D;

    .line 5
    .line 6
    return-void
.end method

.method static c(Lfa/D;)Lfa/P;
    .locals 2

    .line 1
    new-instance v0, Lfa/b0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lfa/b0;-><init>(Lfa/D;Z)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lwb/a;->c(Ljava/io/InputStream;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v0}, Lfa/b0;->g()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    new-instance v1, Lfa/P;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lfa/P;-><init>([BI)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method


# virtual methods
.method public b()Lfa/y;
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lfa/Q;->f()Lfa/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance v0, Lfa/x;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "IOException converting stream to byte array: "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-direct {v0, v1, p0}, Lfa/x;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    throw v0
.end method

.method public d()Ljava/io/InputStream;
    .locals 3

    .line 1
    new-instance v0, Lfa/b0;

    .line 2
    .line 3
    iget-object v1, p0, Lfa/Q;->a:Lfa/D;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lfa/b0;-><init>(Lfa/D;Z)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lfa/Q;->b:Lfa/b0;

    .line 10
    .line 11
    return-object v0
.end method

.method public e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/Q;->b:Lfa/b0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/b0;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public f()Lfa/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/Q;->a:Lfa/D;

    .line 2
    .line 3
    invoke-static {p0}, Lfa/Q;->c(Lfa/D;)Lfa/P;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
