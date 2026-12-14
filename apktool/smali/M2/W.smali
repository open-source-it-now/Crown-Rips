.class public final LM2/W;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM2/W$a;
    }
.end annotation


# static fields
.field public static final K:LM2/W$a;


# instance fields
.field private final A:Lkotlin/Lazy;

.field private final B:Lkotlin/Lazy;

.field private final C:Lkotlin/Lazy;

.field private final D:Lkotlin/Lazy;

.field private final E:Lkotlin/Lazy;

.field private final F:Lkotlin/Lazy;

.field private final G:Lkotlin/Lazy;

.field private final H:Lkotlin/Lazy;

.field private final I:Lkotlin/Lazy;

.field private final J:Lkotlin/Lazy;

.field private final a:Landroid/content/ContentResolver;

.field private final b:LM2/C;

.field private final c:Lcom/facebook/imagepipeline/producers/U;

.field private final d:Z

.field private final e:Z

.field private final f:Lcom/facebook/imagepipeline/producers/m0;

.field private final g:LM2/n;

.field private final h:Z

.field private final i:Z

.field private final j:Z

.field private final k:LZ2/d;

.field private final l:Z

.field private final m:Z

.field private final n:Z

.field private final o:Ljava/util/Set;

.field private p:Ljava/util/Map;

.field private q:Ljava/util/Map;

.field private r:Ljava/util/Map;

.field private final s:Lkotlin/Lazy;

.field private final t:Lkotlin/Lazy;

.field private final u:Lkotlin/Lazy;

.field private final v:Lkotlin/Lazy;

.field private final w:Lkotlin/Lazy;

.field private final x:Lkotlin/Lazy;

.field private final y:Lkotlin/Lazy;

