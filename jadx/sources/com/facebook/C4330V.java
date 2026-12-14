package com.facebook;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4330V extends AbstractList {

    /* JADX INFO: renamed from: i */
    public static final b f17306i = new b(null);

    /* JADX INFO: renamed from: n */
    private static final AtomicInteger f17307n = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    private Handler f17308a;

    /* JADX INFO: renamed from: b */
    private int f17309b;

    /* JADX INFO: renamed from: c */
    private final String f17310c;

    /* JADX INFO: renamed from: d */
    private List f17311d;

    /* JADX INFO: renamed from: e */
    private List f17312e;

    /* JADX INFO: renamed from: f */
    private String f17313f;

    /* JADX INFO: renamed from: com.facebook.V$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo19156a(C4330V c4330v);
    }

    /* JADX INFO: renamed from: com.facebook.V$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public C4330V() {
        this.f17310c = String.valueOf(Integer.valueOf(f17307n.incrementAndGet()));
        this.f17312e = new ArrayList();
        this.f17311d = new ArrayList();
    }

    /* JADX INFO: renamed from: g */
    private final List m19132g() {
        return C4326Q.f17270n.m19104i(this);
    }

    /* JADX INFO: renamed from: k */
    private final AsyncTaskC4329U m19133k() {
        return C4326Q.f17270n.m19107l(this);
    }

    /* JADX INFO: renamed from: A */
    public C4326Q m19134A(int i10) {
        return (C4326Q) this.f17311d.remove(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C4326Q set(int i10, C4326Q element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return (C4326Q) this.f17311d.set(i10, element);
    }

    /* JADX INFO: renamed from: D */
    public final void m19136D(Handler handler) {
        this.f17308a = handler;
    }

    /* JADX INFO: renamed from: E */
    public final void m19137E(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Argument timeoutInMilliseconds must be >= 0.");
        }
        this.f17309b = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i10, C4326Q element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.f17311d.add(i10, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean add(C4326Q element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f17311d.add(element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f17311d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof C4326Q) {
            return m19141e((C4326Q) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m19140d(a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.f17312e.contains(callback)) {
            return;
        }
        this.f17312e.add(callback);
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ boolean m19141e(C4326Q c4326q) {
        return super.contains(c4326q);
    }

    /* JADX INFO: renamed from: f */
    public final List m19142f() {
        return m19132g();
    }

    /* JADX INFO: renamed from: i */
    public final AsyncTaskC4329U m19143i() {
        return m19133k();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof C4326Q) {
            return m19152w((C4326Q) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C4326Q get(int i10) {
        return (C4326Q) this.f17311d.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof C4326Q) {
            return m19153x((C4326Q) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final String m19145m() {
        return this.f17313f;
    }

    /* JADX INFO: renamed from: n */
    public final Handler m19146n() {
        return this.f17308a;
    }

    /* JADX INFO: renamed from: q */
    public final List m19147q() {
        return this.f17312e;
    }

    /* JADX INFO: renamed from: r */
    public final String m19148r() {
        return this.f17310c;
    }

    /* JADX INFO: renamed from: s */
    public final List m19149s() {
        return this.f17311d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m19150t();
    }

    /* JADX INFO: renamed from: t */
    public int m19150t() {
        return this.f17311d.size();
    }

    /* JADX INFO: renamed from: u */
    public final int m19151u() {
        return this.f17309b;
    }

    /* JADX INFO: renamed from: w */
    public /* bridge */ int m19152w(C4326Q c4326q) {
        return super.indexOf(c4326q);
    }

    /* JADX INFO: renamed from: x */
    public /* bridge */ int m19153x(C4326Q c4326q) {
        return super.lastIndexOf(c4326q);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ C4326Q remove(int i10) {
        return m19134A(i10);
    }

    /* JADX INFO: renamed from: z */
    public /* bridge */ boolean m19155z(C4326Q c4326q) {
        return super.remove(c4326q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof C4326Q) {
            return m19155z((C4326Q) obj);
        }
        return false;
    }

    public C4330V(Collection requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.f17310c = String.valueOf(Integer.valueOf(f17307n.incrementAndGet()));
        this.f17312e = new ArrayList();
        this.f17311d = new ArrayList(requests);
    }

    public C4330V(C4326Q... requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.f17310c = String.valueOf(Integer.valueOf(f17307n.incrementAndGet()));
        this.f17312e = new ArrayList();
        this.f17311d = new ArrayList(AbstractC7967j.m34408d(requests));
    }
}
