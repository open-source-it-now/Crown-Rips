package ma;

import la.EnumC8226d;
import la.InterfaceC8225c;

/* JADX INFO: renamed from: ma.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8313a implements InterfaceC8225c {

    /* JADX INFO: renamed from: a */
    private final String f31513a;

    /* JADX INFO: renamed from: b */
    private final int f31514b;

    /* JADX INFO: renamed from: c */
    private final Object f31515c;

    /* JADX INFO: renamed from: d */
    private final EnumC8226d f31516d;

    public C8313a(String str, int i10) {
        this(str, i10, null, EnumC8226d.ANY);
    }

    @Override // la.InterfaceC8225c
    /* JADX INFO: renamed from: a */
    public String mo35273a() {
        return this.f31513a;
    }

    public C8313a(String str, int i10, Object obj, EnumC8226d enumC8226d) {
        this.f31513a = str;
        this.f31514b = i10;
        this.f31515c = obj;
        if (obj instanceof EnumC8226d) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        this.f31516d = enumC8226d;
    }
}
