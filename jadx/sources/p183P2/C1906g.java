package p183P2;

import com.google.android.gms.common.api.Api;
import java.util.Collections;
import java.util.List;
import p098I1.AbstractC0924k;
import p207R2.C2145o;
import p207R2.InterfaceC2146p;

/* JADX INFO: renamed from: P2.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1906g implements InterfaceC1904e {

    /* JADX INFO: renamed from: a */
    private final b f6814a;

    /* JADX INFO: renamed from: P2.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements b {
        @Override // p183P2.C1906g.b
        /* JADX INFO: renamed from: a */
        public List mo7382a() {
            return Collections.EMPTY_LIST;
        }

        @Override // p183P2.C1906g.b
        /* JADX INFO: renamed from: b */
        public int mo7383b() {
            return 0;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: P2.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        List mo7382a();

        /* JADX INFO: renamed from: b */
        int mo7383b();
    }

    public C1906g() {
        this(new a());
    }

    @Override // p183P2.InterfaceC1904e
    /* JADX INFO: renamed from: a */
    public InterfaceC2146p mo7372a(int i10) {
        return C2145o.m8218d(i10, i10 >= this.f6814a.mo7383b(), false);
    }

    @Override // p183P2.InterfaceC1904e
    /* JADX INFO: renamed from: b */
    public int mo7373b(int i10) {
        List listMo7382a = this.f6814a.mo7382a();
        if (listMo7382a == null || listMo7382a.isEmpty()) {
            return i10 + 1;
        }
        for (int i11 = 0; i11 < listMo7382a.size(); i11++) {
            if (((Integer) listMo7382a.get(i11)).intValue() > i10) {
                return ((Integer) listMo7382a.get(i11)).intValue();
            }
        }
        return Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    @Override // p183P2.InterfaceC1904e
    /* JADX INFO: renamed from: c */
    public boolean mo7374c() {
        return true;
    }

    public C1906g(b bVar) {
        this.f6814a = (b) AbstractC0924k.m3502g(bVar);
    }
}
