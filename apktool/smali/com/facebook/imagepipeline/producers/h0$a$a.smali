.class Lcom/facebook/imagepipeline/producers/h0$a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/G$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/h0$a;-><init>(Lcom/facebook/imagepipeline/producers/h0;Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;ZLZ2/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/imagepipeline/producers/h0;

.field final synthetic b:Lcom/facebook/imagepipeline/producers/h0$a;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/h0$a;Lcom/facebook/imagepipeline/producers/h0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/h0$a$a;->b:Lcom/facebook/imagepipeline/producers/h0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/h0$a$a;->a:Lcom/facebook/imagepipeline/producers/h0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LR2/k;I)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/h0$a$a;->b:Lcom/facebook/imagepipeline/producers/h0$a;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/facebook/imagepipeline/producers/h0$a;->p(Lcom/facebook/imagepipeline/producers/h0$a;)LZ2/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, LR2/k;->A()LD2/c;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/h0$a$a;->b:Lcom/facebook/imagepipeline/producers/h0$a;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/facebook/imagepipeline/producers/h0$a;->q(Lcom/facebook/imagepipeline/producers/h0$a;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-interface {v1, v2, p0}, LZ2/d;->createImageTranscoder(LD2/c;Z)LZ2/c;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LZ2/c;

    .line 28
    .line 29
    invoke-static {v0, p1, p2, p0}, Lcom/facebook/imagepipeline/producers/h0$a;->u(Lcom/facebook/imagepipeline/producers/h0$a;LR2/k;ILZ2/c;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/h0$a$a;->b:Lcom/facebook/imagepipeline/producers/h0$a;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-interface {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/n;->c(Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
