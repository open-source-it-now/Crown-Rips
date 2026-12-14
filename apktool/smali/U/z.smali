.class public abstract LU/z;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LY9/a;

.field private final b:LP9/x;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v1, v2}, LY9/g;->b(ZILjava/lang/Object;)LY9/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, LU/z;->a:LY9/a;

    .line 12
    .line 13
    invoke-static {v2, v1, v2}, LP9/z;->b(LP9/B0;ILjava/lang/Object;)LP9/x;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LU/z;->b:LP9/x;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU/z;->b:LP9/x;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LP9/W;->await(Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method protected abstract b(Lo8/c;)Ljava/lang/Object;
.end method

.method public final c(Lo8/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p1, LU/z$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LU/z$a;

    .line 7
    .line 8
    iget v1, v0, LU/z$a;->e:I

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
    iput v1, v0, LU/z$a;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LU/z$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LU/z$a;-><init>(LU/z;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LU/z$a;->c:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LU/z$a;->e:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v4, :cond_2

    .line 39
    .line 40
    if-ne v2, v3, :cond_1

    .line 41
    .line 42
    iget-object p0, v0, LU/z$a;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, LY9/a;

    .line 45
    .line 46
    iget-object v0, v0, LU/z$a;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, LU/z;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_3

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    goto :goto_4

    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    iget-object p0, v0, LU/z$a;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, LY9/a;

    .line 67
    .line 68
    iget-object v2, v0, LU/z$a;->a:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v2, LU/z;

    .line 71
    .line 72
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    move-object p1, p0

    .line 76
    move-object p0, v2

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, LU/z;->b:LP9/x;

    .line 82
    .line 83
    invoke-interface {p1}, LP9/B0;->isCompleted()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_4
    iget-object p1, p0, LU/z;->a:LY9/a;

    .line 93
    .line 94
    iput-object p0, v0, LU/z$a;->a:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object p1, v0, LU/z$a;->b:Ljava/lang/Object;

    .line 97
    .line 98
    iput v4, v0, LU/z$a;->e:I

    .line 99
    .line 100
    invoke-interface {p1, v5, v0}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-ne v2, v1, :cond_5

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_5
    :goto_1
    :try_start_1
    iget-object v2, p0, LU/z;->b:LP9/x;

    .line 108
    .line 109
    invoke-interface {v2}, LP9/B0;->isCompleted()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_6

    .line 114
    .line 115
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 116
    .line 117
    invoke-interface {p1, v5}, LY9/a;->c(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-object p0

    .line 121
    :catchall_1
    move-exception p0

    .line 122
    move-object v6, p1

    .line 123
    move-object p1, p0

    .line 124
    move-object p0, v6

    .line 125
    goto :goto_4

    .line 126
    :cond_6
    :try_start_2
    iput-object p0, v0, LU/z$a;->a:Ljava/lang/Object;

    .line 127
    .line 128
    iput-object p1, v0, LU/z$a;->b:Ljava/lang/Object;

    .line 129
    .line 130
    iput v3, v0, LU/z$a;->e:I

    .line 131
    .line 132
    invoke-virtual {p0, v0}, LU/z;->b(Lo8/c;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 136
    if-ne v0, v1, :cond_7

    .line 137
    .line 138
    :goto_2
    return-object v1

    .line 139
    :cond_7
    move-object v0, p0

    .line 140
    move-object p0, p1

    .line 141
    :goto_3
    :try_start_3
    iget-object p1, v0, LU/z;->b:LP9/x;

    .line 142
    .line 143
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    invoke-interface {p1, v0}, LP9/x;->A(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 146
    .line 147
    .line 148
    invoke-interface {p0, v5}, LY9/a;->c(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    return-object v0

    .line 152
    :goto_4
    invoke-interface {p0, v5}, LY9/a;->c(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    throw p1
.end method
