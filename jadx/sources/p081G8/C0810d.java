package p081G8;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: renamed from: G8.d */
/* JADX INFO: loaded from: classes3.dex */
class C0810d implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    private final Class f2665a;

    /* JADX INFO: renamed from: b */
    private final Map f2666b;

    /* JADX INFO: renamed from: c */
    private final Lazy f2667c;

    /* JADX INFO: renamed from: d */
    private final Lazy f2668d;

    /* JADX INFO: renamed from: e */
    private final List f2669e;

    public C0810d(Class cls, Map map, Lazy lazy, Lazy lazy2, List list) {
        this.f2665a = cls;
        this.f2666b = map;
        this.f2667c = lazy;
        this.f2668d = lazy2;
        this.f2669e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return AbstractC0812f.m3227o(this.f2665a, this.f2666b, this.f2667c, this.f2668d, this.f2669e, obj, method, objArr);
    }
}
