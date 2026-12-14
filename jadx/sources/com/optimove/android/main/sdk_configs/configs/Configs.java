package com.optimove.android.main.sdk_configs.configs;

import com.optimove.android.main.sdk_configs.reused_configs.EventConfigs;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class Configs {
    private boolean enableRealtime;
    private boolean enableRealtimeThroughOptistream;
    private Map<String, EventConfigs> eventsConfigs;
    private LogsConfigs logsConfigs;
    private OptitrackConfigs optitrackConfigs;
    private RealtimeConfigs realtimeConfigs;
    private int tenantId;

    public Configs(int i10, boolean z10, boolean z11, LogsConfigs logsConfigs, RealtimeConfigs realtimeConfigs, OptitrackConfigs optitrackConfigs, Map map) {
        this.tenantId = i10;
        this.enableRealtime = z10;
        this.enableRealtimeThroughOptistream = z11;
        this.logsConfigs = logsConfigs;
        this.realtimeConfigs = realtimeConfigs;
        this.optitrackConfigs = optitrackConfigs;
        this.eventsConfigs = map;
    }

    /* JADX INFO: renamed from: a */
    public Map m25067a() {
        return this.eventsConfigs;
    }

    /* JADX INFO: renamed from: b */
    public LogsConfigs m25068b() {
        return this.logsConfigs;
    }

    /* JADX INFO: renamed from: c */
    public OptitrackConfigs m25069c() {
        return this.optitrackConfigs;
    }

    /* JADX INFO: renamed from: d */
    public RealtimeConfigs m25070d() {
        return this.realtimeConfigs;
    }

    /* JADX INFO: renamed from: e */
    public int m25071e() {
        return this.tenantId;
    }

    /* JADX INFO: renamed from: f */
    public boolean m25072f() {
        return this.enableRealtime;
    }

    /* JADX INFO: renamed from: g */
    public boolean m25073g() {
        return this.enableRealtimeThroughOptistream;
    }
}
