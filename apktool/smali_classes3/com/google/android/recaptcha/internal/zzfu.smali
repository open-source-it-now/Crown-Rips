.class final Lcom/google/android/recaptcha/internal/zzfu;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field zza:I

.field final synthetic zzb:Lcom/google/android/recaptcha/internal/zzgb;

.field final synthetic zzc:J

.field private synthetic zzd:Ljava/lang/Object;


# direct methods
.method constructor <init>(Lcom/google/android/recaptcha/internal/zzgb;JLo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzb:Lcom/google/android/recaptcha/internal/zzgb;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzc:J

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/recaptcha/internal/zzfu;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzb:Lcom/google/android/recaptcha/internal/zzgb;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzc:J

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3, p2}, Lcom/google/android/recaptcha/internal/zzfu;-><init>(Lcom/google/android/recaptcha/internal/zzgb;JLo8/c;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/google/android/recaptcha/internal/zzfu;->zzd:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/google/android/recaptcha/internal/zzfu;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/google/android/recaptcha/internal/zzfu;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/google/android/recaptcha/internal/zzfu;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zza:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :catch_0
    move-exception v0

    .line 21
    move-object p1, v0

    .line 22
    goto :goto_3

    .line 23
    :cond_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzd:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 30
    .line 31
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzd:Ljava/lang/Object;

    .line 39
    .line 40
    move-object v1, p1

    .line 41
    check-cast v1, Lcom/google/android/recaptcha/internal/zzhk;

    .line 42
    .line 43
    iget-object p1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzb:Lcom/google/android/recaptcha/internal/zzgb;

    .line 44
    .line 45
    iget-wide v5, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzc:J

    .line 46
    .line 47
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzd:Ljava/lang/Object;

    .line 48
    .line 49
    iput v3, p0, Lcom/google/android/recaptcha/internal/zzfu;->zza:I

    .line 50
    .line 51
    invoke-static {p1, v5, v6, p0}, Lcom/google/android/recaptcha/internal/zzgb;->zzi(Lcom/google/android/recaptcha/internal/zzgb;JLo8/c;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eq p1, v0, :cond_a

    .line 56
    .line 57
    :goto_0
    check-cast p1, Lcom/google/android/recaptcha/internal/zzhg;

    .line 58
    .line 59
    iput-object v4, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzd:Ljava/lang/Object;

    .line 60
    .line 61
    iput v2, p0, Lcom/google/android/recaptcha/internal/zzfu;->zza:I

    .line 62
    .line 63
    invoke-virtual {p1, v1, p0}, Lcom/google/android/recaptcha/internal/zzhg;->zza(Lcom/google/android/recaptcha/internal/zzhk;Lo8/c;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-eq p1, v0, :cond_a

    .line 68
    .line 69
    :goto_1
    :try_start_1
    iget-object p1, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzb:Lcom/google/android/recaptcha/internal/zzgb;

    .line 70
    .line 71
    new-instance v1, Lcom/google/android/recaptcha/internal/zzft;

    .line 72
    .line 73
    iget-wide v2, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzc:J

    .line 74
    .line 75
    invoke-direct {v1, v2, v3, p1, v4}, Lcom/google/android/recaptcha/internal/zzft;-><init>(JLcom/google/android/recaptcha/internal/zzgb;Lo8/c;)V

    .line 76
    .line 77
    .line 78
    const/4 v2, 0x3

    .line 79
    iput v2, p0, Lcom/google/android/recaptcha/internal/zzfu;->zza:I

    .line 80
    .line 81
    invoke-static {p1, v1, p0}, Lcom/google/android/recaptcha/internal/zzgb;->zzh(Lcom/google/android/recaptcha/internal/zzgb;Lkotlin/jvm/functions/Function1;Lo8/c;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_3

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_3
    :goto_2
    check-cast p1, Ljava/lang/Number;

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    iget-wide v2, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzc:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 95
    .line 96
    sub-long/2addr v2, v0

    .line 97
    const-wide/16 v0, 0x1f4

    .line 98
    .line 99
    cmp-long p1, v2, v0

    .line 100
    .line 101
    if-ltz p1, :cond_4

    .line 102
    .line 103
    invoke-static {v2, v3}, Lkotlin/coroutines/jvm/internal/b;->d(J)Ljava/lang/Long;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :cond_4
    :try_start_2
    new-instance v5, Lcom/google/android/recaptcha/internal/zzcg;

    .line 109
    .line 110
    sget-object v6, Lcom/google/android/recaptcha/internal/zzce;->zzc:Lcom/google/android/recaptcha/internal/zzce;

    .line 111
    .line 112
    sget-object v7, Lcom/google/android/recaptcha/internal/zzcd;->zzas:Lcom/google/android/recaptcha/internal/zzcd;

    .line 113
    .line 114
    const/16 v10, 0xc

    .line 115
    .line 116
    const/4 v11, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    const/4 v9, 0x0

    .line 119
    invoke-direct/range {v5 .. v11}, Lcom/google/android/recaptcha/internal/zzcg;-><init>(Lcom/google/android/recaptcha/internal/zzce;Lcom/google/android/recaptcha/internal/zzcd;Ljava/lang/String;Ljava/lang/Exception;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 120
    .line 121
    .line 122
    throw v5
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 123
    :goto_3
    instance-of v0, p1, Lcom/google/android/recaptcha/internal/zzcg;

    .line 124
    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    move-object v4, p1

    .line 128
    check-cast v4, Lcom/google/android/recaptcha/internal/zzcg;

    .line 129
    .line 130
    :cond_5
    if-nez v4, :cond_6

    .line 131
    .line 132
    new-instance v5, Lcom/google/android/recaptcha/internal/zzcg;

    .line 133
    .line 134
    sget-object v6, Lcom/google/android/recaptcha/internal/zzce;->zzc:Lcom/google/android/recaptcha/internal/zzce;

    .line 135
    .line 136
    sget-object v7, Lcom/google/android/recaptcha/internal/zzcd;->zzas:Lcom/google/android/recaptcha/internal/zzcd;

    .line 137
    .line 138
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    const/16 v10, 0x8

    .line 143
    .line 144
    const/4 v11, 0x0

    .line 145
    const/4 v9, 0x0

    .line 146
    invoke-direct/range {v5 .. v11}, Lcom/google/android/recaptcha/internal/zzcg;-><init>(Lcom/google/android/recaptcha/internal/zzce;Lcom/google/android/recaptcha/internal/zzcd;Ljava/lang/String;Ljava/lang/Exception;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 147
    .line 148
    .line 149
    move-object v4, v5

    .line 150
    :cond_6
    iget-object p0, p0, Lcom/google/android/recaptcha/internal/zzfu;->zzb:Lcom/google/android/recaptcha/internal/zzgb;

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/google/android/recaptcha/internal/zzgb;->zze()Lcom/google/android/recaptcha/internal/zzdv;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-static {}, Lcom/google/android/recaptcha/internal/zzdv;->zza()Lcom/google/android/recaptcha/internal/zzdr;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-nez p1, :cond_8

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/google/android/recaptcha/internal/zzgb;->zze()Lcom/google/android/recaptcha/internal/zzdv;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-static {}, Lcom/google/android/recaptcha/internal/zzdv;->zzc()Lcom/google/android/recaptcha/internal/zzdt;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-eqz p1, :cond_7

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_7
    throw v4

    .line 182
    :cond_8
    :goto_4
    invoke-static {p0}, Lcom/google/android/recaptcha/internal/zzgb;->zzc(Lcom/google/android/recaptcha/internal/zzgb;)Lcom/google/android/recaptcha/internal/zzcg;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    if-eqz p0, :cond_9

    .line 187
    .line 188
    move-object v4, p0

    .line 189
    :cond_9
    throw v4

    .line 190
    :cond_a
    :goto_5
    return-object v0
.end method
