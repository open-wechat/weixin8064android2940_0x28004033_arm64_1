package z94;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class f0 implements aa4.a0 {

    /* renamed from: a */
    public final /* synthetic */ g0 f442922a;

    public f0(g0 g0Var) {
        this.f442922a = g0Var;
    }

    @Override // aa4.a0
    public void a() {
        g0 g0Var = this.f442922a;
        View view = g0Var.f442924b.f165194w1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$11$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$11$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = g0Var.f442924b.f165193v1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$11$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$11$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // aa4.a0
    public void onDismiss() {
        this.f442922a.f442924b.K.k();
    }
}
