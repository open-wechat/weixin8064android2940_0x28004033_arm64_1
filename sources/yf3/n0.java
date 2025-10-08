package yf3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f435761d = new n0();

    public n0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CharSequence text;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ViewGroup viewGroup = it instanceof ViewGroup ? (ViewGroup) it : null;
        if (viewGroup == null) {
            return "";
        }
        if (viewGroup.findViewById(R.id.nsc) == null) {
            StringBuilder sb6 = new StringBuilder();
            TextView textView = (TextView) viewGroup.findViewById(android.R.id.title);
            CharSequence text2 = textView != null ? textView.getText() : null;
            if (text2 == null) {
                text2 = "";
            }
            sb6.append((Object) text2);
            sb6.append(',');
            TextView textView2 = (TextView) viewGroup.findViewById(android.R.id.summary);
            text = textView2 != null ? textView2.getText() : null;
            sb6.append((Object) (text != null ? text : ""));
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder();
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.obc);
        CharSequence text3 = textView3 != null ? textView3.getText() : null;
        if (text3 == null) {
            text3 = "";
        }
        sb7.append((Object) text3);
        sb7.append(',');
        TextView textView4 = (TextView) viewGroup.findViewById(R.id.nsg);
        CharSequence text4 = textView4 != null ? textView4.getText() : null;
        if (text4 == null) {
            text4 = "";
        }
        sb7.append((Object) text4);
        sb7.append(", ");
        TextView textView5 = (TextView) viewGroup.findViewById(R.id.nsh);
        CharSequence text5 = textView5 != null ? textView5.getText() : null;
        if (text5 == null) {
            text5 = "";
        }
        sb7.append((Object) text5);
        if (!(wk5.n0.q0(wk5.i0.t(sb7.toString(), ",", "", false, 4, null)).toString().length() == 0)) {
            return "";
        }
        StringBuilder sb8 = new StringBuilder();
        TextView textView6 = (TextView) viewGroup.findViewById(android.R.id.title);
        CharSequence text6 = textView6 != null ? textView6.getText() : null;
        if (text6 == null) {
            text6 = "";
        }
        sb8.append((Object) text6);
        sb8.append(',');
        TextView textView7 = (TextView) viewGroup.findViewById(android.R.id.summary);
        text = textView7 != null ? textView7.getText() : null;
        sb8.append((Object) (text != null ? text : ""));
        return sb8.toString();
    }
}
