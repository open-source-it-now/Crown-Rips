package p506p2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;
import p111J2.AbstractC1032d;
import p146M1.AbstractC1460a;
import p442k2.InterfaceC7838d;
import p456l2.InterfaceC8159c;
import p491o2.C8398b;
import p491o2.C8399c;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: p2.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8583g implements InterfaceC8586j {

    /* JADX INFO: renamed from: n */
    public static final b f32390n = new b(null);

    /* JADX INFO: renamed from: a */
    private final AbstractC1032d f32391a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8159c f32392b;

    /* JADX INFO: renamed from: c */
    private final C8399c f32393c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7838d f32394d;

    /* JADX INFO: renamed from: e */
    private final int f32395e;

    /* JADX INFO: renamed from: f */
    private final int f32396f;

    /* JADX INFO: renamed from: g */
    private final ConcurrentHashMap f32397g;

    /* JADX INFO: renamed from: h */
    private volatile int f32398h;

    /* JADX INFO: renamed from: i */
    private volatile boolean f32399i;

    /* JADX INFO: renamed from: j */
    private final C8584h f32400j;

    /* JADX INFO: renamed from: k */
    private int f32401k;

    /* JADX INFO: renamed from: l */
    private Map f32402l;

    /* JADX INFO: renamed from: m */
    private Set f32403m;

    /* JADX INFO: renamed from: p2.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final AbstractC1460a f32404a;

        /* JADX INFO: renamed from: b */
        private boolean f32405b;

        public a(AbstractC1460a bitmapRef) {
            Intrinsics.checkNotNullParameter(bitmapRef, "bitmapRef");
            this.f32404a = bitmapRef;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1460a m37115a() {
            return this.f32404a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m37116b() {
            return !this.f32405b && this.f32404a.mo5394U();
        }

        /* JADX INFO: renamed from: c */
        public final void m37117c() {
            AbstractC1460a.m5390v(this.f32404a);
        }

        /* JADX INFO: renamed from: d */
        public final void m37118d(boolean z10) {
            this.f32405b = z10;
        }
    }

    /* JADX INFO: renamed from: p2.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public C8583g(AbstractC1032d platformBitmapFactory, InterfaceC8159c bitmapFrameRenderer, C8399c fpsCompressor, InterfaceC7838d animationInformation, int i10) {
        Intrinsics.checkNotNullParameter(platformBitmapFactory, "platformBitmapFactory");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        Intrinsics.checkNotNullParameter(fpsCompressor, "fpsCompressor");
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        this.f32391a = platformBitmapFactory;
        this.f32392b = bitmapFrameRenderer;
        this.f32393c = fpsCompressor;
        this.f32394d = animationInformation;
        this.f32395e = i10;
        int iC = AbstractC8056f.m34708c((m37106j(m37114k()) * i10) / 1000, 1);
        this.f32396f = iC;
        this.f32397g = new ConcurrentHashMap();
        this.f32400j = new C8584h(m37114k().mo34034a());
        this.f32401k = -1;
        this.f32402l = AbstractC7944L.m34333i();
        this.f32403m = AbstractC7953V.m34364e();
        mo37113c(m37106j(m37114k()));
        this.f32398h = (int) (iC * 0.5f);
    }

    /* JADX INFO: renamed from: e */
    private final void m37101e(AbstractC1460a abstractC1460a) {
        if (abstractC1460a.mo5394U()) {
            new Canvas((Bitmap) abstractC1460a.m5392B()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
    }

    /* JADX INFO: renamed from: f */
    private final boolean m37102f(int i10, int i11, int i12, int i13) throws IOException {
        int iIntValue;
        AbstractC1460a abstractC1460aM37115a;
        List listM37122d = this.f32400j.m37122d(i10, this.f32396f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM37122d) {
            if (this.f32403m.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList.add(obj);
            }
        }
        Set setY0 = CollectionsKt.m34272Y0(arrayList);
        Set setKeySet = this.f32397g.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayDeque arrayDeque = new ArrayDeque(AbstractC7953V.m34370k(setKeySet, setY0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (this.f32397g.get(Integer.valueOf(iIntValue2)) == null) {
                int i14 = this.f32401k;
                if (i14 != -1 && !setY0.contains(Integer.valueOf(i14))) {
                    return false;
                }
                Integer num = (Integer) arrayDeque.pollFirst();
                int iIntValue3 = num != null ? num.intValue() : -1;
                a aVar = (a) this.f32397g.get(Integer.valueOf(iIntValue3));
                AbstractC1460a abstractC1460aMo5396j = (aVar == null || (abstractC1460aM37115a = aVar.m37115a()) == null) ? null : abstractC1460aM37115a.mo5396j();
                if (abstractC1460aMo5396j == null) {
                    AbstractC1460a abstractC1460aM3998a = this.f32391a.m3998a(i11, i12);
                    Intrinsics.checkNotNullExpressionValue(abstractC1460aM3998a, "createBitmap(...)");
                    aVar = new a(abstractC1460aM3998a);
                    abstractC1460aMo5396j = aVar.m37115a().clone();
                }
                aVar.m37118d(true);
                try {
                    m37109n(abstractC1460aMo5396j, iIntValue2, i11, i12);
                    Unit unit = Unit.f30640a;
                    AbstractC9148c.m39313a(abstractC1460aMo5396j, null);
                    this.f32397g.remove(Integer.valueOf(iIntValue3));
                    aVar.m37118d(false);
                    this.f32397g.put(Integer.valueOf(iIntValue2), aVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(abstractC1460aMo5396j, th);
                        throw th2;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            iIntValue = (int) (this.f32396f * 0.5f);
        } else {
            int size = arrayList.size();
            iIntValue = ((Number) arrayList.get(AbstractC8056f.m34716k((int) (size * 0.5f), 0, size - 1))).intValue();
        }
        this.f32398h = iIntValue;
        return true;
    }

    /* JADX INFO: renamed from: g */
    static /* synthetic */ boolean m37103g(C8583g c8583g, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return c8583g.m37102f(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: h */
    private final C8577a m37104h(int i10) {
        C8577a c8577a;
        Iterator it = new IntRange(0, this.f32400j.m37120b()).iterator();
        do {
            c8577a = null;
            if (!it.hasNext()) {
                break;
            }
            int iM37119a = this.f32400j.m37119a(i10 - ((AbstractC7941I) it).nextInt());
            a aVar = (a) this.f32397g.get(Integer.valueOf(iM37119a));
            if (aVar != null) {
                if (!aVar.m37116b()) {
                    aVar = null;
                }
                if (aVar != null) {
                    c8577a = new C8577a(iM37119a, aVar.m37115a());
                }
            }
        } while (c8577a == null);
        return c8577a;
    }

    /* JADX INFO: renamed from: i */
    private final C8588l m37105i(int i10) {
        C8577a c8577aM37104h = m37104h(i10);
        if (c8577aM37104h == null) {
            return new C8588l(null, C8588l.a.MISSING);
        }
        AbstractC1460a abstractC1460aClone = c8577aM37104h.m37087c().clone();
        Intrinsics.checkNotNullExpressionValue(abstractC1460aClone, "clone(...)");
        this.f32401k = c8577aM37104h.m37088g();
        return new C8588l(abstractC1460aClone, C8588l.a.NEAREST);
    }

    /* JADX INFO: renamed from: j */
    private final int m37106j(InterfaceC7838d interfaceC7838d) {
        return (int) AbstractC8056f.m34709d(TimeUnit.SECONDS.toMillis(1L) / ((long) (interfaceC7838d.mo34037i() / interfaceC7838d.mo34034a())), 1L);
    }

    /* JADX INFO: renamed from: l */
    private final void m37107l(final int i10, final int i11) {
        if (this.f32399i) {
            return;
        }
        this.f32399i = true;
        C8398b.f31817a.m36273b(new Runnable() { // from class: p2.f
            @Override // java.lang.Runnable
            public final void run() {
                C8583g.m37108m(this.f32387a, i10, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m37108m(C8583g this$0, int i10, int i11) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        while (true) {
            C8583g c8583g = this$0;
            int i12 = i10;
            int i13 = i11;
            if (m37103g(c8583g, AbstractC8056f.m34708c(this$0.f32401k, 0), i12, i13, 0, 8, null)) {
                c8583g.f32399i = false;
                return;
            } else {
                this$0 = c8583g;
                i10 = i12;
                i11 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m37109n(AbstractC1460a abstractC1460a, int i10, int i11, int i12) throws IOException {
        AbstractC1460a abstractC1460aM37087c;
        AbstractC1460a abstractC1460aMo5396j;
        C8577a c8577aM37104h = m37104h(i10);
        if (c8577aM37104h != null && (abstractC1460aM37087c = c8577aM37104h.m37087c()) != null && (abstractC1460aMo5396j = abstractC1460aM37087c.mo5396j()) != null) {
            try {
                int iM37088g = c8577aM37104h.m37088g();
                if (iM37088g < i10) {
                    Object objM5392B = abstractC1460aMo5396j.m5392B();
                    Intrinsics.checkNotNullExpressionValue(objM5392B, "get(...)");
                    m37110o(abstractC1460a, (Bitmap) objM5392B);
                    Iterator it = new IntRange(iM37088g + 1, i10).iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((AbstractC7941I) it).nextInt();
                        InterfaceC8159c interfaceC8159c = this.f32392b;
                        Object objM5392B2 = abstractC1460a.m5392B();
                        Intrinsics.checkNotNullExpressionValue(objM5392B2, "get(...)");
                        interfaceC8159c.mo35165a(iNextInt, (Bitmap) objM5392B2);
                    }
                    AbstractC9148c.m39313a(abstractC1460aMo5396j, null);
                    return;
                }
                Unit unit = Unit.f30640a;
                AbstractC9148c.m39313a(abstractC1460aMo5396j, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(abstractC1460aMo5396j, th);
                    throw th2;
                }
            }
        }
        m37101e(abstractC1460a);
        Iterator it2 = new IntRange(0, i10).iterator();
        while (it2.hasNext()) {
            int iNextInt2 = ((AbstractC7941I) it2).nextInt();
            InterfaceC8159c interfaceC8159c2 = this.f32392b;
            Object objM5392B3 = abstractC1460a.m5392B();
            Intrinsics.checkNotNullExpressionValue(objM5392B3, "get(...)");
            interfaceC8159c2.mo35165a(iNextInt2, (Bitmap) objM5392B3);
        }
    }

    /* JADX INFO: renamed from: o */
    private final AbstractC1460a m37110o(AbstractC1460a abstractC1460a, Bitmap bitmap) {
        if (abstractC1460a.mo5394U() && !Intrinsics.m34617b(abstractC1460a.m5392B(), bitmap)) {
            Canvas canvas = new Canvas((Bitmap) abstractC1460a.m5392B());
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        return abstractC1460a;
    }

    @Override // p506p2.InterfaceC8586j
    /* JADX INFO: renamed from: a */
    public void mo37111a(int i10, int i11, Function0 onAnimationLoaded) {
        Intrinsics.checkNotNullParameter(onAnimationLoaded, "onAnimationLoaded");
        m37107l(i10, i11);
        onAnimationLoaded.invoke();
    }

    @Override // p506p2.InterfaceC8586j
    /* JADX INFO: renamed from: b */
    public C8588l mo37112b(int i10, int i11, int i12) {
        Integer num = (Integer) this.f32402l.get(Integer.valueOf(i10));
        if (num == null) {
            return m37105i(i10);
        }
        int iIntValue = num.intValue();
        this.f32401k = iIntValue;
        a aVar = (a) this.f32397g.get(num);
        if (aVar == null || !aVar.m37116b()) {
            aVar = null;
        }
        if (aVar == null) {
            m37107l(i11, i12);
            return m37105i(iIntValue);
        }
        if (this.f32400j.m37121c(this.f32398h, iIntValue, this.f32396f)) {
            m37107l(i11, i12);
        }
        return new C8588l(aVar.m37115a().clone(), C8588l.a.SUCCESS);
    }

    @Override // p506p2.InterfaceC8586j
    /* JADX INFO: renamed from: c */
    public void mo37113c(int i10) {
        Map mapM36274a = this.f32393c.m36274a(m37114k().mo34037i() * AbstractC8056f.m34708c(m37114k().mo34035b(), 1), m37114k().mo34034a(), AbstractC8056f.m34712g(i10, m37106j(m37114k())));
        this.f32402l = mapM36274a;
        this.f32403m = CollectionsKt.m34272Y0(mapM36274a.values());
    }

    @Override // p506p2.InterfaceC8586j
    public void clear() {
        Collection collectionValues = this.f32397g.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m37117c();
        }
        this.f32397g.clear();
        this.f32401k = -1;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC7838d m37114k() {
        return this.f32394d;
    }

    @Override // p506p2.InterfaceC8586j
    public void onStop() {
        InterfaceC8586j.a.m37123a(this);
    }
}
