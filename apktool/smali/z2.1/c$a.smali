.class Lz2/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/function/Consumer;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz2/c;->g()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lz2/c;


# direct methods
.method constructor <init>(Lz2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz2/c$a;->a:Lz2/c;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lz2/c$a;->a:Lz2/c;

    .line 2
    .line 3
    invoke-static {v0}, Lz2/c;->a(Lz2/c;)Lz2/c$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lz2/c$a;->a:Lz2/c;

    .line 10
    .line 11
    invoke-static {p0}, Lz2/c;->a(Lz2/c;)Lz2/c$c;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0, p1}, Lz2/c$c;->a(Lcom/facebook/W;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/W;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz2/c$a;->a(Lcom/facebook/W;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
