package com.facebook.react.fabric;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.fabric.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4660b implements ReactMarker.FabricMarkerListener {

    /* JADX INFO: renamed from: c */
    private static final a f18714c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C4668h f18715d = new C4668h();

    /* JADX INFO: renamed from: e */
    public static final C4668h f18716e = new C4668h();

    /* JADX INFO: renamed from: f */
    public static final C4668h f18717f = new C4668h();

    /* JADX INFO: renamed from: g */
    public static final C4668h f18718g = new C4668h();

    /* JADX INFO: renamed from: h */
    public static final C4668h f18719h = new C4668h();

    /* JADX INFO: renamed from: a */
    private final Map f18720a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    private final List f18721b = new ArrayList();

    /* JADX INFO: renamed from: com.facebook.react.fabric.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final boolean m20498b(ReactMarkerConstants reactMarkerConstants) {
            return reactMarkerConstants == ReactMarkerConstants.FABRIC_COMMIT_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_COMMIT_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_DIFF_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_DIFF_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_LAYOUT_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_LAYOUT_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.fabric.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo20499a(c cVar);
    }

    /* JADX INFO: renamed from: com.facebook.react.fabric.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final long f18722a;

        /* JADX INFO: renamed from: b */
        private final Map f18723b = new LinkedHashMap();

        public c(int i10) {
            this.f18722a = i10;
        }

        /* JADX INFO: renamed from: q */
        private final long m20500q(ReactMarkerConstants reactMarkerConstants) {
            d dVar = (d) this.f18723b.get(reactMarkerConstants);
            if (dVar != null) {
                return dVar.m20518a();
            }
            return -1L;
        }

        /* JADX INFO: renamed from: a */
        public final void m20501a(ReactMarkerConstants key, d data) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(data, "data");
            this.f18723b.put(key, data);
        }

        /* JADX INFO: renamed from: b */
        public final long m20502b() {
            return m20503c() - m20504d();
        }

        /* JADX INFO: renamed from: c */
        public final long m20503c() {
            return m20500q(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END);
        }

        /* JADX INFO: renamed from: d */
        public final long m20504d() {
            return m20500q(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START);
        }

        /* JADX INFO: renamed from: e */
        public final long m20505e() {
            return m20506f() - m20508h();
        }

        /* JADX INFO: renamed from: f */
        public final long m20506f() {
            return m20500q(ReactMarkerConstants.FABRIC_COMMIT_END);
        }

        /* JADX INFO: renamed from: g */
        public final long m20507g() {
            return this.f18722a;
        }

        /* JADX INFO: renamed from: h */
        public final long m20508h() {
            return m20500q(ReactMarkerConstants.FABRIC_COMMIT_START);
        }

        /* JADX INFO: renamed from: i */
        public final long m20509i() {
            return m20510j() - m20511k();
        }

        /* JADX INFO: renamed from: j */
        public final long m20510j() {
            return m20500q(ReactMarkerConstants.FABRIC_DIFF_END);
        }

        /* JADX INFO: renamed from: k */
        public final long m20511k() {
            return m20500q(ReactMarkerConstants.FABRIC_DIFF_START);
        }

        /* JADX INFO: renamed from: l */
        public final long m20512l() {
            return m20500q(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END);
        }

        /* JADX INFO: renamed from: m */
        public final long m20513m() {
            return m20500q(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START);
        }

        /* JADX INFO: renamed from: n */
        public final long m20514n() {
            return m20515o() - m20516p();
        }

        /* JADX INFO: renamed from: o */
        public final long m20515o() {
            return m20500q(ReactMarkerConstants.FABRIC_LAYOUT_END);
        }

        /* JADX INFO: renamed from: p */
        public final long m20516p() {
            return m20500q(ReactMarkerConstants.FABRIC_LAYOUT_START);
        }

        /* JADX INFO: renamed from: r */
        public final long m20517r() {
            return m20512l() - m20513m();
        }

        public String toString() {
            return "FabricCommitPoint{mCommitNumber=" + this.f18722a + ", mPoints=" + this.f18723b + "}";
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.fabric.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final long f18724a;

        /* JADX INFO: renamed from: b */
        private final int f18725b;

        public d(long j10, int i10) {
            this.f18724a = j10;
            this.f18725b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final long m20518a() {
            return this.f18724a;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m20494b(c cVar) {
        Iterator it = this.f18721b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo20499a(cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20495a(b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f18721b.add(listener);
    }

    /* JADX INFO: renamed from: c */
    public final void m20496c(b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f18721b.remove(listener);
    }

    @Override // com.facebook.react.bridge.ReactMarker.FabricMarkerListener
    public void logFabricMarker(ReactMarkerConstants name, String str, int i10, long j10) {
        Intrinsics.checkNotNullParameter(name, "name");
        logFabricMarker(name, str, i10, j10, 0);
    }

    @Override // com.facebook.react.bridge.ReactMarker.FabricMarkerListener
    public void logFabricMarker(ReactMarkerConstants name, String str, int i10, long j10, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (f18714c.m20498b(name)) {
            c cVar = (c) this.f18720a.get(Integer.valueOf(i10));
            if (cVar == null) {
                cVar = new c(i10);
                this.f18720a.put(Integer.valueOf(i10), cVar);
            }
            cVar.m20501a(name, new d(j10, i11));
            if ((name == ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END || name == ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END) && j10 > 0) {
                m20494b(cVar);
                this.f18720a.remove(Integer.valueOf(i10));
            }
        }
    }
}
