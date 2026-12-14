.class public final Lcom/google/android/recaptcha/internal/zzcx;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final zza:Lcom/google/android/recaptcha/internal/zzcx;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/recaptcha/internal/zzcx;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/recaptcha/internal/zzcx;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/recaptcha/internal/zzcx;->zza:Lcom/google/android/recaptcha/internal/zzcx;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final zzc(JIJJDLkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    new-instance v0, Lcom/google/android/recaptcha/internal/zzcw;

    .line 2
    .line 3
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/16 v1, 0x14

    .line 7
    .line 8
    const-wide/16 v2, 0x64

    .line 9
    .line 10
    const-wide/16 v4, 0x3e8

    .line 11
    .line 12
    move-object/from16 v8, p9

    .line 13
    .line 14
    invoke-direct/range {v0 .. v9}, Lcom/google/android/recaptcha/internal/zzcw;-><init>(IJJDLkotlin/jvm/functions/Function1;Lo8/c;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 p2, p10

    .line 18
    .line 19
    invoke-static {p0, p1, v0, p2}, LP9/c1;->c(JLkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final zza(IJJDLkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p9

    .line 2
    .line 3
    instance-of v1, v0, Lcom/google/android/recaptcha/internal/zzcu;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/google/android/recaptcha/internal/zzcu;

    .line 9
    .line 10
    iget v2, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzh:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzh:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lcom/google/android/recaptcha/internal/zzcu;

    .line 23
    .line 24
    move-object/from16 v2, p0

    .line 25
    .line 26
    invoke-direct {v1, v2, v0}, Lcom/google/android/recaptcha/internal/zzcu;-><init>(Lcom/google/android/recaptcha/internal/zzcx;Lo8/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzf:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget v3, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzh:I

    .line 36
    .line 37
    const/4 v4, 0x3

    .line 38
    const/4 v5, 0x2

    .line 39
    const/4 v6, 0x1

    .line 40
    if-eqz v3, :cond_4

    .line 41
    .line 42
    if-eq v3, v6, :cond_3

    .line 43
    .line 44
    if-eq v3, v5, :cond_2

    .line 45
    .line 46
    if-ne v3, v4, :cond_1

    .line 47
    .line 48
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_2
    iget v3, v1, Lcom/google/android/recaptcha/internal/zzcu;->zze:I

    .line 61
    .line 62
    iget v7, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzd:I

    .line 63
    .line 64
    iget-wide v8, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzb:D

    .line 65
    .line 66
    iget-wide v10, v1, Lcom/google/android/recaptcha/internal/zzcu;->zza:J

    .line 67
    .line 68
    iget-object v12, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzi:Lkotlin/jvm/internal/D;

    .line 69
    .line 70
    iget-object v13, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzc:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v13, Lkotlin/jvm/functions/Function1;

    .line 73
    .line 74
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :goto_1
    move-wide/from16 v16, v10

    .line 78
    .line 79
    move-object v10, v1

    .line 80
    move-wide/from16 v0, v16

    .line 81
    .line 82
    move v11, v7

    .line 83
    move v7, v3

    .line 84
    move-object v3, v13

    .line 85
    goto/16 :goto_3

    .line 86
    .line 87
    :cond_3
    iget v3, v1, Lcom/google/android/recaptcha/internal/zzcu;->zze:I

    .line 88
    .line 89
    iget v7, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzd:I

    .line 90
    .line 91
    iget-wide v8, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzb:D

    .line 92
    .line 93
    iget-wide v10, v1, Lcom/google/android/recaptcha/internal/zzcu;->zza:J

    .line 94
    .line 95
    iget-object v12, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzi:Lkotlin/jvm/internal/D;

    .line 96
    .line 97
    iget-object v13, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzc:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v13, Lkotlin/jvm/functions/Function1;

    .line 100
    .line 101
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 102
    .line 103
    .line 104
    return-object v0

    .line 105
    :cond_4
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 109
    .line 110
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 111
    .line 112
    .line 113
    move-wide/from16 v7, p2

    .line 114
    .line 115
    iput-wide v7, v0, Lkotlin/jvm/internal/D;->a:J

    .line 116
    .line 117
    add-int/lit8 v3, p1, -0x1

    .line 118
    .line 119
    const/4 v7, 0x0

    .line 120
    move-object v9, v0

    .line 121
    move-object v10, v1

    .line 122
    move v11, v3

    .line 123
    move v12, v7

    .line 124
    move-wide/from16 v0, p4

    .line 125
    .line 126
    move-wide/from16 v7, p6

    .line 127
    .line 128
    move-object/from16 v3, p8

    .line 129
    .line 130
    :goto_2
    if-ge v12, v11, :cond_6

    .line 131
    .line 132
    :try_start_1
    iput-object v3, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzc:Ljava/lang/Object;

    .line 133
    .line 134
    iput-object v9, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzi:Lkotlin/jvm/internal/D;

    .line 135
    .line 136
    iput-wide v0, v10, Lcom/google/android/recaptcha/internal/zzcu;->zza:J

    .line 137
    .line 138
    iput-wide v7, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzb:D

    .line 139
    .line 140
    iput v11, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzd:I

    .line 141
    .line 142
    iput v12, v10, Lcom/google/android/recaptcha/internal/zzcu;->zze:I

    .line 143
    .line 144
    iput v6, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzh:I

    .line 145
    .line 146
    invoke-interface {v3, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 150
    if-ne v0, v2, :cond_5

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_5
    return-object v0

    .line 154
    :catch_0
    move-object v13, v3

    .line 155
    move v3, v12

    .line 156
    move-object v12, v9

    .line 157
    move-wide v8, v7

    .line 158
    move v7, v11

    .line 159
    move-wide/from16 v16, v0

    .line 160
    .line 161
    move-object v1, v10

    .line 162
    move-wide/from16 v10, v16

    .line 163
    .line 164
    :catch_1
    iget-wide v14, v12, Lkotlin/jvm/internal/D;->a:J

    .line 165
    .line 166
    long-to-double v14, v14

    .line 167
    mul-double/2addr v14, v8

    .line 168
    double-to-long v14, v14

    .line 169
    invoke-static {v14, v15, v10, v11}, Lkotlin/ranges/f;->h(JJ)J

    .line 170
    .line 171
    .line 172
    move-result-wide v14

    .line 173
    iput-wide v14, v12, Lkotlin/jvm/internal/D;->a:J

    .line 174
    .line 175
    iput-object v13, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzc:Ljava/lang/Object;

    .line 176
    .line 177
    iput-object v12, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzi:Lkotlin/jvm/internal/D;

    .line 178
    .line 179
    iput-wide v10, v1, Lcom/google/android/recaptcha/internal/zzcu;->zza:J

    .line 180
    .line 181
    iput-wide v8, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzb:D

    .line 182
    .line 183
    iput v7, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzd:I

    .line 184
    .line 185
    iput v3, v1, Lcom/google/android/recaptcha/internal/zzcu;->zze:I

    .line 186
    .line 187
    iput v5, v1, Lcom/google/android/recaptcha/internal/zzcu;->zzh:I

    .line 188
    .line 189
    invoke-static {v14, v15, v1}, LP9/Z;->a(JLo8/c;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-eq v0, v2, :cond_7

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :goto_3
    add-int/2addr v7, v6

    .line 197
    move-object/from16 v16, v12

    .line 198
    .line 199
    move v12, v7

    .line 200
    move-wide v7, v8

    .line 201
    move-object/from16 v9, v16

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_6
    const/4 v0, 0x0

    .line 205
    iput-object v0, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzc:Ljava/lang/Object;

    .line 206
    .line 207
    iput-object v0, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzi:Lkotlin/jvm/internal/D;

    .line 208
    .line 209
    iput v4, v10, Lcom/google/android/recaptcha/internal/zzcu;->zzh:I

    .line 210
    .line 211
    invoke-interface {v3, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    if-eq v0, v2, :cond_7

    .line 216
    .line 217
    return-object v0

    .line 218
    :cond_7
    :goto_4
    return-object v2
.end method

.method public final zzb(Lkotlin/jvm/functions/Function1;JJDLkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p9

    .line 2
    .line 3
    instance-of v1, v0, Lcom/google/android/recaptcha/internal/zzcv;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/google/android/recaptcha/internal/zzcv;

    .line 9
    .line 10
    iget v2, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzh:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzh:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lcom/google/android/recaptcha/internal/zzcv;

    .line 23
    .line 24
    move-object/from16 v2, p0

    .line 25
    .line 26
    invoke-direct {v1, v2, v0}, Lcom/google/android/recaptcha/internal/zzcv;-><init>(Lcom/google/android/recaptcha/internal/zzcx;Lo8/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzf:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget v3, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzh:I

    .line 36
    .line 37
    const/4 v4, 0x2

    .line 38
    const/4 v5, 0x1

    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    if-eq v3, v5, :cond_2

    .line 42
    .line 43
    if-ne v3, v4, :cond_1

    .line 44
    .line 45
    iget-wide v6, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzd:J

    .line 46
    .line 47
    iget-wide v8, v1, Lcom/google/android/recaptcha/internal/zzcv;->zze:D

    .line 48
    .line 49
    iget-wide v10, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzc:J

    .line 50
    .line 51
    iget-object v3, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzb:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 54
    .line 55
    iget-object v12, v1, Lcom/google/android/recaptcha/internal/zzcv;->zza:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v12, Lkotlin/jvm/functions/Function1;

    .line 58
    .line 59
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :goto_1
    move-object v14, v12

    .line 63
    move-object v12, v1

    .line 64
    move-object v1, v14

    .line 65
    move-wide v14, v10

    .line 66
    move-wide v10, v8

    .line 67
    move-wide v8, v14

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0

    .line 77
    :cond_2
    iget-wide v6, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzd:J

    .line 78
    .line 79
    iget-wide v8, v1, Lcom/google/android/recaptcha/internal/zzcv;->zze:D

    .line 80
    .line 81
    iget-wide v10, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzc:J

    .line 82
    .line 83
    iget-object v3, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzb:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 86
    .line 87
    iget-object v12, v1, Lcom/google/android/recaptcha/internal/zzcv;->zza:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v12, Lkotlin/jvm/functions/Function1;

    .line 90
    .line 91
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    return-object v0

    .line 95
    :catch_0
    move-exception v0

    .line 96
    goto :goto_3

    .line 97
    :cond_3
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    move-wide/from16 v6, p2

    .line 101
    .line 102
    move-wide/from16 v8, p4

    .line 103
    .line 104
    move-wide/from16 v10, p6

    .line 105
    .line 106
    move-object/from16 v3, p8

    .line 107
    .line 108
    move-object v12, v1

    .line 109
    move-object/from16 v1, p1

    .line 110
    .line 111
    :goto_2
    :try_start_1
    iput-object v1, v12, Lcom/google/android/recaptcha/internal/zzcv;->zza:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v3, v12, Lcom/google/android/recaptcha/internal/zzcv;->zzb:Ljava/lang/Object;

    .line 114
    .line 115
    iput-wide v8, v12, Lcom/google/android/recaptcha/internal/zzcv;->zzc:J

    .line 116
    .line 117
    iput-wide v10, v12, Lcom/google/android/recaptcha/internal/zzcv;->zze:D

    .line 118
    .line 119
    iput-wide v6, v12, Lcom/google/android/recaptcha/internal/zzcv;->zzd:J

    .line 120
    .line 121
    iput v5, v12, Lcom/google/android/recaptcha/internal/zzcv;->zzh:I

    .line 122
    .line 123
    invoke-interface {v3, v12}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 127
    if-ne v0, v2, :cond_4

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_4
    return-object v0

    .line 131
    :catch_1
    move-exception v0

    .line 132
    move-object v14, v12

    .line 133
    move-object v12, v1

    .line 134
    move-object v1, v14

    .line 135
    move-wide v14, v10

    .line 136
    move-wide v10, v8

    .line 137
    move-wide v8, v14

    .line 138
    :goto_3
    invoke-interface {v12, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v13

    .line 142
    check-cast v13, Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    if-eqz v13, :cond_6

    .line 149
    .line 150
    long-to-double v6, v6

    .line 151
    mul-double/2addr v6, v8

    .line 152
    double-to-long v6, v6

    .line 153
    invoke-static {v6, v7, v10, v11}, Lkotlin/ranges/f;->h(JJ)J

    .line 154
    .line 155
    .line 156
    move-result-wide v6

    .line 157
    iput-object v12, v1, Lcom/google/android/recaptcha/internal/zzcv;->zza:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v3, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzb:Ljava/lang/Object;

    .line 160
    .line 161
    iput-wide v10, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzc:J

    .line 162
    .line 163
    iput-wide v8, v1, Lcom/google/android/recaptcha/internal/zzcv;->zze:D

    .line 164
    .line 165
    iput-wide v6, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzd:J

    .line 166
    .line 167
    iput v4, v1, Lcom/google/android/recaptcha/internal/zzcv;->zzh:I

    .line 168
    .line 169
    invoke-static {v6, v7, v1}, LP9/Z;->a(JLo8/c;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-eq v0, v2, :cond_5

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_5
    :goto_4
    return-object v2

    .line 177
    :cond_6
    throw v0
.end method
