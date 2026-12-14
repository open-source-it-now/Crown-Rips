package p154M9;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: M9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1560b {

    /* JADX INFO: renamed from: M9.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function1 f5235a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean[] f5236b;

        a(Function1 function1, boolean[] zArr) {
            this.f5235a = function1;
            this.f5236b = zArr;
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: c */
        public boolean mo4763c(Object obj) {
            if (((Boolean) this.f5235a.invoke(obj)).booleanValue()) {
                this.f5236b[0] = true;
            }
            return !this.f5236b[0];
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo4762a() {
            return Boolean.valueOf(this.f5236b[0]);
        }
    }

    /* JADX INFO: renamed from: M9.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        Iterable mo4723a(Object obj);
    }

    /* JADX INFO: renamed from: M9.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        Object mo4762a();

        /* JADX INFO: renamed from: b */
        void mo5864b(Object obj);

        /* JADX INFO: renamed from: c */
        boolean mo4763c(Object obj);
    }

    /* JADX INFO: renamed from: M9.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo5865a(Object obj);
    }

    /* JADX INFO: renamed from: M9.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class f implements e {

        /* JADX INFO: renamed from: a */
        private final Set f5237a;

        public f() {
            this(new HashSet());
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m5866b(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        @Override // p154M9.AbstractC1560b.e
        /* JADX INFO: renamed from: a */
        public boolean mo5865a(Object obj) {
            return this.f5237a.add(obj);
        }

        public f(Set set) {
            if (set == null) {
                m5866b(0);
            }
            this.f5237a = set;
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m5858a(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i10) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static Object m5859b(Collection collection, c cVar, d dVar) {
        if (collection == null) {
            m5858a(4);
        }
        if (cVar == null) {
            m5858a(5);
        }
        if (dVar == null) {
            m5858a(6);
        }
        return m5860c(collection, cVar, new f(), dVar);
    }

    /* JADX INFO: renamed from: c */
    public static Object m5860c(Collection collection, c cVar, e eVar, d dVar) {
        if (collection == null) {
            m5858a(0);
        }
        if (cVar == null) {
            m5858a(1);
        }
        if (eVar == null) {
            m5858a(2);
        }
        if (dVar == null) {
            m5858a(3);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m5861d(it.next(), cVar, eVar, dVar);
        }
        return dVar.mo4762a();
    }

    /* JADX INFO: renamed from: d */
    public static void m5861d(Object obj, c cVar, e eVar, d dVar) {
        if (obj == null) {
            m5858a(22);
        }
        if (cVar == null) {
            m5858a(23);
        }
        if (eVar == null) {
            m5858a(24);
        }
        if (dVar == null) {
            m5858a(25);
        }
        if (eVar.mo5865a(obj) && dVar.mo4763c(obj)) {
            Iterator it = cVar.mo4723a(obj).iterator();
            while (it.hasNext()) {
                m5861d(it.next(), cVar, eVar, dVar);
            }
            dVar.mo5864b(obj);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Boolean m5862e(Collection collection, c cVar, Function1 function1) {
        if (collection == null) {
            m5858a(7);
        }
        if (cVar == null) {
            m5858a(8);
        }
        if (function1 == null) {
            m5858a(9);
        }
        return (Boolean) m5859b(collection, cVar, new a(function1, new boolean[1]));
    }

    /* JADX INFO: renamed from: M9.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b implements d {
        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: b */
        public void mo5864b(Object obj) {
        }
    }
}
