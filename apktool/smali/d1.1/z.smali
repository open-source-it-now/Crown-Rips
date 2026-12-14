.class abstract Ld1/z;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method static a(Le1/c;LS0/k;)LV0/i;
    .locals 7

    .line 1
    invoke-virtual {p0}, Le1/c;->i()Le1/c$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Le1/c$b;->c:Le1/c$b;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    :goto_0
    move v5, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    invoke-static {}, Lf1/p;->e()F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    sget-object v4, Ld1/A;->a:Ld1/A;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p1

    .line 23
    invoke-static/range {v1 .. v6}, Ld1/t;->c(Le1/c;LS0/k;FLd1/N;ZZ)Lg1/a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance p1, LV0/i;

    .line 28
    .line 29
    invoke-direct {p1, v2, p0}, LV0/i;-><init>(LS0/k;Lg1/a;)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method
