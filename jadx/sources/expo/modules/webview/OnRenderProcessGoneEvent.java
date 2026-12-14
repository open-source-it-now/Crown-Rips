package expo.modules.webview;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6752j;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p409h8.InterfaceC6758p;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u000eR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u0012\u0004\b!\u0010\u001f\u001a\u0004\b \u0010\u000eR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u0012\u0004\b$\u0010\u001f\u001a\u0004\b#\u0010\u0011¨\u0006&"}, m34231d2 = {"Lexpo/modules/webview/OnRenderProcessGoneEvent;", "Lk7/e;", "Lh8/l;", "", ImagesContract.URL, "title", "", "didCrash", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lexpo/modules/webview/OnRenderProcessGoneEvent;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getUrl$annotations", "()V", "getTitle", "getTitle$annotations", "Z", "getDidCrash", "getDidCrash$annotations", "a", "expo-dom-webview_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final /* data */ class OnRenderProcessGoneEvent implements InterfaceC7910e, InterfaceC6754l {
    public boolean didCrash;
    public String title;
    public String url;

    /* JADX INFO: renamed from: expo.modules.webview.OnRenderProcessGoneEvent$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6388a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6388a f24249a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f24250b;

        static {
            C6388a c6388a = new C6388a();
            f24249a = c6388a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26773l;
            f24250b = new C6753k(OnRenderProcessGoneEvent.class, c6750hArr, new C6755m[]{new C6755m(ImagesContract.URL, enumC6764v, c6750hArr2, aVar, 0, c6388a, false, true, false), new C6755m("title", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, aVar, 1, c6388a, false, true, false), new C6755m("didCrash", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26775n, 2, c6388a, false, true, false)}, new C6752j[]{new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("component3", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
        }

        private C6388a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.webview.OnRenderProcessGoneEvent");
                return ((OnRenderProcessGoneEvent) obj).getUrl();
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.webview.OnRenderProcessGoneEvent");
                return ((OnRenderProcessGoneEvent) obj).getTitle();
            }
            if (i10 != 2) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.webview.OnRenderProcessGoneEvent");
            return Boolean.valueOf(((OnRenderProcessGoneEvent) obj).getDidCrash());
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.webview.OnRenderProcessGoneEvent");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                ((OnRenderProcessGoneEvent) obj).url = (String) obj2;
                return;
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.webview.OnRenderProcessGoneEvent");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                ((OnRenderProcessGoneEvent) obj).title = (String) obj2;
                return;
            }
            if (i10 != 2) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.webview.OnRenderProcessGoneEvent");
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            ((OnRenderProcessGoneEvent) obj).didCrash = ((Boolean) obj2).booleanValue();
        }
    }

    public OnRenderProcessGoneEvent(String url, String title, boolean z10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        this.url = url;
        this.title = title;
        this.didCrash = z10;
    }

    public static /* synthetic */ OnRenderProcessGoneEvent copy$default(OnRenderProcessGoneEvent onRenderProcessGoneEvent, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = onRenderProcessGoneEvent.url;
        }
        if ((i10 & 2) != 0) {
            str2 = onRenderProcessGoneEvent.title;
        }
        if ((i10 & 4) != 0) {
            z10 = onRenderProcessGoneEvent.didCrash;
        }
        return onRenderProcessGoneEvent.copy(str, str2, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDidCrash() {
        return this.didCrash;
    }

    public final OnRenderProcessGoneEvent copy(String url, String title, boolean didCrash) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        return new OnRenderProcessGoneEvent(url, title, didCrash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnRenderProcessGoneEvent)) {
            return false;
        }
        OnRenderProcessGoneEvent onRenderProcessGoneEvent = (OnRenderProcessGoneEvent) other;
        return Intrinsics.m34617b(this.url, onRenderProcessGoneEvent.url) && Intrinsics.m34617b(this.title, onRenderProcessGoneEvent.title) && this.didCrash == onRenderProcessGoneEvent.didCrash;
    }

    public final boolean getDidCrash() {
        return this.didCrash;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6388a.f24250b;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.didCrash);
    }

    public String toString() {
        return "OnRenderProcessGoneEvent(url=" + this.url + ", title=" + this.title + ", didCrash=" + this.didCrash + ")";
    }

    @InterfaceC7906a
    public static /* synthetic */ void getDidCrash$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getTitle$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getUrl$annotations() {
    }
}
