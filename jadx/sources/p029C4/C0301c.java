package p029C4;

import android.content.Context;
import p137L4.InterfaceC1310a;

/* JADX INFO: renamed from: C4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0301c extends AbstractC0306h {

    /* JADX INFO: renamed from: a */
    private final Context f1181a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1310a f1182b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1310a f1183c;

    /* JADX INFO: renamed from: d */
    private final String f1184d;

    C0301c(Context context, InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f1181a = context;
        if (interfaceC1310a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f1182b = interfaceC1310a;
        if (interfaceC1310a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f1183c = interfaceC1310a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f1184d = str;
    }

    @Override // p029C4.AbstractC0306h
    /* JADX INFO: renamed from: b */
    public Context mo1144b() {
        return this.f1181a;
    }

    @Override // p029C4.AbstractC0306h
    /* JADX INFO: renamed from: c */
    public String mo1145c() {
        return this.f1184d;
    }

    @Override // p029C4.AbstractC0306h
    /* JADX INFO: renamed from: d */
    public InterfaceC1310a mo1146d() {
        return this.f1183c;
    }

    @Override // p029C4.AbstractC0306h
    /* JADX INFO: renamed from: e */
    public InterfaceC1310a mo1147e() {
        return this.f1182b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0306h) {
            AbstractC0306h abstractC0306h = (AbstractC0306h) obj;
            if (this.f1181a.equals(abstractC0306h.mo1144b()) && this.f1182b.equals(abstractC0306h.mo1147e()) && this.f1183c.equals(abstractC0306h.mo1146d()) && this.f1184d.equals(abstractC0306h.mo1145c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1184d.hashCode() ^ ((((((this.f1181a.hashCode() ^ 1000003) * 1000003) ^ this.f1182b.hashCode()) * 1000003) ^ this.f1183c.hashCode()) * 1000003);
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f1181a + ", wallClock=" + this.f1182b + ", monotonicClock=" + this.f1183c + ", backendName=" + this.f1184d + "}";
    }
}
