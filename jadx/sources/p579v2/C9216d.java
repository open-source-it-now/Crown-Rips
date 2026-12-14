package p579v2;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9216d extends C9213a {

    /* JADX INFO: renamed from: d */
    public static final a f34617d = new a(null);

    /* JADX INFO: renamed from: c */
    private final List f34618c = new ArrayList(2);

    /* JADX INFO: renamed from: v2.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m39583A(InterfaceC9214b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f34618c.remove(listener);
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: c */
    public void mo12466c(String id, Object obj) {
        Intrinsics.checkNotNullParameter(id, "id");
        int size = this.f34618c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((InterfaceC9214b) this.f34618c.get(i10)).mo12466c(id, obj);
                    Unit unit = Unit.f30640a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageSet", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: h */
    public void mo12468h(String id, Object obj, InterfaceC9214b.a aVar) {
        Intrinsics.checkNotNullParameter(id, "id");
        int size = this.f34618c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((InterfaceC9214b) this.f34618c.get(i10)).mo12468h(id, obj, aVar);
                    Unit unit = Unit.f30640a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onSubmit", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: i */
    public void mo39582i(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int size = this.f34618c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((InterfaceC9214b) this.f34618c.get(i10)).mo39582i(id);
                    Unit unit = Unit.f30640a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageFailed", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: j */
    public void mo12469j(String id, Object obj, InterfaceC9214b.a aVar) {
        Intrinsics.checkNotNullParameter(id, "id");
        int size = this.f34618c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((InterfaceC9214b) this.f34618c.get(i10)).mo12469j(id, obj, aVar);
                    Unit unit = Unit.f30640a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFinalImageSet", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: o */
    public void mo12470o(String id, InterfaceC9214b.a aVar) {
        Intrinsics.checkNotNullParameter(id, "id");
        int size = this.f34618c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((InterfaceC9214b) this.f34618c.get(i10)).mo12470o(id, aVar);
                    Unit unit = Unit.f30640a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onRelease", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: p */
    public void mo12471p(String id, Throwable th, InterfaceC9214b.a aVar) {
        Intrinsics.checkNotNullParameter(id, "id");
        int size = this.f34618c.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                try {
                    ((InterfaceC9214b) this.f34618c.get(i10)).mo12471p(id, th, aVar);
                    Unit unit = Unit.f30640a;
                } catch (Exception e10) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFailure", e10);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final synchronized void m39584v(InterfaceC9214b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f34618c.add(listener);
    }
}
