package yj1;

import android.view.View;
import android.widget.ListView;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizFansBlackListUI f437209d;

    public i(BizFansBlackListUI bizFansBlackListUI) {
        this.f437209d = bizFansBlackListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizFansBlackListUI bizFansBlackListUI = this.f437209d;
        View view2 = bizFansBlackListUI.f88520o;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "requestRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "requestRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ListView listView = bizFansBlackListUI.f88513e;
        if (listView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView.setVisibility(4);
        View view3 = bizFansBlackListUI.f88522q;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "requestRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "requestRefresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        rg0.j1.d().g(new tj1.j(bizFansBlackListUI.f88519n));
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
