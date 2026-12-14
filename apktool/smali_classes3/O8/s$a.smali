.class LO8/s$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/s;->K0(LO8/s$c;)LL8/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LC9/G0;

.field final synthetic b:LO8/s;


# direct methods
.method constructor <init>(LO8/s;LC9/G0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/s$a;->b:LO8/s;

    .line 2
    .line 3
    iput-object p2, p0, LO8/s$a;->a:LC9/G0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Collection;
    .locals 4

    .line 1
    new-instance v0, LM9/j;

    .line 2
    .line 3
    invoke-direct {v0}, LM9/j;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LO8/s$a;->b:LO8/s;

    .line 7
    .line 8
    invoke-virtual {v1}, LO8/s;->e()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, LL8/z;

    .line 27
    .line 28
    iget-object v3, p0, LO8/s$a;->a:LC9/G0;

    .line 29
    .line 30
    invoke-interface {v2, v3}, LL8/z;->c(LC9/G0;)LL8/z;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LO8/s$a;->a()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
