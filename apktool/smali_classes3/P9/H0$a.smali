.class final LP9/H0$a;
.super LP9/p;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP9/H0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final o:LP9/H0;


# direct methods
.method public constructor <init>(Lo8/c;LP9/H0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, LP9/p;-><init>(Lo8/c;I)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LP9/H0$a;->o:LP9/H0;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method protected K()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "AwaitContinuation"

    .line 2
    .line 3
    return-object p0
.end method

.method public w(LP9/B0;)Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object p0, p0, LP9/H0$a;->o:LP9/H0;

    .line 2
    .line 3
    invoke-virtual {p0}, LP9/H0;->W()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    instance-of v0, p0, LP9/H0$c;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    check-cast v0, LP9/H0$c;

    .line 13
    .line 14
    invoke-virtual {v0}, LP9/H0$c;->e()Ljava/lang/Throwable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    instance-of v0, p0, LP9/C;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    check-cast p0, LP9/C;

    .line 26
    .line 27
    iget-object p0, p0, LP9/C;->a:Ljava/lang/Throwable;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    invoke-interface {p1}, LP9/B0;->getCancellationException()Ljava/util/concurrent/CancellationException;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
