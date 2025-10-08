package ys1;

import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;

/* loaded from: classes9.dex */
public class b0 implements ts1.b {

    /* renamed from: a */
    public final /* synthetic */ d0 f439151a;

    public b0(d0 d0Var) {
        this.f439151a = d0Var;
    }

    @Override // ts1.b
    public void a(ts1.a aVar, long j16) {
        if (aVar == ts1.a.WAIT_FOR_WIFI) {
            TaskItemView taskItemView = this.f439151a.f439157d;
            int i16 = TaskItemView.H;
            taskItemView.c();
        }
    }
}
