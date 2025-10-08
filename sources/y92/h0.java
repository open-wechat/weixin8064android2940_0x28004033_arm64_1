package y92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.panel.FinderLiveMicModeSelectWidget$2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import tw4.u7;
import wq4.na4;
import wq4.oa4;
import zd2.d4;

/* loaded from: classes3.dex */
public class h0 implements View.OnClickListener {
    public l92.c A;
    public final ma2.b B;
    public int C;
    public final oh5.g D;
    public final la2.f E;

    /* renamed from: d */
    public final View f433031d;

    /* renamed from: e */
    public final n92.c f433032e;

    /* renamed from: f */
    public final di5.p f433033f;

    /* renamed from: g */
    public final Context f433034g;

    /* renamed from: h */
    public final View f433035h;

    /* renamed from: i */
    public final View f433036i;

    /* renamed from: m */
    public final View f433037m;

    /* renamed from: n */
    public final TextView f433038n;

    /* renamed from: o */
    public final View f433039o;

    /* renamed from: p */
    public final View f433040p;

    /* renamed from: q */
    public final TextView f433041q;

    /* renamed from: r */
    public final MMSwitchBtn f433042r;

    /* renamed from: s */
    public final RecyclerView f433043s;

    /* renamed from: t */
    public final String f433044t;

    /* renamed from: u */
    public String f433045u;

    /* renamed from: v */
    public int f433046v;

    /* renamed from: w */
    public int f433047w;

    /* renamed from: x */
    public int f433048x;

    /* renamed from: y */
    public LinkedList f433049y;

    /* renamed from: z */
    public Integer f433050z;

