.class final Lcom/google/android/recaptcha/internal/zzfq;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field zza:Ljava/lang/Object;

.field zzb:D

.field zzc:I

.field final synthetic zzd:Lcom/google/android/recaptcha/internal/zzgb;

.field final synthetic zze:J

.field final synthetic zzf:Ljava/lang/String;

.field final synthetic zzg:Lcom/google/android/recaptcha/RecaptchaAction;

.field private synthetic zzh:Ljava/lang/Object;


# direct methods
.method constructor <init>(Lcom/google/android/recaptcha/internal/zzgb;JLjava/lang/String;Lcom/google/android/recaptcha/RecaptchaAction;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzd:Lcom/google/android/recaptcha/internal/zzgb;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/google/android/recaptcha/internal/zzfq;->zze:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzf:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzg:Lcom/google/android/recaptcha/RecaptchaAction;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 7

    .line 1
    new-instance v0, Lcom/google/android/recaptcha/internal/zzfq;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzd:Lcom/google/android/recaptcha/internal/zzgb;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/google/android/recaptcha/internal/zzfq;->zze:J

    .line 6
    .line 7
    iget-object v4, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzf:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzg:Lcom/google/android/recaptcha/RecaptchaAction;

    .line 10
    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Lcom/google/android/recaptcha/internal/zzfq;-><init>(Lcom/google/android/recaptcha/internal/zzgb;JLjava/lang/String;Lcom/google/android/recaptcha/RecaptchaAction;Lo8/c;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 2
    .line 3
    check-cast p2, Lo8/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/google/android/recaptcha/internal/zzfq;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/google/android/recaptcha/internal/zzfq;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/google/android/recaptcha/internal/zzfq;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    packed-switch v1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lcom/google/android/recaptcha/internal/zzyg;

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto/16 :goto_7

    .line 19
    .line 20
    :pswitch_0
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v3, Lcom/google/android/recaptcha/internal/zzyg;

    .line 27
    .line 28
    :try_start_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 29
    .line 30
    .line 31
    move-object v10, v3

    .line 32
    move-object v3, p1

    .line 33
    move-object p1, v10

    .line 34
    goto/16 :goto_6

    .line 35
    .line 36
    :pswitch_1
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 39
    .line 40
    :try_start_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 41
    .line 42
    .line 43
    goto/16 :goto_5

    .line 44
    .line 45
    :pswitch_2
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 48
    .line 49
    iget-object v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v3, Lcom/google/android/recaptcha/internal/zzhk;

    .line 52
    .line 53
    :try_start_3
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 54
    .line 55
    .line 56
    goto/16 :goto_4

    .line 57
    .line 58
    :pswitch_3
    iget-wide v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzb:D

    .line 59
    .line 60
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 63
    .line 64
    :try_start_4
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_4
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 65
    .line 66
    .line 67
    goto/16 :goto_3

    .line 68
    .line 69
    :pswitch_4
    iget-wide v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzb:D

    .line 70
    .line 71
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 74
    .line 75
    iget-object v5, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v5, Lcom/google/android/recaptcha/internal/zzhk;

    .line 78
    .line 79
    :try_start_5
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_5
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 80
    .line 81
    .line 82
    goto/16 :goto_2

    .line 83
    .line 84
    :pswitch_5
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 87
    .line 88
    :try_start_6
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_6
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_6
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 95
    .line 96
    iget-object v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v3, Lcom/google/android/recaptcha/internal/zzhk;

    .line 99
    .line 100
    :try_start_7
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_7
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :pswitch_7
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 108
    .line 109
    move-object v1, p1

    .line 110
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 111
    .line 112
    :try_start_8
    iget-object p1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzd:Lcom/google/android/recaptcha/internal/zzgb;

    .line 113
    .line 114
    iget-wide v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zze:J

    .line 115
    .line 116
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 117
    .line 118
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 119
    .line 120
    const/4 v5, 0x1

    .line 121
    iput v5, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 122
    .line 123
    new-instance v5, Lcom/google/android/recaptcha/internal/zzfu;

    .line 124
    .line 125
    invoke-direct {v5, p1, v3, v4, v2}, Lcom/google/android/recaptcha/internal/zzfu;-><init>(Lcom/google/android/recaptcha/internal/zzgb;JLo8/c;)V

    .line 126
    .line 127
    .line 128
    new-instance p1, Lcom/google/android/recaptcha/internal/zzhg;

    .line 129
    .line 130
    invoke-direct {p1, v5}, Lcom/google/android/recaptcha/internal/zzhg;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 131
    .line 132
    .line 133
    if-eq p1, v0, :cond_1

    .line 134
    .line 135
    move-object v3, v1

    .line 136
    :goto_0
    check-cast p1, Lcom/google/android/recaptcha/internal/zzhg;

    .line 137
    .line 138
    iput-object v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 139
    .line 140
    iput-object v2, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 141
    .line 142
    const/4 v4, 0x2

    .line 143
    iput v4, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 144
    .line 145
    invoke-virtual {p1, v1, p0}, Lcom/google/android/recaptcha/internal/zzhg;->zza(Lcom/google/android/recaptcha/internal/zzhk;Lo8/c;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    if-eq p1, v0, :cond_1

    .line 150
    .line 151
    move-object v1, v3

    .line 152
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 155
    .line 156
    .line 157
    move-result-wide v3

    .line 158
    long-to-double v3, v3

    .line 159
    iget-object p1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzd:Lcom/google/android/recaptcha/internal/zzgb;

    .line 160
    .line 161
    invoke-static {p1}, Lcom/google/android/recaptcha/internal/zzgb;->zzf(Lcom/google/android/recaptcha/internal/zzgb;)Lcom/google/android/recaptcha/internal/zzfp;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    iget-object v5, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzf:Ljava/lang/String;

    .line 166
    .line 167
    const-wide v6, 0x3fdccccccccccccdL    # 0.45

    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    mul-double/2addr v6, v3

    .line 173
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 176
    .line 177
    const-wide v8, 0x3fe199999999999aL    # 0.55

    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    mul-double/2addr v3, v8

    .line 183
    iput-wide v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzb:D

    .line 184
    .line 185
    const/4 v8, 0x3

    .line 186
    iput v8, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 187
    .line 188
    double-to-long v6, v6

    .line 189
    invoke-virtual {p1, v5, v6, v7, p0}, Lcom/google/android/recaptcha/internal/zzfp;->zzl(Ljava/lang/String;JLo8/c;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    if-eq p1, v0, :cond_1

    .line 194
    .line 195
    move-object v5, v1

    .line 196
    :goto_2
    check-cast p1, Lcom/google/android/recaptcha/internal/zzhf;

    .line 197
    .line 198
    iput-object v5, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v2, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 201
    .line 202
    iput-wide v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzb:D

    .line 203
    .line 204
    const/4 v6, 0x4

    .line 205
    iput v6, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 206
    .line 207
    invoke-virtual {p1, v1, p0}, Lcom/google/android/recaptcha/internal/zzhf;->zza(Lcom/google/android/recaptcha/internal/zzhk;Lo8/c;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    if-eq p1, v0, :cond_1

    .line 212
    .line 213
    move-object v1, v5

    .line 214
    :goto_3
    check-cast p1, Lcom/google/android/recaptcha/internal/zzxx;

    .line 215
    .line 216
    iget-object v5, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzd:Lcom/google/android/recaptcha/internal/zzgb;

    .line 217
    .line 218
    invoke-static {v5}, Lcom/google/android/recaptcha/internal/zzgb;->zzf(Lcom/google/android/recaptcha/internal/zzgb;)Lcom/google/android/recaptcha/internal/zzfp;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    iget-object v7, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzg:Lcom/google/android/recaptcha/RecaptchaAction;

    .line 223
    .line 224
    invoke-static {v5}, Lcom/google/android/recaptcha/internal/zzgb;->zzg(Lcom/google/android/recaptcha/internal/zzgb;)Lcom/google/android/recaptcha/internal/zzxn;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    if-nez v8, :cond_0

    .line 229
    .line 230
    move-object v8, v2

    .line 231
    :cond_0
    invoke-virtual {v6, v7, p1, v8}, Lcom/google/android/recaptcha/internal/zzfp;->zzk(Lcom/google/android/recaptcha/RecaptchaAction;Lcom/google/android/recaptcha/internal/zzxx;Lcom/google/android/recaptcha/internal/zzxn;)Lcom/google/android/recaptcha/internal/zzye;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-static {v5}, Lcom/google/android/recaptcha/internal/zzgb;->zzf(Lcom/google/android/recaptcha/internal/zzgb;)Lcom/google/android/recaptcha/internal/zzfp;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    double-to-long v3, v3

    .line 240
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 241
    .line 242
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 243
    .line 244
    const/4 v6, 0x5

    .line 245
    iput v6, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 246
    .line 247
    invoke-virtual {v5, p1, v3, v4, p0}, Lcom/google/android/recaptcha/internal/zzfp;->zzm(Lcom/google/android/recaptcha/internal/zzye;JLo8/c;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    if-eq p1, v0, :cond_1

    .line 252
    .line 253
    move-object v3, v1

    .line 254
    :goto_4
    check-cast p1, Lcom/google/android/recaptcha/internal/zzhf;

    .line 255
    .line 256
    iput-object v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 257
    .line 258
    iput-object v2, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 259
    .line 260
    const/4 v4, 0x6

    .line 261
    iput v4, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 262
    .line 263
    invoke-virtual {p1, v1, p0}, Lcom/google/android/recaptcha/internal/zzhf;->zza(Lcom/google/android/recaptcha/internal/zzhk;Lo8/c;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    if-eq p1, v0, :cond_1

    .line 268
    .line 269
    move-object v1, v3

    .line 270
    :goto_5
    check-cast p1, Lcom/google/android/recaptcha/internal/zzyg;

    .line 271
    .line 272
    iget-object v3, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzd:Lcom/google/android/recaptcha/internal/zzgb;

    .line 273
    .line 274
    invoke-static {v3}, Lcom/google/android/recaptcha/internal/zzgb;->zzf(Lcom/google/android/recaptcha/internal/zzgb;)Lcom/google/android/recaptcha/internal/zzfp;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 279
    .line 280
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 281
    .line 282
    const/4 v4, 0x7

    .line 283
    iput v4, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 284
    .line 285
    invoke-virtual {v3, p1, p0}, Lcom/google/android/recaptcha/internal/zzfp;->zzo(Lcom/google/android/recaptcha/internal/zzyg;Lo8/c;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    if-eq v3, v0, :cond_1

    .line 290
    .line 291
    :goto_6
    check-cast v3, Lcom/google/android/recaptcha/internal/zzhf;

    .line 292
    .line 293
    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzh:Ljava/lang/Object;

    .line 294
    .line 295
    iput-object v2, p0, Lcom/google/android/recaptcha/internal/zzfq;->zza:Ljava/lang/Object;

    .line 296
    .line 297
    const/16 v2, 0x8

    .line 298
    .line 299
    iput v2, p0, Lcom/google/android/recaptcha/internal/zzfq;->zzc:I

    .line 300
    .line 301
    invoke-static {v1, v3, p0}, Lcom/google/android/recaptcha/internal/zzhj;->zzb(Lcom/google/android/recaptcha/internal/zzhk;Lcom/google/android/recaptcha/internal/zzhf;Lo8/c;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    if-eq p0, v0, :cond_1

    .line 306
    .line 307
    move-object p0, p1

    .line 308
    :goto_7
    invoke-virtual {p0}, Lcom/google/android/recaptcha/internal/zzyg;->zzj()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object p0
    :try_end_8
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    .line 312
    return-object p0

    .line 313
    :cond_1
    return-object v0

    .line 314
    :catch_0
    move-exception v0

    .line 315
    move-object p0, v0

    .line 316
    new-instance v0, Lcom/google/android/recaptcha/internal/zzcg;

    .line 317
    .line 318
    sget-object v1, Lcom/google/android/recaptcha/internal/zzce;->zzb:Lcom/google/android/recaptcha/internal/zzce;

    .line 319
    .line 320
    sget-object v2, Lcom/google/android/recaptcha/internal/zzcd;->zzaB:Lcom/google/android/recaptcha/internal/zzcd;

    .line 321
    .line 322
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    const/16 v5, 0x8

    .line 327
    .line 328
    const/4 v6, 0x0

    .line 329
    const/4 v4, 0x0

    .line 330
    invoke-direct/range {v0 .. v6}, Lcom/google/android/recaptcha/internal/zzcg;-><init>(Lcom/google/android/recaptcha/internal/zzce;Lcom/google/android/recaptcha/internal/zzcd;Ljava/lang/String;Ljava/lang/Exception;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 331
    .line 332
    .line 333
    throw v0

    .line 334
    :catch_1
    move-exception v0

    .line 335
    move-object p0, v0

    .line 336
    throw p0

    .line 337
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
