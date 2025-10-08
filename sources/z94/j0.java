package z94;

import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import wq4.ma6;

/* loaded from: classes14.dex */
public class j0 implements aa4.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ma6 f442935a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442936b;

    public j0(TopStoryListVideoUI topStoryListVideoUI, ma6 ma6Var) {
        this.f442936b = topStoryListVideoUI;
        this.f442935a = ma6Var;
    }

    @Override // aa4.j
    public void a(k94.f fVar) {
        TopStoryListVideoUI topStoryListVideoUI = this.f442936b;
        topStoryListVideoUI.B1.e(fVar, new i0(this), (int) topStoryListVideoUI.f165154p.f402223h, this.f442935a.A);
        if (topStoryListVideoUI.K.d()) {
            topStoryListVideoUI.K.h();
        }
    }
}
