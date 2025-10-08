package z81;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class c extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f442789d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f442790e;

    public c(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.d3w, this);
        this.f442789d = (TextView) findViewById(R.id.f40666cu2);
        this.f442790e = (ImageView) findViewById(R.id.h5n);
    }

    public void setStep(b bVar) {
        ImageView imageView = this.f442790e;
        TextView textView = this.f442789d;
        if (bVar == null) {
            textView.setText((CharSequence) null);
            imageView.setImageDrawable(null);
        } else {
            textView.setText(bVar.f442787a);
            int i16 = bVar.f442788b;
            imageView.setImageResource(i16 != -2 ? i16 != 0 ? i16 != 2 ? R.drawable.brt : R.drawable.brs : R.drawable.bru : R.drawable.brv);
        }
    }
}
