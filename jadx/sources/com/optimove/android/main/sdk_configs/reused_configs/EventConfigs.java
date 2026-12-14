package com.optimove.android.main.sdk_configs.reused_configs;

import java.util.Map;
import p018B5.InterfaceC0175c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class EventConfigs {

    /* JADX INFO: renamed from: id */
    @InterfaceC0175c("id")
    private int f22455id;

    @InterfaceC0175c("parameters")
    private Map<String, ParameterConfig> parameterConfigs;

    @InterfaceC0175c("supportedOnOptitrack")
    private boolean supportedOnOptitrack;

    @InterfaceC0175c("supportedOnRealTime")
    private boolean supportedOnRealTime;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class ParameterConfig {

        @InterfaceC0175c("optiTrackDimensionId")
        private int dimensionId;

        @InterfaceC0175c("optional")
        private boolean isOptional;
        final /* synthetic */ EventConfigs this$0;

        @InterfaceC0175c("type")
        private String type;
    }

    /* JADX INFO: renamed from: a */
    public Map m25087a() {
        return this.parameterConfigs;
    }

    /* JADX INFO: renamed from: b */
    public boolean m25088b() {
        return this.supportedOnRealTime;
    }
}
