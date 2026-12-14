.class public final Lc9/j;
.super LC9/A;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LC9/a0;


# instance fields
.field private final b:LC9/d0;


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
    invoke-direct {p0}, LC9/A;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lc9/j;->b:LC9/d0;

    .line 10
    .line 11
    return-void
.end method

.method private final X0(LC9/d0;)LC9/d0;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, LC9/d0;->S0(Z)LC9/d0;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    invoke-static {p1}, LH9/d;->y(LC9/S;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance p1, Lc9/j;

    .line 14
    .line 15
    invoke-direct {p1, p0}, Lc9/j;-><init>(LC9/d0;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method


# virtual methods
.method public M0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public bridge synthetic P0(Z)LC9/M0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc9/j;->S0(Z)LC9/d0;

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
    invoke-virtual {p0, p1}, Lc9/j;->Y0(LC9/r0;)Lc9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public S0(Z)LC9/d0;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lc9/j;->U0()LC9/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, LC9/d0;->S0(Z)LC9/d0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :cond_0
    return-object p0
.end method

.method public bridge synthetic T0(LC9/r0;)LC9/d0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc9/j;->Y0(LC9/r0;)Lc9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected U0()LC9/d0;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/j;->b:LC9/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic W0(LC9/d0;)LC9/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc9/j;->Z0(LC9/d0;)Lc9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public Y0(LC9/r0;)Lc9/j;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lc9/j;

    .line 7
    .line 8
    invoke-virtual {p0}, Lc9/j;->U0()LC9/d0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, LC9/d0;->T0(LC9/r0;)LC9/d0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Lc9/j;-><init>(LC9/d0;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public Z0(LC9/d0;)Lc9/j;
    .locals 0

    .line 1
    const-string p0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lc9/j;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lc9/j;-><init>(LC9/d0;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public x(LC9/S;)LC9/S;
    .locals 2

    .line 1
    const-string v0, "replacement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC9/S;->O0()LC9/M0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, LH9/d;->y(LC9/S;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, LC9/J0;->l(LC9/S;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    instance-of v0, p1, LC9/d0;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    check-cast p1, LC9/d0;

    .line 28
    .line 29
    invoke-direct {p0, p1}, Lc9/j;->X0(LC9/d0;)LC9/d0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_1
    instance-of v0, p1, LC9/I;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    move-object v0, p1

    .line 39
    check-cast v0, LC9/I;

    .line 40
    .line 41
    invoke-virtual {v0}, LC9/I;->T0()LC9/d0;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {p0, v1}, Lc9/j;->X0(LC9/d0;)LC9/d0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0}, LC9/I;->U0()LC9/d0;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-direct {p0, v0}, Lc9/j;->X0(LC9/d0;)LC9/d0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {v1, p0}, LC9/V;->e(LC9/d0;LC9/d0;)LC9/M0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {p1}, LC9/L0;->a(LC9/S;)LC9/S;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p0, p1}, LC9/L0;->d(LC9/M0;LC9/S;)LC9/M0;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :cond_2
    new-instance p0, Ll8/k;

    .line 71
    .line 72
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 73
    .line 74
    .line 75
    throw p0
.end method

.method public y0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
