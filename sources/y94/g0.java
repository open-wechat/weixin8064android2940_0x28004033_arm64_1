package y94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ka6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class g0 implements aa4.p {

    /* renamed from: a */
    public final /* synthetic */ View f433298a;

    /* renamed from: b */
    public final /* synthetic */ int f433299b;

    /* renamed from: c */
    public final /* synthetic */ TopStoryFSVideoUI f433300c;

    public g0(TopStoryFSVideoUI topStoryFSVideoUI, View view, int i16) {
        this.f433300c = topStoryFSVideoUI;
        this.f433298a = view;
        this.f433299b = i16;
    }

    @Override // aa4.p
    public void a(ma6 ma6Var) {
        ka6 ka6Var = ma6Var.T;
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433300c;
        if (ka6Var != null) {
            topStoryFSVideoUI.R = true;
            x94.z0 z0Var = topStoryFSVideoUI.K;
            int i16 = this.f433299b;
            ma6 ma6VarD = z0Var.d(i16);
            new aa4.h(topStoryFSVideoUI.getContext(), ma6VarD, new h0(topStoryFSVideoUI, ma6VarD, i16)).d(this.f433298a, true, 0, is4.a.b(topStoryFSVideoUI.getContext(), 16));
            try {
                ((c0) topStoryFSVideoUI.f165165J.f421713c.getControlBar()).C();
            } catch (Exception unused) {
            }
        }
        topStoryFSVideoUI.Q.dismiss();
    }

    @Override // aa4.p
    public void b(ma6 ma6Var) {
    }

    @Override // aa4.p
    public void c(ma6 ma6Var) {
        x94.b1 b1Var = x94.b1.f421620b;
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433300c;
        topStoryFSVideoUI.getClass();
        b1Var.a(topStoryFSVideoUI, topStoryFSVideoUI.f165171m, ma6Var);
        topStoryFSVideoUI.Q.dismiss();
    }

    @Override // aa4.p
    public void onDismiss() {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "more popupWindow dismiss", null);
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433300c;
        if (topStoryFSVideoUI.P) {
            topStoryFSVideoUI.P = false;
            if (topStoryFSVideoUI.R) {
                return;
            }
            topStoryFSVideoUI.f165165J.k();
            try {
                ((c0) topStoryFSVideoUI.f165165J.f421713c.getControlBar()).B();
            } catch (Exception unused) {
            }
        }
    }
}
