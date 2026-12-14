package com.facebook.share.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.InterfaceC5078v;
import java.util.ArrayList;
import java.util.List;
import p366e3.AbstractC6141k;
import p366e3.C6106B;
import p366e3.C6130a;
import p366e3.C6135e;
import p366e3.C6140j;
import p366e3.InterfaceC6138h;
import p415i1.C6797P;
import p532r4.C8865d;
import p532r4.C8867f;
import p532r4.C8869h;
import p532r4.C8874m;
import p532r4.EnumC8866e;
import p545s4.AbstractC8962e;
import p545s4.C8964g;

/* JADX INFO: renamed from: com.facebook.share.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5037a extends C5041e {

    /* JADX INFO: renamed from: o */
    private static final int f20063o = C6135e.c.Message.m26250b();

    /* JADX INFO: renamed from: n */
    private boolean f20064n;

    /* JADX INFO: renamed from: com.facebook.share.widget.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b extends AbstractC6141k.b {

        /* JADX INFO: renamed from: com.facebook.share.widget.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements C6140j.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C6130a f20066a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AbstractC8962e f20067b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ boolean f20068c;

            a(C6130a c6130a, AbstractC8962e abstractC8962e, boolean z10) {
                this.f20066a = c6130a;
                this.f20067b = abstractC8962e;
                this.f20068c = z10;
            }

            @Override // p366e3.C6140j.a
            /* JADX INFO: renamed from: a */
            public Bundle mo22046a() {
                return C8865d.m37889a(this.f20066a.m26202c(), this.f20067b, this.f20068c);
            }

            @Override // p366e3.C6140j.a
            public Bundle getParameters() {
                return C8867f.m37893a(this.f20066a.m26202c(), this.f20067b, this.f20068c);
            }
        }

        private b() {
            super();
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(AbstractC8962e abstractC8962e, boolean z10) {
            return abstractC8962e != null && C5037a.m22035y(abstractC8962e.getClass());
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(AbstractC8962e abstractC8962e) {
            C8869h.m37917m(abstractC8962e);
            C6130a c6130aMo22037e = C5037a.this.mo22037e();
            boolean zMo22040r = C5037a.this.mo22040r();
            C5037a.m22031A(C5037a.this.m26281f(), abstractC8962e, c6130aMo22037e);
            C6140j.m26269k(c6130aMo22037e, new a(c6130aMo22037e, abstractC8962e, zMo22040r), C5037a.m22036z(abstractC8962e.getClass()));
            return c6130aMo22037e;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5037a(Activity activity) {
        int i10 = f20063o;
        super(activity, i10);
        this.f20064n = false;
        C8874m.m37974y(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static void m22031A(Context context, AbstractC8962e abstractC8962e, C6130a c6130a) {
        String str;
        InterfaceC6138h interfaceC6138hM22036z = m22036z(abstractC8962e.getClass());
        if (interfaceC6138hM22036z == EnumC8866e.MESSAGE_DIALOG) {
            str = "status";
        } else if (interfaceC6138hM22036z == EnumC8866e.MESSENGER_GENERIC_TEMPLATE) {
            str = "GenericTemplate";
        } else {
            str = interfaceC6138hM22036z == EnumC8866e.MESSENGER_MEDIA_TEMPLATE ? "MediaTemplate" : "unknown";
        }
        C6797P c6797p = new C6797P(context);
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_content_type", str);
        bundle.putString("fb_share_dialog_content_uuid", c6130a.m26202c().toString());
        bundle.putString("fb_share_dialog_content_page_id", abstractC8962e.m38356b());
        c6797p.m29723g("fb_messenger_share_dialog_show", bundle);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m22035y(Class cls) {
        InterfaceC6138h interfaceC6138hM22036z = m22036z(cls);
        return interfaceC6138hM22036z != null && C6140j.m26260b(interfaceC6138hM22036z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static InterfaceC6138h m22036z(Class cls) {
        if (C8964g.class.isAssignableFrom(cls)) {
            return EnumC8866e.MESSAGE_DIALOG;
        }
        return null;
    }

    @Override // com.facebook.share.widget.C5041e, p366e3.AbstractC6141k
    /* JADX INFO: renamed from: e */
    protected C6130a mo22037e() {
        return new C6130a(m26282h());
    }

    @Override // com.facebook.share.widget.C5041e, p366e3.AbstractC6141k
    /* JADX INFO: renamed from: g */
    protected List mo22038g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        return arrayList;
    }

    @Override // com.facebook.share.widget.C5041e, p366e3.AbstractC6141k
    /* JADX INFO: renamed from: k */
    protected void mo22039k(C6135e c6135e, InterfaceC5078v interfaceC5078v) {
        C8874m.m37972w(m26282h(), c6135e, interfaceC5078v);
    }

    @Override // com.facebook.share.widget.C5041e
    /* JADX INFO: renamed from: r */
    public boolean mo22040r() {
        return this.f20064n;
    }

    @Override // com.facebook.share.widget.C5041e
    /* JADX INFO: renamed from: t */
    public void mo22041t(boolean z10) {
        this.f20064n = z10;
    }

    C5037a(Activity activity, int i10) {
        super(activity, i10);
        this.f20064n = false;
        C8874m.m37974y(i10);
    }

    C5037a(Fragment fragment, int i10) {
        this(new C6106B(fragment), i10);
    }

    C5037a(android.app.Fragment fragment, int i10) {
        this(new C6106B(fragment), i10);
    }

    private C5037a(C6106B c6106b, int i10) {
        super(c6106b, i10);
        this.f20064n = false;
        C8874m.m37974y(i10);
    }
}
