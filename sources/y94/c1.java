package y94;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import wq4.ma6;

/* loaded from: classes14.dex */
public class c1 extends x94.e {

    /* renamed from: h */
    public final x94.b f433276h;

    /* renamed from: i */
    public boolean f433277i;

    /* renamed from: m */
    public boolean f433278m;

    /* renamed from: n */
    public d0 f433279n;

    public c1(x94.b bVar) {
        super(bVar);
        this.f433276h = bVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        x94.m mVar = (x94.m) h3Var;
        m2.j("MicroMsg.TopStory.TopStoryOnlyFSVideoAdapter", "onBindViewHolder %d", Integer.valueOf(i16));
        if ((i16 < x()) || C(i16)) {
            return;
        }
        int iX = i16 - x();
        d0 d0Var = (d0) mVar;
        x94.b bVar = this.f433276h;
        ma6 ma6VarD = bVar.s4().d(iX);
        d0Var.p(ma6VarD);
        ((HashMap) this.f421630f).put(ma6VarD.f404806h, new WeakReference(d0Var));
        if (iX == 0) {
            this.f433279n = d0Var;
        }
        if (this.f433277i && iX == 0) {
            if (x8.K0(ma6VarD.f404803e)) {
                this.f433278m = true;
            } else {
                d0Var.r(!bVar.u1().f421706a);
                this.f433277i = false;
                this.f433278m = false;
            }
        }
        if (bVar.q4().f421618f != null) {
            bVar.q4().f421618f.f278706g = 1L;
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        t0.o oVar = this.f421628d;
        Object objE = oVar.e(i16, null);
        x94.b bVar = this.f421631g;
        if (objE != null) {
            return new x94.d0((View) oVar.e(i16, null), bVar);
        }
        t0.o oVar2 = this.f421629e;
        if (oVar2.e(i16, null) != null) {
            return new x94.d0((View) oVar2.e(i16, null), bVar);
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d1q, (ViewGroup) null);
        viewInflate.setTag("video");
        return new d1(viewInflate, this.f433276h);
    }

    @Override // x94.e
    public void v(List list, boolean z16) {
        super.v(list, z16);
        x3.h(new b1(this, list, z16));
    }

    @Override // x94.e
    public int y(int i16) {
        return 0;
    }
}
