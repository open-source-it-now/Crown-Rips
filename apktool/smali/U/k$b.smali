.class final LU/k$b;
.super LU/z;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private c:Ljava/util/List;

.field final synthetic d:LU/k;


# direct methods
.method public constructor <init>(LU/k;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "initTasksList"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LU/k$b;->d:LU/k;

    .line 7
    .line 8
    invoke-direct {p0}, LU/z;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->T0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, LU/k$b;->c:Ljava/util/List;

    .line 16
    .line 17
    return-void
.end method

.method public static final synthetic d(LU/k$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k$b;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LU/k$b;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU/k$b;->c:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method protected b(Lo8/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, LU/k$b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LU/k$b$a;

    .line 7
    .line 8
    iget v1, v0, LU/k$b$a;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LU/k$b$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/k$b$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LU/k$b$a;-><init>(LU/k$b;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LU/k$b$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/k$b$a;->d:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, LU/k$b$a;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, LU/k$b;

    .line 44
    .line 45
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LU/k$b$a;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, LU/k$b;

    .line 60
    .line 61
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_3
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, LU/k$b;->c:Ljava/util/List;

    .line 69
    .line 70
    if-eqz p1, :cond_6

    .line 71
    .line 72
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    iget-object p1, p0, LU/k$b;->d:LU/k;

    .line 83
    .line 84
    invoke-static {p1}, LU/k;->c(LU/k;)LU/t;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v2, LU/k$b$b;

    .line 89
    .line 90
    iget-object v4, p0, LU/k$b;->d:LU/k;

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    invoke-direct {v2, v4, p0, v5}, LU/k$b$b;-><init>(LU/k;LU/k$b;Lo8/c;)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v0, LU/k$b$a;->a:Ljava/lang/Object;

    .line 97
    .line 98
    iput v3, v0, LU/k$b$a;->d:I

    .line 99
    .line 100
    invoke-interface {p1, v2, v0}, LU/t;->d(Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-ne p1, v1, :cond_5

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_5
    :goto_1
    check-cast p1, LU/f;

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    :goto_2
    iget-object p1, p0, LU/k$b;->d:LU/k;

    .line 111
    .line 112
    iput-object p0, v0, LU/k$b$a;->a:Ljava/lang/Object;

    .line 113
    .line 114
    iput v4, v0, LU/k$b$a;->d:I

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    invoke-static {p1, v2, v0}, LU/k;->n(LU/k;ZLo8/c;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-ne p1, v1, :cond_7

    .line 122
    .line 123
    :goto_3
    return-object v1

    .line 124
    :cond_7
    :goto_4
    check-cast p1, LU/f;

    .line 125
    .line 126
    :goto_5
    iget-object p0, p0, LU/k$b;->d:LU/k;

    .line 127
    .line 128
    invoke-static {p0}, LU/k;->d(LU/k;)LU/l;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0, p1}, LU/l;->c(LU/D;)LU/D;

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0
.end method
