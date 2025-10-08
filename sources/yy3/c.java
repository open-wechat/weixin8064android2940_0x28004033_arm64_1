package yy3;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView;
import com.tencent.mm.plugin.sns.ui.improve.component.w1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import d05.z;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OldVersionItemView f440575d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(OldVersionItemView oldVersionItemView) {
        super(0);
        this.f440575d = oldVersionItemView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$uicHolder$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$uicHolder$2");
        Context context = this.f440575d.getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(w1.class);
        o.f(c1VarA, "get(...)");
        w1 w1Var = (w1) c1VarA;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$uicHolder$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$uicHolder$2");
        return w1Var;
    }
}
