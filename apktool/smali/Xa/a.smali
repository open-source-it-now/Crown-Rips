.class public abstract LXa/a;
.super Ljava/lang/Object;


# direct methods
.method private static a([B)[S
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    div-int/lit8 v0, v0, 0x2

    .line 3
    .line 4
    new-array v1, v0, [S

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-eq v2, v0, :cond_0

    .line 8
    .line 9
    mul-int/lit8 v3, v2, 0x2

    .line 10
    .line 11
    invoke-static {p0, v3}, Lub/g;->g([BI)S

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    aput-short v3, v1, v2

    .line 16
    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v1
.end method

.method public static b(Lia/b;)Lqa/a;
    .locals 21

    if-eqz p0, :cond_30

    .line 1
    invoke-virtual/range {p0 .. p0}, Lia/b;->m()Lja/a;

    move-result-object v0

    invoke-virtual {v0}, Lja/a;->i()Lfa/t;

    move-result-object v1

    sget-object v2, LBa/g;->W:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    new-instance v2, Lrb/a;

    invoke-static {v0}, LXa/e;->F(Lja/a;)I

    move-result v0

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v1

    invoke-direct {v2, v0, v1}, Lrb/a;-><init>(I[B)V

    return-object v2

    :cond_0
    sget-object v2, LBa/g;->r:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v1, LVa/b;

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v2

    invoke-static {v2}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v2

    invoke-virtual {v2}, Lfa/u;->z()[B

    move-result-object v2

    invoke-virtual {v0}, Lja/a;->l()Lfa/e;

    move-result-object v0

    invoke-static {v0}, LBa/h;->i(Ljava/lang/Object;)LBa/h;

    move-result-object v0

    invoke-static {v0}, LXa/e;->S(LBa/h;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v0}, LVa/b;-><init>([BLjava/lang/String;)V

    return-object v1

    :cond_1
    sget-object v2, LBa/g;->v:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-eqz v2, :cond_2

    new-instance v0, LNa/a;

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v1

    invoke-static {v1}, LXa/a;->a([B)[S

    move-result-object v1

    invoke-direct {v0, v1}, LNa/a;-><init>([S)V

    return-object v0

    :cond_2
    sget-object v2, Lia/a;->R0:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    const/16 v3, 0x40

    const/4 v4, 0x4

    if-eqz v2, :cond_4

    invoke-virtual/range {p0 .. p0}, Lia/b;->l()Lfa/u;

    move-result-object v0

    invoke-static {v0, v3}, LXa/a;->c(Lfa/u;I)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lfa/b;->A()[B

    move-result-object v1

    array-length v2, v0

    invoke-static {v0, v4, v2}, Lub/a;->m([BII)[B

    move-result-object v0

    invoke-static {v0, v1}, LJa/c;->d([B[B)LJa/c;

    move-result-object v0

    return-object v0

    :cond_3
    array-length v1, v0

    invoke-static {v0, v4, v1}, Lub/a;->m([BII)[B

    move-result-object v0

    invoke-static {v0}, LJa/c;->c(Ljava/lang/Object;)LJa/c;

    move-result-object v0

    return-object v0

    :cond_4
    sget-object v2, Lga/a;->a0:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-nez v2, :cond_2e

    sget-object v2, Lga/a;->L0:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto/16 :goto_7

    :cond_5
    sget-object v2, LXa/e;->Q:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-static {v1}, LXa/e;->M(Lfa/t;)LTa/e;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lia/b;->l()Lfa/u;

    move-result-object v1

    invoke-virtual {v0}, LTa/e;->a()I

    move-result v2

    mul-int/2addr v2, v4

    invoke-static {v1, v2}, LXa/a;->c(Lfa/u;I)Lfa/u;

    move-result-object v1

    new-instance v2, LTa/f;

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v1

    invoke-direct {v2, v0, v1}, LTa/f;-><init>(LTa/e;[B)V

    return-object v2

    :cond_6
    sget-object v2, Lga/a;->o1:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->D(Lfa/t;)LQa/b;

    move-result-object v1

    new-instance v2, LQa/c;

    invoke-direct {v2, v1, v0}, LQa/c;-><init>(LQa/b;[B)V

    return-object v2

    :cond_7
    sget-object v2, Lga/a;->C2:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, LBa/a;->n(Ljava/lang/Object;)LBa/a;

    move-result-object v0

    invoke-static {v1}, LXa/e;->r(Lfa/t;)LEa/f;

    move-result-object v3

    new-instance v2, LEa/g;

    invoke-virtual {v0}, LBa/a;->l()[B

    move-result-object v4

    invoke-virtual {v0}, LBa/a;->k()[B

    move-result-object v5

    invoke-virtual {v0}, LBa/a;->m()[B

    move-result-object v6

    invoke-virtual {v0}, LBa/a;->i()[B

    move-result-object v7

    invoke-virtual {v0}, LBa/a;->q()[B

    move-result-object v8

    invoke-direct/range {v2 .. v8}, LEa/g;-><init>(LEa/f;[B[B[B[B[B)V

    return-object v2

    :cond_8
    sget-object v2, Lga/a;->N2:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->h(Lfa/t;)LHa/d;

    move-result-object v1

    new-instance v2, LHa/e;

    invoke-direct {v2, v1, v0}, LHa/e;-><init>(LHa/d;[B)V

    return-object v2

    :cond_9
    sget-object v2, Lga/a;->U2:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->K(Lfa/t;)LSa/d;

    move-result-object v1

    new-instance v2, LSa/e;

    invoke-direct {v2, v1, v0}, LSa/e;-><init>(LSa/d;[B)V

    return-object v2

    :cond_a
    sget-object v2, Lga/a;->w3:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->x(Lfa/t;)LOa/b;

    move-result-object v1

    new-instance v2, LOa/c;

    invoke-direct {v2, v1, v0}, LOa/c;-><init>(LOa/b;[B)V

    return-object v2

    :cond_b
    sget-object v2, Lha/a;->X0:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    const-string v5, "invalid "

    const-string v6, "inconsistent "

    const/4 v7, 0x0

    const-string v8, " private key"

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-nez v2, :cond_29

    sget-object v2, Lha/a;->Y0:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-nez v2, :cond_29

    sget-object v2, Lha/a;->Z0:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-eqz v2, :cond_c

    goto/16 :goto_6

    :cond_c
    sget-object v2, Lga/a;->L3:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    const/4 v3, 0x3

    const/4 v11, 0x2

    if-eqz v2, :cond_d

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    move-result-object v0

    invoke-static {v1}, LXa/e;->z(Lfa/t;)LPa/b;

    move-result-object v13

    new-instance v12, LPa/c;

    invoke-virtual {v0, v10}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v14

    invoke-virtual {v0, v9}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v15

    invoke-virtual {v0, v11}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v16

    invoke-virtual {v0, v3}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v17

    invoke-direct/range {v12 .. v17}, LPa/c;-><init>(LPa/b;[B[B[B[B)V

    return-object v12

    :cond_d
    sget-object v2, Lga/a;->S3:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    move-result-object v0

    invoke-static {v1}, LXa/e;->Q(Lfa/t;)LPa/f;

    move-result-object v13

    new-instance v12, LPa/g;

    invoke-virtual {v0, v10}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v14

    invoke-virtual {v0, v9}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v15

    invoke-virtual {v0, v11}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v16

    invoke-virtual {v0, v3}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v1

    invoke-virtual {v1}, Lfa/u;->z()[B

    move-result-object v17

    invoke-virtual {v0, v4}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v18

    invoke-direct/range {v12 .. v18}, LPa/g;-><init>(LPa/f;[B[B[B[B[B)V

    return-object v12

    :cond_e
    sget-object v2, LXa/e;->O:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-virtual/range {p0 .. p0}, Lia/b;->l()Lfa/u;

    move-result-object v0

    const/16 v2, 0x20

    invoke-static {v0, v2}, LXa/a;->d(Lfa/u;I)Lfa/y;

    move-result-object v0

    invoke-static {v1}, LXa/e;->t(Lfa/t;)LLa/c;

    move-result-object v1

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v2

    if-eqz v2, :cond_f

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v2

    invoke-static {v1, v2}, LXa/c$i;->b(LLa/c;Lfa/b;)LLa/e;

    move-result-object v7

    :cond_f
    instance-of v2, v0, Lfa/u;

    if-eqz v2, :cond_10

    new-instance v2, LLa/d;

    check-cast v0, Lfa/u;

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-direct {v2, v1, v0, v7}, LLa/d;-><init>(LLa/c;[BLLa/e;)V

    return-object v2

    :cond_10
    instance-of v2, v0, Lfa/B;

    if-eqz v2, :cond_12

    check-cast v0, Lfa/B;

    invoke-virtual {v0, v10}, Lfa/B;->z(I)Lfa/e;

    move-result-object v2

    invoke-static {v2}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v2

    invoke-virtual {v2}, Lfa/u;->z()[B

    move-result-object v2

    invoke-virtual {v0, v9}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    new-instance v3, LLa/d;

    invoke-direct {v3, v1, v2, v7}, LLa/d;-><init>(LLa/c;[BLLa/e;)V

    invoke-virtual {v3}, LLa/d;->getEncoded()[B

    move-result-object v2

    invoke-static {v2, v0}, Lub/a;->k([B[B)Z

    move-result v0

    if-eqz v0, :cond_11

    return-object v3

    :cond_11
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, LLa/c;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, LLa/c;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_13
    sget-object v2, Lga/a;->S1:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-nez v2, :cond_23

    sget-object v2, Lga/a;->T1:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-nez v2, :cond_23

    sget-object v2, Lga/a;->U1:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-eqz v2, :cond_14

    goto/16 :goto_5

    :cond_14
    sget-object v2, Lga/a;->H1:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-nez v2, :cond_22

    sget-object v2, Lga/a;->K1:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-eqz v2, :cond_15

    goto/16 :goto_4

    :cond_15
    sget-object v2, Lga/a;->Z3:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_16

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->b(Lfa/t;)LDa/c;

    move-result-object v1

    invoke-virtual {v1}, LDa/c;->b()I

    move-result v2

    invoke-static {v0, v10, v2}, Lub/a;->m([BII)[B

    move-result-object v2

    invoke-virtual {v1}, LDa/c;->b()I

    move-result v3

    invoke-virtual {v1}, LDa/c;->b()I

    move-result v4

    mul-int/2addr v4, v11

    invoke-static {v0, v3, v4}, Lub/a;->m([BII)[B

    move-result-object v3

    invoke-virtual {v1}, LDa/c;->b()I

    move-result v4

    mul-int/2addr v4, v11

    array-length v5, v0

    invoke-static {v0, v4, v5}, Lub/a;->m([BII)[B

    move-result-object v0

    new-instance v4, LDa/d;

    invoke-direct {v4, v1, v2, v3, v0}, LDa/d;-><init>(LDa/c;[B[B[B)V

    return-object v4

    :cond_16
    sget-object v2, Lga/a;->d4:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->m(Lfa/t;)LIa/d;

    move-result-object v1

    new-instance v2, LIa/e;

    invoke-direct {v2, v1, v0}, LIa/e;-><init>(LIa/d;[B)V

    return-object v2

    :cond_17
    sget-object v2, Lga/a;->p2:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/t;->G(Lfa/t;)Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->H(Lfa/t;)LRa/f;

    move-result-object v1

    new-instance v2, LRa/g;

    invoke-direct {v2, v1, v0}, LRa/g;-><init>(LRa/f;[B)V

    return-object v2

    :cond_18
    sget-object v2, LBa/g;->w:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    const-string v3, "ClassNotFoundException processing BDS state: "

    if-eqz v2, :cond_1b

    invoke-virtual {v0}, Lja/a;->l()Lfa/e;

    move-result-object v0

    invoke-static {v0}, LBa/k;->k(Ljava/lang/Object;)LBa/k;

    move-result-object v0

    invoke-virtual {v0}, LBa/k;->l()Lja/a;

    move-result-object v1

    invoke-virtual {v1}, Lja/a;->i()Lfa/t;

    move-result-object v1

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v2

    invoke-static {v2}, LBa/o;->l(Ljava/lang/Object;)LBa/o;

    move-result-object v2

    :try_start_0
    new-instance v4, LYa/y$b;

    new-instance v5, LYa/x;

    invoke-virtual {v0}, LBa/k;->i()I

    move-result v0

    invoke-static {v1}, LXa/e;->j(Lfa/t;)Lla/j;

    move-result-object v6

    invoke-direct {v5, v0, v6}, LYa/x;-><init>(ILla/j;)V

    invoke-direct {v4, v5}, LYa/y$b;-><init>(LYa/x;)V

    invoke-virtual {v2}, LBa/o;->k()I

    move-result v0

    invoke-virtual {v4, v0}, LYa/y$b;->l(I)LYa/y$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/o;->s()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/y$b;->q([B)LYa/y$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/o;->r()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/y$b;->p([B)LYa/y$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/o;->n()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/y$b;->n([B)LYa/y$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/o;->q()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/y$b;->o([B)LYa/y$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/o;->t()I

    move-result v4

    if-eqz v4, :cond_19

    invoke-virtual {v2}, LBa/o;->m()I

    move-result v4

    invoke-virtual {v0, v4}, LYa/y$b;->m(I)LYa/y$b;

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_19
    :goto_0
    invoke-virtual {v2}, LBa/o;->i()[B

    move-result-object v4

    if-eqz v4, :cond_1a

    invoke-virtual {v2}, LBa/o;->i()[B

    move-result-object v2

    const-class v4, LYa/a;

    invoke-static {v2, v4}, LYa/A;->f([BLjava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LYa/a;

    invoke-virtual {v2, v1}, LYa/a;->h(Lfa/t;)LYa/a;

    move-result-object v1

    invoke-virtual {v0, v1}, LYa/y$b;->k(LYa/a;)LYa/y$b;

    :cond_1a
    invoke-virtual {v0}, LYa/y$b;->j()LYa/y;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :goto_1
    new-instance v1, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1b
    sget-object v2, LBa/g;->F:Lfa/t;

    invoke-virtual {v1, v2}, Lfa/y;->r(Lfa/y;)Z

    move-result v2

    if-eqz v2, :cond_1e

    invoke-virtual {v0}, Lja/a;->l()Lfa/e;

    move-result-object v0

    invoke-static {v0}, LBa/l;->k(Ljava/lang/Object;)LBa/l;

    move-result-object v0

    invoke-virtual {v0}, LBa/l;->m()Lja/a;

    move-result-object v1

    invoke-virtual {v1}, Lja/a;->i()Lfa/t;

    move-result-object v1

    :try_start_1
    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v2

    invoke-static {v2}, LBa/m;->l(Ljava/lang/Object;)LBa/m;

    move-result-object v2

    new-instance v4, LYa/s$b;

    new-instance v5, LYa/r;

    invoke-virtual {v0}, LBa/l;->i()I

    move-result v6

    invoke-virtual {v0}, LBa/l;->l()I

    move-result v0

    invoke-static {v1}, LXa/e;->j(Lfa/t;)Lla/j;

    move-result-object v7

    invoke-direct {v5, v6, v0, v7}, LYa/r;-><init>(IILla/j;)V

    invoke-direct {v4, v5}, LYa/s$b;-><init>(LYa/r;)V

    invoke-virtual {v2}, LBa/m;->k()J

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, LYa/s$b;->m(J)LYa/s$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/m;->s()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/s$b;->r([B)LYa/s$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/m;->r()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/s$b;->q([B)LYa/s$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/m;->n()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/s$b;->o([B)LYa/s$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/m;->q()[B

    move-result-object v4

    invoke-virtual {v0, v4}, LYa/s$b;->p([B)LYa/s$b;

    move-result-object v0

    invoke-virtual {v2}, LBa/m;->t()I

    move-result v4

    if-eqz v4, :cond_1c

    invoke-virtual {v2}, LBa/m;->m()J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, LYa/s$b;->n(J)LYa/s$b;

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_3

    :cond_1c
    :goto_2
    invoke-virtual {v2}, LBa/m;->i()[B

    move-result-object v4

    if-eqz v4, :cond_1d

    invoke-virtual {v2}, LBa/m;->i()[B

    move-result-object v2

    const-class v4, LYa/b;

    invoke-static {v2, v4}, LYa/A;->f([BLjava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LYa/b;

    invoke-virtual {v2, v1}, LYa/b;->f(Lfa/t;)LYa/b;

    move-result-object v1

    invoke-virtual {v0, v1}, LYa/s$b;->l(LYa/b;)LYa/s$b;

    :cond_1d
    invoke-virtual {v0}, LYa/s$b;->k()LYa/s;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    return-object v0

    :goto_3
    new-instance v1, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1e
    sget-object v0, LBa/g;->n:Lfa/t;

    invoke-virtual {v1, v0}, Lfa/y;->r(Lfa/y;)Z

    move-result v0

    if-eqz v0, :cond_1f

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, LBa/e;->m(Ljava/lang/Object;)LBa/e;

    move-result-object v0

    new-instance v1, Lqb/b;

    invoke-virtual {v0}, LBa/e;->q()I

    move-result v2

    invoke-virtual {v0}, LBa/e;->n()I

    move-result v3

    invoke-virtual {v0}, LBa/e;->k()Lsb/b;

    move-result-object v4

    invoke-virtual {v0}, LBa/e;->l()Lsb/i;

    move-result-object v5

    invoke-virtual {v0}, LBa/e;->r()Lsb/h;

    move-result-object v6

    invoke-virtual {v0}, LBa/e;->i()Lja/a;

    move-result-object v0

    invoke-virtual {v0}, Lja/a;->i()Lfa/t;

    move-result-object v0

    invoke-static {v0}, LXa/e;->k(Lfa/t;)Ljava/lang/String;

    move-result-object v7

    invoke-direct/range {v1 .. v7}, Lqb/b;-><init>(IILsb/b;Lsb/i;Lsb/h;Ljava/lang/String;)V

    return-object v1

    :cond_1f
    sget-object v0, Lga/a;->h4:Lfa/t;

    invoke-virtual {v1, v0}, Lfa/t;->G(Lfa/t;)Z

    move-result v0

    if-eqz v0, :cond_20

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->p(Lfa/t;)LKa/b;

    move-result-object v1

    new-instance v2, LKa/c;

    invoke-direct {v2, v1, v0}, LKa/c;-><init>(LKa/b;[B)V

    return-object v2

    :cond_20
    sget-object v0, Lga/a;->u4:Lfa/t;

    invoke-virtual {v1, v0}, Lfa/t;->G(Lfa/t;)Z

    move-result v0

    if-eqz v0, :cond_21

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-static {v1}, LXa/e;->O(Lfa/t;)LUa/a;

    move-result-object v1

    new-instance v2, LUa/b;

    invoke-direct {v2, v1, v0}, LUa/b;-><init>(LUa/a;[B)V

    return-object v2

    :cond_21
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "algorithm identifier in private key not recognised"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_22
    :goto_4
    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v0}, LBa/c;->l(Ljava/lang/Object;)LBa/c;

    move-result-object v0

    invoke-static {v1}, LXa/e;->f(Lfa/t;)LGa/b;

    move-result-object v3

    new-instance v2, LGa/c;

    invoke-virtual {v0}, LBa/c;->n()[B

    move-result-object v4

    invoke-virtual {v0}, LBa/c;->k()[B

    move-result-object v5

    invoke-virtual {v0}, LBa/c;->i()[B

    move-result-object v6

    invoke-virtual {v0}, LBa/c;->m()LBa/d;

    move-result-object v0

    invoke-virtual {v0}, LBa/d;->i()[B

    move-result-object v7

    invoke-direct/range {v2 .. v7}, LGa/c;-><init>(LGa/b;[B[B[B[B)V

    return-object v2

    :cond_23
    :goto_5
    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    invoke-static {v1}, LXa/e;->d(Lfa/t;)LFa/c;

    move-result-object v13

    instance-of v1, v0, Lfa/B;

    if-eqz v1, :cond_26

    invoke-static {v0}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    move-result-object v0

    invoke-virtual {v0, v10}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/o;->y(Ljava/lang/Object;)Lfa/o;

    move-result-object v1

    invoke-virtual {v1}, Lfa/o;->D()I

    move-result v1

    if-nez v1, :cond_25

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v1

    const/4 v2, 0x6

    const/4 v5, 0x5

    if-eqz v1, :cond_24

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v1

    invoke-static {v13, v1}, LXa/c$d;->b(LFa/c;Lfa/b;)LFa/e;

    move-result-object v1

    new-instance v12, LFa/d;

    invoke-virtual {v0, v9}, Lfa/B;->z(I)Lfa/e;

    move-result-object v6

    invoke-static {v6}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v6

    invoke-virtual {v6}, Lfa/b;->A()[B

    move-result-object v14

    invoke-virtual {v0, v11}, Lfa/B;->z(I)Lfa/e;

    move-result-object v6

    invoke-static {v6}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v6

    invoke-virtual {v6}, Lfa/b;->A()[B

    move-result-object v15

    invoke-virtual {v0, v3}, Lfa/B;->z(I)Lfa/e;

    move-result-object v3

    invoke-static {v3}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v3

    invoke-virtual {v3}, Lfa/b;->A()[B

    move-result-object v16

    invoke-virtual {v0, v4}, Lfa/B;->z(I)Lfa/e;

    move-result-object v3

    invoke-static {v3}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v3

    invoke-virtual {v3}, Lfa/b;->A()[B

    move-result-object v17

    invoke-virtual {v0, v5}, Lfa/B;->z(I)Lfa/e;

    move-result-object v3

    invoke-static {v3}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v3

    invoke-virtual {v3}, Lfa/b;->A()[B

    move-result-object v18

    invoke-virtual {v0, v2}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v0

    invoke-virtual {v0}, Lfa/b;->A()[B

    move-result-object v19

    invoke-virtual {v1}, LFa/e;->d()[B

    move-result-object v20

    invoke-direct/range {v12 .. v20}, LFa/d;-><init>(LFa/c;[B[B[B[B[B[B[B)V

    return-object v12

    :cond_24
    new-instance v12, LFa/d;

    invoke-virtual {v0, v9}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v1

    invoke-virtual {v1}, Lfa/b;->A()[B

    move-result-object v14

    invoke-virtual {v0, v11}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v1

    invoke-virtual {v1}, Lfa/b;->A()[B

    move-result-object v15

    invoke-virtual {v0, v3}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v1

    invoke-virtual {v1}, Lfa/b;->A()[B

    move-result-object v16

    invoke-virtual {v0, v4}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v1

    invoke-virtual {v1}, Lfa/b;->A()[B

    move-result-object v17

    invoke-virtual {v0, v5}, Lfa/B;->z(I)Lfa/e;

    move-result-object v1

    invoke-static {v1}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v1

    invoke-virtual {v1}, Lfa/b;->A()[B

    move-result-object v18

    invoke-virtual {v0, v2}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/b;->z(Ljava/lang/Object;)Lfa/b;

    move-result-object v0

    invoke-virtual {v0}, Lfa/b;->A()[B

    move-result-object v19

    const/16 v20, 0x0

    invoke-direct/range {v12 .. v20}, LFa/d;-><init>(LFa/c;[B[B[B[B[B[B[B)V

    return-object v12

    :cond_25
    new-instance v0, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "unknown private key version: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_26
    instance-of v1, v0, Lfa/n0;

    if-eqz v1, :cond_28

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v1

    if-eqz v1, :cond_27

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v1

    invoke-static {v13, v1}, LXa/c$d;->b(LFa/c;Lfa/b;)LFa/e;

    move-result-object v1

    new-instance v2, LFa/d;

    invoke-direct {v2, v13, v0, v1}, LFa/d;-><init>(LFa/c;[BLFa/e;)V

    return-object v2

    :cond_27
    new-instance v1, LFa/d;

    invoke-direct {v1, v13, v0, v7}, LFa/d;-><init>(LFa/c;[BLFa/e;)V

    return-object v1

    :cond_28
    new-instance v0, Ljava/io/IOException;

    const-string v1, "not supported"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_29
    :goto_6
    invoke-virtual/range {p0 .. p0}, Lia/b;->l()Lfa/u;

    move-result-object v0

    invoke-static {v0, v3}, LXa/a;->d(Lfa/u;I)Lfa/y;

    move-result-object v0

    invoke-static {v1}, LXa/e;->v(Lfa/t;)LMa/e;

    move-result-object v1

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v2

    if-eqz v2, :cond_2a

    invoke-virtual/range {p0 .. p0}, Lia/b;->n()Lfa/b;

    move-result-object v2

    invoke-static {v1, v2}, LXa/c$j;->b(LMa/e;Lfa/b;)LMa/g;

    move-result-object v7

    :cond_2a
    instance-of v2, v0, Lfa/u;

    if-eqz v2, :cond_2b

    new-instance v2, LMa/f;

    check-cast v0, Lfa/u;

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-direct {v2, v1, v0, v7}, LMa/f;-><init>(LMa/e;[BLMa/g;)V

    return-object v2

    :cond_2b
    instance-of v2, v0, Lfa/B;

    if-eqz v2, :cond_2d

    check-cast v0, Lfa/B;

    invoke-virtual {v0, v10}, Lfa/B;->z(I)Lfa/e;

    move-result-object v2

    invoke-static {v2}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v2

    invoke-virtual {v2}, Lfa/u;->z()[B

    move-result-object v2

    invoke-virtual {v0, v9}, Lfa/B;->z(I)Lfa/e;

    move-result-object v0

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    new-instance v3, LMa/f;

    invoke-direct {v3, v1, v2, v7}, LMa/f;-><init>(LMa/e;[BLMa/g;)V

    invoke-virtual {v3}, LMa/f;->getEncoded()[B

    move-result-object v2

    invoke-static {v2, v0}, Lub/a;->k([B[B)Z

    move-result v0

    if-eqz v0, :cond_2c

    return-object v3

    :cond_2c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, LMa/e;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, LMa/e;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2e
    :goto_7
    invoke-static {v1}, LXa/e;->U(Lfa/t;)LWa/e;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lia/b;->r()Lfa/e;

    move-result-object v0

    instance-of v1, v0, Lfa/B;

    if-eqz v1, :cond_2f

    invoke-static {v0}, LBa/i;->i(Ljava/lang/Object;)LBa/i;

    move-result-object v0

    invoke-virtual {v0}, LBa/i;->k()LBa/j;

    move-result-object v1

    new-instance v2, LWa/f;

    invoke-virtual {v0}, LBa/i;->m()[B

    move-result-object v4

    invoke-virtual {v0}, LBa/i;->l()[B

    move-result-object v5

    invoke-virtual {v1}, LBa/j;->l()[B

    move-result-object v6

    invoke-virtual {v1}, LBa/j;->k()[B

    move-result-object v7

    invoke-direct/range {v2 .. v7}, LWa/f;-><init>(LWa/e;[B[B[B[B)V

    return-object v2

    :cond_2f
    new-instance v1, LWa/f;

    invoke-static {v0}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    move-result-object v0

    invoke-virtual {v0}, Lfa/u;->z()[B

    move-result-object v0

    invoke-direct {v1, v3, v0}, LWa/f;-><init>(LWa/e;[B)V

    return-object v1

    :cond_30
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "keyInfo array null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static c(Lfa/u;I)Lfa/u;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    if-ne v1, p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {v0}, LXa/e;->B([B)Lfa/u;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-static {p1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :cond_1
    :goto_0
    return-object p0
.end method

.method private static d(Lfa/u;I)Lfa/y;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lfa/u;->z()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    if-ne v1, p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {v0}, LXa/e;->A([B)Lfa/y;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    instance-of v0, p1, Lfa/u;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, Lfa/u;->y(Ljava/lang/Object;)Lfa/u;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    instance-of v0, p1, Lfa/B;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-static {p1}, Lfa/B;->y(Ljava/lang/Object;)Lfa/B;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :cond_2
    :goto_0
    return-object p0
.end method
