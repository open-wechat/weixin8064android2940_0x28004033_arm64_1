package ys1;

import com.tencent.mm.plugin.downloader_app.ui.ProgressImageView;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;

/* loaded from: classes9.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439154d;

    public c0(TaskItemView taskItemView) {
        this.f439154d = taskItemView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskItemView taskItemView = this.f439154d;
        taskItemView.f92028i.setVisibility(0);
        taskItemView.f92030n.setVisibility(8);
        ProgressImageView progressImageView = taskItemView.f92029m;
        progressImageView.f92018h = false;
        progressImageView.setImageResource("download_wait_wifi");
    }
}
