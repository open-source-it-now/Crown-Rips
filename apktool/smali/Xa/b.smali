.class public abstract LXa/b;
.super Ljava/lang/Object;


# direct methods
.method public static a(Lqa/a;Lfa/C;)Lia/b;
    .locals 10

    .line 1
    instance-of v0, p0, Lrb/a;

    if-eqz v0, :cond_0

    check-cast p0, Lrb/a;

    invoke-virtual {p0}, Lrb/a;->c()I

    move-result v0

    invoke-static {v0}, LXa/e;->E(I)Lja/a;

    move-result-object v0

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-virtual {p0}, Lrb/a;->b()[B

    move-result-object p0

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_0
    instance-of v0, p0, LVa/b;

    if-eqz v0, :cond_1

    check-cast p0, LVa/b;

    new-instance p1, Lja/a;

    sget-object v0, LBa/g;->r:Lfa/t;

    new-instance v1, LBa/h;

    invoke-virtual {p0}, LVa/a;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LXa/e;->R(Ljava/lang/String;)Lja/a;

    move-result-object v2

    invoke-direct {v1, v2}, LBa/h;-><init>(Lja/a;)V

    invoke-direct {p1, v0, v1}, Lja/a;-><init>(Lfa/t;Lfa/e;)V

    new-instance v0, Lia/b;

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LVa/b;->c()[B

    move-result-object p0

    invoke-direct {v1, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v0, p1, v1}, Lia/b;-><init>(Lja/a;Lfa/e;)V

    return-object v0

    :cond_1
    instance-of v0, p0, LNa/a;

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    check-cast p0, LNa/a;

    new-instance p1, Lja/a;

    sget-object v0, LBa/g;->v:Lfa/t;

    invoke-direct {p1, v0}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LNa/a;->b()[S

    move-result-object p0

    array-length v0, p0

    mul-int/2addr v0, v1

    new-array v0, v0, [B

    :goto_0
    array-length v1, p0

    if-eq v2, v1, :cond_2

    aget-short v1, p0, v2

    mul-int/lit8 v3, v2, 0x2

    invoke-static {v1, v0, v3}, Lub/g;->l(S[BI)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    new-instance p0, Lia/b;

    new-instance v1, Lfa/n0;

    invoke-direct {v1, v0}, Lfa/n0;-><init>([B)V

    invoke-direct {p0, p1, v1}, Lia/b;-><init>(Lja/a;Lfa/e;)V

    return-object p0

    :cond_3
    instance-of v0, p0, LJa/k;

    const/4 v3, 0x1

    if-eqz v0, :cond_4

    check-cast p0, LJa/k;

    invoke-static {}, LJa/a;->f()LJa/a;

    move-result-object v0

    invoke-virtual {v0, v3}, LJa/a;->i(I)LJa/a;

    move-result-object v0

    invoke-virtual {v0, p0}, LJa/a;->c(Lub/c;)LJa/a;

    move-result-object v0

    invoke-virtual {v0}, LJa/a;->b()[B

    move-result-object v0

    invoke-static {}, LJa/a;->f()LJa/a;

    move-result-object v1

    invoke-virtual {v1, v3}, LJa/a;->i(I)LJa/a;

    move-result-object v1

    invoke-virtual {p0}, LJa/k;->m()LJa/l;

    move-result-object p0

    invoke-virtual {v1, p0}, LJa/a;->c(Lub/c;)LJa/a;

    move-result-object p0

    invoke-virtual {p0}, LJa/a;->b()[B

    move-result-object p0

    new-instance v1, Lja/a;

    sget-object v2, Lia/a;->R0:Lfa/t;

    invoke-direct {v1, v2}, Lja/a;-><init>(Lfa/t;)V

    new-instance v2, Lia/b;

    new-instance v3, Lfa/n0;

    invoke-direct {v3, v0}, Lfa/n0;-><init>([B)V

    invoke-direct {v2, v1, v3, p1, p0}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;[B)V

    return-object v2

    :cond_4
    instance-of v0, p0, LJa/c;

    if-eqz v0, :cond_5

    check-cast p0, LJa/c;

    invoke-static {}, LJa/a;->f()LJa/a;

    move-result-object v0

    invoke-virtual {p0}, LJa/c;->f()I

    move-result v1

    invoke-virtual {v0, v1}, LJa/a;->i(I)LJa/a;

    move-result-object v0

    invoke-virtual {v0, p0}, LJa/a;->c(Lub/c;)LJa/a;

    move-result-object v0

    invoke-virtual {v0}, LJa/a;->b()[B

    move-result-object v0

    invoke-static {}, LJa/a;->f()LJa/a;

    move-result-object v1

    invoke-virtual {p0}, LJa/c;->f()I

    move-result v2

    invoke-virtual {v1, v2}, LJa/a;->i(I)LJa/a;

    move-result-object v1

    invoke-virtual {p0}, LJa/c;->g()LJa/d;

    move-result-object p0

    invoke-virtual {p0}, LJa/d;->d()LJa/l;

    move-result-object p0

    invoke-virtual {v1, p0}, LJa/a;->c(Lub/c;)LJa/a;

    move-result-object p0

    invoke-virtual {p0}, LJa/a;->b()[B

    move-result-object p0

    new-instance v1, Lja/a;

    sget-object v2, Lia/a;->R0:Lfa/t;

    invoke-direct {v1, v2}, Lja/a;-><init>(Lfa/t;)V

    new-instance v2, Lia/b;

    new-instance v3, Lfa/n0;

    invoke-direct {v3, v0}, Lfa/n0;-><init>([B)V

    invoke-direct {v2, v1, v3, p1, p0}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;[B)V

    return-object v2

    :cond_5
    instance-of v0, p0, LWa/f;

    if-eqz v0, :cond_6

    check-cast p0, LWa/f;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LWa/d;->b()LWa/e;

    move-result-object v1

    invoke-static {v1}, LXa/e;->T(LWa/e;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-virtual {p0}, LWa/f;->getEncoded()[B

    move-result-object v3

    invoke-direct {v2, v3}, Lfa/n0;-><init>([B)V

    invoke-virtual {p0}, LWa/f;->c()[B

    move-result-object p0

    invoke-direct {v1, v0, v2, p1, p0}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;[B)V

    return-object v1

    :cond_6
    instance-of v0, p0, LTa/f;

    if-eqz v0, :cond_7

    check-cast p0, LTa/f;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LTa/d;->b()LTa/e;

    move-result-object v1

    invoke-static {v1}, LXa/e;->L(LTa/e;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    new-instance v1, Lia/b;

    invoke-virtual {p0}, LTa/f;->getEncoded()[B

    move-result-object p0

    invoke-direct {v1, v0, p0, p1}, Lia/b;-><init>(Lja/a;[BLfa/C;)V

    return-object v1

    :cond_7
    instance-of v0, p0, LQa/c;

    if-eqz v0, :cond_8

    check-cast p0, LQa/c;

    invoke-virtual {p0}, LQa/c;->getEncoded()[B

    move-result-object v0

    new-instance v1, Lja/a;

    invoke-virtual {p0}, LQa/a;->b()LQa/b;

    move-result-object p0

    invoke-static {p0}, LXa/e;->C(LQa/b;)Lfa/t;

    move-result-object p0

    invoke-direct {v1, p0}, Lja/a;-><init>(Lfa/t;)V

    new-instance p0, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, v0}, Lfa/n0;-><init>([B)V

    invoke-direct {p0, v1, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_8
    instance-of v0, p0, LEa/g;

    if-eqz v0, :cond_9

    check-cast p0, LEa/g;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LEa/e;->b()LEa/f;

    move-result-object v1

    invoke-static {v1}, LXa/e;->q(LEa/f;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    new-instance v9, LBa/b;

    invoke-virtual {p0}, LEa/g;->h()[B

    move-result-object v1

    invoke-direct {v9, v1}, LBa/b;-><init>([B)V

    new-instance v2, LBa/a;

    invoke-virtual {p0}, LEa/g;->e()[B

    move-result-object v4

    invoke-virtual {p0}, LEa/g;->d()[B

    move-result-object v5

    invoke-virtual {p0}, LEa/g;->f()[B

    move-result-object v6

    invoke-virtual {p0}, LEa/g;->c()[B

    move-result-object v7

    invoke-virtual {p0}, LEa/g;->g()[B

    move-result-object v8

    const/4 v3, 0x0

    invoke-direct/range {v2 .. v9}, LBa/a;-><init>(I[B[B[B[B[BLBa/b;)V

    new-instance p0, Lia/b;

    invoke-direct {p0, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_9
    instance-of v0, p0, LYa/y;

    if-eqz v0, :cond_a

    check-cast p0, LYa/y;

    new-instance v0, Lja/a;

    sget-object v1, LBa/g;->w:Lfa/t;

    new-instance v2, LBa/k;

    invoke-virtual {p0}, LYa/y;->c()LYa/x;

    move-result-object v3

    invoke-virtual {v3}, LYa/x;->b()I

    move-result v3

    invoke-virtual {p0}, LYa/p;->b()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LXa/e;->V(Ljava/lang/String;)Lja/a;

    move-result-object v4

    invoke-direct {v2, v3, v4}, LBa/k;-><init>(ILja/a;)V

    invoke-direct {v0, v1, v2}, Lja/a;-><init>(Lfa/t;Lfa/e;)V

    new-instance v1, Lia/b;

    invoke-static {p0}, LXa/b;->c(LYa/y;)LBa/o;

    move-result-object p0

    invoke-direct {v1, v0, p0, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_a
    instance-of v0, p0, LYa/s;

    if-eqz v0, :cond_b

    check-cast p0, LYa/s;

    new-instance v0, Lja/a;

    sget-object v1, LBa/g;->F:Lfa/t;

    new-instance v2, LBa/l;

    invoke-virtual {p0}, LYa/s;->c()LYa/r;

    move-result-object v3

    invoke-virtual {v3}, LYa/r;->a()I

    move-result v3

    invoke-virtual {p0}, LYa/s;->c()LYa/r;

    move-result-object v4

    invoke-virtual {v4}, LYa/r;->b()I

    move-result v4

    invoke-virtual {p0}, LYa/q;->b()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LXa/e;->V(Ljava/lang/String;)Lja/a;

    move-result-object v5

    invoke-direct {v2, v3, v4, v5}, LBa/l;-><init>(IILja/a;)V

    invoke-direct {v0, v1, v2}, Lja/a;-><init>(Lfa/t;Lfa/e;)V

    new-instance v1, Lia/b;

    invoke-static {p0}, LXa/b;->d(LYa/s;)LBa/m;

    move-result-object p0

    invoke-direct {v1, v0, p0, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_b
    instance-of v0, p0, Lqb/b;

    if-eqz v0, :cond_c

    check-cast p0, Lqb/b;

    new-instance v0, LBa/e;

    invoke-virtual {p0}, Lqb/b;->f()I

    move-result v1

    invoke-virtual {p0}, Lqb/b;->e()I

    move-result v2

    invoke-virtual {p0}, Lqb/b;->c()Lsb/b;

    move-result-object v3

    invoke-virtual {p0}, Lqb/b;->d()Lsb/i;

    move-result-object v4

    invoke-virtual {p0}, Lqb/b;->g()Lsb/h;

    move-result-object v5

    invoke-virtual {p0}, Lqb/a;->b()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LXa/e;->i(Ljava/lang/String;)Lja/a;

    move-result-object v6

    invoke-direct/range {v0 .. v6}, LBa/e;-><init>(IILsb/b;Lsb/i;Lsb/h;Lja/a;)V

    new-instance p0, Lja/a;

    sget-object p1, LBa/g;->n:Lfa/t;

    invoke-direct {p0, p1}, Lja/a;-><init>(Lfa/t;)V

    new-instance p1, Lia/b;

    invoke-direct {p1, p0, v0}, Lia/b;-><init>(Lja/a;Lfa/e;)V

    return-object p1

    :cond_c
    instance-of v0, p0, LHa/e;

    if-eqz v0, :cond_d

    check-cast p0, LHa/e;

    invoke-virtual {p0}, LHa/e;->getEncoded()[B

    move-result-object v0

    new-instance v1, Lja/a;

    invoke-virtual {p0}, LHa/b;->b()LHa/d;

    move-result-object p0

    invoke-static {p0}, LXa/e;->g(LHa/d;)Lfa/t;

    move-result-object p0

    invoke-direct {v1, p0}, Lja/a;-><init>(Lfa/t;)V

    new-instance p0, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, v0}, Lfa/n0;-><init>([B)V

    invoke-direct {p0, v1, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_d
    instance-of v0, p0, LSa/e;

    if-eqz v0, :cond_e

    check-cast p0, LSa/e;

    invoke-virtual {p0}, LSa/e;->getEncoded()[B

    move-result-object v0

    new-instance v1, Lja/a;

    invoke-virtual {p0}, LSa/c;->b()LSa/d;

    move-result-object p0

    invoke-static {p0}, LXa/e;->J(LSa/d;)Lfa/t;

    move-result-object p0

    invoke-direct {v1, p0}, Lja/a;-><init>(Lfa/t;)V

    new-instance p0, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, v0}, Lfa/n0;-><init>([B)V

    invoke-direct {p0, v1, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_e
    instance-of v0, p0, LOa/c;

    if-eqz v0, :cond_f

    check-cast p0, LOa/c;

    invoke-virtual {p0}, LOa/c;->getEncoded()[B

    move-result-object v0

    new-instance v1, Lja/a;

    invoke-virtual {p0}, LOa/a;->b()LOa/b;

    move-result-object p0

    invoke-static {p0}, LXa/e;->w(LOa/b;)Lfa/t;

    move-result-object p0

    invoke-direct {v1, p0}, Lja/a;-><init>(Lfa/t;)V

    new-instance p0, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, v0}, Lfa/n0;-><init>([B)V

    invoke-direct {p0, v1, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_f
    instance-of v0, p0, LGa/c;

    if-eqz v0, :cond_10

    check-cast p0, LGa/c;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LGa/a;->b()LGa/b;

    move-result-object v1

    invoke-static {v1}, LXa/e;->e(LGa/b;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    new-instance v7, LBa/d;

    invoke-virtual {p0}, LGa/c;->d()[B

    move-result-object v1

    invoke-direct {v7, v1}, LBa/d;-><init>([B)V

    new-instance v2, LBa/c;

    invoke-virtual {p0}, LGa/c;->f()[B

    move-result-object v4

    invoke-virtual {p0}, LGa/c;->c()[B

    move-result-object v5

    invoke-virtual {p0}, LGa/c;->e()[B

    move-result-object v6

    const/4 v3, 0x0

    invoke-direct/range {v2 .. v7}, LBa/c;-><init>(I[B[B[BLBa/d;)V

    new-instance p0, Lia/b;

    invoke-direct {p0, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_10
    instance-of v0, p0, LMa/f;

    if-eqz v0, :cond_13

    check-cast p0, LMa/f;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LMa/d;->b()LMa/e;

    move-result-object v4

    invoke-static {v4}, LXa/e;->u(LMa/e;)Lfa/t;

    move-result-object v4

    invoke-direct {v0, v4}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LMa/f;->c()I

    move-result v4

    if-ne v4, v3, :cond_11

    new-instance v1, Lia/b;

    new-instance v3, Lfa/u0;

    new-instance v4, Lfa/n0;

    invoke-virtual {p0}, LMa/f;->f()[B

    move-result-object p0

    invoke-direct {v4, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v3, v2, v2, v4}, Lfa/u0;-><init>(ZILfa/e;)V

    invoke-direct {v1, v0, v3, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_11
    invoke-virtual {p0}, LMa/f;->c()I

    move-result v2

    if-ne v2, v1, :cond_12

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-virtual {p0}, LMa/f;->getEncoded()[B

    move-result-object p0

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_12
    new-instance v1, Lia/b;

    invoke-virtual {p0}, LMa/f;->f()[B

    move-result-object v2

    invoke-virtual {p0}, LMa/f;->getEncoded()[B

    move-result-object p0

    invoke-static {v2, p0}, LXa/b;->b([B[B)Lfa/B;

    move-result-object p0

    invoke-direct {v1, v0, p0, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_13
    instance-of v0, p0, LPa/c;

    if-eqz v0, :cond_14

    check-cast p0, LPa/c;

    new-instance v0, Lfa/f;

    invoke-direct {v0}, Lfa/f;-><init>()V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/c;->c()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/c;->e()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/c;->f()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/c;->d()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lja/a;

    invoke-virtual {p0}, LPa/a;->b()LPa/b;

    move-result-object p0

    invoke-static {p0}, LXa/e;->y(LPa/b;)Lfa/t;

    move-result-object p0

    invoke-direct {v1, p0}, Lja/a;-><init>(Lfa/t;)V

    new-instance p0, Lia/b;

    new-instance v2, Lfa/r0;

    invoke-direct {v2, v0}, Lfa/r0;-><init>(Lfa/f;)V

    invoke-direct {p0, v1, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_14
    instance-of v0, p0, LPa/g;

    if-eqz v0, :cond_15

    check-cast p0, LPa/g;

    new-instance v0, Lfa/f;

    invoke-direct {v0}, Lfa/f;-><init>()V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/g;->c()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/g;->d()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/g;->f()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/g;->g()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lfa/n0;

    invoke-virtual {p0}, LPa/g;->e()[B

    move-result-object v2

    invoke-direct {v1, v2}, Lfa/n0;-><init>([B)V

    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    new-instance v1, Lja/a;

    invoke-virtual {p0}, LPa/e;->b()LPa/f;

    move-result-object p0

    invoke-static {p0}, LXa/e;->P(LPa/f;)Lfa/t;

    move-result-object p0

    invoke-direct {v1, p0}, Lja/a;-><init>(Lfa/t;)V

    new-instance p0, Lia/b;

    new-instance v2, Lfa/r0;

    invoke-direct {v2, v0}, Lfa/r0;-><init>(Lfa/f;)V

    invoke-direct {p0, v1, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object p0

    :cond_15
    instance-of v0, p0, LLa/d;

    if-eqz v0, :cond_18

    check-cast p0, LLa/d;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LLa/b;->b()LLa/c;

    move-result-object v4

    invoke-static {v4}, LXa/e;->s(LLa/c;)Lfa/t;

    move-result-object v4

    invoke-direct {v0, v4}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LLa/d;->c()I

    move-result v4

    if-ne v4, v3, :cond_16

    new-instance v1, Lia/b;

    new-instance v3, Lfa/u0;

    new-instance v4, Lfa/n0;

    invoke-virtual {p0}, LLa/d;->d()[B

    move-result-object p0

    invoke-direct {v4, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v3, v2, v2, v4}, Lfa/u0;-><init>(ZILfa/e;)V

    invoke-direct {v1, v0, v3, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_16
    invoke-virtual {p0}, LLa/d;->c()I

    move-result v2

    if-ne v2, v1, :cond_17

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-virtual {p0}, LLa/d;->getEncoded()[B

    move-result-object p0

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_17
    new-instance v1, Lia/b;

    invoke-virtual {p0}, LLa/d;->d()[B

    move-result-object v2

    invoke-virtual {p0}, LLa/d;->getEncoded()[B

    move-result-object p0

    invoke-static {v2, p0}, LXa/b;->b([B[B)Lfa/B;

    move-result-object p0

    invoke-direct {v1, v0, p0, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_18
    instance-of v0, p0, LFa/d;

    if-eqz v0, :cond_19

    check-cast p0, LFa/d;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LFa/b;->b()LFa/c;

    move-result-object v1

    invoke-static {v1}, LXa/e;->c(LFa/c;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LFa/d;->c()LFa/e;

    move-result-object v1

    new-instance v2, Lia/b;

    new-instance v3, Lfa/n0;

    invoke-virtual {p0}, LFa/d;->getEncoded()[B

    move-result-object p0

    invoke-direct {v3, p0}, Lfa/n0;-><init>([B)V

    invoke-virtual {v1}, LFa/e;->getEncoded()[B

    move-result-object p0

    invoke-direct {v2, v0, v3, p1, p0}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;[B)V

    return-object v2

    :cond_19
    instance-of v0, p0, LDa/d;

    if-eqz v0, :cond_1a

    check-cast p0, LDa/d;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LDa/b;->b()LDa/c;

    move-result-object v1

    invoke-static {v1}, LXa/e;->a(LDa/c;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LDa/d;->getEncoded()[B

    move-result-object p0

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_1a
    instance-of v0, p0, LIa/e;

    if-eqz v0, :cond_1b

    check-cast p0, LIa/e;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LIa/c;->b()LIa/d;

    move-result-object v1

    invoke-static {v1}, LXa/e;->l(LIa/d;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LIa/e;->getEncoded()[B

    move-result-object p0

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_1b
    instance-of v0, p0, LRa/g;

    if-eqz v0, :cond_1c

    check-cast p0, LRa/g;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LRa/e;->b()LRa/f;

    move-result-object v1

    invoke-static {v1}, LXa/e;->G(LRa/f;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LRa/g;->getEncoded()[B

    move-result-object p0

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_1c
    instance-of v0, p0, LKa/c;

    if-eqz v0, :cond_1d

    check-cast p0, LKa/c;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LKa/a;->b()LKa/b;

    move-result-object v1

    invoke-static {v1}, LXa/e;->o(LKa/b;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LKa/c;->getEncoded()[B

    move-result-object p0

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_1d
    instance-of v0, p0, LUa/b;

    if-eqz v0, :cond_1e

    check-cast p0, LUa/b;

    new-instance v0, Lja/a;

    invoke-virtual {p0}, LUa/b;->b()LUa/a;

    move-result-object v1

    invoke-static {v1}, LXa/e;->N(LUa/a;)Lfa/t;

    move-result-object v1

    invoke-direct {v0, v1}, Lja/a;-><init>(Lfa/t;)V

    invoke-virtual {p0}, LUa/b;->getEncoded()[B

    move-result-object p0

    new-instance v1, Lia/b;

    new-instance v2, Lfa/n0;

    invoke-direct {v2, p0}, Lfa/n0;-><init>([B)V

    invoke-direct {v1, v0, v2, p1}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    return-object v1

    :cond_1e
    new-instance p0, Ljava/io/IOException;

    const-string p1, "key parameters not recognized"

    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static b([B[B)Lfa/B;
    .locals 2

    .line 1
    new-instance v0, Lfa/f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lfa/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lfa/n0;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lfa/n0;-><init>([B)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lfa/f;->a(Lfa/e;)V

    .line 13
    .line 14
    .line 15
    new-instance p0, Lfa/n0;

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lfa/n0;-><init>([B)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lfa/f;->a(Lfa/e;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, Lfa/r0;

    .line 24
    .line 25
    invoke-direct {p0, v0}, Lfa/r0;-><init>(Lfa/f;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method private static c(LYa/y;)LBa/o;
    .locals 14

    .line 1
    invoke-virtual {p0}, LYa/y;->getEncoded()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LYa/y;->c()LYa/x;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, LYa/x;->h()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, LYa/y;->c()LYa/x;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, LYa/x;->b()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x4

    .line 23
    invoke-static {v0, v2, v3}, LYa/A;->a([BII)J

    .line 24
    .line 25
    .line 26
    move-result-wide v4

    .line 27
    long-to-int v7, v4

    .line 28
    int-to-long v4, v7

    .line 29
    invoke-static {p0, v4, v5}, LYa/A;->l(IJ)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-static {v0, v3, v1}, LYa/A;->g([BII)[B

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    add-int/2addr v3, v1

    .line 40
    invoke-static {v0, v3, v1}, LYa/A;->g([BII)[B

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    add-int/2addr v3, v1

    .line 45
    invoke-static {v0, v3, v1}, LYa/A;->g([BII)[B

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    add-int/2addr v3, v1

    .line 50
    invoke-static {v0, v3, v1}, LYa/A;->g([BII)[B

    .line 51
    .line 52
    .line 53
    move-result-object v11

    .line 54
    add-int/2addr v3, v1

    .line 55
    array-length v1, v0

    .line 56
    sub-int/2addr v1, v3

    .line 57
    invoke-static {v0, v3, v1}, LYa/A;->g([BII)[B

    .line 58
    .line 59
    .line 60
    move-result-object v12

    .line 61
    :try_start_0
    const-class v0, LYa/a;

    .line 62
    .line 63
    invoke-static {v12, v0}, LYa/A;->f([BLjava/lang/Class;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, LYa/a;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    invoke-virtual {v0}, LYa/a;->c()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const/4 v2, 0x1

    .line 74
    shl-int p0, v2, p0

    .line 75
    .line 76
    sub-int/2addr p0, v2

    .line 77
    new-instance v6, LBa/o;

    .line 78
    .line 79
    if-eq v1, p0, :cond_0

    .line 80
    .line 81
    invoke-virtual {v0}, LYa/a;->c()I

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    invoke-direct/range {v6 .. v13}, LBa/o;-><init>(I[B[B[B[B[BI)V

    .line 86
    .line 87
    .line 88
    return-object v6

    .line 89
    :cond_0
    invoke-direct/range {v6 .. v12}, LBa/o;-><init>(I[B[B[B[B[B)V

    .line 90
    .line 91
    .line 92
    return-object v6

    .line 93
    :catch_0
    move-exception v0

    .line 94
    move-object p0, v0

    .line 95
    new-instance v0, Ljava/io/IOException;

    .line 96
    .line 97
    new-instance v1, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v2, "cannot parse BDS: "

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v0

    .line 122
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 123
    .line 124
    const-string v0, "index out of bounds"

    .line 125
    .line 126
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p0
.end method

.method private static d(LYa/s;)LBa/m;
    .locals 14

    .line 1
    invoke-virtual {p0}, LYa/s;->getEncoded()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LYa/s;->c()LYa/r;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, LYa/r;->f()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, LYa/s;->c()LYa/r;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, LYa/r;->a()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    add-int/lit8 v2, p0, 0x7

    .line 22
    .line 23
    div-int/lit8 v2, v2, 0x8

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static {v0, v3, v2}, LYa/A;->a([BII)J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    long-to-int v3, v3

    .line 31
    int-to-long v5, v3

    .line 32
    invoke-static {p0, v5, v6}, LYa/A;->l(IJ)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    invoke-static {v0, v2, v1}, LYa/A;->g([BII)[B

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    add-int/2addr v2, v1

    .line 43
    invoke-static {v0, v2, v1}, LYa/A;->g([BII)[B

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    add-int/2addr v2, v1

    .line 48
    invoke-static {v0, v2, v1}, LYa/A;->g([BII)[B

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    add-int/2addr v2, v1

    .line 53
    invoke-static {v0, v2, v1}, LYa/A;->g([BII)[B

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    add-int/2addr v2, v1

    .line 58
    array-length v1, v0

    .line 59
    sub-int/2addr v1, v2

    .line 60
    invoke-static {v0, v2, v1}, LYa/A;->g([BII)[B

    .line 61
    .line 62
    .line 63
    move-result-object v11

    .line 64
    :try_start_0
    const-class v0, LYa/b;

    .line 65
    .line 66
    invoke-static {v11, v0}, LYa/A;->f([BLjava/lang/Class;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, LYa/b;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    invoke-virtual {v0}, LYa/b;->b()J

    .line 73
    .line 74
    .line 75
    move-result-wide v1

    .line 76
    const-wide/16 v3, 0x1

    .line 77
    .line 78
    shl-long v12, v3, p0

    .line 79
    .line 80
    sub-long/2addr v12, v3

    .line 81
    cmp-long p0, v1, v12

    .line 82
    .line 83
    new-instance v4, LBa/m;

    .line 84
    .line 85
    if-eqz p0, :cond_0

    .line 86
    .line 87
    invoke-virtual {v0}, LYa/b;->b()J

    .line 88
    .line 89
    .line 90
    move-result-wide v12

    .line 91
    invoke-direct/range {v4 .. v13}, LBa/m;-><init>(J[B[B[B[B[BJ)V

    .line 92
    .line 93
    .line 94
    return-object v4

    .line 95
    :cond_0
    invoke-direct/range {v4 .. v11}, LBa/m;-><init>(J[B[B[B[B[B)V

    .line 96
    .line 97
    .line 98
    return-object v4

    .line 99
    :catch_0
    move-exception v0

    .line 100
    move-object p0, v0

    .line 101
    new-instance v0, Ljava/io/IOException;

    .line 102
    .line 103
    new-instance v1, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v2, "cannot parse BDSStateMap: "

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw v0

    .line 128
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 129
    .line 130
    const-string v0, "index out of bounds"

    .line 131
    .line 132
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw p0
.end method
