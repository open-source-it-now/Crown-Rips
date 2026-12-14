package io.sentry.android.replay;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import io.sentry.InterfaceC7411e0;
import io.sentry.util.C7678a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p585v8.AbstractC9251a;

/* JADX INFO: renamed from: io.sentry.android.replay.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7297p implements Closeable {

    /* JADX INFO: renamed from: e */
    public static final a f28745e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final int f28746f = 8;

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f28747a;

    /* JADX INFO: renamed from: b */
    private final C7678a f28748b;

    /* JADX INFO: renamed from: c */
    private final CopyOnWriteArrayList f28749c;

    /* JADX INFO: renamed from: d */
    private final ArrayList f28750d;

    /* JADX INFO: renamed from: io.sentry.android.replay.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: io.sentry.android.replay.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9619a extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C7297p f28751a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9619a(C7297p c7297p) {
                super(1);
                this.f28751a = c7297p;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ArrayList invoke(ArrayList mViews) throws Exception {
                Intrinsics.checkNotNullParameter(mViews, "mViews");
                InterfaceC7411e0 interfaceC7411e0M33360a = this.f28751a.f28748b.m33360a();
                try {
                    ArrayList arrayList = this.f28751a.f28750d;
                    arrayList.addAll(mViews);
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    return arrayList;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                        throw th2;
                    }
                }
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m31692c(C7297p c7297p) {
            if (c7297p.f28747a.get()) {
                return;
            }
            C7337v.f28857a.m31818e(new C9619a(c7297p));
        }

        /* JADX INFO: renamed from: b */
        public final C7297p m31693b() {
            final C7297p c7297p = new C7297p(null);
            new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: io.sentry.android.replay.o
                @Override // java.lang.Runnable
                public final void run() {
                    C7297p.a.m31692c(c7297p);
                }
            });
            return c7297p;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends ArrayList {
        b() {
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(View element) {
            Intrinsics.checkNotNullParameter(element, "element");
            Iterator it = C7297p.this.m31690i().iterator();
            while (it.hasNext()) {
                ((InterfaceC7283e) it.next()).mo31649h(element, true);
            }
            return super.add(element);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            for (InterfaceC7283e interfaceC7283e : C7297p.this.m31690i()) {
                Iterator it = elements.iterator();
                while (it.hasNext()) {
                    interfaceC7283e.mo31649h((View) it.next(), true);
                }
            }
            return super.addAll(elements);
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ boolean m31696b(View view) {
            return super.contains(view);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof View) {
                return m31696b((View) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ int m31697d() {
            return super.size();
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ int m31698e(View view) {
            return super.indexOf(view);
        }

        /* JADX INFO: renamed from: f */
        public /* bridge */ int m31699f(View view) {
            return super.lastIndexOf(view);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof View) {
                return m31698e((View) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public final /* bridge */ View remove(int i10) {
            return m31702m(i10);
        }

        /* JADX INFO: renamed from: l */
        public /* bridge */ boolean m31701l(View view) {
            return super.remove(view);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof View) {
                return m31699f((View) obj);
            }
            return -1;
        }

        /* JADX INFO: renamed from: m */
        public View m31702m(int i10) {
            Object objRemove = super.remove(i10);
            Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
            View view = (View) objRemove;
            Iterator it = C7297p.this.m31690i().iterator();
            while (it.hasNext()) {
                ((InterfaceC7283e) it.next()).mo31649h(view, false);
            }
            return view;
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return m31697d();
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof View) {
                return m31701l((View) obj);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends CopyOnWriteArrayList {
        c() {
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(InterfaceC7283e interfaceC7283e) throws Exception {
            InterfaceC7411e0 interfaceC7411e0M33360a = C7297p.this.f28748b.m33360a();
            try {
                for (View view : C7297p.this.f28750d) {
                    if (interfaceC7283e != null) {
                        interfaceC7283e.mo31649h(view, true);
                    }
                }
                Unit unit = Unit.f30640a;
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                return super.add(interfaceC7283e);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ boolean m31704b(InterfaceC7283e interfaceC7283e) {
            return super.contains(interfaceC7283e);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof InterfaceC7283e) {
                return m31704b((InterfaceC7283e) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public /* bridge */ int m31705d() {
            return super.size();
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ int m31706e(InterfaceC7283e interfaceC7283e) {
            return super.indexOf(interfaceC7283e);
        }

        /* JADX INFO: renamed from: f */
        public /* bridge */ int m31707f(InterfaceC7283e interfaceC7283e) {
            return super.lastIndexOf(interfaceC7283e);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj == null ? true : obj instanceof InterfaceC7283e) {
                return m31706e((InterfaceC7283e) obj);
            }
            return -1;
        }

        /* JADX INFO: renamed from: k */
        public /* bridge */ boolean m31708k(InterfaceC7283e interfaceC7283e) {
            return super.remove(interfaceC7283e);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj == null ? true : obj instanceof InterfaceC7283e) {
                return m31707f((InterfaceC7283e) obj);
            }
            return -1;
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null ? true : obj instanceof InterfaceC7283e) {
                return m31708k((InterfaceC7283e) obj);
            }
            return false;
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return m31705d();
        }
    }

    public /* synthetic */ C7297p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f28747a.set(true);
        this.f28749c.clear();
    }

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList m31690i() {
        return this.f28749c;
    }

    private C7297p() {
        this.f28747a = new AtomicBoolean(false);
        this.f28748b = new C7678a();
        this.f28749c = new c();
        this.f28750d = new b();
    }
}
