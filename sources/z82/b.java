package z82;

import ae2.s;
import com.tme.karaoke.lib_singscore.IGroveAndHitCallback;

/* loaded from: classes14.dex */
public final class b implements IGroveAndHitCallback {

    /* renamed from: a */
    public final /* synthetic */ l f442793a;

    /* renamed from: b */
    public final /* synthetic */ s f442794b;

    public b(l lVar, s sVar) {
        this.f442793a = lVar;
        this.f442794b = sVar;
    }

    @Override // com.tme.karaoke.lib_singscore.IGroveAndHitCallback
    public void hitGrove(int i16, boolean z16, float f16) {
        y82.a aVar = this.f442793a.f442811b;
        if (aVar != null) {
            aVar.e(this.f442794b.f2682a, i16, z16, f16);
        }
    }
}
