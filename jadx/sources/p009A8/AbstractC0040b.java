package p009A8;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;

/* JADX INFO: renamed from: A8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0040b implements InterfaceC0042d {

    /* JADX INFO: renamed from: a */
    private Object f257a;

    public AbstractC0040b(Object obj) {
        this.f257a = obj;
    }

    @Override // p009A8.InterfaceC0042d, p009A8.InterfaceC0041c
    /* JADX INFO: renamed from: a */
    public Object mo147a(Object obj, InterfaceC8071k property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f257a;
    }

    @Override // p009A8.InterfaceC0042d
    /* JADX INFO: renamed from: b */
    public void mo148b(Object obj, InterfaceC8071k property, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj3 = this.f257a;
        if (mo150d(property, obj3, obj2)) {
            this.f257a = obj2;
            mo149c(property, obj3, obj2);
        }
    }

    /* JADX INFO: renamed from: c */
    protected void mo149c(InterfaceC8071k property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo150d(InterfaceC8071k property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        return true;
    }

    public String toString() {
        return "ObservableProperty(value=" + this.f257a + ')';
    }
}
