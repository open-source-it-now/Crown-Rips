.class public final LC9/a;
.super LC9/A;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final b:LC9/d0;

.field private final c:LC9/d0;


# direct methods
.method public constructor <init>(LC9/d0;LC9/d0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "abbreviation"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, LC9/A;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LC9/a;->b:LC9/d0;

    .line 15
    .line 16
    iput-object p2, p0, LC9/a;->c:LC9/d0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public bridge synthetic N0(LD9/g;)LC9/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/a;->Z0(LD9/g;)LC9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic P0(Z)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/a;->Y0(Z)LC9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic Q0(LD9/g;)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/a;->Z0(LD9/g;)LC9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic R0(LC9/r0;)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/a;->T0(LC9/r0;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic S0(Z)LC9/d0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/a;->Y0(Z)LC9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final T()LC9/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/a;->U0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public T0(LC9/r0;)LC9/d0;
    .locals 2

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/a;

    .line 7
    .line 8
    invoke-virtual {p0}, LC9/a;->U0()LC9/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, p1}, LC9/d0;->T0(LC9/r0;)LC9/d0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p0, p0, LC9/a;->c:LC9/d0;

    .line 17
    .line 18
    invoke-direct {v0, p1, p0}, LC9/a;-><init>(LC9/d0;LC9/d0;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method protected U0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/a;->b:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic V0(LD9/g;)LC9/d0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/a;->Z0(LD9/g;)LC9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic W0(LC9/d0;)LC9/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/a;->a1(LC9/d0;)LC9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final X0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/a;->c:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public Y0(Z)LC9/a;
    .locals 2

    .line 1
    new-instance v0, LC9/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LC9/a;->U0()LC9/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, LC9/d0;->S0(Z)LC9/d0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object p0, p0, LC9/a;->c:LC9/d0;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LC9/d0;->S0(Z)LC9/d0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {v0, v1, p0}, LC9/a;-><init>(LC9/d0;LC9/d0;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public Z0(LD9/g;)LC9/a;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/a;

    .line 7
    .line 8
    invoke-virtual {p0}, LC9/a;->U0()LC9/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1, v1}, LD9/g;->h(LG9/i;)LC9/S;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    check-cast v1, LC9/d0;

    .line 22
    .line 23
    iget-object p0, p0, LC9/a;->c:LC9/d0;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, LD9/g;->h(LG9/i;)LC9/S;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast p0, LC9/d0;

    .line 33
    .line 34
    invoke-direct {v0, v1, p0}, LC9/a;-><init>(LC9/d0;LC9/d0;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public a1(LC9/d0;)LC9/a;
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/a;

    .line 7
    .line 8
    iget-object p0, p0, LC9/a;->c:LC9/d0;

    .line 9
    .line 10
    invoke-direct {v0, p1, p0}, LC9/a;-><init>(LC9/d0;LC9/d0;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
