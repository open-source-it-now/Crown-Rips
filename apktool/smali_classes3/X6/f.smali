.class public abstract LX6/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/io/Serializable;Lo8/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LP9/p;

    .line 2
    .line 3
    invoke-static {p2}, Lp8/b;->c(Lo8/c;)Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, LP9/p;-><init>(Lo8/c;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LP9/p;->E()V

    .line 12
    .line 13
    .line 14
    new-instance v1, LX6/f$a;

    .line 15
    .line 16
    invoke-direct {v1, v0}, LX6/f$a;-><init>(LP9/n;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1, v1}, LX6/f;->b(Ljava/io/Serializable;Landroidx/activity/result/b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LP9/p;->y()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-ne p0, p1, :cond_0

    .line 31
    .line 32
    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/h;->c(Lo8/c;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-object p0
.end method

.method public abstract b(Ljava/io/Serializable;Landroidx/activity/result/b;)V
.end method
