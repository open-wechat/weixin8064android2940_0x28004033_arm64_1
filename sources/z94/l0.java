package z94;

import android.content.DialogInterface;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;

/* loaded from: classes14.dex */
public class l0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442940d;

    public l0(TopStoryListVideoUI topStoryListVideoUI) {
        this.f442940d = topStoryListVideoUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f442940d.finish();
    }
}
