package yo;

import android.graphics.Bitmap;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.modules.ocr.TextRecognizer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f438086d;

    /* renamed from: e */
    public final /* synthetic */ String f438087e;

    /* renamed from: f */
    public final /* synthetic */ String f438088f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f438087e = str;
        this.f438088f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f438087e, this.f438088f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438086d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (r0.f438046d == null) {
                r0.f438046d = kotlinx.coroutines.y0.b();
            }
            m2.j("MicroMsg.ImageQuerySDKCore", "applyLocateOcrKeywordReq start, " + Thread.currentThread().getName(), null);
            r0 r0Var = r0.f438043a;
            String str = this.f438087e;
            this.f438086d = 1;
            obj = r0Var.g(str, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        Buffer buffer = (Buffer) pair.first;
        Bitmap bitmap = (Bitmap) pair.second;
        if (bitmap == null || buffer == null) {
            m2.e("MicroMsg.ImageQuerySDKCore", "applyLocateOcrKeywordReq >> decode error " + this.f438087e, null);
            return "";
        }
        al4.e eVar = r0.f438045c;
        if (eVar == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        String keyWords = this.f438088f;
        kotlin.jvm.internal.o.g(keyWords, "keyWords");
        synchronized (eVar.f4165g) {
            TextRecognizer textRecognizer = eVar.f4162d;
            if (textRecognizer == null) {
                m2.e("MicroMsg.WeChatClsManager", "locateKeywords >> no init", null);
                return null;
            }
            String strB = eVar.b(textRecognizer.locateKeyword(new PixelBuffer(width, height, 3, (ByteBuffer) buffer), keyWords, 3));
            eVar.f();
            m2.j("MicroMsg.WeChatClsManager", "WeVision2.TextRecognizer locate, result: ".concat(strB), null);
            return strB;
        }
    }
}
