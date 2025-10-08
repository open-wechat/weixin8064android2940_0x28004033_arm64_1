package ya2;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.n7;
import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import org.json.JSONException;
import ph5.c0;
import ph5.d0;
import qb2.dd;
import qb2.e4;
import wq4.na4;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public abstract class n implements View.OnClickListener {

    /* renamed from: d */
    public final View f433409d;

    /* renamed from: e */
    public final tb2.e f433410e;

    /* renamed from: f */
    public final n92.e f433411f;

    /* renamed from: g */
    public final String f433412g;

    /* renamed from: h */
    public final oh5.g f433413h;

    /* renamed from: i */
    public final RecyclerView f433414i;

    /* renamed from: m */
    public final TextView f433415m;

    /* renamed from: n */
    public final View f433416n;

    /* renamed from: o */
    public final View f433417o;

    /* renamed from: p */
    public final View f433418p;

    /* renamed from: q */
    public final TextView f433419q;

    /* renamed from: r */
    public final ArrayList f433420r;

    /* renamed from: s */
    public final ArrayList f433421s;

    /* renamed from: t */
    public m92.m f433422t;

    public n(View root, tb2.e liveData, n92.e micUserInterface) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(micUserInterface, "micUserInterface");
        this.f433409d = root;
        this.f433410e = liveData;
        this.f433411f = micUserInterface;
        this.f433412g = j();
        this.f433413h = oh5.h.a(new m(this));
        this.f433420r = new ArrayList();
        this.f433421s = new ArrayList();
        new HashMap();
        View viewFindViewById = root.findViewById(R.id.eki);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f433414i = recyclerView;
        this.f433415m = (TextView) root.findViewById(R.id.eku);
        View viewFindViewById2 = root.findViewById(R.id.meq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f433417o = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.jjh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f433418p = viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.jjj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f433419q = (TextView) viewFindViewById4;
        this.f433416n = root.findViewById(R.id.jjc);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        viewFindViewById3.setOnClickListener(this);
    }

    public final void a(int i16, xd2.p acceptUser) {
        kotlin.jvm.internal.o.g(acceptUser, "acceptUser");
        tb2.e eVar = this.f433410e;
        boolean z16 = true;
        if (eVar != null && (!((p2) eVar.a(p2.class)).C3(true))) {
            z16 = false;
        }
        if (z16) {
            int iE = h().e(acceptUser);
            c2 adapter = h().f();
            kotlin.jvm.internal.o.g(adapter, "adapter");
            if (iE == -1 || iE >= adapter.getItemCount()) {
                return;
            }
            acceptUser.y();
            if (eVar != null) {
                ((d4) eVar.a(d4.class)).z4(acceptUser);
            }
            n92.e eVar2 = this.f433411f;
            if (eVar2 != null) {
                ((n7) eVar2).a(acceptUser);
            }
        }
    }

    public final void b(ArrayList arrayList) {
        xd2.p pVar;
        dd ddVarV0;
        List list;
        Object next;
        m2.j(this.f433412g, "closeInvalidMicApply", null);
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            xd2.p pVar2 = (xd2.p) obj;
            if (i16 >= 100) {
                m2.j(this.f433412g, "skip closeInvalidMicApply, too many wait user:" + arrayList.size(), null);
            } else {
                tb2.e eVar = this.f433410e;
                if (eVar == null || (list = ((d4) eVar.a(d4.class)).f443714w) == null) {
                    pVar = null;
                } else {
                    synchronized (list) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (x8.D0(((xd2.p) next).f422721c, pVar2.f422721c)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                    }
                    pVar = (xd2.p) next;
                }
                if (pVar == null) {
                    n92.e eVar2 = this.f433411f;
                    if (eVar2 != null) {
                        q7 q7Var = ((n7) eVar2).f107530a;
                        m2.j(q7Var.f107933q, "onCloseInvalidApplyMic " + pVar2, null);
                        if (pVar2 != null && (ddVarV0 = q7Var.V0()) != null) {
                            ((e4) ddVarV0).r(1, 2, null, pVar2.f422719a, pVar2.f422724f, null);
                        }
                    }
                } else {
                    m2.j(this.f433412g, "skip closeInvalidMicApply, " + pVar2.f422722d + " is linking mic", null);
                }
            }
            i16 = i17;
        }
    }

    public abstract pa2.j c();

    public void d() throws Resources.NotFoundException {
        View view = this.f433409d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f433414i.setVisibility(0);
        TextView textView = this.f433415m;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view2 = this.f433417o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f433416n;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f433419q.setText(this.f433409d.getContext().getResources().getString(R.string.dvt, Integer.valueOf(this.f433420r.size())));
    }

    public void e() {
        this.f433414i.setVisibility(8);
        TextView textView = this.f433415m;
        if (textView != null) {
            textView.setVisibility(0);
        }
        View view = this.f433417o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f433416n;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.f433409d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public abstract void f();

    /* JADX WARN: Removed duplicated region for block: B:63:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() {
        /*
            r14 = this;
            java.util.ArrayList r0 = r14.f433421s
            r0.clear()
            java.util.ArrayList r0 = r14.f433421s
            tb2.e r1 = r14.f433410e
            java.lang.Class<zd2.d4> r2 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r1.a(r2)
            zd2.d4 r1 = (zd2.d4) r1
            java.util.List r1 = r1.f443698o
            java.lang.String r2 = "<get-linkMicUserList>(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            monitor-enter(r1)
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb0
            r2.<init>()     // Catch: java.lang.Throwable -> Lb0
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Throwable -> Lb0
            r4 = 0
            r5 = r4
        L24:
            boolean r6 = r3.hasNext()     // Catch: java.lang.Throwable -> Lb0
            if (r6 == 0) goto L65
            java.lang.Object r6 = r3.next()     // Catch: java.lang.Throwable -> Lb0
            r7 = r6
            xd2.p r7 = (xd2.p) r7     // Catch: java.lang.Throwable -> Lb0
            long r8 = r7.f422744z     // Catch: java.lang.Throwable -> Lb0
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r9 = 1
            if (r8 <= 0) goto L52
            long r10 = nt0.kc.c()     // Catch: java.lang.Throwable -> Lb0
            long r12 = r7.f422744z     // Catch: java.lang.Throwable -> Lb0
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r8 <= 0) goto L52
            java.lang.String r8 = r7.f422719a     // Catch: java.lang.Throwable -> Lb0
            if (r8 != 0) goto L4a
            java.lang.String r8 = ""
        L4a:
            boolean r8 = r14.l(r8)     // Catch: java.lang.Throwable -> Lb0
            if (r8 != 0) goto L52
            r8 = r9
            goto L53
        L52:
            r8 = r4
        L53:
            if (r8 == 0) goto L57
            int r5 = r5 + 1
        L57:
            boolean r7 = r7.f422726h     // Catch: java.lang.Throwable -> Lb0
            if (r7 != 0) goto L5e
            if (r8 != 0) goto L5e
            goto L5f
        L5e:
            r9 = r4
        L5f:
            if (r9 == 0) goto L24
            r2.add(r6)     // Catch: java.lang.Throwable -> Lb0
            goto L24
        L65:
            monitor-exit(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = ph5.d0.q(r2, r3)
            r1.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L75:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L8a
            java.lang.Object r3 = r2.next()
            xd2.p r3 = (xd2.p) r3
            ga2.j r4 = new ga2.j
            r4.<init>(r3)
            r1.add(r4)
            goto L75
        L8a:
            r0.addAll(r1)
            java.lang.String r0 = r14.f433412g
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "fillSearchLinkUserList timeOutSize: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = " applyRealSize: "
            r1.append(r2)
            java.util.ArrayList r2 = r14.f433421s
            int r2 = r2.size()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            return
        Lb0:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ya2.n.g():void");
    }

    public final m92.m h() {
        m92.m mVar = this.f433422t;
        if (mVar != null) {
            return mVar;
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    public final pa2.j i() {
        return (pa2.j) ((oh5.n) this.f433413h).getValue();
    }

    public abstract String j();

    public final void k(int i16, xd2.p hungupUser) {
        kotlin.jvm.internal.o.g(hungupUser, "hungupUser");
        int iE = h().e(hungupUser);
        if (iE == -1 || iE >= h().b().size()) {
            return;
        }
        hungupUser.y();
        tb2.e eVar = this.f433410e;
        if (eVar != null) {
            ((d4) eVar.a(d4.class)).z4(hungupUser);
        }
        n92.e eVar2 = this.f433411f;
        if (eVar2 != null) {
            ((n7) eVar2).b(hungupUser);
        }
    }

    public final boolean l(String userId) {
        Object next;
        kotlin.jvm.internal.o.g(userId, "userId");
        List list = ((d4) this.f433410e.a(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str = ((xd2.p) next).f422719a;
                if (str == null) {
                    str = "";
                }
                if (kotlin.jvm.internal.o.b(str, userId)) {
                    break;
                }
            }
        }
        return next != null;
    }

    public void m(long j16) throws Resources.NotFoundException {
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        na4 na4Var;
        String str = this.f433412g;
        StringBuilder sb6 = new StringBuilder("notifyPanelUpdate applyList:");
        tb2.e eVar = this.f433410e;
        sb6.append(eVar != null ? ((d4) eVar.a(d4.class)).f443698o : null);
        sb6.append(" micSettingSwitchFlag:");
        tb2.e eVar2 = this.f433410e;
        sb6.append((eVar2 == null || (na4Var = ((d4) eVar2.a(d4.class)).T) == null) ? null : Long.valueOf(na4Var.f405536e));
        sb6.append(" micSetting:");
        sb6.append(j16);
        m2.j(str, sb6.toString(), null);
        tb2.e eVar3 = this.f433410e;
        if (eVar3 != null) {
            d4 d4Var = (d4) eVar3.a(d4.class);
            ArrayList arrayList5 = new ArrayList();
            k kVar = k.f433406d;
            k4 k4Var = k4.f304092a;
            if (k4Var.x2(j16)) {
                List list2 = d4Var.f443698o;
                if (list2 != null) {
                    synchronized (list2) {
                        arrayList4 = new ArrayList();
                        for (Object obj : list2) {
                            xd2.p pVar = (xd2.p) obj;
                            kotlin.jvm.internal.o.d(pVar);
                            if (((Boolean) kVar.invoke(pVar, 2)).booleanValue()) {
                                arrayList4.add(obj);
                            }
                        }
                    }
                    arrayList5.addAll(arrayList4);
                    List list3 = d4Var.f443698o;
                    if (list3 != null) {
                        list3.removeAll(arrayList4);
                    }
                    List list4 = d4Var.f443702q;
                    if (list4 != null) {
                        list4.removeAll(arrayList4);
                    }
                }
            } else if (k4Var.y2(j16)) {
                List list5 = d4Var.f443698o;
                if (list5 != null) {
                    synchronized (list5) {
                        arrayList3 = new ArrayList();
                        for (Object obj2 : list5) {
                            xd2.p pVar2 = (xd2.p) obj2;
                            kotlin.jvm.internal.o.d(pVar2);
                            if (((Boolean) kVar.invoke(pVar2, 1)).booleanValue()) {
                                arrayList3.add(obj2);
                            }
                        }
                    }
                    arrayList5.addAll(arrayList3);
                    List list6 = d4Var.f443698o;
                    if (list6 != null) {
                        list6.removeAll(arrayList3);
                    }
                    List list7 = d4Var.f443702q;
                    if (list7 != null) {
                        list7.removeAll(arrayList3);
                    }
                }
            } else if (k4Var.w2(j16)) {
                List list8 = d4Var.f443698o;
                if (list8 != null) {
                    synchronized (list8) {
                        arrayList2 = new ArrayList();
                        for (Object obj3 : list8) {
                            xd2.p pVar3 = (xd2.p) obj3;
                            kotlin.jvm.internal.o.d(pVar3);
                            if (((Boolean) kVar.invoke(pVar3, 4)).booleanValue()) {
                                arrayList2.add(obj3);
                            }
                        }
                    }
                    arrayList5.addAll(arrayList2);
                    List list9 = d4Var.f443698o;
                    if (list9 != null) {
                        list9.removeAll(arrayList2);
                    }
                    List list10 = d4Var.f443702q;
                    if (list10 != null) {
                        list10.removeAll(arrayList2);
                    }
                }
            } else if (k4Var.z2(j16) && (list = d4Var.f443698o) != null) {
                synchronized (list) {
                    arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        xd2.p pVar4 = (xd2.p) obj4;
                        kotlin.jvm.internal.o.d(pVar4);
                        if (((Boolean) kVar.invoke(pVar4, 16)).booleanValue()) {
                            arrayList.add(obj4);
                        }
                    }
                }
                arrayList5.addAll(arrayList);
                List list11 = d4Var.f443698o;
                if (list11 != null) {
                    list11.removeAll(arrayList);
                }
                List list12 = d4Var.f443702q;
                if (list12 != null) {
                    list12.removeAll(arrayList);
                }
            }
            b(arrayList5);
            f();
            ArrayList arrayList6 = this.f433420r;
            if (arrayList6 == null || arrayList6.isEmpty()) {
                e();
            } else {
                d();
                h().f().notifyDataSetChanged();
            }
            View view = i().f326145d;
            if (view != null && view.getVisibility() == 0) {
                g();
                pa2.j jVarI = i();
                ArrayList dataList = this.f433421s;
                jVarI.getClass();
                kotlin.jvm.internal.o.g(dataList, "dataList");
                ArrayList arrayList7 = jVarI.f326153l;
                arrayList7.clear();
                arrayList7.addAll(dataList);
                i().a().notifyDataSetChanged();
            }
        }
    }

    public void n() throws Resources.NotFoundException {
        String str;
        xd2.p pVar;
        StringBuilder sb6 = new StringBuilder("onBind linkMicUserList:");
        tb2.e eVar = this.f433410e;
        sb6.append(eVar != null ? ((d4) eVar.a(d4.class)).f443698o : null);
        sb6.append(' ');
        m2.j(this.f433412g, sb6.toString(), null);
        i().c();
        if (eVar != null) {
            m(((d4) eVar.a(d4.class)).T.f405535d);
            f();
            ArrayList arrayList = this.f433420r;
            if (arrayList == null || arrayList.isEmpty()) {
                e();
                return;
            }
            d();
            h().f().notifyDataSetChanged();
            LinkedList linkedList = new LinkedList();
            ArrayList<c75.c> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((c75.c) obj) instanceof ga2.k) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            for (c75.c cVar : arrayList2) {
                ga2.k kVar = cVar instanceof ga2.k ? (ga2.k) cVar : null;
                if (kVar == null || (pVar = kVar.f236972d) == null || (str = pVar.f422721c) == null) {
                    str = "";
                }
                arrayList3.add(str);
            }
            linkedList.addAll(arrayList3);
        }
    }

    public void o(boolean z16, int i16) {
        m2.j(this.f433412g, "keyboardChange show:" + z16 + " height:" + i16, null);
        pa2.j jVarI = i();
        jVarI.getClass();
        m2.j(jVarI.f326144c, "keyboardChange show:" + z16 + " height:" + i16, null);
        if (z16) {
            View view = jVarI.f326149h;
            TextView textView = jVarI.f326151j;
            if (view != null && textView != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                int marginEnd = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
                int measuredWidth = textView.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginEnd, measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart());
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new pa2.g(view));
                valueAnimatorOfInt.addListener(new pa2.h(textView));
                valueAnimatorOfInt.start();
            }
            View view2 = jVarI.f326145d;
            if (view2 != null) {
                view2.postDelayed(new pa2.f(jVarI), 100L);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator duration;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.jjh) {
            g();
            pa2.j jVarI = i();
            ArrayList dataList = this.f433421s;
            jVarI.getClass();
            kotlin.jvm.internal.o.g(dataList, "dataList");
            ArrayList arrayList2 = jVarI.f326153l;
            arrayList2.clear();
            arrayList2.addAll(dataList);
            pa2.j jVarI2 = i();
            RecyclerView recyclerView = jVarI2.f326152k;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(jVarI2.f326142a.getContext()));
            }
            RecyclerView recyclerView2 = jVarI2.f326152k;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(jVarI2.a());
            }
            jVarI2.a().notifyDataSetChanged();
            EditText editText = jVarI2.f326146e;
            if (editText != null) {
                editText.postDelayed(new pa2.i(jVarI2), 200L);
            }
            pa2.n nVar = (pa2.n) jVarI2;
            View view2 = nVar.f326145d;
            if (view2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/search/FinderLiveVisitorApplySearchWidget", "animateShowSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/search/FinderLiveVisitorApplySearchWidget", "animateShowSearchPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = nVar.f326145d;
            if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(0.0f)) != null && (listener = viewPropertyAnimatorTranslationX.setListener(null)) != null && (duration = listener.setDuration(200L)) != null) {
                duration.start();
            }
            qa2.s.b(qa2.s.f334078a, yc2.m2.f434121w, null, null, 0, 0, 30, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveBaseVisitorApplyPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void p(long j16) throws Resources.NotFoundException {
        na4 na4Var;
        na4 na4Var2;
        StringBuilder sb6 = new StringBuilder("onMicSettingChanged micSetting:[");
        tb2.e eVar = this.f433410e;
        sb6.append((eVar == null || (na4Var2 = ((d4) eVar.a(d4.class)).T) == null) ? null : Long.valueOf(na4Var2.f405535d));
        sb6.append(':');
        sb6.append((eVar == null || (na4Var = ((d4) eVar.a(d4.class)).T) == null) ? null : Long.valueOf(na4Var.f405536e));
        sb6.append(']');
        m2.j(this.f433412g, sb6.toString(), null);
        m(j16);
    }

    public void q() {
        View view = i().f326145d;
        if (view != null && view.getVisibility() == 0) {
            i().a().notifyDataSetChanged();
            return;
        }
        if (this.f433410e != null) {
            f();
            h().f().notifyDataSetChanged();
        }
        h().f().notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0099 A[EDGE_INSN: B:310:0x0099->B:214:0x0099 BREAK  A[LOOP:1: B:199:0x006f->B:313:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:313:? A[LOOP:1: B:199:0x006f->B:313:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0165 A[EDGE_INSN: B:318:0x0165->B:282:0x0165 BREAK  A[LOOP:3: B:267:0x013b->B:321:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:321:? A[LOOP:3: B:267:0x013b->B:321:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(boolean r9, xd2.p r10) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ya2.n.r(boolean, xd2.p):void");
    }
}
