.class public final Landroidx/work/o;
.super Landroidx/work/y;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/o$a;
    }
.end annotation


# direct methods
.method constructor <init>(Landroidx/work/o$a;)V
    .locals 2

    .line 1
    iget-object v0, p1, Landroidx/work/y$a;->b:Ljava/util/UUID;

    .line 2
    .line 3
    iget-object v1, p1, Landroidx/work/y$a;->c:LN0/p;

    .line 4
    .line 5
    iget-object p1, p1, Landroidx/work/y$a;->d:Ljava/util/Set;

    .line 6
    .line 7
    invoke-direct {p0, v0, v1, p1}, Landroidx/work/y;-><init>(Ljava/util/UUID;LN0/p;Ljava/util/Set;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static d(Ljava/lang/Class;)Landroidx/work/o;
    .locals 1

    .line 1
    new-instance v0, Landroidx/work/o$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/work/o$a;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/work/y$a;->b()Landroidx/work/y;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroidx/work/o;

    .line 11
    .line 12
    return-object p0
.end method
