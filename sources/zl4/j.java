package zl4;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import tl4.n0;

/* loaded from: classes13.dex */
public class j extends u {

    /* renamed from: y, reason: collision with root package name */
    public final ImageView f446213y;

    /* renamed from: z, reason: collision with root package name */
    public final int f446214z;

    public j(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446214z = 0;
        this.f446242f.setVisibility(0);
        this.f446250q.setVisibility(8);
        this.f446245i.setVisibility(8);
        this.f446242f.setTag(this);
        this.f446242f.setOnClickListener(this.f446255v);
        ImageView imageView = (ImageView) view.findViewById(R.id.h_2);
        this.f446213y = imageView;
        imageView.setVisibility(8);
        this.f446214z = n0.f365665w - ((int) TypedValue.applyDimension(1, 20.0f, n0.f365666x));
    }

    @Override // zl4.a
    public int h() {
        return 2;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        pl4.f fVar = (pl4.f) cVar;
        String str = fVar.f328386r;
        String str2 = fVar.f328389s;
        if (!w6.k(str)) {
            str = w6.k(str2) ? str2 : null;
        }
        if (this.f446193d.f365683q == 3) {
            if (!w6.k(str2)) {
                str2 = str;
            }
            str = str2;
        }
        Bitmap bitmapF = x8.K0(str) ? null : xl4.c.f(str, null);
        ImageView imageView = this.f446242f;
        imageView.setImageBitmap(null);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        imageView.setLayoutParams(layoutParams);
        if (bitmapF != null) {
            imageView.setImageBitmap(bitmapF);
        } else {
            imageView.setImageBitmap(null);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            int i18 = this.f446214z;
            layoutParams2.width = i18;
            layoutParams2.height = i18;
            imageView.setLayoutParams(layoutParams2);
            imageView.setBackgroundColor(Color.parseColor("#f6f6f6"));
        }
        boolean z16 = cVar.f328363i;
        ImageView imageView2 = this.f446213y;
        if (z16) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        super.i(cVar, i16, i17);
    }

    @Override // zl4.u
    public View k() {
        return this.f446242f;
    }
}
