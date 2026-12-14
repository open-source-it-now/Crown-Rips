.class public final Lcom/google/android/gms/internal/cloudmessaging/zzu;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final zza:Lcom/google/android/gms/internal/cloudmessaging/zzs;

.field private static volatile zzb:Lcom/google/android/gms/internal/cloudmessaging/zzs;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cloudmessaging/zzt;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cloudmessaging/zzt;-><init>([B)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/gms/internal/cloudmessaging/zzu;->zza:Lcom/google/android/gms/internal/cloudmessaging/zzs;

    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/cloudmessaging/zzu;->zzb:Lcom/google/android/gms/internal/cloudmessaging/zzs;

    .line 10
    .line 11
    return-void
.end method

.method public static zza()Lcom/google/android/gms/internal/cloudmessaging/zzs;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cloudmessaging/zzu;->zzb:Lcom/google/android/gms/internal/cloudmessaging/zzs;

    .line 2
    .line 3
    return-object v0
.end method
