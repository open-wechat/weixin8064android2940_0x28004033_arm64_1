package yf5;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.util.Timer;

/* loaded from: classes14.dex */
public class b implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f436207d;

    public b(d dVar) {
        this.f436207d = dVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        c cVar;
        int action = motionEvent.getAction();
        d dVar = this.f436207d;
        if (action == 0) {
            dVar.f436228f = false;
            dVar.f436229g = motionEvent.getX();
            c cVar2 = dVar.f436223a;
            if (cVar2 != null) {
                a1 a1Var = ((o0) cVar2).f436259a;
                Timer timer = a1Var.f436201x1;
                if (timer != null) {
                    timer.cancel();
                    a1Var.f436201x1.purge();
                    a1Var.f436201x1 = null;
                }
                a1Var.w(new w(a1Var));
            }
        } else if (motionEvent.getAction() == 2) {
            float width = dVar.f436224b.getWidth() + (motionEvent.getX() - dVar.f436229g);
            ImageView imageView = dVar.f436225c;
            if (width < 0.0f) {
                width = 0.0f;
            } else if (width > imageView.getWidth()) {
                width = imageView.getWidth();
            }
            float width2 = (width * 100.0f) / imageView.getWidth();
            dVar.f436230h = width2;
            dVar.a(width2, true);
            c cVar3 = dVar.f436223a;
            if (cVar3 != null) {
                a1 a1Var2 = ((o0) cVar3).f436259a;
                Timer timer2 = a1Var2.f436201x1;
                if (timer2 != null) {
                    timer2.cancel();
                    a1Var2.f436201x1.purge();
                    a1Var2.f436201x1 = null;
                }
                a1Var2.w(new w(a1Var2));
            }
            dVar.f436228f = true;
        } else {
            if (dVar.f436228f && (cVar = dVar.f436223a) != null) {
                float f16 = dVar.f436230h;
                a1 a1Var3 = ((o0) cVar).f436259a;
                double d16 = (a1Var3.N * f16) / 100.0d;
                a1Var3.w(new f0(a1Var3, false, d16));
                a1Var3.a(d16);
                a1Var3.y();
            }
            dVar.f436228f = false;
        }
        return true;
    }
}
