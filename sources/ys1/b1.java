package ys1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class b1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskListView f439152d;

    public b1(TaskListView taskListView) {
        this.f439152d = taskListView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        TaskListView taskListView = this.f439152d;
        taskListView.getClass();
        LinkedList linkedList = new LinkedList();
        Iterator it = taskListView.Y1.f439187d.iterator();
        while (true) {
            int i17 = 0;
            if (!it.hasNext()) {
                break;
            }
            com.tencent.mm.plugin.downloader_app.model.q0 q0Var = (com.tencent.mm.plugin.downloader_app.model.q0) it.next();
            if (q0Var.f91941b) {
                linkedList.add(q0Var);
                com.tencent.mm.plugin.downloader_app.model.r0.e(q0Var.f91945f);
                com.tencent.mm.plugin.downloader_app.model.o.e(com.tencent.mm.plugin.downloader.model.m0.d(q0Var.f91945f), q0Var);
                int i18 = q0Var.f91942c;
                if (i18 == 2) {
                    i17 = 1101;
                } else if (i18 == 4) {
                    i17 = 1102;
                } else if (i18 == 6) {
                    i17 = 1103;
                }
                vs1.a.b(11, i17, q0Var.f91943d, 81, q0Var.f91945f, "", "");
            }
        }
        if (linkedList.size() != 0) {
            taskListView.Y1.v(linkedList);
            if (taskListView.Y1.f439187d.size() <= 5) {
                taskListView.j1();
            }
        }
        com.tencent.mm.plugin.downloader_app.model.x.b(false);
    }
}
