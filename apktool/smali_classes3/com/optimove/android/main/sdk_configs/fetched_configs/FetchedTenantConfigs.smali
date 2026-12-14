.class public Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$RealtimeMetaData;,
        Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;
    }
.end annotation


# instance fields
.field public enableRealtime:Z
    .annotation runtime LB5/c;
        value = "enableRealtime"
    .end annotation
.end field

.field public enableRealtimeThroughOptistream:Z
    .annotation runtime LB5/c;
        value = "enableRealtimeThroughOptistream"
    .end annotation
.end field

.field public eventsConfigs:Ljava/util/Map;
    .annotation runtime LB5/c;
        value = "events"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;",
            ">;"
        }
    .end annotation
.end field

.field public optitrackMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;
    .annotation runtime LB5/c;
        value = "optitrackMetaData"
    .end annotation
.end field

.field public prodLogsEnabled:Z
    .annotation runtime LB5/c;
        value = "prodLogsEnabled"
    .end annotation
.end field

.field public realtimeMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$RealtimeMetaData;
    .annotation runtime LB5/c;
        value = "realtimeMetaData"
    .end annotation
.end field
