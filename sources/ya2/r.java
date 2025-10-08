package ya2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveVisitorLinkConvertFactory;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import ph5.d0;
import zd2.d4;

/* loaded from: classes3.dex */
public final class r extends n {

    /* renamed from: u */
    public final View f433426u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(View parentView, y panel, View root, tb2.e liveData, n92.e micUserInterface) {
        super(root, liveData, micUserInterface);
        kotlin.jvm.internal.o.g(parentView, "parentView");
        kotlin.jvm.internal.o.g(panel, "panel");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(micUserInterface, "micUserInterface");
        this.f433426u = parentView;
        this.f433422t = new m92.l(new FinderLiveVisitorLinkConvertFactory(liveData, new q(this)), this.f433420r);
        this.f433414i.setAdapter(h().f());
    }

    @Override // ya2.n
    public pa2.j c() {
        return new pa2.n(this.f433426u, this.f433410e, this.f433411f);
    }

    @Override // ya2.n
    public void d() throws Resources.NotFoundException {
        View view = this.f433409d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f433414i.setVisibility(0);
        View view2 = this.f433417o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f433419q.setText(this.f433409d.getContext().getResources().getString(R.string.dvt, Integer.valueOf(this.f433420r.size())));
    }

    @Override // ya2.n
    public void e() {
        this.f433414i.setVisibility(8);
        View view = this.f433417o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f433409d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveVoiceRoomApplyPanelWidget", "emptyViewShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ya2.n
    public void f() {
        ArrayList arrayList;
        int i16;
        this.f433420r.clear();
        ArrayList arrayList2 = this.f433420r;
        List list = ((d4) this.f433410e.a(d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
        synchronized (list) {
            arrayList = new ArrayList();
            i16 = 0;
            for (Object obj : list) {
                xd2.p pVar = (xd2.p) obj;
                String str = pVar.f422719a;
                if (str == null) {
                    str = "";
                }
                boolean zL = l(str);
                boolean z16 = true;
                boolean z17 = pVar.f422744z > 0 && kc.c() > pVar.f422744z && !zL;
                if (z17) {
                    i16++;
                }
                if (pVar.f422726h || z17 || zL) {
                    z16 = false;
                }
                if (z16) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(new ga2.l((xd2.p) it.next()));
        }
        arrayList2.addAll(arrayList3);
        m2.j(this.f433412g, "fillApplyLinkUserList timeOutSize: " + i16 + " applyRealSize: " + this.f433420r.size(), null);
    }

    @Override // ya2.n
    public String j() {
        return "VoiceRoomApplyPanelWidget";
    }
}
