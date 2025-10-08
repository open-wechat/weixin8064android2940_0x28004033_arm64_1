package z94;

import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.ma6;
import x94.z0;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f442927d;

    /* renamed from: e */
    public final /* synthetic */ boolean f442928e;

    /* renamed from: f */
    public final /* synthetic */ j f442929f;

    public i(j jVar, List list, boolean z16) {
        this.f442929f = jVar;
        this.f442927d = list;
        this.f442928e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0 z0Var = ((TopStoryBaseVideoUI) ((b) this.f442929f.f421631g)).L;
        synchronized (z0Var) {
            LinkedList linkedList = (LinkedList) z0Var.b();
            boolean z16 = true;
            m2.j("MicroMsg.TopStory.TopStoryListVideoAdapter", "callbackToSuccess originSize: %d insertSize %d", Integer.valueOf(linkedList.size()), Integer.valueOf(this.f442927d.size()));
            if (this.f442928e) {
                int size = linkedList.size();
                if (linkedList.size() > 0) {
                    if (((ma6) linkedList.get(0)).f404806h.equals(((ma6) this.f442927d.get(0)).f404806h)) {
                        linkedList.clear();
                    } else {
                        this.f442927d.remove(0);
                        z16 = false;
                    }
                    linkedList.addAll(this.f442927d);
                    if (z16) {
                        ma6 ma6Var = (ma6) this.f442927d.get(0);
                        linkedList.set(0, ma6Var);
                        x94.m mVarA = this.f442929f.A(ma6Var);
                        if (mVarA != null) {
                            mVarA.p(ma6Var);
                        }
                    }
                    j jVar = this.f442929f;
                    if (jVar.f442933m) {
                        jVar.notifyDataSetChanged();
                    } else {
                        if (jVar.f442934n != null && linkedList.get(0) != null) {
                            ma6 ma6Var2 = (ma6) linkedList.get(0);
                            this.f442929f.f442934n.p(ma6Var2);
                            ((HashMap) this.f442929f.f421630f).put(ma6Var2.f404806h, new WeakReference(this.f442929f.f442934n));
                            this.f442929f.f442934n = null;
                            if ((ma6Var2.L & 128) > 0 && j1.u().d().r(y2.USERINFO_TOP_STORY_VIDEO_EDUCATION_INT, 0) <= 0) {
                                this.f442929f.f421631g.getRecyclerView().postDelayed(new h(this), 1000L);
                            }
                        }
                        j jVar2 = this.f442929f;
                        jVar2.notifyItemRangeInserted(jVar2.x() + size, this.f442927d.size() - size);
                    }
                    ((TopStoryBaseVideoUI) ((b) this.f442929f.f421631g)).I.e((ma6) linkedList.get(0));
                } else {
                    linkedList.addAll(this.f442927d);
                    j jVar3 = this.f442929f;
                    jVar3.notifyItemRangeInserted(jVar3.x(), this.f442927d.size());
                }
            } else {
                int size2 = linkedList.size();
                linkedList.addAll(this.f442927d);
                j jVar4 = this.f442929f;
                jVar4.notifyItemRangeInserted(size2 + jVar4.x(), this.f442927d.size());
            }
        }
    }
}
