.class final LC9/f0;
.super LC9/B;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final c:LC9/r0;


# direct methods
.method public constructor <init>(LC9/d0;LC9/r0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "attributes"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, LC9/B;-><init>(LC9/d0;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LC9/f0;->c:LC9/r0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public K0()LC9/r0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/f0;->c:LC9/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic W0(LC9/d0;)LC9/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/f0;->X0(LC9/d0;)LC9/f0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public X0(LC9/d0;)LC9/f0;
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/f0;

    .line 7
    .line 8
    invoke-virtual {p0}, LC9/f0;->K0()LC9/r0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p1, p0}, LC9/f0;-><init>(LC9/d0;LC9/r0;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
