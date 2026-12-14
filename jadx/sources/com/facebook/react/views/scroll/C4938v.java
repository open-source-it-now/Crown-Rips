package com.facebook.react.views.scroll;

import android.graphics.Rect;
import android.view.ViewGroup;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p508p4.EnumC8591a;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4938v extends AbstractC4937u {

    /* JADX INFO: renamed from: g */
    private final Collection f19725g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4938v(ViewGroup scrollView) {
        super(scrollView);
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.f19725g = new LinkedHashSet();
    }

    @Override // com.facebook.react.views.scroll.AbstractC4937u
    /* JADX INFO: renamed from: f */
    protected Collection mo21628f() {
        return this.f19725g;
    }

    @Override // com.facebook.react.views.scroll.AbstractC4937u
    /* JADX INFO: renamed from: j */
    protected void mo21632j(InterfaceC4934r interfaceC4934r) {
        m21627e().getDrawingRect(m21629g());
        if (m21629g().isEmpty()) {
            if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
                AbstractC1026a.m3951b("VirtualViewContainerStateClassic:updateModes", "scrollView visibleRect is empty");
                return;
            }
            return;
        }
        m21626d().set(m21629g());
        m21626d().inset((int) (((double) (-m21626d().width())) * m21625c()), (int) (((double) (-m21626d().height())) * m21625c()));
        for (InterfaceC4934r interfaceC4934r2 : interfaceC4934r != null ? CollectionsKt.m34519e(interfaceC4934r) : CollectionsKt.m34270X0(mo21628f())) {
            Rect containerRelativeRect = interfaceC4934r2.getContainerRelativeRect();
            EnumC8591a enumC8591a = EnumC8591a.Hidden;
            Rect rectM21624b = m21624b();
            if (AbstractC4936t.m21621b(containerRelativeRect, m21629g())) {
                rectM21624b = m21629g();
                enumC8591a = EnumC8591a.Visible;
            } else if (AbstractC4936t.m21621b(containerRelativeRect, m21626d())) {
                enumC8591a = EnumC8591a.Prerender;
                rectM21624b = m21626d();
            }
            interfaceC4934r2.mo21619b(enumC8591a, rectM21624b);
            if (AbstractC4936t.m21620a() && C1212b.m4527B()) {
                AbstractC1026a.m3951b("VirtualViewContainerStateClassic:updateModes", "virtualView=" + interfaceC4934r2.getVirtualViewID() + " mode=" + enumC8591a + "  rect=" + containerRelativeRect + " thresholdRect=" + rectM21624b);
            }
        }
    }
}
