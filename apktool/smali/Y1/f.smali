.class public LY1/f;
.super Lc2/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final t:LM2/t;

.field private final u:LY1/h;

.field private v:LI1/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;LY1/h;LM2/t;Ljava/util/Set;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p4, p5}, Lc2/b;-><init>(Landroid/content/Context;Ljava/util/Set;Ljava/util/Set;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LY1/f;->t:LM2/t;

    .line 5
    .line 6
    iput-object p2, p0, LY1/f;->u:LY1/h;

    .line 7
    .line 8
    return-void
.end method

.method public static F(Lc2/b$c;)LX2/b$c;
    .locals 3

    .line 1
    sget-object v0, LY1/f$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    sget-object p0, LX2/b$c;->e:LX2/b$c;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "Cache level"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p0, "is not supported. "

    .line 37
    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0

    .line 49
    :cond_1
    sget-object p0, LX2/b$c;->c:LX2/b$c;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    sget-object p0, LX2/b$c;->b:LX2/b$c;

    .line 53
    .line 54
    return-object p0
.end method

.method private G()LB1/d;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lc2/b;->l()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LX2/b;

    .line 6
    .line 7
    iget-object v1, p0, LY1/f;->t:LM2/t;

    .line 8
    .line 9
    invoke-virtual {v1}, LM2/t;->p()LK2/k;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, LX2/b;->l()LX2/d;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lc2/b;->d()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {v1, v0, p0}, LK2/k;->c(LX2/b;Ljava/lang/Object;)LB1/d;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    invoke-virtual {p0}, Lc2/b;->d()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {v1, v0, p0}, LK2/k;->d(LX2/b;Ljava/lang/Object;)LB1/d;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    return-object p0
.end method


# virtual methods
.method protected H(Li2/a;Ljava/lang/String;LX2/b;Ljava/lang/Object;Lc2/b$c;)LS1/c;
    .locals 2

    .line 1
    move-object v0, p0

    .line 2
    iget-object p0, v0, LY1/f;->t:LM2/t;

    .line 3
    .line 4
    invoke-static {p5}, LY1/f;->F(Lc2/b$c;)LX2/b$c;

    .line 5
    .line 6
    .line 7
    move-result-object p5

    .line 8
    invoke-virtual {v0, p1}, LY1/f;->I(Li2/a;)LT2/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    move-object v1, p4

    .line 13
    move-object p4, p1

    .line 14
    move-object p1, p3

    .line 15
    move-object p3, p5

    .line 16
    move-object p5, p2

    .line 17
    move-object p2, v1

    .line 18
    invoke-virtual/range {p0 .. p5}, LM2/t;->k(LX2/b;Ljava/lang/Object;LX2/b$c;LT2/e;Ljava/lang/String;)LS1/c;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method protected I(Li2/a;)LT2/e;
    .locals 0

    .line 1
    instance-of p0, p1, LY1/e;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, LY1/e;

    .line 6
    .line 7
    invoke-virtual {p1}, LY1/e;->p0()LT2/e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method protected J()LY1/e;
    .locals 7

    .line 1
    invoke-static {}, LY2/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "PipelineDraweeControllerBuilder#obtainController"

    .line 8
    .line 9
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lc2/b;->n()Li2/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Lc2/b;->c()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    instance-of v1, v0, LY1/e;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    check-cast v0, LY1/e;

    .line 25
    .line 26
    :goto_0
    move-object v1, v0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v0, p0, LY1/f;->u:LY1/h;

    .line 29
    .line 30
    invoke-virtual {v0}, LY1/h;->c()LY1/e;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    invoke-virtual {p0, v1, v3}, Lc2/b;->w(Li2/a;Ljava/lang/String;)LI1/n;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-direct {p0}, LY1/f;->G()LB1/d;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {p0}, Lc2/b;->d()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    iget-object v6, p0, LY1/f;->v:LI1/f;

    .line 48
    .line 49
    invoke-virtual/range {v1 .. v6}, LY1/e;->r0(LI1/n;Ljava/lang/String;LB1/d;Ljava/lang/Object;LI1/f;)V

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-virtual {v1, v0, p0}, LY1/e;->s0(Lv2/g;Lc2/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    invoke-static {}, LY2/b;->d()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    invoke-static {}, LY2/b;->b()V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-object v1

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object p0, v0

    .line 68
    invoke-static {}, LY2/b;->d()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-static {}, LY2/b;->b()V

    .line 75
    .line 76
    .line 77
    :cond_3
    throw p0
.end method

.method public K(Lv2/g;)LY1/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lc2/b;->p()Lc2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LY1/f;

    .line 6
    .line 7
    return-object p0
.end method

.method protected bridge synthetic g(Li2/a;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lc2/b$c;)LS1/c;
    .locals 0

    .line 1
    check-cast p3, LX2/b;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, LY1/f;->H(Li2/a;Ljava/lang/String;LX2/b;Ljava/lang/Object;Lc2/b$c;)LS1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method protected bridge synthetic v()Lc2/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LY1/f;->J()LY1/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
