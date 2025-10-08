package y94;

import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import wq4.ma6;

/* loaded from: classes14.dex */
public class o0 implements aa4.j {

    /* renamed from: a */
    public final /* synthetic */ ma6 f433320a;

    /* renamed from: b */
    public final /* synthetic */ TopStoryFSVideoUI f433321b;

    public o0(TopStoryFSVideoUI topStoryFSVideoUI, ma6 ma6Var) {
        this.f433321b = topStoryFSVideoUI;
        this.f433320a = ma6Var;
    }

    @Override // aa4.j
    public void a(k94.f fVar) {
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433321b;
        topStoryFSVideoUI.f165183y.e(fVar, new n0(this), (int) topStoryFSVideoUI.f165171m.f402223h, this.f433320a.A);
        if (topStoryFSVideoUI.f165165J.d()) {
            topStoryFSVideoUI.f165165J.h();
        }
    }
}
