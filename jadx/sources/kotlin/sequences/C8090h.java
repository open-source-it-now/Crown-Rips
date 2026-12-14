package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.sequences.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8090h extends AbstractC8091i implements Iterator, InterfaceC8486c, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private int f30837a;

    /* JADX INFO: renamed from: b */
    private Object f30838b;

    /* JADX INFO: renamed from: c */
    private Iterator f30839c;

    /* JADX INFO: renamed from: d */
    private InterfaceC8486c f30840d;

    /* JADX INFO: renamed from: k */
    private final Throwable m34762k() {
        int i10 = this.f30837a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f30837a);
    }

    /* JADX INFO: renamed from: m */
    private final Object m34763m() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // kotlin.sequences.AbstractC8091i
    /* JADX INFO: renamed from: g */
    public Object mo34764g(Object obj, InterfaceC8486c interfaceC8486c) {
        this.f30838b = obj;
        this.f30837a = 3;
        this.f30840d = interfaceC8486c;
        Object objE = AbstractC8638b.m37196e();
        if (objE == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objE == AbstractC8638b.m37196e() ? objE : Unit.f30640a;
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        return C7991e.f30709a;
    }

    @Override // kotlin.sequences.AbstractC8091i
    /* JADX INFO: renamed from: h */
    public Object mo34765h(Iterator it, InterfaceC8486c interfaceC8486c) {
        if (!it.hasNext()) {
            return Unit.f30640a;
        }
        this.f30839c = it;
        this.f30837a = 2;
        this.f30840d = interfaceC8486c;
        Object objE = AbstractC8638b.m37196e();
        if (objE == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objE == AbstractC8638b.m37196e() ? objE : Unit.f30640a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.f30837a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw m34762k();
                }
                Iterator it = this.f30839c;
                Intrinsics.m34619d(it);
                if (it.hasNext()) {
                    this.f30837a = 2;
                    return true;
                }
                this.f30839c = null;
            }
            this.f30837a = 5;
            InterfaceC8486c interfaceC8486c = this.f30840d;
            Intrinsics.m34619d(interfaceC8486c);
            this.f30840d = null;
            interfaceC8486c.resumeWith(C8208m.m35233b(Unit.f30640a));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m34766n(InterfaceC8486c interfaceC8486c) {
        this.f30840d = interfaceC8486c;
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i10 = this.f30837a;
        if (i10 == 0 || i10 == 1) {
            return m34763m();
        }
        if (i10 == 2) {
            this.f30837a = 1;
            Iterator it = this.f30839c;
            Intrinsics.m34619d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw m34762k();
        }
        this.f30837a = 0;
        Object obj = this.f30838b;
        this.f30838b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p497o8.InterfaceC8486c
    public void resumeWith(Object obj) {
        AbstractC8209n.m35242b(obj);
        this.f30837a = 4;
    }
}
