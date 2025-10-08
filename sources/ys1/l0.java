package ys1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.ProgressImageView;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskItemView f439175d;

    public l0(TaskItemView taskItemView) {
        this.f439175d = taskItemView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskItemView taskItemView = this.f439175d;
        taskItemView.f92028i.setVisibility(0);
        taskItemView.f92030n.setVisibility(8);
        ProgressImageView progressImageView = taskItemView.f92029m;
        progressImageView.f92018h = true;
        if (oj.C()) {
            progressImageView.setImageResource(R.drawable.avt);
        } else {
            progressImageView.setImageResource(R.drawable.avu);
        }
    }
}
