package yc2;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.chatting.monitor.ChatFeedMonitor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.wl2;

/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f433709a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f433710b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f433711c;

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f433712d;

    /* renamed from: i, reason: collision with root package name */
    public boolean f433717i;

    /* renamed from: m, reason: collision with root package name */
    public final Method f433721m;

    /* renamed from: n, reason: collision with root package name */
    public final Method f433722n;

    /* renamed from: o, reason: collision with root package name */
    public final Method f433723o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f433724p;

    /* renamed from: q, reason: collision with root package name */
    public final y f433725q;

    /* renamed from: r, reason: collision with root package name */
    public final z f433726r;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f433713e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f433714f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f433715g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f433716h = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public u1 f433718j = u1.f434586f;

    /* renamed from: k, reason: collision with root package name */
    public String f433719k = "";

    /* renamed from: l, reason: collision with root package name */
    public final String[] f433720l = {"61", "temp_6"};

    public a0(v0 v0Var) throws NoSuchMethodException, SecurityException {
        this.f433709a = v0Var;
        try {
            ChatFeedMonitor chatFeedMonitor = ChatFeedMonitor.INSTANCE;
            Class cls = Integer.TYPE;
            Method declaredMethod = ChatFeedMonitor.class.getDeclaredMethod("monitor", View.class, Object.class, cls, cls);
            kotlin.jvm.internal.o.f(declaredMethod, "getDeclaredMethod(...)");
            this.f433721m = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = ChatFeedMonitor.class.getDeclaredMethod("registerListener", jy1.e.class);
            kotlin.jvm.internal.o.f(declaredMethod2, "getDeclaredMethod(...)");
            this.f433722n = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = ChatFeedMonitor.class.getDeclaredMethod("unregisterListener", jy1.e.class);
            kotlin.jvm.internal.o.f(declaredMethod3, "getDeclaredMethod(...)");
            this.f433723o = declaredMethod3;
            declaredMethod3.setAccessible(true);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.HellFeedSingleExposure", "init crash: " + e16.getMessage(), null);
        }
        this.f433725q = new y(this);
        this.f433726r = new z(this);
    }

    public final void a() {
        HashMap map = this.f433714f;
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                kotlin.jvm.internal.o.f(value, "<get-value>(...)");
                v0 v0Var = this.f433709a;
            }
        }
    }

    public final void b() {
        HashMap map = this.f433714f;
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                kotlin.jvm.internal.o.f(value, "<get-value>(...)");
                d0 d0Var = (d0) value;
                v0 v0Var = this.f433709a;
                if (v0Var != null) {
                    ((b) v0Var).a(d0Var, true);
                }
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void c(com.tencent.mm.view.recyclerview.WxRecyclerAdapter r86, androidx.recyclerview.widget.LinearLayoutManager r87, yc2.u1 r88, java.lang.String r89) {
        /*
            Method dump skipped, instructions count: 1875
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.a0.c(com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.LinearLayoutManager, yc2.u1, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(pp2.q4 q4Var, LinearLayoutManager linearLayoutManager, u1 u1Var, String str) {
        int i16;
        String username;
        String str2;
        String nickname;
        int iW = linearLayoutManager.w();
        int iY = linearLayoutManager.y();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = ((com.tencent.mm.plugin.finder.search.q) q4Var).f118379e.f118080w;
        int i17 = 1;
        boolean z16 = !arrayList2.isEmpty();
        v0 v0Var = this.f433709a;
        HashMap map = this.f433716h;
        if (z16 && iW <= iY) {
            while (true) {
                if (linearLayoutManager.findViewByPosition(iW) != null && arrayList2.size() > iW) {
                    Object obj = arrayList2.get(iW);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    wl2 wl2Var = (wl2) obj;
                    FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
                    String str3 = "";
                    if (finderContact == null || (username = finderContact.getUsername()) == null) {
                        i16 = i17;
                    } else {
                        if (map.containsKey(username)) {
                            i16 = i17;
                            str2 = username;
                        } else {
                            FinderContact finderContact2 = (FinderContact) wl2Var.getCustom(0);
                            int i18 = (finderContact2 == null || finderContact2.getLiveStatus() != i17) ? 0 : i17;
                            FinderContact finderContact3 = (FinderContact) wl2Var.getCustom(0);
                            str2 = username;
                            f0 f0Var = new f0(wl2Var, iW, username, u1Var, str, i18, (finderContact3 == null || (nickname = finderContact3.getNickname()) == null) ? "" : nickname);
                            map.put(str2, f0Var);
                            if (v0Var != null) {
                                i16 = 1;
                                ((b) v0Var).b(f0Var, true);
                            } else {
                                i16 = 1;
                            }
                        }
                        str3 = str2;
                    }
                    arrayList.add(str3);
                } else {
                    i16 = i17;
                }
                if (iW == iY) {
                    break;
                }
                iW++;
                i17 = i16;
            }
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            Map.Entry entry = (Map.Entry) next;
            if (!arrayList.contains(entry.getKey())) {
                it.remove();
                if (v0Var != null) {
                    Object value = entry.getValue();
                    kotlin.jvm.internal.o.f(value, "<get-value>(...)");
                }
            }
        }
        arrayList.clear();
    }
}
