package com.facebook.react.views.image;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p014B1.C0125f;
import p014B1.InterfaceC0123d;
import p111J2.AbstractC1032d;
import p146M1.AbstractC1460a;
import p279X2.InterfaceC2809d;

/* JADX INFO: renamed from: com.facebook.react.views.image.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4892e implements InterfaceC2809d {

    /* JADX INFO: renamed from: b */
    public static final a f19418b = new a(null);

    /* JADX INFO: renamed from: a */
    private final List f19419a;

    /* JADX INFO: renamed from: com.facebook.react.views.image.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2809d m21313a(List postprocessors) {
            Intrinsics.checkNotNullParameter(postprocessors, "postprocessors");
            int size = postprocessors.size();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (size != 0) {
                return size != 1 ? new C4892e(postprocessors, defaultConstructorMarker) : (InterfaceC2809d) postprocessors.get(0);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ C4892e(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @Override // p279X2.InterfaceC2809d
    /* JADX INFO: renamed from: a */
    public AbstractC1460a mo10912a(Bitmap sourceBitmap, AbstractC1032d bitmapFactory) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
        AbstractC1460a abstractC1460aMo10912a = null;
        try {
            AbstractC1460a abstractC1460aClone = null;
            for (InterfaceC2809d interfaceC2809d : this.f19419a) {
                if (abstractC1460aClone == null || (bitmap = (Bitmap) abstractC1460aClone.m5392B()) == null) {
                    bitmap = sourceBitmap;
                }
                abstractC1460aMo10912a = interfaceC2809d.mo10912a(bitmap, bitmapFactory);
                AbstractC1460a.m5390v(abstractC1460aClone);
                abstractC1460aClone = abstractC1460aMo10912a.clone();
            }
            if (abstractC1460aMo10912a != null) {
                AbstractC1460a abstractC1460aClone2 = abstractC1460aMo10912a.clone();
                Intrinsics.checkNotNullExpressionValue(abstractC1460aClone2, "clone(...)");
                AbstractC1460a.m5390v(abstractC1460aMo10912a);
                return abstractC1460aClone2;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + this.f19419a.size()).toString());
        } catch (Throwable th) {
            AbstractC1460a.m5390v(null);
            throw th;
        }
    }

    @Override // p279X2.InterfaceC2809d
    /* JADX INFO: renamed from: b */
    public InterfaceC0123d mo10679b() {
        List list = this.f19419a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC2809d) it.next()).mo10679b());
        }
        return new C0125f(arrayList);
    }

    @Override // p279X2.InterfaceC2809d
    public String getName() {
        return "MultiPostProcessor (" + CollectionsKt.m34297s0(this.f19419a, ",", null, null, 0, null, null, 62, null) + ")";
    }

    private C4892e(List list) {
        this.f19419a = new LinkedList(list);
    }
}
