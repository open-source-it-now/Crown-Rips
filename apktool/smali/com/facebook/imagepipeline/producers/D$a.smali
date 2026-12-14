.class Lcom/facebook/imagepipeline/producers/D$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/D;->i(Lcom/facebook/imagepipeline/producers/D$c;Lcom/facebook/imagepipeline/producers/U$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/imagepipeline/producers/D$c;

.field final synthetic b:Lcom/facebook/imagepipeline/producers/U$a;

.field final synthetic c:Lcom/facebook/imagepipeline/producers/D;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/D;Lcom/facebook/imagepipeline/producers/D$c;Lcom/facebook/imagepipeline/producers/U$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/D$a;->c:Lcom/facebook/imagepipeline/producers/D;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/D$a;->a:Lcom/facebook/imagepipeline/producers/D$c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/facebook/imagepipeline/producers/D$a;->b:Lcom/facebook/imagepipeline/producers/U$a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/D$a;->c:Lcom/facebook/imagepipeline/producers/D;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/D$a;->a:Lcom/facebook/imagepipeline/producers/D$c;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/D$a;->b:Lcom/facebook/imagepipeline/producers/U$a;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p0}, Lcom/facebook/imagepipeline/producers/D;->j(Lcom/facebook/imagepipeline/producers/D$c;Lcom/facebook/imagepipeline/producers/U$a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
