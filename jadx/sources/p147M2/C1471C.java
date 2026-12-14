package p147M2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.facebook.imagepipeline.producers.C4380A;
import com.facebook.imagepipeline.producers.C4387H;
import com.facebook.imagepipeline.producers.C4388I;
import com.facebook.imagepipeline.producers.C4389J;
import com.facebook.imagepipeline.producers.C4394M;
import com.facebook.imagepipeline.producers.C4395N;
import com.facebook.imagepipeline.producers.C4396O;
import com.facebook.imagepipeline.producers.C4397P;
import com.facebook.imagepipeline.producers.C4400T;
import com.facebook.imagepipeline.producers.C4402V;
import com.facebook.imagepipeline.producers.C4404X;
import com.facebook.imagepipeline.producers.C4405Y;
import com.facebook.imagepipeline.producers.C4407a;
import com.facebook.imagepipeline.producers.C4418f0;
import com.facebook.imagepipeline.producers.C4419g;
import com.facebook.imagepipeline.producers.C4421h;
import com.facebook.imagepipeline.producers.C4422h0;
import com.facebook.imagepipeline.producers.C4423i;
import com.facebook.imagepipeline.producers.C4425j;
import com.facebook.imagepipeline.producers.C4427k;
import com.facebook.imagepipeline.producers.C4428k0;
import com.facebook.imagepipeline.producers.C4429l;
import com.facebook.imagepipeline.producers.C4430l0;
import com.facebook.imagepipeline.producers.C4435o;
import com.facebook.imagepipeline.producers.C4436o0;
import com.facebook.imagepipeline.producers.C4437p;
import com.facebook.imagepipeline.producers.C4440q0;
import com.facebook.imagepipeline.producers.C4443s;
import com.facebook.imagepipeline.producers.C4447v;
import com.facebook.imagepipeline.producers.C4448w;
import com.facebook.imagepipeline.producers.C4450y;
import com.facebook.imagepipeline.producers.C4451z;
import com.facebook.imagepipeline.producers.InterfaceC4401U;
import com.facebook.imagepipeline.producers.InterfaceC4408a0;
import com.facebook.imagepipeline.producers.InterfaceC4432m0;
import com.facebook.imagepipeline.producers.InterfaceC4442r0;
import com.facebook.imagepipeline.producers.LocalExifThumbnailProducer;
import p098I1.AbstractC0928o;
import p098I1.InterfaceC0927n;
import p111J2.AbstractC1032d;
import p123K2.C1188d;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1208x;
import p134L1.InterfaceC1289a;
import p134L1.InterfaceC1297i;
import p183P2.InterfaceC1902c;
import p183P2.InterfaceC1904e;
import p303Z2.InterfaceC3121d;

