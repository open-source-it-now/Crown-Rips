.class public final Lcom/google/android/recaptcha/internal/zznv;
.super Lcom/google/android/recaptcha/internal/zznr;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final zza:Z

.field private static final zzb:Z

.field private static final zzc:Lcom/google/android/recaptcha/internal/zznq;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/google/android/recaptcha/internal/zznv$zza;->zza()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput-boolean v0, Lcom/google/android/recaptcha/internal/zznv;->zza:Z

    .line 6
    .line 7
    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const-string v2, "robolectric"

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :cond_1
    :goto_0
    sput-boolean v1, Lcom/google/android/recaptcha/internal/zznv;->zzb:Z

    .line 23
    .line 24
    new-instance v0, Lcom/google/android/recaptcha/internal/zznv$1;

    .line 25
    .line 26
    invoke-direct {v0}, Lcom/google/android/recaptcha/internal/zznv$1;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/google/android/recaptcha/internal/zznv;->zzc:Lcom/google/android/recaptcha/internal/zznq;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/recaptcha/internal/zznr;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static zzp()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ldalvik/system/VMStack;->getStackClass2()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method static zzq()Ljava/lang/String;
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Ldalvik/system/VMStack;->getStackClass2()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method static bridge synthetic zzr()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/android/recaptcha/internal/zznv;->zzb:Z

    .line 2
    .line 3
    return v0
.end method

.method static bridge synthetic zzs()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/android/recaptcha/internal/zznv;->zza:Z

    .line 2
    .line 3
    return v0
.end method

.method static zzt()Z
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "dalvik.system.VMStack"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getStackClass2"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/google/android/recaptcha/internal/zznv;->zzq()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-class v1, Lcom/google/android/recaptcha/internal/zznv$zza;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    return v0

    .line 28
    :catchall_0
    const/4 v0, 0x0

    .line 29
    return v0
.end method


# virtual methods
.method protected zze(Ljava/lang/String;)Lcom/google/android/recaptcha/internal/zznb;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/recaptcha/internal/zznz;->zzb(Ljava/lang/String;)Lcom/google/android/recaptcha/internal/zznb;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected zzh()Lcom/google/android/recaptcha/internal/zznq;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/recaptcha/internal/zznv;->zzc:Lcom/google/android/recaptcha/internal/zznq;

    .line 2
    .line 3
    return-object p0
.end method

.method protected zzj()Lcom/google/android/recaptcha/internal/zzof;
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/recaptcha/internal/zzoa;->zzb()Lcom/google/android/recaptcha/internal/zzoa;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected zzm()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "platform: Android"

    .line 2
    .line 3
    return-object p0
.end method
