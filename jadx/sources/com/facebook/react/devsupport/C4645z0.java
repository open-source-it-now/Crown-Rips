package com.facebook.react.devsupport;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4685m;
import java.util.concurrent.Executor;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONObject;
import p004A3.C0006a;
import p016B3.InterfaceC0145f;
import p016B3.InterfaceC0149j;
import p016B3.InterfaceC0150k;
import p110J1.AbstractC1026a;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: com.facebook.react.devsupport.z0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4645z0 extends LinearLayout implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0145f f18682a;

    /* JADX INFO: renamed from: b */
    private ListView f18683b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0149j.a f18684c;

    /* JADX INFO: renamed from: d */
    private final View.OnClickListener f18685d;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.z0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AsyncTask {

        /* JADX INFO: renamed from: b */
        public static final C9575a f18686b = new C9575a(null);

        /* JADX INFO: renamed from: c */
        private static final MediaType f18687c = MediaType.INSTANCE.m40496deprecated_parse("application/json; charset=utf-8");

        /* JADX INFO: renamed from: a */
        private final InterfaceC0145f f18688a;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.z0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9575a {
            public /* synthetic */ C9575a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public final JSONObject m20458b(InterfaceC0150k interfaceC0150k) {
                return new JSONObject(AbstractC7944L.m34336l(AbstractC8213r.m35247a("file", interfaceC0150k.getFile()), AbstractC8213r.m35247a("methodName", interfaceC0150k.getMethod()), AbstractC8213r.m35247a("lineNumber", Integer.valueOf(interfaceC0150k.mo616a())), AbstractC8213r.m35247a("column", Integer.valueOf(interfaceC0150k.getColumn()))));
            }

            private C9575a() {
            }
        }

        public a(InterfaceC0145f devSupportManager) {
            Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
            this.f18688a = devSupportManager;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(InterfaceC0150k... stackFrames) {
            Intrinsics.checkNotNullParameter(stackFrames, "stackFrames");
            try {
                String string = Uri.parse(this.f18688a.mo608w()).buildUpon().path("/open-stack-frame").query(null).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                OkHttpClient okHttpClientM16a = C0006a.f53a.m16a();
                for (InterfaceC0150k interfaceC0150k : stackFrames) {
                    C9575a c9575a = f18686b;
                    if (interfaceC0150k == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String string2 = c9575a.m20458b(interfaceC0150k).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    okHttpClientM16a.newCall(new Request.Builder().url(string).post(RequestBody.INSTANCE.create(f18687c, string2)).build()).execute();
                }
            } catch (Exception e10) {
                AbstractC1026a.m3960k("ReactNative", "Could not open stack frame", e10);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.z0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends BaseAdapter {

        /* JADX INFO: renamed from: c */
        public static final a f18689c = new a(null);

        /* JADX INFO: renamed from: a */
        private final String f18690a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC0150k[] f18691b;

        /* JADX INFO: renamed from: com.facebook.react.devsupport.z0$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.z0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class C9576b {

            /* JADX INFO: renamed from: a */
            private final TextView f18692a;

            /* JADX INFO: renamed from: b */
            private final TextView f18693b;

            public C9576b(View v10) {
                Intrinsics.checkNotNullParameter(v10, "v");
                View viewFindViewById = v10.findViewById(AbstractC4683k.f18779A);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.f18692a = (TextView) viewFindViewById;
                View viewFindViewById2 = v10.findViewById(AbstractC4683k.f18814z);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.f18693b = (TextView) viewFindViewById2;
            }

            /* JADX INFO: renamed from: a */
            public final TextView m20459a() {
                return this.f18693b;
            }

            /* JADX INFO: renamed from: b */
            public final TextView m20460b() {
                return this.f18692a;
            }
        }

        public b(String title, InterfaceC0150k[] stack) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(stack, "stack");
            this.f18690a = title;
            this.f18691b = stack;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f18691b.length + 1;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return i10 == 0 ? this.f18690a : this.f18691b[i10 - 1];
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i10) {
            return i10 == 0 ? 0 : 1;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup parent) {
            TextView textView;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (i10 == 0) {
                if (view != null) {
                    textView = (TextView) view;
                } else {
                    View viewInflate = LayoutInflater.from(parent.getContext()).inflate(AbstractC4685m.f18821f, parent, false);
                    Intrinsics.m34620e(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                    textView = (TextView) viewInflate;
                }
                textView.setText(new Regex("\\x1b\\[[0-9;]*m").replace(this.f18690a, ""));
                return textView;
            }
            if (view == null) {
                view = LayoutInflater.from(parent.getContext()).inflate(AbstractC4685m.f18820e, parent, false);
                Intrinsics.m34619d(view);
                view.setTag(new C9576b(view));
            }
            InterfaceC0150k interfaceC0150k = this.f18691b[i10 - 1];
            Object tag = view.getTag();
            Intrinsics.m34620e(tag, "null cannot be cast to non-null type com.facebook.react.devsupport.RedBoxContentView.StackAdapter.FrameViewHolder");
            C9576b c9576b = (C9576b) tag;
            c9576b.m20460b().setText(interfaceC0150k.getMethod());
            c9576b.m20459a().setText(C4566F0.f18442a.m20230c(interfaceC0150k));
            c9576b.m20460b().setTextColor(interfaceC0150k.mo617b() ? -5592406 : -1);
            c9576b.m20459a().setTextColor(interfaceC0150k.mo617b() ? -8355712 : -5000269);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 2;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return i10 > 0;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.z0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC0149j.a {
        c() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4645z0(Context context, InterfaceC0145f devSupportManager, InterfaceC0149j interfaceC0149j) {
        super(context);
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        this.f18682a = devSupportManager;
        this.f18684c = new c();
        this.f18685d = new View.OnClickListener() { // from class: com.facebook.react.devsupport.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4645z0.m20452h(this.f18677a, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m20450e(C4645z0 c4645z0, View view) {
        c4645z0.f18682a.mo603r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m20451f(C4645z0 c4645z0, View view) {
        c4645z0.f18682a.mo601p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m20452h(C4645z0 c4645z0, View view) {
        c4645z0.getClass();
    }

    /* JADX INFO: renamed from: d */
    public final void m20453d() {
        LayoutInflater.from(getContext()).inflate(AbstractC4685m.f18822g, this);
        ListView listView = (ListView) findViewById(AbstractC4683k.f18782D);
        listView.setOnItemClickListener(this);
        this.f18683b = listView;
        ((Button) findViewById(AbstractC4683k.f18781C)).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4645z0.m20450e(this.f18679a, view);
            }
        });
        ((Button) findViewById(AbstractC4683k.f18780B)).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4645z0.m20451f(this.f18680a, view);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m20454g() {
        String strMo597l = this.f18682a.mo597l();
        InterfaceC0150k[] interfaceC0150kArrMo583D = this.f18682a.mo583D();
        if (interfaceC0150kArrMo583D == null) {
            interfaceC0150kArrMo583D = new InterfaceC0150k[0];
        }
        if (this.f18682a.mo606u() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        InterfaceC0145f interfaceC0145f = this.f18682a;
        Pair pairCreate = Pair.create(strMo597l, interfaceC0150kArrMo583D);
        Intrinsics.checkNotNullExpressionValue(pairCreate, "create(...)");
        Pair pairMo604s = interfaceC0145f.mo604s(pairCreate);
        if (pairMo604s == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object first = pairMo604s.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        Object second = pairMo604s.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        m20455i((String) first, (InterfaceC0150k[]) second);
        this.f18682a.mo580A();
    }

    /* JADX INFO: renamed from: i */
    public final void m20455i(String title, InterfaceC0150k[] stack) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(stack, "stack");
        ListView listView = this.f18683b;
        if (listView == null) {
            Intrinsics.m34635t("stackView");
            listView = null;
        }
        listView.setAdapter((ListAdapter) new b(title, stack));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        Intrinsics.checkNotNullParameter(view, "view");
        a aVar = new a(this.f18682a);
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        InterfaceC0150k[] interfaceC0150kArr = new InterfaceC0150k[1];
        ListView listView = this.f18683b;
        if (listView == null) {
            Intrinsics.m34635t("stackView");
            listView = null;
        }
        Object item = listView.getAdapter().getItem(i10);
        Intrinsics.m34620e(item, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.StackFrame");
        interfaceC0150kArr[0] = item;
        aVar.executeOnExecutor(executor, interfaceC0150kArr);
    }
}
