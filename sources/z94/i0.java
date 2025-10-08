package z94;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class i0 implements aa4.a0 {

    /* renamed from: a */
    public final /* synthetic */ j0 f442930a;

    public i0(j0 j0Var) {
        this.f442930a = j0Var;
    }

    @Override // aa4.a0
    public void a() {
        j0 j0Var = this.f442930a;
        View view = j0Var.f442936b.f165194w1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$13$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$13$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = j0Var.f442936b.f165193v1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$13$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$13$1", "onSucc", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // aa4.a0
    public void onDismiss() {
        this.f442930a.f442936b.K.k();
    }
}
