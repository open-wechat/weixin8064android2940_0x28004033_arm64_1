package ys1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class t0 implements com.tencent.mm.plugin.downloader_app.model.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TaskListView f439199a;

    public t0(TaskListView taskListView) {
        this.f439199a = taskListView;
    }

    public void a(int i16, long j16) {
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC != null) {
            String str = aVarC.field_appId;
            TaskListView taskListView = this.f439199a;
            HashMap map = (HashMap) taskListView.Z1;
            if (!map.containsKey(str)) {
                com.tencent.mm.plugin.downloader_app.model.r0.d();
                LinkedList linkedList = new LinkedList();
                linkedList.addAll(com.tencent.mm.plugin.downloader_app.model.r0.f91957a);
                if (linkedList.contains(str) && i16 == 1) {
                    o oVar = (o) taskListView.f92045b2;
                    oVar.getClass();
                    LinkedList linkedListC = com.tencent.mm.plugin.downloader_app.model.r0.c();
                    if (!linkedListC.contains(str)) {
                        linkedListC.add(str);
                    }
                    DownloadMainUI downloadMainUI = oVar.f439179a;
                    downloadMainUI.getClass();
                    com.tencent.mm.plugin.downloader_app.model.p0.b(linkedListC, new j(downloadMainUI, null));
                    return;
                }
                return;
            }
            com.tencent.mm.plugin.downloader_app.model.q0 q0Var = (com.tencent.mm.plugin.downloader_app.model.q0) map.get(str);
            if (q0Var == null) {
                return;
            }
            if (!taskListView.f92046c2) {
                q0Var.f91940a = false;
            }
            if (i16 == 9) {
                q0Var.f91942c = 6;
                taskListView.k1(q0Var);
                return;
            }
            if (q0Var.f91942c == 6) {
                q0Var.f91942c = 2;
                taskListView.k1(q0Var);
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) taskListView.getLayoutManager();
            int childCount = linearLayoutManager.getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                if (linearLayoutManager.getChildAt(i17) != null) {
                    View childAt = ((ViewGroup) linearLayoutManager.getChildAt(i17)).getChildAt(0);
                    if (childAt.getVisibility() == 0 && (childAt instanceof TaskItemView)) {
                        TaskItemView taskItemView = (TaskItemView) childAt;
                        m2.j("MicroMsg.TaskItemView", "refreshDownloadStatus, event = %s, appId: %s", Integer.valueOf(i16), str);
                        if (taskItemView.f92023d.getVisibility() != 0 && str.equals(taskItemView.B.f91945f) && com.tencent.mm.plugin.downloader.model.m0.d(taskItemView.B.f91945f) != null) {
                            if (i16 != 1 && i16 != 7) {
                                taskItemView.C = false;
                            }
                            taskItemView.c();
                        }
                    }
                }
            }
        }
    }
}
