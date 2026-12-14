.class final LC9/b0;
.super LC9/B;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public constructor <init>(LC9/d0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LC9/B;-><init>(LC9/d0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public M0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public bridge synthetic W0(LC9/d0;)LC9/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/b0;->X0(LC9/d0;)LC9/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public X0(LC9/d0;)LC9/b0;
    .locals 0

    .line 1
    const-string p0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LC9/b0;

    .line 7
    .line 8
    invoke-direct {p0, p1}, LC9/b0;-><init>(LC9/d0;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
