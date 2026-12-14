package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p110J1.AbstractC1026a;
import p342c4.InterfaceC4073a;
import p342c4.InterfaceC4074b;

/* JADX INFO: renamed from: com.facebook.react.uimanager.q0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4867q0 {

    /* JADX INFO: renamed from: a */
    private static final Map f19324a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Map f19325b = new HashMap();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends ThreadLocal {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f19326a;

        a(int i10) {
            this.f19326a = i10;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object[] initialValue() {
            return new Object[this.f19326a];
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends m {
        public b(InterfaceC4073a interfaceC4073a, Method method) {
            super(interfaceC4073a, "Array", method);
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return (ReadableArray) obj;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends m {

        /* JADX INFO: renamed from: i */
        private final boolean f19327i;

        public c(InterfaceC4073a interfaceC4073a, Method method, boolean z10) {
            super(interfaceC4073a, "boolean", method);
            this.f19327i = z10;
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return obj == null ? this.f19327i : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends m {
        public d(InterfaceC4073a interfaceC4073a, Method method) {
            super(interfaceC4073a, "boolean", method);
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            if (obj != null) {
                return ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e extends m {
        public e(InterfaceC4073a interfaceC4073a, Method method) {
            super(interfaceC4073a, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            if (obj != null) {
                return ColorPropConverter.getColor(obj, context);
            }
            return null;
        }

        public e(InterfaceC4074b interfaceC4074b, Method method, int i10) {
            super(interfaceC4074b, "mixed", method, i10);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class f extends m {
        public f(InterfaceC4073a interfaceC4073a, Method method) {
            super(interfaceC4073a, "number", method);
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            if (obj != null) {
                return obj instanceof Double ? Integer.valueOf(((Double) obj).intValue()) : (Integer) obj;
            }
            return null;
        }

        public f(InterfaceC4074b interfaceC4074b, Method method, int i10) {
            super(interfaceC4074b, "number", method, i10);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i extends m {
        public i(InterfaceC4073a interfaceC4073a, Method method) {
            super(interfaceC4073a, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return obj instanceof Dynamic ? obj : new DynamicFromObject(obj);
        }

        public i(InterfaceC4074b interfaceC4074b, Method method, int i10) {
            super(interfaceC4074b, "mixed", method, i10);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class l extends m {
        public l(InterfaceC4073a interfaceC4073a, Method method) {
            super(interfaceC4073a, "Map", method);
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return (ReadableMap) obj;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class n extends m {
        public n(InterfaceC4073a interfaceC4073a, Method method) {
            super(interfaceC4073a, "String", method);
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return (String) obj;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21197b() {
        f19324a.clear();
        f19325b.clear();
    }

    /* JADX INFO: renamed from: c */
    private static m m21198c(InterfaceC4073a interfaceC4073a, Method method, Class cls) {
        if (cls == Dynamic.class) {
            return new i(interfaceC4073a, method);
        }
        if (cls == Boolean.TYPE) {
            return new c(interfaceC4073a, method, interfaceC4073a.defaultBoolean());
        }
        if (cls == Integer.TYPE) {
            return "Color".equals(interfaceC4073a.customType()) ? new g(interfaceC4073a, method, interfaceC4073a.defaultInt()) : new k(interfaceC4073a, method, interfaceC4073a.defaultInt());
        }
        if (cls == Float.TYPE) {
            return new j(interfaceC4073a, method, interfaceC4073a.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new h(interfaceC4073a, method, interfaceC4073a.defaultDouble());
        }
        if (cls == String.class) {
            return new n(interfaceC4073a, method);
        }
        if (cls == Boolean.class) {
            return new d(interfaceC4073a, method);
        }
        if (cls == Integer.class) {
            return "Color".equals(interfaceC4073a.customType()) ? new e(interfaceC4073a, method) : new f(interfaceC4073a, method);
        }
        if (cls == ReadableArray.class) {
            return new b(interfaceC4073a, method);
        }
        if (cls == ReadableMap.class) {
            return new l(interfaceC4073a, method);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    /* JADX INFO: renamed from: d */
    private static void m21199d(InterfaceC4074b interfaceC4074b, Method method, Class cls, Map map) {
        String[] strArrNames = interfaceC4074b.names();
        int i10 = 0;
        if (cls == Dynamic.class) {
            while (i10 < strArrNames.length) {
                map.put(strArrNames[i10], new i(interfaceC4074b, method, i10));
                i10++;
            }
            return;
        }
        if (cls == Integer.TYPE) {
            while (i10 < strArrNames.length) {
                if ("Color".equals(interfaceC4074b.customType())) {
                    map.put(strArrNames[i10], new g(interfaceC4074b, method, i10, interfaceC4074b.defaultInt()));
                } else {
                    map.put(strArrNames[i10], new k(interfaceC4074b, method, i10, interfaceC4074b.defaultInt()));
                }
                i10++;
            }
            return;
        }
        if (cls == Float.TYPE) {
            while (i10 < strArrNames.length) {
                map.put(strArrNames[i10], new j(interfaceC4074b, method, i10, interfaceC4074b.defaultFloat()));
                i10++;
            }
            return;
        }
        if (cls == Double.TYPE) {
            for (int i11 = 0; i11 < strArrNames.length; i11++) {
                map.put(strArrNames[i11], new h(interfaceC4074b, method, i11, interfaceC4074b.defaultDouble()));
            }
            return;
        }
        if (cls == Integer.class) {
            while (i10 < strArrNames.length) {
                if ("Color".equals(interfaceC4074b.customType())) {
                    map.put(strArrNames[i10], new e(interfaceC4074b, method, i10));
                } else {
                    map.put(strArrNames[i10], new f(interfaceC4074b, method, i10));
                }
                i10++;
            }
            return;
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static ThreadLocal m21200e(int i10) {
        if (i10 <= 0) {
            return null;
        }
        return new a(i10);
    }

    /* JADX INFO: renamed from: f */
    private static void m21201f(Class cls, Map map) {
        for (Method method : cls.getDeclaredMethods()) {
            InterfaceC4073a interfaceC4073a = (InterfaceC4073a) method.getAnnotation(InterfaceC4073a.class);
            if (interfaceC4073a != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                map.put(interfaceC4073a.name(), m21198c(interfaceC4073a, method, parameterTypes[0]));
            }
            InterfaceC4074b interfaceC4074b = (InterfaceC4074b) method.getAnnotation(InterfaceC4074b.class);
            if (interfaceC4074b != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 2) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[0] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                m21199d(interfaceC4074b, method, parameterTypes2[1], map);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m21202g(Class cls, Map map) {
        for (Method method : cls.getDeclaredMethods()) {
            InterfaceC4073a interfaceC4073a = (InterfaceC4073a) method.getAnnotation(InterfaceC4073a.class);
            if (interfaceC4073a != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                map.put(interfaceC4073a.name(), m21198c(interfaceC4073a, method, parameterTypes[1]));
            }
            InterfaceC4074b interfaceC4074b = (InterfaceC4074b) method.getAnnotation(InterfaceC4074b.class);
            if (interfaceC4074b != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 3) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes2[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[1] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                m21199d(interfaceC4074b, method, parameterTypes2[2], map);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    static Map m21203h(Class cls) {
        if (cls == null) {
            return f19325b;
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (cls2 == InterfaceC4813L.class) {
                return f19325b;
            }
        }
        Map map = f19324a;
        Map map2 = (Map) map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap(m21203h(cls.getSuperclass()));
        m21201f(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    /* JADX INFO: renamed from: i */
    static Map m21204i(Class cls) {
        if (cls == ViewManager.class) {
            return f19325b;
        }
        Map map = f19324a;
        Map map2 = (Map) map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap(m21204i(cls.getSuperclass()));
        m21202g(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class g extends m {

        /* JADX INFO: renamed from: i */
        private final int f19328i;

        public g(InterfaceC4073a interfaceC4073a, Method method, int i10) {
            super(interfaceC4073a, "mixed", method);
            this.f19328i = i10;
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return obj == null ? Integer.valueOf(this.f19328i) : ColorPropConverter.getColor(obj, context);
        }

        public g(InterfaceC4074b interfaceC4074b, Method method, int i10, int i11) {
            super(interfaceC4074b, "mixed", method, i10);
            this.f19328i = i11;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class h extends m {

        /* JADX INFO: renamed from: i */
        private final double f19329i;

        public h(InterfaceC4073a interfaceC4073a, Method method, double d10) {
            super(interfaceC4073a, "number", method);
            this.f19329i = d10;
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return Double.valueOf(obj == null ? this.f19329i : ((Double) obj).doubleValue());
        }

        public h(InterfaceC4074b interfaceC4074b, Method method, int i10, double d10) {
            super(interfaceC4074b, "number", method, i10);
            this.f19329i = d10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class j extends m {

        /* JADX INFO: renamed from: i */
        private final float f19330i;

        public j(InterfaceC4073a interfaceC4073a, Method method, float f10) {
            super(interfaceC4073a, "number", method);
            this.f19330i = f10;
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return Float.valueOf(obj == null ? this.f19330i : ((Double) obj).floatValue());
        }

        public j(InterfaceC4074b interfaceC4074b, Method method, int i10, float f10) {
            super(interfaceC4074b, "number", method, i10);
            this.f19330i = f10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class k extends m {

        /* JADX INFO: renamed from: i */
        private final int f19331i;

        public k(InterfaceC4073a interfaceC4073a, Method method, int i10) {
            super(interfaceC4073a, "number", method);
            this.f19331i = i10;
        }

        @Override // com.facebook.react.uimanager.AbstractC4867q0.m
        /* JADX INFO: renamed from: c */
        protected Object mo21206c(Object obj, Context context) {
            return Integer.valueOf(obj == null ? this.f19331i : ((Double) obj).intValue());
        }

        public k(InterfaceC4074b interfaceC4074b, Method method, int i10, int i11) {
            super(interfaceC4074b, "number", method, i10);
            this.f19331i = i11;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.q0$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class m {

        /* JADX INFO: renamed from: e */
        private static final ThreadLocal f19332e = AbstractC4867q0.m21200e(2);

        /* JADX INFO: renamed from: f */
        private static final ThreadLocal f19333f = AbstractC4867q0.m21200e(3);

        /* JADX INFO: renamed from: g */
        private static final ThreadLocal f19334g = AbstractC4867q0.m21200e(1);

        /* JADX INFO: renamed from: h */
        private static final ThreadLocal f19335h = AbstractC4867q0.m21200e(2);

        /* JADX INFO: renamed from: a */
        protected final String f19336a;

        /* JADX INFO: renamed from: b */
        protected final String f19337b;

        /* JADX INFO: renamed from: c */
        protected final Method f19338c;

        /* JADX INFO: renamed from: d */
        protected final Integer f19339d;

        /* JADX INFO: renamed from: a */
        public String m21207a() {
            return this.f19336a;
        }

        /* JADX INFO: renamed from: b */
        public String m21208b() {
            return this.f19337b;
        }

        /* JADX INFO: renamed from: c */
        protected abstract Object mo21206c(Object obj, Context context);

        /* JADX INFO: renamed from: d */
        public void m21209d(ViewManager viewManager, View view, Object obj) {
            Object[] objArr;
            try {
                if (this.f19339d == null) {
                    objArr = (Object[]) f19332e.get();
                    objArr[0] = view;
                    objArr[1] = mo21206c(obj, view.getContext());
                } else {
                    objArr = (Object[]) f19333f.get();
                    objArr[0] = view;
                    objArr[1] = this.f19339d;
                    objArr[2] = mo21206c(obj, view.getContext());
                }
                this.f19338c.invoke(viewManager, objArr);
                Arrays.fill(objArr, (Object) null);
            } catch (Throwable th) {
                AbstractC1026a.m3956g(ViewManager.class, "Error while updating prop " + this.f19336a, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + this.f19336a + "' of a view managed by: " + viewManager.getName(), th);
            }
        }

        private m(InterfaceC4073a interfaceC4073a, String str, Method method) {
            this.f19336a = interfaceC4073a.name();
            this.f19337b = "__default_type__".equals(interfaceC4073a.customType()) ? str : interfaceC4073a.customType();
            this.f19338c = method;
            this.f19339d = null;
        }

        private m(InterfaceC4074b interfaceC4074b, String str, Method method, int i10) {
            this.f19336a = interfaceC4074b.names()[i10];
            this.f19337b = "__default_type__".equals(interfaceC4074b.customType()) ? str : interfaceC4074b.customType();
            this.f19338c = method;
            this.f19339d = Integer.valueOf(i10);
        }
    }
}
