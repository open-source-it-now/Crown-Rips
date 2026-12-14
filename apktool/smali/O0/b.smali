.class public LO0/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field private static final c:Ljava/lang/String;


# instance fields
.field private final a:LG0/g;

.field private final b:LG0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "EnqueueRunnable"

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/work/m;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LO0/b;->c:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LG0/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO0/b;->a:LG0/g;

    .line 5
    .line 6
    new-instance p1, LG0/c;

    .line 7
    .line 8
    invoke-direct {p1}, LG0/c;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LO0/b;->b:LG0/c;

    .line 12
    .line 13
    return-void
.end method

.method private static b(LG0/g;)Z
    .locals 5

    .line 1
    invoke-static {p0}, LG0/g;->l(LG0/g;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LG0/g;->g()LG0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LG0/g;->f()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    new-array v3, v3, [Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {v0, v3}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, [Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0}, LG0/g;->d()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, LG0/g;->b()Landroidx/work/g;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-static {v1, v2, v0, v3, v4}, LO0/b;->c(LG0/i;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0}, LG0/g;->k()V

    .line 35
    .line 36
    .line 37
    return v0
.end method

.method private static c(LG0/i;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;)Z
    .locals 16

    move-object/from16 v0, p2

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 2
    invoke-virtual/range {p0 .. p0}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    move-result-object v5

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    .line 3
    array-length v8, v0

    if-lez v8, :cond_0

    const/4 v8, 0x1

    goto :goto_0

    :cond_0
    move v8, v7

    :goto_0
    if-eqz v8, :cond_5

    .line 4
    array-length v9, v0

    move v10, v7

    move v12, v10

    move v13, v12

    const/4 v11, 0x1

    :goto_1
    if-ge v10, v9, :cond_6

    aget-object v14, v0, v10

    .line 5
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->M()LN0/q;

    move-result-object v15

    invoke-interface {v15, v14}, LN0/q;->m(Ljava/lang/String;)LN0/p;

    move-result-object v15

    if-nez v15, :cond_1

    .line 6
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    move-result-object v0

    sget-object v1, LO0/b;->c:Ljava/lang/String;

    const-string v2, "Prerequisite %s doesn\'t exist; not enqueuing"

    filled-new-array {v14}, [Ljava/lang/Object;

    move-result-object v3

    .line 7
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v7, [Ljava/lang/Throwable;

    .line 8
    invoke-virtual {v0, v1, v2, v3}, Landroidx/work/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    return v7

    .line 9
    :cond_1
    iget-object v14, v15, LN0/p;->b:Landroidx/work/w;

    .line 10
    sget-object v15, Landroidx/work/w;->c:Landroidx/work/w;

    if-ne v14, v15, :cond_2

    const/4 v15, 0x1

    goto :goto_2

    :cond_2
    move v15, v7

    :goto_2
    and-int/2addr v11, v15

    .line 11
    sget-object v15, Landroidx/work/w;->d:Landroidx/work/w;

    if-ne v14, v15, :cond_3

    const/4 v13, 0x1

    goto :goto_3

    .line 12
    :cond_3
    sget-object v15, Landroidx/work/w;->f:Landroidx/work/w;

    if-ne v14, v15, :cond_4

    const/4 v12, 0x1

    :cond_4
    :goto_3
    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_5
    move v12, v7

    move v13, v12

    const/4 v11, 0x1

    .line 13
    :cond_6
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_16

    if-nez v8, :cond_16

    .line 14
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->M()LN0/q;

    move-result-object v10

    invoke-interface {v10, v1}, LN0/q;->d(Ljava/lang/String;)Ljava/util/List;

    move-result-object v10

    .line 15
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_16

    .line 16
    sget-object v14, Landroidx/work/g;->c:Landroidx/work/g;

    if-eq v2, v14, :cond_c

    sget-object v14, Landroidx/work/g;->d:Landroidx/work/g;

    if-ne v2, v14, :cond_7

    goto :goto_5

    .line 17
    :cond_7
    sget-object v14, Landroidx/work/g;->b:Landroidx/work/g;

    if-ne v2, v14, :cond_a

    .line 18
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LN0/p$b;

    .line 19
    iget-object v14, v14, LN0/p$b;->b:Landroidx/work/w;

    sget-object v15, Landroidx/work/w;->a:Landroidx/work/w;

    if-eq v14, v15, :cond_9

    sget-object v15, Landroidx/work/w;->b:Landroidx/work/w;

    if-ne v14, v15, :cond_8

    :cond_9
    return v7

    :cond_a
    move-object/from16 v2, p0

    .line 20
    invoke-static {v1, v2, v7}, LO0/a;->c(Ljava/lang/String;LG0/i;Z)LO0/a;

    move-result-object v2

    invoke-virtual {v2}, LO0/a;->run()V

    .line 21
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->M()LN0/q;

    move-result-object v2

    .line 22
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_4
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_b

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LN0/p$b;

    .line 23
    iget-object v14, v14, LN0/p$b;->a:Ljava/lang/String;

    invoke-interface {v2, v14}, LN0/q;->a(Ljava/lang/String;)V

    goto :goto_4

    :cond_b
    const/4 v6, 0x1

    goto/16 :goto_b

    .line 24
    :cond_c
    :goto_5
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->E()LN0/b;

    move-result-object v8

    .line 25
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 26
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_6
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_11

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LN0/p$b;

    .line 27
    iget-object v6, v15, LN0/p$b;->a:Ljava/lang/String;

    invoke-interface {v8, v6}, LN0/b;->d(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_10

    .line 28
    iget-object v6, v15, LN0/p$b;->b:Landroidx/work/w;

    sget-object v7, Landroidx/work/w;->c:Landroidx/work/w;

    if-ne v6, v7, :cond_d

    const/4 v7, 0x1

    goto :goto_7

    :cond_d
    const/4 v7, 0x0

    :goto_7
    and-int/2addr v7, v11

    .line 29
    sget-object v11, Landroidx/work/w;->d:Landroidx/work/w;

    if-ne v6, v11, :cond_e

    const/4 v13, 0x1

    goto :goto_8

    .line 30
    :cond_e
    sget-object v11, Landroidx/work/w;->f:Landroidx/work/w;

    if-ne v6, v11, :cond_f

    const/4 v12, 0x1

    .line 31
    :cond_f
    :goto_8
    iget-object v6, v15, LN0/p$b;->a:Ljava/lang/String;

    invoke-interface {v14, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v11, v7

    :cond_10
    const/4 v7, 0x0

    goto :goto_6

    .line 32
    :cond_11
    sget-object v6, Landroidx/work/g;->d:Landroidx/work/g;

    if-ne v2, v6, :cond_14

    if-nez v12, :cond_12

    if-eqz v13, :cond_14

    .line 33
    :cond_12
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->M()LN0/q;

    move-result-object v2

    .line 34
    invoke-interface {v2, v1}, LN0/q;->d(Ljava/lang/String;)Ljava/util/List;

    move-result-object v6

    .line 35
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_9
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_13

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LN0/p$b;

    .line 36
    iget-object v7, v7, LN0/p$b;->a:Ljava/lang/String;

    invoke-interface {v2, v7}, LN0/q;->a(Ljava/lang/String;)V

    goto :goto_9

    .line 37
    :cond_13
    sget-object v14, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    const/4 v12, 0x0

    const/4 v13, 0x0

    .line 38
    :cond_14
    invoke-interface {v14, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    .line 39
    array-length v2, v0

    if-lez v2, :cond_15

    const/4 v8, 0x1

    goto :goto_a

    :cond_15
    const/4 v8, 0x0

    :cond_16
    :goto_a
    const/4 v6, 0x0

    .line 40
    :goto_b
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/work/y;

    .line 41
    invoke-virtual {v7}, Landroidx/work/y;->c()LN0/p;

    move-result-object v10

    if-eqz v8, :cond_19

    if-nez v11, :cond_19

    if-eqz v13, :cond_17

    .line 42
    sget-object v14, Landroidx/work/w;->d:Landroidx/work/w;

    iput-object v14, v10, LN0/p;->b:Landroidx/work/w;

    goto :goto_d

    :cond_17
    if-eqz v12, :cond_18

    .line 43
    sget-object v14, Landroidx/work/w;->f:Landroidx/work/w;

    iput-object v14, v10, LN0/p;->b:Landroidx/work/w;

    goto :goto_d

    .line 44
    :cond_18
    sget-object v14, Landroidx/work/w;->e:Landroidx/work/w;

    iput-object v14, v10, LN0/p;->b:Landroidx/work/w;

    goto :goto_d

    .line 45
    :cond_19
    invoke-virtual {v10}, LN0/p;->d()Z

    move-result v14

    if-nez v14, :cond_1a

    .line 46
    iput-wide v3, v10, LN0/p;->n:J

    goto :goto_d

    :cond_1a
    const-wide/16 v14, 0x0

    .line 47
    iput-wide v14, v10, LN0/p;->n:J

    .line 48
    :goto_d
    iget-object v14, v10, LN0/p;->b:Landroidx/work/w;

    sget-object v15, Landroidx/work/w;->a:Landroidx/work/w;

    if-ne v14, v15, :cond_1b

    const/4 v6, 0x1

    .line 49
    :cond_1b
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->M()LN0/q;

    move-result-object v14

    invoke-interface {v14, v10}, LN0/q;->t(LN0/p;)V

    if-eqz v8, :cond_1c

    .line 50
    array-length v10, v0

    const/4 v14, 0x0

    :goto_e
    if-ge v14, v10, :cond_1c

    aget-object v15, v0, v14

    move-object/from16 p0, v0

    .line 51
    new-instance v0, LN0/a;

    move-object/from16 p1, v2

    invoke-virtual {v7}, Landroidx/work/y;->a()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v15}, LN0/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->E()LN0/b;

    move-result-object v2

    invoke-interface {v2, v0}, LN0/b;->b(LN0/a;)V

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    goto :goto_e

    :cond_1c
    move-object/from16 p0, v0

    move-object/from16 p1, v2

    .line 53
    invoke-virtual {v7}, Landroidx/work/y;->b()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 54
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->N()LN0/t;

    move-result-object v10

    new-instance v14, LN0/s;

    invoke-virtual {v7}, Landroidx/work/y;->a()Ljava/lang/String;

    move-result-object v15

    invoke-direct {v14, v2, v15}, LN0/s;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v10, v14}, LN0/t;->b(LN0/s;)V

    goto :goto_f

    :cond_1d
    if-nez v9, :cond_1e

    .line 55
    invoke-virtual {v5}, Landroidx/work/impl/WorkDatabase;->K()LN0/k;

    move-result-object v0

    new-instance v2, LN0/j;

    invoke-virtual {v7}, Landroidx/work/y;->a()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v2, v1, v7}, LN0/j;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v2}, LN0/k;->a(LN0/j;)V

    :cond_1e
    move-object/from16 v0, p0

    move-object/from16 v2, p1

    goto/16 :goto_c

    :cond_1f
    return v6
.end method

.method private static e(LG0/g;)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, LG0/g;->e()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, LG0/g;

    .line 24
    .line 25
    invoke-virtual {v3}, LG0/g;->j()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    invoke-static {v3}, LO0/b;->e(LG0/g;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    or-int/2addr v2, v3

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {}, Landroidx/work/m;->c()Landroidx/work/m;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    sget-object v5, LO0/b;->c:Ljava/lang/String;

    .line 42
    .line 43
    const-string v6, ", "

    .line 44
    .line 45
    invoke-virtual {v3}, LG0/g;->c()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {v6, v3}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const-string v6, "Already enqueued work ids (%s)."

    .line 58
    .line 59
    invoke-static {v6, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    new-array v6, v1, [Ljava/lang/Throwable;

    .line 64
    .line 65
    invoke-virtual {v4, v5, v3, v6}, Landroidx/work/m;->h(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    move v1, v2

    .line 70
    :cond_2
    invoke-static {p0}, LO0/b;->b(LG0/g;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    or-int/2addr p0, v1

    .line 75
    return p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LO0/b;->a:LG0/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LG0/g;->g()LG0/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lq0/q;->e()V

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object p0, p0, LO0/b;->a:LG0/g;

    .line 15
    .line 16
    invoke-static {p0}, LO0/b;->e(LG0/g;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-virtual {v0}, Lq0/q;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lq0/q;->i()V

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    invoke-virtual {v0}, Lq0/q;->i()V

    .line 29
    .line 30
    .line 31
    throw p0
.end method

.method public d()Landroidx/work/p;
    .locals 0

    .line 1
    iget-object p0, p0, LO0/b;->b:LG0/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()V
    .locals 2

    .line 1
    iget-object p0, p0, LO0/b;->a:LG0/g;

    .line 2
    .line 3
    invoke-virtual {p0}, LG0/g;->g()LG0/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, LG0/i;->m()Landroidx/work/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, LG0/i;->s()Landroidx/work/impl/WorkDatabase;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0}, LG0/i;->r()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {v0, v1, p0}, LG0/f;->b(Landroidx/work/b;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LO0/b;->a:LG0/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LG0/g;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, LO0/b;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LO0/b;->a:LG0/g;

    .line 16
    .line 17
    invoke-virtual {v0}, LG0/g;->g()LG0/i;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, LG0/i;->l()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-class v1, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-static {v0, v1, v2}, LO0/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, LO0/b;->f()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    iget-object v0, p0, LO0/b;->b:LG0/c;

    .line 38
    .line 39
    sget-object v1, Landroidx/work/p;->a:Landroidx/work/p$b$c;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, LG0/c;->a(Landroidx/work/p$b;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string v1, "WorkContinuation has cycles (%s)"

    .line 48
    .line 49
    iget-object v2, p0, LO0/b;->a:LG0/g;

    .line 50
    .line 51
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    :goto_1
    iget-object p0, p0, LO0/b;->b:LG0/c;

    .line 64
    .line 65
    new-instance v1, Landroidx/work/p$b$a;

    .line 66
    .line 67
    invoke-direct {v1, v0}, Landroidx/work/p$b$a;-><init>(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v1}, LG0/c;->a(Landroidx/work/p$b;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
