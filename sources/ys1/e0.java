package ys1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes9.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439159d;

    public e0(TaskItemView taskItemView) {
        this.f439159d = taskItemView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/TaskItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TaskItemView taskItemView = this.f439159d;
        m0 m0Var = taskItemView.D;
        if (m0Var != null && ((n) m0Var).a(view, 3)) {
            ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.downloader_app.model.q0 q0Var = taskItemView.B;
        if (q0Var.f91942c == 6) {
            Context context = taskItemView.getContext();
            com.tencent.mm.plugin.downloader_app.model.q0 q0Var2 = taskItemView.B;
            if (k1.f(context, q0Var2.f91952m.f293867e)) {
                rs1.l.c(context, q0Var2.f91955p, q0Var2.f91945f, q0Var2.f91948i);
                vs1.a.b(10, vs1.a.a(q0Var2.f91942c), q0Var2.f91943d, 22, q0Var2.f91945f, "", "");
            } else {
                e1.B(context, context.getString(R.string.f46553z2), context.getString(R.string.f46554z3), context.getString(R.string.f48633i23), context.getString(R.string.jq7), false, new com.tencent.mm.plugin.downloader_app.model.e(context, q0Var2), new com.tencent.mm.plugin.downloader_app.model.f());
            }
        } else {
            os1.a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(q0Var.f91945f);
            if (aVarD == null || !taskItemView.f92031o.getText().equals(taskItemView.getResources().getString(R.string.gtk)) || !w6.k(aVarD.field_filePath)) {
                com.tencent.mm.plugin.downloader_app.model.o.b(taskItemView.getContext(), taskItemView.B, false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
