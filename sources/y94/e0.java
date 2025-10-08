package y94;

import android.view.MenuItem;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import tw4.t4;

/* loaded from: classes3.dex */
public class e0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryFSVideoUI f433284d;

    public e0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433284d = topStoryFSVideoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        s94.a aVar;
        if (menuItem.getItemId() == 2 && (aVar = this.f433284d.A) != null) {
            aVar.B(true);
        }
    }
}
