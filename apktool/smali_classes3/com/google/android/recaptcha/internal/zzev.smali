.class final Lcom/google/android/recaptcha/internal/zzev;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field zza:Ljava/lang/Object;

.field zzb:I

.field final synthetic zzc:Lcom/google/android/recaptcha/internal/zzgr;

.field final synthetic zzd:Lcom/google/android/recaptcha/internal/zzfp;

.field final synthetic zze:Lcom/google/android/recaptcha/internal/zzye;

.field final synthetic zzf:Lkotlin/jvm/internal/E;


# direct methods
.method constructor <init>(Lcom/google/android/recaptcha/internal/zzgr;Lcom/google/android/recaptcha/internal/zzfp;Lcom/google/android/recaptcha/internal/zzye;Lkotlin/jvm/internal/E;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzev;->zzc:Lcom/google/android/recaptcha/internal/zzgr;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/google/android/recaptcha/internal/zzev;->zzd:Lcom/google/android/recaptcha/internal/zzfp;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/google/android/recaptcha/internal/zzev;->zze:Lcom/google/android/recaptcha/internal/zzye;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/google/android/recaptcha/internal/zzev;->zzf:Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Lo8/c;)Lo8/c;
    .locals 6

    .line 1
    new-instance v0, Lcom/google/android/recaptcha/internal/zzev;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzev;->zzc:Lcom/google/android/recaptcha/internal/zzgr;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/google/android/recaptcha/internal/zzev;->zzd:Lcom/google/android/recaptcha/internal/zzfp;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/google/android/recaptcha/internal/zzev;->zze:Lcom/google/android/recaptcha/internal/zzye;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/google/android/recaptcha/internal/zzev;->zzf:Lkotlin/jvm/internal/E;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/google/android/recaptcha/internal/zzev;-><init>(Lcom/google/android/recaptcha/internal/zzgr;Lcom/google/android/recaptcha/internal/zzfp;Lcom/google/android/recaptcha/internal/zzye;Lkotlin/jvm/internal/E;Lo8/c;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo8/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/recaptcha/internal/zzev;->create(Lo8/c;)Lo8/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/recaptcha/internal/zzev;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/google/android/recaptcha/internal/zzev;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/google/android/recaptcha/internal/zzev;->zzb:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_1

    .line 17
    :catch_0
    move-exception p1

    .line 18
    goto :goto_3

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzev;->zza:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lcom/google/android/recaptcha/internal/zzgr;

    .line 22
    .line 23
    :try_start_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_1 .. :try_end_1} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :try_start_2
    iget-object v1, p0, Lcom/google/android/recaptcha/internal/zzev;->zzc:Lcom/google/android/recaptcha/internal/zzgr;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/google/android/recaptcha/internal/zzev;->zzd:Lcom/google/android/recaptcha/internal/zzfp;

    .line 33
    .line 34
    iget-object v4, p0, Lcom/google/android/recaptcha/internal/zzev;->zze:Lcom/google/android/recaptcha/internal/zzye;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/google/android/recaptcha/internal/zzev;->zza:Ljava/lang/Object;

    .line 37
    .line 38
    iput v2, p0, Lcom/google/android/recaptcha/internal/zzev;->zzb:I

    .line 39
    .line 40
    new-instance v2, Lcom/google/android/recaptcha/internal/zzes;

    .line 41
    .line 42
    invoke-direct {v2, p1, v4, v3}, Lcom/google/android/recaptcha/internal/zzes;-><init>(Lcom/google/android/recaptcha/internal/zzfp;Lcom/google/android/recaptcha/internal/zzye;Lo8/c;)V

    .line 43
    .line 44
    .line 45
    new-instance p1, Lcom/google/android/recaptcha/internal/zzhf;

    .line 46
    .line 47
    const/16 v4, 0x30

    .line 48
    .line 49
    invoke-direct {p1, v4, v2, v3}, Lcom/google/android/recaptcha/internal/zzhf;-><init>(ILkotlin/jvm/functions/Function2;Ljava/lang/Integer;)V

    .line 50
    .line 51
    .line 52
    if-eq p1, v0, :cond_3

    .line 53
    .line 54
    :goto_0
    check-cast p1, Lcom/google/android/recaptcha/internal/zzhf;

    .line 55
    .line 56
    iput-object v3, p0, Lcom/google/android/recaptcha/internal/zzev;->zza:Ljava/lang/Object;

    .line 57
    .line 58
    const/4 v2, 0x2

    .line 59
    iput v2, p0, Lcom/google/android/recaptcha/internal/zzev;->zzb:I

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/google/android/recaptcha/internal/zzgr;->zza()Lcom/google/android/recaptcha/internal/zzhk;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p1, v1, p0}, Lcom/google/android/recaptcha/internal/zzhf;->zza(Lcom/google/android/recaptcha/internal/zzhk;Lo8/c;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_2

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    :goto_1
    check-cast p1, Lcom/google/android/recaptcha/internal/zzyg;
    :try_end_2
    .catch Lcom/google/android/recaptcha/internal/zzcg; {:try_start_2 .. :try_end_2} :catch_0

    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_3
    :goto_2
    return-object v0

    .line 76
    :goto_3
    iget-object p0, p0, Lcom/google/android/recaptcha/internal/zzev;->zzf:Lkotlin/jvm/internal/E;

    .line 77
    .line 78
    iput-object p1, p0, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 79
    .line 80
    throw p1
.end method
