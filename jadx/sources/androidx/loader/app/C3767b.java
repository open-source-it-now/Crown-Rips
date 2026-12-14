package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.C3504r;
import androidx.lifecycle.AbstractC3724F;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.C3727I;
import androidx.lifecycle.C3758s;
import androidx.lifecycle.InterfaceC3752m;
import androidx.lifecycle.InterfaceC3759t;
import androidx.loader.content.AbstractC3770c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: androidx.loader.app.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3767b extends AbstractC3766a {

    /* JADX INFO: renamed from: c */
    static boolean f14971c = false;

    /* JADX INFO: renamed from: a */
    private final InterfaceC3752m f14972a;

    /* JADX INFO: renamed from: b */
    private final c f14973b;

    /* JADX INFO: renamed from: androidx.loader.app.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends C3758s implements AbstractC3770c.c {

        /* JADX INFO: renamed from: l */
        private final int f14974l;

        /* JADX INFO: renamed from: m */
        private final Bundle f14975m;

        /* JADX INFO: renamed from: n */
        private final AbstractC3770c f14976n;

        /* JADX INFO: renamed from: o */
        private InterfaceC3752m f14977o;

        /* JADX INFO: renamed from: p */
        private b f14978p;

        /* JADX INFO: renamed from: q */
        private AbstractC3770c f14979q;

        a(int i10, Bundle bundle, AbstractC3770c abstractC3770c, AbstractC3770c abstractC3770c2) {
            this.f14974l = i10;
            this.f14975m = bundle;
            this.f14976n = abstractC3770c;
            this.f14979q = abstractC3770c2;
            abstractC3770c.registerListener(i10, this);
        }

        @Override // androidx.loader.content.AbstractC3770c.c
        /* JADX INFO: renamed from: a */
        public void mo16322a(AbstractC3770c abstractC3770c, Object obj) {
            if (C3767b.f14971c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo16224n(obj);
                return;
            }
            if (C3767b.f14971c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo16222l(obj);
        }

        @Override // androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: j */
        protected void mo16220j() {
            if (C3767b.f14971c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f14976n.startLoading();
        }

        @Override // androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: k */
        protected void mo16221k() {
            if (C3767b.f14971c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f14976n.stopLoading();
        }

        @Override // androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: m */
        public void mo16223m(InterfaceC3759t interfaceC3759t) {
            super.mo16223m(interfaceC3759t);
            this.f14977o = null;
            this.f14978p = null;
        }

        @Override // androidx.lifecycle.C3758s, androidx.lifecycle.LiveData
        /* JADX INFO: renamed from: n */
        public void mo16224n(Object obj) {
            super.mo16224n(obj);
            AbstractC3770c abstractC3770c = this.f14979q;
            if (abstractC3770c != null) {
                abstractC3770c.reset();
                this.f14979q = null;
            }
        }

        /* JADX INFO: renamed from: o */
        AbstractC3770c m16323o(boolean z10) {
            if (C3767b.f14971c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f14976n.cancelLoad();
            this.f14976n.abandon();
            b bVar = this.f14978p;
            if (bVar != null) {
                mo16223m(bVar);
                if (z10) {
                    bVar.m16330d();
                }
            }
            this.f14976n.unregisterListener(this);
            if ((bVar == null || bVar.m16329c()) && !z10) {
                return this.f14976n;
            }
            this.f14976n.reset();
            return this.f14979q;
        }

        /* JADX INFO: renamed from: p */
        public void m16324p(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f14974l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f14975m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f14976n);
            this.f14976n.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f14978p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f14978p);
                this.f14978p.m16328b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m16325q().dataToString(m16216f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m16217g());
        }

        /* JADX INFO: renamed from: q */
        AbstractC3770c m16325q() {
            return this.f14976n;
        }

        /* JADX INFO: renamed from: r */
        void m16326r() {
            InterfaceC3752m interfaceC3752m = this.f14977o;
            b bVar = this.f14978p;
            if (interfaceC3752m == null || bVar == null) {
                return;
            }
            super.mo16223m(bVar);
            m16218h(interfaceC3752m, bVar);
        }

        /* JADX INFO: renamed from: s */
        AbstractC3770c m16327s(InterfaceC3752m interfaceC3752m, AbstractC3766a.a aVar) {
            b bVar = new b(this.f14976n, aVar);
            m16218h(interfaceC3752m, bVar);
            InterfaceC3759t interfaceC3759t = this.f14978p;
            if (interfaceC3759t != null) {
                mo16223m(interfaceC3759t);
            }
            this.f14977o = interfaceC3752m;
            this.f14978p = bVar;
            return this.f14976n;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f14974l);
            sb2.append(" : ");
            Class<?> cls = this.f14976n.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements InterfaceC3759t {

        /* JADX INFO: renamed from: a */
        private final AbstractC3770c f14980a;

        /* JADX INFO: renamed from: b */
        private final AbstractC3766a.a f14981b;

        /* JADX INFO: renamed from: c */
        private boolean f14982c = false;

        b(AbstractC3770c abstractC3770c, AbstractC3766a.a aVar) {
            this.f14980a = abstractC3770c;
            this.f14981b = aVar;
        }

        @Override // androidx.lifecycle.InterfaceC3759t
        /* JADX INFO: renamed from: a */
        public void mo13913a(Object obj) {
            if (C3767b.f14971c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f14980a + ": " + this.f14980a.dataToString(obj));
            }
            this.f14982c = true;
            this.f14981b.onLoadFinished(this.f14980a, obj);
        }

        /* JADX INFO: renamed from: b */
        public void m16328b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f14982c);
        }

        /* JADX INFO: renamed from: c */
        boolean m16329c() {
            return this.f14982c;
        }

        /* JADX INFO: renamed from: d */
        void m16330d() {
            if (this.f14982c) {
                if (C3767b.f14971c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f14980a);
                }
                this.f14981b.onLoaderReset(this.f14980a);
            }
        }

        public String toString() {
            return this.f14981b.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c extends AbstractC3724F {

        /* JADX INFO: renamed from: f */
        private static final C3725G.b f14983f = new a();

        /* JADX INFO: renamed from: d */
        private C3504r f14984d = new C3504r();

        /* JADX INFO: renamed from: e */
        private boolean f14985e = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements C3725G.b {
            a() {
            }

            @Override // androidx.lifecycle.C3725G.b
            /* JADX INFO: renamed from: a */
            public AbstractC3724F mo16166a(Class cls) {
                return new c();
            }
        }

        c() {
        }

        /* JADX INFO: renamed from: h */
        static c m16331h(C3727I c3727i) {
            return (c) new C3725G(c3727i, f14983f).m16189a(c.class);
        }

        @Override // androidx.lifecycle.AbstractC3724F
        /* JADX INFO: renamed from: d */
        protected void mo16154d() {
            super.mo16154d();
            int iM14211m = this.f14984d.m14211m();
            for (int i10 = 0; i10 < iM14211m; i10++) {
                ((a) this.f14984d.m14212n(i10)).m16323o(true);
            }
            this.f14984d.m14202b();
        }

        /* JADX INFO: renamed from: f */
        public void m16332f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f14984d.m14211m() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f14984d.m14211m(); i10++) {
                    a aVar = (a) this.f14984d.m14212n(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f14984d.m14208j(i10));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.m16324p(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* JADX INFO: renamed from: g */
        void m16333g() {
            this.f14985e = false;
        }

        /* JADX INFO: renamed from: i */
        a m16334i(int i10) {
            return (a) this.f14984d.m14205e(i10);
        }

        /* JADX INFO: renamed from: j */
        boolean m16335j() {
            return this.f14985e;
        }

        /* JADX INFO: renamed from: k */
        void m16336k() {
            int iM14211m = this.f14984d.m14211m();
            for (int i10 = 0; i10 < iM14211m; i10++) {
                ((a) this.f14984d.m14212n(i10)).m16326r();
            }
        }

        /* JADX INFO: renamed from: l */
        void m16337l(int i10, a aVar) {
            this.f14984d.m14209k(i10, aVar);
        }

        /* JADX INFO: renamed from: m */
        void m16338m() {
            this.f14985e = true;
        }
    }

    C3767b(InterfaceC3752m interfaceC3752m, C3727I c3727i) {
        this.f14972a = interfaceC3752m;
        this.f14973b = c.m16331h(c3727i);
    }

    /* JADX INFO: renamed from: e */
    private AbstractC3770c m16321e(int i10, Bundle bundle, AbstractC3766a.a aVar, AbstractC3770c abstractC3770c) {
        try {
            this.f14973b.m16338m();
            AbstractC3770c abstractC3770cOnCreateLoader = aVar.onCreateLoader(i10, bundle);
            if (abstractC3770cOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (abstractC3770cOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(abstractC3770cOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + abstractC3770cOnCreateLoader);
            }
            a aVar2 = new a(i10, bundle, abstractC3770cOnCreateLoader, abstractC3770c);
            if (f14971c) {
                Log.v("LoaderManager", "  Created new loader " + aVar2);
            }
            this.f14973b.m16337l(i10, aVar2);
            this.f14973b.m16333g();
            return aVar2.m16327s(this.f14972a, aVar);
        } catch (Throwable th) {
            this.f14973b.m16333g();
            throw th;
        }
    }

    @Override // androidx.loader.app.AbstractC3766a
    /* JADX INFO: renamed from: a */
    public void mo16318a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f14973b.m16332f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.AbstractC3766a
    /* JADX INFO: renamed from: c */
    public AbstractC3770c mo16319c(int i10, Bundle bundle, AbstractC3766a.a aVar) {
        if (this.f14973b.m16335j()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a aVarM16334i = this.f14973b.m16334i(i10);
        if (f14971c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarM16334i == null) {
            return m16321e(i10, bundle, aVar, null);
        }
        if (f14971c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarM16334i);
        }
        return aVarM16334i.m16327s(this.f14972a, aVar);
    }

    @Override // androidx.loader.app.AbstractC3766a
    /* JADX INFO: renamed from: d */
    public void mo16320d() {
        this.f14973b.m16336k();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f14972a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
