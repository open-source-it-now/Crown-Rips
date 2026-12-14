.class public Lfa/g0;
.super Ljava/lang/Object;

# interfaces
.implements Lfa/e;
.implements Lfa/L0;


# instance fields
.field private a:Lfa/D;


# direct methods
.method public constructor <init>(Lfa/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfa/g0;->a:Lfa/D;

    .line 5
    .line 6
    return-void
.end method

.method static c(Lfa/D;)Lfa/B0;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lfa/B0;

    .line 2
    .line 3
    new-instance v1, Lfa/E0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lfa/D;->h()Lfa/f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v1, p0}, Lfa/E0;-><init>(Lfa/f;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Lfa/B0;-><init>(Lfa/E0;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :catch_0
    move-exception p0

    .line 17
    new-instance v0, Lfa/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1, p0}, Lfa/h;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method


# virtual methods
.method public b()Lfa/y;
    .locals 2

    .line 1
    const-string v0, "unable to get DER object"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Lfa/g0;->f()Lfa/y;

    .line 4
    .line 5
    .line 6
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p0

    .line 8
    :catch_0
    move-exception p0

    .line 9
    new-instance v1, Lfa/x;

    .line 10
    .line 11
    invoke-direct {v1, v0, p0}, Lfa/x;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1

    .line 15
    :catch_1
    move-exception p0

    .line 16
    new-instance v1, Lfa/x;

    .line 17
    .line 18
    invoke-direct {v1, v0, p0}, Lfa/x;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    throw v1
.end method

.method public f()Lfa/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/g0;->a:Lfa/D;

    .line 2
    .line 3
    invoke-static {p0}, Lfa/g0;->c(Lfa/D;)Lfa/B0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
