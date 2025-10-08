package zi1;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class f implements d4 {

    /* renamed from: d */
    public final /* synthetic */ o f444962d;

    public f(o oVar) {
        this.f444962d = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f444962d.f444985i.post(new e(this));
        return false;
    }
}
