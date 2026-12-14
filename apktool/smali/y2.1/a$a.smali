.class Ly2/a$a;
.super Lr4/g;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly2/a;->k(Le3/e;Lcom/facebook/v;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Lcom/facebook/v;

.field final synthetic c:Ly2/a;


# direct methods
.method constructor <init>(Ly2/a;Lcom/facebook/v;Lcom/facebook/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly2/a$a;->c:Ly2/a;

    .line 2
    .line 3
    iput-object p3, p0, Ly2/a$a;->b:Lcom/facebook/v;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lr4/g;-><init>(Lcom/facebook/v;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public c(Le3/a;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Ly2/a$a;->b:Lcom/facebook/v;

    .line 4
    .line 5
    new-instance p1, Ly2/a$f;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p1, p2, v0}, Ly2/a$f;-><init>(Landroid/os/Bundle;Ly2/a$a;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Lcom/facebook/v;->onSuccess(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Lr4/g;->a(Le3/a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
