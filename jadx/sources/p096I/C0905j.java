package p096I;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: I.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0905j implements InterfaceC0904i {

    /* JADX INFO: renamed from: a */
    private final LocaleList f2907a;

    C0905j(Object obj) {
        this.f2907a = (LocaleList) obj;
    }

    @Override // p096I.InterfaceC0904i
    /* JADX INFO: renamed from: a */
    public String mo3458a() {
        return this.f2907a.toLanguageTags();
    }

    @Override // p096I.InterfaceC0904i
    /* JADX INFO: renamed from: b */
    public Object mo3459b() {
        return this.f2907a;
    }

    public boolean equals(Object obj) {
        return this.f2907a.equals(((InterfaceC0904i) obj).mo3459b());
    }

    @Override // p096I.InterfaceC0904i
    public Locale get(int i10) {
        return this.f2907a.get(i10);
    }

    public int hashCode() {
        return this.f2907a.hashCode();
    }

    @Override // p096I.InterfaceC0904i
    public boolean isEmpty() {
        return this.f2907a.isEmpty();
    }

    @Override // p096I.InterfaceC0904i
    public int size() {
        return this.f2907a.size();
    }

    public String toString() {
        return this.f2907a.toString();
    }
}
