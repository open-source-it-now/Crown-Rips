.class public final LU8/z;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lo9/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU8/z$a;
    }
.end annotation


# static fields
.field public static final a:LU8/z$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LU8/z$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LU8/z$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LU8/z;->a:LU8/z$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final c(LL8/a;LL8/a;LL8/e;)Z
    .locals 6

    .line 1
    instance-of p0, p1, LL8/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_9

    .line 5
    .line 6
    instance-of p0, p2, LL8/z;

    .line 7
    .line 8
    if-eqz p0, :cond_9

    .line 9
    .line 10
    invoke-static {p2}, LI8/i;->h0(LL8/m;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    sget-object p0, LU8/i;->o:LU8/i;

    .line 19
    .line 20
    check-cast p2, LL8/z;

    .line 21
    .line 22
    invoke-interface {p2}, LL8/J;->getName()Lk9/f;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "getName(...)"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, LU8/i;->n(Lk9/f;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_1

    .line 36
    .line 37
    sget-object p0, LU8/U;->a:LU8/U$a;

    .line 38
    .line 39
    invoke-interface {p2}, LL8/J;->getName()Lk9/f;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, LU8/U$a;->k(Lk9/f;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_1

    .line 51
    .line 52
    return v0

    .line 53
    :cond_1
    move-object p0, p1

    .line 54
    check-cast p0, LL8/b;

    .line 55
    .line 56
    invoke-static {p0}, LU8/T;->j(LL8/b;)LL8/b;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    instance-of v1, p1, LL8/z;

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    move-object v3, p1

    .line 66
    check-cast v3, LL8/z;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move-object v3, v2

    .line 70
    :goto_0
    const/4 v4, 0x1

    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    invoke-interface {p2}, LL8/z;->t0()Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    invoke-interface {v3}, LL8/z;->t0()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-ne v5, v3, :cond_3

    .line 82
    .line 83
    move v3, v4

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    move v3, v0

    .line 86
    :goto_1
    if-nez v3, :cond_5

    .line 87
    .line 88
    if-eqz p0, :cond_4

    .line 89
    .line 90
    invoke-interface {p2}, LL8/z;->t0()Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-nez v3, :cond_5

    .line 95
    .line 96
    :cond_4
    return v4

    .line 97
    :cond_5
    instance-of v3, p3, LW8/c;

    .line 98
    .line 99
    if-eqz v3, :cond_9

    .line 100
    .line 101
    invoke-interface {p2}, LL8/z;->a0()LL8/z;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    if-eqz v3, :cond_6

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    if-eqz p0, :cond_9

    .line 109
    .line 110
    invoke-static {p3, p0}, LU8/T;->l(LL8/e;LL8/a;)Z

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    if-eqz p3, :cond_7

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_7
    instance-of p3, p0, LL8/z;

    .line 118
    .line 119
    if-eqz p3, :cond_8

    .line 120
    .line 121
    if-eqz v1, :cond_8

    .line 122
    .line 123
    check-cast p0, LL8/z;

    .line 124
    .line 125
    invoke-static {p0}, LU8/i;->l(LL8/z;)LL8/z;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    if-eqz p0, :cond_8

    .line 130
    .line 131
    const/4 p0, 0x2

    .line 132
    invoke-static {p2, v0, v0, p0, v2}, Ld9/C;->c(LL8/z;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    check-cast p1, LL8/z;

    .line 137
    .line 138
    invoke-interface {p1}, LL8/z;->a()LL8/z;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    const-string p3, "getOriginal(...)"

    .line 143
    .line 144
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-static {p1, v0, v0, p0, v2}, Ld9/C;->c(LL8/z;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    if-eqz p0, :cond_8

    .line 156
    .line 157
    return v0

    .line 158
    :cond_8
    return v4

    .line 159
    :cond_9
    :goto_2
    return v0
.end method


# virtual methods
.method public a()Lo9/j$a;
    .locals 0

    .line 1
    sget-object p0, Lo9/j$a;->a:Lo9/j$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(LL8/a;LL8/a;LL8/e;)Lo9/j$b;
    .locals 1

    .line 1
    const-string v0, "superDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "subDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2, p3}, LU8/z;->c(LL8/a;LL8/a;LL8/e;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Lo9/j$b;->b:Lo9/j$b;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, LU8/z;->a:LU8/z$a;

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, LU8/z$a;->a(LL8/a;LL8/a;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    sget-object p0, Lo9/j$b;->b:Lo9/j$b;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 32
    .line 33
    return-object p0
.end method
