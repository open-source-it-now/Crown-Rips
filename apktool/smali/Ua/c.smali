.class public LUa/c;
.super Lqa/a;


# instance fields
.field private final b:[B

.field private final c:LUa/a;


# direct methods
.method public constructor <init>(LUa/a;[B)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lqa/a;-><init>(Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p2}, Lub/a;->f([B)[B

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iput-object p2, p0, LUa/c;->b:[B

    .line 10
    .line 11
    iput-object p1, p0, LUa/c;->c:LUa/a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public b()LUa/a;
    .locals 0

    .line 1
    iget-object p0, p0, LUa/c;->c:LUa/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEncoded()[B
    .locals 0

    .line 1
    iget-object p0, p0, LUa/c;->b:[B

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
