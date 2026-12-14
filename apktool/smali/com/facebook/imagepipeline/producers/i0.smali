.class public Lcom/facebook/imagepipeline/producers/i0;
.super Lcom/facebook/imagepipeline/producers/e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>(LX2/b;Lcom/facebook/imagepipeline/producers/b0;)V
    .locals 11

    .line 1
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->getId()Ljava/lang/String;

    move-result-object v2

    .line 2
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->B()Ljava/lang/String;

    move-result-object v3

    .line 3
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->x0()Lcom/facebook/imagepipeline/producers/d0;

    move-result-object v4

    .line 4
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->c()Ljava/lang/Object;

    move-result-object v5

    .line 5
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->Y0()LX2/b$c;

    move-result-object v6

    .line 6
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->v()Z

    move-result v7

    .line 7
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->C0()Z

    move-result v8

    .line 8
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->g()LL2/e;

    move-result-object v9

    .line 9
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->j()LM2/v;

    move-result-object v10

    move-object v0, p0

    move-object v1, p1

    .line 10
    invoke-direct/range {v0 .. v10}, Lcom/facebook/imagepipeline/producers/i0;-><init>(LX2/b;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V

    return-void
.end method

.method public constructor <init>(LX2/b;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V
    .locals 0

    .line 11
    invoke-direct/range {p0 .. p9}, Lcom/facebook/imagepipeline/producers/e;-><init>(LX2/b;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V

    return-void
.end method

.method public constructor <init>(LX2/b;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V
    .locals 12

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    .line 12
    invoke-direct/range {v0 .. v11}, Lcom/facebook/imagepipeline/producers/e;-><init>(LX2/b;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V

    return-void
.end method
