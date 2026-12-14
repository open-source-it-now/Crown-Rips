.class public LF8/j;
.super LO8/o;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LF8/d0;


# direct methods
.method public constructor <init>(LF8/d0;)V
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LO8/o;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LF8/j;->a:LF8/d0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic e(LL8/Z;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p2, Lkotlin/Unit;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LF8/j;->q(LL8/Z;Lkotlin/Unit;)LF8/A;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic i(LL8/z;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p2, Lkotlin/Unit;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LF8/j;->p(LL8/z;Lkotlin/Unit;)LF8/A;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public p(LL8/z;Lkotlin/Unit;)LF8/A;
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "data"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, LF8/i0;

    .line 12
    .line 13
    iget-object p0, p0, LF8/j;->a:LF8/d0;

    .line 14
    .line 15
    invoke-direct {p2, p0, p1}, LF8/i0;-><init>(LF8/d0;LL8/z;)V

    .line 16
    .line 17
    .line 18
    return-object p2
.end method

.method public q(LL8/Z;Lkotlin/Unit;)LF8/A;
    .locals 3

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "data"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, LL8/a;->b0()LL8/c0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    move p2, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p2, v0

    .line 22
    :goto_0
    invoke-interface {p1}, LL8/a;->h0()LL8/c0;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    move v0, v1

    .line 29
    :cond_1
    add-int/2addr p2, v0

    .line 30
    invoke-interface {p1}, LL8/u0;->f0()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v2, 0x2

    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    if-eqz p2, :cond_3

    .line 38
    .line 39
    if-eq p2, v1, :cond_2

    .line 40
    .line 41
    if-ne p2, v2, :cond_5

    .line 42
    .line 43
    new-instance p2, LF8/o0;

    .line 44
    .line 45
    iget-object p0, p0, LF8/j;->a:LF8/d0;

    .line 46
    .line 47
    invoke-direct {p2, p0, p1}, LF8/o0;-><init>(LF8/d0;LL8/Z;)V

    .line 48
    .line 49
    .line 50
    return-object p2

    .line 51
    :cond_2
    new-instance p2, LF8/m0;

    .line 52
    .line 53
    iget-object p0, p0, LF8/j;->a:LF8/d0;

    .line 54
    .line 55
    invoke-direct {p2, p0, p1}, LF8/m0;-><init>(LF8/d0;LL8/Z;)V

    .line 56
    .line 57
    .line 58
    return-object p2

    .line 59
    :cond_3
    new-instance p2, LF8/k0;

    .line 60
    .line 61
    iget-object p0, p0, LF8/j;->a:LF8/d0;

    .line 62
    .line 63
    invoke-direct {p2, p0, p1}, LF8/k0;-><init>(LF8/d0;LL8/Z;)V

    .line 64
    .line 65
    .line 66
    return-object p2

    .line 67
    :cond_4
    if-eqz p2, :cond_7

    .line 68
    .line 69
    if-eq p2, v1, :cond_6

    .line 70
    .line 71
    if-ne p2, v2, :cond_5

    .line 72
    .line 73
    new-instance p2, LF8/H0;

    .line 74
    .line 75
    iget-object p0, p0, LF8/j;->a:LF8/d0;

    .line 76
    .line 77
    invoke-direct {p2, p0, p1}, LF8/H0;-><init>(LF8/d0;LL8/Z;)V

    .line 78
    .line 79
    .line 80
    return-object p2

    .line 81
    :cond_5
    new-instance p0, LF8/Y0;

    .line 82
    .line 83
    new-instance p2, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v0, "Unsupported property: "

    .line 89
    .line 90
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-direct {p0, p1}, LF8/Y0;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p0

    .line 104
    :cond_6
    new-instance p2, LF8/E0;

    .line 105
    .line 106
    iget-object p0, p0, LF8/j;->a:LF8/d0;

    .line 107
    .line 108
    invoke-direct {p2, p0, p1}, LF8/E0;-><init>(LF8/d0;LL8/Z;)V

    .line 109
    .line 110
    .line 111
    return-object p2

    .line 112
    :cond_7
    new-instance p2, LF8/B0;

    .line 113
    .line 114
    iget-object p0, p0, LF8/j;->a:LF8/d0;

    .line 115
    .line 116
    invoke-direct {p2, p0, p1}, LF8/B0;-><init>(LF8/d0;LL8/Z;)V

    .line 117
    .line 118
    .line 119
    return-object p2
.end method
