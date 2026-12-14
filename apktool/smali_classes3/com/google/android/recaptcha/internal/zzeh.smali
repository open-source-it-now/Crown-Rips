.class public final Lcom/google/android/recaptcha/internal/zzeh;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final zza:Landroid/app/Application;

.field private final zzb:LY9/a;

.field private zzc:Lcom/google/android/recaptcha/internal/zzeq;

.field private final zzd:Lkotlin/Lazy;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzeh;->zza:Landroid/app/Application;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {v2, v0, v1}, LY9/g;->b(ZILjava/lang/Object;)LY9/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/android/recaptcha/internal/zzeh;->zzb:LY9/a;

    .line 14
    .line 15
    sget v0, Lcom/google/android/recaptcha/internal/zzby;->zza:I

    .line 16
    .line 17
    sget-object v0, Lcom/google/android/recaptcha/internal/zzef;->zza:Lcom/google/android/recaptcha/internal/zzef;

    .line 18
    .line 19
    invoke-static {v0}, Ll8/g;->a(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/google/android/recaptcha/internal/zzeh;->zzd:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/google/android/recaptcha/internal/zzdp;->zza(Landroid/app/Application;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static final synthetic zzb(Lcom/google/android/recaptcha/internal/zzeh;)Lcom/google/android/recaptcha/internal/zzeq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/recaptcha/internal/zzeh;->zzc:Lcom/google/android/recaptcha/internal/zzeq;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic zzd(Lcom/google/android/recaptcha/internal/zzeh;Ljava/lang/String;JLcom/google/android/recaptcha/internal/zzdw;Lcom/google/android/recaptcha/internal/zzdq;Lo8/c;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    and-int/lit8 p4, p7, 0x8

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p5, Lcom/google/android/recaptcha/internal/zzdq;->zza:Lcom/google/android/recaptcha/internal/zzdq;

    .line 6
    .line 7
    :cond_0
    move-object v5, p5

    .line 8
    and-int/lit8 p4, p7, 0x2

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    const-wide/16 p2, 0x2710

    .line 13
    .line 14
    :cond_1
    move-wide v2, p2

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v0, p0

    .line 17
    move-object v1, p1

    .line 18
    move-object v6, p6

    .line 19
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/recaptcha/internal/zzeh;->zzc(Ljava/lang/String;JLcom/google/android/recaptcha/internal/zzdw;Lcom/google/android/recaptcha/internal/zzdq;Lo8/c;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final synthetic zze(Lcom/google/android/recaptcha/internal/zzeh;Lcom/google/android/recaptcha/internal/zzeq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzeh;->zzc:Lcom/google/android/recaptcha/internal/zzeq;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic zzf(Lcom/google/android/recaptcha/internal/zzeh;J)V
    .locals 8

    .line 1
    const-wide/16 v0, 0x1388

    .line 2
    .line 3
    cmp-long p1, p1, v0

    .line 4
    .line 5
    if-ltz p1, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/recaptcha/internal/zzeh;->zza:Landroid/app/Application;

    .line 8
    .line 9
    const-string p1, "android.permission.INTERNET"

    .line 10
    .line 11
    invoke-static {p0, p1}, Lz/b;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v0, Lcom/google/android/recaptcha/internal/zzcg;

    .line 19
    .line 20
    sget-object v1, Lcom/google/android/recaptcha/internal/zzce;->zzc:Lcom/google/android/recaptcha/internal/zzce;

    .line 21
    .line 22
    sget-object v2, Lcom/google/android/recaptcha/internal/zzcd;->zzao:Lcom/google/android/recaptcha/internal/zzcd;

    .line 23
    .line 24
    const/16 v5, 0xc

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-direct/range {v0 .. v6}, Lcom/google/android/recaptcha/internal/zzcg;-><init>(Lcom/google/android/recaptcha/internal/zzce;Lcom/google/android/recaptcha/internal/zzcd;Ljava/lang/String;Ljava/lang/Exception;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_1
    new-instance v1, Lcom/google/android/recaptcha/internal/zzcg;

    .line 34
    .line 35
    sget-object v2, Lcom/google/android/recaptcha/internal/zzce;->zzj:Lcom/google/android/recaptcha/internal/zzce;

    .line 36
    .line 37
    sget-object v3, Lcom/google/android/recaptcha/internal/zzcd;->zzI:Lcom/google/android/recaptcha/internal/zzcd;

    .line 38
    .line 39
    const/16 v6, 0xc

    .line 40
    .line 41
    const/4 v7, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-direct/range {v1 .. v7}, Lcom/google/android/recaptcha/internal/zzcg;-><init>(Lcom/google/android/recaptcha/internal/zzce;Lcom/google/android/recaptcha/internal/zzcd;Ljava/lang/String;Ljava/lang/Exception;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 45
    .line 46
    .line 47
    throw v1
.end method


# virtual methods
.method public final zza()Lcom/google/android/recaptcha/internal/zzcr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/recaptcha/internal/zzeh;->zzd:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/recaptcha/internal/zzcr;

    .line 8
    .line 9
    return-object p0
.end method

.method public final zzc(Ljava/lang/String;JLcom/google/android/recaptcha/internal/zzdw;Lcom/google/android/recaptcha/internal/zzdq;Lo8/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p6

    .line 4
    .line 5
    instance-of v2, v0, Lcom/google/android/recaptcha/internal/zzea;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lcom/google/android/recaptcha/internal/zzea;

    .line 11
    .line 12
    iget v3, v2, Lcom/google/android/recaptcha/internal/zzea;->zzg:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/google/android/recaptcha/internal/zzea;->zzg:I

    .line 22
    .line 23
    :goto_0
    move-object v8, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lcom/google/android/recaptcha/internal/zzea;

    .line 26
    .line 27
    invoke-direct {v2, v1, v0}, Lcom/google/android/recaptcha/internal/zzea;-><init>(Lcom/google/android/recaptcha/internal/zzeh;Lo8/c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v8, Lcom/google/android/recaptcha/internal/zzea;->zze:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    iget v2, v8, Lcom/google/android/recaptcha/internal/zzea;->zzg:I

    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    const/4 v10, 0x2

    .line 41
    const/4 v11, 0x0

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    if-eq v2, v3, :cond_2

    .line 45
    .line 46
    if-ne v2, v10, :cond_1

    .line 47
    .line 48
    iget-object v1, v8, Lcom/google/android/recaptcha/internal/zzea;->zza:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, LY9/a;

    .line 51
    .line 52
    :try_start_0
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :cond_2
    iget-wide v2, v8, Lcom/google/android/recaptcha/internal/zzea;->zzd:J

    .line 69
    .line 70
    iget-object v4, v8, Lcom/google/android/recaptcha/internal/zzea;->zzc:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v4, LY9/a;

    .line 73
    .line 74
    iget-object v5, v8, Lcom/google/android/recaptcha/internal/zzea;->zzh:Lcom/google/android/recaptcha/internal/zzdq;

    .line 75
    .line 76
    iget-object v6, v8, Lcom/google/android/recaptcha/internal/zzea;->zza:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v6, Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object v12, v4

    .line 84
    move-object v4, v5

    .line 85
    move-wide v14, v2

    .line 86
    move-object v2, v6

    .line 87
    move-wide v5, v14

    .line 88
    goto :goto_2

    .line 89
    :cond_3
    invoke-static {v0}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, v1, Lcom/google/android/recaptcha/internal/zzeh;->zzb:LY9/a;

    .line 93
    .line 94
    move-object/from16 v2, p1

    .line 95
    .line 96
    iput-object v2, v8, Lcom/google/android/recaptcha/internal/zzea;->zza:Ljava/lang/Object;

    .line 97
    .line 98
    iput-object v11, v8, Lcom/google/android/recaptcha/internal/zzea;->zzb:Ljava/lang/Object;

    .line 99
    .line 100
    move-object/from16 v4, p5

    .line 101
    .line 102
    iput-object v4, v8, Lcom/google/android/recaptcha/internal/zzea;->zzh:Lcom/google/android/recaptcha/internal/zzdq;

    .line 103
    .line 104
    iput-object v0, v8, Lcom/google/android/recaptcha/internal/zzea;->zzc:Ljava/lang/Object;

    .line 105
    .line 106
    move-wide/from16 v5, p2

    .line 107
    .line 108
    iput-wide v5, v8, Lcom/google/android/recaptcha/internal/zzea;->zzd:J

    .line 109
    .line 110
    iput v3, v8, Lcom/google/android/recaptcha/internal/zzea;->zzg:I

    .line 111
    .line 112
    invoke-interface {v0, v11, v8}, LY9/a;->a(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    if-eq v3, v9, :cond_6

    .line 117
    .line 118
    move-object v12, v0

    .line 119
    :goto_2
    :try_start_1
    sget-object v0, Lcom/google/android/recaptcha/internal/zzdq;->zza:Lcom/google/android/recaptcha/internal/zzdq;

    .line 120
    .line 121
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    const/4 v0, 0x3

    .line 128
    :goto_3
    move v13, v0

    .line 129
    goto :goto_4

    .line 130
    :cond_4
    sget-object v0, Lcom/google/android/recaptcha/internal/zzdq;->zzb:Lcom/google/android/recaptcha/internal/zzdq;

    .line 131
    .line 132
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_5

    .line 137
    .line 138
    const/4 v0, 0x4

    .line 139
    goto :goto_3

    .line 140
    :cond_5
    move v13, v10

    .line 141
    :goto_4
    new-instance v0, Lcom/google/android/recaptcha/internal/zzed;

    .line 142
    .line 143
    const/4 v7, 0x0

    .line 144
    const/4 v3, 0x0

    .line 145
    invoke-direct/range {v0 .. v7}, Lcom/google/android/recaptcha/internal/zzed;-><init>(Lcom/google/android/recaptcha/internal/zzeh;Ljava/lang/String;Lcom/google/android/recaptcha/internal/zzdw;Lcom/google/android/recaptcha/internal/zzdq;JLo8/c;)V

    .line 146
    .line 147
    .line 148
    iput-object v12, v8, Lcom/google/android/recaptcha/internal/zzea;->zza:Ljava/lang/Object;

    .line 149
    .line 150
    iput-object v11, v8, Lcom/google/android/recaptcha/internal/zzea;->zzb:Ljava/lang/Object;

    .line 151
    .line 152
    iput-object v11, v8, Lcom/google/android/recaptcha/internal/zzea;->zzh:Lcom/google/android/recaptcha/internal/zzdq;

    .line 153
    .line 154
    iput-object v11, v8, Lcom/google/android/recaptcha/internal/zzea;->zzc:Ljava/lang/Object;

    .line 155
    .line 156
    iput v10, v8, Lcom/google/android/recaptcha/internal/zzea;->zzg:I

    .line 157
    .line 158
    new-instance v1, Lcom/google/android/recaptcha/internal/zzhh;

    .line 159
    .line 160
    invoke-direct {v1, v2, v13}, Lcom/google/android/recaptcha/internal/zzhh;-><init>(Ljava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v0, v1, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 167
    if-eq v0, v9, :cond_6

    .line 168
    .line 169
    move-object v1, v12

    .line 170
    :goto_5
    :try_start_2
    check-cast v0, Lcom/google/android/recaptcha/internal/zzeq;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 171
    .line 172
    invoke-interface {v1, v11}, LY9/a;->c(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    return-object v0

    .line 176
    :catchall_1
    move-exception v0

    .line 177
    move-object v1, v12

    .line 178
    :goto_6
    invoke-interface {v1, v11}, LY9/a;->c(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    throw v0

    .line 182
    :cond_6
    return-object v9
.end method
