package p371e8;

import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import p043D6.InterfaceC0446c;

/* JADX INFO: renamed from: e8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6194g {

    /* JADX INFO: renamed from: a */
    private final Queue f23590a = new LinkedList();

    /* JADX INFO: renamed from: b */
    private Object f23591b;

    /* JADX INFO: renamed from: a */
    private final void m26523a(InterfaceC0446c interfaceC0446c) {
        this.f23590a.add(interfaceC0446c);
    }

    /* JADX INFO: renamed from: d */
    private final void m26524d() {
        if (this.f23591b == null) {
            return;
        }
        InterfaceC0446c interfaceC0446c = (InterfaceC0446c) this.f23590a.poll();
        while (interfaceC0446c != null) {
            interfaceC0446c.apply(this.f23591b);
            interfaceC0446c = (InterfaceC0446c) this.f23590a.poll();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26525b() {
        this.f23591b = null;
        this.f23590a.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m26526c(InterfaceC0446c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Object obj = this.f23591b;
        if (obj != null) {
            action.apply(obj);
        } else {
            m26523a(action);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26527e() {
        return this.f23591b != null;
    }

    /* JADX INFO: renamed from: f */
    public final void m26528f(Object obj) {
        this.f23591b = obj;
        m26524d();
    }
}
