.class public Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs$ParameterConfig;
    }
.end annotation


# instance fields
.field private id:I
    .annotation runtime LB5/c;
        value = "id"
    .end annotation
.end field

.field private parameterConfigs:Ljava/util/Map;
    .annotation runtime LB5/c;
        value = "parameters"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs$ParameterConfig;",
            ">;"
        }
    .end annotation
.end field

.field private supportedOnOptitrack:Z
    .annotation runtime LB5/c;
        value = "supportedOnOptitrack"
    .end annotation
.end field

.field private supportedOnRealTime:Z
    .annotation runtime LB5/c;
        value = "supportedOnRealTime"
    .end annotation
.end field


# virtual methods
.method public a()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;->parameterConfigs:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;->supportedOnRealTime:Z

    .line 2
    .line 3
    return p0
.end method
