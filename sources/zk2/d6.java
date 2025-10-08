package zk2;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.SoftReference;

/* loaded from: classes3.dex */
public final class d6 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public SoftReference f445473d;

    /* renamed from: e */
    public SoftReference f445474e;

    /* renamed from: f */
    public SoftReference f445475f;

    public d6(SoftReference softReference, SoftReference softReference2, SoftReference softReference3, int i16, kotlin.jvm.internal.i iVar) {
        softReference = (i16 & 1) != 0 ? null : softReference;
        softReference2 = (i16 & 2) != 0 ? null : softReference2;
        softReference3 = (i16 & 4) != 0 ? null : softReference3;
        this.f445473d = softReference;
        this.f445474e = softReference2;
        this.f445475f = softReference3;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        j6 j6Var;
        MMPAGView mMPAGView;
        SoftReference softReference = this.f445474e;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = softReference != null ? (com.tencent.mm.plugin.finder.live.plugin.i) softReference.get() : null;
        SoftReference softReference2 = this.f445475f;
        ViewGroup viewGroup = softReference2 != null ? (ViewGroup) softReference2.get() : null;
        if (iVar == null || viewGroup == null) {
            return;
        }
        if (iVar.Z0()) {
            viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            d6 d6Var = j6.f445591t;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorShoppingEntranceWidget", "watchShoppingEntrancePosition removeOnGlobalLayoutListener:" + this, null);
            return;
        }
        SoftReference softReference3 = this.f445473d;
        if (softReference3 == null || (j6Var = (j6) softReference3.get()) == null || !j6Var.f445593o || (mMPAGView = j6Var.f445594p) == null) {
            return;
        }
        float[] fArrR = j6Var.r();
        if (fArrR[0] <= 0.0f || fArrR[1] <= 0.0f) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = mMPAGView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = (int) fArrR[0];
            marginLayoutParams.topMargin = (int) fArrR[1];
        }
    }
}
