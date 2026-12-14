package com.optimove.android.main.sdk_configs;

import com.optimove.android.main.sdk_configs.configs.Configs;
import com.optimove.android.main.sdk_configs.configs.LogsConfigs;
import com.optimove.android.main.sdk_configs.configs.OptitrackConfigs;
import com.optimove.android.main.sdk_configs.configs.RealtimeConfigs;
import com.optimove.android.main.sdk_configs.fetched_configs.FetchedGlobalConfig;
import com.optimove.android.main.sdk_configs.fetched_configs.FetchedTenantConfigs;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class FetchedLocalConfigsMapper {
    /* JADX INFO: renamed from: a */
    private static LogsConfigs m25061a(FetchedGlobalConfig fetchedGlobalConfig, FetchedTenantConfigs fetchedTenantConfigs) {
        LogsConfigs logsConfigs = new LogsConfigs();
        logsConfigs.m25078e(fetchedTenantConfigs.optitrackMetaData.siteId);
        logsConfigs.m25076c(fetchedGlobalConfig.fetchedGeneralConfigs.logsServiceEndpoint);
        logsConfigs.m25077d(fetchedTenantConfigs.prodLogsEnabled);
        return logsConfigs;
    }

    /* JADX INFO: renamed from: b */
    private static OptitrackConfigs m25062b(int i10, FetchedTenantConfigs fetchedTenantConfigs) {
        OptitrackConfigs optitrackConfigs = new OptitrackConfigs();
        optitrackConfigs.m25083e(i10);
        optitrackConfigs.m25082d(fetchedTenantConfigs.optitrackMetaData.optitrackEndpoint);
        optitrackConfigs.m25081c(fetchedTenantConfigs.optitrackMetaData.maxActionCustomDimensions);
        return optitrackConfigs;
    }

    /* JADX INFO: renamed from: c */
    private static RealtimeConfigs m25063c(FetchedTenantConfigs fetchedTenantConfigs) {
        RealtimeConfigs realtimeConfigs = new RealtimeConfigs();
        realtimeConfigs.m25085b(fetchedTenantConfigs.realtimeMetaData.realtimeGateway);
        realtimeConfigs.m25086c(fetchedTenantConfigs.realtimeMetaData.realtimeToken);
        return realtimeConfigs;
    }

    /* JADX INFO: renamed from: d */
    public static Configs m25064d(FetchedGlobalConfig fetchedGlobalConfig, FetchedTenantConfigs fetchedTenantConfigs) {
        int i10 = fetchedTenantConfigs.optitrackMetaData.siteId;
        LogsConfigs logsConfigsM25061a = m25061a(fetchedGlobalConfig, fetchedTenantConfigs);
        RealtimeConfigs realtimeConfigsM25063c = m25063c(fetchedTenantConfigs);
        OptitrackConfigs optitrackConfigsM25062b = m25062b(i10, fetchedTenantConfigs);
        HashMap map = new HashMap();
        map.putAll(fetchedTenantConfigs.eventsConfigs);
        map.putAll(fetchedGlobalConfig.coreEventsConfigs);
        return new Configs(i10, fetchedTenantConfigs.enableRealtime, fetchedTenantConfigs.enableRealtimeThroughOptistream, logsConfigsM25061a, realtimeConfigsM25063c, optitrackConfigsM25062b, map);
    }
}
