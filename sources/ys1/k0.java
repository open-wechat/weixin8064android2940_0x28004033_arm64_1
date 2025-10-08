package ys1;

import android.graphics.Rect;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;

/* loaded from: classes9.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439173d;

    public k0(TaskItemView taskItemView) {
        this.f439173d = taskItemView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskItemView taskItemView = this.f439173d;
        if (taskItemView.G == null) {
            taskItemView.G = new Rect();
        }
        taskItemView.f92029m.getGlobalVisibleRect(taskItemView.G);
        taskItemView.E.a(taskItemView.f92029m);
        taskItemView.E.setOutsideTouchable(true);
        taskItemView.F = true;
    }
}
