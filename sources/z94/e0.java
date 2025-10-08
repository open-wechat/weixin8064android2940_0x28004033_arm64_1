package z94;

import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;

/* loaded from: classes14.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f442920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442921e;

    public e0(TopStoryListVideoUI topStoryListVideoUI, int i16) {
        this.f442921e = topStoryListVideoUI;
        this.f442920d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryListVideoUI topStoryListVideoUI = this.f442921e;
        topStoryListVideoUI.y0().notifyItemInserted(this.f442920d + topStoryListVideoUI.y0().x());
    }
}
