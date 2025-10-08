package zk2;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f445403d;

    /* renamed from: e */
    public final /* synthetic */ d f445404e;

    public b(com.tencent.mm.plugin.finder.live.plugin.i iVar, d dVar) {
        this.f445403d = iVar;
        this.f445404e = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        boolean zZ0 = this.f445403d.Z0();
        d dVar = this.f445404e;
        if (zZ0) {
            dVar.f445452n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            com.tencent.mm.sdk.platformtools.m2.j(dVar.f445453o, "watchShoppingEntrancePosition removeOnGlobalLayoutListener:" + this, null);
            return;
        }
        int i16 = dVar.f445454p;
        dVar.f445454p = i16 + 1;
        if (i16 >= Integer.MAX_VALUE) {
            dVar.f445454p = 0;
        }
    }
}
