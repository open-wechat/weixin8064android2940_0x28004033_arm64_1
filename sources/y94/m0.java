package y94;

import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;

/* loaded from: classes14.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433316d;

    public m0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433316d = topStoryFSVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f433316d.f165174p;
        int iW = c1Var.w();
        int itemCount = c1Var.getItemCount();
        t0.o oVar = c1Var.f421629e;
        int i16 = oVar.f360079g;
        Object[] objArr = oVar.f360078f;
        for (int i17 = 0; i17 < i16; i17++) {
            objArr[i17] = null;
        }
        oVar.f360079g = 0;
        oVar.f360076d = false;
        c1Var.notifyItemRangeRemoved(itemCount - iW, iW);
    }
}
