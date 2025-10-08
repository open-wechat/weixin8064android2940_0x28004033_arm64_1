package z82;

import android.os.Handler;
import com.tme.karaoke.lib_singscore.ScorerNativeBridge;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes14.dex */
public final class k extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ l f442809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(4);
        this.f442809d = lVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        final byte[] buf = (byte[]) obj;
        final int iIntValue = ((Number) obj2).intValue();
        final float fFloatValue = ((Number) obj3).floatValue();
        final float[][] fArr = (float[][]) obj4;
        kotlin.jvm.internal.o.g(buf, "buf");
        l lVar = this.f442809d;
        a92.a aVar = lVar.f442813d;
        if (aVar != null) {
            aVar.b(buf, iIntValue);
        }
        final vg5.h hVar = (vg5.h) lVar.g();
        hVar.getClass();
        ScorerNativeBridge.Companion.getClass();
        if (ScorerNativeBridge.loadRet) {
            Handler handler = hVar.f381566f;
            if (handler == null) {
                kotlin.jvm.internal.o.o("scoreHandler");
                throw null;
            }
            handler.post(new Runnable() { // from class: vg5.h$$d
                @Override // java.lang.Runnable
                public final void run() {
                    h this$0 = hVar;
                    o.g(this$0, "this$0");
                    this$0.f381563c.processWithBuffer(buf, fFloatValue, iIntValue, fArr);
                }
            });
        }
        return f0.f319900a;
    }
}
