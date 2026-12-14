package p015B2;

import android.icu.util.ULocale;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: B2.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0137h implements InterfaceC0131b {

    /* JADX INFO: renamed from: a */
    private ULocale f504a;

    /* JADX INFO: renamed from: b */
    private ULocale.Builder f505b;

    /* JADX INFO: renamed from: c */
    private boolean f506c;

    private C0137h(ULocale uLocale) {
        this.f505b = null;
        this.f506c = false;
        this.f504a = uLocale;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC0131b m557i() {
        return new C0137h(ULocale.getDefault(ULocale.Category.FORMAT));
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC0131b m558j(String str) {
        return new C0137h(str);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC0131b m559k(ULocale uLocale) {
        return new C0137h(uLocale);
    }

    /* JADX INFO: renamed from: l */
    private void m560l() throws C0135f {
        if (this.f506c) {
            try {
                this.f504a = this.f505b.build();
                this.f506c = false;
            } catch (RuntimeException e10) {
                throw new C0135f(e10.getMessage());
            }
        }
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: a */
    public String mo524a() {
        return mo531h().toLanguageTag();
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: b */
    public HashMap mo525b() throws C0135f {
        m560l();
        HashMap map = new HashMap();
        Iterator<String> keywords = this.f504a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                map.put(AbstractC0139j.m565b(next), this.f504a.getKeywordValue(next));
            }
        }
        return map;
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: c */
    public ArrayList mo526c(String str) throws C0135f {
        m560l();
        String strM564a = AbstractC0139j.m564a(str);
        ArrayList arrayList = new ArrayList();
        String keywordValue = this.f504a.getKeywordValue(strM564a);
        if (keywordValue != null && !keywordValue.isEmpty()) {
            Collections.addAll(arrayList, keywordValue.split("-|_"));
        }
        return arrayList;
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: e */
    public InterfaceC0131b mo528e() throws C0135f {
        m560l();
        return new C0137h(this.f504a);
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: f */
    public String mo529f() {
        return mo527d().toLanguageTag();
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: g */
    public void mo530g(String str, ArrayList arrayList) throws C0135f {
        m560l();
        if (this.f505b == null) {
            this.f505b = new ULocale.Builder().setLocale(this.f504a);
        }
        try {
            this.f505b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.f506c = true;
        } catch (RuntimeException e10) {
            throw new C0135f(e10.getMessage());
        }
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ULocale mo531h() throws C0135f {
        m560l();
        return this.f504a;
    }

    @Override // p015B2.InterfaceC0131b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ULocale mo527d() throws C0135f {
        m560l();
        ULocale.Builder builder = new ULocale.Builder();
        builder.setLocale(this.f504a);
        builder.clearExtensions();
        return builder.build();
    }

    private C0137h(String str) throws C0135f {
        this.f504a = null;
        this.f505b = null;
        this.f506c = false;
        ULocale.Builder builder = new ULocale.Builder();
        this.f505b = builder;
        try {
            builder.setLanguageTag(str);
            this.f506c = true;
        } catch (RuntimeException e10) {
            throw new C0135f(e10.getMessage());
        }
    }
}
