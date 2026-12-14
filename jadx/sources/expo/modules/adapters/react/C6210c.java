package expo.modules.adapters.react;

import android.content.Context;
import com.facebook.react.InterfaceC4486M;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p007A6.AbstractC0031c;
import p007A6.C0030b;
import p043D6.InterfaceC0450g;

/* JADX INFO: renamed from: expo.modules.adapters.react.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6210c extends AbstractC0031c {

    /* JADX INFO: renamed from: b */
    private Collection f23663b;

    /* JADX INFO: renamed from: c */
    private Collection f23664c;

    public C6210c(List list, List list2) {
        super(list);
        this.f23664c = list2;
    }

    /* JADX INFO: renamed from: d */
    private Collection m26614d(Context context) {
        Collection collection = this.f23664c;
        if (collection != null) {
            return collection;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = m120a().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((InterfaceC0450g) it.next()).mo1716c(context));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public C0030b m26615b(Context context) {
        ArrayList arrayList = new ArrayList();
        C6211d c6211d = new C6211d();
        for (InterfaceC0450g interfaceC0450g : m120a()) {
            arrayList.addAll(interfaceC0450g.mo1719f(context));
            if (interfaceC0450g instanceof InterfaceC4486M) {
                c6211d.m26617a((InterfaceC4486M) interfaceC0450g);
            }
        }
        arrayList.add(c6211d);
        return new C0030b(arrayList, m26614d(context));
    }

    /* JADX INFO: renamed from: c */
    public Collection m26616c(ReactApplicationContext reactApplicationContext) {
        Collection collection = this.f23663b;
        if (collection != null) {
            return collection;
        }
        this.f23663b = new HashSet();
        for (InterfaceC0450g interfaceC0450g : m120a()) {
            if (interfaceC0450g instanceof InterfaceC4486M) {
                this.f23663b.addAll(((InterfaceC4486M) interfaceC0450g).createViewManagers(reactApplicationContext));
            }
        }
        return this.f23663b;
    }
}
