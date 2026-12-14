package com.facebook.share.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.C4322M;
import com.facebook.C4335a;
import com.facebook.InterfaceC5078v;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.AbstractC6141k;
import p366e3.C6106B;
import p366e3.C6115K;
import p366e3.C6130a;
import p366e3.C6135e;
import p366e3.C6140j;
import p366e3.InterfaceC6138h;
import p415i1.C6797P;
import p532r4.C8865d;
import p532r4.C8867f;
import p532r4.C8869h;
import p532r4.C8871j;
import p532r4.C8874m;
import p532r4.C8876o;
import p532r4.EnumC8862a;
import p532r4.EnumC8870i;
import p532r4.EnumC8875n;
import p545s4.AbstractC8962e;
import p545s4.C8961d;
import p545s4.C8964g;
import p545s4.C8966i;
import p545s4.C8967j;
import p545s4.C8968k;
import p545s4.C8969l;
import p545s4.C8971n;

/* JADX INFO: renamed from: com.facebook.share.widget.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5041e extends AbstractC6141k {

    /* JADX INFO: renamed from: k */
    public static final b f20075k = new b(null);

    /* JADX INFO: renamed from: l */
    private static final String f20076l = C5041e.class.getSimpleName();

    /* JADX INFO: renamed from: m */
    private static final int f20077m = C6135e.c.Share.m26250b();

    /* JADX INFO: renamed from: h */
    private boolean f20078h;

    /* JADX INFO: renamed from: i */
    private boolean f20079i;

    /* JADX INFO: renamed from: j */
    private final List f20080j;

    /* JADX INFO: renamed from: com.facebook.share.widget.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends AbstractC6141k.b {

        /* JADX INFO: renamed from: c */
        private Object f20081c;

        /* JADX INFO: renamed from: com.facebook.share.widget.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9583a implements C6140j.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6130a f20083a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AbstractC8962e f20084b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ boolean f20085c;

            C9583a(C6130a c6130a, AbstractC8962e abstractC8962e, boolean z10) {
                this.f20083a = c6130a;
                this.f20084b = abstractC8962e;
                this.f20085c = z10;
            }

            @Override // p366e3.C6140j.a
            /* JADX INFO: renamed from: a */
            public Bundle mo22046a() {
                return C8865d.m37889a(this.f20083a.m26202c(), this.f20084b, this.f20085c);
            }

            @Override // p366e3.C6140j.a
            public Bundle getParameters() {
                return C8867f.m37893a(this.f20083a.m26202c(), this.f20084b, this.f20085c);
            }
        }

        public a() {
            super();
            this.f20081c = d.NATIVE;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: c */
        public Object mo22055c() {
            return this.f20081c;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(AbstractC8962e content, boolean z10) {
            Intrinsics.checkNotNullParameter(content, "content");
            return (content instanceof C8961d) && C5041e.f20075k.m22061d(content.getClass());
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(AbstractC8962e content) {
            Intrinsics.checkNotNullParameter(content, "content");
            C8869h.m37918n(content);
            C6130a c6130aMo22037e = C5041e.this.mo22037e();
            boolean zMo22040r = C5041e.this.mo22040r();
            InterfaceC6138h interfaceC6138hM22064g = C5041e.f20075k.m22064g(content.getClass());
            if (interfaceC6138hM22064g == null) {
                return null;
            }
            C6140j.m26269k(c6130aMo22037e, new C9583a(c6130aMo22037e, content, zMo22040r), interfaceC6138hM22064g);
            return c6130aMo22037e;
        }
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final boolean m22061d(Class cls) {
            InterfaceC6138h interfaceC6138hM22064g = m22064g(cls);
            return interfaceC6138hM22064g != null && C6140j.m26260b(interfaceC6138hM22064g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final boolean m22062e(AbstractC8962e abstractC8962e) {
            return m22063f(abstractC8962e.getClass());
        }

        /* JADX INFO: renamed from: f */
        private final boolean m22063f(Class cls) {
            if (C8964g.class.isAssignableFrom(cls)) {
                return true;
            }
            return C8968k.class.isAssignableFrom(cls) && C4335a.f17341r.m19208g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final InterfaceC6138h m22064g(Class cls) {
            if (C8964g.class.isAssignableFrom(cls)) {
                return EnumC8870i.SHARE_DIALOG;
            }
            if (C8968k.class.isAssignableFrom(cls)) {
                return EnumC8870i.PHOTOS;
            }
            if (C8971n.class.isAssignableFrom(cls)) {
                return EnumC8870i.VIDEO;
            }
            if (C8966i.class.isAssignableFrom(cls)) {
                return EnumC8870i.MULTIMEDIA;
            }
            if (C8961d.class.isAssignableFrom(cls)) {
                return EnumC8862a.SHARE_CAMERA_EFFECT;
            }
            if (C8969l.class.isAssignableFrom(cls)) {
                return EnumC8875n.SHARE_STORY_ASSET;
            }
            return null;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class c extends AbstractC6141k.b {

        /* JADX INFO: renamed from: c */
        private Object f20086c;

        public c() {
            super();
            this.f20086c = d.FEED;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: c */
        public Object mo22055c() {
            return this.f20086c;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(AbstractC8962e content, boolean z10) {
            Intrinsics.checkNotNullParameter(content, "content");
            return (content instanceof C8964g) || (content instanceof C8871j);
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(AbstractC8962e content) {
            Bundle bundleM37981e;
            Intrinsics.checkNotNullParameter(content, "content");
            C5041e c5041e = C5041e.this;
            c5041e.m22052s(c5041e.m26281f(), content, d.FEED);
            C6130a c6130aMo22037e = C5041e.this.mo22037e();
            if (content instanceof C8964g) {
                C8869h.m37920p(content);
                bundleM37981e = C8876o.m37982f((C8964g) content);
            } else {
                if (!(content instanceof C8871j)) {
                    return null;
                }
                bundleM37981e = C8876o.m37981e((C8871j) content);
            }
            C6140j.m26271m(c6130aMo22037e, "feed", bundleM37981e);
            return c6130aMo22037e;
        }
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        AUTOMATIC,
        NATIVE,
        WEB,
        FEED
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class e extends AbstractC6141k.b {

        /* JADX INFO: renamed from: c */
        private Object f20093c;

        /* JADX INFO: renamed from: com.facebook.share.widget.e$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements C6140j.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6130a f20095a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AbstractC8962e f20096b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ boolean f20097c;

            a(C6130a c6130a, AbstractC8962e abstractC8962e, boolean z10) {
                this.f20095a = c6130a;
                this.f20096b = abstractC8962e;
                this.f20097c = z10;
            }

            @Override // p366e3.C6140j.a
            /* JADX INFO: renamed from: a */
            public Bundle mo22046a() {
                return C8865d.m37889a(this.f20095a.m26202c(), this.f20096b, this.f20097c);
            }

            @Override // p366e3.C6140j.a
            public Bundle getParameters() {
                return C8867f.m37893a(this.f20095a.m26202c(), this.f20096b, this.f20097c);
            }
        }

        public e() {
            super();
            this.f20093c = d.NATIVE;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: c */
        public Object mo22055c() {
            return this.f20093c;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0041  */
        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(AbstractC8962e content, boolean z10) {
            boolean zM26260b;
            String strM38382h;
            Intrinsics.checkNotNullParameter(content, "content");
            if (!(content instanceof C8961d) && !(content instanceof C8969l)) {
                if (z10) {
                    zM26260b = true;
                } else {
                    zM26260b = content.m38360f() != null ? C6140j.m26260b(EnumC8870i.HASHTAG) : true;
                    if ((content instanceof C8964g) && (strM38382h = ((C8964g) content).m38382h()) != null && strM38382h.length() != 0) {
                        if (zM26260b && C6140j.m26260b(EnumC8870i.LINK_SHARE_QUOTES)) {
                            zM26260b = true;
                        } else {
                            zM26260b = false;
                        }
                    }
                }
                if (zM26260b && C5041e.f20075k.m22061d(content.getClass())) {
                    return true;
                }
            }
            return false;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(AbstractC8962e content) {
            Intrinsics.checkNotNullParameter(content, "content");
            C5041e c5041e = C5041e.this;
            c5041e.m22052s(c5041e.m26281f(), content, d.NATIVE);
            C8869h.m37918n(content);
            C6130a c6130aMo22037e = C5041e.this.mo22037e();
            boolean zMo22040r = C5041e.this.mo22040r();
            InterfaceC6138h interfaceC6138hM22064g = C5041e.f20075k.m22064g(content.getClass());
            if (interfaceC6138hM22064g == null) {
                return null;
            }
            C6140j.m26269k(c6130aMo22037e, new a(c6130aMo22037e, content, zMo22040r), interfaceC6138hM22064g);
            return c6130aMo22037e;
        }
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class f extends AbstractC6141k.b {

        /* JADX INFO: renamed from: c */
        private Object f20098c;

        /* JADX INFO: renamed from: com.facebook.share.widget.e$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements C6140j.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6130a f20100a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AbstractC8962e f20101b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ boolean f20102c;

            a(C6130a c6130a, AbstractC8962e abstractC8962e, boolean z10) {
                this.f20100a = c6130a;
                this.f20101b = abstractC8962e;
                this.f20102c = z10;
            }

            @Override // p366e3.C6140j.a
            /* JADX INFO: renamed from: a */
            public Bundle mo22046a() {
                return C8865d.m37889a(this.f20100a.m26202c(), this.f20101b, this.f20102c);
            }

            @Override // p366e3.C6140j.a
            public Bundle getParameters() {
                return C8867f.m37893a(this.f20100a.m26202c(), this.f20101b, this.f20102c);
            }
        }

        public f() {
            super();
            this.f20098c = d.NATIVE;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: c */
        public Object mo22055c() {
            return this.f20098c;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(AbstractC8962e content, boolean z10) {
            Intrinsics.checkNotNullParameter(content, "content");
            return (content instanceof C8969l) && C5041e.f20075k.m22061d(content.getClass());
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(AbstractC8962e content) {
            Intrinsics.checkNotNullParameter(content, "content");
            C8869h.m37919o(content);
            C6130a c6130aMo22037e = C5041e.this.mo22037e();
            boolean zMo22040r = C5041e.this.mo22040r();
            InterfaceC6138h interfaceC6138hM22064g = C5041e.f20075k.m22064g(content.getClass());
            if (interfaceC6138hM22064g == null) {
                return null;
            }
            C6140j.m26269k(c6130aMo22037e, new a(c6130aMo22037e, content, zMo22040r), interfaceC6138hM22064g);
            return c6130aMo22037e;
        }
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class g extends AbstractC6141k.b {

        /* JADX INFO: renamed from: c */
        private Object f20103c;

        public g() {
            super();
            this.f20103c = d.WEB;
        }

        /* JADX INFO: renamed from: e */
        private final C8968k m22072e(C8968k c8968k, UUID uuid) {
            C8968k.a aVarM38422r = new C8968k.a().m38422r(c8968k);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = c8968k.m38417h().size();
            for (int i10 = 0; i10 < size; i10++) {
                C8967j c8967jM38402d = (C8967j) c8968k.m38417h().get(i10);
                Bitmap bitmapM38398c = c8967jM38402d.m38398c();
                if (bitmapM38398c != null) {
                    C6115K.a aVarM25955d = C6115K.m25955d(uuid, bitmapM38398c);
                    c8967jM38402d = new C8967j.a().m38407i(c8967jM38402d).m38411m(Uri.parse(aVarM25955d.m25964b())).m38409k(null).m38402d();
                    arrayList2.add(aVarM25955d);
                }
                arrayList.add(c8967jM38402d);
            }
            aVarM38422r.m38423s(arrayList);
            C6115K.m25952a(arrayList2);
            return aVarM38422r.m38420p();
        }

        /* JADX INFO: renamed from: g */
        private final String m22073g(AbstractC8962e abstractC8962e) {
            if ((abstractC8962e instanceof C8964g) || (abstractC8962e instanceof C8968k)) {
                return FirebaseAnalytics.Event.SHARE;
            }
            return null;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: c */
        public Object mo22055c() {
            return this.f20103c;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(AbstractC8962e content, boolean z10) {
            Intrinsics.checkNotNullParameter(content, "content");
            return C5041e.f20075k.m22062e(content);
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(AbstractC8962e content) {
            Bundle bundleM37979c;
            Intrinsics.checkNotNullParameter(content, "content");
            C5041e c5041e = C5041e.this;
            c5041e.m22052s(c5041e.m26281f(), content, d.WEB);
            C6130a c6130aMo22037e = C5041e.this.mo22037e();
            C8869h.m37920p(content);
            if (content instanceof C8964g) {
                bundleM37979c = C8876o.m37978b((C8964g) content);
            } else {
                if (!(content instanceof C8968k)) {
                    return null;
                }
                bundleM37979c = C8876o.m37979c(m22072e((C8968k) content, c6130aMo22037e.m26202c()));
            }
            C6140j.m26271m(c6130aMo22037e, m22073g(content), bundleM37979c);
            return c6130aMo22037e;
        }
    }

    /* JADX INFO: renamed from: com.facebook.share.widget.e$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20105a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.AUTOMATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.WEB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20105a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5041e(Activity activity) {
        this(activity, f20077m);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m22052s(Context context, AbstractC8962e abstractC8962e, d dVar) {
        String str;
        if (this.f20079i) {
            dVar = d.AUTOMATIC;
        }
        int i10 = h.f20105a[dVar.ordinal()];
        String str2 = "unknown";
        if (i10 == 1) {
            str = "automatic";
        } else if (i10 != 2) {
            str = i10 != 3 ? "unknown" : "native";
        } else {
            str = "web";
        }
        InterfaceC6138h interfaceC6138hM22064g = f20075k.m22064g(abstractC8962e.getClass());
        if (interfaceC6138hM22064g == EnumC8870i.SHARE_DIALOG) {
            str2 = "status";
        } else if (interfaceC6138hM22064g == EnumC8870i.PHOTOS) {
            str2 = "photo";
        } else if (interfaceC6138hM22064g == EnumC8870i.VIDEO) {
            str2 = "video";
        }
        C6797P c6797pM29727a = C6797P.f26979b.m29727a(context, C4322M.m19015n());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_show", str);
        bundle.putString("fb_share_dialog_content_type", str2);
        c6797pM29727a.m29723g("fb_share_dialog_show", bundle);
    }

    @Override // p366e3.AbstractC6141k
    /* JADX INFO: renamed from: e */
    protected C6130a mo22037e() {
        return new C6130a(m26282h(), null, 2, null);
    }

    @Override // p366e3.AbstractC6141k
    /* JADX INFO: renamed from: g */
    protected List mo22038g() {
        return this.f20080j;
    }

    @Override // p366e3.AbstractC6141k
    /* JADX INFO: renamed from: k */
    protected void mo22039k(C6135e callbackManager, InterfaceC5078v callback) {
        Intrinsics.checkNotNullParameter(callbackManager, "callbackManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C8874m.m37972w(m26282h(), callbackManager, callback);
    }

    /* JADX INFO: renamed from: q */
    public boolean m22053q(AbstractC8962e content, d mode) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Object obj = mode;
        if (mode == d.AUTOMATIC) {
            obj = AbstractC6141k.f23283g;
        }
        return m26280c(content, obj);
    }

    /* JADX INFO: renamed from: r */
    public boolean mo22040r() {
        return this.f20078h;
    }

    /* JADX INFO: renamed from: t */
    public void mo22041t(boolean z10) {
        this.f20078h = z10;
    }

    /* JADX INFO: renamed from: u */
    public void m22054u(AbstractC8962e content, d mode) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(mode, "mode");
        boolean z10 = mode == d.AUTOMATIC;
        this.f20079i = z10;
        Object obj = mode;
        if (z10) {
            obj = AbstractC6141k.f23283g;
        }
        mo26286n(content, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5041e(Activity activity, int i10) {
        super(activity, i10);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f20079i = true;
        this.f20080j = CollectionsKt.m34522h(new e(), new c(), new g(), new a(), new f());
        C8874m.m37974y(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5041e(Fragment fragment, int i10) {
        this(new C6106B(fragment), i10);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5041e(android.app.Fragment fragment, int i10) {
        this(new C6106B(fragment), i10);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5041e(C6106B fragmentWrapper, int i10) {
        super(fragmentWrapper, i10);
        Intrinsics.checkNotNullParameter(fragmentWrapper, "fragmentWrapper");
        this.f20079i = true;
        this.f20080j = CollectionsKt.m34522h(new e(), new c(), new g(), new a(), new f());
        C8874m.m37974y(i10);
    }
}
