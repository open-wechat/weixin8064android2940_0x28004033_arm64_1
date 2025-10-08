package z;

import android.support.design.widget.MMBottomSheetBehavior;
import android.view.View;

/* loaded from: classes12.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f440719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f440720e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMBottomSheetBehavior f440721f;

    public a(MMBottomSheetBehavior mMBottomSheetBehavior, View view, int i16) {
        this.f440721f = mMBottomSheetBehavior;
        this.f440719d = view;
        this.f440720e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f440721f.D(this.f440719d, this.f440720e);
    }
}
