package expo.modules.splashscreen;

import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6751i;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000b\u0010\fR(\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m34231d2 = {"Lexpo/modules/splashscreen/SplashScreenOptions;", "Lk7/e;", "Lh8/l;", "<init>", "()V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "", "duration", "J", "getDuration", "()J", "getDuration$annotations", "", "fade", "Z", "getFade", "()Z", "setFade", "(Z)V", "getFade$annotations", "a", "expo-splash-screen_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class SplashScreenOptions implements InterfaceC7910e, InterfaceC6754l {
    public long duration = 400;
    public boolean fade = true;

    /* JADX INFO: renamed from: expo.modules.splashscreen.SplashScreenOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6326a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6326a f24015a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f24016b;

        static {
            C6326a c6326a = new C6326a();
            f24015a = c6326a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            f24016b = new C6753k(SplashScreenOptions.class, c6750hArr, new C6755m[]{new C6755m("duration", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26765d, 0, c6326a, false, true, false), new C6755m("fade", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 1, c6326a, true, true, false)}, C6751i.f26739c, null);
        }

        private C6326a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.splashscreen.SplashScreenOptions");
                return Long.valueOf(((SplashScreenOptions) obj).getDuration());
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.splashscreen.SplashScreenOptions");
            return Boolean.valueOf(((SplashScreenOptions) obj).getFade());
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.splashscreen.SplashScreenOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Long");
                ((SplashScreenOptions) obj).duration = ((Long) obj2).longValue();
                return;
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.splashscreen.SplashScreenOptions");
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            ((SplashScreenOptions) obj).setFade(((Boolean) obj2).booleanValue());
        }
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getFade() {
        return this.fade;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6326a.f24016b;
    }

    public final void setFade(boolean z10) {
        this.fade = z10;
    }

    @InterfaceC7906a
    public static /* synthetic */ void getDuration$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getFade$annotations() {
    }
}
