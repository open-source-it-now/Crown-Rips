.class public final LZ8/g;
.super LC9/F;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ8/g$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LC9/F;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LL8/m0;LC9/G;LC9/A0;LC9/S;)LC9/B0;
    .locals 1

    .line 1
    const-string v0, "parameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeAttr"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "typeParameterUpperBoundEraser"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "erasedUpperBound"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of v0, p2, LZ8/a;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-super {p0, p1, p2, p3, p4}, LC9/F;->a(LL8/m0;LC9/G;LC9/A0;LC9/S;)LC9/B0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    check-cast p2, LZ8/a;

    .line 31
    .line 32
    invoke-virtual {p2}, LZ8/a;->i()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    sget-object p0, LZ8/c;->a:LZ8/c;

    .line 40
    .line 41
    invoke-virtual {p2, p0}, LZ8/a;->l(LZ8/c;)LZ8/a;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    :goto_0
    invoke-virtual {p2}, LZ8/a;->g()LZ8/c;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sget-object p3, LZ8/g$a;->a:[I

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    aget p0, p3, p0

    .line 56
    .line 57
    const/4 p3, 0x1

    .line 58
    if-eq p0, p3, :cond_6

    .line 59
    .line 60
    const/4 p3, 0x2

    .line 61
    if-eq p0, p3, :cond_3

    .line 62
    .line 63
    const/4 p3, 0x3

    .line 64
    if-ne p0, p3, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    new-instance p0, Ll8/k;

    .line 68
    .line 69
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_3
    :goto_1
    invoke-interface {p1}, LL8/m0;->n()LC9/N0;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, LC9/N0;->b()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_4

    .line 82
    .line 83
    new-instance p0, LC9/D0;

    .line 84
    .line 85
    sget-object p2, LC9/N0;->e:LC9/N0;

    .line 86
    .line 87
    invoke-static {p1}, Ls9/e;->m(LL8/m;)LI8/i;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, LI8/i;->I()LC9/d0;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-direct {p0, p2, p1}, LC9/D0;-><init>(LC9/N0;LC9/S;)V

    .line 96
    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_4
    invoke-virtual {p4}, LC9/S;->L0()LC9/v0;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-interface {p0}, LC9/v0;->getParameters()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    const-string p3, "getParameters(...)"

    .line 108
    .line 109
    invoke-static {p0, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-nez p0, :cond_5

    .line 117
    .line 118
    new-instance p0, LC9/D0;

    .line 119
    .line 120
    sget-object p1, LC9/N0;->i:LC9/N0;

    .line 121
    .line 122
    invoke-direct {p0, p1, p4}, LC9/D0;-><init>(LC9/N0;LC9/S;)V

    .line 123
    .line 124
    .line 125
    return-object p0

    .line 126
    :cond_5
    invoke-static {p1, p2}, LC9/J0;->t(LL8/m0;LC9/G;)LC9/B0;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    return-object p0

    .line 134
    :cond_6
    new-instance p0, LC9/D0;

    .line 135
    .line 136
    sget-object p1, LC9/N0;->e:LC9/N0;

    .line 137
    .line 138
    invoke-direct {p0, p1, p4}, LC9/D0;-><init>(LC9/N0;LC9/S;)V

    .line 139
    .line 140
    .line 141
    return-object p0
.end method
