package yp1;

import android.content.Intent;
import yt4.l0;

/* loaded from: classes10.dex */
public class b implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f438299a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f438300b;

    public b(c cVar, Intent intent) {
        this.f438300b = cVar;
        this.f438299a = intent;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        if (bool.booleanValue()) {
            oq4.l.v(this.f438300b.f438302e.f438329b.getContext(), "com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI", this.f438299a, 4099);
        }
    }
}
