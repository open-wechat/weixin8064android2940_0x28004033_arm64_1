package ys1;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class a1 implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TaskListView f439148a;

    public a1(TaskListView taskListView) {
        this.f439148a = taskListView;
    }

    @Override // me1.n
    public void a(RecyclerView recyclerView, View view, int i16, long j16) {
        View childAt = ((ViewGroup) view).getChildAt(0);
        TaskListView taskListView = this.f439148a;
        vu2.e eVar = taskListView.Y1.f439187d;
        if (i16 < 0 || i16 >= eVar.size()) {
            return;
        }
        com.tencent.mm.plugin.downloader_app.model.q0 q0Var = (com.tencent.mm.plugin.downloader_app.model.q0) eVar.get(i16);
        if (q0Var.f91942c == 7) {
            r0 r0Var = taskListView.Y1;
            if (!r0Var.f439192i) {
                r0Var.f439192i = true;
                r0Var.notifyDataSetChanged();
            }
            vs1.a.b(10, 1004, 101, 2, "", "", "");
            return;
        }
        if (!taskListView.f92054k2) {
            childAt.setSelected(!q0Var.f91941b);
            return;
        }
        if (x8.K0(q0Var.f91949j)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("rawUrl", q0Var.f91949j);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).fa(taskListView.getContext(), bundle);
        vs1.a.b(10, vs1.a.a(q0Var.f91942c), q0Var.f91943d, 40, q0Var.f91945f, "", "");
    }
}
