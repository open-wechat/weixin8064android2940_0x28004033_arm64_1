package ys1;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439166d;

    public h0(TaskItemView taskItemView) {
        this.f439166d = taskItemView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/TaskItemView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        TaskItemView taskItemView = this.f439166d;
        bundle.putString("rawUrl", taskItemView.B.f91952m.f293882w);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).fa(taskItemView.getContext(), bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
