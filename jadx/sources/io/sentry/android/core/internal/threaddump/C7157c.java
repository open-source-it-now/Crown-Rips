package io.sentry.android.core.internal.threaddump;

import io.sentry.C6919A3;
import io.sentry.C7432g3;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.android.core.internal.util.AbstractC7194s;
import io.sentry.protocol.C7537B;
import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.DebugImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.android.core.internal.threaddump.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7157c {

    /* JADX INFO: renamed from: f */
    private static final Pattern f28199f = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");

    /* JADX INFO: renamed from: g */
    private static final Pattern f28200g = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");

    /* JADX INFO: renamed from: h */
    private static final Pattern f28201h = Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");

    /* JADX INFO: renamed from: i */
    private static final Pattern f28202i = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");

    /* JADX INFO: renamed from: j */
    private static final Pattern f28203j = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");

    /* JADX INFO: renamed from: k */
    private static final Pattern f28204k = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: l */
    private static final Pattern f28205l = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: m */
    private static final Pattern f28206m = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: n */
    private static final Pattern f28207n = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* JADX INFO: renamed from: o */
    private static final Pattern f28208o = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");

    /* JADX INFO: renamed from: p */
    private static final Pattern f28209p = Pattern.compile(" *- waiting to lock an unknown object");

    /* JADX INFO: renamed from: q */
    private static final Pattern f28210q = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28211a;

    /* JADX INFO: renamed from: b */
    private final boolean f28212b;

    /* JADX INFO: renamed from: c */
    private final C6919A3 f28213c;

    /* JADX INFO: renamed from: d */
    private final Map f28214d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final List f28215e = new ArrayList();

    public C7157c(C7725w3 c7725w3, boolean z10) {
        this.f28211a = c7725w3;
        this.f28212b = z10;
        this.f28213c = new C6919A3(c7725w3);
    }

    /* JADX INFO: renamed from: a */
    private void m31205a(C7539D c7539d, C7432g3 c7432g3) {
        Map mapM32602k = c7539d.m32602k();
        if (mapM32602k == null) {
            mapM32602k = new HashMap();
        }
        C7432g3 c7432g4 = (C7432g3) mapM32602k.get(c7432g3.m32227f());
        if (c7432g4 != null) {
            c7432g4.m32233l(Math.max(c7432g4.m32228g(), c7432g3.m32228g()));
        } else {
            mapM32602k.put(c7432g3.m32227f(), new C7432g3(c7432g3));
        }
        c7539d.m32611t(mapM32602k);
    }

    /* JADX INFO: renamed from: c */
    private Integer m31206c(Matcher matcher, int i10, Integer num) {
        String strGroup = matcher.group(i10);
        return (strGroup == null || strGroup.length() == 0) ? num : Integer.valueOf(Integer.parseInt(strGroup));
    }

    /* JADX INFO: renamed from: d */
    private Long m31207d(Matcher matcher, int i10, Long l10) {
        String strGroup = matcher.group(i10);
        return (strGroup == null || strGroup.length() == 0) ? l10 : Long.valueOf(Long.parseLong(strGroup));
    }

    /* JADX INFO: renamed from: f */
    private Integer m31208f(Matcher matcher, int i10, Integer num) {
        String strGroup = matcher.group(i10);
        if (strGroup != null && strGroup.length() != 0) {
            int i11 = Integer.parseInt(strGroup);
            Integer numValueOf = Integer.valueOf(i11);
            if (i11 >= 0) {
                return numValueOf;
            }
        }
        return num;
    }

    /* JADX INFO: renamed from: g */
    private boolean m31209g(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX INFO: renamed from: i */
    private C7538C m31210i(C7156b c7156b, C7539D c7539d) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f28201h.matcher("");
        Matcher matcher2 = f28202i.matcher("");
        Matcher matcher3 = f28203j.matcher("");
        Matcher matcher4 = f28204k.matcher("");
        Matcher matcher5 = f28206m.matcher("");
        Matcher matcher6 = f28205l.matcher("");
        Matcher matcher7 = f28208o.matcher("");
        Matcher matcher8 = f28207n.matcher("");
        Matcher matcher9 = f28209p.matcher("");
        Matcher matcher10 = f28210q.matcher("");
        C7537B c7537b = null;
        while (c7156b.m31202a()) {
            C7155a c7155aM31203b = c7156b.m31203b();
            if (c7155aM31203b == null) {
                this.f28211a.getLogger().mo30530c(EnumC7422f3.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                break;
            }
            String str = c7155aM31203b.f28194b;
            matcher10 = matcher10;
            if (m31209g(matcher2, str)) {
                c7537b = new C7537B();
                String str2 = String.format("%s.%s", matcher2.group(1), matcher2.group(2));
                c7537b.m32568D(str2);
                c7537b.m32576y(matcher2.group(3));
                c7537b.m32575x(matcher2.group(4));
                c7537b.m32566B(m31208f(matcher2, 5, null));
                c7537b.m32577z(this.f28213c.m30243b(str2));
                arrayList.add(c7537b);
                matcher2 = matcher2;
            } else {
                if (m31209g(matcher, str)) {
                    C7537B c7537b2 = new C7537B();
                    c7537b2.m32570F(matcher.group(3));
                    c7537b2.m32576y(matcher.group(6));
                    c7537b2.m32566B(m31206c(matcher, 7, null));
                    c7537b2.m32565A("0x" + matcher.group(2));
                    c7537b2.m32571G("native");
                    String strGroup = matcher.group(8);
                    String strM31327a = strGroup == null ? null : AbstractC7194s.m31327a(strGroup);
                    if (strM31327a != null) {
                        if (!this.f28214d.containsKey(strM31327a)) {
                            DebugImage debugImage = new DebugImage();
                            debugImage.setDebugId(strM31327a);
                            debugImage.setType("elf");
                            debugImage.setCodeFile(matcher.group(4));
                            debugImage.setCodeId(strGroup);
                            this.f28214d.put(strM31327a, debugImage);
                        }
                        c7537b2.m32574w("rel:" + strM31327a);
                    } else {
                        matcher2 = matcher2;
                    }
                    arrayList.add(c7537b2);
                    c7537b = null;
                } else {
                    matcher2 = matcher2;
                    if (m31209g(matcher3, str)) {
                        c7537b = new C7537B();
                        String str3 = String.format("%s.%s", matcher3.group(1), matcher3.group(2));
                        c7537b.m32568D(str3);
                        c7537b.m32576y(matcher3.group(3));
                        c7537b.m32577z(this.f28213c.m30243b(str3));
                        c7537b.m32569E(Boolean.TRUE);
                        arrayList.add(c7537b);
                    } else if (m31209g(matcher4, str)) {
                        if (c7537b != null) {
                            C7432g3 c7432g3 = new C7432g3();
                            c7432g3.m32233l(1);
                            c7432g3.m32229h(matcher4.group(1));
                            c7432g3.m32231j(matcher4.group(2));
                            c7432g3.m32230i(matcher4.group(3));
                            c7537b.m32567C(c7432g3);
                            m31205a(c7539d, c7432g3);
                        }
                    } else if (m31209g(matcher5, str)) {
                        if (c7537b != null) {
                            C7432g3 c7432g4 = new C7432g3();
                            c7432g4.m32233l(2);
                            c7432g4.m32229h(matcher5.group(1));
                            c7432g4.m32231j(matcher5.group(2));
                            c7432g4.m32230i(matcher5.group(3));
                            c7537b.m32567C(c7432g4);
                            m31205a(c7539d, c7432g4);
                        }
                    } else if (!m31209g(matcher6, str)) {
                        if (!m31209g(matcher7, str)) {
                            if (!m31209g(matcher8, str)) {
                                if (!m31209g(matcher9, str)) {
                                    if (str.length() == 0) {
                                        break;
                                    }
                                    matcher10 = matcher10;
                                    if (m31209g(matcher10, str)) {
                                        break;
                                    }
                                } else if (c7537b != null) {
                                    C7432g3 c7432g5 = new C7432g3();
                                    c7432g5.m32233l(8);
                                    c7537b.m32567C(c7432g5);
                                    m31205a(c7539d, c7432g5);
                                }
                            } else if (c7537b != null) {
                                C7432g3 c7432g6 = new C7432g3();
                                c7432g6.m32233l(8);
                                c7432g6.m32229h(matcher8.group(1));
                                c7432g6.m32231j(matcher8.group(2));
                                c7432g6.m32230i(matcher8.group(3));
                                c7537b.m32567C(c7432g6);
                                m31205a(c7539d, c7432g6);
                            }
                        } else if (c7537b != null) {
                            C7432g3 c7432g7 = new C7432g3();
                            c7432g7.m32233l(8);
                            c7432g7.m32229h(matcher7.group(1));
                            c7432g7.m32231j(matcher7.group(2));
                            c7432g7.m32230i(matcher7.group(3));
                            c7432g7.m32232k(m31207d(matcher7, 4, null));
                            c7537b.m32567C(c7432g7);
                            m31205a(c7539d, c7432g7);
                        }
                        matcher10 = matcher10;
                    } else if (c7537b != null) {
                        C7432g3 c7432g8 = new C7432g3();
                        c7432g8.m32233l(4);
                        c7432g8.m32229h(matcher6.group(1));
                        c7432g8.m32231j(matcher6.group(2));
                        c7432g8.m32230i(matcher6.group(3));
                        c7537b.m32567C(c7432g8);
                        m31205a(c7539d, c7432g8);
                    }
                }
                matcher2 = matcher2;
            }
            matcher2 = matcher2;
        }
        Collections.reverse(arrayList);
        C7538C c7538c = new C7538C(arrayList);
        c7538c.m32587i(Boolean.TRUE);
        return c7538c;
    }

    /* JADX INFO: renamed from: j */
    private C7539D m31211j(C7156b c7156b) {
        C7539D c7539d = new C7539D();
        Matcher matcher = f28199f.matcher("");
        Matcher matcher2 = f28200g.matcher("");
        if (!c7156b.m31202a()) {
            return null;
        }
        C7155a c7155aM31203b = c7156b.m31203b();
        boolean z10 = false;
        if (c7155aM31203b == null) {
            this.f28211a.getLogger().mo30530c(EnumC7422f3.WARNING, "Internal error while parsing thread dump.", new Object[0]);
            return null;
        }
        if (m31209g(matcher, c7155aM31203b.f28194b)) {
            Long lM31207d = m31207d(matcher, 4, null);
            if (lM31207d == null) {
                this.f28211a.getLogger().mo30530c(EnumC7422f3.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            c7539d.m32612u(lM31207d);
            c7539d.m32614w(matcher.group(1));
            String strGroup = matcher.group(5);
            if (strGroup != null) {
                if (strGroup.contains(" ")) {
                    c7539d.m32617z(strGroup.substring(0, strGroup.indexOf(32)));
                } else {
                    c7539d.m32617z(strGroup);
                }
            }
        } else if (m31209g(matcher2, c7155aM31203b.f28194b)) {
            Long lM31207d2 = m31207d(matcher2, 3, null);
            if (lM31207d2 == null) {
                this.f28211a.getLogger().mo30530c(EnumC7422f3.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            c7539d.m32612u(lM31207d2);
            c7539d.m32614w(matcher2.group(1));
        }
        String strM32604m = c7539d.m32604m();
        if (strM32604m != null) {
            boolean zEquals = strM32604m.equals("main");
            c7539d.m32613v(Boolean.valueOf(zEquals));
            c7539d.m32608q(Boolean.valueOf(zEquals));
            if (zEquals && !this.f28212b) {
                z10 = true;
            }
            c7539d.m32609r(Boolean.valueOf(z10));
        }
        c7539d.m32616y(m31210i(c7156b, c7539d));
        return c7539d;
    }

    /* JADX INFO: renamed from: b */
    public List m31212b() {
        return new ArrayList(this.f28214d.values());
    }

    /* JADX INFO: renamed from: e */
    public List m31213e() {
        return this.f28215e;
    }

    /* JADX INFO: renamed from: h */
    public void m31214h(C7156b c7156b) {
        Matcher matcher = f28199f.matcher("");
        Matcher matcher2 = f28200g.matcher("");
        while (c7156b.m31202a()) {
            C7155a c7155aM31203b = c7156b.m31203b();
            if (c7155aM31203b == null) {
                this.f28211a.getLogger().mo30530c(EnumC7422f3.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                return;
            }
            String str = c7155aM31203b.f28194b;
            if (m31209g(matcher, str) || m31209g(matcher2, str)) {
                c7156b.m31204d();
                C7539D c7539dM31211j = m31211j(c7156b);
                if (c7539dM31211j != null) {
                    this.f28215e.add(c7539dM31211j);
                }
            }
        }
    }
}
