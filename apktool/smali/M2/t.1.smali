.class public final LM2/t;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM2/t$a;,
        LM2/t$b;
    }
.end annotation


# static fields
.field public static final n:LM2/t$a;

.field private static final o:Ljava/util/concurrent/CancellationException;

.field private static final p:Ljava/util/concurrent/CancellationException;

.field private static final q:Ljava/util/concurrent/CancellationException;


# instance fields
.field private final a:LM2/W;

.field private final b:LI1/n;

.field private final c:LI1/n;

.field private final d:LT2/e;

.field private final e:LT2/d;

.field private final f:LK2/x;

.field private final g:LK2/x;

.field private final h:LK2/k;

.field private final i:Lcom/facebook/imagepipeline/producers/m0;

.field private final j:LI1/n;

.field private final k:Ljava/util/concurrent/atomic/AtomicLong;

.field private final l:LI1/n;

.field private final m:LM2/v;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM2/t$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM2/t$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM2/t;->n:LM2/t$a;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 10
    .line 11
    const-string v1, "Prefetching is not enabled"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, LM2/t;->o:Ljava/util/concurrent/CancellationException;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 19
    .line 20
    const-string v1, "ImageRequest is null"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, LM2/t;->p:Ljava/util/concurrent/CancellationException;

    .line 26
    .line 27
    new-instance v0, Ljava/util/concurrent/CancellationException;

    .line 28
    .line 29
    const-string v1, "Modified URL is null"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LM2/t;->q:Ljava/util/concurrent/CancellationException;

    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>(LM2/W;Ljava/util/Set;Ljava/util/Set;LI1/n;LK2/x;LK2/x;LI1/n;LK2/k;Lcom/facebook/imagepipeline/producers/m0;LI1/n;LI1/n;LD1/a;LM2/v;)V
    .locals 0

    .line 1
    const-string p12, "producerSequenceFactory"

    .line 2
    .line 3
    invoke-static {p1, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p12, "requestListeners"

    .line 7
    .line 8
    invoke-static {p2, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p12, "requestListener2s"

    .line 12
    .line 13
    invoke-static {p3, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p12, "isPrefetchEnabledSupplier"

    .line 17
    .line 18
    invoke-static {p4, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p12, "bitmapMemoryCache"

    .line 22
    .line 23
    invoke-static {p5, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p12, "encodedMemoryCache"

    .line 27
    .line 28
    invoke-static {p6, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p12, "diskCachesStoreSupplier"

    .line 32
    .line 33
    invoke-static {p7, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p12, "cacheKeyFactory"

    .line 37
    .line 38
    invoke-static {p8, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p12, "threadHandoffProducerQueue"

    .line 42
    .line 43
    invoke-static {p9, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p12, "suppressBitmapPrefetchingSupplier"

    .line 47
    .line 48
    invoke-static {p10, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string p12, "lazyDataSource"

    .line 52
    .line 53
    invoke-static {p11, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string p12, "config"

    .line 57
    .line 58
    invoke-static {p13, p12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, LM2/t;->a:LM2/W;

    .line 65
    .line 66
    iput-object p4, p0, LM2/t;->b:LI1/n;

    .line 67
    .line 68
    iput-object p7, p0, LM2/t;->c:LI1/n;

    .line 69
    .line 70
    new-instance p1, LT2/c;

    .line 71
    .line 72
    invoke-direct {p1, p2}, LT2/c;-><init>(Ljava/util/Set;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, LM2/t;->d:LT2/e;

    .line 76
    .line 77
    new-instance p1, LT2/b;

    .line 78
    .line 79
    invoke-direct {p1, p3}, LT2/b;-><init>(Ljava/util/Set;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, LM2/t;->e:LT2/d;

    .line 83
    .line 84
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 85
    .line 86
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object p1, p0, LM2/t;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 90
    .line 91
    iput-object p5, p0, LM2/t;->f:LK2/x;

    .line 92
    .line 93
    iput-object p6, p0, LM2/t;->g:LK2/x;

    .line 94
    .line 95
    iput-object p8, p0, LM2/t;->h:LK2/k;

    .line 96
    .line 97
    iput-object p9, p0, LM2/t;->i:Lcom/facebook/imagepipeline/producers/m0;

    .line 98
    .line 99
    iput-object p10, p0, LM2/t;->j:LI1/n;

    .line 100
    .line 101
    iput-object p11, p0, LM2/t;->l:LI1/n;

    .line 102
    .line 103
    iput-object p13, p0, LM2/t;->m:LM2/v;

    .line 104
    .line 105
    return-void
.end method

.method private final A(Lcom/facebook/imagepipeline/producers/a0;LX2/b;LX2/b$c;Ljava/lang/Object;LT2/e;Ljava/lang/String;)LS1/c;
    .locals 8

    .line 1
    const/4 v7, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    invoke-direct/range {v0 .. v7}, LM2/t;->B(Lcom/facebook/imagepipeline/producers/a0;LX2/b;LX2/b$c;Ljava/lang/Object;LT2/e;Ljava/lang/String;Ljava/util/Map;)LS1/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private final B(Lcom/facebook/imagepipeline/producers/a0;LX2/b;LX2/b$c;Ljava/lang/Object;LT2/e;Ljava/lang/String;Ljava/util/Map;)LS1/c;
    .locals 13

    .line 1
    move-object v2, p2

    .line 2
    move-object/from16 v1, p3

    .line 3
    .line 4
    move-object/from16 v3, p5

    .line 5
    .line 6
    move-object/from16 v12, p7

    .line 7
    .line 8
    invoke-static {}, LY2/b;->d()Z

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    const/4 v5, 0x1

    .line 13
    const/4 v6, 0x0

    .line 14
    const-string v7, "getMax(...)"

    .line 15
    .line 16
    if-nez v4, :cond_2

    .line 17
    .line 18
    move v4, v5

    .line 19
    new-instance v5, Lcom/facebook/imagepipeline/producers/F;

    .line 20
    .line 21
    invoke-virtual {p0, p2, v3}, LM2/t;->q(LX2/b;LT2/e;)LT2/e;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v8, p0, LM2/t;->e:LT2/d;

    .line 26
    .line 27
    invoke-direct {v5, v3, v8}, Lcom/facebook/imagepipeline/producers/F;-><init>(LT2/e;LT2/d;)V

    .line 28
    .line 29
    .line 30
    :try_start_0
    invoke-virtual {p2}, LX2/b;->k()LX2/b$c;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-static {v3, v1}, LX2/b$c;->a(LX2/b$c;LX2/b$c;)LX2/b$c;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    move-object v7, v1

    .line 42
    new-instance v1, Lcom/facebook/imagepipeline/producers/i0;

    .line 43
    .line 44
    invoke-virtual {p0}, LM2/t;->n()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {p2}, LX2/b;->p()Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-nez v8, :cond_1

    .line 53
    .line 54
    invoke-virtual {p2}, LX2/b;->v()Landroid/net/Uri;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    invoke-static {v8}, LQ1/f;->n(Landroid/net/Uri;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-nez v8, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    move v9, v6

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    :goto_0
    move v9, v4

    .line 68
    :goto_1
    invoke-virtual {p2}, LX2/b;->o()LL2/e;

    .line 69
    .line 70
    .line 71
    move-result-object v10

    .line 72
    iget-object v11, p0, LM2/t;->m:LM2/v;

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    move-object/from16 v6, p4

    .line 76
    .line 77
    move-object/from16 v4, p6

    .line 78
    .line 79
    invoke-direct/range {v1 .. v11}, Lcom/facebook/imagepipeline/producers/i0;-><init>(LX2/b;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v12}, Lcom/facebook/imagepipeline/producers/e;->p(Ljava/util/Map;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p1, v1, v5}, LN2/b;->G(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)LS1/c;

    .line 86
    .line 87
    .line 88
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    return-object v0

    .line 90
    :catch_0
    move-exception v0

    .line 91
    invoke-static {v0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    return-object v0

    .line 96
    :cond_2
    move v4, v5

    .line 97
    const-string v5, "ImagePipeline#submitFetchRequest"

    .line 98
    .line 99
    invoke-static {v5}, LY2/b;->a(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :try_start_1
    new-instance v5, Lcom/facebook/imagepipeline/producers/F;

    .line 103
    .line 104
    invoke-virtual {p0, p2, v3}, LM2/t;->q(LX2/b;LT2/e;)LT2/e;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    iget-object v8, p0, LM2/t;->e:LT2/d;

    .line 109
    .line 110
    invoke-direct {v5, v3, v8}, Lcom/facebook/imagepipeline/producers/F;-><init>(LT2/e;LT2/d;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 111
    .line 112
    .line 113
    :try_start_2
    invoke-virtual {p2}, LX2/b;->k()LX2/b$c;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-static {v3, v1}, LX2/b$c;->a(LX2/b$c;LX2/b$c;)LX2/b$c;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    move-object v7, v1

    .line 125
    new-instance v1, Lcom/facebook/imagepipeline/producers/i0;

    .line 126
    .line 127
    invoke-virtual {p0}, LM2/t;->n()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    invoke-virtual {p2}, LX2/b;->p()Z

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    if-nez v8, :cond_4

    .line 136
    .line 137
    invoke-virtual {p2}, LX2/b;->v()Landroid/net/Uri;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    invoke-static {v8}, LQ1/f;->n(Landroid/net/Uri;)Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-nez v8, :cond_3

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_3
    move v9, v6

    .line 149
    goto :goto_3

    .line 150
    :cond_4
    :goto_2
    move v9, v4

    .line 151
    :goto_3
    invoke-virtual {p2}, LX2/b;->o()LL2/e;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    iget-object v11, p0, LM2/t;->m:LM2/v;

    .line 156
    .line 157
    const/4 v8, 0x0

    .line 158
    move-object/from16 v6, p4

    .line 159
    .line 160
    move-object/from16 v4, p6

    .line 161
    .line 162
    invoke-direct/range {v1 .. v11}, Lcom/facebook/imagepipeline/producers/i0;-><init>(LX2/b;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1, v12}, Lcom/facebook/imagepipeline/producers/e;->p(Ljava/util/Map;)V

    .line 166
    .line 167
    .line 168
    invoke-static {p1, v1, v5}, LN2/b;->G(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)LS1/c;

    .line 169
    .line 170
    .line 171
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 172
    goto :goto_4

    .line 173
    :catch_1
    move-exception v0

    .line 174
    :try_start_3
    invoke-static {v0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 175
    .line 176
    .line 177
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 178
    :goto_4
    invoke-static {}, LY2/b;->b()V

    .line 179
    .line 180
    .line 181
    return-object v0

    .line 182
    :catchall_0
    move-exception v0

    .line 183
    invoke-static {}, LY2/b;->b()V

    .line 184
    .line 185
    .line 186
    throw v0
.end method

.method private final C(Lcom/facebook/imagepipeline/producers/a0;LX2/b;LX2/b$c;Ljava/lang/Object;LL2/e;LT2/e;)LS1/c;
    .locals 10

    .line 1
    new-instance v3, Lcom/facebook/imagepipeline/producers/F;

    .line 2
    .line 3
    move-object/from16 v0, p6

    .line 4
    .line 5
    invoke-virtual {p0, p2, v0}, LM2/t;->q(LX2/b;LT2/e;)LT2/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LM2/t;->e:LT2/d;

    .line 10
    .line 11
    invoke-direct {v3, v0, v1}, Lcom/facebook/imagepipeline/producers/F;-><init>(LT2/e;LT2/d;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LX2/b;->v()Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "getSourceUri(...)"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, Lw2/b;->b:Lw2/c;

    .line 24
    .line 25
    invoke-interface {v1, v0, p4}, Lw2/c;->a(Landroid/net/Uri;Ljava/lang/Object;)Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    sget-object p0, LM2/t;->q:Ljava/util/concurrent/CancellationException;

    .line 32
    .line 33
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string p1, "immediateFailedDataSource(...)"

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_0
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    :goto_0
    move-object v1, p2

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-static {p2}, LX2/c;->b(LX2/b;)LX2/c;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p2, v1}, LX2/c;->R(Landroid/net/Uri;)LX2/c;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, LX2/c;->a()LX2/b;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    goto :goto_0

    .line 64
    :goto_1
    :try_start_0
    invoke-virtual {v1}, LX2/b;->k()LX2/b$c;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-static {p2, p3}, LX2/b$c;->a(LX2/b$c;LX2/b$c;)LX2/b$c;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    const-string p2, "getMax(...)"

    .line 73
    .line 74
    invoke-static {v5, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v0, Lcom/facebook/imagepipeline/producers/i0;

    .line 78
    .line 79
    invoke-virtual {p0}, LM2/t;->n()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iget-object p2, p0, LM2/t;->m:LM2/v;

    .line 84
    .line 85
    invoke-interface {p2}, LM2/v;->F()LM2/x;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    if-eqz p2, :cond_2

    .line 90
    .line 91
    invoke-virtual {p2}, LM2/x;->b()Z

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    const/4 p3, 0x1

    .line 96
    if-ne p2, p3, :cond_2

    .line 97
    .line 98
    invoke-virtual {v1}, LX2/b;->p()Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_2

    .line 103
    .line 104
    :goto_2
    move v7, p3

    .line 105
    goto :goto_3

    .line 106
    :cond_2
    const/4 p3, 0x0

    .line 107
    goto :goto_2

    .line 108
    :goto_3
    iget-object v9, p0, LM2/t;->m:LM2/v;

    .line 109
    .line 110
    const/4 v6, 0x1

    .line 111
    move-object v4, p4

    .line 112
    move-object v8, p5

    .line 113
    invoke-direct/range {v0 .. v9}, Lcom/facebook/imagepipeline/producers/i0;-><init>(LX2/b;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/d0;Ljava/lang/Object;LX2/b$c;ZZLL2/e;LM2/v;)V

    .line 114
    .line 115
    .line 116
    sget-object p0, LN2/c;->j:LN2/c$a;

    .line 117
    .line 118
    invoke-virtual {p0, p1, v0, v3}, LN2/c$a;->a(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/i0;LT2/d;)LS1/c;

    .line 119
    .line 120
    .line 121
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 122
    return-object p0

    .line 123
    :catch_0
    move-exception v0

    .line 124
    move-object p0, v0

    .line 125
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    return-object p0
.end method

.method public static synthetic a(Landroid/net/Uri;LB1/d;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LM2/t;->x(Landroid/net/Uri;LB1/d;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(LB1/d;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LM2/t;->f(LB1/d;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final f(LB1/d;)Z
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method private final v(LX2/b;)Z
    .locals 2

    .line 1
    iget-object v0, p0, LM2/t;->c:LI1/n;

    .line 2
    .line 3
    invoke-interface {v0}, LI1/n;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "get(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, LM2/c;

    .line 13
    .line 14
    iget-object p0, p0, LM2/t;->h:LK2/k;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-interface {p0, p1, v1}, LK2/k;->a(LX2/b;Ljava/lang/Object;)LB1/d;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1}, LX2/b;->f()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v1, 0x0

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, LM2/c;->a()LI1/g;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, LK2/j;

    .line 37
    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p0}, LK2/j;->k(LB1/d;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :cond_0
    return v1

    .line 49
    :cond_1
    invoke-interface {v0}, LM2/c;->a()LI1/g;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/util/Map$Entry;

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, LK2/j;

    .line 78
    .line 79
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p0}, LK2/j;->k(LB1/d;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    const/4 p0, 0x1

    .line 89
    return p0

    .line 90
    :cond_3
    return v1
.end method

.method private final w(Landroid/net/Uri;)LI1/l;
    .locals 0

    .line 1
    new-instance p0, LM2/r;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LM2/r;-><init>(Landroid/net/Uri;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method private static final x(Landroid/net/Uri;LB1/d;)Z
    .locals 1

    .line 1
    const-string v0, "$uri"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p0}, LB1/d;->a(Landroid/net/Uri;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method


# virtual methods
.method public final c()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM2/t;->e()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LM2/t;->d()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object p0, p0, LM2/t;->c:LI1/n;

    .line 2
    .line 3
    invoke-interface {p0}, LI1/n;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "get(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, LM2/c;

    .line 13
    .line 14
    invoke-interface {p0}, LM2/c;->c()LK2/j;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LK2/j;->h()LQ0/f;

    .line 19
    .line 20
    .line 21
    invoke-interface {p0}, LM2/c;->b()LK2/j;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, LK2/j;->h()LQ0/f;

    .line 26
    .line 27
    .line 28
    invoke-interface {p0}, LM2/c;->a()LI1/g;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/util/Map$Entry;

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, LK2/j;

    .line 57
    .line 58
    invoke-virtual {v0}, LK2/j;->h()LQ0/f;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    new-instance v0, LM2/s;

    .line 2
    .line 3
    invoke-direct {v0}, LM2/s;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LM2/t;->f:LK2/x;

    .line 7
    .line 8
    invoke-interface {v1, v0}, LK2/x;->g(LI1/l;)I

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LM2/t;->g:LK2/x;

    .line 12
    .line 13
    invoke-interface {p0, v0}, LK2/x;->g(LI1/l;)I

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final g(Landroid/net/Uri;)V
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LM2/t;->j(Landroid/net/Uri;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, LM2/t;->i(Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final h(LX2/b;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, LM2/t;->h:LK2/k;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-interface {v0, p1, v1}, LK2/k;->a(LX2/b;Ljava/lang/Object;)LB1/d;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p0, p0, LM2/t;->c:LI1/n;

    .line 12
    .line 13
    invoke-interface {p0}, LI1/n;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "get(...)"

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p0, LM2/c;

    .line 23
    .line 24
    invoke-interface {p0}, LM2/c;->c()LK2/j;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, LK2/j;->s(LB1/d;)LQ0/f;

    .line 32
    .line 33
    .line 34
    invoke-interface {p0}, LM2/c;->b()LK2/j;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, p1}, LK2/j;->s(LB1/d;)LQ0/f;

    .line 39
    .line 40
    .line 41
    invoke-interface {p0}, LM2/c;->a()LI1/g;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/util/Map$Entry;

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, LK2/j;

    .line 70
    .line 71
    invoke-virtual {v0, p1}, LK2/j;->s(LB1/d;)LQ0/f;

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    :goto_1
    return-void
.end method

.method public final i(Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-static {p1}, LX2/b;->a(Landroid/net/Uri;)LX2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LM2/t;->h(LX2/b;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string p1, "Required value was null."

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method

.method public final j(Landroid/net/Uri;)V
    .locals 1

    .line 1
    const-string v0, "uri"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LM2/t;->w(Landroid/net/Uri;)LI1/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, LM2/t;->f:LK2/x;

    .line 11
    .line 12
    invoke-interface {v0, p1}, LK2/x;->g(LI1/l;)I

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LM2/t;->g:LK2/x;

    .line 16
    .line 17
    invoke-interface {p0, p1}, LK2/x;->g(LI1/l;)I

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final k(LX2/b;Ljava/lang/Object;LX2/b$c;LT2/e;Ljava/lang/String;)LS1/c;
    .locals 8

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p0, Ljava/lang/NullPointerException;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/NullPointerException;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string p1, "immediateFailedDataSource(...)"

    .line 13
    .line 14
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    :try_start_0
    iget-object v0, p0, LM2/t;->a:LM2/W;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LM2/W;->E(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-nez p3, :cond_1

    .line 25
    .line 26
    sget-object p3, LX2/b$c;->b:LX2/b$c;

    .line 27
    .line 28
    :cond_1
    move-object v1, p0

    .line 29
    move-object v3, p1

    .line 30
    move-object v5, p2

    .line 31
    move-object v4, p3

    .line 32
    move-object v6, p4

    .line 33
    move-object v7, p5

    .line 34
    invoke-direct/range {v1 .. v7}, LM2/t;->A(Lcom/facebook/imagepipeline/producers/a0;LX2/b;LX2/b$c;Ljava/lang/Object;LT2/e;Ljava/lang/String;)LS1/c;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    return-object p0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    move-object p0, v0

    .line 41
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method public final l(LX2/b;Ljava/lang/Object;)LS1/c;
    .locals 1

    .line 1
    const-string v0, "imageRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, p2, v0}, LM2/t;->m(LX2/b;Ljava/lang/Object;LT2/e;)LS1/c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final m(LX2/b;Ljava/lang/Object;LT2/e;)LS1/c;
    .locals 9

    .line 1
    const-string v0, "imageRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LX2/b;->v()Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, LM2/t;->a:LM2/W;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LM2/W;->H(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p1}, LX2/b;->r()LL2/f;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {p1}, LX2/c;->b(LX2/b;)LX2/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p1, v0}, LX2/c;->N(LL2/f;)LX2/c;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, LX2/c;->a()LX2/b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_0
    move-object v3, p1

    .line 38
    sget-object v4, LX2/b$c;->b:LX2/b$c;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x0

    .line 42
    move-object v1, p0

    .line 43
    move-object v5, p2

    .line 44
    move-object v6, p3

    .line 45
    invoke-direct/range {v1 .. v8}, LM2/t;->B(Lcom/facebook/imagepipeline/producers/a0;LX2/b;LX2/b$c;Ljava/lang/Object;LT2/e;Ljava/lang/String;Ljava/util/Map;)LS1/c;

    .line 46
    .line 47
    .line 48
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    return-object p0

    .line 50
    :catch_0
    move-exception v0

    .line 51
    move-object p0, v0

    .line 52
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "Required value was null."

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0
.end method

.method public final n()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, LM2/t;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final o()LK2/x;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->f:LK2/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()LK2/k;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/t;->h:LK2/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q(LX2/b;LT2/e;)LT2/e;
    .locals 5

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x2

    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, LX2/b;->q()LT2/e;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LM2/t;->d:LT2/e;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p2, LT2/c;

    .line 18
    .line 19
    iget-object p0, p0, LM2/t;->d:LT2/e;

    .line 20
    .line 21
    invoke-virtual {p1}, LX2/b;->q()LT2/e;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-array v2, v2, [LT2/e;

    .line 26
    .line 27
    aput-object p0, v2, v1

    .line 28
    .line 29
    aput-object p1, v2, v0

    .line 30
    .line 31
    invoke-direct {p2, v2}, LT2/c;-><init>([LT2/e;)V

    .line 32
    .line 33
    .line 34
    return-object p2

    .line 35
    :cond_1
    invoke-virtual {p1}, LX2/b;->q()LT2/e;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    new-instance p1, LT2/c;

    .line 42
    .line 43
    iget-object p0, p0, LM2/t;->d:LT2/e;

    .line 44
    .line 45
    new-array v2, v2, [LT2/e;

    .line 46
    .line 47
    aput-object p0, v2, v1

    .line 48
    .line 49
    aput-object p2, v2, v0

    .line 50
    .line 51
    invoke-direct {p1, v2}, LT2/c;-><init>([LT2/e;)V

    .line 52
    .line 53
    .line 54
    return-object p1

    .line 55
    :cond_2
    new-instance v3, LT2/c;

    .line 56
    .line 57
    iget-object p0, p0, LM2/t;->d:LT2/e;

    .line 58
    .line 59
    invoke-virtual {p1}, LX2/b;->q()LT2/e;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const/4 v4, 0x3

    .line 64
    new-array v4, v4, [LT2/e;

    .line 65
    .line 66
    aput-object p0, v4, v1

    .line 67
    .line 68
    aput-object p2, v4, v0

    .line 69
    .line 70
    aput-object p1, v4, v2

    .line 71
    .line 72
    invoke-direct {v3, v4}, LT2/c;-><init>([LT2/e;)V

    .line 73
    .line 74
    .line 75
    return-object v3

    .line 76
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    const-string p1, "Required value was null."

    .line 79
    .line 80
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p0
.end method

.method public final r(Landroid/net/Uri;)Z
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, LM2/t;->w(Landroid/net/Uri;)LI1/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p0, p0, LM2/t;->f:LK2/x;

    .line 10
    .line 11
    invoke-interface {p0, p1}, LK2/x;->c(LI1/l;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final s(LX2/b;)Z
    .locals 5

    .line 1
    const-string v0, "imageRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/t;->c:LI1/n;

    .line 7
    .line 8
    invoke-interface {v0}, LI1/n;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "get(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, LM2/c;

    .line 18
    .line 19
    iget-object v1, p0, LM2/t;->h:LK2/k;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-interface {v1, p1, v2}, LK2/k;->a(LX2/b;Ljava/lang/Object;)LB1/d;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p1}, LX2/b;->c()LX2/b$b;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "getCacheChoice(...)"

    .line 31
    .line 32
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Landroid/os/StrictMode;->allowThreadDiskReads()Landroid/os/StrictMode$ThreadPolicy;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    :try_start_0
    sget-object v4, LM2/t$b;->a:[I

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    aget v2, v4, v2

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    if-eq v2, v4, :cond_2

    .line 49
    .line 50
    const/4 v4, 0x2

    .line 51
    if-eq v2, v4, :cond_1

    .line 52
    .line 53
    const/4 v0, 0x3

    .line 54
    if-ne v2, v0, :cond_0

    .line 55
    .line 56
    invoke-direct {p0, p1}, LM2/t;->v(LX2/b;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception p0

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    new-instance p0, Ll8/k;

    .line 64
    .line 65
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_1
    invoke-interface {v0}, LM2/c;->b()LK2/j;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v1}, LK2/j;->k(LB1/d;)Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-interface {v0}, LM2/c;->c()LK2/j;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v1}, LK2/j;->k(LB1/d;)Z

    .line 89
    .line 90
    .line 91
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    :goto_0
    invoke-static {v3}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 93
    .line 94
    .line 95
    return p0

    .line 96
    :goto_1
    invoke-static {v3}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 97
    .line 98
    .line 99
    throw p0
.end method

.method public final t(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    sget-object v0, LX2/b$b;->a:LX2/b$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LM2/t;->u(Landroid/net/Uri;LX2/b$b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, LX2/b$b;->b:LX2/b$b;

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, LM2/t;->u(Landroid/net/Uri;LX2/b$b;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    sget-object v0, LX2/b$b;->c:LX2/b$b;

    .line 18
    .line 19
    invoke-virtual {p0, p1, v0}, LM2/t;->u(Landroid/net/Uri;LX2/b$b;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public final u(Landroid/net/Uri;LX2/b$b;)Z
    .locals 0

    .line 1
    invoke-static {p1}, LX2/c;->x(Landroid/net/Uri;)LX2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, LX2/c;->A(LX2/b$b;)LX2/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, LX2/c;->a()LX2/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, LM2/t;->s(LX2/b;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final y(LX2/b;Ljava/lang/Object;)LS1/c;
    .locals 2

    .line 1
    sget-object v0, LL2/e;->c:LL2/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, v0, v1}, LM2/t;->z(LX2/b;Ljava/lang/Object;LL2/e;LT2/e;)LS1/c;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final z(LX2/b;Ljava/lang/Object;LL2/e;LT2/e;)LS1/c;
    .locals 8

    .line 1
    const-string v0, "priority"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/t;->b:LI1/n;

    .line 7
    .line 8
    invoke-interface {v0}, LI1/n;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    sget-object p0, LM2/t;->o:Ljava/util/concurrent/CancellationException;

    .line 21
    .line 22
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string p1, "immediateFailedDataSource(...)"

    .line 27
    .line 28
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    if-nez p1, :cond_1

    .line 33
    .line 34
    new-instance p0, Ljava/lang/NullPointerException;

    .line 35
    .line 36
    const-string p1, "imageRequest is null"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_1
    :try_start_0
    iget-object v0, p0, LM2/t;->a:LM2/W;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, LM2/W;->G(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    sget-object v4, LX2/b$c;->b:LX2/b$c;

    .line 56
    .line 57
    move-object v1, p0

    .line 58
    move-object v3, p1

    .line 59
    move-object v5, p2

    .line 60
    move-object v6, p3

    .line 61
    move-object v7, p4

    .line 62
    invoke-direct/range {v1 .. v7}, LM2/t;->C(Lcom/facebook/imagepipeline/producers/a0;LX2/b;LX2/b$c;Ljava/lang/Object;LL2/e;LT2/e;)LS1/c;

    .line 63
    .line 64
    .line 65
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception v0

    .line 68
    move-object p0, v0

    .line 69
    invoke-static {p0}, LS1/d;->b(Ljava/lang/Throwable;)LS1/c;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    :goto_0
    return-object p0
.end method
