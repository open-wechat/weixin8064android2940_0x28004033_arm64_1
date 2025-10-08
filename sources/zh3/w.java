package zh3;

import android.media.MediaCodec;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import om0.v0;
import om0.w0;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a0 f444922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var) {
        super(2);
        this.f444922d = a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        di5.p pVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        kotlin.jvm.internal.o.g(byteBuffer, "byteBuffer");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        oh5.f0 f0Var = null;
        m2.j(this.f444922d.f444831m, "onEncode: " + this.f444922d.I + ", isDecodeEnd:" + this.f444922d.K + ", drawFrameCount:" + this.f444922d.f444818J + ", decodeFrameCount:" + this.f444922d.H, null);
        a0 a0Var = this.f444922d;
        a0Var.I = a0Var.I + 1;
        w0 w0Var = a0Var.B;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (w0Var != null && (pVar = w0Var.f320831l) != null) {
            ((v0) pVar).invoke(byteBuffer, bufferInfo);
            f0Var = f0Var2;
        }
        kotlin.jvm.internal.o.d(f0Var);
        a0.e(this.f444922d);
        return f0Var2;
    }
}
