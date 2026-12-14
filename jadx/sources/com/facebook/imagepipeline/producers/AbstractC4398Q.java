package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import p098I1.AbstractC0924k;
import p098I1.AbstractC0926m;
import p135L2.EnumC1305e;
import p194Q1.EnumC2063e;
import p291Y2.C2918b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4398Q implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    final Map f17794a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4408a0 f17795b;

    /* JADX INFO: renamed from: c */
    private final boolean f17796c;

    /* JADX INFO: renamed from: d */
    private final String f17797d;

    /* JADX INFO: renamed from: e */
    private final String f17798e;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a {

        /* JADX INFO: renamed from: a */
        private final Object f17799a;

        /* JADX INFO: renamed from: b */
        private final CopyOnWriteArraySet f17800b = AbstractC0926m.m3507a();

        /* JADX INFO: renamed from: c */
        private Closeable f17801c;

        /* JADX INFO: renamed from: d */
        private float f17802d;

        /* JADX INFO: renamed from: e */
        private int f17803e;

        /* JADX INFO: renamed from: f */
        private C4415e f17804f;

        /* JADX INFO: renamed from: g */
        private b f17805g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9569a extends AbstractC4417f {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Pair f17807a;

            C9569a(Pair pair) {
                this.f17807a = pair;
            }

            @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: a */
            public void mo3534a() {
                boolean zRemove;
                List list;
                C4415e c4415e;
                List listM19582t;
                List listM19580r;
                synchronized (a.this) {
                    try {
                        zRemove = a.this.f17800b.remove(this.f17807a);
                        list = null;
                        if (!zRemove) {
                            c4415e = null;
                            listM19582t = null;
                        } else if (a.this.f17800b.isEmpty()) {
                            c4415e = a.this.f17804f;
                            listM19582t = null;
                        } else {
                            List listM19581s = a.this.m19581s();
                            listM19582t = a.this.m19582t();
                            listM19580r = a.this.m19580r();
                            c4415e = null;
                            list = listM19581s;
                        }
                        listM19580r = listM19582t;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C4415e.m19671d(list);
                C4415e.m19672e(listM19582t);
                C4415e.m19670b(listM19580r);
                if (c4415e != null) {
                    if (!AbstractC4398Q.this.f17796c || c4415e.mo19657v()) {
                        c4415e.m19674f();
                    } else {
                        C4415e.m19672e(c4415e.m19678n(EnumC1305e.LOW));
                    }
                }
                if (zRemove) {
                    ((InterfaceC4433n) this.f17807a.first).mo19665a();
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4417f, com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: b */
            public void mo19588b() {
                C4415e.m19670b(a.this.m19580r());
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4417f, com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: c */
            public void mo19589c() {
                C4415e.m19672e(a.this.m19582t());
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4417f, com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: d */
            public void mo19590d() {
                C4415e.m19671d(a.this.m19581s());
            }
        }

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Q$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private class b extends AbstractC4411c {
            @Override // com.facebook.imagepipeline.producers.AbstractC4411c
            /* JADX INFO: renamed from: f */
            protected void mo6565f() {
                try {
                    if (C2918b.m11442d()) {
                        C2918b.m11439a("MultiplexProducer#onCancellation");
                    }
                    a.this.m19584m(this);
                } finally {
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4411c
            /* JADX INFO: renamed from: g */
            protected void mo6566g(Throwable th) {
                try {
                    if (C2918b.m11442d()) {
                        C2918b.m11439a("MultiplexProducer#onFailure");
                    }
                    a.this.m19585n(this, th);
                } finally {
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4411c
            /* JADX INFO: renamed from: i */
            protected void mo6568i(float f10) {
                try {
                    if (C2918b.m11442d()) {
                        C2918b.m11439a("MultiplexProducer#onProgressUpdate");
                    }
                    a.this.m19587p(this, f10);
                } finally {
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.AbstractC4411c
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public void mo6567h(Closeable closeable, int i10) {
                try {
                    if (C2918b.m11442d()) {
                        C2918b.m11439a("MultiplexProducer#onNewResult");
                    }
                    a.this.m19586o(this, closeable, i10);
                } finally {
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                    }
                }
            }

            private b() {
            }
        }

        public a(Object obj) {
            this.f17799a = obj;
        }

        /* JADX INFO: renamed from: g */
        private void m19574g(Pair pair, InterfaceC4410b0 interfaceC4410b0) {
            interfaceC4410b0.mo19654i(new C9569a(pair));
        }

        /* JADX INFO: renamed from: i */
        private void m19575i(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        private synchronized boolean m19576j() {
            Iterator it = this.f17800b.iterator();
            while (it.hasNext()) {
                if (((InterfaceC4410b0) ((Pair) it.next()).second).mo19648C0()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: k */
        private synchronized boolean m19577k() {
            Iterator it = this.f17800b.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC4410b0) ((Pair) it.next()).second).mo19657v()) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: l */
        private synchronized EnumC1305e m19578l() {
            EnumC1305e enumC1305eM4897b;
            enumC1305eM4897b = EnumC1305e.LOW;
            Iterator it = this.f17800b.iterator();
            while (it.hasNext()) {
                enumC1305eM4897b = EnumC1305e.m4897b(enumC1305eM4897b, ((InterfaceC4410b0) ((Pair) it.next()).second).mo19652g());
            }
            return enumC1305eM4897b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public void m19579q(EnumC2063e enumC2063e) {
            synchronized (this) {
                try {
                    AbstractC0924k.m3497b(Boolean.valueOf(this.f17804f == null));
                    AbstractC0924k.m3497b(Boolean.valueOf(this.f17805g == null));
                    if (this.f17800b.isEmpty()) {
                        AbstractC4398Q.this.m19567k(this.f17799a, this);
                        return;
                    }
                    InterfaceC4410b0 interfaceC4410b0 = (InterfaceC4410b0) ((Pair) this.f17800b.iterator().next()).second;
                    C4415e c4415e = new C4415e(interfaceC4410b0.mo19653h(), interfaceC4410b0.getId(), interfaceC4410b0.mo19658x0(), interfaceC4410b0.mo19651c(), interfaceC4410b0.mo19650Y0(), m19577k(), m19576j(), m19578l(), interfaceC4410b0.mo19655j());
                    this.f17804f = c4415e;
                    c4415e.mo8167p(interfaceC4410b0.getExtras());
                    if (enumC2063e.m7931b()) {
                        this.f17804f.mo8164F("started_as_prefetch", Boolean.valueOf(enumC2063e.m7930a()));
                    }
                    b bVar = new b();
                    this.f17805g = bVar;
                    AbstractC4398Q.this.f17795b.mo19467a(bVar, this.f17804f);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public synchronized List m19580r() {
            C4415e c4415e = this.f17804f;
            if (c4415e == null) {
                return null;
            }
            return c4415e.m19676l(m19576j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public synchronized List m19581s() {
            C4415e c4415e = this.f17804f;
            if (c4415e == null) {
                return null;
            }
            return c4415e.m19677m(m19577k());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public synchronized List m19582t() {
            C4415e c4415e = this.f17804f;
            if (c4415e == null) {
                return null;
            }
            return c4415e.m19678n(m19578l());
        }

        /* JADX INFO: renamed from: h */
        public boolean m19583h(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
            Pair pairCreate = Pair.create(interfaceC4433n, interfaceC4410b0);
            synchronized (this) {
                try {
                    if (AbstractC4398Q.this.m19565i(this.f17799a) != this) {
                        return false;
                    }
                    this.f17800b.add(pairCreate);
                    List listM19581s = m19581s();
                    List listM19582t = m19582t();
                    List listM19580r = m19580r();
                    Closeable closeableMo19564g = this.f17801c;
                    float f10 = this.f17802d;
                    int i10 = this.f17803e;
                    C4415e.m19671d(listM19581s);
                    C4415e.m19672e(listM19582t);
                    C4415e.m19670b(listM19580r);
                    synchronized (pairCreate) {
                        try {
                            synchronized (this) {
                                try {
                                    if (closeableMo19564g != this.f17801c) {
                                        closeableMo19564g = null;
                                    } else if (closeableMo19564g != null) {
                                        closeableMo19564g = AbstractC4398Q.this.mo19564g(closeableMo19564g);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (closeableMo19564g != null) {
                                if (f10 > 0.0f) {
                                    interfaceC4433n.mo19666b(f10);
                                }
                                interfaceC4433n.mo19667c(closeableMo19564g, i10);
                                m19575i(closeableMo19564g);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    m19574g(pairCreate, interfaceC4410b0);
                    return true;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public void m19584m(b bVar) {
            synchronized (this) {
                try {
                    if (this.f17805g != bVar) {
                        return;
                    }
                    this.f17805g = null;
                    this.f17804f = null;
                    m19575i(this.f17801c);
                    this.f17801c = null;
                    m19579q(EnumC2063e.UNSET);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: n */
        public void m19585n(b bVar, Throwable th) {
            synchronized (this) {
                try {
                    if (this.f17805g != bVar) {
                        return;
                    }
                    this.f17800b.clear();
                    AbstractC4398Q.this.m19567k(this.f17799a, this);
                    m19575i(this.f17801c);
                    this.f17801c = null;
                    for (Pair pair : this.f17800b) {
                        synchronized (pair) {
                            try {
                                ((InterfaceC4410b0) pair.second).mo19658x0().mo9229k((InterfaceC4410b0) pair.second, AbstractC4398Q.this.f17797d, th, null);
                                C4415e c4415e = this.f17804f;
                                if (c4415e != null) {
                                    ((InterfaceC4410b0) pair.second).mo8167p(c4415e.getExtras());
                                }
                                ((InterfaceC4433n) pair.first).onFailure(th);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public void m19586o(b bVar, Closeable closeable, int i10) {
            synchronized (this) {
                try {
                    if (this.f17805g != bVar) {
                        return;
                    }
                    m19575i(this.f17801c);
                    this.f17801c = null;
                    int size = this.f17800b.size();
                    if (AbstractC4411c.m19660e(i10)) {
                        this.f17801c = AbstractC4398Q.this.mo19564g(closeable);
                        this.f17803e = i10;
                    } else {
                        this.f17800b.clear();
                        AbstractC4398Q.this.m19567k(this.f17799a, this);
                    }
                    for (Pair pair : this.f17800b) {
                        synchronized (pair) {
                            try {
                                if (AbstractC4411c.m19659d(i10)) {
                                    ((InterfaceC4410b0) pair.second).mo19658x0().mo9228j((InterfaceC4410b0) pair.second, AbstractC4398Q.this.f17797d, null);
                                    C4415e c4415e = this.f17804f;
                                    if (c4415e != null) {
                                        ((InterfaceC4410b0) pair.second).mo8167p(c4415e.getExtras());
                                    }
                                    ((InterfaceC4410b0) pair.second).mo8164F(AbstractC4398Q.this.f17798e, Integer.valueOf(size));
                                }
                                ((InterfaceC4433n) pair.first).mo19667c(closeable, i10);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: p */
        public void m19587p(b bVar, float f10) {
            synchronized (this) {
                try {
                    if (this.f17805g != bVar) {
                        return;
                    }
                    this.f17802d = f10;
                    for (Pair pair : this.f17800b) {
                        synchronized (pair) {
                            ((InterfaceC4433n) pair.first).mo19666b(f10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected AbstractC4398Q(InterfaceC4408a0 interfaceC4408a0, String str, String str2) {
        this(interfaceC4408a0, str, str2, false);
    }

    /* JADX INFO: renamed from: h */
    private synchronized a m19563h(Object obj) {
        a aVar;
        aVar = new a(obj);
        this.f17794a.put(obj, aVar);
        return aVar;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        a aVarM19565i;
        boolean z10;
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("MultiplexProducer#produceResults");
            }
            interfaceC4410b0.mo19658x0().mo9223e(interfaceC4410b0, this.f17797d);
            Object objMo19566j = mo19566j(interfaceC4410b0);
            do {
                synchronized (this) {
                    try {
                        aVarM19565i = m19565i(objMo19566j);
                        if (aVarM19565i == null) {
                            aVarM19565i = m19563h(objMo19566j);
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (!aVarM19565i.m19583h(interfaceC4433n, interfaceC4410b0));
            if (z10) {
                aVarM19565i.m19579q(EnumC2063e.m7929c(interfaceC4410b0.mo19657v()));
            }
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        } catch (Throwable th2) {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    protected abstract Closeable mo19564g(Closeable closeable);

    /* JADX INFO: renamed from: i */
    protected synchronized a m19565i(Object obj) {
        return (a) this.f17794a.get(obj);
    }

    /* JADX INFO: renamed from: j */
    protected abstract Object mo19566j(InterfaceC4410b0 interfaceC4410b0);

    /* JADX INFO: renamed from: k */
    protected synchronized void m19567k(Object obj, a aVar) {
        if (this.f17794a.get(obj) == aVar) {
            this.f17794a.remove(obj);
        }
    }

    protected AbstractC4398Q(InterfaceC4408a0 interfaceC4408a0, String str, String str2, boolean z10) {
        this.f17795b = interfaceC4408a0;
        this.f17794a = new HashMap();
        this.f17796c = z10;
        this.f17797d = str;
        this.f17798e = str2;
    }
}
