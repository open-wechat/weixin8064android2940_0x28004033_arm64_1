package z81;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class a extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f442781d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f442782e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f442783f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f442784g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f442785h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f442786i;

    public a(Context context, boolean z16) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.d3x, this);
        this.f442782e = context;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.cg7);
        this.f442781d = linearLayout;
        linearLayout.setOrientation(!z16 ? 1 : 0);
        this.f442783f = (TextView) findViewById(R.id.f40666cu2);
        this.f442784g = (ImageView) findViewById(R.id.h5n);
        this.f442785h = (ViewGroup) findViewById(R.id.m7g);
        this.f442786i = (ViewGroup) findViewById(R.id.gu6);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        this.f442781d.addView(view);
    }

    public void setHasBorder(boolean z16) {
        ViewGroup viewGroup = this.f442785h;
        if (z16) {
            viewGroup.setBackground(this.f442782e.getDrawable(R.drawable.b3p));
        } else {
            viewGroup.setBackground(null);
        }
    }

    public void setStep(b bVar) {
        ViewGroup viewGroup = this.f442786i;
        ImageView imageView = this.f442784g;
        TextView textView = this.f442783f;
        if (bVar == null) {
            textView.setText((CharSequence) null);
            imageView.setImageDrawable(null);
            viewGroup.setVisibility(8);
        } else {
            textView.setText(bVar.f442787a);
            int i16 = bVar.f442788b;
            imageView.setImageResource(i16 != -2 ? i16 != 0 ? i16 != 2 ? R.drawable.brt : R.drawable.brs : R.drawable.bru : R.drawable.brv);
            viewGroup.setVisibility(0);
        }
    }
}
