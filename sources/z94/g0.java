package z94;

import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import wq4.ma6;

/* loaded from: classes14.dex */
public class g0 implements aa4.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ma6 f442923a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442924b;

    public g0(TopStoryListVideoUI topStoryListVideoUI, ma6 ma6Var) {
        this.f442924b = topStoryListVideoUI;
        this.f442923a = ma6Var;
    }

    @Override // aa4.j
    public void a(k94.f fVar) {
        TopStoryListVideoUI topStoryListVideoUI = this.f442924b;
        topStoryListVideoUI.B1.e(fVar, new f0(this), (int) topStoryListVideoUI.f165154p.f402223h, this.f442923a.A);
        if (topStoryListVideoUI.K.d()) {
            topStoryListVideoUI.K.h();
        }
    }
}
