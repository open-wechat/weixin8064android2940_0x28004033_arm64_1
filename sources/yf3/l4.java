package yf3;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExDeviceBindHardDeviceEvent;

/* loaded from: classes7.dex */
public class l4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f435714d;

    /* renamed from: e */
    public final /* synthetic */ b5 f435715e;

    public l4(b5 b5Var, com.tencent.mm.modelbase.n1 n1Var) {
        this.f435715e = b5Var;
        this.f435714d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().s(536, this.f435715e);
        ExDeviceBindHardDeviceEvent exDeviceBindHardDeviceEvent = new ExDeviceBindHardDeviceEvent();
        dl.a5 a5Var = exDeviceBindHardDeviceEvent.f51460g;
        a5Var.f212280c = 2;
        a5Var.f212281d = this.f435714d;
        exDeviceBindHardDeviceEvent.e();
    }
}
