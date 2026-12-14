.class public Lcom/optimove/android/main/sdk_configs/FetchedLocalConfigsMapper;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method private static a(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;
    .locals 2

    .line 1
    new-instance v0, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->optitrackMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;

    .line 7
    .line 8
    iget v1, v1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;->siteId:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->e(I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;->fetchedGeneralConfigs:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig$FetchedGeneralConfigs;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig$FetchedGeneralConfigs;->logsServiceEndpoint:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->c(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-boolean p0, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->prodLogsEnabled:Z

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;->d(Z)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method private static b(ILcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;
    .locals 1

    .line 1
    new-instance v0, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->e(I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->optitrackMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;->optitrackEndpoint:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->d(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->optitrackMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;

    .line 17
    .line 18
    iget p0, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;->maxActionCustomDimensions:I

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->c(I)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method private static c(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;
    .locals 2

    .line 1
    new-instance v0, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->realtimeMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$RealtimeMetaData;

    .line 7
    .line 8
    iget-object v1, v1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$RealtimeMetaData;->realtimeGateway:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->b(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->realtimeMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$RealtimeMetaData;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$RealtimeMetaData;->realtimeToken:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->c(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public static d(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/Configs;
    .locals 9

    .line 1
    iget-object v0, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->optitrackMetaData:Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;

    .line 2
    .line 3
    iget v2, v0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs$OptitrackMetaData;->siteId:I

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/optimove/android/main/sdk_configs/FetchedLocalConfigsMapper;->a(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/LogsConfigs;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    invoke-static {p1}, Lcom/optimove/android/main/sdk_configs/FetchedLocalConfigsMapper;->c(Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-static {v2, p1}, Lcom/optimove/android/main/sdk_configs/FetchedLocalConfigsMapper;->b(ILcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;)Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;

    .line 14
    .line 15
    .line 16
    move-result-object v7

    .line 17
    new-instance v8, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->eventsConfigs:Ljava/util/Map;

    .line 23
    .line 24
    invoke-interface {v8, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedGlobalConfig;->coreEventsConfigs:Ljava/util/Map;

    .line 28
    .line 29
    invoke-interface {v8, p0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/optimove/android/main/sdk_configs/configs/Configs;

    .line 33
    .line 34
    iget-boolean v3, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->enableRealtime:Z

    .line 35
    .line 36
    iget-boolean v4, p1, Lcom/optimove/android/main/sdk_configs/fetched_configs/FetchedTenantConfigs;->enableRealtimeThroughOptistream:Z

    .line 37
    .line 38
    invoke-direct/range {v1 .. v8}, Lcom/optimove/android/main/sdk_configs/configs/Configs;-><init>(IZZLcom/optimove/android/main/sdk_configs/configs/LogsConfigs;Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;Ljava/util/Map;)V

    .line 39
    .line 40
    .line 41
    return-object v1
.end method
