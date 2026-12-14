package com.facebook.react.uimanager;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.internal.http2.Settings;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p353d3.AbstractC6007a;
import p381f4.C6472t;
import p381f4.C6473u;

/* JADX INFO: renamed from: com.facebook.react.uimanager.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4870s {

    /* JADX INFO: renamed from: j */
    private static final int[] f19341j = {0, 0};

    /* JADX INFO: renamed from: k */
    private static final Rect f19342k = new Rect(0, 0, 1, 1);

    /* JADX INFO: renamed from: a */
    private Map f19343a;

    /* JADX INFO: renamed from: b */
    private Map f19344b;

    /* JADX INFO: renamed from: i */
    private final ViewGroup f19351i;

    /* JADX INFO: renamed from: d */
    private final Set f19346d = new HashSet();

    /* JADX INFO: renamed from: e */
    private int f19347e = -1;

    /* JADX INFO: renamed from: f */
    private int f19348f = -1;

    /* JADX INFO: renamed from: g */
    private int f19349g = 0;

    /* JADX INFO: renamed from: h */
    private int f19350h = 0;

    /* JADX INFO: renamed from: c */
    private Map f19345c = new HashMap();

    public C4870s(ViewGroup viewGroup) {
        this.f19351i = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    private MotionEvent m21213a(View view, MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr = new int[2];
        this.f19351i.getLocationOnScreen(iArr);
        motionEventObtain.setLocation(motionEvent.getRawX() - iArr[0], motionEvent.getRawY() - iArr[1]);
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: b */
    private C6472t.b m21214b(int i10, MotionEvent motionEvent) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        for (int i11 = 0; i11 < motionEvent.getPointerCount(); i11++) {
            float[] fArr = new float[2];
            float[] fArr2 = {motionEvent.getX(i11), motionEvent.getY(i11)};
            List listM21064b = C4832Y.m21064b(fArr2[0], fArr2[1], this.f19351i, fArr);
            int pointerId = motionEvent.getPointerId(i11);
            map.put(Integer.valueOf(pointerId), fArr);
            map2.put(Integer.valueOf(pointerId), listM21064b);
            map3.put(Integer.valueOf(pointerId), fArr2);
            map4.put(Integer.valueOf(pointerId), m21217e(fArr2));
        }
        return new C6472t.b(this.f19348f, i10, this.f19350h, C4837b0.m21113f(this.f19351i), map, map2, map3, map4, this.f19346d);
    }

    /* JADX INFO: renamed from: c */
    private void m21215c(View view, C6472t.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        AbstractC6007a.m25536b(this.f19347e == -1, "Expected to not have already sent a cancel for this gesture");
        List list = (List) bVar.m27535c().get(Integer.valueOf(bVar.m27533a()));
        if (list.isEmpty() || view == null) {
            return;
        }
        if (m21224m(list, C6473u.a.CANCEL, C6473u.a.CANCEL_CAPTURE)) {
            int iM21075b = ((C4832Y.b) list.get(0)).m21075b();
            Rect rectM21220h = m21220h(view);
            ((EventDispatcher) AbstractC6007a.m25537c(eventDispatcher)).mo21136b(C6472t.m27522H("topPointerCancel", iM21075b, m21225n(bVar, rectM21220h.left, rectM21220h.top), motionEvent));
        }
        m21223l();
        this.f19348f = -1;
    }

    /* JADX INFO: renamed from: d */
    private static void m21216d(String str, C6472t.b bVar, MotionEvent motionEvent, List list, EventDispatcher eventDispatcher) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eventDispatcher.mo21136b(C6472t.m27522H(str, ((C4832Y.b) it.next()).m21075b(), bVar, motionEvent));
        }
    }

    /* JADX INFO: renamed from: e */
    private float[] m21217e(float[] fArr) {
        ViewGroup viewGroup = this.f19351i;
        int[] iArr = f19341j;
        viewGroup.getLocationOnScreen(iArr);
        return new float[]{fArr[0] + iArr[0], fArr[1] + iArr[1]};
    }

    /* JADX INFO: renamed from: f */
    private static List m21218f(List list, C6473u.a aVar, C6473u.a aVar2, boolean z10) {
        ArrayList arrayList = new ArrayList(list);
        if (!z10) {
            boolean z11 = false;
            for (int size = list.size() - 1; size >= 0; size--) {
                View viewM21074a = ((C4832Y.b) list.get(size)).m21074a();
                if (!z11 && !C6473u.m27551h(viewM21074a, aVar2) && !C6473u.m27551h(viewM21074a, aVar)) {
                    arrayList.remove(size);
                } else if (!z11 && C6473u.m27551h(viewM21074a, aVar2)) {
                    z11 = true;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private static List m21219g(List list, List list2) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list2.isEmpty()) {
            return new ArrayList();
        }
        HashSet hashSet = new HashSet(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C4832Y.b bVar = (C4832Y.b) it.next();
            if (hashSet.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private Rect m21220h(View view) {
        Rect rect = f19342k;
        rect.set(0, 0, 1, 1);
        if (view.getRootView() != this.f19351i.getRootView()) {
            return rect;
        }
        this.f19351i.offsetDescendantRectToMyCoords(view, rect);
        return rect;
    }

    /* JADX INFO: renamed from: i */
    private short m21221i() {
        return (short) (this.f19349g & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
    }

    /* JADX INFO: renamed from: j */
    private void m21222j(int i10, C6472t.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int iM27533a = bVar.m27533a();
        List arrayList = i10 != -1 ? (List) bVar.m27535c().get(Integer.valueOf(iM27533a)) : new ArrayList();
        Map map = this.f19343a;
        List arrayList2 = (map == null || !map.containsKey(Integer.valueOf(iM27533a))) ? new ArrayList() : (List) this.f19343a.get(Integer.valueOf(iM27533a));
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        while (i11 < Math.min(arrayList.size(), arrayList2.size()) && ((C4832Y.b) arrayList.get((arrayList.size() - 1) - i11)).equals(arrayList2.get((arrayList2.size() - 1) - i11))) {
            View viewM21074a = ((C4832Y.b) arrayList.get((arrayList.size() - 1) - i11)).m21074a();
            if (!z10 && C6473u.m27551h(viewM21074a, C6473u.a.ENTER_CAPTURE)) {
                z10 = true;
            }
            if (!z11 && C6473u.m27551h(viewM21074a, C6473u.a.LEAVE_CAPTURE)) {
                z11 = true;
            }
            i11++;
        }
        if (i11 < Math.max(arrayList.size(), arrayList2.size())) {
            m21223l();
            if (arrayList2.size() > 0) {
                int iM21075b = ((C4832Y.b) arrayList2.get(0)).m21075b();
                if (m21224m(arrayList2, C6473u.a.OUT, C6473u.a.OUT_CAPTURE)) {
                    eventDispatcher.mo21136b(C6472t.m27522H("topPointerOut", iM21075b, bVar, motionEvent));
                }
                List listM21218f = m21218f(arrayList2.subList(0, arrayList2.size() - i11), C6473u.a.LEAVE, C6473u.a.LEAVE_CAPTURE, z11);
                if (listM21218f.size() > 0) {
                    m21216d("topPointerLeave", bVar, motionEvent, listM21218f, eventDispatcher);
                }
            }
            if (m21224m(arrayList, C6473u.a.OVER, C6473u.a.OVER_CAPTURE)) {
                eventDispatcher.mo21136b(C6472t.m27522H("topPointerOver", i10, bVar, motionEvent));
            }
            List listM21218f2 = m21218f(arrayList.subList(0, arrayList.size() - i11), C6473u.a.ENTER, C6473u.a.ENTER_CAPTURE, z10);
            if (listM21218f2.size() > 0) {
                Collections.reverse(listM21218f2);
                m21216d("topPointerEnter", bVar, motionEvent, listM21218f2, eventDispatcher);
            }
        }
        HashMap map2 = new HashMap(bVar.m27535c());
        if (i10 == -1) {
            map2.remove(Integer.valueOf(iM27533a));
        }
        this.f19343a = map2;
    }

    /* JADX INFO: renamed from: l */
    private void m21223l() {
        this.f19349g = (this.f19349g + 1) % Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m21224m(List list, C6473u.a aVar, C6473u.a aVar2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4832Y.b bVar = (C4832Y.b) it.next();
            if (C6473u.m27551h(bVar.m21074a(), aVar) || C6473u.m27551h(bVar.m21074a(), aVar2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    private C6472t.b m21225n(C6472t.b bVar, float f10, float f11) {
        HashMap map = new HashMap(bVar.m27540h());
        HashMap map2 = new HashMap(bVar.m27534b());
        HashMap map3 = new HashMap(bVar.m27542j());
        float[] fArr = {f10, f11};
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((Map.Entry) it.next()).setValue(fArr);
        }
        float[] fArr2 = {0.0f, 0.0f};
        Iterator it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            ((Map.Entry) it2.next()).setValue(fArr2);
        }
        float[] fArrM21217e = m21217e(fArr);
        Iterator it3 = map3.entrySet().iterator();
        while (it3.hasNext()) {
            ((Map.Entry) it3.next()).setValue(fArrM21217e);
        }
        return new C6472t.b(bVar.m27541i(), bVar.m27533a(), bVar.m27539g(), bVar.m27543k(), map, new HashMap(bVar.m27535c()), map2, map3, new HashSet(bVar.m27538f()));
    }

    /* JADX INFO: renamed from: q */
    private void m21226q(int i10, C6472t.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        List list = (List) bVar.m27535c().get(Integer.valueOf(bVar.m27533a()));
        m21223l();
        if (!this.f19346d.contains(Integer.valueOf(bVar.m27533a()))) {
            if (m21224m(list, C6473u.a.OVER, C6473u.a.OVER_CAPTURE)) {
                eventDispatcher.mo21136b(C6472t.m27522H("topPointerOver", i10, bVar, motionEvent));
            }
            List listM21218f = m21218f(list, C6473u.a.ENTER, C6473u.a.ENTER_CAPTURE, false);
            Collections.reverse(listM21218f);
            m21216d("topPointerEnter", bVar, motionEvent, listM21218f, eventDispatcher);
        }
        if (m21224m(list, C6473u.a.CLICK, C6473u.a.CLICK_CAPTURE)) {
            this.f19345c.put(Integer.valueOf(bVar.m27533a()), new ArrayList(list));
        }
        if (m21224m(list, C6473u.a.DOWN, C6473u.a.DOWN_CAPTURE)) {
            eventDispatcher.mo21136b(C6472t.m27523I("topPointerDown", i10, bVar, motionEvent, C1212b.m4544c() ? bVar.m27537e() : null));
        }
    }

    /* JADX INFO: renamed from: r */
    private void m21227r(int i10, C6472t.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (m21224m((List) bVar.m27535c().get(Integer.valueOf(bVar.m27533a())), C6473u.a.MOVE, C6473u.a.MOVE_CAPTURE)) {
            eventDispatcher.mo21136b(C6472t.m27524J("topPointerMove", i10, bVar, motionEvent, m21221i()));
        }
    }

    /* JADX INFO: renamed from: s */
    private void m21228s(int i10, C6472t.b bVar, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int iM27533a = bVar.m27533a();
        List list = (List) bVar.m27535c().get(Integer.valueOf(iM27533a));
        if (m21224m(list, C6473u.a.UP, C6473u.a.UP_CAPTURE)) {
            eventDispatcher.mo21136b(C6472t.m27523I("topPointerUp", i10, bVar, motionEvent, C1212b.m4544c() ? bVar.m27537e() : null));
        }
        if (!this.f19346d.contains(Integer.valueOf(iM27533a))) {
            if (m21224m(list, C6473u.a.OUT, C6473u.a.OUT_CAPTURE)) {
                eventDispatcher.mo21136b(C6472t.m27522H("topPointerOut", i10, bVar, motionEvent));
            }
            m21216d("topPointerLeave", bVar, motionEvent, m21218f(list, C6473u.a.LEAVE, C6473u.a.LEAVE_CAPTURE, false), eventDispatcher);
        }
        List list2 = (List) this.f19345c.remove(Integer.valueOf(iM27533a));
        if (list2 != null && m21224m(list, C6473u.a.CLICK, C6473u.a.CLICK_CAPTURE)) {
            List listM21219g = m21219g(list2, list);
            if (!listM21219g.isEmpty()) {
                eventDispatcher.mo21136b(C6472t.m27522H("topClick", ((C4832Y.b) listM21219g.get(0)).m21075b(), bVar, motionEvent));
            }
        }
        if (motionEvent.getActionMasked() == 1) {
            this.f19348f = -1;
        }
        this.f19346d.remove(Integer.valueOf(iM27533a));
    }

    /* JADX INFO: renamed from: t */
    private static boolean m21229t(float[] fArr, float[] fArr2) {
        return Math.abs(fArr2[0] - fArr[0]) > 0.1f || Math.abs(fArr2[1] - fArr[1]) > 0.1f;
    }

    /* JADX INFO: renamed from: k */
    public void m21230k(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z10) {
        int iM21075b;
        View viewM21074a;
        if (this.f19347e != -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 10 || motionEvent.getButtonState() == 0) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (actionMasked == 0) {
                this.f19348f = motionEvent.getPointerId(0);
            } else if (actionMasked == 7) {
                this.f19346d.add(Integer.valueOf(pointerId));
            }
            C6472t.b bVarM21214b = m21214b(pointerId, motionEvent);
            boolean z11 = z10 && actionMasked == 10;
            if (z11) {
                Map map = this.f19343a;
                List list = map != null ? (List) map.get(Integer.valueOf(bVarM21214b.m27533a())) : null;
                if (list == null || list.isEmpty()) {
                    return;
                }
                C4832Y.b bVar = (C4832Y.b) list.get(list.size() - 1);
                iM21075b = bVar.m21075b();
                viewM21074a = bVar.m21074a();
                bVarM21214b.m27535c().put(Integer.valueOf(pointerId), new ArrayList());
            } else {
                List list2 = (List) bVarM21214b.m27535c().get(Integer.valueOf(pointerId));
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                C4832Y.b bVar2 = (C4832Y.b) list2.get(0);
                iM21075b = bVar2.m21075b();
                viewM21074a = bVar2.m21074a();
            }
            m21222j(iM21075b, bVarM21214b, motionEvent, eventDispatcher);
            switch (actionMasked) {
                case 0:
                case 5:
                    m21226q(iM21075b, bVarM21214b, motionEvent, eventDispatcher);
                    break;
                case 1:
                case 6:
                    m21223l();
                    m21228s(iM21075b, bVarM21214b, motionEvent, eventDispatcher);
                    break;
                case 2:
                    m21227r(iM21075b, bVarM21214b, motionEvent, eventDispatcher);
                    break;
                case 3:
                    m21215c(viewM21074a, bVarM21214b, motionEvent, eventDispatcher);
                    m21222j(-1, bVarM21214b, motionEvent, eventDispatcher);
                    break;
                case 4:
                case 8:
                default:
                    AbstractC1026a.m3944F("ReactNative", "Motion Event was ignored. Action=" + actionMasked + " Target=" + iM21075b);
                    return;
                case 7:
                    float[] fArr = (float[]) bVarM21214b.m27534b().get(Integer.valueOf(pointerId));
                    Map map2 = this.f19344b;
                    if (!m21229t(fArr, (map2 == null || !map2.containsKey(Integer.valueOf(pointerId))) ? new float[]{0.0f, 0.0f} : (float[]) this.f19344b.get(Integer.valueOf(pointerId)))) {
                        return;
                    } else {
                        m21227r(iM21075b, bVarM21214b, motionEvent, eventDispatcher);
                    }
                    break;
                case 9:
                    return;
                case 10:
                    if (z11) {
                        m21227r(iM21075b, bVarM21214b, motionEvent, eventDispatcher);
                    }
                    break;
            }
            this.f19344b = new HashMap(bVarM21214b.m27534b());
            this.f19350h = motionEvent.getButtonState();
            this.f19346d.retainAll(this.f19344b.keySet());
        }
    }

    /* JADX INFO: renamed from: o */
    public void m21231o() {
        this.f19347e = -1;
    }

    /* JADX INFO: renamed from: p */
    public void m21232p(View view, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.f19347e != -1 || view == null) {
            return;
        }
        MotionEvent motionEventM21213a = m21213a(view, motionEvent);
        motionEventM21213a.setAction(3);
        m21230k(motionEventM21213a, eventDispatcher, false);
        this.f19347e = view.getId();
    }
}
