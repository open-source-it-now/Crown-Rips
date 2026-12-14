.class public Lfa/Y;
.super Ljava/lang/Object;

# interfaces
.implements Lfa/e;
.implements Lfa/L0;


# instance fields
.field private a:Lfa/D;


# direct methods
.method constructor <init>(Lfa/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfa/Y;->a:Lfa/D;

    .line 5
    .line 6
    return-void
.end method

.method static c(Lfa/D;)Lfa/X;
    .locals 1

    .line 1
    new-instance v0, Lfa/X;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/D;->h()Lfa/f;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lfa/X;-><init>(Lfa/f;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public b()Lfa/y;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lfa/Y;->f()Lfa/y;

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
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1, p0}, Lfa/x;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v0
.end method

.method public f()Lfa/y;
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/Y;->a:Lfa/D;

    .line 2
    .line 3
    invoke-static {p0}, Lfa/Y;->c(Lfa/D;)Lfa/X;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
