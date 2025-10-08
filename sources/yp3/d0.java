package yp3;

import android.app.Dialog;
import com.tencent.mm.ui.widget.dialog.n3;

/* loaded from: classes14.dex */
public class d0 implements n3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f438355a;

    public d0(m mVar) {
        this.f438355a = mVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.n3
    public void a(Dialog dialog, int i16) {
        this.f438355a.R = i16 == 1;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
