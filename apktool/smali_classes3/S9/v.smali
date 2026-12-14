.class final LS9/v;
.super LT9/b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/n;
.implements LS9/b;
.implements LT9/k;


# static fields
.field private static final synthetic e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _state$volatile:Ljava/lang/Object;

.field private d:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_state$volatile"

    .line 4
    .line 5
    const-class v2, LS9/v;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LS9/v;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LT9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS9/v;->_state$volatile:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic o()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
    .locals 1

    .line 1
    sget-object v0, LS9/v;->e:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    return-object v0
.end method

.method private final p(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, LS9/v;->o()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_3

    .line 23
    :cond_0
    :try_start_1
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    const/4 v0, 0x1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return v0

    .line 32
    :cond_1
    :try_start_2
    invoke-static {}, LS9/v;->o()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, p0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget p1, p0, LS9/v;->d:I

    .line 40
    .line 41
    and-int/lit8 p2, p1, 0x1

    .line 42
    .line 43
    if-nez p2, :cond_5

    .line 44
    .line 45
    add-int/2addr p1, v0

    .line 46
    iput p1, p0, LS9/v;->d:I

    .line 47
    .line 48
    invoke-virtual {p0}, LT9/b;->l()[LT9/d;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    .line 54
    monitor-exit p0

    .line 55
    :goto_0
    check-cast p2, [LS9/x;

    .line 56
    .line 57
    if-eqz p2, :cond_3

    .line 58
    .line 59
    array-length v2, p2

    .line 60
    move v3, v1

    .line 61
    :goto_1
    if-ge v3, v2, :cond_3

    .line 62
    .line 63
    aget-object v4, p2, v3

    .line 64
    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    invoke-virtual {v4}, LS9/x;->g()V

    .line 68
    .line 69
    .line 70
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    monitor-enter p0

    .line 74
    :try_start_3
    iget p2, p0, LS9/v;->d:I

    .line 75
    .line 76
    if-ne p2, p1, :cond_4

    .line 77
    .line 78
    add-int/2addr p1, v0

    .line 79
    iput p1, p0, LS9/v;->d:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 80
    .line 81
    monitor-exit p0

    .line 82
    return v0

    .line 83
    :catchall_1
    move-exception p1

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    :try_start_4
    invoke-virtual {p0}, LT9/b;->l()[LT9/d;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 90
    .line 91
    monitor-exit p0

    .line 92
    move v5, p2

    .line 93
    move-object p2, p1

    .line 94
    move p1, v5

    .line 95
    goto :goto_0

    .line 96
    :goto_2
    monitor-exit p0

    .line 97
    throw p1

    .line 98
    :cond_5
    add-int/lit8 p1, p1, 0x2

    .line 99
    .line 100
    :try_start_5
    iput p1, p0, LS9/v;->d:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 101
    .line 102
    monitor-exit p0

    .line 103
    return v0

    .line 104
    :goto_3
    monitor-exit p0

    .line 105
    throw p1
.end method


# virtual methods
.method public a(LS9/c;Lo8/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p2, LS9/v$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LS9/v$a;

    .line 7
    .line 8
    iget v1, v0, LS9/v$a;->n:I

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
    iput v1, v0, LS9/v$a;->n:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LS9/v$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LS9/v$a;-><init>(LS9/v;Lo8/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LS9/v$a;->f:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, LS9/v$a;->n:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x3

    .line 35
    const/4 v5, 0x2

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    if-eq v2, p0, :cond_3

    .line 40
    .line 41
    if-eq v2, v5, :cond_2

    .line 42
    .line 43
    if-ne v2, v4, :cond_1

    .line 44
    .line 45
    iget-object p0, v0, LS9/v$a;->e:Ljava/lang/Object;

    .line 46
    .line 47
    iget-object p1, v0, LS9/v$a;->d:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, LP9/B0;

    .line 50
    .line 51
    iget-object v2, v0, LS9/v$a;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v2, LS9/x;

    .line 54
    .line 55
    iget-object v6, v0, LS9/v$a;->b:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v6, LS9/c;

    .line 58
    .line 59
    iget-object v7, v0, LS9/v$a;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v7, LS9/v;

    .line 62
    .line 63
    :try_start_0
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :catchall_0
    move-exception p0

    .line 68
    goto/16 :goto_6

    .line 69
    .line 70
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 73
    .line 74
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_2
    iget-object p0, v0, LS9/v$a;->e:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object p1, v0, LS9/v$a;->d:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p1, LP9/B0;

    .line 83
    .line 84
    iget-object v2, v0, LS9/v$a;->c:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v2, LS9/x;

    .line 87
    .line 88
    iget-object v6, v0, LS9/v$a;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v6, LS9/c;

    .line 91
    .line 92
    iget-object v7, v0, LS9/v$a;->a:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v7, LS9/v;

    .line 95
    .line 96
    :try_start_1
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    .line 98
    .line 99
    goto/16 :goto_4

    .line 100
    .line 101
    :cond_3
    iget-object p0, v0, LS9/v$a;->c:Ljava/lang/Object;

    .line 102
    .line 103
    move-object v2, p0

    .line 104
    check-cast v2, LS9/x;

    .line 105
    .line 106
    iget-object p0, v0, LS9/v$a;->b:Ljava/lang/Object;

    .line 107
    .line 108
    move-object p1, p0

    .line 109
    check-cast p1, LS9/c;

    .line 110
    .line 111
    iget-object p0, v0, LS9/v$a;->a:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast p0, LS9/v;

    .line 114
    .line 115
    :try_start_2
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :catchall_1
    move-exception p1

    .line 120
    move-object v7, p0

    .line 121
    move-object p0, p1

    .line 122
    goto/16 :goto_6

    .line 123
    .line 124
    :cond_4
    invoke-static {p2}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, LT9/b;->g()LT9/d;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    check-cast p2, LS9/x;

    .line 132
    .line 133
    move-object v2, p2

    .line 134
    :goto_1
    :try_start_3
    invoke-interface {v0}, Lo8/c;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    sget-object v6, LP9/B0;->j:LP9/B0$b;

    .line 139
    .line 140
    invoke-interface {p2, v6}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$b;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    check-cast p2, LP9/B0;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 145
    .line 146
    move-object v7, p0

    .line 147
    move-object v6, p1

    .line 148
    move-object p1, p2

    .line 149
    move-object p0, v3

    .line 150
    :cond_5
    :goto_2
    :try_start_4
    invoke-static {}, LS9/v;->o()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p2, v7}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-eqz p1, :cond_6

    .line 159
    .line 160
    invoke-static {p1}, LP9/E0;->h(LP9/B0;)V

    .line 161
    .line 162
    .line 163
    :cond_6
    if-eqz p0, :cond_7

    .line 164
    .line 165
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    if-nez v8, :cond_a

    .line 170
    .line 171
    :cond_7
    sget-object p0, LT9/m;->a:LU9/E;

    .line 172
    .line 173
    if-ne p2, p0, :cond_8

    .line 174
    .line 175
    move-object p0, v3

    .line 176
    goto :goto_3

    .line 177
    :cond_8
    move-object p0, p2

    .line 178
    :goto_3
    iput-object v7, v0, LS9/v$a;->a:Ljava/lang/Object;

    .line 179
    .line 180
    iput-object v6, v0, LS9/v$a;->b:Ljava/lang/Object;

    .line 181
    .line 182
    iput-object v2, v0, LS9/v$a;->c:Ljava/lang/Object;

    .line 183
    .line 184
    iput-object p1, v0, LS9/v$a;->d:Ljava/lang/Object;

    .line 185
    .line 186
    iput-object p2, v0, LS9/v$a;->e:Ljava/lang/Object;

    .line 187
    .line 188
    iput v5, v0, LS9/v$a;->n:I

    .line 189
    .line 190
    invoke-interface {v6, p0, v0}, LS9/c;->b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    if-ne p0, v1, :cond_9

    .line 195
    .line 196
    goto :goto_5

    .line 197
    :cond_9
    move-object p0, p2

    .line 198
    :cond_a
    :goto_4
    invoke-virtual {v2}, LS9/x;->h()Z

    .line 199
    .line 200
    .line 201
    move-result p2

    .line 202
    if-nez p2, :cond_5

    .line 203
    .line 204
    iput-object v7, v0, LS9/v$a;->a:Ljava/lang/Object;

    .line 205
    .line 206
    iput-object v6, v0, LS9/v$a;->b:Ljava/lang/Object;

    .line 207
    .line 208
    iput-object v2, v0, LS9/v$a;->c:Ljava/lang/Object;

    .line 209
    .line 210
    iput-object p1, v0, LS9/v$a;->d:Ljava/lang/Object;

    .line 211
    .line 212
    iput-object p0, v0, LS9/v$a;->e:Ljava/lang/Object;

    .line 213
    .line 214
    iput v4, v0, LS9/v$a;->n:I

    .line 215
    .line 216
    invoke-virtual {v2, v0}, LS9/x;->e(Lo8/c;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 220
    if-ne p2, v1, :cond_5

    .line 221
    .line 222
    :goto_5
    return-object v1

    .line 223
    :goto_6
    invoke-virtual {v7, v2}, LT9/b;->j(LT9/d;)V

    .line 224
    .line 225
    .line 226
    throw p0
.end method

.method public b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LS9/v;->setValue(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method public c(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LT9/m;->a:LU9/E;

    .line 4
    .line 5
    :cond_0
    if-nez p2, :cond_1

    .line 6
    .line 7
    sget-object p2, LT9/m;->a:LU9/E;

    .line 8
    .line 9
    :cond_1
    invoke-direct {p0, p1, p2}, LS9/v;->p(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public d(Lkotlin/coroutines/CoroutineContext;ILR9/a;)LS9/b;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LS9/w;->d(LS9/u;Lkotlin/coroutines/CoroutineContext;ILR9/a;)LS9/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, LT9/m;->a:LU9/E;

    .line 2
    .line 3
    invoke-static {}, LS9/v;->o()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    :cond_0
    return-object p0
.end method

.method public bridge synthetic h()LT9/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/v;->m()LS9/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic i(I)[LT9/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LS9/v;->n(I)[LS9/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected m()LS9/x;
    .locals 0

    .line 1
    new-instance p0, LS9/x;

    .line 2
    .line 3
    invoke-direct {p0}, LS9/x;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method protected n(I)[LS9/x;
    .locals 0

    .line 1
    new-array p0, p1, [LS9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public setValue(Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LT9/m;->a:LU9/E;

    .line 4
    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, v0, p1}, LS9/v;->p(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method