    public h0(View rootView, n92.c pluginAbility, di5.p notifyViewClick) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(notifyViewClick, "notifyViewClick");
        this.f433031d = rootView;
        this.f433032e = pluginAbility;
        this.f433033f = notifyViewClick;
        Context context = rootView.getContext();
        this.f433034g = context;
        this.f433035h = rootView.findViewById(R.id.kx0);
        View viewFindViewById = rootView.findViewById(R.id.juw);
        this.f433036i = viewFindViewById;
        this.f433037m = rootView.findViewById(R.id.jux);
        this.f433038n = (TextView) rootView.findViewById(R.id.juz);
        View viewFindViewById2 = rootView.findViewById(R.id.jiy);
        this.f433039o = viewFindViewById2;
        this.f433040p = rootView.findViewById(R.id.jiz);
        this.f433041q = (TextView) rootView.findViewById(R.id.jj1);
        View viewFindViewById3 = rootView.findViewById(R.id.fam);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RatioLayout ratioLayout = (RatioLayout) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.g_q);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById4;
        this.f433042r = mMSwitchBtn;
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(R.id.fa1);
        this.f433043s = recyclerView;
        String str = ((zd2.x0) pluginAbility.m().a(zd2.x0.class)).f444316p.f411178n;
        str = str == null ? "" : str;
        this.f433044t = str;
        this.f433045u = str;
        this.f433046v = 1;
        this.f433047w = 1;
        this.f433048x = 1;
        oh5.g gVarA = oh5.h.a(new g0(this));
        this.D = gVarA;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this);
        }
        kotlin.jvm.internal.o.f(context, "context");
        this.B = new ma2.b(context, pluginAbility, ratioLayout);
        la2.f fVar = new la2.f((ArrayList) ((oh5.n) gVarA).getValue(), str, new e0(this));
        this.E = fVar;
        recyclerView.setLayoutManager(new FinderLiveMicModeSelectWidget$2(context));
        recyclerView.setAdapter(fVar);
        mMSwitchBtn.setSwitchListener(new f0(this));
    }

    public final LinkedList a() {
        View view = this.f433037m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f433040p;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f433043s.setVisibility(0);
        l92.c cVar = this.A;
        if (cVar == null) {
            return null;
        }
        String str = this.f433045u;
        return this.B.b(4, cVar.f296817a, str);
    }

    public final void b(boolean z16) throws Resources.NotFoundException {
        View view = this.f433037m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f433040p;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToGrabMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f433043s.setVisibility(8);
        if (!z16) {
            this.f433045u = this.f433044t;
        }
        l92.c cVar = this.A;
        if (cVar != null) {
            int i16 = ma2.b.f303684i;
            this.B.b(3, cVar.f296817a, "");
        }
    }

    public final LinkedList c() {
        View view = this.f433037m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f433040p;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalFocusMicMode", "()Ljava/util/LinkedList;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f433043s.setVisibility(0);
        l92.c cVar = this.A;
        if (cVar == null) {
            return null;
        }
        String str = this.f433045u;
        return this.B.b(2, cVar.f296817a, str);
    }

    public final void d(boolean z16) throws Resources.NotFoundException {
        View view = this.f433037m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f433040p;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "changeToNormalMicMode", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f433043s.setVisibility(8);
        if (!z16) {
            this.f433045u = this.f433044t;
        }
        l92.c cVar = this.A;
        if (cVar != null) {
            int i16 = ma2.b.f303684i;
            this.B.b(1, cVar.f296817a, "");
        }
    }

    public final void e(boolean z16) {
        int i16;
        int i17 = this.C;
        int i18 = this.f433047w;
        if (i18 == 3) {
            Pattern pattern = ah0.v.f3296a;
            i16 = (i17 & (-65)) | 32;
        } else if (i18 != 4) {
            Pattern pattern2 = ah0.v.f3296a;
            i16 = i17 & (-33) & (-65);
        } else {
            Pattern pattern3 = ah0.v.f3296a;
            i16 = (i17 & (-33)) | 64;
        }
        this.f433033f.invoke(Boolean.valueOf(z16), Integer.valueOf(i16));
    }

    public final boolean f() {
        if (!((zd2.p2) this.f433032e.m().a(zd2.p2.class)).N3()) {
            return true;
        }
        Context context = this.f433034g;
        u7.m(context, context.getResources().getString(R.string.d8j));
        return false;
    }

    public final void g(ArrayList arrayList) {
        oh5.g gVar = this.D;
        ((ArrayList) ((oh5.n) gVar).getValue()).clear();
        ArrayList arrayList2 = (ArrayList) ((oh5.n) gVar).getValue();
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xd2.p pVar = (xd2.p) it.next();
            arrayList3.add(new la2.a(pVar, kotlin.jvm.internal.o.b(pVar.f422719a, this.f433045u), false, false, 12, null));
        }
        arrayList2.addAll(arrayList3);
        ((ArrayList) ((oh5.n) gVar).getValue()).add(0, new la2.a(new xd2.p(this.f433044t, null, null, null, 0, null, null, false, 0, null, null, 0, 0, false, null, false, 0L, null, false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2147483584, null), kotlin.jvm.internal.o.b(this.f433044t, this.f433045u), false, false, 12, null));
        la2.f fVar = this.E;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("focusSelectAdapter");
            throw null;
        }
    }

    public final void h() {
        this.f433049y = null;
        this.f433050z = null;
        ma2.b bVar = this.B;
        if (bVar != null) {
            RatioLayout ratioLayout = bVar.f303687c;
            int childCount = ratioLayout.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = ratioLayout.getChildAt(i16);
                if (childAt != null && (childAt instanceof na2.h)) {
                    ((na2.h) childAt).c();
                }
            }
        }
    }

    public final boolean i() throws JSONException {
        if (!f()) {
            return false;
        }
        ma2.b bVar = this.B;
        LinkedList linkedList = bVar.f303691g;
        if (linkedList != null) {
            LinkedList linkedList2 = ((zd2.p2) bVar.f303686b.m().a(zd2.p2.class)).f443982i;
            linkedList2.clear();
            linkedList2.addAll(linkedList);
        }
        qa2.s.b(qa2.s.f334078a, yc2.m2.f434122x, String.valueOf(this.f433048x), this.f433042r.f197967x ? "1" : "2", 0, 0, 24, null);
        return true;
    }

    public final void j(na4 micSetting, l92.c micData, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(micSetting, "micSetting");
        kotlin.jvm.internal.o.g(micData, "micData");
        this.C = i16;
        this.A = micData.a();
        l92.a aVar = (l92.a) ph5.n0.X(micData.f296817a);
        this.f433045u = aVar != null ? aVar.b() : this.f433044t;
        int i17 = micData.f296819c;
        MMSwitchBtn mMSwitchBtn = this.f433042r;
        int i18 = 2;
        boolean z16 = true;
        if (i17 != 1) {
            int i19 = 3;
            if (i17 == 2) {
                b(true);
                this.f433048x = 2;
                mMSwitchBtn.setCheck(false);
            } else if (i17 != 3) {
                d(true);
                this.f433048x = 1;
                mMSwitchBtn.setCheck(false);
                i18 = 1;
            } else {
                i19 = 4;
                l(4, a());
                this.f433048x = 2;
                mMSwitchBtn.setCheck(true);
            }
            i18 = i19;
        } else {
            l(2, c());
            mMSwitchBtn.setCheck(true);
            this.f433048x = 1;
        }
        this.f433046v = i18;
        this.f433047w = i18;
        n92.c cVar = this.f433032e;
        k(cVar.m());
        oa4 oa4Var = ((zd2.p2) cVar.m().a(zd2.p2.class)).f443985o;
        String string = oa4Var != null ? oa4Var.getString(0) : null;
        boolean z17 = string == null || string.length() == 0;
        Context context = this.f433034g;
        if (z17) {
            string = context.getResources().getString(R.string.dvj);
        }
        TextView textView = this.f433038n;
        if (textView != null) {
            textView.setText(string);
        }
        oa4 oa4Var2 = ((zd2.p2) cVar.m().a(zd2.p2.class)).f443985o;
        String string2 = oa4Var2 != null ? oa4Var2.getString(1) : null;
        if (string2 != null && string2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            string2 = context.getResources().getString(R.string.dv2);
        }
        TextView textView2 = this.f433041q;
        if (textView2 != null) {
            textView2.setText(string2);
        }
        e(false);
    }

    public final void k(tb2.e buContext) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(buContext, "buContext");
        int i16 = this.f433047w;
        if (i16 == 4 || i16 == 2) {
            List list = ((d4) buContext.a(d4.class)).f443698o;
            kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
            synchronized (list) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!((xd2.p) obj).f422726h) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = ((xd2.p) next).f422730l;
                if (i17 == 3 || i17 == 4) {
                    arrayList2.add(next);
                }
            }
            g(arrayList2);
            this.f433043s.setVisibility(0);
        }
    }

    public final void l(int i16, LinkedList linkedList) {
        if (this.f433049y == null) {
            this.f433049y = linkedList;
        }
        if (this.f433050z == null) {
            this.f433050z = Integer.valueOf(i16);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        View view2 = this.f433039o;
        boolean zB = kotlin.jvm.internal.o.b(numValueOf, view2 != null ? Integer.valueOf(view2.getId()) : null);
        int i16 = 2;
        MMSwitchBtn mMSwitchBtn = this.f433042r;
        if (!zB) {
            if (this.f433048x != 1) {
                mMSwitchBtn.setCheck(false);
            }
            this.f433048x = 1;
            if (mMSwitchBtn.f197967x) {
                c();
            } else {
                d(false);
                i16 = 1;
            }
        } else {
            if (!f()) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (this.f433048x != 2) {
                mMSwitchBtn.setCheck(false);
            }
            this.f433048x = 2;
            if (mMSwitchBtn.f197967x) {
                i16 = 4;
                l(4, a());
            } else {
                b(false);
                i16 = 3;
            }
        }
        this.f433047w = i16;
        k(this.f433032e.m());
        e(this.f433047w != this.f433046v);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicModeSelectWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
