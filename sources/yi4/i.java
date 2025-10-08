package yi4;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes4.dex */
public final class i implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zi4.e f437098d;

    public i(zi4.e eVar) {
        this.f437098d = eVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        k.a(k.f437100a, i16, i17, intent, this.f437098d);
    }
}
