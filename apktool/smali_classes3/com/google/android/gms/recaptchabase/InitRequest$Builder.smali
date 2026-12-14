.class public final Lcom/google/android/gms/recaptchabase/InitRequest$Builder;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/gms/recaptchabase/InitRequest;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field private final zza:Lcom/google/android/gms/recaptchabase/InitRequest;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/recaptchabase/InitRequest;

    invoke-direct {v0}, Lcom/google/android/gms/recaptchabase/InitRequest;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/recaptchabase/InitRequest$Builder;->zza:Lcom/google/android/gms/recaptchabase/InitRequest;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/recaptchabase/InitRequest;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Lcom/google/android/gms/recaptchabase/InitRequest;

    invoke-direct {p1}, Lcom/google/android/gms/recaptchabase/InitRequest;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/recaptchabase/InitRequest$Builder;->zza:Lcom/google/android/gms/recaptchabase/InitRequest;

    return-void
.end method


# virtual methods
.method public build()Lcom/google/android/gms/recaptchabase/InitRequest;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/recaptchabase/InitRequest$Builder;->zza:Lcom/google/android/gms/recaptchabase/InitRequest;

    .line 2
    .line 3
    return-object p0
.end method
