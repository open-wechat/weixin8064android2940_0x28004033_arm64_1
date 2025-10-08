package y94;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import wq4.ma6;

/* loaded from: classes14.dex */
public class d0 extends x94.m implements a {

    /* renamed from: h */
    public z f433280h;

    /* renamed from: i */
    public FrameLayout f433281i;

    @Override // x94.m
    public x94.g h() {
        return this.f433280h;
    }

    @Override // x94.m
    public View i() {
        return this.f433280h.getControlBar().getWowView();
    }

    @Override // x94.m
    public void l(View view) {
        this.f433281i = (FrameLayout) view.findViewById(R.id.p0y);
    }

    @Override // x94.m
    public void o() {
        if (this.f433280h == null) {
            x94.b bVar = this.f421722d;
            if (bVar.j6()) {
                this.f433280h = new f1(bVar.B(), bVar, this);
            } else {
                this.f433280h = new z(bVar.B(), bVar, this);
            }
            this.f433281i.removeAllViews();
            this.f433281i.addView(this.f433280h, bVar.j6() ? new FrameLayout.LayoutParams(bVar.A4().x, bVar.A4().y) : new FrameLayout.LayoutParams(bVar.A4().y, bVar.A4().x));
        }
        this.f433280h.s(this.f421723e, getAdapterPosition());
    }

    @Override // x94.m
    public void r(boolean z16) {
        ma6 ma6Var = this.f421723e;
        x94.b bVar = this.f421722d;
        bVar.u4(ma6Var);
        bVar.T1(getAdapterPosition());
        if (this.f433280h.p(z16, false)) {
            t();
            m();
        }
    }

    @Override // x94.m, x94.a
    public int u() {
        return getAdapterPosition();
    }
}
