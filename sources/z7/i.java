package z7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes14.dex */
public class i extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ j f442254a;

    public i(j jVar) {
        this.f442254a = jVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        j jVar = this.f442254a;
        h hVarA = jVar.f442256a.a();
        if (hVarA.equals(jVar.f442260e)) {
            return;
        }
        jVar.f442260e = hVarA;
        jVar.f442258c.a(hVarA);
    }
}
