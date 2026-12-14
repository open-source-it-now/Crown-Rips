.class public abstract Lcom/google/android/recaptcha/internal/zzg;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private zza:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic zzg(Lcom/google/android/recaptcha/internal/zzg;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/recaptcha/internal/zzg;->zza:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method protected abstract zza(Ljava/lang/String;Lo8/c;)Ljava/lang/Object;
.end method

.method protected abstract zzb(Ljava/lang/String;Lo8/c;)Ljava/lang/Object;
.end method

.method protected zzc(Lcom/google/android/recaptcha/internal/zzcg;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method protected abstract zzd(Lcom/google/android/recaptcha/internal/zzxn;Lo8/c;)Ljava/lang/Object;
.end method

.method protected zze(Ljava/lang/String;JLjava/lang/Exception;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method protected zzf(Ljava/lang/Exception;Lo8/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, Lcom/google/android/recaptcha/internal/zzcg;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/recaptcha/internal/zzce;->zzb:Lcom/google/android/recaptcha/internal/zzce;

    .line 4
    .line 5
    sget-object v2, Lcom/google/android/recaptcha/internal/zzcd;->zzap:Lcom/google/android/recaptcha/internal/zzcd;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const/16 v5, 0x8

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/google/android/recaptcha/internal/zzcg;-><init>(Lcom/google/android/recaptcha/internal/zzce;Lcom/google/android/recaptcha/internal/zzcd;Ljava/lang/String;Ljava/lang/Exception;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, Lcom/google/android/recaptcha/internal/zzh;->zza(Ljava/lang/Exception;Lcom/google/android/recaptcha/internal/zzcg;)Lcom/google/android/recaptcha/internal/zzcg;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method protected zzh(Lcom/google/android/recaptcha/internal/zzyg;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final zzi()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/recaptcha/internal/zzg;->zza:Z

    .line 2
    .line 3
    return p0
.end method

.method protected abstract zzj()I
.end method

.method protected abstract zzk()I
.end method
