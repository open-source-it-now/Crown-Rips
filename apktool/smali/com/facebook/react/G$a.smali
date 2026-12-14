.class Lcom/facebook/react/G$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/react/devsupport/v0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/G;->u()Lcom/facebook/react/devsupport/v0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/G;


# direct methods
.method constructor <init>(Lcom/facebook/react/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/G$a;->a:Lcom/facebook/react/G;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/G$a;->a:Lcom/facebook/react/G;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/facebook/react/G;->h(Lcom/facebook/react/G;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b(Ljava/lang/String;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/G$a;->a()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Lcom/facebook/react/Q;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/facebook/react/Q;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LK3/i;->b()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {v1, v0}, Lcom/facebook/react/Q;->setIsFabric(Z)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/facebook/react/G$a;->a:Lcom/facebook/react/G;

    .line 20
    .line 21
    new-instance v0, Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p0, p1, v0}, Lcom/facebook/react/Q;->v(Lcom/facebook/react/G;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return-object p0
.end method

.method public c(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public e()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/G$a;->a:Lcom/facebook/react/G;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/facebook/react/G;->l(Lcom/facebook/react/G;)Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public f(Landroid/view/View;)V
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/facebook/react/Q;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/facebook/react/Q;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/facebook/react/Q;->w()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public i()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/G$a;->a:Lcom/facebook/react/G;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/facebook/react/G;->o(Lcom/facebook/react/G;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
