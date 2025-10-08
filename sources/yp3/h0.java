package yp3;

import android.app.Dialog;
import com.tencent.mm.ui.widget.dialog.n3;

/* loaded from: classes14.dex */
public class h0 implements n3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f438366a;

    public h0(m mVar) {
        this.f438366a = mVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.n3
    public void a(Dialog dialog, int i16) {
        this.f438366a.R = i16 == 1;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
