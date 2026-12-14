.class public LJa/i;
.super Ljava/lang/Object;

# interfaces
.implements Lla/j;


# instance fields
.field private final a:[B

.field private final b:LJa/f;

.field private final c:LJa/n;

.field private final d:[[B

.field private final e:Ljava/lang/Object;

.field private volatile f:Lla/j;


# direct methods
.method constructor <init>(LJa/f;LJa/n;Lla/j;[B[[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJa/i;->b:LJa/f;

    .line 5
    .line 6
    iput-object p2, p0, LJa/i;->c:LJa/n;

    .line 7
    .line 8
    iput-object p3, p0, LJa/i;->f:Lla/j;

    .line 9
    .line 10
    iput-object p4, p0, LJa/i;->a:[B

    .line 11
    .line 12
    iput-object p5, p0, LJa/i;->d:[[B

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, LJa/i;->e:Ljava/lang/Object;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a([BI)I
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->f:Lla/j;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lla/j;->a([BI)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public b(B)V
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->f:Lla/j;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lla/j;->b(B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->f:Lla/j;

    .line 2
    .line 3
    invoke-interface {p0}, Lla/j;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public e()I
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->f:Lla/j;

    .line 2
    .line 3
    invoke-interface {p0}, Lla/j;->e()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method f()[B
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->a:[B

    .line 2
    .line 3
    return-object p0
.end method

.method g()[[B
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->d:[[B

    .line 2
    .line 3
    return-object p0
.end method

.method h()LJa/f;
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->b:LJa/f;

    .line 2
    .line 3
    return-object p0
.end method

.method i()[B
    .locals 3

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    iget-object v1, p0, LJa/i;->f:Lla/j;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {v1, v0, v2}, Lla/j;->a([BI)I

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, LJa/i;->f:Lla/j;

    .line 13
    .line 14
    return-object v0
.end method

.method j()LJa/n;
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->c:LJa/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public update([BII)V
    .locals 0

    .line 1
    iget-object p0, p0, LJa/i;->f:Lla/j;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, Lla/j;->update([BII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
