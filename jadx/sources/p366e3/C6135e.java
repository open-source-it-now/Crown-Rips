package p366e3;

import android.content.Intent;
import com.facebook.C4322M;
import com.facebook.InterfaceC4473r;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6135e implements InterfaceC4473r {

    /* JADX INFO: renamed from: b */
    public static final b f23252b = new b(null);

    /* JADX INFO: renamed from: c */
    private static final Map f23253c = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Map f23254a = new HashMap();

    /* JADX INFO: renamed from: e3.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo26244a(int i10, Intent intent);
    }

    /* JADX INFO: renamed from: e3.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final synchronized a m26246b(int i10) {
            return (a) C6135e.f23253c.get(Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final boolean m26247d(int i10, int i11, Intent intent) {
            a aVarM26246b = m26246b(i10);
            if (aVarM26246b != null) {
                return aVarM26246b.mo26244a(i11, intent);
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        public final synchronized void m26248c(int i10, a callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (C6135e.f23253c.containsKey(Integer.valueOf(i10))) {
                return;
            }
            C6135e.f23253c.put(Integer.valueOf(i10), callback);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: e3.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        Login(0),
        Share(1),
        Message(2),
        Like(3),
        GameRequest(4),
        AppGroupCreate(5),
        AppGroupJoin(6),
        AppInvite(7),
        DeviceShare(8),
        GamingFriendFinder(9),
        GamingGroupIntegration(10),
        Referral(11),
        GamingContextCreate(12),
        GamingContextSwitch(13),
        GamingContextChoose(14),
        TournamentShareDialog(15),
        TournamentJoinDialog(16);


        /* JADX INFO: renamed from: a */
        private final int f23273a;

        c(int i10) {
            this.f23273a = i10;
        }

        /* JADX INFO: renamed from: b */
        public final int m26250b() {
            return C4322M.m19019r() + this.f23273a;
        }
    }

    @Override // com.facebook.InterfaceC4473r
    /* JADX INFO: renamed from: a */
    public boolean mo19980a(int i10, int i11, Intent intent) {
        a aVar = (a) this.f23254a.get(Integer.valueOf(i10));
        return aVar != null ? aVar.mo26244a(i11, intent) : f23252b.m26247d(i10, i11, intent);
    }

    /* JADX INFO: renamed from: c */
    public final void m26243c(int i10, a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f23254a.put(Integer.valueOf(i10), callback);
    }
}
