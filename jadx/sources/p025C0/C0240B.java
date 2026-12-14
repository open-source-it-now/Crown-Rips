package p025C0;

import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface;
import p013B0.AbstractC0113i;
import p013B0.InterfaceC0118n;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0240B implements WebViewStartUpCallbackBoundaryInterface {

    /* JADX INFO: renamed from: a */
    private final AbstractC0113i.c f901a;

    /* JADX INFO: renamed from: C0.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0118n {

        /* JADX INFO: renamed from: a */
        private final List f902a;

        /* JADX INFO: renamed from: b */
        private final List f903b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f904c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ List f905d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ WebViewStartUpResultBoundaryInterface f906e;

        a(List list, List list2, WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface) {
            this.f904c = list;
            this.f905d = list2;
            this.f906e = webViewStartUpResultBoundaryInterface;
            this.f902a = list;
            this.f903b = list2;
        }

        @Override // p013B0.InterfaceC0118n
        /* JADX INFO: renamed from: a */
        public List mo497a() {
            return this.f902a;
        }

        @Override // p013B0.InterfaceC0118n
        public Long getMaxTimePerTaskInUiThreadMillis() {
            return this.f906e.getMaxTimePerTaskInUiThreadMillis();
        }

        @Override // p013B0.InterfaceC0118n
        public Long getTotalTimeInUiThreadMillis() {
            return this.f906e.getTotalTimeInUiThreadMillis();
        }
    }

    /* JADX INFO: renamed from: C0.B$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final Throwable f908a;

        b(Throwable th) {
            this.f908a = th;
        }
    }

    public C0240B(AbstractC0113i.c cVar) {
        this.f901a = cVar;
    }

    /* JADX INFO: renamed from: a */
    private List m955a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b((Throwable) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC0118n m956b(WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface) {
        return new a(m955a(webViewStartUpResultBoundaryInterface.getBlockingStartUpLocations()), AbstractC0260p.f1018s0.mo964c() ? m955a(webViewStartUpResultBoundaryInterface.getAsyncStartUpLocations()) : null, webViewStartUpResultBoundaryInterface);
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface
    public void onSuccess(InvocationHandler invocationHandler) {
        WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface = (WebViewStartUpResultBoundaryInterface) AbstractC9469a.m40245a(WebViewStartUpResultBoundaryInterface.class, invocationHandler);
        Objects.requireNonNull(webViewStartUpResultBoundaryInterface);
        this.f901a.mo486a(m956b(webViewStartUpResultBoundaryInterface));
    }
}
