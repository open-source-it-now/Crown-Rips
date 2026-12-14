.class public final Landroidx/work/r$a;
.super Landroidx/work/y$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/work/y$a;-><init>(Ljava/lang/Class;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 5
    .line 6
    invoke-virtual {p4, p2, p3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    invoke-virtual {p7, p5, p6}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p3

    .line 14
    invoke-virtual {p0, p1, p2, p3, p4}, LN0/p;->e(JJ)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method bridge synthetic c()Landroidx/work/y;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/work/r$a;->h()Landroidx/work/r;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method bridge synthetic d()Landroidx/work/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/work/r$a;->i()Landroidx/work/r$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method h()Landroidx/work/r;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/work/y$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 6
    .line 7
    iget-object v0, v0, LN0/p;->j:Landroidx/work/c;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/work/c;->h()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v0, "Cannot set backoff criteria on an idle mode job"

    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    :goto_0
    new-instance v0, Landroidx/work/r;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Landroidx/work/r;-><init>(Landroidx/work/r$a;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method i()Landroidx/work/r$a;
    .locals 0

    .line 1
    return-object p0
.end method
