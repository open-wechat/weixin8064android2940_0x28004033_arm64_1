package ze2;

import ah0.v;
import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import c75.n0;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.c0;
import sf2.j5;
import ye2.p0;

/* loaded from: classes2.dex */
public final class a extends h42.d {

    /* renamed from: g */
    public long f444407g;

    /* renamed from: h */
    public final /* synthetic */ m f444408h;

    public a(m mVar) {
        this.f444408h = mVar;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof g42.f) || ((event instanceof h42.r) && ((h42.r) event).f258961d == 2) || (event instanceof h42.s);
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof h42.s) {
            m mVar = this.f444408h;
            RecyclerView recyclerView2 = mVar.f444448o;
            c2 adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if (wxRecyclerAdapter == null) {
                return;
            }
            h42.s sVar = (h42.s) ev5;
            int i16 = 0;
            int i17 = sVar.f258965d;
            if (i17 != 6) {
                if (i17 == 10) {
                    if (((s0) n0.V(wxRecyclerAdapter, sVar.f258972k, false, 2, null)) != null) {
                        m2.j("Finder.MegaVideoCardConvert", "on tab invisible lastCenterFeedId:" + this.f444407g, null);
                        return;
                    }
                    return;
                }
                if (i17 != 9 || (recyclerView = mVar.f444448o) == null) {
                    return;
                }
                int childCount = recyclerView.getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    View childAt = recyclerView.getChildAt(i18);
                    if (!(childAt != null && childAt.getVisibility() == 0) && childAt != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$1$1", "onEventHappen", "(Lcom/tencent/mm/plugin/finder/event/base/Event;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(childAt, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$1$1", "onEventHappen", "(Lcom/tencent/mm/plugin/finder/event/base/Event;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                return;
            }
            long j16 = this.f444407g;
            long j17 = sVar.f258972k;
            if (j16 != j17) {
                this.f444407g = j17;
                com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = mVar.f444441e;
                Iterator it = ((p0) eVar).j().getDataListJustForAdapter().iterator();
                LinkedList linkedList = null;
                LinkedList linkedList2 = null;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i19 = i16 + 1;
                    if (i16 < 0) {
                        c0.p();
                        throw null;
                    }
                    j5 j5Var = (j5) next;
                    int i26 = sVar.f258973l;
                    if (i16 != i26 && Math.abs(i26 - i16) <= 2 && (j5Var instanceof af2.a)) {
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                        }
                        linkedList.add(j5Var);
                        if (linkedList2 == null) {
                            linkedList2 = new LinkedList();
                        }
                        linkedList2.add(Integer.valueOf(i16));
                    }
                    i16 = i19;
                }
                Activity activity = ((p0) eVar).f435180a;
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                if (linkedList != null && appCompatActivity != null) {
                    we2.i iVar = we2.i.f391342a;
                    c1 c1VarA = z.f207384a.a(appCompatActivity).a(mb3.b.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    d05.e.launch$default((d05.e) c1VarA, null, null, new we2.g(linkedList, null), 3, null);
                }
                m2.j("Finder.MegaVideoCardConvert", "lastCenterFeedId=" + v.t(this.f444407g) + ", new centerFeedId=" + v.t(sVar.f258972k) + ",center position=" + sVar.f258973l + ",preload position=" + linkedList2, null);
            }
        }
    }

    @Override // h42.d
    public void o0() {
    }
}
