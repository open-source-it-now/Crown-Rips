.class public final Landroidx/work/o$a;
.super Landroidx/work/y$a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/work/y$a;-><init>(Ljava/lang/Class;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/work/y$a;->c:LN0/p;

    .line 5
    .line 6
    const-class p1, Landroidx/work/OverwritingInputMerger;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LN0/p;->d:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method bridge synthetic c()Landroidx/work/y;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/work/o$a;->h()Landroidx/work/o;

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
    invoke-virtual {p0}, Landroidx/work/o$a;->i()Landroidx/work/o$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method h()Landroidx/work/o;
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
    new-instance v0, Landroidx/work/o;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Landroidx/work/o;-><init>(Landroidx/work/o$a;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method i()Landroidx/work/o$a;
    .locals 0

    .line 1
    return-object p0
.end method
