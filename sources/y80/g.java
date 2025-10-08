package y80;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final UIComponent f432832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        z80.e eVar = (z80.e) n0.c(z80.e.class);
        AppCompatActivity activity2 = getActivity();
        ((e) eVar).getClass();
        o.g(activity2, "activity");
        this.f432832d = new vo3.a(activity2);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        this.f432832d.onCreateBefore(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        this.f432832d.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
        this.f432832d.onStartActivityForResult(intent, i16, bundle);
    }
}
