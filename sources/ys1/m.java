package ys1;

import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;

/* loaded from: classes9.dex */
public class m implements w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DownloadMainUI f439176a;

    public m(DownloadMainUI downloadMainUI) {
        this.f439176a = downloadMainUI;
    }

    public void a(boolean z16) {
        DownloadMainUI downloadMainUI = this.f439176a;
        if (z16) {
            downloadMainUI.f91999f.setVisibility(0);
            downloadMainUI.f91999f.startAnimation(AnimationUtils.loadAnimation(downloadMainUI, R.anim.f34595ad));
            downloadMainUI.f92000g.setVisibility(0);
            downloadMainUI.f92000g.startAnimation(AnimationUtils.loadAnimation(downloadMainUI, R.anim.f34764f5));
            return;
        }
        downloadMainUI.f91999f.setVisibility(8);
        downloadMainUI.f91999f.startAnimation(AnimationUtils.loadAnimation(downloadMainUI, R.anim.f34596ae));
        downloadMainUI.f92000g.setVisibility(8);
        downloadMainUI.f92000g.startAnimation(AnimationUtils.loadAnimation(downloadMainUI, R.anim.f34765f6));
    }
}
