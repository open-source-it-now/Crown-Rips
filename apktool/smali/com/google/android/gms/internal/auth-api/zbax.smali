.class public final Lcom/google/android/gms/internal/auth-api/zbax;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static volatile zba:Lcom/google/android/gms/internal/auth-api/zbay;

.field private static volatile zbb:Lcom/google/android/gms/internal/auth-api/zbaz;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/auth-api/zbay;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/auth-api/zbax;->zba:Lcom/google/android/gms/internal/auth-api/zbay;

    .line 7
    .line 8
    new-instance v0, Lcom/google/android/gms/internal/auth-api/zbaz;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/android/gms/internal/auth-api/zbax;->zbb:Lcom/google/android/gms/internal/auth-api/zbaz;

    .line 14
    .line 15
    return-void
.end method

.method public static zba()Lcom/google/android/gms/internal/auth-api/zbay;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/auth-api/zbax;->zba:Lcom/google/android/gms/internal/auth-api/zbay;

    .line 2
    .line 3
    return-object v0
.end method
