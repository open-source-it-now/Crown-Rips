package p566u1;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.C4322M;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u1.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9111n {

    /* JADX INFO: renamed from: g */
    public static final a f34257g = new a(null);

    /* JADX INFO: renamed from: a */
    private final Long f34258a;

    /* JADX INFO: renamed from: b */
    private Long f34259b;

    /* JADX INFO: renamed from: c */
    private UUID f34260c;

    /* JADX INFO: renamed from: d */
    private int f34261d;

    /* JADX INFO: renamed from: e */
    private Long f34262e;

    /* JADX INFO: renamed from: f */
    private C9113p f34263f;

    /* JADX INFO: renamed from: u1.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m39208a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m()).edit();
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
            editorEdit.apply();
            C9113p.f34267c.m39215a();
        }

        /* JADX INFO: renamed from: b */
        public final C9111n m39209b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m());
            long j10 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j11 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j10 == 0 || j11 == 0 || string == null) {
                return null;
            }
            C9111n c9111n = new C9111n(Long.valueOf(j10), Long.valueOf(j11), null, 4, null);
            c9111n.f34261d = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            c9111n.m39206l(C9113p.f34267c.m39216b());
            c9111n.m39203i(Long.valueOf(System.currentTimeMillis()));
            UUID uuidFromString = UUID.fromString(string);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(sessionIDStr)");
            c9111n.m39204j(uuidFromString);
            return c9111n;
        }

        private a() {
        }
    }

    public C9111n(Long l10, Long l11, UUID sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f34258a = l10;
        this.f34259b = l11;
        this.f34260c = sessionId;
    }

    /* JADX INFO: renamed from: b */
    public final Long m39196b() {
        Long l10 = this.f34262e;
        if (l10 == null) {
            return 0L;
        }
        return l10;
    }

    /* JADX INFO: renamed from: c */
    public final int m39197c() {
        return this.f34261d;
    }

    /* JADX INFO: renamed from: d */
    public final UUID m39198d() {
        return this.f34260c;
    }

    /* JADX INFO: renamed from: e */
    public final Long m39199e() {
        return this.f34259b;
    }

    /* JADX INFO: renamed from: f */
    public final long m39200f() {
        Long l10;
        if (this.f34258a == null || (l10 = this.f34259b) == null) {
            return 0L;
        }
        if (l10 != null) {
            return l10.longValue() - this.f34258a.longValue();
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: g */
    public final C9113p m39201g() {
        return this.f34263f;
    }

    /* JADX INFO: renamed from: h */
    public final void m39202h() {
        this.f34261d++;
    }

    /* JADX INFO: renamed from: i */
    public final void m39203i(Long l10) {
        this.f34262e = l10;
    }

    /* JADX INFO: renamed from: j */
    public final void m39204j(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<set-?>");
        this.f34260c = uuid;
    }

    /* JADX INFO: renamed from: k */
    public final void m39205k(Long l10) {
        this.f34259b = l10;
    }

    /* JADX INFO: renamed from: l */
    public final void m39206l(C9113p c9113p) {
        this.f34263f = c9113p;
    }

    /* JADX INFO: renamed from: m */
    public final void m39207m() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m()).edit();
        Long l10 = this.f34258a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l10 != null ? l10.longValue() : 0L);
        Long l11 = this.f34259b;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l11 != null ? l11.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f34261d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f34260c.toString());
        editorEdit.apply();
        C9113p c9113p = this.f34263f;
        if (c9113p == null || c9113p == null) {
            return;
        }
        c9113p.m39214a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C9111n(Long l10, Long l11, UUID uuid, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 4) != 0) {
            uuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID()");
        }
        this(l10, l11, uuid);
    }
}
