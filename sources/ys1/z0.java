package ys1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class z0 implements me1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TaskListView f439211a;

    public z0(TaskListView taskListView) {
        this.f439211a = taskListView;
    }

    @Override // me1.o
    public boolean a(RecyclerView recyclerView, View view, int i16, long j16) {
        vu2.e eVar;
        TaskListView taskListView = this.f439211a;
        if (!taskListView.f92054k2) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if ((viewGroup.getChildAt(0) instanceof TaskItemView) && (eVar = taskListView.Y1.f439187d) != null) {
            Iterator it = eVar.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.downloader_app.model.q0) it.next()).f91940a = true;
            }
            ((TaskItemView) viewGroup.getChildAt(0)).setSelected(true);
            taskListView.f92046c2 = true;
            vu2.e eVar2 = taskListView.Y1.f439187d;
            if (x8.L0(eVar2)) {
                m2.j("MicroMsg.TaskListView", "enterTaskManagerView, list is nil", null);
            } else {
                taskListView.f92046c2 = true;
                Iterator it5 = eVar2.iterator();
                while (it5.hasNext()) {
                    ((com.tencent.mm.plugin.downloader_app.model.q0) it5.next()).f91940a = true;
                }
                w wVar = taskListView.f92044a2;
                if (wVar != null) {
                    ((m) wVar).a(true);
                }
                r0 r0Var = taskListView.Y1;
                r0Var.f439193m = false;
                r0Var.notifyDataSetChanged();
                taskListView.f92054k2 = false;
                com.tencent.mm.plugin.downloader_app.model.x.b(true);
                vs1.a.b(11, 0, 0, 1, "", "", "");
                vs1.a.b(11, 0, 0, 1, "", "", "");
            }
        }
        return true;
    }
}
