.class final Lcom/google/android/recaptcha/internal/zzqb;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field public zza:I

.field public zzb:J

.field public zzc:Ljava/lang/Object;

.field public final zzd:Lcom/google/android/recaptcha/internal/zzry;

.field public zze:I


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Lcom/google/android/recaptcha/internal/zzry;->zzb:I

    .line 2
    sget v0, Lcom/google/android/recaptcha/internal/zzuc;->zza:I

    sget-object v0, Lcom/google/android/recaptcha/internal/zzry;->zza:Lcom/google/android/recaptcha/internal/zzry;

    iput-object v0, p0, Lcom/google/android/recaptcha/internal/zzqb;->zzd:Lcom/google/android/recaptcha/internal/zzry;

    return-void
.end method

.method constructor <init>(Lcom/google/android/recaptcha/internal/zzry;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/google/android/recaptcha/internal/zzqb;->zzd:Lcom/google/android/recaptcha/internal/zzry;

    return-void
.end method
