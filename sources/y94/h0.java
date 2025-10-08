package y94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import tw4.u7;
import wq4.ma6;

/* loaded from: classes14.dex */
public class h0 implements aa4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ma6 f433302a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f433303b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TopStoryFSVideoUI f433304c;

    public h0(TopStoryFSVideoUI topStoryFSVideoUI, ma6 ma6Var, int i16) {
        this.f433304c = topStoryFSVideoUI;
        this.f433302a = ma6Var;
        this.f433303b = i16;
    }

    @Override // aa4.g
    public void a(Set set) {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "popupWindow commit", null);
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433304c;
        u7.makeText(topStoryFSVideoUI.getContext(), R.string.k06, 0).show();
        h94.d0.a(topStoryFSVideoUI.f165171m, this.f433302a, set, topStoryFSVideoUI.K.e());
        topStoryFSVideoUI.f165165J.m();
        x94.z0 z0Var = topStoryFSVideoUI.K;
        int i16 = this.f433303b;
        z0Var.o(i16);
        if (topStoryFSVideoUI.K.e() == 0) {
            topStoryFSVideoUI.finish();
            return;
        }
        c1 c1Var = topStoryFSVideoUI.f165174p;
        c1Var.notifyItemRemoved(i16 + c1Var.x());
        topStoryFSVideoUI.f165172n.smoothScrollBy(0, 3);
    }

    @Override // aa4.g
    public void onDismiss() {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "popupWindow dismiss", null);
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433304c;
        if (topStoryFSVideoUI.R) {
            topStoryFSVideoUI.f165165J.k();
            topStoryFSVideoUI.R = false;
            try {
                ((c0) topStoryFSVideoUI.f165165J.f421713c.getControlBar()).B();
            } catch (Exception unused) {
            }
        }
    }
}
