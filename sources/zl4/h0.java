package zl4;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.vfs.w6;
import tl4.n0;

/* loaded from: classes13.dex */
public class h0 extends u {

    /* renamed from: y, reason: collision with root package name */
    public final ImageView f446207y;

    /* renamed from: z, reason: collision with root package name */
    public final ImageView f446208z;

    public h0(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        ImageView imageView = (ImageView) view.findViewById(R.id.nhn);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.p0l);
        this.f446207y = imageView2;
        imageView.setImageResource(R.raw.shortvideo_play_btn);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.ozf);
        this.f446208z = imageView3;
        this.f446250q.setVisibility(8);
        this.f446245i.setVisibility(8);
        imageView3.setVisibility(8);
        imageView2.setTag(this);
        imageView2.setOnClickListener(this.f446255v);
    }

    @Override // zl4.a
    public int h() {
        return 6;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        pl4.k kVar = (pl4.k) cVar;
        Bitmap bitmapF = xl4.c.f(kVar.f328369s, null);
        if (bitmapF == null && w6.k(kVar.f328386r) && (bitmapF = o1.b(kVar.f328386r)) != null) {
            try {
                if (w6.k(kVar.f328369s)) {
                    w6.h(kVar.f328369s);
                }
                wp4.g.a(bitmapF, 60, Bitmap.CompressFormat.JPEG, kVar.f328369s, false);
            } catch (Exception unused) {
            }
        }
        ImageView imageView = this.f446207y;
        if (bitmapF != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageBitmap(bitmapF);
            imageView.setBackground(null);
        } else {
            DisplayMetrics displayMetrics = imageView.getResources().getDisplayMetrics();
            float f16 = (displayMetrics.density * 40.0f) + 0.5f;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            int i18 = displayMetrics.widthPixels - ((int) f16);
            layoutParams2.width = i18;
            layoutParams2.height = (i18 * 52) / 68;
            imageView.setLayoutParams(layoutParams2);
        }
        boolean z16 = cVar.f328363i;
        ImageView imageView2 = this.f446208z;
        if (z16) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        super.i(cVar, i16, i17);
    }

    @Override // zl4.u
    public View k() {
        return this.f446249p;
    }
}
