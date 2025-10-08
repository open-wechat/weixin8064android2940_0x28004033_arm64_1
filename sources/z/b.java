package z;

import android.support.design.widget.MMBottomSheetBehavior;
import android.view.View;
import androidx.customview.widget.k;
import g4.o1;
import g4.x0;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class b extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMBottomSheetBehavior f440722a;

    public b(MMBottomSheetBehavior mMBottomSheetBehavior) {
        this.f440722a = mMBottomSheetBehavior;
    }

    @Override // androidx.customview.widget.k
    public int a(View view, int i16, int i17) {
        return view.getLeft();
    }

    @Override // androidx.customview.widget.k
    public int b(View view, int i16, int i17) {
        MMBottomSheetBehavior mMBottomSheetBehavior = this.f440722a;
        return a4.a.b(i16, mMBottomSheetBehavior.f4742h, mMBottomSheetBehavior.f4744m ? mMBottomSheetBehavior.f4751t : mMBottomSheetBehavior.f4743i);
    }

    @Override // androidx.customview.widget.k
    public int d(View view) {
        int i16;
        int i17;
        MMBottomSheetBehavior mMBottomSheetBehavior = this.f440722a;
        if (mMBottomSheetBehavior.f4744m) {
            i16 = mMBottomSheetBehavior.f4751t;
            i17 = mMBottomSheetBehavior.f4742h;
        } else {
            i16 = mMBottomSheetBehavior.f4743i;
            i17 = mMBottomSheetBehavior.f4742h;
        }
        return i16 - i17;
    }

    @Override // androidx.customview.widget.k
    public void h(int i16) {
        if (i16 == 1) {
            this.f440722a.B(1);
        }
    }

    @Override // androidx.customview.widget.k
    public void i(View view, int i16, int i17, int i18, int i19) {
        this.f440722a.w(i17);
    }

    @Override // androidx.customview.widget.k
    public void j(View view, float f16, float f17) {
        int i16;
        int i17 = 3;
        MMBottomSheetBehavior mMBottomSheetBehavior = this.f440722a;
        if (f17 < 0.0f) {
            i16 = mMBottomSheetBehavior.f4742h;
        } else if (mMBottomSheetBehavior.f4744m && mMBottomSheetBehavior.C(view, f17)) {
            i16 = mMBottomSheetBehavior.f4751t;
            i17 = 5;
        } else {
            if (f17 == 0.0f) {
                int top = view.getTop();
                if (Math.abs(top - mMBottomSheetBehavior.f4742h) < Math.abs(top - mMBottomSheetBehavior.f4743i)) {
                    i16 = mMBottomSheetBehavior.f4742h;
                } else {
                    i16 = mMBottomSheetBehavior.f4743i;
                }
            } else {
                i16 = mMBottomSheetBehavior.f4743i;
            }
            i17 = 4;
        }
        if (!mMBottomSheetBehavior.f4747p.s(view.getLeft(), i16)) {
            mMBottomSheetBehavior.B(i17);
            return;
        }
        mMBottomSheetBehavior.B(2);
        e eVar = new e(mMBottomSheetBehavior, view, i17);
        WeakHashMap weakHashMap = o1.f235921a;
        x0.m(view, eVar);
    }

    @Override // androidx.customview.widget.k
    public boolean k(View view, int i16) {
        WeakReference weakReference;
        View view2;
        MMBottomSheetBehavior mMBottomSheetBehavior = this.f440722a;
        int i17 = mMBottomSheetBehavior.f4746o;
        if (i17 == 1 || mMBottomSheetBehavior.D) {
            return false;
        }
        return ((i17 == 3 && mMBottomSheetBehavior.f4756y == i16 && (view2 = (View) mMBottomSheetBehavior.f4753v.get()) != null && view2.canScrollVertically(-1)) || (weakReference = mMBottomSheetBehavior.f4752u) == null || weakReference.get() != view) ? false : true;
    }
}
