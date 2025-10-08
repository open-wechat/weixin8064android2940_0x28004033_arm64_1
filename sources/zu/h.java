package zu;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f447449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f447450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(kotlinx.coroutines.q qVar, x0 x0Var) {
        super(1);
        this.f447449d = qVar;
        this.f447450e = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (((r) this.f447449d).m() && y0.h(this.f447450e)) {
            kotlinx.coroutines.q qVar = this.f447449d;
            x0 x0Var = this.f447450e;
            synchronized (qVar) {
                try {
                    r rVar = (r) qVar;
                    if (rVar.m() && y0.h(x0Var)) {
                        rVar.resumeWith(value);
                    }
                } catch (Exception e16) {
                    m2.e("FlutterBSGetPoiHelper", "Callback exception: " + e16.getMessage(), null);
                }
            }
        }
        return f0.f319900a;
    }
}
