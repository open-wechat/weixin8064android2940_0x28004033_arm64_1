package zh3;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import om0.s0;
import om0.w0;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f444924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var) {
        super(3);
        this.f444924d = a0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        di5.q qVar;
        ByteBuffer buffer = (ByteBuffer) obj;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) obj2;
        MediaFormat format = (MediaFormat) obj3;
        kotlin.jvm.internal.o.g(buffer, "buffer");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        kotlin.jvm.internal.o.g(format, "format");
        w0 w0Var = this.f444924d.B;
        if (w0Var != null && (qVar = w0Var.f320832m) != null) {
            ((s0) qVar).invoke(buffer, bufferInfo, format);
        }
        return oh5.f0.f319900a;
    }
}
