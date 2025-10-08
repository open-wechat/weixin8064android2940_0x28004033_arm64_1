package y62;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class yu implements tw4.t7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f432283a;

    public yu(int i16) {
        this.f432283a = i16;
    }

    @Override // tw4.t7
    public final void a(View view) {
        WeImageView weImageView;
        TextView textView;
        if (view != null && (textView = (TextView) view.findViewById(R.id.f43533oe3)) != null) {
            textView.setTextSize(1, 14.0f);
        }
        if (view == null || (weImageView = (WeImageView) view.findViewById(R.id.f43532oe2)) == null) {
            return;
        }
        weImageView.setImageResource(this.f432283a);
    }
}
