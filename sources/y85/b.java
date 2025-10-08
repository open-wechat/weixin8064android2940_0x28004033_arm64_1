package y85;

import android.content.Intent;
import android.telephony.SignalStrength;

/* loaded from: classes13.dex */
public final class b implements ha0.f {

    /* renamed from: a */
    public final /* synthetic */ h f432921a;

    public b(h hVar) {
        this.f432921a = hVar;
    }

    @Override // ha0.f
    public void a(int i16) {
        r65.d.b(new a(this.f432921a, i16));
    }

    @Override // ha0.f
    public void b(Intent intent) {
    }

    @Override // ha0.f
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
    }
}
