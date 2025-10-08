package y94;

import android.content.DialogInterface;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;

/* loaded from: classes14.dex */
public class s0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433329d;

    public s0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433329d = topStoryFSVideoUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f433329d.finish();
    }
}
