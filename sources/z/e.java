package z;

import android.support.design.widget.MMBottomSheetBehavior;
import android.view.View;
import androidx.customview.widget.l;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final View f440723d;

    /* renamed from: e, reason: collision with root package name */
    public final int f440724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMBottomSheetBehavior f440725f;

    public e(MMBottomSheetBehavior mMBottomSheetBehavior, View view, int i16) {
        this.f440725f = mMBottomSheetBehavior;
        this.f440723d = view;
        this.f440724e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMBottomSheetBehavior mMBottomSheetBehavior = this.f440725f;
        l lVar = mMBottomSheetBehavior.f4747p;
        if (lVar == null || !lVar.h(true)) {
            mMBottomSheetBehavior.B(this.f440724e);
        } else {
            WeakHashMap weakHashMap = o1.f235921a;
            x0.m(this.f440723d, this);
        }
    }
}
