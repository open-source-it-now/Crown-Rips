package p474m9;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: m9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8300m extends AbstractList implements RandomAccess, InterfaceC8301n {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC8301n f31434b = new C8300m().mo35748v();

    /* JADX INFO: renamed from: a */
    private final List f31435a;

    public C8300m() {
        this.f31435a = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    private static AbstractC8291d m35739b(Object obj) {
        if (obj instanceof AbstractC8291d) {
            return (AbstractC8291d) obj;
        }
        return obj instanceof String ? AbstractC8291d.m35517g((String) obj) : AbstractC8291d.m35515e((byte[]) obj);
    }

    /* JADX INFO: renamed from: d */
    private static String m35740d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC8291d ? ((AbstractC8291d) obj).m35529x() : AbstractC8297j.m35726b((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        this.f31435a.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f31435a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f31435a.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC8291d) {
            AbstractC8291d abstractC8291d = (AbstractC8291d) obj;
            String strM35529x = abstractC8291d.m35529x();
            if (abstractC8291d.mo35523n()) {
                this.f31435a.set(i10, strM35529x);
            }
            return strM35529x;
        }
        byte[] bArr = (byte[]) obj;
        String strM35726b = AbstractC8297j.m35726b(bArr);
        if (AbstractC8297j.m35725a(bArr)) {
            this.f31435a.set(i10, strM35726b);
        }
        return strM35726b;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        Object objRemove = this.f31435a.remove(i10);
        ((AbstractList) this).modCount++;
        return m35740d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        return m35740d(this.f31435a.set(i10, str));
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: g1 */
    public AbstractC8291d mo35745g1(int i10) {
        Object obj = this.f31435a.get(i10);
        AbstractC8291d abstractC8291dM35739b = m35739b(obj);
        if (abstractC8291dM35739b != obj) {
            this.f31435a.set(i10, abstractC8291dM35739b);
        }
        return abstractC8291dM35739b;
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: o */
    public List mo35746o() {
        return Collections.unmodifiableList(this.f31435a);
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: q1 */
    public void mo35747q1(AbstractC8291d abstractC8291d) {
        this.f31435a.add(abstractC8291d);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f31435a.size();
    }

    @Override // p474m9.InterfaceC8301n
    /* JADX INFO: renamed from: v */
    public InterfaceC8301n mo35748v() {
        return new C8310w(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        if (collection instanceof InterfaceC8301n) {
            collection = ((InterfaceC8301n) collection).mo35746o();
        }
        boolean zAddAll = this.f31435a.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public C8300m(InterfaceC8301n interfaceC8301n) {
        this.f31435a = new ArrayList(interfaceC8301n.size());
        addAll(interfaceC8301n);
    }
}
