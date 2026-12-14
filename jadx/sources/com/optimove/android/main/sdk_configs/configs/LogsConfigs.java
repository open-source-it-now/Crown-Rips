package com.optimove.android.main.sdk_configs.configs;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class LogsConfigs {
    private String logsServiceEndpoint;
    private boolean prodLogsEnabled;
    private int tenantId;

    /* JADX INFO: renamed from: a */
    public int m25074a() {
        return this.tenantId;
    }

    /* JADX INFO: renamed from: b */
    public boolean m25075b() {
        return this.prodLogsEnabled;
    }

    /* JADX INFO: renamed from: c */
    public void m25076c(String str) {
        this.logsServiceEndpoint = str;
    }

    /* JADX INFO: renamed from: d */
    public void m25077d(boolean z10) {
        this.prodLogsEnabled = z10;
    }

    /* JADX INFO: renamed from: e */
    public void m25078e(int i10) {
        this.tenantId = i10;
    }
}
