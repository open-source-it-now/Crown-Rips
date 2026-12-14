package p116J7;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AbstractC3328f;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
import p370e7.EnumC6181m;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: J7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m34231d2 = {"LJ7/b;", "Lh7/c;", "<init>", "()V", "", "color", "", "s", "(I)V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "p", "()Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "q", "()Landroid/content/SharedPreferences;", "prefs", "r", "()I", "systemBackgroundColor", "d", "a", "expo-system-ui_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C1096b extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: J7.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m4168a(int i10) {
            C8014J c8014j = C8014J.f30729a;
            String str = String.format("#%02x%02x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10))}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: J7.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function2 {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m4169a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Integer num = (Integer) promise;
            C1096b.this.m4165q().edit().putInt("expoRootBackgroundColor", num.intValue()).apply();
            C1096b.this.m4167s(num.intValue());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m4169a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: J7.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f3516a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(Integer.class);
        }
    }

    /* JADX INFO: renamed from: J7.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function1 {
        public d() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Integer num = (Integer) objArr[0];
            if (num != null) {
                C1096b.this.m4165q().edit().putInt("expoRootBackgroundColor", num.intValue()).apply();
            } else {
                C1096b.this.m4165q().edit().remove("expoRootBackgroundColor").apply();
            }
            C1096b c1096b = C1096b.this;
            c1096b.m4167s(num != null ? num.intValue() : c1096b.m4166r());
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: J7.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Drawable background = C1096b.this.mo29572a().m10348D().getWindow().getDecorView().getBackground();
            if (!(background instanceof ColorDrawable)) {
                return null;
            }
            Companion companion = C1096b.INSTANCE;
            Drawable drawableMutate = ((ColorDrawable) background).mutate();
            Intrinsics.m34620e(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            return companion.m4168a(((ColorDrawable) drawableMutate).getColor());
        }
    }

    /* JADX INFO: renamed from: p */
    private final Context m4164p() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final SharedPreferences m4165q() throws C6029j {
        SharedPreferences sharedPreferences = m4164p().getSharedPreferences("expo_ui_preferences", 0);
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        throw new C6029j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final int m4166r() {
        int iM12830o = AbstractC3328f.m12830o();
        if (iM12830o != -1) {
            return (iM12830o == 1 || iM12830o != 2) ? -1 : -16777216;
        }
        int i10 = m4164p().getResources().getConfiguration().uiMode & 48;
        return (i10 == 16 || i10 != 32) ? -1 : -16777216;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m4167s(int color) {
        Window window = mo29572a().m10348D().getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        int color2 = Color.parseColor(INSTANCE.m4168a(color));
        if (decorView != null) {
            decorView.setBackgroundColor(color2);
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoSystemUI");
            if (Intrinsics.m34617b(Integer.class, InterfaceC2691s.class)) {
                c6174f = new C6174f("setBackgroundColorAsync", new C8770b[0], new b());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Integer.class), Boolean.TRUE));
                if (c8770b == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26764c), c.f3516a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(Integer.class));
                    }
                    c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b};
                d dVar = new d();
                if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                    c6182n = new C6180l("setBackgroundColorAsync", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                    c6182n = new C6176h("setBackgroundColorAsync", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Double.TYPE)) {
                    c6182n = new C6177i("setBackgroundColorAsync", c8770bArr, dVar);
                } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                    c6182n = new C6178j("setBackgroundColorAsync", c8770bArr, dVar);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("setBackgroundColorAsync", c8770bArr, dVar) : new C6187s("setBackgroundColorAsync", c8770bArr, dVar);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("setBackgroundColorAsync", c6174f);
            c6174f.m26485n(EnumC6181m.MAIN);
            c6741d.m29950k().put("getBackgroundColorAsync", new C6187s("getBackgroundColorAsync", new C8770b[0], new e()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th2) {
            AbstractC9476a.m40300d();
            throw th2;
        }
    }
}
