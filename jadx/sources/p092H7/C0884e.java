package p092H7;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.react.bridge.BaseJavaModule;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.InterfaceC2691s;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p509p5.AbstractC8597b;
import p509p5.AbstractC8599d;
import p509p5.InterfaceC8598c;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: H7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34231d2 = {"LH7/e;", "Lh7/c;", "<init>", "()V", "LV6/s;", BaseJavaModule.METHOD_TYPE_PROMISE, "", "s", "(LV6/s;)V", "", "r", "()Z", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "q", "()Landroid/content/Context;", "context", "expo-store-review_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C0884e extends AbstractC6740c {

    /* JADX INFO: renamed from: H7.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function1 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(C0884e.this.m3385r());
        }
    }

    /* JADX INFO: renamed from: H7.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function2 {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m3390a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C0884e.this.m3386s(promise);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m3390a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: H7.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f2841a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC2691s.class);
        }
    }

    /* JADX INFO: renamed from: H7.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C0884e.this.m3386s((InterfaceC2691s) objArr[0]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: q */
    private final Context m3384q() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final boolean m3385r() {
        try {
            m3384q().getPackageManager().getPackageInfo("com.android.vending", 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m3386s(final InterfaceC2691s promise) {
        final InterfaceC8598c interfaceC8598cM37143a = AbstractC8599d.m37143a(m3384q());
        Intrinsics.checkNotNullExpressionValue(interfaceC8598cM37143a, "create(...)");
        Task taskMo37142b = interfaceC8598cM37143a.mo37142b();
        Intrinsics.checkNotNullExpressionValue(taskMo37142b, "requestReviewFlow(...)");
        taskMo37142b.addOnCompleteListener(new OnCompleteListener() { // from class: H7.c
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                C0884e.m3387t(promise, interfaceC8598cM37143a, this, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m3387t(final InterfaceC2691s interfaceC2691s, InterfaceC8598c interfaceC8598c, C0884e c0884e, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful()) {
            interfaceC2691s.mo10391g(new C0881b());
            Unit unit = Unit.f30640a;
            return;
        }
        AbstractC8597b abstractC8597b = (AbstractC8597b) task.getResult();
        if (abstractC8597b != null) {
            Task taskMo37141a = interfaceC8598c.mo37141a(c0884e.mo29572a().m10348D(), abstractC8597b);
            Intrinsics.checkNotNullExpressionValue(taskMo37141a, "launchReviewFlow(...)");
            if (taskMo37141a.addOnCompleteListener(new OnCompleteListener() { // from class: H7.d
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    C0884e.m3388u(interfaceC2691s, task2);
                }
            }) != null) {
                return;
            }
        }
        interfaceC2691s.mo10391g(new C0880a());
        Unit unit2 = Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m3388u(InterfaceC2691s interfaceC2691s, Task result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccessful()) {
            interfaceC2691s.resolve((Object) null);
        } else {
            interfaceC2691s.mo10391g(new C0880a());
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC6175g c6182n;
        AbstractC6175g c6182n2;
        AbstractC6175g c6174f;
        Object objM35233b;
        Class cls = Integer.TYPE;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoStoreReview");
            C8770b[] c8770bArr = new C8770b[0];
            a aVar = new a();
            boolean zM34617b = Intrinsics.m34617b(Boolean.class, cls);
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            if (zM34617b) {
                c6182n = new C6180l("isAvailableAsync", c8770bArr, aVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls4)) {
                c6182n = new C6176h("isAvailableAsync", c8770bArr, aVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls3)) {
                c6182n = new C6177i("isAvailableAsync", c8770bArr, aVar);
            } else if (Intrinsics.m34617b(Boolean.class, cls2)) {
                c6182n = new C6178j("isAvailableAsync", c8770bArr, aVar);
            } else {
                c6182n = Intrinsics.m34617b(Boolean.class, String.class) ? new C6182n("isAvailableAsync", c8770bArr, aVar) : new C6187s("isAvailableAsync", c8770bArr, aVar);
            }
            c6741d.m29950k().put("isAvailableAsync", c6182n);
            if (Intrinsics.m34617b(InterfaceC2691s.class, InterfaceC2691s.class)) {
                c6174f = new C6174f("requestReview", new C8770b[0], new b());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC2691s.class), Boolean.FALSE));
                if (c8770b == null) {
                    Object obj = null;
                    try {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC2691s.class, false, null)), c.f2841a));
                    } catch (Throwable th) {
                        C8208m.a aVar3 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (!C8208m.m35237f(objM35233b)) {
                        obj = objM35233b;
                    }
                    C8884d c8884dM38013c = (C8884d) obj;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC2691s.class));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr2 = {c8770b};
                d dVar = new d();
                if (Intrinsics.m34617b(Unit.class, cls)) {
                    c6182n2 = new C6180l("requestReview", c8770bArr2, dVar);
                } else if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n2 = new C6176h("requestReview", c8770bArr2, dVar);
                } else if (Intrinsics.m34617b(Unit.class, cls3)) {
                    c6182n2 = new C6177i("requestReview", c8770bArr2, dVar);
                } else if (Intrinsics.m34617b(Unit.class, cls2)) {
                    c6182n2 = new C6178j("requestReview", c8770bArr2, dVar);
                } else {
                    c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("requestReview", c8770bArr2, dVar) : new C6187s("requestReview", c8770bArr2, dVar);
                }
                c6174f = c6182n2;
            }
            c6741d.m29950k().put("requestReview", c6174f);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th2) {
            AbstractC9476a.m40300d();
            throw th2;
        }
    }
}
