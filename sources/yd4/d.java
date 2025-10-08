package yd4;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class d implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434987d;

    public d(n nVar) {
        this.f434987d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        n nVar = this.f434987d;
        long jH1 = x8.H1(nVar.C);
        nVar.getClass();
        nVar.f435002g.setText(String.format("%02d:%02d", Long.valueOf(jH1 / 60), Long.valueOf(jH1 % 60)));
        return true;
    }
}
