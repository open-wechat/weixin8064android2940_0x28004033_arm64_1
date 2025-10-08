package ys1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import gx.v1;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439157d;

    public d0(TaskItemView taskItemView) {
        this.f439157d = taskItemView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/TaskItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TaskItemView taskItemView = this.f439157d;
        m0 m0Var = taskItemView.D;
        if (m0Var != null && ((n) m0Var).a(view, 1)) {
            ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        os1.a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(taskItemView.B.f91945f);
        if (aVarD == null) {
            taskItemView.c();
            ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (aVarD.field_status == 1) {
            Context context = taskItemView.getContext();
            com.tencent.mm.plugin.downloader_app.model.q0 q0Var = taskItemView.B;
            os1.a aVarD2 = com.tencent.mm.plugin.downloader.model.m0.d(q0Var.f91945f);
            if (aVarD2 != null) {
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                com.tencent.mm.plugin.downloader.model.r0.i().o(aVarD2.field_downloadId);
                vs1.a.b(10, vs1.a.a(q0Var.f91942c), q0Var.f91943d, 5, aVarD2.field_appId, "", "");
                rs1.l.f(context, aVarD2, new com.tencent.mm.plugin.downloader_app.model.g(aVarD2, q0Var, context));
            }
        } else {
            Context context2 = taskItemView.getContext();
            com.tencent.mm.plugin.downloader_app.model.q0 q0Var2 = taskItemView.B;
            com.tencent.mm.plugin.downloader_app.model.o.f(context2, com.tencent.mm.plugin.downloader.model.m0.d(q0Var2.f91945f), q0Var2, true, new b0(this));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/TaskItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
