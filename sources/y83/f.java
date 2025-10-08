package y83;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class f extends w83.b implements tw4.d {

    /* renamed from: a */
    public int f432879a = -1;

    /* renamed from: b */
    public int f432880b = -1;

    /* renamed from: c */
    public Rect f432881c;

    /* renamed from: d */
    public boolean f432882d;

    /* renamed from: e */
    public final /* synthetic */ m f432883e;

    public f(m mVar) {
        this.f432883e = mVar;
    }

    @Override // w83.b
    public int a(View view, int i16, int i17) {
        return 0;
    }

    @Override // w83.b
    public int b(View view) {
        return 1;
    }

    @Override // w83.b
    public void c(View view, int i16) {
        m2.j("MicroMsg.MultiTaskSwipeBackAndEnterAnimWrapperSS", "onViewCaptured", null);
        this.f432883e.b(3, false);
        this.f432879a = -1;
        this.f432880b = -1;
        this.f432882d = false;
    }

    @Override // w83.b
    public void d(int i16) {
    }

    @Override // w83.b
    public void e(View view, int i16, int i17, int i18, int i19) {
    }

    @Override // w83.b
    public void f(View view, float f16, float f17, float f18, float f19) {
        if (this.f432882d) {
            return;
        }
        if (Math.abs(f16) > 400 && i(0.0f)) {
            this.f432882d = true;
            m2.j("MicroMsg.MultiTaskSwipeBackAndEnterAnimWrapperSS", "onViewReleased, auto add multitask!", null);
            return;
        }
        m mVar = this.f432883e;
        x3.h(new d(mVar));
        mVar.f432914g = -1L;
        View contentView = mVar.c().getContentView();
        if (contentView == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/swipeback/singlescene/MultiTaskSwipeBackAnimWrapperSS$ViewDragCallback", "onViewReleased", "(Landroid/view/View;FFFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/multitask/animation/swipeback/singlescene/MultiTaskSwipeBackAnimWrapperSS$ViewDragCallback", "onViewReleased", "(Landroid/view/View;FFFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // w83.b
    public void g(float f16, float f17, int i16, int i17, int i18, int i19) {
        Rect rect;
        m mVar = this.f432883e;
        w83.e eVar = mVar.f432911d;
        if (eVar != null) {
            if (eVar != null && eVar.getWidth() == 0) {
                return;
            }
            w83.d dVar = mVar.f432910c;
            if ((dVar != null ? dVar.f389835v : null) == null) {
                return;
            }
            w83.e eVar2 = mVar.f432911d;
            int width = eVar2 != null ? eVar2.getWidth() : 0;
            w83.e eVar3 = mVar.f432911d;
            int height = eVar3 != null ? eVar3.getHeight() : 0;
            if (this.f432881c == null) {
                this.f432881c = s93.a.c(mVar.f432911d);
            }
            if (this.f432879a == -1 && this.f432880b == -1) {
                w83.e eVar4 = mVar.f432911d;
                this.f432879a = eVar4 != null ? (int) eVar4.getTranslationX() : 0;
                w83.e eVar5 = mVar.f432911d;
                this.f432880b = eVar5 != null ? (int) eVar5.getTranslationY() : 0;
            }
            float f18 = width;
            float f19 = (f16 / f18) / 3;
            w83.d dVar2 = mVar.f432910c;
            if (dVar2 == null || (rect = dVar2.f389835v) == null) {
                rect = new Rect();
            }
            float fWidth = rect.width() / f18;
            int iWidth = rect.left + (rect.width() / 2);
            int iHeight = rect.top + (rect.height() / 2);
            if (f19 > 1.0f) {
                f19 = 1.0f;
            } else if (f19 < 0.0f) {
                f19 = 0.0f;
            }
            float f26 = 1;
            float f27 = f26 - fWidth;
            float f28 = 1.0f - (f19 * f27);
            if (f28 > 1.0f) {
                f28 = 1.0f;
            }
            float f29 = (f26 - f28) / f27;
            float f36 = f29 <= 1.0f ? f29 < 0.0f ? 0.0f : f29 : 1.0f;
            float f37 = iWidth;
            Rect rect2 = this.f432881c;
            float fWidth2 = f37 - ((rect2 != null ? rect2.left : 0) + ((rect2 != null ? rect2.width() : 0) / 2));
            float f38 = iHeight;
            Rect rect3 = this.f432881c;
            float fHeight = f38 - ((rect3 != null ? rect3.top : 0) + ((rect3 != null ? rect3.height() : 0) / 2));
            float f39 = this.f432879a + (fWidth2 * fWidth * f36);
            float f46 = this.f432880b + (fHeight * fWidth * f36);
            if (f36 >= 0.16f && !this.f432882d) {
                this.f432882d = true;
                if (i(f36)) {
                    return;
                }
                x3.h(new e(mVar));
                return;
            }
            float f47 = height;
            float fHeight2 = (((f47 * fWidth) - rect.height()) / 2) * f36 * (f26 / fWidth);
            float f48 = f47 - fHeight2;
            w83.e eVar6 = mVar.f432911d;
            if (eVar6 != null) {
                eVar6.setMaskAlpha((int) (255 * f36));
            }
            w83.e eVar7 = mVar.f432911d;
            if (eVar7 != null) {
                eVar7.a(0.0f, fHeight2, f18, f48);
            }
            int i26 = w83.e.f389837u;
            float f49 = (w83.e.f389837u * f36) / f28;
            w83.e eVar8 = mVar.f432911d;
            if (eVar8 != null) {
                eVar8.b(f49, f49, f49, f49, f49, f49, f49, f49);
            }
            w83.e eVar9 = mVar.f432911d;
            if (eVar9 != null) {
                eVar9.setPivotX(f37);
            }
            w83.e eVar10 = mVar.f432911d;
            if (eVar10 != null) {
                eVar10.setPivotY(f38);
            }
            w83.e eVar11 = mVar.f432911d;
            if (eVar11 != null) {
                eVar11.setTranslationX(f39);
            }
            w83.e eVar12 = mVar.f432911d;
            if (eVar12 != null) {
                eVar12.setTranslationY(f46);
            }
            w83.e eVar13 = mVar.f432911d;
            if (eVar13 != null) {
                eVar13.setScaleX(f28);
            }
            w83.e eVar14 = mVar.f432911d;
            if (eVar14 != null) {
                eVar14.setScaleY(f28);
            }
            w83.e eVar15 = mVar.f432911d;
            if (eVar15 != null) {
                eVar15.postInvalidate();
            }
        }
    }

    @Override // w83.b
    public boolean h(View view, int i16) {
        w83.d dVar = this.f432883e.f432910c;
        if (dVar == null) {
            return false;
        }
        if (!(((dVar.f389824k & 1) << i16) != 0)) {
            return false;
        }
        int[] iArr = dVar.f389821h;
        return ((iArr != null ? iArr[i16] : 0) & 1) != 0;
    }

    public final boolean i(float f16) {
        Rect rect;
        m mVar = this.f432883e;
        w83.e eVar = mVar.f432911d;
        Bitmap contentBitmap = eVar != null ? eVar.getContentBitmap() : null;
        if (eVar == null || contentBitmap == null) {
            return false;
        }
        int width = (int) (contentBitmap.getWidth() * 1.0f);
        int height = (int) (contentBitmap.getHeight() * 1.0f);
        Rect rect2 = new Rect(0, 0, width, height);
        w83.d dVar = mVar.f432910c;
        if (dVar == null || (rect = dVar.f389835v) == null) {
            rect = new Rect();
        }
        Rect rect3 = rect;
        float fWidth = rect3.width() / width;
        gw4.b.b(eVar).j(new a(f16, width, height, fWidth, rect3, eVar, rect3.left + (rect3.width() / 2), rect3.top + (rect3.height() / 2))).n(new c(mVar, contentBitmap)).d(fWidth).e(fWidth).l((r9 - (rect2.left + (rect2.width() / 2))) * fWidth).m((r10 - (rect2.top + (rect2.height() / 2))) * fWidth).g(new AccelerateInterpolator()).f(250L).k();
        return true;
    }

    @Override // tw4.d
    public void onComplete(boolean z16) {
    }
}