.field private final z:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM2/W$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM2/W$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM2/W;->K:LM2/W$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/ContentResolver;LM2/C;Lcom/facebook/imagepipeline/producers/U;ZZLcom/facebook/imagepipeline/producers/m0;LM2/n;ZZZLZ2/d;ZZZLjava/util/Set;)V
    .locals 1

    const-string v0, "contentResolver"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "producerFactory"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkFetcher"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadHandoffProducerQueue"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "downsampleMode"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "imageTranscoderFactory"

    invoke-static {p11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LM2/W;->a:Landroid/content/ContentResolver;

    .line 3
    iput-object p2, p0, LM2/W;->b:LM2/C;

    .line 4
    iput-object p3, p0, LM2/W;->c:Lcom/facebook/imagepipeline/producers/U;

    .line 5
    iput-boolean p4, p0, LM2/W;->d:Z

    .line 6
    iput-boolean p5, p0, LM2/W;->e:Z

    .line 7
    iput-object p6, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 8
    iput-object p7, p0, LM2/W;->g:LM2/n;

    .line 9
    iput-boolean p8, p0, LM2/W;->h:Z

    .line 10
    iput-boolean p9, p0, LM2/W;->i:Z

    .line 11
    iput-boolean p10, p0, LM2/W;->j:Z

    .line 12
    iput-object p11, p0, LM2/W;->k:LZ2/d;

    .line 13
    iput-boolean p12, p0, LM2/W;->l:Z

    .line 14
    iput-boolean p13, p0, LM2/W;->m:Z

    .line 15
    iput-boolean p14, p0, LM2/W;->n:Z

    move-object/from16 p1, p15

    .line 16
    iput-object p1, p0, LM2/W;->o:Ljava/util/Set;

    .line 17
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LM2/W;->p:Ljava/util/Map;

    .line 18
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LM2/W;->q:Ljava/util/Map;

    .line 19
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LM2/W;->r:Ljava/util/Map;

    .line 20
    new-instance p1, LM2/D;

    invoke-direct {p1, p0}, LM2/D;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->s:Lkotlin/Lazy;

    .line 21
    new-instance p1, LM2/V;

    invoke-direct {p1, p0}, LM2/V;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->t:Lkotlin/Lazy;

    .line 22
    new-instance p1, LM2/E;

    invoke-direct {p1, p0}, LM2/E;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->u:Lkotlin/Lazy;

    .line 23
    new-instance p1, LM2/F;

    invoke-direct {p1, p0}, LM2/F;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->v:Lkotlin/Lazy;

    .line 24
    new-instance p1, LM2/G;

    invoke-direct {p1, p0}, LM2/G;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->w:Lkotlin/Lazy;

    .line 25
    new-instance p1, LM2/H;

    invoke-direct {p1, p0}, LM2/H;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->x:Lkotlin/Lazy;

    .line 26
    new-instance p1, LM2/I;

    invoke-direct {p1, p0}, LM2/I;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->y:Lkotlin/Lazy;

    .line 27
    new-instance p1, LM2/J;

    invoke-direct {p1, p0}, LM2/J;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->z:Lkotlin/Lazy;

    .line 28
    new-instance p1, LM2/K;

    invoke-direct {p1, p0}, LM2/K;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->A:Lkotlin/Lazy;

    .line 29
    new-instance p1, LM2/L;

    invoke-direct {p1, p0}, LM2/L;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->B:Lkotlin/Lazy;

    .line 30
    new-instance p1, LM2/M;

    invoke-direct {p1, p0}, LM2/M;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->C:Lkotlin/Lazy;

    .line 31
    new-instance p1, LM2/N;

    invoke-direct {p1, p0}, LM2/N;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->D:Lkotlin/Lazy;

    .line 32
    new-instance p1, LM2/O;

    invoke-direct {p1, p0}, LM2/O;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->E:Lkotlin/Lazy;

    .line 33
    new-instance p1, LM2/P;

    invoke-direct {p1, p0}, LM2/P;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->F:Lkotlin/Lazy;

    .line 34
    new-instance p1, LM2/Q;

    invoke-direct {p1, p0}, LM2/Q;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->G:Lkotlin/Lazy;

    .line 35
    new-instance p1, LM2/S;

    invoke-direct {p1, p0}, LM2/S;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->H:Lkotlin/Lazy;

    .line 36
    new-instance p1, LM2/T;

    invoke-direct {p1, p0}, LM2/T;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->I:Lkotlin/Lazy;

    .line 37
    new-instance p1, LM2/U;

    invoke-direct {p1, p0}, LM2/U;-><init>(LM2/W;)V

    invoke-static {p1}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LM2/W;->J:Lkotlin/Lazy;

    return-void
.end method

.method private final A(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 5

    .line 1
    invoke-static {}, LY2/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "Unsupported uri scheme! Uri is: "

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "Uri is null."

    .line 9
    .line 10
    const-string v4, "getSourceUri(...)"

    .line 11
    .line 12
    if-nez v0, :cond_7

    .line 13
    .line 14
    invoke-virtual {p1}, LX2/b;->v()Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-eqz v0, :cond_6

    .line 22
    .line 23
    invoke-virtual {p1}, LX2/b;->w()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_5

    .line 28
    .line 29
    packed-switch v3, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LM2/W;->o:Ljava/util/Set;

    .line 33
    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    throw v2

    .line 54
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 55
    .line 56
    sget-object p1, LM2/W;->K:LM2/W$a;

    .line 57
    .line 58
    invoke-static {p1, v0}, LM2/W$a;->a(LM2/W$a;Landroid/net/Uri;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance v0, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p0

    .line 81
    :pswitch_0
    invoke-virtual {p0}, LM2/W;->V()Lcom/facebook/imagepipeline/producers/a0;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_1
    invoke-virtual {p0}, LM2/W;->D()Lcom/facebook/imagepipeline/producers/a0;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :pswitch_2
    invoke-virtual {p0}, LM2/W;->O()Lcom/facebook/imagepipeline/producers/a0;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_3
    invoke-virtual {p0}, LM2/W;->I()Lcom/facebook/imagepipeline/producers/a0;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :pswitch_4
    invoke-virtual {p1}, LX2/b;->i()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_1

    .line 106
    .line 107
    invoke-virtual {p0}, LM2/W;->P()Lcom/facebook/imagepipeline/producers/a0;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :cond_1
    iget-object p1, p0, LM2/W;->a:Landroid/content/ContentResolver;

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Landroid/content/ContentResolver;->getType(Landroid/net/Uri;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p1}, LK1/a;->c(Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_2

    .line 123
    .line 124
    invoke-virtual {p0}, LM2/W;->Q()Lcom/facebook/imagepipeline/producers/a0;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    return-object p0

    .line 129
    :cond_2
    invoke-virtual {p0}, LM2/W;->K()Lcom/facebook/imagepipeline/producers/a0;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :pswitch_5
    invoke-virtual {p1}, LX2/b;->i()Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_3

    .line 139
    .line 140
    invoke-virtual {p0}, LM2/W;->P()Lcom/facebook/imagepipeline/producers/a0;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :cond_3
    invoke-virtual {p0}, LM2/W;->N()Lcom/facebook/imagepipeline/producers/a0;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :pswitch_6
    invoke-virtual {p1}, LX2/b;->i()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_4

    .line 155
    .line 156
    invoke-virtual {p0}, LM2/W;->P()Lcom/facebook/imagepipeline/producers/a0;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    return-object p0

    .line 161
    :cond_4
    invoke-virtual {p0}, LM2/W;->Q()Lcom/facebook/imagepipeline/producers/a0;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :cond_5
    invoke-virtual {p0}, LM2/W;->S()Lcom/facebook/imagepipeline/producers/a0;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    return-object p0

    .line 171
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :cond_7
    const-string v0, "ProducerSequenceFactory#getBasicDecodedImageSequence"

    .line 178
    .line 179
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    :try_start_0
    invoke-virtual {p1}, LX2/b;->v()Landroid/net/Uri;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    if-eqz v0, :cond_e

    .line 190
    .line 191
    invoke-virtual {p1}, LX2/b;->w()I

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    if-eqz v3, :cond_d

    .line 196
    .line 197
    packed-switch v3, :pswitch_data_1

    .line 198
    .line 199
    .line 200
    iget-object p0, p0, LM2/W;->o:Ljava/util/Set;

    .line 201
    .line 202
    if-eqz p0, :cond_8

    .line 203
    .line 204
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    if-eqz p1, :cond_8

    .line 213
    .line 214
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    throw v2

    .line 222
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 223
    .line 224
    sget-object p1, LM2/W;->K:LM2/W$a;

    .line 225
    .line 226
    invoke-static {p1, v0}, LM2/W$a;->a(LM2/W$a;Landroid/net/Uri;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    new-instance v0, Ljava/lang/StringBuilder;

    .line 231
    .line 232
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw p0

    .line 249
    :pswitch_7
    invoke-virtual {p0}, LM2/W;->V()Lcom/facebook/imagepipeline/producers/a0;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    goto :goto_0

    .line 254
    :pswitch_8
    invoke-virtual {p0}, LM2/W;->D()Lcom/facebook/imagepipeline/producers/a0;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    goto :goto_0

    .line 259
    :pswitch_9
    invoke-virtual {p0}, LM2/W;->O()Lcom/facebook/imagepipeline/producers/a0;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    goto :goto_0

    .line 264
    :pswitch_a
    invoke-virtual {p0}, LM2/W;->I()Lcom/facebook/imagepipeline/producers/a0;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    goto :goto_0

    .line 269
    :pswitch_b
    invoke-virtual {p1}, LX2/b;->i()Z

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    if-eqz p1, :cond_9

    .line 274
    .line 275
    invoke-virtual {p0}, LM2/W;->P()Lcom/facebook/imagepipeline/producers/a0;

    .line 276
    .line 277
    .line 278
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 279
    invoke-static {}, LY2/b;->b()V

    .line 280
    .line 281
    .line 282
    return-object p0

    .line 283
    :cond_9
    :try_start_1
    iget-object p1, p0, LM2/W;->a:Landroid/content/ContentResolver;

    .line 284
    .line 285
    invoke-virtual {p1, v0}, Landroid/content/ContentResolver;->getType(Landroid/net/Uri;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-static {p1}, LK1/a;->c(Ljava/lang/String;)Z

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-eqz p1, :cond_a

    .line 294
    .line 295
    invoke-virtual {p0}, LM2/W;->Q()Lcom/facebook/imagepipeline/producers/a0;

    .line 296
    .line 297
    .line 298
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 299
    invoke-static {}, LY2/b;->b()V

    .line 300
    .line 301
    .line 302
    return-object p0

    .line 303
    :cond_a
    :try_start_2
    invoke-virtual {p0}, LM2/W;->K()Lcom/facebook/imagepipeline/producers/a0;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    goto :goto_0

    .line 308
    :pswitch_c
    invoke-virtual {p1}, LX2/b;->i()Z

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    if-eqz p1, :cond_b

    .line 313
    .line 314
    invoke-virtual {p0}, LM2/W;->P()Lcom/facebook/imagepipeline/producers/a0;

    .line 315
    .line 316
    .line 317
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 318
    invoke-static {}, LY2/b;->b()V

    .line 319
    .line 320
    .line 321
    return-object p0

    .line 322
    :cond_b
    :try_start_3
    invoke-virtual {p0}, LM2/W;->N()Lcom/facebook/imagepipeline/producers/a0;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    goto :goto_0

    .line 327
    :pswitch_d
    invoke-virtual {p1}, LX2/b;->i()Z

    .line 328
    .line 329
    .line 330
    move-result p1

    .line 331
    if-eqz p1, :cond_c

    .line 332
    .line 333
    invoke-virtual {p0}, LM2/W;->P()Lcom/facebook/imagepipeline/producers/a0;

    .line 334
    .line 335
    .line 336
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 337
    invoke-static {}, LY2/b;->b()V

    .line 338
    .line 339
    .line 340
    return-object p0

    .line 341
    :cond_c
    :try_start_4
    invoke-virtual {p0}, LM2/W;->Q()Lcom/facebook/imagepipeline/producers/a0;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    goto :goto_0

    .line 346
    :cond_d
    invoke-virtual {p0}, LM2/W;->S()Lcom/facebook/imagepipeline/producers/a0;

    .line 347
    .line 348
    .line 349
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 350
    :goto_0
    invoke-static {}, LY2/b;->b()V

    .line 351
    .line 352
    .line 353
    return-object p0

    .line 354
    :cond_e
    :try_start_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 355
    .line 356
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 360
    :catchall_0
    move-exception p0

    .line 361
    invoke-static {}, LY2/b;->b()V

    .line 362
    .line 363
    .line 364
    throw p0

    .line 365
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    :pswitch_data_1
    .packed-switch 0x2
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch
.end method

.method private final declared-synchronized B(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LM2/W;->r:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/facebook/imagepipeline/producers/a0;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LM2/C;->f(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/j;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LM2/W;->r:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit p0

    .line 27
    return-object v0

    .line 28
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw p1
.end method

.method private final declared-synchronized F(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, LM2/C;->k(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/s;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "newDelayProducer(...)"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-object p1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
.end method

.method private final declared-synchronized U(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LM2/W;->p:Ljava/util/Map;

    .line 3
    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/facebook/imagepipeline/producers/a0;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LM2/C;->B(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/Y;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "newPostprocessorProducer(...)"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LM2/W;->b:LM2/C;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, LM2/C;->A(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/X;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, LM2/W;->p:Ljava/util/Map;

    .line 30
    .line 31
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    :goto_0
    monitor-exit p0

    .line 38
    return-object v0

    .line 39
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw p1
.end method

.method private static final W(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->q()Lcom/facebook/imagepipeline/producers/H;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newLocalAssetFetchProducer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, LM2/W;->k0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static final X(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lcom/facebook/imagepipeline/producers/g0;

    .line 13
    .line 14
    invoke-virtual {p0}, LM2/W;->x()Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/g0;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const-string v0, "ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence:init"

    .line 23
    .line 24
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    new-instance v0, Lcom/facebook/imagepipeline/producers/g0;

    .line 28
    .line 29
    invoke-virtual {p0}, LM2/W;->x()Lcom/facebook/imagepipeline/producers/a0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/g0;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    invoke-static {}, LY2/b;->b()V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    invoke-static {}, LY2/b;->b()V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method private static final Y(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 5

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->r()Lcom/facebook/imagepipeline/producers/I;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newLocalContentUriFetchProducer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LM2/W;->b:LM2/C;

    .line 18
    .line 19
    invoke-virtual {v1}, LM2/C;->s()Lcom/facebook/imagepipeline/producers/J;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, LM2/W;->b:LM2/C;

    .line 24
    .line 25
    invoke-virtual {v2}, LM2/C;->t()Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v3, 0x2

    .line 30
    new-array v3, v3, [Lcom/facebook/imagepipeline/producers/r0;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aput-object v1, v3, v4

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    aput-object v2, v3, v1

    .line 37
    .line 38
    invoke-direct {p0, v0, v3}, LM2/W;->l0(Lcom/facebook/imagepipeline/producers/a0;[Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method private static final Z(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lcom/facebook/imagepipeline/producers/g0;

    .line 13
    .line 14
    invoke-virtual {p0}, LM2/W;->y()Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/g0;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const-string v0, "ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init"

    .line 23
    .line 24
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    new-instance v0, Lcom/facebook/imagepipeline/producers/g0;

    .line 28
    .line 29
    invoke-virtual {p0}, LM2/W;->y()Lcom/facebook/imagepipeline/producers/a0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/g0;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    invoke-static {}, LY2/b;->b()V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    invoke-static {}, LY2/b;->b()V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public static synthetic a(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->r0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final a0(LM2/W;)Lcom/facebook/imagepipeline/producers/k0;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 13
    .line 14
    invoke-virtual {p0}, LM2/W;->y()Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0, p0}, LM2/C;->E(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/k0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const-string v0, "ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init"

    .line 24
    .line 25
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 29
    .line 30
    invoke-virtual {p0}, LM2/W;->y()Lcom/facebook/imagepipeline/producers/a0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p0}, LM2/C;->E(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/k0;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    invoke-static {}, LY2/b;->b()V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    invoke-static {}, LY2/b;->b()V

    .line 44
    .line 45
    .line 46
    throw p0
.end method

.method public static synthetic b(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->u(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->u()Lcom/facebook/imagepipeline/producers/M;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newLocalFileFetchProducer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, LM2/W;->k0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic c(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->s(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->v()Lcom/facebook/imagepipeline/producers/N;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newLocalResourceFetchProducer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, LM2/W;->k0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic d(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->w(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->w()Lcom/facebook/imagepipeline/producers/O;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newLocalThumbnailBitmapSdk29Producer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, LM2/W;->i0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic e(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->f0(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->x()Lcom/facebook/imagepipeline/producers/P;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newLocalVideoThumbnailProducer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, LM2/W;->i0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic f(LM2/W;)Lcom/facebook/imagepipeline/producers/k0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->h0(LM2/W;)Lcom/facebook/imagepipeline/producers/k0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f0(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lcom/facebook/imagepipeline/producers/g0;

    .line 13
    .line 14
    invoke-virtual {p0}, LM2/W;->z()Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/g0;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const-string v0, "ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init"

    .line 23
    .line 24
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    new-instance v0, Lcom/facebook/imagepipeline/producers/g0;

    .line 28
    .line 29
    invoke-virtual {p0}, LM2/W;->z()Lcom/facebook/imagepipeline/producers/a0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/g0;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    invoke-static {}, LY2/b;->b()V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    invoke-static {}, LY2/b;->b()V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public static synthetic g(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->Y(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LM2/W;->C()Lcom/facebook/imagepipeline/producers/a0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, v0}, LM2/W;->j0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    const-string v0, "ProducerSequenceFactory#getNetworkFetchSequence:init"

    .line 22
    .line 23
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :try_start_0
    invoke-virtual {p0}, LM2/W;->C()Lcom/facebook/imagepipeline/producers/a0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0, v0}, LM2/W;->j0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 31
    .line 32
    .line 33
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-static {}, LY2/b;->b()V

    .line 35
    .line 36
    .line 37
    return-object p0

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    invoke-static {}, LY2/b;->b()V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method public static synthetic h(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->d0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h0(LM2/W;)Lcom/facebook/imagepipeline/producers/k0;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 13
    .line 14
    invoke-virtual {p0}, LM2/W;->z()Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0, p0}, LM2/C;->E(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/k0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const-string v0, "ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence"

    .line 24
    .line 25
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 29
    .line 30
    invoke-virtual {p0}, LM2/W;->z()Lcom/facebook/imagepipeline/producers/a0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v0, p0}, LM2/C;->E(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/k0;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    invoke-static {}, LY2/b;->b()V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    invoke-static {}, LY2/b;->b()V

    .line 44
    .line 45
    .line 46
    throw p0
.end method

.method public static synthetic i(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->X(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final i0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LM2/C;->e(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "newBitmapMemoryCacheProducer(...)"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LM2/C;->d(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "newBitmapMemoryCacheKeyMultiplexProducer(...)"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 24
    .line 25
    iget-object v1, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 26
    .line 27
    invoke-virtual {v0, p1, v1}, LM2/C;->b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v0, "newBackgroundThreadHandoffProducer(...)"

    .line 32
    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-boolean v0, p0, LM2/W;->l:Z

    .line 37
    .line 38
    const-string v1, "newBitmapMemoryCacheGetProducer(...)"

    .line 39
    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    iget-boolean v0, p0, LM2/W;->m:Z

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object p0, p0, LM2/W;->b:LM2/C;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, LM2/C;->c(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/g;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_1
    :goto_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 58
    .line 59
    invoke-virtual {v0, p1}, LM2/C;->c(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/g;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, LM2/W;->b:LM2/C;

    .line 67
    .line 68
    invoke-virtual {p0, p1}, LM2/C;->g(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/k;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    const-string p1, "newBitmapProbeProducer(...)"

    .line 73
    .line 74
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    return-object p0
.end method

.method public static synthetic j(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->t(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->v(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final k0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 3

    .line 1
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM2/C;->t()Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [Lcom/facebook/imagepipeline/producers/r0;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object v0, v1, v2

    .line 12
    .line 13
    invoke-direct {p0, p1, v1}, LM2/W;->l0(Lcom/facebook/imagepipeline/producers/a0;[Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic l(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->b0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final l0(Lcom/facebook/imagepipeline/producers/a0;[Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM2/W;->o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, LM2/W;->q0(Lcom/facebook/imagepipeline/producers/a0;[Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, LM2/W;->j0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static synthetic m(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->W(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(LM2/W;)Lcom/facebook/imagepipeline/producers/k0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->a0(LM2/W;)Lcom/facebook/imagepipeline/producers/k0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final n0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 3

    .line 1
    invoke-static {}, LY2/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "newDiskCacheReadProducer(...)"

    .line 6
    .line 7
    const-string v2, "newPartialDiskCacheProducer(...)"

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-boolean v0, p0, LM2/W;->i:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LM2/C;->z(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/V;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, LM2/C;->m(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/w;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, LM2/C;->m(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/w;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LM2/W;->b:LM2/C;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, LM2/C;->l(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/v;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_1
    const-string v0, "ProducerSequenceFactory#newDiskCacheSequence"

    .line 51
    .line 52
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :try_start_0
    iget-boolean v0, p0, LM2/W;->i:Z

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, LM2/C;->z(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/V;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, LM2/C;->m(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/w;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, LM2/C;->m(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/w;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :goto_1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object p0, p0, LM2/W;->b:LM2/C;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, LM2/C;->l(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/v;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    invoke-static {}, LY2/b;->b()V

    .line 94
    .line 95
    .line 96
    return-object p0

    .line 97
    :catchall_0
    move-exception p0

    .line 98
    invoke-static {}, LY2/b;->b()V

    .line 99
    .line 100
    .line 101
    throw p0
.end method

.method public static synthetic o(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->e0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    iget-boolean v0, p0, LM2/W;->j:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, p1}, LM2/W;->n0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LM2/C;->o(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "newEncodedMemoryCacheProducer(...)"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, LM2/W;->m:Z

    .line 21
    .line 22
    const-string v1, "newEncodedCacheKeyMultiplexProducer(...)"

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, LM2/C;->p(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/A;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v0, "newEncodedProbeProducer(...)"

    .line 33
    .line 34
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, LM2/W;->b:LM2/C;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, LM2/C;->n(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/y;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    iget-object p0, p0, LM2/W;->b:LM2/C;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, LM2/C;->n(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/y;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-object p0
.end method

.method public static synthetic p(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->Z(LM2/W;)Lcom/facebook/imagepipeline/producers/g0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final p0([Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LM2/C;->G([Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/q0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "newThumbnailBranchProducer(...)"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    iget-object p0, p0, LM2/W;->k:LZ2/d;

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1, p0}, LM2/C;->D(Lcom/facebook/imagepipeline/producers/a0;ZLZ2/d;)Lcom/facebook/imagepipeline/producers/h0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string p1, "newResizeAndRotateProducer(...)"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method

.method public static synthetic q(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->c0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final q0(Lcom/facebook/imagepipeline/producers/a0;[Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 3

    .line 1
    invoke-static {p1}, LM2/C;->a(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "newAddImageTransformMetaDataProducer(...)"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iget-object v2, p0, LM2/W;->k:LZ2/d;

    .line 14
    .line 15
    invoke-virtual {v0, p1, v1, v2}, LM2/C;->D(Lcom/facebook/imagepipeline/producers/a0;ZLZ2/d;)Lcom/facebook/imagepipeline/producers/h0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, LM2/C;->F(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/o0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v0, "newThrottlingProducer(...)"

    .line 26
    .line 27
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0, p2}, LM2/W;->p0([Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0, p1}, LM2/C;->h(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/l;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string p1, "newBranchOnSeparateImagesProducer(...)"

    .line 39
    .line 40
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object p0
.end method

.method public static synthetic r(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/W;->g0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final r0(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->C()Lcom/facebook/imagepipeline/producers/f0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newQualifiedResourceFetchProducer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, v0}, LM2/W;->k0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static final s(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "newLocalContentUriFetchProducer(...)"

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 15
    .line 16
    invoke-virtual {v0}, LM2/C;->r()Lcom/facebook/imagepipeline/producers/I;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, v0}, LM2/W;->o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, LM2/W;->b:LM2/C;

    .line 28
    .line 29
    iget-object p0, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 30
    .line 31
    invoke-virtual {v1, v0, p0}, LM2/C;->b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    const-string v0, "ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence:init"

    .line 37
    .line 38
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 42
    .line 43
    invoke-virtual {v0}, LM2/C;->r()Lcom/facebook/imagepipeline/producers/I;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, v0}, LM2/W;->o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v1, p0, LM2/W;->b:LM2/C;

    .line 55
    .line 56
    iget-object p0, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 57
    .line 58
    invoke-virtual {v1, v0, p0}, LM2/C;->b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 59
    .line 60
    .line 61
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    invoke-static {}, LY2/b;->b()V

    .line 63
    .line 64
    .line 65
    return-object p0

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    invoke-static {}, LY2/b;->b()V

    .line 68
    .line 69
    .line 70
    throw p0
.end method

.method private static final t(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "newLocalFileFetchProducer(...)"

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 15
    .line 16
    invoke-virtual {v0}, LM2/C;->u()Lcom/facebook/imagepipeline/producers/M;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, v0}, LM2/W;->o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, LM2/W;->b:LM2/C;

    .line 28
    .line 29
    iget-object p0, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 30
    .line 31
    invoke-virtual {v1, v0, p0}, LM2/C;->b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    const-string v0, "ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence"

    .line 37
    .line 38
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 42
    .line 43
    invoke-virtual {v0}, LM2/C;->u()Lcom/facebook/imagepipeline/producers/M;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, v0}, LM2/W;->o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v1, p0, LM2/W;->b:LM2/C;

    .line 55
    .line 56
    iget-object p0, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 57
    .line 58
    invoke-virtual {v1, v0, p0}, LM2/C;->b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 59
    .line 60
    .line 61
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    invoke-static {}, LY2/b;->b()V

    .line 63
    .line 64
    .line 65
    return-object p0

    .line 66
    :catchall_0
    move-exception p0

    .line 67
    invoke-static {}, LY2/b;->b()V

    .line 68
    .line 69
    .line 70
    throw p0
.end method

.method private static final u(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 13
    .line 14
    invoke-virtual {p0}, LM2/W;->C()Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 19
    .line 20
    invoke-virtual {v0, v1, p0}, LM2/C;->b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    const-string v0, "ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init"

    .line 26
    .line 27
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :try_start_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 31
    .line 32
    invoke-virtual {p0}, LM2/W;->C()Lcom/facebook/imagepipeline/producers/a0;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object p0, p0, LM2/W;->f:Lcom/facebook/imagepipeline/producers/m0;

    .line 37
    .line 38
    invoke-virtual {v0, v1, p0}, LM2/C;->b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 39
    .line 40
    .line 41
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    invoke-static {}, LY2/b;->b()V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    invoke-static {}, LY2/b;->b()V

    .line 48
    .line 49
    .line 50
    throw p0
.end method

.method private static final v(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM2/W;->c:Lcom/facebook/imagepipeline/producers/U;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LM2/W;->m0(Lcom/facebook/imagepipeline/producers/U;)Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    const-string v0, "ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence"

    .line 20
    .line 21
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    iget-object v0, p0, LM2/W;->c:Lcom/facebook/imagepipeline/producers/U;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LM2/W;->m0(Lcom/facebook/imagepipeline/producers/U;)Lcom/facebook/imagepipeline/producers/a0;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-static {}, LY2/b;->b()V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    invoke-static {}, LY2/b;->b()V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method private static final w(LM2/W;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 4

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LM2/C;->i()Lcom/facebook/imagepipeline/producers/o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newDataFetchProducer(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LM2/C;->a(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, LM2/W;->b:LM2/C;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    iget-object v3, p0, LM2/W;->k:LZ2/d;

    .line 25
    .line 26
    invoke-virtual {v1, v0, v2, v3}, LM2/C;->D(Lcom/facebook/imagepipeline/producers/a0;ZLZ2/d;)Lcom/facebook/imagepipeline/producers/h0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0, v0}, LM2/W;->j0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method


# virtual methods
.method public final C()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->y:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final D()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->J:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final E(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "imageRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    invoke-direct {p0, p1}, LM2/W;->A(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, LX2/b;->l()LX2/d;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-direct {p0, v0}, LM2/W;->U(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_0
    iget-boolean v1, p0, LM2/W;->h:Z

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-direct {p0, v0}, LM2/W;->B(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_1
    iget-boolean v1, p0, LM2/W;->n:Z

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1}, LX2/b;->e()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-lez p1, :cond_2

    .line 43
    .line 44
    invoke-direct {p0, v0}, LM2/W;->F(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_2
    return-object v0

    .line 50
    :cond_3
    const-string v0, "ProducerSequenceFactory#getDecodedImageProducerSequence"

    .line 51
    .line 52
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :try_start_0
    invoke-direct {p0, p1}, LM2/W;->A(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p1}, LX2/b;->l()LX2/d;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    invoke-direct {p0, v0}, LM2/W;->U(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :cond_4
    iget-boolean v1, p0, LM2/W;->h:Z

    .line 70
    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    invoke-direct {p0, v0}, LM2/W;->B(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_5
    iget-boolean v1, p0, LM2/W;->n:Z

    .line 78
    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    invoke-virtual {p1}, LX2/b;->e()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-lez p1, :cond_6

    .line 86
    .line 87
    invoke-direct {p0, v0}, LM2/W;->F(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 88
    .line 89
    .line 90
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    :cond_6
    invoke-static {}, LY2/b;->b()V

    .line 92
    .line 93
    .line 94
    return-object v0

    .line 95
    :catchall_0
    move-exception p0

    .line 96
    invoke-static {}, LY2/b;->b()V

    .line 97
    .line 98
    .line 99
    throw p0
.end method

.method public final G(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 3

    .line 1
    const-string v0, "imageRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LM2/W;->K:LM2/W$a;

    .line 7
    .line 8
    invoke-static {v0, p1}, LM2/W$a;->b(LM2/W$a;LX2/b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LX2/b;->w()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-eq v1, v2, :cond_1

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    if-ne v1, v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p1}, LX2/b;->v()Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "getSourceUri(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    invoke-static {v0, p0}, LM2/W$a;->a(LM2/W$a;Landroid/net/Uri;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v1, "Unsupported uri scheme for encoded image fetch! Uri is: "

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1

    .line 60
    :cond_1
    :goto_0
    invoke-virtual {p0}, LM2/W;->M()Lcom/facebook/imagepipeline/producers/a0;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :cond_2
    invoke-virtual {p0}, LM2/W;->T()Lcom/facebook/imagepipeline/producers/a0;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public final H(LX2/b;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 8

    .line 1
    const-string v0, "imageRequest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "Unsupported uri scheme for encoded image fetch! Uri is: "

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x4

    .line 14
    const/4 v4, 0x3

    .line 15
    const/4 v5, 0x2

    .line 16
    const-string v6, "getSourceUri(...)"

    .line 17
    .line 18
    if-nez v0, :cond_4

    .line 19
    .line 20
    sget-object v0, LM2/W;->K:LM2/W$a;

    .line 21
    .line 22
    invoke-static {v0, p1}, LM2/W$a;->b(LM2/W$a;LX2/b;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, LX2/b;->v()Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, LX2/b;->w()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    if-eq p1, v5, :cond_2

    .line 39
    .line 40
    if-eq p1, v4, :cond_2

    .line 41
    .line 42
    if-eq p1, v3, :cond_1

    .line 43
    .line 44
    iget-object p0, p0, LM2/W;->o:Ljava/util/Set;

    .line 45
    .line 46
    if-eqz p0, :cond_0

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    throw v2

    .line 66
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    invoke-static {v0, v7}, LM2/W$a;->a(LM2/W$a;Landroid/net/Uri;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v0, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_1
    invoke-virtual {p0}, LM2/W;->J()Lcom/facebook/imagepipeline/producers/a0;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_2
    invoke-virtual {p0}, LM2/W;->L()Lcom/facebook/imagepipeline/producers/a0;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :cond_3
    invoke-virtual {p0}, LM2/W;->R()Lcom/facebook/imagepipeline/producers/a0;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :cond_4
    const-string v0, "ProducerSequenceFactory#getEncodedImageProducerSequence"

    .line 107
    .line 108
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :try_start_0
    sget-object v0, LM2/W;->K:LM2/W$a;

    .line 112
    .line 113
    invoke-static {v0, p1}, LM2/W$a;->b(LM2/W$a;LX2/b;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, LX2/b;->v()Landroid/net/Uri;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1}, LX2/b;->w()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_8

    .line 128
    .line 129
    if-eq p1, v5, :cond_7

    .line 130
    .line 131
    if-eq p1, v4, :cond_7

    .line 132
    .line 133
    if-eq p1, v3, :cond_6

    .line 134
    .line 135
    iget-object p0, p0, LM2/W;->o:Ljava/util/Set;

    .line 136
    .line 137
    if-eqz p0, :cond_5

    .line 138
    .line 139
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_5

    .line 148
    .line 149
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-static {p0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    throw v2

    .line 157
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 158
    .line 159
    invoke-static {v0, v7}, LM2/W$a;->a(LM2/W$a;Landroid/net/Uri;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    new-instance v0, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p0

    .line 182
    :cond_6
    invoke-virtual {p0}, LM2/W;->J()Lcom/facebook/imagepipeline/producers/a0;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    goto :goto_0

    .line 187
    :cond_7
    invoke-virtual {p0}, LM2/W;->L()Lcom/facebook/imagepipeline/producers/a0;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    goto :goto_0

    .line 192
    :cond_8
    invoke-virtual {p0}, LM2/W;->R()Lcom/facebook/imagepipeline/producers/a0;

    .line 193
    .line 194
    .line 195
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 196
    :goto_0
    invoke-static {}, LY2/b;->b()V

    .line 197
    .line 198
    .line 199
    return-object p0

    .line 200
    :catchall_0
    move-exception p0

    .line 201
    invoke-static {}, LY2/b;->b()V

    .line 202
    .line 203
    .line 204
    throw p0
.end method

.method public final I()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->I:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final J()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->u:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final K()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->E:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final L()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->t:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final M()Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    iget-object p0, p0, LM2/W;->z:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getValue(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 13
    .line 14
    return-object p0
.end method

.method public final N()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->C:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final O()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->H:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final P()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->F:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final Q()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->D:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final R()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->s:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final S()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->v:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final T()Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    iget-object p0, p0, LM2/W;->x:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getValue(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 13
    .line 14
    return-object p0
.end method

.method public final V()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/W;->G:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final j0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    const-string v0, "inputProducer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LY2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "newDecodeProducer(...)"

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LM2/C;->j(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/p;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, p1}, LM2/W;->i0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    const-string v0, "ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence"

    .line 29
    .line 30
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LM2/C;->j(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/p;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0, p1}, LM2/W;->i0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 43
    .line 44
    .line 45
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    invoke-static {}, LY2/b;->b()V

    .line 47
    .line 48
    .line 49
    return-object p0

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    invoke-static {}, LY2/b;->b()V

    .line 52
    .line 53
    .line 54
    throw p0
.end method

.method public final declared-synchronized m0(Lcom/facebook/imagepipeline/producers/U;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "networkFetcher"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence"

    .line 8
    .line 9
    invoke-static {}, LY2/b;->d()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LM2/C;->y(Lcom/facebook/imagepipeline/producers/U;)Lcom/facebook/imagepipeline/producers/a0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v0, "newNetworkFetchProducer(...)"

    .line 24
    .line 25
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0, p1}, LM2/W;->o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, LM2/C;->a(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string v0, "newAddImageTransformMetaDataProducer(...)"

    .line 37
    .line 38
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 42
    .line 43
    iget-boolean v1, p0, LM2/W;->d:Z

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    iget-object v1, p0, LM2/W;->g:LM2/n;

    .line 48
    .line 49
    sget-object v4, LM2/n;->c:LM2/n;

    .line 50
    .line 51
    if-eq v1, v4, :cond_0

    .line 52
    .line 53
    move v2, v3

    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    goto :goto_3

    .line 57
    :cond_0
    :goto_0
    iget-object v1, p0, LM2/W;->k:LZ2/d;

    .line 58
    .line 59
    invoke-virtual {v0, p1, v2, v1}, LM2/C;->D(Lcom/facebook/imagepipeline/producers/a0;ZLZ2/d;)Lcom/facebook/imagepipeline/producers/h0;

    .line 60
    .line 61
    .line 62
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    monitor-exit p0

    .line 64
    return-object p1

    .line 65
    :cond_1
    :try_start_1
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    .line 67
    .line 68
    :try_start_2
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, LM2/C;->y(Lcom/facebook/imagepipeline/producers/U;)Lcom/facebook/imagepipeline/producers/a0;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const-string v0, "newNetworkFetchProducer(...)"

    .line 75
    .line 76
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p0, p1}, LM2/W;->o0(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1}, LM2/C;->a(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const-string v0, "newAddImageTransformMetaDataProducer(...)"

    .line 88
    .line 89
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, LM2/W;->b:LM2/C;

    .line 93
    .line 94
    iget-boolean v1, p0, LM2/W;->d:Z

    .line 95
    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v1, p0, LM2/W;->g:LM2/n;

    .line 99
    .line 100
    sget-object v4, LM2/n;->c:LM2/n;

    .line 101
    .line 102
    if-eq v1, v4, :cond_2

    .line 103
    .line 104
    move v2, v3

    .line 105
    goto :goto_1

    .line 106
    :catchall_1
    move-exception p1

    .line 107
    goto :goto_2

    .line 108
    :cond_2
    :goto_1
    iget-object v1, p0, LM2/W;->k:LZ2/d;

    .line 109
    .line 110
    invoke-virtual {v0, p1, v2, v1}, LM2/C;->D(Lcom/facebook/imagepipeline/producers/a0;ZLZ2/d;)Lcom/facebook/imagepipeline/producers/h0;

    .line 111
    .line 112
    .line 113
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 114
    :try_start_3
    invoke-static {}, LY2/b;->b()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 115
    .line 116
    .line 117
    monitor-exit p0

    .line 118
    return-object p1

    .line 119
    :goto_2
    :try_start_4
    invoke-static {}, LY2/b;->b()V

    .line 120
    .line 121
    .line 122
    throw p1

    .line 123
    :goto_3
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 124
    throw p1
.end method

.method public final x()Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    iget-object p0, p0, LM2/W;->B:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getValue(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 13
    .line 14
    return-object p0
.end method

.method public final y()Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    iget-object p0, p0, LM2/W;->A:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getValue(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 13
    .line 14
    return-object p0
.end method

.method public final z()Lcom/facebook/imagepipeline/producers/a0;
    .locals 1

    .line 1
    iget-object p0, p0, LM2/W;->w:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getValue(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast p0, Lcom/facebook/imagepipeline/producers/a0;

    .line 13
    .line 14
    return-object p0
.end method
