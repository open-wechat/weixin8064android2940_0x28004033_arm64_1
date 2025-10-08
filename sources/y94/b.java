package y94;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.b3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.l1;

/* loaded from: classes13.dex */
public class b extends l1 {

    /* renamed from: n */
    public final /* synthetic */ c f433264n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Context context) {
        super(context);
        this.f433264n = cVar;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View view, e3 e3Var, b3 b3Var) {
        c cVar = this.f433264n;
        int[] iArrC = cVar.c(cVar.f2087a.getLayoutManager(), view);
        int i16 = iArrC[0];
        int i17 = iArrC[1];
        int iK = k(Math.max(Math.abs(i16), Math.abs(i17)));
        if (iK > 0) {
            b3Var.b(i16, i17, iK, this.f7821i);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        return Math.min(100, super.l(i16));
    }
}
