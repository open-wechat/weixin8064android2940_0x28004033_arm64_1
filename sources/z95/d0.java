package z95;

import android.widget.EditText;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f442969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f442970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f442971f;

    public d0(EditText editText, String str, String str2) {
        this.f442969d = editText;
        this.f442970e = str;
        this.f442971f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletFormView.o(this.f442969d, this.f442970e, this.f442971f);
    }
}
