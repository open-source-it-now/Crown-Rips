.class public abstract LN2/a;
.super LS1/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final h:Lcom/facebook/imagepipeline/producers/i0;

.field private final i:LT2/d;


# direct methods
.method protected constructor <init>(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)V
    .locals 3

    .line 1
    const-string v0, "producer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "settableProducerContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "requestListener"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, LS1/a;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, LN2/a;->h:Lcom/facebook/imagepipeline/producers/i0;

    .line 20
    .line 21
    iput-object p3, p0, LN2/a;->i:LT2/d;

    .line 22
    .line 23
    invoke-static {}, LY2/b;->d()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const-string v1, "AbstractProducerToDataSourceAdapter()->produceResult"

    .line 28
    .line 29
    const-string v2, "AbstractProducerToDataSourceAdapter()->onRequestStart"

    .line 30
    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/facebook/imagepipeline/producers/e;->getExtras()Ljava/util/Map;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, LS1/a;->n(Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, LY2/b;->d()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    invoke-interface {p3, p2}, LT2/d;->b(Lcom/facebook/imagepipeline/producers/b0;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-static {v2}, LY2/b;->a(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :try_start_0
    invoke-interface {p3, p2}, LT2/d;->b(Lcom/facebook/imagepipeline/producers/b0;)V

    .line 54
    .line 55
    .line 56
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 57
    .line 58
    invoke-static {}, LY2/b;->b()V

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-static {}, LY2/b;->d()Z

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    if-nez p3, :cond_1

    .line 66
    .line 67
    invoke-direct {p0}, LN2/a;->z()Lcom/facebook/imagepipeline/producers/n;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-interface {p1, p0, p2}, Lcom/facebook/imagepipeline/producers/a0;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    invoke-static {v1}, LY2/b;->a(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :try_start_1
    invoke-direct {p0}, LN2/a;->z()Lcom/facebook/imagepipeline/producers/n;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-interface {p1, p0, p2}, Lcom/facebook/imagepipeline/producers/a0;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    .line 87
    invoke-static {}, LY2/b;->b()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :catchall_0
    move-exception p0

    .line 92
    invoke-static {}, LY2/b;->b()V

    .line 93
    .line 94
    .line 95
    throw p0

    .line 96
    :catchall_1
    move-exception p0

    .line 97
    invoke-static {}, LY2/b;->b()V

    .line 98
    .line 99
    .line 100
    throw p0

    .line 101
    :cond_2
    const-string v0, "AbstractProducerToDataSourceAdapter()"

    .line 102
    .line 103
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :try_start_2
    invoke-virtual {p2}, Lcom/facebook/imagepipeline/producers/e;->getExtras()Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p0, v0}, LS1/a;->n(Ljava/util/Map;)V

    .line 111
    .line 112
    .line 113
    invoke-static {}, LY2/b;->d()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_3

    .line 118
    .line 119
    invoke-interface {p3, p2}, LT2/d;->b(Lcom/facebook/imagepipeline/producers/b0;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    invoke-static {v2}, LY2/b;->a(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 124
    .line 125
    .line 126
    :try_start_3
    invoke-interface {p3, p2}, LT2/d;->b(Lcom/facebook/imagepipeline/producers/b0;)V

    .line 127
    .line 128
    .line 129
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 130
    .line 131
    :try_start_4
    invoke-static {}, LY2/b;->b()V

    .line 132
    .line 133
    .line 134
    :goto_1
    invoke-static {}, LY2/b;->d()Z

    .line 135
    .line 136
    .line 137
    move-result p3

    .line 138
    if-nez p3, :cond_4

    .line 139
    .line 140
    invoke-direct {p0}, LN2/a;->z()Lcom/facebook/imagepipeline/producers/n;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-interface {p1, p0, p2}, Lcom/facebook/imagepipeline/producers/a0;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_4
    invoke-static {v1}, LY2/b;->a(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 149
    .line 150
    .line 151
    :try_start_5
    invoke-direct {p0}, LN2/a;->z()Lcom/facebook/imagepipeline/producers/n;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-interface {p1, p0, p2}, Lcom/facebook/imagepipeline/producers/a0;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V

    .line 156
    .line 157
    .line 158
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 159
    .line 160
    :try_start_6
    invoke-static {}, LY2/b;->b()V

    .line 161
    .line 162
    .line 163
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 164
    .line 165
    invoke-static {}, LY2/b;->b()V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :catchall_2
    move-exception p0

    .line 170
    :try_start_7
    invoke-static {}, LY2/b;->b()V

    .line 171
    .line 172
    .line 173
    throw p0

    .line 174
    :catchall_3
    move-exception p0

    .line 175
    invoke-static {}, LY2/b;->b()V

    .line 176
    .line 177
    .line 178
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 179
    :catchall_4
    move-exception p0

    .line 180
    invoke-static {}, LY2/b;->b()V

    .line 181
    .line 182
    .line 183
    throw p0
.end method

.method private final declared-synchronized C()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LS1/a;->j()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    invoke-static {v0}, LI1/k;->i(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method

.method private final D(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LN2/a;->h:Lcom/facebook/imagepipeline/producers/i0;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LN2/a;->A(Lcom/facebook/imagepipeline/producers/b0;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-super {p0, p1, v0}, LS1/a;->p(Ljava/lang/Throwable;Ljava/util/Map;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LN2/a;->i:LT2/d;

    .line 14
    .line 15
    iget-object p0, p0, LN2/a;->h:Lcom/facebook/imagepipeline/producers/i0;

    .line 16
    .line 17
    invoke-interface {v0, p0, p1}, LT2/d;->h(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public static final synthetic w(LN2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LN2/a;->C()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic x(LN2/a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LN2/a;->D(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic y(LN2/a;F)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LS1/a;->r(F)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final z()Lcom/facebook/imagepipeline/producers/n;
    .locals 1

    .line 1
    new-instance v0, LN2/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LN2/a$a;-><init>(LN2/a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method protected final A(Lcom/facebook/imagepipeline/producers/b0;)Ljava/util/Map;
    .locals 0

    .line 1
    const-string p0, "producerContext"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lu2/a;->getExtras()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final B()Lcom/facebook/imagepipeline/producers/i0;
    .locals 0

    .line 1
    iget-object p0, p0, LN2/a;->h:Lcom/facebook/imagepipeline/producers/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method protected E(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/b0;)V
    .locals 1

    .line 1
    const-string v0, "producerContext"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p2}, Lcom/facebook/imagepipeline/producers/c;->d(I)Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    invoke-virtual {p0, p3}, LN2/a;->A(Lcom/facebook/imagepipeline/producers/b0;)Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-super {p0, p1, p2, p3}, LS1/a;->t(Ljava/lang/Object;ZLjava/util/Map;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, LN2/a;->i:LT2/d;

    .line 23
    .line 24
    iget-object p0, p0, LN2/a;->h:Lcom/facebook/imagepipeline/producers/i0;

    .line 25
    .line 26
    invoke-interface {p1, p0}, LT2/d;->f(Lcom/facebook/imagepipeline/producers/b0;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public close()Z
    .locals 2

    .line 1
    invoke-super {p0}, LS1/a;->close()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-super {p0}, LS1/a;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LN2/a;->i:LT2/d;

    .line 16
    .line 17
    iget-object v1, p0, LN2/a;->h:Lcom/facebook/imagepipeline/producers/i0;

    .line 18
    .line 19
    invoke-interface {v0, v1}, LT2/d;->i(Lcom/facebook/imagepipeline/producers/b0;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LN2/a;->h:Lcom/facebook/imagepipeline/producers/i0;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/e;->f()V

    .line 25
    .line 26
    .line 27
    :cond_1
    const/4 p0, 0x1

    .line 28
    return p0
.end method
