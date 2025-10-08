package yp3;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.view.MaxHeightScrollView;

/* loaded from: classes6.dex */
public class m extends o3 {
    public final TextView L;
    public final TextView M;
    public final Button N;
    public final Button P;
    public final TextView Q;
    public boolean R;
    public final LinearLayout S;
    public final View T;

    public m(Context context) {
        super(context);
        this.R = false;
        if (!(context instanceof Activity)) {
            View viewInflate = ad.b(context).inflate(R.layout.bix, (ViewGroup) null);
            this.T = viewInflate;
            this.L = (TextView) viewInflate.findViewById(R.id.f43510ob2);
            this.M = (TextView) viewInflate.findViewById(R.id.oad);
            this.N = (Button) viewInflate.findViewById(R.id.kao);
            this.P = (Button) viewInflate.findViewById(R.id.b5i);
            TextView textView = (TextView) viewInflate.findViewById(R.id.oae);
            this.Q = textView;
            textView.setText(context.getResources().getString(R.string.f48805io2));
            MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) viewInflate.findViewById(R.id.f43012mc2);
            this.S = (LinearLayout) viewInflate.findViewById(R.id.au5);
            if (maxHeightScrollView != null) {
                int i16 = context.getResources().getDisplayMetrics().heightPixels;
                if (i16 == 0) {
                    m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "screenHeight is 0", null);
                    return;
                }
                maxHeightScrollView.setMaxHeight((int) (i16 * 0.45f));
                m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "screenHeight = " + i16, null);
                return;
            }
            return;
        }
        i(R.layout.bix);
        this.L = (TextView) this.f198538g.findViewById(R.id.f43510ob2);
        this.M = (TextView) this.f198538g.findViewById(R.id.oad);
        this.N = (Button) this.f198538g.findViewById(R.id.kao);
        this.P = (Button) this.f198538g.findViewById(R.id.b5i);
        TextView textView2 = (TextView) this.f198538g.findViewById(R.id.oae);
        this.Q = textView2;
        textView2.setText(context.getResources().getString(R.string.f48805io2));
        MaxHeightScrollView maxHeightScrollView2 = (MaxHeightScrollView) this.f198538g.findViewById(R.id.f43012mc2);
        this.S = (LinearLayout) this.f198538g.findViewById(R.id.au5);
        if (maxHeightScrollView2 != null) {
            if (!(maxHeightScrollView2.getContext() instanceof Activity)) {
                m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "display is null", null);
                return;
            }
            DisplayMetrics displayMetrics = maxHeightScrollView2.getContext().getResources().getDisplayMetrics();
            if (displayMetrics == null) {
                m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "displayMetrics is null", null);
                return;
            }
            maxHeightScrollView2.setMaxHeight((int) (displayMetrics.heightPixels * 0.45f));
            m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "displayMetrics.heightPixels = " + displayMetrics.heightPixels, null);
        }
    }
}
