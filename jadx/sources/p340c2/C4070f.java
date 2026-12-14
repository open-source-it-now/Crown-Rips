package p340c2;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: c2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4070f implements InterfaceC4068d {

    /* JADX INFO: renamed from: a */
    private final List f16762a = new ArrayList(2);

    /* JADX INFO: renamed from: d */
    private synchronized void m18461d(String str, Throwable th) {
        Log.e("FdingControllerListener", str, th);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m18462a(InterfaceC4068d interfaceC4068d) {
        this.f16762a.add(interfaceC4068d);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m18463b() {
        this.f16762a.clear();
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: c */
    public void mo18456c(String str, Object obj) {
        int size = this.f16762a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                InterfaceC4068d interfaceC4068d = (InterfaceC4068d) this.f16762a.get(i10);
                if (interfaceC4068d != null) {
                    interfaceC4068d.mo18456c(str, obj);
                }
            } catch (Exception e10) {
                m18461d("InternalListener exception in onIntermediateImageSet", e10);
            }
        }
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: f */
    public synchronized void mo18453f(String str, Object obj, Animatable animatable) {
        int size = this.f16762a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                InterfaceC4068d interfaceC4068d = (InterfaceC4068d) this.f16762a.get(i10);
                if (interfaceC4068d != null) {
                    interfaceC4068d.mo18453f(str, obj, animatable);
                }
            } catch (Exception e10) {
                m18461d("InternalListener exception in onFinalImageSet", e10);
            }
        }
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: i */
    public synchronized void mo18457i(String str, Throwable th) {
        int size = this.f16762a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                InterfaceC4068d interfaceC4068d = (InterfaceC4068d) this.f16762a.get(i10);
                if (interfaceC4068d != null) {
                    interfaceC4068d.mo18457i(str, th);
                }
            } catch (Exception e10) {
                m18461d("InternalListener exception in onFailure", e10);
            }
        }
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: k */
    public synchronized void mo18458k(String str) {
        int size = this.f16762a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                InterfaceC4068d interfaceC4068d = (InterfaceC4068d) this.f16762a.get(i10);
                if (interfaceC4068d != null) {
                    interfaceC4068d.mo18458k(str);
                }
            } catch (Exception e10) {
                m18461d("InternalListener exception in onRelease", e10);
            }
        }
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: p */
    public synchronized void mo18459p(String str, Object obj) {
        int size = this.f16762a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                InterfaceC4068d interfaceC4068d = (InterfaceC4068d) this.f16762a.get(i10);
                if (interfaceC4068d != null) {
                    interfaceC4068d.mo18459p(str, obj);
                }
            } catch (Exception e10) {
                m18461d("InternalListener exception in onSubmit", e10);
            }
        }
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: q */
    public void mo18460q(String str, Throwable th) {
        int size = this.f16762a.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                InterfaceC4068d interfaceC4068d = (InterfaceC4068d) this.f16762a.get(i10);
                if (interfaceC4068d != null) {
                    interfaceC4068d.mo18460q(str, th);
                }
            } catch (Exception e10) {
                m18461d("InternalListener exception in onIntermediateImageFailed", e10);
            }
        }
    }
}
