.class Lcom/facebook/imagepipeline/producers/T$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/U$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/producers/T;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/imagepipeline/producers/C;

.field final synthetic b:Lcom/facebook/imagepipeline/producers/T;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/producers/T;Lcom/facebook/imagepipeline/producers/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/T$a;->b:Lcom/facebook/imagepipeline/producers/T;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/T$a;->a:Lcom/facebook/imagepipeline/producers/C;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/T$a;->b:Lcom/facebook/imagepipeline/producers/T;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/T$a;->a:Lcom/facebook/imagepipeline/producers/C;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/facebook/imagepipeline/producers/T;->c(Lcom/facebook/imagepipeline/producers/T;Lcom/facebook/imagepipeline/producers/C;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b(Ljava/io/InputStream;I)V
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
    const-string v0, "NetworkFetcher->onResponse"

    .line 8
    .line 9
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/T$a;->b:Lcom/facebook/imagepipeline/producers/T;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/T$a;->a:Lcom/facebook/imagepipeline/producers/C;

    .line 15
    .line 16
    invoke-virtual {v0, p0, p1, p2}, Lcom/facebook/imagepipeline/producers/T;->m(Lcom/facebook/imagepipeline/producers/C;Ljava/io/InputStream;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, LY2/b;->d()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-static {}, LY2/b;->b()V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public onFailure(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/T$a;->b:Lcom/facebook/imagepipeline/producers/T;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/T$a;->a:Lcom/facebook/imagepipeline/producers/C;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lcom/facebook/imagepipeline/producers/T;->d(Lcom/facebook/imagepipeline/producers/T;Lcom/facebook/imagepipeline/producers/C;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
