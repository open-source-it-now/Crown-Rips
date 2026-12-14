.class Ly2/a$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lz2/c$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly2/a;->s(Ls4/c;Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ly2/a;


# direct methods
.method constructor <init>(Ly2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly2/a$c;->a:Ly2/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/W;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly2/a$c;->a:Ly2/a;

    .line 2
    .line 3
    invoke-static {v0}, Ly2/a;->o(Ly2/a;)Lcom/facebook/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/facebook/W;->b()Lcom/facebook/C;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Ly2/a$c;->a:Ly2/a;

    .line 16
    .line 17
    invoke-static {p0}, Ly2/a;->o(Ly2/a;)Lcom/facebook/v;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance v0, Lcom/facebook/z;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/facebook/W;->b()Lcom/facebook/C;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Lcom/facebook/C;->d()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p1}, Lcom/facebook/z;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, v0}, Lcom/facebook/v;->a(Lcom/facebook/z;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    iget-object p0, p0, Ly2/a$c;->a:Ly2/a;

    .line 39
    .line 40
    invoke-static {p0}, Ly2/a;->o(Ly2/a;)Lcom/facebook/v;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    new-instance v0, Ly2/a$f;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-direct {v0, p1, v1}, Ly2/a$f;-><init>(Lcom/facebook/W;Ly2/a$a;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p0, v0}, Lcom/facebook/v;->onSuccess(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
.end method
