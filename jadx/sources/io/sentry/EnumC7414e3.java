package io.sentry;

import com.google.android.gms.common.Scopes;
import io.sentry.clientreport.C7387c;
import io.sentry.protocol.C7541E;
import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.e3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7414e3 implements InterfaceC6921B0 {
    Session("session"),
    Event("event"),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction("transaction"),
    Profile(Scopes.PROFILE),
    ProfileChunk("profile_chunk"),
    ClientReport("client_report"),
    ReplayEvent("replay_event"),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Feedback("feedback"),
    Log("log"),
    TraceMetric("trace_metric"),
    Span("span"),
    Unknown("__unknown__");

    private final String itemType;

    /* JADX INFO: renamed from: io.sentry.e3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC7414e3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            return EnumC7414e3.valueOfLabel(interfaceC7478j1.mo32300I().toLowerCase(Locale.ROOT));
        }
    }

    EnumC7414e3(String str) {
        this.itemType = str;
    }

    public static EnumC7414e3 resolve(Object obj) {
        if (obj instanceof C7023V2) {
            return ((C7023V2) obj).m32349C().m32712g() == null ? Event : Feedback;
        }
        if (obj instanceof C7541E) {
            return Transaction;
        }
        if (obj instanceof C6974L3) {
            return Session;
        }
        return obj instanceof C7387c ? ClientReport : Attachment;
    }

    public static EnumC7414e3 valueOfLabel(String str) {
        for (EnumC7414e3 enumC7414e3 : values()) {
            if (enumC7414e3.itemType.equals(str)) {
                return enumC7414e3;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32388c(this.itemType);
    }
}
