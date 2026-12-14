.class public abstract LC9/I;
.super LC9/M0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LG9/g;


# instance fields
.field private final b:LC9/d0;

.field private final c:LC9/d0;


# direct methods
.method public constructor <init>(LC9/d0;LC9/d0;)V
    .locals 1

    .line 1
    const-string v0, "lowerBound"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "upperBound"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, v0}, LC9/M0;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LC9/I;->b:LC9/d0;

    .line 16
    .line 17
    iput-object p2, p0, LC9/I;->c:LC9/d0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public J0()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/I;->S0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LC9/S;->J0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public K0()LC9/r0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/I;->S0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LC9/S;->K0()LC9/r0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public L0()LC9/v0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/I;->S0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LC9/S;->L0()LC9/v0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public M0()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/I;->S0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LC9/S;->M0()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public abstract S0()LC9/d0;
.end method

.method public final T0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/I;->b:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final U0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/I;->c:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract V0(Ln9/n;Ln9/w;)Ljava/lang/String;
.end method

.method public p()Lv9/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/I;->S0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LC9/S;->p()Lv9/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ln9/n;->k:Ln9/n;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ln9/n;->S(LC9/S;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
