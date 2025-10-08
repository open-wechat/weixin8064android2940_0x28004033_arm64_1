package y94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.ma6;

/* loaded from: classes14.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f433265d;

    /* renamed from: e */
    public final /* synthetic */ boolean f433266e;

    /* renamed from: f */
    public final /* synthetic */ c1 f433267f;

    public b1(c1 c1Var, List list, boolean z16) {
        this.f433267f = c1Var;
        this.f433265d = list;
        this.f433266e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x94.z0 z0VarS4 = this.f433267f.f433276h.s4();
        synchronized (z0VarS4) {
            LinkedList linkedList = (LinkedList) z0VarS4.b();
            m2.j("MicroMsg.TopStory.TopStoryOnlyFSVideoAdapter", "callbackToSuccess originSize: %d insertSize %d", Integer.valueOf(linkedList.size()), Integer.valueOf(this.f433265d.size()));
            if (this.f433266e) {
                int size = linkedList.size();
                if (linkedList.size() > 0) {
                    linkedList.clear();
                    linkedList.addAll(this.f433265d);
                    c1 c1Var = this.f433267f;
                    if (c1Var.f433278m) {
                        c1Var.notifyDataSetChanged();
                    } else {
                        if (c1Var.f433279n != null && linkedList.get(0) != null) {
                            ma6 ma6Var = (ma6) linkedList.get(0);
                            this.f433267f.f433279n.p(ma6Var);
                            ((HashMap) this.f433267f.f421630f).put(ma6Var.f404806h, new WeakReference(this.f433267f.f433279n));
                            this.f433267f.f433279n = null;
                            if ((ma6Var.L & 128) > 0 && j1.u().d().r(y2.USERINFO_TOP_STORY_VIDEO_EDUCATION_INT, 0) <= 0) {
                                this.f433267f.f421631g.getRecyclerView().postDelayed(new a1(this), 1000L);
                            }
                        }
                        c1 c1Var2 = this.f433267f;
                        c1Var2.notifyItemRangeInserted(c1Var2.x() + size, this.f433265d.size() - size);
                    }
                    this.f433267f.f433276h.q4().e((ma6) this.f433265d.get(0));
                } else {
                    linkedList.addAll(this.f433265d);
                    c1 c1Var3 = this.f433267f;
                    c1Var3.notifyItemRangeInserted(c1Var3.x(), this.f433265d.size());
                }
            } else {
                int size2 = linkedList.size();
                linkedList.addAll(this.f433265d);
                c1 c1Var4 = this.f433267f;
                c1Var4.notifyItemChanged(c1Var4.x() + size2);
                c1 c1Var5 = this.f433267f;
                c1Var5.notifyItemRangeInserted(size2 + c1Var5.x(), this.f433265d.size());
            }
        }
    }
}
