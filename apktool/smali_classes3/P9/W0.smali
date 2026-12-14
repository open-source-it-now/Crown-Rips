.class public abstract LP9/W0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public static final a(LP9/B0;)LP9/A;
    .locals 1

    .line 1
    new-instance v0, LP9/V0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP9/V0;-><init>(LP9/B0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic b(LP9/B0;ILjava/lang/Object;)LP9/A;
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    invoke-static {p0}, LP9/W0;->a(LP9/B0;)LP9/A;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
