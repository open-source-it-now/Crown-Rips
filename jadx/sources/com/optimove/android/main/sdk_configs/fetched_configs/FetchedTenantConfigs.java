package com.optimove.android.main.sdk_configs.fetched_configs;

import com.optimove.android.main.sdk_configs.reused_configs.EventConfigs;
import java.util.Map;
import p018B5.InterfaceC0173a;
import p018B5.InterfaceC0175c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class FetchedTenantConfigs {

    @InterfaceC0175c("enableRealtime")
    public boolean enableRealtime;

    @InterfaceC0175c("enableRealtimeThroughOptistream")
    public boolean enableRealtimeThroughOptistream;

    @InterfaceC0175c("events")
    public Map<String, EventConfigs> eventsConfigs;

    @InterfaceC0175c("optitrackMetaData")
    public OptitrackMetaData optitrackMetaData;

    @InterfaceC0175c("prodLogsEnabled")
    public boolean prodLogsEnabled;

    @InterfaceC0175c("realtimeMetaData")
    public RealtimeMetaData realtimeMetaData;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class OptitrackMetaData {

        @InterfaceC0173a
        @InterfaceC0175c("maxActionCustomDimensions")
        public int maxActionCustomDimensions;

        @InterfaceC0173a
        @InterfaceC0175c("optitrackEndpoint")
        public String optitrackEndpoint;

        @InterfaceC0173a
        @InterfaceC0175c("siteId")
        public int siteId;
        final /* synthetic */ FetchedTenantConfigs this$0;
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class RealtimeMetaData {

        @InterfaceC0173a
        @InterfaceC0175c("realtimeGateway")
        public String realtimeGateway;

        @InterfaceC0173a
        @InterfaceC0175c("realtimeToken")
        public String realtimeToken;
        final /* synthetic */ FetchedTenantConfigs this$0;
    }
}