/* JADX INFO: renamed from: M2.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1471C {

    /* JADX INFO: renamed from: a */
    protected ContentResolver f4731a;

    /* JADX INFO: renamed from: b */
    protected Resources f4732b;

    /* JADX INFO: renamed from: c */
    protected AssetManager f4733c;

    /* JADX INFO: renamed from: d */
    protected final InterfaceC1289a f4734d;

    /* JADX INFO: renamed from: e */
    protected final InterfaceC1902c f4735e;

    /* JADX INFO: renamed from: f */
    protected final InterfaceC1904e f4736f;

    /* JADX INFO: renamed from: g */
    protected final EnumC1504n f4737g;

    /* JADX INFO: renamed from: h */
    protected final boolean f4738h;

    /* JADX INFO: renamed from: i */
    protected final boolean f4739i;

    /* JADX INFO: renamed from: j */
    protected final InterfaceC1506p f4740j;

    /* JADX INFO: renamed from: k */
    protected final InterfaceC1297i f4741k;

    /* JADX INFO: renamed from: l */
    protected final InterfaceC0927n f4742l;

    /* JADX INFO: renamed from: m */
    protected final InterfaceC1208x f4743m;

    /* JADX INFO: renamed from: n */
    protected final InterfaceC1208x f4744n;

    /* JADX INFO: renamed from: o */
    protected final InterfaceC1195k f4745o;

    /* JADX INFO: renamed from: p */
    protected final C1188d f4746p;

    /* JADX INFO: renamed from: q */
    protected final C1188d f4747q;

    /* JADX INFO: renamed from: r */
    protected final AbstractC1032d f4748r;

    /* JADX INFO: renamed from: s */
    protected final int f4749s;

    /* JADX INFO: renamed from: t */
    protected final int f4750t;

    /* JADX INFO: renamed from: u */
    protected boolean f4751u;

    /* JADX INFO: renamed from: v */
    protected final C1491a f4752v;

    /* JADX INFO: renamed from: w */
    protected final int f4753w;

    /* JADX INFO: renamed from: x */
    protected final boolean f4754x;

    public C1471C(Context context, InterfaceC1289a interfaceC1289a, InterfaceC1902c interfaceC1902c, InterfaceC1904e interfaceC1904e, EnumC1504n enumC1504n, boolean z10, boolean z11, InterfaceC1506p interfaceC1506p, InterfaceC1297i interfaceC1297i, InterfaceC1208x interfaceC1208x, InterfaceC1208x interfaceC1208x2, InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, AbstractC1032d abstractC1032d, int i10, int i11, boolean z12, int i12, C1491a c1491a, boolean z13, int i13) {
        this.f4731a = context.getApplicationContext().getContentResolver();
        this.f4732b = context.getApplicationContext().getResources();
        this.f4733c = context.getApplicationContext().getAssets();
        this.f4734d = interfaceC1289a;
        this.f4735e = interfaceC1902c;
        this.f4736f = interfaceC1904e;
        this.f4737g = enumC1504n;
        this.f4738h = z10;
        this.f4739i = z11;
        this.f4740j = interfaceC1506p;
        this.f4741k = interfaceC1297i;
        this.f4744n = interfaceC1208x;
        this.f4743m = interfaceC1208x2;
        this.f4742l = interfaceC0927n;
        this.f4745o = interfaceC1195k;
        this.f4748r = abstractC1032d;
        this.f4746p = new C1188d(i13);
        this.f4747q = new C1188d(i13);
        this.f4749s = i10;
        this.f4750t = i11;
        this.f4751u = z12;
        this.f4753w = i12;
        this.f4752v = c1491a;
        this.f4754x = z13;
    }

    /* JADX INFO: renamed from: a */
    public static C4407a m5414a(InterfaceC4408a0 interfaceC4408a0) {
        return new C4407a(interfaceC4408a0);
    }

    /* JADX INFO: renamed from: h */
    public static C4429l m5415h(InterfaceC4408a0 interfaceC4408a0, InterfaceC4408a0 interfaceC4408a1) {
        return new C4429l(interfaceC4408a0, interfaceC4408a1);
    }

    /* JADX INFO: renamed from: A */
    public C4404X m5416A(InterfaceC4408a0 interfaceC4408a0) {
        return new C4404X(this.f4744n, this.f4745o, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: B */
    public C4405Y m5417B(InterfaceC4408a0 interfaceC4408a0) {
        return new C4405Y(interfaceC4408a0, this.f4748r, this.f4740j.mo5527c());
    }

    /* JADX INFO: renamed from: C */
    public C4418f0 m5418C() {
        return new C4418f0(this.f4740j.mo5529e(), this.f4741k, this.f4731a);
    }

    /* JADX INFO: renamed from: D */
    public C4422h0 m5419D(InterfaceC4408a0 interfaceC4408a0, boolean z10, InterfaceC3121d interfaceC3121d) {
        return new C4422h0(this.f4740j.mo5527c(), this.f4741k, interfaceC4408a0, z10, interfaceC3121d);
    }

    /* JADX INFO: renamed from: E */
    public C4428k0 m5420E(InterfaceC4408a0 interfaceC4408a0) {
        return new C4428k0(interfaceC4408a0);
    }

    /* JADX INFO: renamed from: F */
    public C4436o0 m5421F(InterfaceC4408a0 interfaceC4408a0) {
        return new C4436o0(5, this.f4740j.mo5526b(), interfaceC4408a0);
    }

    /* JADX INFO: renamed from: G */
    public C4440q0 m5422G(InterfaceC4442r0[] interfaceC4442r0Arr) {
        return new C4440q0(interfaceC4442r0Arr);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4408a0 m5423b(InterfaceC4408a0 interfaceC4408a0, InterfaceC4432m0 interfaceC4432m0) {
        return new C4430l0(interfaceC4408a0, interfaceC4432m0);
    }

    /* JADX INFO: renamed from: c */
    public C4419g m5424c(InterfaceC4408a0 interfaceC4408a0) {
        return new C4419g(this.f4744n, this.f4745o, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: d */
    public C4421h m5425d(InterfaceC4408a0 interfaceC4408a0) {
        return new C4421h(this.f4745o, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: e */
    public C4423i m5426e(InterfaceC4408a0 interfaceC4408a0) {
        return new C4423i(this.f4744n, this.f4745o, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: f */
    public C4425j m5427f(InterfaceC4408a0 interfaceC4408a0) {
        return new C4425j(interfaceC4408a0, this.f4749s, this.f4750t, this.f4751u);
    }

    /* JADX INFO: renamed from: g */
    public C4427k m5428g(InterfaceC4408a0 interfaceC4408a0) {
        return new C4427k(this.f4743m, this.f4742l, this.f4745o, this.f4746p, this.f4747q, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: i */
    public C4435o m5429i() {
        return new C4435o(this.f4741k);
    }

    /* JADX INFO: renamed from: j */
    public C4437p m5430j(InterfaceC4408a0 interfaceC4408a0) {
        return new C4437p(this.f4734d, this.f4740j.mo5525a(), this.f4735e, this.f4736f, this.f4737g, this.f4738h, this.f4739i, interfaceC4408a0, this.f4753w, this.f4752v, null, AbstractC0928o.f2926b);
    }

    /* JADX INFO: renamed from: k */
    public C4443s m5431k(InterfaceC4408a0 interfaceC4408a0) {
        return new C4443s(interfaceC4408a0, this.f4740j.mo5531g());
    }

    /* JADX INFO: renamed from: l */
    public C4447v m5432l(InterfaceC4408a0 interfaceC4408a0) {
        return new C4447v(this.f4742l, this.f4745o, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: m */
    public C4448w m5433m(InterfaceC4408a0 interfaceC4408a0) {
        return new C4448w(this.f4742l, this.f4745o, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: n */
    public C4450y m5434n(InterfaceC4408a0 interfaceC4408a0) {
        return new C4450y(this.f4745o, this.f4754x, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC4408a0 m5435o(InterfaceC4408a0 interfaceC4408a0) {
        return new C4451z(this.f4743m, this.f4745o, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: p */
    public C4380A m5436p(InterfaceC4408a0 interfaceC4408a0) {
        return new C4380A(this.f4742l, this.f4745o, this.f4746p, this.f4747q, interfaceC4408a0);
    }

    /* JADX INFO: renamed from: q */
    public C4387H m5437q() {
        return new C4387H(this.f4740j.mo5529e(), this.f4741k, this.f4733c);
    }

    /* JADX INFO: renamed from: r */
    public C4388I m5438r() {
        return new C4388I(this.f4740j.mo5529e(), this.f4741k, this.f4731a);
    }

    /* JADX INFO: renamed from: s */
    public C4389J m5439s() {
        return new C4389J(this.f4740j.mo5529e(), this.f4741k, this.f4731a);
    }

    /* JADX INFO: renamed from: t */
    public LocalExifThumbnailProducer m5440t() {
        return new LocalExifThumbnailProducer(this.f4740j.mo5530f(), this.f4741k, this.f4731a);
    }

    /* JADX INFO: renamed from: u */
    public C4394M m5441u() {
        return new C4394M(this.f4740j.mo5529e(), this.f4741k);
    }

    /* JADX INFO: renamed from: v */
    public C4395N m5442v() {
        return new C4395N(this.f4740j.mo5529e(), this.f4741k, this.f4732b);
    }

    /* JADX INFO: renamed from: w */
    public C4396O m5443w() {
        return new C4396O(this.f4740j.mo5527c(), this.f4731a);
    }

    /* JADX INFO: renamed from: x */
    public C4397P m5444x() {
        return new C4397P(this.f4740j.mo5529e(), this.f4731a);
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC4408a0 m5445y(InterfaceC4401U interfaceC4401U) {
        return new C4400T(this.f4741k, this.f4734d, interfaceC4401U);
    }

    /* JADX INFO: renamed from: z */
    public C4402V m5446z(InterfaceC4408a0 interfaceC4408a0) {
        return new C4402V(this.f4742l, this.f4745o, this.f4741k, this.f4734d, interfaceC4408a0);
    }
}
