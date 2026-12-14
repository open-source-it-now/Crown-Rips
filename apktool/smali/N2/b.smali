.class public LN2/b;
.super LN2/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method private constructor <init>(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LN2/a;-><init>(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static G(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)LS1/c;
    .locals 1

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
    const-string v0, "CloseableProducerToDataSourceAdapter#create"

    .line 8
    .line 9
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    new-instance v0, LN2/b;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p2}, LN2/b;-><init>(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, LY2/b;->d()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-static {}, LY2/b;->b()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-object v0
.end method


# virtual methods
.method protected bridge synthetic E(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/b0;)V
    .locals 0

    .line 1
    check-cast p1, LM1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LN2/b;->I(LM1/a;ILcom/facebook/imagepipeline/producers/b0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected F(LM1/a;)V
    .locals 0

    .line 1
    invoke-static {p1}, LM1/a;->v(LM1/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public H()LM1/a;
    .locals 0

    .line 1
    invoke-super {p0}, LS1/a;->getResult()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LM1/a;

    .line 6
    .line 7
    invoke-static {p0}, LM1/a;->o(LM1/a;)LM1/a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method protected I(LM1/a;ILcom/facebook/imagepipeline/producers/b0;)V
    .locals 0

    .line 1
    invoke-static {p1}, LM1/a;->o(LM1/a;)LM1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-super {p0, p1, p2, p3}, LN2/a;->E(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/b0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method protected bridge synthetic g(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LM1/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN2/b;->F(LM1/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic getResult()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LN2/b;->H()LM1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
