.class public LY5/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LX5/d$b;
.implements LX5/d$a;


# instance fields
.field private final a:LX5/c;

.field private b:J

.field private final c:LX5/g;

.field private final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LX5/c;LX5/g;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY5/c;->a:LX5/c;

    .line 5
    .line 6
    iput-object p2, p0, LY5/c;->c:LX5/g;

    .line 7
    .line 8
    iput-object p3, p0, LY5/c;->d:Ljava/lang/String;

    .line 9
    .line 10
    const-wide/16 p1, -0x1

    .line 11
    .line 12
    iput-wide p1, p0, LY5/c;->b:J

    .line 13
    .line 14
    return-void
.end method

.method private c()Z
    .locals 5

    .line 1
    iget-wide v0, p0, LY5/c;->b:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    sget-wide v3, Lg6/f;->a:J

    .line 12
    .line 13
    add-long/2addr v3, v0

    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    cmp-long p0, v0, v3

    .line 19
    .line 20
    if-lez p0, :cond_1

    .line 21
    .line 22
    return v2

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private d()V
    .locals 5

    .line 1
    new-instance v0, Lb6/a;

    .line 2
    .line 3
    iget-object v1, p0, LY5/c;->c:LX5/g;

    .line 4
    .line 5
    invoke-virtual {v1}, LX5/g;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LY5/c;->c:LX5/g;

    .line 10
    .line 11
    invoke-virtual {v2}, LX5/g;->f()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, LY5/c;->d:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v4, p0, LY5/c;->c:LX5/g;

    .line 18
    .line 19
    invoke-virtual {v4}, LX5/g;->d()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-direct {v0, v1, v2, v3, v4}, Lb6/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LY5/c;->a:LX5/c;

    .line 27
    .line 28
    invoke-virtual {v1}, LX5/c;->c()LZ5/c;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v1, v0}, LZ5/c;->a(Ljava/util/List;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    iput-wide v0, p0, LY5/c;->b:J

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, LY5/c;->b:J

    .line 6
    .line 7
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    invoke-direct {p0}, LY5/c;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, LY5/c;->d()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
