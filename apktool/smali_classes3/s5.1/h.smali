.class public abstract Ls5/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls5/h$b;
    }
.end annotation


# direct methods
.method public static a(Ljava/lang/Object;)Ls5/h$b;
    .locals 2

    .line 1
    new-instance v0, Ls5/h$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p0, v1}, Ls5/h$b;-><init>(Ljava/lang/String;Ls5/h$a;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
