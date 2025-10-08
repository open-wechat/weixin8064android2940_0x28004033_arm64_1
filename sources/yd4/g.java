package yd4;

import android.graphics.Point;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.voip.video.OpenGlView;
import com.tencent.mm.plugin.voip.video.cs.MovableVideoView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434990d;

    public g(n nVar) {
        this.f434990d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip_cs/model/device/VoipCSViewManager$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f434990d;
        boolean z16 = !nVar.f435014v;
        nVar.f435014v = z16;
        Point pointC = nVar.c(z16);
        OpenGlView openGlView = nVar.f435012t;
        int i16 = pointC.x;
        int i17 = pointC.y;
        MovableVideoView movableVideoView = (MovableVideoView) openGlView;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) movableVideoView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i16, i17);
        layoutParams2.rightMargin = layoutParams.rightMargin;
        layoutParams2.topMargin = layoutParams.topMargin;
        layoutParams2.addRule(21, -1);
        movableVideoView.f167039u = i16;
        movableVideoView.f167040v = i17;
        movableVideoView.setLayoutParams(layoutParams2);
        ie0.a.h(this, "com/tencent/mm/plugin/voip_cs/model/device/VoipCSViewManager$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
