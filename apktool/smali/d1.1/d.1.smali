.class public abstract Ld1/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method private static a(Le1/c;FLS0/k;Ld1/N;)Ljava/util/List;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p2, p1, p3, v0}, Ld1/u;->a(Le1/c;LS0/k;FLd1/N;Z)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method private static b(Le1/c;LS0/k;Ld1/N;)Ljava/util/List;
    .locals 2

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, p1, v0, p2, v1}, Ld1/u;->a(Le1/c;LS0/k;FLd1/N;Z)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method static c(Le1/c;LS0/k;)LZ0/a;
    .locals 2

    .line 1
    new-instance v0, LZ0/a;

    .line 2
    .line 3
    sget-object v1, Ld1/g;->a:Ld1/g;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, Ld1/d;->b(Le1/c;LS0/k;Ld1/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LZ0/a;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method static d(Le1/c;LS0/k;)LZ0/j;
    .locals 3

    .line 1
    new-instance v0, LZ0/j;

    .line 2
    .line 3
    invoke-static {}, Lf1/p;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, Ld1/i;->a:Ld1/i;

    .line 8
    .line 9
    invoke-static {p0, v1, p1, v2}, Ld1/d;->a(Le1/c;FLS0/k;Ld1/N;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, LZ0/j;-><init>(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static e(Le1/c;LS0/k;)LZ0/b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0}, Ld1/d;->f(Le1/c;LS0/k;Z)LZ0/b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static f(Le1/c;LS0/k;Z)LZ0/b;
    .locals 2

    .line 1
    new-instance v0, LZ0/b;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lf1/p;->e()F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/high16 p2, 0x3f800000    # 1.0f

    .line 11
    .line 12
    :goto_0
    sget-object v1, Ld1/l;->a:Ld1/l;

    .line 13
    .line 14
    invoke-static {p0, p2, p1, v1}, Ld1/d;->a(Le1/c;FLS0/k;Ld1/N;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, LZ0/b;-><init>(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method static g(Le1/c;LS0/k;I)LZ0/c;
    .locals 2

    .line 1
    new-instance v0, LZ0/c;

    .line 2
    .line 3
    new-instance v1, Ld1/o;

    .line 4
    .line 5
    invoke-direct {v1, p2}, Ld1/o;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1, v1}, Ld1/d;->b(Le1/c;LS0/k;Ld1/N;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, LZ0/c;-><init>(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method static h(Le1/c;LS0/k;)LZ0/d;
    .locals 2

    .line 1
    new-instance v0, LZ0/d;

    .line 2
    .line 3
    sget-object v1, Ld1/r;->a:Ld1/r;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, Ld1/d;->b(Le1/c;LS0/k;Ld1/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LZ0/d;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method static i(Le1/c;LS0/k;)LZ0/f;
    .locals 4

    .line 1
    new-instance v0, LZ0/f;

    .line 2
    .line 3
    invoke-static {}, Lf1/p;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, Ld1/B;->a:Ld1/B;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-static {p0, p1, v1, v2, v3}, Ld1/u;->a(Le1/c;LS0/k;FLd1/N;Z)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LZ0/f;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method static j(Le1/c;LS0/k;)LZ0/g;
    .locals 2

    .line 1
    new-instance v0, LZ0/g;

    .line 2
    .line 3
    sget-object v1, Ld1/G;->a:Ld1/G;

    .line 4
    .line 5
    invoke-static {p0, p1, v1}, Ld1/d;->b(Le1/c;LS0/k;Ld1/N;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, LZ0/g;-><init>(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method static k(Le1/c;LS0/k;)LZ0/h;
    .locals 3

    .line 1
    new-instance v0, LZ0/h;

    .line 2
    .line 3
    invoke-static {}, Lf1/p;->e()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    sget-object v2, Ld1/H;->a:Ld1/H;

    .line 8
    .line 9
    invoke-static {p0, v1, p1, v2}, Ld1/d;->a(Le1/c;FLS0/k;Ld1/N;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, LZ0/h;-><init>(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
