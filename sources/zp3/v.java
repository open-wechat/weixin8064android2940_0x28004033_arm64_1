package zp3;

import y45.u1;

/* loaded from: classes.dex */
public final class v implements u1 {

    /* renamed from: a */
    public final /* synthetic */ w f446784a;

    public v(w wVar) {
        this.f446784a = wVar;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        w wVar = this.f446784a;
        wVar.f446785e = z16;
        di5.l lVar = wVar.f446788h;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
    }
}
