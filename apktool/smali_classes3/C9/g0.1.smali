.class public final LC9/g0;
.super LC9/A;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LC9/K0;


# instance fields
.field private final b:LC9/d0;

.field private final c:LC9/S;


# direct methods
.method public constructor <init>(LC9/d0;LC9/S;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enhancement"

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
    iput-object p1, p0, LC9/g0;->b:LC9/d0;

    .line 15
    .line 16
    iput-object p2, p0, LC9/g0;->c:LC9/S;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public bridge synthetic E0()LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/g0;->X0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public H()LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/g0;->c:LC9/S;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic N0(LD9/g;)LC9/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/g0;->Y0(LD9/g;)LC9/g0;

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
    invoke-virtual {p0, p1}, LC9/g0;->S0(Z)LC9/d0;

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
    invoke-virtual {p0, p1}, LC9/g0;->Y0(LD9/g;)LC9/g0;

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
    invoke-virtual {p0, p1}, LC9/g0;->T0(LC9/r0;)LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public S0(Z)LC9/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC9/g0;->X0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LC9/d0;->S0(Z)LC9/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, LC9/g0;->H()LC9/S;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, LC9/S;->O0()LC9/M0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0, p1}, LC9/M0;->P0(Z)LC9/M0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {v0, p0}, LC9/L0;->d(LC9/M0;LC9/S;)LC9/M0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 26
    .line 27
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    check-cast p0, LC9/d0;

    .line 31
    .line 32
    return-object p0
.end method

.method public T0(LC9/r0;)LC9/d0;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LC9/g0;->X0()LC9/d0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, LC9/d0;->T0(LC9/r0;)LC9/d0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0}, LC9/g0;->H()LC9/S;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p1, p0}, LC9/L0;->d(LC9/M0;LC9/S;)LC9/M0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 23
    .line 24
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p0, LC9/d0;

    .line 28
    .line 29
    return-object p0
.end method

.method protected U0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/g0;->b:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic V0(LD9/g;)LC9/d0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC9/g0;->Y0(LD9/g;)LC9/g0;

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
    invoke-virtual {p0, p1}, LC9/g0;->Z0(LC9/d0;)LC9/g0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public X0()LC9/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC9/g0;->U0()LC9/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public Y0(LD9/g;)LC9/g0;
    .locals 3

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/g0;

    .line 7
    .line 8
    invoke-virtual {p0}, LC9/g0;->U0()LC9/d0;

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
    invoke-virtual {p0}, LC9/g0;->H()LC9/S;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p1, p0}, LD9/g;->h(LG9/i;)LC9/S;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {v0, v1, p0}, LC9/g0;-><init>(LC9/d0;LC9/S;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public Z0(LC9/d0;)LC9/g0;
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC9/g0;

    .line 7
    .line 8
    invoke-virtual {p0}, LC9/g0;->H()LC9/S;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p1, p0}, LC9/g0;-><init>(LC9/d0;LC9/S;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[@EnhancedForWarnings("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LC9/g0;->H()LC9/S;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, ")] "

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LC9/g0;->X0()LC9/d0;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method
