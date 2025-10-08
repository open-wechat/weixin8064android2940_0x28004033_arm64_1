package zi1;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes10.dex */
public class j implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f444965d;

    public j(o oVar) {
        this.f444965d = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f444965d.e();
        return false;
    }
}
