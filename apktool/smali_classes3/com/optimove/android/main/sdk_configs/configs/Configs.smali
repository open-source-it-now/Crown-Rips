.class public Lcom/optimove/android/main/sdk_configs/configs/Configs;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private enableRealtime:Z

.field private enableRealtimeThroughOptistream:Z

.field private eventsConfigs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/optimove/android/main/sdk_configs/reused_configs/EventConfigs;",
            ">;"
        }
    .end annotation
.end field

.field private logsConfigs:Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

.field private optitrackConfigs:Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

.field private realtimeConfigs:Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

.field private tenantId:I


# direct methods
.method public constructor <init>(IZZLcom/optimove/android/main/sdk_configs/configs/LogsConfigs;Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->tenantId:I

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->enableRealtime:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->enableRealtimeThroughOptistream:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->logsConfigs:Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->realtimeConfigs:Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->optitrackConfigs:Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->eventsConfigs:Ljava/util/Map;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->eventsConfigs:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->logsConfigs:Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->optitrackConfigs:Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->realtimeConfigs:Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->tenantId:I

    .line 2
    .line 3
    return p0
.end method

.method public f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->enableRealtime:Z

    .line 2
    .line 3
    return p0
.end method

.method public g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/optimove/android/main/sdk_configs/configs/Configs;->enableRealtimeThroughOptistream:Z

    .line 2
    .line 3
    return p0
.end method
