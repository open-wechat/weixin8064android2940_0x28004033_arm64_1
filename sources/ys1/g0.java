package ys1;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439163d;

    public g0(TaskItemView taskItemView) {
        this.f439163d = taskItemView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ks1.b bVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/TaskItemView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TaskItemView taskItemView = this.f439163d;
        com.tencent.mm.plugin.downloader_app.model.q0 q0Var = taskItemView.B;
        if (q0Var != null && (bVar = q0Var.f91954o) != null && !x8.K0(bVar.f293865g)) {
            Bundle bundle = new Bundle();
            bundle.putString("rawUrl", taskItemView.B.f91954o.f293865g);
            ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).fa(taskItemView.getContext(), bundle);
            com.tencent.mm.plugin.downloader_app.model.q0 q0Var2 = taskItemView.B;
            vs1.a.b(10, 1006, q0Var2.f91943d, 40, q0Var2.f91945f, "", "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
