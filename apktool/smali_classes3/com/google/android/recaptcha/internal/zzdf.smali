.class public final Lcom/google/android/recaptcha/internal/zzdf;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public static final zza(Lcom/google/android/gms/tasks/Task;)LP9/W;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {v0, v1, v0}, LP9/z;->b(LP9/B0;ILjava/lang/Object;)LP9/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/google/android/recaptcha/internal/zzdd;->zza:Lcom/google/android/recaptcha/internal/zzdd;

    .line 8
    .line 9
    new-instance v2, Lcom/google/android/recaptcha/internal/zzdc;

    .line 10
    .line 11
    invoke-direct {v2, v0}, Lcom/google/android/recaptcha/internal/zzdc;-><init>(LP9/x;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1, v2}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/google/android/recaptcha/internal/zzde;

    .line 18
    .line 19
    invoke-direct {p0, v0}, Lcom/google/android/recaptcha/internal/zzde;-><init>(LP9/x;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method
