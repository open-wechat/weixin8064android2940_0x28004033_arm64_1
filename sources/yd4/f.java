package yd4;

import android.graphics.drawable.Drawable;
import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class f extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f434989a;

    public f(n nVar) {
        this.f434989a = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 12) {
            return;
        }
        n nVar = this.f434989a;
        Drawable drawable = nVar.R;
        if (drawable != null) {
            nVar.f435008p.setImageDrawable(drawable);
        } else {
            nVar.f435008p.setImageResource(R.drawable.bhm);
        }
    }
}
