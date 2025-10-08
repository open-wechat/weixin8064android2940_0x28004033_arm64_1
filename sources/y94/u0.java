package y94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;

/* loaded from: classes3.dex */
public class u0 implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a */
    public final /* synthetic */ TopStoryFSVideoUI f433333a;

    public u0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433333a = topStoryFSVideoUI;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i16) {
        int i17 = TopStoryFSVideoUI.U;
        View decorView = this.f433333a.getWindow().getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 2 | 4096 | 4);
    }
}
