package y94;

import android.widget.FrameLayout;

/* loaded from: classes14.dex */
public class d1 extends d0 {
    @Override // y94.d0, x94.m
    public void o() {
        if (this.f433280h == null) {
            x94.b bVar = this.f421722d;
            this.f433280h = new f1(bVar.B(), bVar, this);
            this.f433281i.removeAllViews();
            this.f433281i.addView(this.f433280h, new FrameLayout.LayoutParams(bVar.A4().x, bVar.A4().y));
        }
        this.f433280h.s(this.f421723e, getAdapterPosition());
    }
}
