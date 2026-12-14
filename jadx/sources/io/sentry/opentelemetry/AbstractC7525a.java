package io.sentry.opentelemetry;

import io.sentry.C6981N0;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7581q3;
import io.sentry.util.AbstractC7670C;
import io.sentry.util.AbstractC7708y;
import io.sentry.util.C7699s;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.opentelemetry.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7525a {
    /* JADX INFO: renamed from: a */
    public static void m32510a(C7725w3 c7725w3) {
        if (AbstractC7708y.m33463c()) {
            Iterator it = m32511b(c7725w3).iterator();
            while (it.hasNext()) {
                c7725w3.addIgnoredSpanOrigin((String) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static List m32511b(C7725w3 c7725w3) {
        EnumC7581q3 openTelemetryMode = c7725w3.getOpenTelemetryMode();
        return EnumC7581q3.OFF.equals(openTelemetryMode) ? Collections.EMPTY_LIST : AbstractC7670C.m33337a(openTelemetryMode);
    }

    /* JADX INFO: renamed from: c */
    public static void m32512c(C7725w3 c7725w3, C7699s c7699s) {
        if (AbstractC7708y.m33463c()) {
            if (EnumC7581q3.AUTO.equals(c7725w3.getOpenTelemetryMode())) {
                if (c7699s.m33424c("io.sentry.opentelemetry.agent.AgentMarker", C6981N0.m30595e())) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENT", new Object[0]);
                    c7725w3.setOpenTelemetryMode(EnumC7581q3.AGENT);
                } else if (c7699s.m33424c("io.sentry.opentelemetry.agent.AgentlessMarker", C6981N0.m30595e())) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS", new Object[0]);
                    c7725w3.setOpenTelemetryMode(EnumC7581q3.AGENTLESS);
                } else if (c7699s.m33424c("io.sentry.opentelemetry.agent.AgentlessSpringMarker", C6981N0.m30595e())) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING", new Object[0]);
                    c7725w3.setOpenTelemetryMode(EnumC7581q3.AGENTLESS_SPRING);
                }
            }
        }
    }
}
